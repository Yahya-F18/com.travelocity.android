package wm3;

import an3.C1440o;
import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import com.google.crypto.tink.shaded.protobuf.C19262p;
import java.io.CharConversionException;
import java.io.FileNotFoundException;
import java.io.IOException;
import sm3.InterfaceC69395k;
import zm3.C88016c0;
import zm3.C88042t;

/* compiled from: SharedPrefKeysetReader.java */
/* renamed from: wm3.d */
/* loaded from: classes10.dex */
public final class C80065d implements InterfaceC69395k {

    /* renamed from: a */
    public final SharedPreferences f330746a;

    /* renamed from: b */
    public final String f330747b;

    public C80065d(Context context, String str, String str2) throws IOException {
        if (str == null) {
            throw new IllegalArgumentException("keysetName cannot be null");
        }
        this.f330747b = str;
        Context applicationContext = context.getApplicationContext();
        if (str2 == null) {
            this.f330746a = PreferenceManager.getDefaultSharedPreferences(applicationContext);
        } else {
            this.f330746a = applicationContext.getSharedPreferences(str2, 0);
        }
    }

    @Override // sm3.InterfaceC69395k
    /* renamed from: a */
    public C88042t mo216724a() throws IOException {
        return C88042t.m277058H(m252884b(), C19262p.m52943b());
    }

    /* renamed from: b */
    public final byte[] m252884b() throws IOException {
        try {
            String string = this.f330746a.getString(this.f330747b, null);
            if (string != null) {
                return C1440o.m4569a(string);
            }
            throw new FileNotFoundException(String.format("can't read keyset; the pref value %s does not exist", this.f330747b));
        } catch (ClassCastException | IllegalArgumentException unused) {
            throw new CharConversionException(String.format("can't read keyset; the pref value %s is not a valid hex string", this.f330747b));
        }
    }

    @Override // sm3.InterfaceC69395k
    public C88016c0 read() throws IOException {
        return C88016c0.m276821M(m252884b(), C19262p.m52943b());
    }
}
