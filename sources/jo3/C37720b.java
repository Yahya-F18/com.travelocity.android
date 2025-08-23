package jo3;

import android.content.SharedPreferences;
import android.util.Base64;
import android.util.Log;
import androidx.annotation.NonNull;
import com.expedia.bookings.data.SuggestionResultType;
import com.google.android.gms.stats.CodePackage;
import com.google.firebase.FirebaseApp;
import java.security.KeyFactory;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.PublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: IidStore.java */
/* renamed from: jo3.b */
/* loaded from: classes10.dex */
public class C37720b {

    /* renamed from: c */
    public static final String[] f144798c = {"*", "FCM", CodePackage.GCM, ""};

    /* renamed from: a */
    public final SharedPreferences f144799a;

    /* renamed from: b */
    public final String f144800b;

    public C37720b(@NonNull FirebaseApp firebaseApp) {
        this.f144799a = firebaseApp.m53256k().getSharedPreferences("com.google.android.gms.appid", 0);
        this.f144800b = m112898b(firebaseApp);
    }

    /* renamed from: b */
    public static String m112898b(FirebaseApp firebaseApp) {
        String strM53352d = firebaseApp.m53258o().m53352d();
        if (strM53352d != null) {
            return strM53352d;
        }
        String strM53351c = firebaseApp.m53258o().m53351c();
        if (!strM53351c.startsWith("1:") && !strM53351c.startsWith("2:")) {
            return strM53351c;
        }
        String[] strArrSplit = strM53351c.split(":");
        if (strArrSplit.length != 4) {
            return null;
        }
        String str = strArrSplit[1];
        if (str.isEmpty()) {
            return null;
        }
        return str;
    }

    /* renamed from: c */
    public static String m112899c(@NonNull PublicKey publicKey) {
        try {
            byte[] bArrDigest = MessageDigest.getInstance("SHA1").digest(publicKey.getEncoded());
            bArrDigest[0] = (byte) (((bArrDigest[0] & 15) + 112) & SuggestionResultType.REGION);
            return Base64.encodeToString(bArrDigest, 0, 8, 11);
        } catch (NoSuchAlgorithmException unused) {
            Log.w("ContentValues", "Unexpected error, device missing required algorithms");
            return null;
        }
    }

    /* renamed from: a */
    public final String m112900a(@NonNull String str, @NonNull String str2) {
        return "|T|" + str + "|" + str2;
    }

    /* renamed from: d */
    public final String m112901d(String str) {
        try {
            return new JSONObject(str).getString("token");
        } catch (JSONException unused) {
            return null;
        }
    }

    /* renamed from: e */
    public final PublicKey m112902e(String str) {
        try {
            return KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str, 8)));
        } catch (IllegalArgumentException | NoSuchAlgorithmException | InvalidKeySpecException e14) {
            Log.w("ContentValues", "Invalid key stored " + e14);
            return null;
        }
    }

    /* renamed from: f */
    public String m112903f() {
        synchronized (this.f144799a) {
            try {
                String strM112904g = m112904g();
                if (strM112904g != null) {
                    return strM112904g;
                }
                return m112905h();
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: g */
    public final String m112904g() {
        String string;
        synchronized (this.f144799a) {
            string = this.f144799a.getString("|S|id", null);
        }
        return string;
    }

    /* renamed from: h */
    public final String m112905h() {
        synchronized (this.f144799a) {
            try {
                String string = this.f144799a.getString("|S||P|", null);
                if (string == null) {
                    return null;
                }
                PublicKey publicKeyM112902e = m112902e(string);
                if (publicKeyM112902e == null) {
                    return null;
                }
                return m112899c(publicKeyM112902e);
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: i */
    public String m112906i() {
        synchronized (this.f144799a) {
            try {
                for (String str : f144798c) {
                    String string = this.f144799a.getString(m112900a(this.f144800b, str), null);
                    if (string != null && !string.isEmpty()) {
                        if (string.startsWith("{")) {
                            string = m112901d(string);
                        }
                        return string;
                    }
                }
                return null;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }
}
