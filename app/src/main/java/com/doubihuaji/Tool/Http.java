package com.doubihuaji.Tool;

import java.io.BufferedReader;
import java.io.ByteArrayOutputStream;
import java.io.DataOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

/* loaded from: classes.dex */
public class Http {
    private String url;

    public Http(String str) {
        this.url = str;
    }

    public Http(URL url) {
        this(url.toString());
    }

    public void adds(String str, String str2) {
        StringBuffer stringBuffer = new StringBuffer(this.url);
        if (this.url.contains("?")) {
            stringBuffer.append("&");
        } else {
            stringBuffer.append("?");
        }
        stringBuffer.append(str);
        stringBuffer.append("=");
        stringBuffer.append(str2);
        this.url = stringBuffer.toString();
    }

    public Http add(String str, String str2) {
        adds(str, str2);
        return this;
    }

    public GET get() {
        return new GET(this, this.url, "GET");
    }

    public POST post() {
        return new POST(this, this.url, "POST");
    }

    public String toString() {
        return new StringBuffer().append("url=").append(this.url).toString();
    }

    public class GET {
        private Headers Header;
        private String Method;
        private String Url;
        private int User;
        private final Http this$0;

        public GET(Http http, String str, String str2) {
            this.this$0 = http;
            this.Url = str;
            this.Method = str2;
            this.Header = new Headers(http);
        }

        public GET setUserAgent(int i) {
            this.User = i;
            return this;
        }

        public void setRequestHeaders(String str, String str2) {
            this.Header.addHeader(str, str2);
        }

        public GET setRequestHeader(String str, String str2) {
            setRequestHeaders(str, str2);
            return this;
        }

        public Request Connection() throws IOException {
            Headers headers = this.Header;
            if (this.User == 0) {
                headers.addHeader("User-Agent", "Dalvik/5.0 (Linux; U; Android 14; RedMi K70 MIUI/UKQ1.230804.001)");
            } else {
                headers.addHeader("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64)");
            }
            return new Request(this.this$0, this.Url, this.Method, headers, null).Request();
        }

        public String toString() {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("url=");
            stringBuffer.append(this.this$0.url);
            stringBuffer.append("\n");
            stringBuffer.append("Method=");
            stringBuffer.append(this.Method);
            stringBuffer.append("\n");
            stringBuffer.append("Headers=");
            stringBuffer.append(this.Header);
            return stringBuffer.toString();
        }
    }

    public class POST {
        private Headers Header;
        private String Method;
        private Object RequestText;
        private String Url;
        private int User;
        private final Http this$0;

        public POST(Http http, String str, String str2) {
            this.this$0 = http;
            this.Url = str;
            this.Method = str2;
            this.Header = new Headers(http);
        }

        public void setRequestHeaders(String str, String str2) {
            this.Header.addHeader(str, str2);
        }

        public POST setRequestHeader(String str, String str2) {
            setRequestHeaders(str, str2);
            return this;
        }

        public POST setUserAgent(int i) {
            this.User = i;
            return this;
        }

        public POST setRequestText(String str) {
            this.RequestText = str;
            return this;
        }

        public POST setRequestBytes(byte[] bArr) {
            this.RequestText = bArr;
            return this;
        }

        public Request Connection() throws IOException {
            Headers headers = this.Header;
            if (this.User == 0) {
                headers.addHeader("User-Agent", "Dalvik/5.0 (Linux; U; Android 14; RedMi K70 MIUI/UKQ1.230804.001)");
            } else {
                headers.addHeader("User-Agent", "Mozilla/5.0 (Windows NT 10.0; Win64; x64)");
            }
            return new Request(this.this$0, this.Url, this.Method, headers, this.RequestText).Request();
        }

        public String toString() {
            StringBuffer stringBuffer = new StringBuffer();
            stringBuffer.append("url=");
            stringBuffer.append(this.this$0.url);
            stringBuffer.append("\n");
            stringBuffer.append("Method=");
            stringBuffer.append(this.Method);
            stringBuffer.append("\n");
            stringBuffer.append("Headers=");
            stringBuffer.append(this.Header);
            stringBuffer.append("\n");
            stringBuffer.append("RequestText=");
            stringBuffer.append(this.RequestText);
            return stringBuffer.toString();
        }
    }

    public class Request {
        private Headers Header;
        private String Method;
        private HttpURLConnection Request;
        private Object Text;
        private String Url;
        private final Http this$0;

