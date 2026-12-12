<html>
<head>
<title>Election Management System</title>
<style>
body {
    font-family: Arial, sans-serif;
    background: #e3e7ec;
    text-align: center;
    padding-top: 60px;
}
h1 { color: #333; }
button {
    padding: 15px 30px;
    margin: 15px;
    font-size: 18px;
    background-color: #4a90e2;
    color: white;
    border: none;
    border-radius: 6px;
    cursor: pointer;
}
button:hover {
    background-color: #357ABD;
}
.footer {
    margin-top: 60px;
    font-size: 14px;
    color: #666;
}
</style>
</head>
<body>

<h1>Election / Voting System</h1>
<h3>Hybrid Edition (Console + JSP + File-Based)</h3>

<br><br>

<a href="candidates.jsp"><button>View Candidates</button></a>
<a href="results.jsp"><button>View Results</button></a>

<br><br>

<button onclick="alert('To Register, Login & Vote, run the Console Application!')">
Launch Console Application
</button>

<div class="footer">
    <p>Developed in Java (OOP + File Handling + JSP)</p>
</div>

</body>
</html>