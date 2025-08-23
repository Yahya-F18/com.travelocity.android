package jo3;

import androidx.annotation.NonNull;
import com.expedia.offline.events.ConstantsKt;
import com.google.firebase.FirebaseApp;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import okhttp3.internal.http2.Http2;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: PersistedInstallation.java */
/* renamed from: jo3.c */
/* loaded from: classes10.dex */
public class C37721c {

    /* renamed from: a */
    public File f144801a;

    /* renamed from: b */
    @NonNull
    public final FirebaseApp f144802b;

    /* compiled from: PersistedInstallation.java */
    /* renamed from: jo3.c$a */
    public enum a {
        ATTEMPT_MIGRATION,
        NOT_GENERATED,
        UNREGISTERED,
        REGISTERED,
        REGISTER_ERROR
    }

    public C37721c(@NonNull FirebaseApp firebaseApp) {
        this.f144802b = firebaseApp;
    }

    /* renamed from: a */
    public final File m112907a() {
        if (this.f144801a == null) {
            synchronized (this) {
                try {
                    if (this.f144801a == null) {
                        this.f144801a = new File(this.f144802b.m53256k().getFilesDir(), "PersistedInstallation." + this.f144802b.m53259p() + ".json");
                    }
                } finally {
                }
            }
        }
        return this.f144801a;
    }

    @NonNull
    /* renamed from: b */
    public AbstractC37722d m112908b(@NonNull AbstractC37722d abstractC37722d) throws JSONException, IOException {
        File fileCreateTempFile;
        try {
            JSONObject jSONObject = new JSONObject();
            jSONObject.put("Fid", abstractC37722d.mo112884d());
            jSONObject.put(ConstantsKt.STATUS, abstractC37722d.mo112887g().ordinal());
            jSONObject.put("AuthToken", abstractC37722d.mo112882b());
            jSONObject.put("RefreshToken", abstractC37722d.mo112886f());
            jSONObject.put("TokenCreationEpochInSecs", abstractC37722d.mo112888h());
            jSONObject.put("ExpiresInSecs", abstractC37722d.mo112883c());
            jSONObject.put("FisError", abstractC37722d.mo112885e());
            fileCreateTempFile = File.createTempFile("PersistedInstallation", "tmp", this.f144802b.m53256k().getFilesDir());
            FileOutputStream fileOutputStream = new FileOutputStream(fileCreateTempFile);
            fileOutputStream.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStream.close();
        } catch (IOException | JSONException unused) {
        }
        if (fileCreateTempFile.renameTo(m112907a())) {
            return abstractC37722d;
        }
        throw new IOException("unable to rename the tmpfile to PersistedInstallation");
    }

    /* renamed from: c */
    public final JSONObject m112909c() throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[Http2.INITIAL_MAX_FRAME_SIZE];
        try {
            FileInputStream fileInputStream = new FileInputStream(m112907a());
            while (true) {
                try {
                    int i14 = fileInputStream.read(bArr, 0, Http2.INITIAL_MAX_FRAME_SIZE);
                    if (i14 < 0) {
                        JSONObject jSONObject = new JSONObject(byteArrayOutputStream.toString());
                        fileInputStream.close();
                        return jSONObject;
                    }
                    byteArrayOutputStream.write(bArr, 0, i14);
                } catch (Throwable th4) {
                    try {
                        fileInputStream.close();
                    } catch (Throwable th5) {
                        th4.addSuppressed(th5);
                    }
                    throw th4;
                }
            }
        } catch (IOException | JSONException unused) {
            return new JSONObject();
        }
    }

    @NonNull
    /* renamed from: d */
    public AbstractC37722d m112910d() throws IOException {
        JSONObject jSONObjectM112909c = m112909c();
        String strOptString = jSONObjectM112909c.optString("Fid", null);
        int iOptInt = jSONObjectM112909c.optInt(ConstantsKt.STATUS, a.ATTEMPT_MIGRATION.ordinal());
        String strOptString2 = jSONObjectM112909c.optString("AuthToken", null);
        String strOptString3 = jSONObjectM112909c.optString("RefreshToken", null);
        long jOptLong = jSONObjectM112909c.optLong("TokenCreationEpochInSecs", 0L);
        long jOptLong2 = jSONObjectM112909c.optLong("ExpiresInSecs", 0L);
        return AbstractC37722d.m112912a().mo112893d(strOptString).mo112896g(a.values()[iOptInt]).mo112891b(strOptString2).mo112895f(strOptString3).mo112897h(jOptLong).mo112892c(jOptLong2).mo112894e(jSONObjectM112909c.optString("FisError", null)).mo112890a();
    }
}
