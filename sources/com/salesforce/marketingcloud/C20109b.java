package com.salesforce.marketingcloud;

import android.annotation.SuppressLint;
import androidx.annotation.NonNull;
import com.salesforce.marketingcloud.C20167k;
import com.salesforce.marketingcloud.storage.C20303d;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import org.json.JSONException;
import org.json.JSONObject;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.b */
/* loaded from: classes11.dex */
public class C20109b implements InterfaceC20119d, C20167k.e {

    /* renamed from: i */
    public static final int f68420i = 0;

    /* renamed from: j */
    public static final int f68421j = 1;

    /* renamed from: k */
    public static final int f68422k = 2;

    /* renamed from: l */
    public static final int f68423l = 4;

    /* renamed from: m */
    public static final int f68424m = 8;

    /* renamed from: n */
    public static final int f68425n = 16;

    /* renamed from: o */
    public static final int f68426o = 32;

    /* renamed from: p */
    public static final int f68427p = 64;

    /* renamed from: q */
    public static final int f68428q = 128;

    /* renamed from: r */
    public static final int f68429r = 256;

    /* renamed from: s */
    public static final int f68430s = 512;

    /* renamed from: t */
    public static final int f68431t = 1024;

    /* renamed from: u */
    public static final int f68432u = 2048;

    /* renamed from: v */
    public static final int f68433v = 4096;

    /* renamed from: w */
    private static final int f68434w = 1;

    /* renamed from: d */
    private final C20303d f68435d;

    /* renamed from: e */
    private final C20167k f68436e;

    /* renamed from: f */
    private b f68437f;

    /* renamed from: g */
    private c f68438g;

    /* renamed from: h */
    private c f68439h;

    @Retention(RetentionPolicy.SOURCE)
    /* renamed from: com.salesforce.marketingcloud.b$a */
    public @interface a {
    }

    /* renamed from: com.salesforce.marketingcloud.b$b */
    public interface b {
        /* renamed from: a */
        void mo57556a(int i14);
    }

    /* renamed from: com.salesforce.marketingcloud.b$c */
    public enum c {
        RTBF(8191),
        ROP(8190),
        DNT(1888),
        NONE(0),
        NO_BEACON(64),
        NO_GEOFENCE(32),
        NO_LOCATION(96);


        /* renamed from: a */
        public final int f68448a;

        c(int i14) {
            this.f68448a = i14;
        }

        /* renamed from: a */
        public static c m57750a(String str) {
            try {
                return valueOf(str);
            } catch (Exception unused) {
                return NONE;
            }
        }
    }

    public C20109b(C20167k c20167k, C20303d c20303d) {
        this.f68436e = c20167k;
        this.f68435d = c20303d;
        c cVarM57745b = m57745b(c20303d);
        this.f68439h = cVarM57745b;
        if (cVarM57745b != c.RTBF) {
            c20167k.m58169a(C20167k.d.blocked, this);
        }
    }

    /* renamed from: a */
    public static boolean m57744a(int i14, int i15) {
        return (i14 & i15) == i15;
    }

    /* renamed from: b */
    private static c m57745b(@NonNull C20303d c20303d) {
        String strM58751a = c20303d.m58751a((String) null);
        return strM58751a != null ? c.m57750a(strM58751a) : c.NONE;
    }

    /* renamed from: c */
    public static boolean m57747c(int i14, int i15) {
        if (m57746b(i14, i15)) {
            return false;
        }
        switch (i15) {
            case 2:
            case 256:
            case 512:
            case 2048:
                if (c.ROP.f68448a != i14) {
                }
                break;
            case 4:
            case 8:
            case 16:
            case 32:
            case 64:
            case 128:
            case 4096:
                break;
        }
        return false;
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20119d
    @NonNull
    public String componentName() {
        return "ControlChannel";
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20119d
    public JSONObject componentState() {
        try {
            return new JSONObject().put("flag", this.f68439h.name());
        } catch (JSONException unused) {
            return null;
        }
    }

    @Override // com.salesforce.marketingcloud.C20167k.e
    public void onSyncReceived(@NonNull C20167k.d dVar, @NonNull JSONObject jSONObject) {
        if (dVar == C20167k.d.blocked && jSONObject.optInt("version", -1) == 1) {
            try {
                m57743a(jSONObject.getJSONObject("items").getInt("blocked"));
            } catch (JSONException e14) {
                C20144g.m57928b(MarketingCloudSdk.f68143u, e14, "Failed to parse [blocked] sync data.", new Object[0]);
            }
        }
    }

    @Override // com.salesforce.marketingcloud.InterfaceC20119d
    public void tearDown(boolean z14) {
        this.f68436e.m58169a(C20167k.d.blocked, (C20167k.e) null);
        this.f68437f = null;
    }

    /* renamed from: b */
    public static boolean m57746b(int i14, int i15) {
        return !m57744a(i14, i15);
    }

    /* renamed from: a */
    public int m57748a() {
        return this.f68439h.f68448a;
    }

    /* renamed from: a */
    public static int m57742a(@NonNull C20303d c20303d) {
        return m57745b(c20303d).f68448a;
    }

    /* renamed from: a */
    private synchronized void m57743a(int i14) {
        try {
            c cVar = c.RTBF;
            if (!m57744a(i14, cVar.f68448a)) {
                cVar = c.ROP;
                if (!m57744a(i14, cVar.f68448a)) {
                    cVar = c.DNT;
                    if (!m57744a(i14, cVar.f68448a)) {
                        cVar = c.NONE;
                    }
                }
            }
            C20144g.m57934d(MarketingCloudSdk.f68143u, "Control Channel blocked value %d received", Integer.valueOf(i14));
            this.f68435d.m58753b(cVar.name());
            if (cVar != this.f68439h) {
                b bVar = this.f68437f;
                if (bVar != null) {
                    this.f68439h = cVar;
                    bVar.mo57556a(cVar.f68448a);
                } else {
                    this.f68438g = cVar;
                }
            }
        } catch (Throwable th4) {
            throw th4;
        }
    }

    /* renamed from: a */
    public synchronized void m57749a(b bVar) {
        c cVar;
        this.f68437f = bVar;
        if (bVar != null && (cVar = this.f68438g) != null) {
            this.f68439h = cVar;
            this.f68438g = null;
            bVar.mo57556a(cVar.f68448a);
        }
    }
}