        public Request(Http http, String str, String str2, Headers headers, Object obj) {
            this.this$0 = http;
            this.Url = str;
            this.Method = str2;
            this.Header = headers;
            this.Text = obj;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public Request Request() throws IOException {
            HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(this.this$0.url).openConnection();
            httpURLConnection.setRequestMethod(this.Method);
            HashMap<String, String> header = this.Header.getHeader();
            for (String str : header.keySet()) {
                httpURLConnection.setRequestProperty(str, header.get(str));
            }
            if (this.Text != null) {
                DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
                try {
                    if (this.Text.getClass() == Class.forName("java.lang.String")) {
                        dataOutputStream.writeBytes((String) this.Text);
                    } else {
                        dataOutputStream.write((byte[]) this.Text);
                    }
                    dataOutputStream.flush();
                    dataOutputStream.close();
                } catch (ClassNotFoundException e) {
                    throw new NoClassDefFoundError(e.getMessage());
                }
            }
            this.Request = httpURLConnection;
            return this;
        }

        public Response Response() {
            return new Response(this.this$0, this.Request);
        }

        public Request setUseCaches(boolean z) {
            this.Request.setUseCaches(z);
            return this;
        }

        public Request setDoOutput(boolean z) {
            this.Request.setDoOutput(z);
            return this;
        }

        public Request setInstanceFollowRedirects(boolean z) {
            this.Request.setInstanceFollowRedirects(z);
            return this;
        }

        public Request setReadTimeout(int i) {
            this.Request.setReadTimeout(i);
            return this;
        }

        public Request setConnectTimeout(int i) {
            this.Request.setConnectTimeout(i);
            return this;
        }
    }

    public class Response {
        private HttpURLConnection Response;
        private final Http this$0;

        public Response(Http http, HttpURLConnection httpURLConnection) {
            this.this$0 = http;
            this.Response = httpURLConnection;
        }

        public int getResponseCode() throws IOException {
            return this.Response.getResponseCode();
        }

        public String getResponseHeaders() {
            StringBuffer stringBuffer = new StringBuffer();
            Map<String, List<String>> headerFields = this.Response.getHeaderFields();
            Set<String> keySet = headerFields.keySet();
            int size = keySet.size();
            int i = 0;
            for (String str : keySet) {
                if (i != 0) {
                    stringBuffer.append(str);
                    stringBuffer.append("=");
                    stringBuffer.append(headerFields.get(str));
                    if (i != size - 1) {
                        stringBuffer.append("\n");
                    }
                }
                i++;
            }
            return stringBuffer.toString();
        }

        public String getResponseText() throws IOException {
            BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(getInputStream(), "UTF-8"));
            StringBuffer stringBuffer = new StringBuffer();
            while (true) {
                String readLine = bufferedReader.readLine();
                if (readLine != null) {
                    stringBuffer.append(readLine);
                    stringBuffer.append("\n");
                } else {
                    return stringBuffer.toString();
                }
            }
        }

        public byte[] getResponseTextBytes() throws IOException {
            InputStream inputStream = getInputStream();
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            byte[] bArr = new byte[1024];
            while (true) {
                int read = inputStream.read(bArr);
                if (read != -1) {
                    byteArrayOutputStream.write(bArr, 0, read);
                } else {
                    byteArrayOutputStream.flush();
                    return byteArrayOutputStream.toByteArray();
                }
            }
        }

        private InputStream getInputStream() throws IOException {
            HttpURLConnection httpURLConnection = this.Response;
            if (getResponseCode() == 200) {
                return httpURLConnection.getInputStream();
            }
            return httpURLConnection.getErrorStream();
        }

        public String toString() {
            try {
                return getResponseText();
            } catch (IOException e) {
                return null;
            }
        }
    }

    public class Headers {
        private HashMap<String, String> headers = new HashMap<>();
        private final Http this$0;

        public Headers(Http http) {
            this.this$0 = http;
        }

        public void addHeader(String str, String str2) {
            this.headers.put(str, str2);
        }

        public HashMap<String, String> getHeader() {
            return this.headers;
        }

        public String toString() {
            StringBuffer stringBuffer = new StringBuffer("[");
            for (String str : this.headers.keySet()) {
                stringBuffer.append(str);
                stringBuffer.append("=");
                stringBuffer.append(this.headers.get(str));
                stringBuffer.append(", ");
            }
            int length = stringBuffer.length();
            stringBuffer.delete(length - 2, length);
            stringBuffer.append("]");
            return stringBuffer.toString();
        }
    }
}
