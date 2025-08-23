package wm3;

import an3.C1440o;
import android.content.Context;
import android.content.SharedPreferences;
import android.preference.PreferenceManager;
import java.io.IOException;
import sm3.InterfaceC69396l;
import zm3.C88016c0;
import zm3.C88042t;

/* compiled from: SharedPrefKeysetWriter.java */
/* renamed from: wm3.e */
/* loaded from: classes10.dex */
public final class C80066e implements InterfaceC69396l {

    /* renamed from: a */
    public final SharedPreferences.Editor f330748a;

    /* renamed from: b */
    public final String f330749b;

    public C80066e(Context context, String str, String str2) {
        if (str == null) {
            throw new IllegalArgumentException("keysetName cannot be null");
        }
        this.f330749b = str;
        Context applicationContext = context.getApplicationContext();
        if (str2 == null) {
            this.f330748a = PreferenceManager.getDefaultSharedPreferences(applicationContext).edit();
        } else {
            this.f330748a = applicationContext.getSharedPreferences(str2, 0).edit();
        }
    }

    @Override // sm3.InterfaceC69396l
    /* renamed from: a */
    public void mo216725a(C88016c0 c88016c0) throws IOException {
        if (!this.f330748a.putString(this.f330749b, C1440o.m4570b(c88016c0.toByteArray())).commit()) {
            throw new IOException("Failed to write to SharedPreferences");
        }
    }

    @Override // sm3.InterfaceC69396l
    /* renamed from: b */
    public void mo216726b(C88042t c88042t) throws IOException {
        if (!this.f330748a.putString(this.f330749b, C1440o.m4570b(c88042t.toByteArray())).commit()) {
            throw new IOException("Failed to write to SharedPreferences");
        }
    }
}
