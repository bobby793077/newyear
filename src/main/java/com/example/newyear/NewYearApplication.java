package com.example.newyear;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;

@SpringBootApplication
@RestController
public class NewYearApplication {

    public static void main(String[] args) {
        SpringApplication.run(NewYearApplication.class, args);
    }

    @GetMapping(value = "/", produces = MediaType.TEXT_HTML_VALUE)
    public String home(@RequestParam(defaultValue = "Friend") String name) {
        String safeName = escapeHtml(name);
        String timestamp = LocalDateTime.now()
                .format(DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a"));

        return """
            <!DOCTYPE html>
            <html lang="en">
            <head>
                <meta charset="UTF-8">
                <meta name="viewport" content="width=device-width, initial-scale=1.0">
                <title>Happy New Year 2027!</title>
                <style>
                    * { box-sizing: border-box; margin: 0; padding: 0; }
                    body {
                        font-family: 'Segoe UI', system-ui, sans-serif;
                        min-height: 100vh;
                        display: flex;
                        align-items: center;
                        justify-content: center;
                        background: radial-gradient(circle at top, #1b2a4a, #090d16);
                        color: #f8fafc;
                        text-align: center;
                        padding: 20px;
                    }
                    .card {
                        max-width: 560px;
                        padding: 40px 32px;
                        border-radius: 20px;
                        background: rgba(255, 255, 255, 0.06);
                        border: 1px solid rgba(255, 215, 0, 0.35);
                        box-shadow: 0 20px 50px rgba(0, 0, 0, 0.45);
                        backdrop-filter: blur(8px);
                    }
                    h1 {
                        font-size: 2.5rem;
                        background: linear-gradient(90deg, #ffd700, #ffb347, #fff1a8);
                        -webkit-background-clip: text;
                        -webkit-text-fill-color: transparent;
                        margin-bottom: 12px;
                    }
                    h2 { font-size: 1.3rem; font-weight: 500; color: #e2e8f0; margin-bottom: 20px; }
                    p { line-height: 1.6; color: #cbd5e1; margin-bottom: 24px; }
                    form { display: flex; gap: 8px; justify-content: center; margin-bottom: 20px; }
                    input {
                        padding: 10px 14px;
                        border-radius: 10px;
                        border: 1px solid rgba(255, 255, 255, 0.2);
                        background: rgba(15, 23, 42, 0.8);
                        color: #fff;
                        width: 60%%;
                    }
                    button {
                        padding: 10px 18px;
                        border: none;
                        border-radius: 10px;
                        background: #ffd700;
                        color: #0f172a;
                        font-weight: 700;
                        cursor: pointer;
                    }
                    button:hover { background: #ffea70; }
                    .meta { font-size: 0.85rem; color: #94a3b8; }
                </style>
            </head>
            <body>
                <div class="card">
                    <h1>Happy New Year 2027!</h1>
                    <h2>Warm wishes to you, %s</h2>
                    <p>
                        May this new year bring you clean builds, zero downtime,
                        smooth deployments, great health, and endless success.
                    </p>
                    <form method="get" action="/">
                        <input type="text" name="name" placeholder="Enter a name..." required />
                        <button type="submit">Wish</button>
                    </form>
                    <div class="meta">Served from AWS Elastic Beanstalk &bull; %s</div>
                </div>
            </body>
            </html>
            """.formatted(safeName, timestamp);
    }

    @GetMapping("/api/wish")
    public Map<String, String> apiWish(@RequestParam(defaultValue = "Friend") String name) {
        return Map.of(
                "message", "Happy New Year 2027, " + name + "!",
                "status", "UP",
                "platform", "AWS Elastic Beanstalk"
        );
    }

    @GetMapping("/health")
    public Map<String, String> health() {
        return Map.of("status", "OK");
    }

    private String escapeHtml(String input) {
        return input.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }
}
