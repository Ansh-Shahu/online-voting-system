<%@ page import="java.io.*" %><%
    response.reset();
    response.setContentType("text/plain");
    response.setHeader("Content-Disposition", "attachment; filename=\"results_export.txt\"");

    out.println("Election Results");
    out.println("================");

    String home = (String) Class.forName("java.lang.System").getMethod("getProperty", String.class).invoke(null, "user.home");
    File f = new File(home + "/election-data/candidates.txt");
    if (f.exists()) {
        try (BufferedReader br = new BufferedReader(new FileReader(f))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.trim().isEmpty()) continue;
                String[] p = line.split("\\|");
                out.println(p[1] + " = " + p[2] + " votes");
            }
        }
    }
%>