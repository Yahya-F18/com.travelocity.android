package com.onetrust.otpublishers.headless.p157UI.mobiledatautils;

import android.content.Context;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19639a;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19643c;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19646d0;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19648f;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19654l;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19655m;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19667y;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.onetrust.otpublishers.headless.UI.mobiledatautils.g */
/* loaded from: classes11.dex */
public class C19831g {

    /* renamed from: a */
    public JSONObject f66313a;

    /* renamed from: b */
    public C19646d0 f66314b;

    /* renamed from: c */
    public C19667y f66315c;

    /* renamed from: d */
    public C19643c f66316d;

    /* renamed from: e */
    public C19643c f66317e;

    /* renamed from: f */
    public C19639a f66318f;

    /* renamed from: g */
    public C19648f f66319g;

    /* renamed from: h */
    public String f66320h;

    /* renamed from: i */
    public String f66321i;

    /* renamed from: j */
    public String f66322j;

    /* renamed from: k */
    public String f66323k;

    /* renamed from: l */
    public String f66324l;

    /* renamed from: m */
    public String f66325m;

    /* renamed from: n */
    public String f66326n;

    /* renamed from: o */
    public String f66327o;

    /* renamed from: p */
    public String f66328p;

    /* renamed from: q */
    public Context f66329q;

    /* renamed from: r */
    public String f66330r = "";

    @NonNull
    /* renamed from: d */
    public static String m56075d(@NonNull String str, String str2, JSONObject jSONObject) {
        return (C19598b.m55455u(str2) || str2 == null) ? !C19598b.m55455u(str) ? jSONObject.optString(str) : "" : str2;
    }

    @NonNull
    /* renamed from: e */
    public static String m56076e(@NonNull JSONObject jSONObject, String str, @NonNull String str2) {
        if (!C19598b.m55455u(str) && str != null) {
            return str;
        }
        try {
            return jSONObject.getString(str2);
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "VLDataConfig", "error while applying header text color" + e14.getMessage());
            return "";
        }
    }

    @NonNull
    /* renamed from: a */
    public C19639a m56077a(@NonNull C19639a c19639a, String str) {
        C19639a c19639a2 = new C19639a();
        if (!C19598b.m55455u(c19639a.f65236b)) {
            c19639a2.f65236b = c19639a.f65236b;
        }
        if (!C19598b.m55455u(c19639a.f65243i)) {
            c19639a2.f65243i = c19639a.f65243i;
        }
        if (!C19598b.m55455u(c19639a.f65237c)) {
            c19639a2.f65237c = c19639a.f65237c;
        }
        if (!C19598b.m55455u(c19639a.f65238d)) {
            c19639a2.f65238d = c19639a.f65238d;
        }
        if (!C19598b.m55455u(c19639a.f65240f)) {
            c19639a2.f65240f = c19639a.f65240f;
        }
        c19639a2.f65241g = C19598b.m55455u(c19639a.f65241g) ? "0" : c19639a.f65241g;
        if (!C19598b.m55455u(c19639a.f65239e)) {
            str = c19639a.f65239e;
        }
        if (!C19598b.m55455u(str)) {
            c19639a2.f65239e = str;
        }
        c19639a2.f65235a = C19598b.m55455u(c19639a.f65235a) ? "#2D6B6767" : c19639a.f65235a;
        c19639a2.f65242h = C19598b.m55455u(c19639a.f65242h) ? "20" : c19639a.f65242h;
        c19639a2.f65244j = c19639a.f65244j;
        return c19639a2;
    }

    @NonNull
    /* renamed from: b */
    public C19643c m56078b(@NonNull JSONObject jSONObject, @NonNull C19643c c19643c, @NonNull String str, boolean z14) {
        C19643c c19643c2 = new C19643c();
        C19655m c19655m = c19643c.f65260a;
        c19643c2.f65260a = c19655m;
        c19643c2.f65262c = m56076e(jSONObject, c19643c.f65262c, "PcTextColor");
        if (!C19598b.m55455u(c19655m.f65321b)) {
            c19643c2.f65260a.f65321b = c19655m.f65321b;
        }
        if (!C19598b.m55455u(c19643c.f65261b)) {
            c19643c2.f65261b = c19643c.f65261b;
        }
        if (!z14) {
            c19643c2.f65264e = m56075d(str, c19643c.f65264e, jSONObject);
        }
        return c19643c2;
    }

    @NonNull
    /* renamed from: c */
    public C19648f m56079c(@NonNull C19648f c19648f, @NonNull String str) {
        C19648f c19648f2 = new C19648f();
        C19655m c19655m = c19648f.f65298a;
        c19648f2.f65298a = c19655m;
        c19648f2.f65304g = m56075d(str, c19648f.mo55574a(), this.f66313a);
        if (!C19598b.m55455u(c19655m.f65321b)) {
            c19648f2.f65298a.f65321b = c19655m.f65321b;
        }
        c19648f2.f65300c = m56076e(this.f66313a, c19648f.mo55576c(), "PcButtonTextColor");
        c19648f2.f65299b = m56076e(this.f66313a, c19648f.f65299b, "PcButtonColor");
        if (!C19598b.m55455u(c19648f.f65301d)) {
            c19648f2.f65301d = c19648f.f65301d;
        }
        if (!C19598b.m55455u(c19648f.f65303f)) {
            c19648f2.f65303f = c19648f.f65303f;
        }
        if (!C19598b.m55455u(c19648f.f65302e)) {
            c19648f2.f65302e = c19648f.f65302e;
        }
        return c19648f2;
    }

    /* renamed from: f */
    public final void m56080f() {
        C19654l c19654l = this.f66314b.f65297t;
        if (this.f66313a.has("PCenterVendorListFilterAria")) {
            c19654l.f65317a = this.f66313a.optString("PCenterVendorListFilterAria");
        }
        if (this.f66313a.has("PCVendorListFilterUnselectedAriaLabel")) {
            c19654l.f65319c = this.f66313a.optString("PCVendorListFilterUnselectedAriaLabel");
        }
        if (this.f66313a.has("PCVendorListFilterSelectedAriaLabel")) {
            c19654l.f65318b = this.f66313a.optString("PCVendorListFilterSelectedAriaLabel");
        }
        if (this.f66313a.has("PCenterVendorListSearch")) {
            this.f66314b.f65291n.f65243i = this.f66313a.optString("PCenterVendorListSearch");
        }
    }
}
