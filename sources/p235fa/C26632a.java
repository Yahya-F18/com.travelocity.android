package p235fa;

import androidx.annotation.NonNull;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import p315ia.C33940d;

/* compiled from: DefaultLottieFetchResult.java */
/* renamed from: fa.a */
/* loaded from: classes12.dex */
public class C26632a implements InterfaceC26635d {

    /* renamed from: d */
    @NonNull
    public final HttpURLConnection f97153d;

    public C26632a(@NonNull HttpURLConnection httpURLConnection) {
        this.f97153d = httpURLConnection;
    }

    /* renamed from: a */
    public final String m78982a(HttpURLConnection httpURLConnection) throws IOException {
        BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(httpURLConnection.getErrorStream()));
        StringBuilder sb4 = new StringBuilder();
        while (true) {
            try {
                String line = bufferedReader.readLine();
                if (line != null) {
                    sb4.append(line);
                    sb4.append('\n');
                } else {
                    try {
                        break;
                    } catch (Exception unused) {
                    }
                }
            } finally {
                try {
                    bufferedReader.close();
                } catch (Exception unused2) {
                }
            }
        }
        return sb4.toString();
    }

    @Override // java.io.Closeable, java.lang.AutoCloseable
    public void close() {
        this.f97153d.disconnect();
    }

    @Override // p235fa.InterfaceC26635d
    /* renamed from: g0 */
    public String mo78983g0() {
        return this.f97153d.getContentType();
    }

    @Override // p235fa.InterfaceC26635d
    public boolean isSuccessful() {
        return this.f97153d.getResponseCode() / 100 == 2;
    }

    @Override // p235fa.InterfaceC26635d
    @NonNull
    /* renamed from: j0 */
    public InputStream mo78984j0() throws IOException {
        return this.f97153d.getInputStream();
    }

    @Override // p235fa.InterfaceC26635d
    /* renamed from: n */
    public String mo78985n() {
        try {
            if (isSuccessful()) {
                return null;
            }
            return "Unable to fetch " + this.f97153d.getURL() + ". Failed with " + this.f97153d.getResponseCode() + "\n" + m78982a(this.f97153d);
        } catch (IOException e14) {
            C33940d.m100967d("get error failed ", e14);
            return e14.getMessage();
        }
    }
}
