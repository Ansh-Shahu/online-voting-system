<%@ page import="java.io.*" %>
<html>
<head>
<title>Election Results</title>
<style>
body { 
    font-family: Arial; 
    background: #eef2f3;
    position: relative;
}

/* WATERMARK */
.watermark {
    position: fixed;
    top: 50%;
    left: 50%;
    transform: translate(-50%, -50%);
    opacity: 0.12;          /* MORE VISIBLE */
    width: 480px;
    pointer-events: none;
    z-index: 0;
}

table { 
    border-collapse: collapse; 
    width: 60%; 
    margin: auto; 
    background: #ffffffcc;
    backdrop-filter: blur(2px);
}
th, td { padding: 10px; border: 1px solid #222; }
h2 { text-align: center; }

button {
    padding:10px 20px;
    font-size:16px;
    background-color:#4a90e2;
    color:white;
    border:none;
    border-radius:5px;
    cursor:pointer;
    margin-right: 10px;
}
button:hover { background-color:#357abd; }

.footer {
    margin-top:40px;
    text-align:center;
    color:#555;
    font-size:14px;
}
.timestamp {
    text-align:center;
    margin-top:20px;
    font-size:14px;
    color:#777;
}
</style>
</head>
<body>

<!-- ECI WATERMARK -->
<img src="https://upload.wikimedia.org/wikipedia/commons/0/0d/Emblem_of_the_Election_Commission_of_India.png" 
     class="watermark">

<div style="text-align:center; margin-bottom:20px; margin-top:20px;">
    <a href="index.jsp"><button>Back to Home</button></a>
    <button onclick="location.reload()">Refresh</button>
    <a href="download.jsp"><button>Download Results</button></a>
</div>

<h2>Election Results</h2>

<%
    try {
        String home = (String) Class.forName("java.lang.System").getMethod("getProperty", String.class).invoke(null, "user.home");
        String filePath = home + "/election-data/candidates.txt";
        File file = new File(filePath);

        if (!file.exists()) {
            out.println("<p style='color:red;text-align:center;'>Results file not found.</p>");
        } else {
            BufferedReader br = new BufferedReader(new FileReader(file));
            String line;

            out.println("<table>");
            out.println("<tr><th>ID</th><th>Name</th><th>Votes</th></tr>");

            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] parts = line.split("\\|");

                out.println("<tr>");
                out.println("<td>" + parts[0] + "</td>");
                out.println("<td>" + parts[1] + "</td>");
                out.println("<td>" + parts[2] + "</td>");
                out.println("</tr>");
            }

            out.println("</table>");
            br.close();
        }

    } catch (Exception e) {
        out.println("<p style='color:red;'>Error: " + e.getMessage() + "</p>");
    }
%>

<div class="timestamp">
    Last Updated: <%= new java.util.Date() %>
</div>

<div class="footer">
    © 2025 Election Management System — Java + JSP + File Handling
</div>

</body>
</html>