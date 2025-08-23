package vn3;

import android.text.TextUtils;
import io.ably.lib.http.HttpConstants;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import kn3.C40948g;
import nn3.C55732z;
import on3.C57977f;
import org.json.JSONObject;
import sn3.C69420a;
import sn3.C69421b;
import sn3.C69422c;

/* compiled from: DefaultSettingsSpiCall.java */
/* renamed from: vn3.c */
/* loaded from: classes10.dex */
public class C78114c implements InterfaceC78123l {

    /* renamed from: a */
    public final String f320002a;

    /* renamed from: b */
    public final C69421b f320003b;

    /* renamed from: c */
    public final C40948g f320004c;

    public C78114c(String str, C69421b c69421b) {
        this(str, c69421b, C40948g.m122788f());
    }

    @Override // vn3.InterfaceC78123l
    /* renamed from: a */
    public JSONObject mo245409a(C78122k c78122k, boolean z14) {
        C57977f.m181330d();
        if (!z14) {
            throw new RuntimeException("An invalid data collection token was used.");
        }
        try {
            Map<String, String> mapM245414f = m245414f(c78122k);
            C69420a c69420aM245410b = m245410b(m245412d(mapM245414f), c78122k);
            this.f320004c.m122790b("Requesting settings from " + this.f320002a);
            this.f320004c.m122796i("Settings query params were: " + mapM245414f);
            return m245415g(c69420aM245410b.m216807c());
        } catch (IOException e14) {
            this.f320004c.m122793e("Settings request failed.", e14);
            return null;
        }
    }

    /* renamed from: b */
    public final C69420a m245410b(C69420a c69420a, C78122k c78122k) {
        m245411c(c69420a, "X-CRASHLYTICS-GOOGLE-APP-ID", c78122k.f320035a);
        m245411c(c69420a, "X-CRASHLYTICS-API-CLIENT-TYPE", "android");
        m245411c(c69420a, "X-CRASHLYTICS-API-CLIENT-VERSION", C55732z.m173866n());
        m245411c(c69420a, HttpConstants.Headers.ACCEPT, HttpConstants.ContentTypes.JSON);
        m245411c(c69420a, "X-CRASHLYTICS-DEVICE-MODEL", c78122k.f320036b);
        m245411c(c69420a, "X-CRASHLYTICS-OS-BUILD-VERSION", c78122k.f320037c);
        m245411c(c69420a, "X-CRASHLYTICS-OS-DISPLAY-VERSION", c78122k.f320038d);
        m245411c(c69420a, "X-CRASHLYTICS-INSTALLATION-ID", c78122k.f320039e.mo173766a().mo173682c());
        return c69420a;
    }

    /* renamed from: c */
    public final void m245411c(C69420a c69420a, String str, String str2) {
        if (str2 != null) {
            c69420a.m216808d(str, str2);
        }
    }

    /* renamed from: d */
    public C69420a m245412d(Map<String, String> map) {
        return this.f320003b.m216810a(this.f320002a, map).m216808d("User-Agent", "Crashlytics Android SDK/" + C55732z.m173866n()).m216808d("X-CRASHLYTICS-DEVELOPER-TOKEN", "470fa2b4ae81cd56ecbcda9735803434cec591fa");
    }

    /* renamed from: e */
    public final JSONObject m245413e(String str) {
        try {
            return new JSONObject(str);
        } catch (Exception e14) {
            this.f320004c.m122799l("Failed to parse settings JSON from " + this.f320002a, e14);
            this.f320004c.m122798k("Settings response " + str);
            return null;
        }
    }

    /* renamed from: f */
    public final Map<String, String> m245414f(C78122k c78122k) {
        HashMap map = new HashMap();
        map.put("build_version", c78122k.f320042h);
        map.put("display_version", c78122k.f320041g);
        map.put("source", Integer.toString(c78122k.f320043i));
        String str = c78122k.f320040f;
        if (!TextUtils.isEmpty(str)) {
            map.put("instance", str);
        }
        return map;
    }

    /* renamed from: g */
    public JSONObject m245415g(C69422c c69422c) {
        int iM216812b = c69422c.m216812b();
        this.f320004c.m122796i("Settings response code was: " + iM216812b);
        if (m245416h(iM216812b)) {
            return m245413e(c69422c.m216811a());
        }
        this.f320004c.m122792d("Settings request failed; (status: " + iM216812b + ") from " + this.f320002a);
        return null;
    }

    /* renamed from: h */
    public boolean m245416h(int i14) {
        return i14 == 200 || i14 == 201 || i14 == 202 || i14 == 203;
    }

    public C78114c(String str, C69421b c69421b, C40948g c40948g) {
        if (str == null) {
            throw new IllegalArgumentException("url must not be null.");
        }
        this.f320004c = c40948g;
        this.f320003b = c69421b;
        this.f320002a = str;
    }
}
