# Java Web 07 · Email List

Java 17, Jakarta Servlet, JSP and Tomcat JDBC connection pool. Build with `docker build -t email-list .` and run `docker run --rm -p 8080:8080 email-list`. Open http://localhost:8080/emailList.

The form validates names and email, inserts a row with a prepared statement, and shows the submitted values. A unique constraint rejects duplicate email addresses regardless of ASCII case. The SQLite database is under Tomcat's temp directory. On Render Free it is temporary and can be reset on restart or redeploy.
