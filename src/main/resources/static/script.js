
document.getElementById("generateBtn").addEventListener("click", function() {

    var prompt = document.getElementById("appPrompt").value;

    if (prompt.trim() === "") {
        alert("Please describe your application first.");
        return;
    }

    var status = document.querySelector(".status");
    var preview = document.querySelector(".preview-content");

    status.textContent = "Status: Generating...";
    preview.textContent = "Your application is being generated...";

    fetch("/generate", {
        method: "POST",
        headers: {
            "Content-Type": "text/plain"
        },
        body: prompt
    })

    .then(function(response) {

        return response.text().then(function(result) {

            if (!response.ok) {
                throw new Error("Server error " + response.status + ": " + result);
            }

            return result;

        });

    })

    .then(function(result) {

        console.log("RAW GROQ RESPONSE:", result);

        var html = result.trim();

        if (html === "") {
            throw new Error("Groq returned an empty response.");
        }

        // Detect errors returned by the Java backend.
        if (html.startsWith("Groq API Error:")
                || html.startsWith("Error calling Groq API:")
                || html.startsWith("Groq returned an unexpected response.")) {
            throw new Error(html);
        }

        // Remove Markdown code fences.
        html = html.replace(/^```(?:html)?\s*/i, "");
        html = html.replace(/\s*```$/, "");

        // Find the beginning of the HTML.
        var htmlStart = html.search(
            /<!doctype\s+html|<html\b|<head\b|<body\b|<div\b|<main\b|<section\b|<header\b|<form\b|<button\b|<table\b|<article\b|<nav\b|<h[1-6]\b/i
        );

        if (htmlStart === -1) {

            console.error("Groq returned non-HTML content:", result);

            preview.textContent =
                "Groq did not generate HTML.\n\nActual response:\n\n" + result;

            status.textContent = "Status: Failed";

            return;

        }

        // Remove any text before the HTML.
        html = html.substring(htmlStart);

        console.log("FINAL HTML:", html);

        // Clear the previous preview.
        preview.innerHTML = "";

        // Create iframe.
        var iframe = document.createElement("iframe");

        iframe.style.width = "100%";
        iframe.style.height = "600px";
        iframe.style.border = "none";

        // Allow generated JavaScript to execute.
        iframe.setAttribute("sandbox", "allow-scripts");

        iframe.onload = function() {

            status.textContent = "Status: Completed";

            console.log("Application preview loaded.");

        };

        // Display iframe.
        preview.appendChild(iframe);

        // Load generated application.
        iframe.srcdoc = html;

    })

    .catch(function(error) {

        console.error("BuildPilot Error:", error);

        status.textContent = "Status: Failed";

        preview.textContent =
            "Something went wrong: " + error.message;

    });

});
