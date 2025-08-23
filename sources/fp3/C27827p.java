package fp3;

import android.content.Context;
import com.google.firebase.remoteconfig.internal.C19410b;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: ConfigStorageClient.java */
/* renamed from: fp3.p */
/* loaded from: classes10.dex */
public class C27827p {

    /* renamed from: c */
    public static final Map<String, C27827p> f103021c = new HashMap();

    /* renamed from: a */
    public final Context f103022a;

    /* renamed from: b */
    public final String f103023b;

    public C27827p(Context context, String str) {
        this.f103022a = context;
        this.f103023b = str;
    }

    /* renamed from: c */
    public static synchronized C27827p m82934c(Context context, String str) {
        Map<String, C27827p> map;
        try {
            map = f103021c;
            if (!map.containsKey(str)) {
                map.put(str, new C27827p(context, str));
            }
        } catch (Throwable th4) {
            throw th4;
        }
        return map.get(str);
    }

    /* renamed from: a */
    public synchronized Void m82935a() {
        this.f103022a.deleteFile(this.f103023b);
        return null;
    }

    /* renamed from: b */
    public String m82936b() {
        return this.f103023b;
    }

    /* renamed from: d */
    public synchronized C19410b m82937d() throws IOException {
        FileInputStream fileInputStreamOpenFileInput;
        Throwable th4;
        try {
            fileInputStreamOpenFileInput = this.f103022a.openFileInput(this.f103023b);
        } catch (FileNotFoundException | JSONException unused) {
            fileInputStreamOpenFileInput = null;
        } catch (Throwable th5) {
            fileInputStreamOpenFileInput = null;
            th4 = th5;
        }
        try {
            int iAvailable = fileInputStreamOpenFileInput.available();
            byte[] bArr = new byte[iAvailable];
            fileInputStreamOpenFileInput.read(bArr, 0, iAvailable);
            C19410b c19410bM53751b = C19410b.m53751b(new JSONObject(new String(bArr, "UTF-8")));
            fileInputStreamOpenFileInput.close();
            return c19410bM53751b;
        } catch (FileNotFoundException | JSONException unused2) {
            if (fileInputStreamOpenFileInput != null) {
                fileInputStreamOpenFileInput.close();
            }
            return null;
        } catch (Throwable th6) {
            th4 = th6;
            if (fileInputStreamOpenFileInput != null) {
                fileInputStreamOpenFileInput.close();
            }
            throw th4;
        }
    }

    /* renamed from: e */
    public synchronized Void m82938e(C19410b c19410b) throws IOException {
        FileOutputStream fileOutputStreamOpenFileOutput = this.f103022a.openFileOutput(this.f103023b, 0);
        try {
            fileOutputStreamOpenFileOutput.write(c19410b.toString().getBytes("UTF-8"));
        } finally {
            fileOutputStreamOpenFileOutput.close();
        }
        return null;
    }
}
