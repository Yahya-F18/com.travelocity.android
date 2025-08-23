package com.onetrust.otpublishers.headless.p157UI.mobiledatautils;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Helper.C19573z;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration;
import com.onetrust.otpublishers.headless.Public.OTPublishersHeadlessSDK;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19633e;
import com.onetrust.otpublishers.headless.p157UI.Helper.C19638j;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19642b0;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19643c;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19648f;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19650h;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19655m;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19657o;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19658p;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19664v;
import com.onetrust.otpublishers.headless.p157UI.UIProperty.C19666x;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.onetrust.otpublishers.headless.UI.mobiledatautils.d */
/* loaded from: classes11.dex */
public class C19828d {

    /* renamed from: A */
    public String f66254A;

    /* renamed from: B */
    public C19643c f66255B;

    /* renamed from: C */
    public C19643c f66256C;

    /* renamed from: D */
    public C19643c f66257D;

    /* renamed from: E */
    public C19643c f66258E;

    /* renamed from: F */
    public C19643c f66259F;

    /* renamed from: G */
    public String f66260G;

    /* renamed from: H */
    public String f66261H;

    /* renamed from: J */
    public boolean f66263J;

    /* renamed from: M */
    public String f66266M;

    /* renamed from: N */
    public String f66267N;

    /* renamed from: O */
    public String f66268O;

    /* renamed from: a */
    public C19633e f66269a;

    /* renamed from: b */
    public C19633e f66270b;

    /* renamed from: c */
    public C19826b f66271c;

    /* renamed from: d */
    public JSONObject f66272d;

    /* renamed from: e */
    public C19633e f66273e;

    /* renamed from: f */
    public C19633e f66274f;

    /* renamed from: g */
    public C19633e f66275g;

    /* renamed from: h */
    public C19633e f66276h;

    /* renamed from: i */
    public C19633e f66277i;

    /* renamed from: j */
    public C19633e f66278j;

    /* renamed from: k */
    public C19633e f66279k;

    /* renamed from: l */
    public C19633e f66280l;

    /* renamed from: m */
    public C19633e f66281m;

    /* renamed from: n */
    public C19633e f66282n;

    /* renamed from: o */
    public boolean f66283o;

    /* renamed from: q */
    public String f66285q;

    /* renamed from: r */
    public String f66286r;

    /* renamed from: s */
    public String f66287s;

    /* renamed from: t */
    public String f66288t;

    /* renamed from: u */
    public C19666x f66289u;

    /* renamed from: v */
    public C19664v f66290v;

    /* renamed from: w */
    public C19633e f66291w;

    /* renamed from: x */
    public C19633e f66292x;

    /* renamed from: y */
    public C19633e f66293y;

    /* renamed from: z */
    public String f66294z;

    /* renamed from: p */
    public JSONArray f66284p = new JSONArray();

    /* renamed from: I */
    public String f66262I = "";

    /* renamed from: K */
    public boolean f66264K = true;

    /* renamed from: L */
    public boolean f66265L = false;

    /* renamed from: b */
    public static C19666x m56041b(@NonNull JSONObject jSONObject, @NonNull C19666x c19666x) {
        C19643c c19643c = c19666x.f65410k;
        if (C19598b.m55455u(c19643c.f65264e) && !C19598b.m55455u(jSONObject.optString("MainText"))) {
            c19643c.f65264e = jSONObject.optString("MainText");
            c19643c.f65263d = String.valueOf(true);
            c19666x.f65410k = c19643c;
        }
        C19643c c19643c2 = c19666x.f65411l;
        if (C19598b.m55455u(c19643c2.f65264e) && !C19598b.m55455u(jSONObject.optString("MainInfoText"))) {
            c19643c2.f65264e = jSONObject.optString("MainInfoText");
            c19643c2.f65263d = String.valueOf(true);
            c19666x.f65411l = c19643c2;
        }
        C19658p c19658p = c19666x.f65388A;
        if (C19598b.m55455u(c19658p.m55664a()) && !C19598b.m55455u(jSONObject.optString("OptanonLogo"))) {
            c19658p.f65331b = jSONObject.optString("OptanonLogo");
            c19666x.f65388A = c19658p;
        }
        C19657o c19657o = c19666x.f65391D;
        if (!C19598b.m55455u(jSONObject.optString("AboutText")) && C19598b.m55455u(c19657o.f65325a.f65264e)) {
            c19657o.f65325a.f65264e = jSONObject.optString("AboutText");
            c19657o.f65325a.f65263d = String.valueOf(true);
            if (C19598b.m55455u(c19657o.f65326b)) {
                c19657o.f65326b = jSONObject.optString("AboutLink");
            }
            c19666x.f65391D = c19657o;
        }
        c19666x.f65421v.f65263d = String.valueOf(true);
        C19657o c19657o2 = c19666x.f65392E;
        if (!C19598b.m55455u(jSONObject.optString("PCenterVendorsListText")) && C19598b.m55455u(c19657o2.f65325a.f65264e)) {
            c19657o2.f65325a.f65264e = jSONObject.optString("PCenterVendorsListText");
            c19657o2.f65325a.f65263d = String.valueOf(true);
            c19666x.f65392E = c19657o2;
        }
        C19643c c19643c3 = c19666x.f65418s;
        if (C19598b.m55455u(c19643c3.f65264e) && !C19598b.m55455u(jSONObject.optString("PreferenceCenterManagePreferencesText"))) {
            c19643c3.f65264e = jSONObject.optString("PreferenceCenterManagePreferencesText");
        }
        c19643c3.f65263d = String.valueOf(true);
        c19666x.f65418s = c19643c3;
        C19648f c19648f = c19666x.f65422w;
        if (C19598b.m55455u(c19648f.mo55574a())) {
            c19648f.f65304g = jSONObject.optString("ConfirmText", "");
            c19648f.f65305h = C19598b.m55455u(jSONObject.optString("ConfirmText", "")) ? String.valueOf(false) : String.valueOf(true);
            c19666x.f65422w = c19648f;
        }
        C19648f c19648f2 = c19666x.f65423x;
        if (C19598b.m55455u(c19648f2.mo55574a())) {
            c19648f2.f65304g = jSONObject.optString("PCenterRejectAllButtonText", "");
            c19648f2.f65305h = (!jSONObject.optBoolean("PCenterShowRejectAllButton") || C19598b.m55455u(jSONObject.optString("PCenterRejectAllButtonText", ""))) ? String.valueOf(false) : String.valueOf(true);
            c19666x.f65423x = c19648f2;
        }
        C19648f c19648f3 = c19666x.f65424y;
        if (C19598b.m55455u(c19648f3.mo55574a())) {
            c19648f3.f65304g = jSONObject.optString("PreferenceCenterConfirmText", "");
        }
        c19648f3.f65305h = String.valueOf(true);
        c19666x.f65424y = c19648f3;
        return c19666x;
    }

    /* renamed from: a */
    public C19666x m56042a() {
        return this.f66289u;
    }

    /* renamed from: c */
    public final void m56043c(@NonNull Context context) {
        if (!C19598b.m55455u(this.f66289u.f65396I) && InterfaceC20301b.a.f69438p.equals(this.f66289u.f65396I)) {
            C19666x c19666x = this.f66289u;
            this.f66294z = c19666x.f65396I;
            if (!C19598b.m55455u(c19666x.f65397J) && InterfaceC20301b.a.f69438p.equals(this.f66289u.f65397J)) {
                C19666x c19666x2 = this.f66289u;
                this.f66254A = c19666x2.f65397J;
                JSONObject jSONObject = this.f66272d;
                C19643c c19643c = c19666x2.f65417r;
                C19643c c19643c2 = new C19643c();
                C19655m c19655m = c19643c.f65260a;
                c19643c2.f65260a = c19655m;
                c19643c2.f65262c = C19831g.m56076e(jSONObject, c19643c.f65262c, "PcTextColor");
                if (!C19598b.m55455u(c19655m.f65321b)) {
                    c19643c2.f65260a.f65321b = c19655m.f65321b;
                }
                if (!C19598b.m55455u(c19643c.f65261b)) {
                    c19643c2.f65261b = c19643c.f65261b;
                }
                c19643c2.f65264e = C19831g.m56075d("", c19643c.f65264e, jSONObject);
                this.f66256C = c19643c2;
            }
            JSONObject jSONObject2 = this.f66272d;
            C19643c c19643c3 = this.f66289u.f65413n;
            C19643c c19643c4 = new C19643c();
            C19655m c19655m2 = c19643c3.f65260a;
            c19643c4.f65260a = c19655m2;
            c19643c4.f65262c = C19831g.m56076e(jSONObject2, c19643c3.f65262c, "PcTextColor");
            if (!C19598b.m55455u(c19655m2.f65321b)) {
                c19643c4.f65260a.f65321b = c19655m2.f65321b;
            }
            if (!C19598b.m55455u(c19643c3.f65261b)) {
                c19643c4.f65261b = c19643c3.f65261b;
            }
            c19643c4.f65264e = C19831g.m56075d("", c19643c3.f65264e, jSONObject2);
            this.f66257D = c19643c4;
            JSONObject jSONObject3 = this.f66272d;
            C19643c c19643c5 = this.f66289u.f65412m;
            C19643c c19643c6 = new C19643c();
            C19655m c19655m3 = c19643c5.f65260a;
            c19643c6.f65260a = c19655m3;
            c19643c6.f65262c = C19831g.m56076e(jSONObject3, c19643c5.f65262c, "PcTextColor");
            if (!C19598b.m55455u(c19655m3.f65321b)) {
                c19643c6.f65260a.f65321b = c19655m3.f65321b;
            }
            if (!C19598b.m55455u(c19643c5.f65261b)) {
                c19643c6.f65261b = c19643c5.f65261b;
            }
            c19643c6.f65264e = C19831g.m56075d("", c19643c5.f65264e, jSONObject3);
            this.f66255B = c19643c6;
            this.f66263J = this.f66289u.f65399L;
        }
        if (C19598b.m55455u(this.f66289u.f65398K) || !InterfaceC20301b.a.f69438p.equals(this.f66289u.f65398K)) {
            return;
        }
        this.f66260G = this.f66289u.f65398K;
        String string = new C19593d(context, "OTT_DEFAULT_USER").m55392a().getString("OTT_LAST_GIVEN_CONSENT", "0");
        m56047g((C19598b.m55455u(string) ? 0L : Long.parseLong(string)) != 0 ? this.f66289u.f65415p : this.f66289u.f65416q);
    }

    /* renamed from: d */
    public void m56044d(@NonNull TextView textView, OTConfiguration oTConfiguration) {
        Typeface typeface;
        Typeface otTypeFaceMap;
        C19666x c19666x = this.f66289u;
        if (c19666x == null || !c19666x.f65408i) {
            textView.setVisibility(8);
            return;
        }
        textView.setVisibility(0);
        C19643c c19643c = this.f66289u.f65411l;
        textView.setTextColor(Color.parseColor(c19643c.f65262c));
        String str = c19643c.f65260a.f65321b;
        if (str != null) {
            textView.setTextSize(Float.parseFloat(str));
        }
        C19655m c19655m = c19643c.f65260a;
        String str2 = c19655m.f65323d;
        if (C19598b.m55455u(str2) || oTConfiguration == null || (otTypeFaceMap = oTConfiguration.getOtTypeFaceMap(str2)) == null) {
            int style = c19655m.f65322c;
            if (style == -1 && (typeface = textView.getTypeface()) != null) {
                style = typeface.getStyle();
            }
            textView.setTypeface(!C19598b.m55455u(c19655m.f65320a) ? Typeface.create(c19655m.f65320a, style) : Typeface.create(textView.getTypeface(), style));
        } else {
            textView.setTypeface(otTypeFaceMap);
        }
        if (C19573z.m55314G(textView.getContext())) {
            textView.setTextAlignment(6);
        } else {
            textView.setTextAlignment(4);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:29:0x0079  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0083  */
    @android.annotation.SuppressLint({"WrongConstant"})
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public void m56045e(@androidx.annotation.NonNull android.widget.TextView r1, @androidx.annotation.NonNull com.onetrust.otpublishers.headless.p157UI.UIProperty.C19643c r2, @androidx.annotation.NonNull com.onetrust.otpublishers.headless.p157UI.Helper.C19633e r3, com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration r4) {
        /*
            r0 = this;
            java.lang.String r0 = r3.mo55576c()
            boolean r0 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r0)
            if (r0 != 0) goto L16
            java.lang.String r0 = r3.mo55576c()
            int r0 = android.graphics.Color.parseColor(r0)
            r1.setTextColor(r0)
            goto L27
        L16:
            java.lang.String r0 = r2.f65262c
            boolean r0 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r0)
            if (r0 != 0) goto L27
            java.lang.String r0 = r2.f65262c
            int r0 = android.graphics.Color.parseColor(r0)
            r1.setTextColor(r0)
        L27:
            java.lang.String r0 = r3.f65225n
            com.onetrust.otpublishers.headless.p157UI.Helper.C19638j.m55600u(r1, r0)
            java.lang.String r0 = r3.f65226o
            boolean r0 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r0)
            if (r0 != 0) goto L37
            java.lang.String r0 = r3.f65226o
            goto L45
        L37:
            com.onetrust.otpublishers.headless.UI.UIProperty.m r0 = r2.f65260a
            java.lang.String r0 = r0.f65321b
            boolean r0 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r0)
            if (r0 != 0) goto L4c
            com.onetrust.otpublishers.headless.UI.UIProperty.m r0 = r2.f65260a
            java.lang.String r0 = r0.f65321b
        L45:
            float r0 = java.lang.Float.parseFloat(r0)
            r1.setTextSize(r0)
        L4c:
            com.onetrust.otpublishers.headless.UI.UIProperty.m r0 = r3.f65298a
            java.lang.String r2 = r0.f65323d
            boolean r3 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r2)
            if (r3 != 0) goto L62
            if (r4 == 0) goto L62
            android.graphics.Typeface r2 = r4.getOtTypeFaceMap(r2)
            if (r2 == 0) goto L62
            r1.setTypeface(r2)
            return
        L62:
            int r2 = r0.f65322c
            r3 = -1
            if (r2 != r3) goto L71
            android.graphics.Typeface r3 = r1.getTypeface()
            if (r3 == 0) goto L71
            int r2 = r3.getStyle()
        L71:
            java.lang.String r3 = r0.f65320a
            boolean r3 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r3)
            if (r3 != 0) goto L83
            java.lang.String r0 = r0.f65320a
            android.graphics.Typeface r0 = android.graphics.Typeface.create(r0, r2)
        L7f:
            r1.setTypeface(r0)
            return
        L83:
            android.graphics.Typeface r0 = r1.getTypeface()
            android.graphics.Typeface r0 = android.graphics.Typeface.create(r0, r2)
            goto L7f
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.p157UI.mobiledatautils.C19828d.m56045e(android.widget.TextView, com.onetrust.otpublishers.headless.UI.UIProperty.c, com.onetrust.otpublishers.headless.UI.Helper.e, com.onetrust.otpublishers.headless.Public.DataModel.OTConfiguration):void");
    }

    /* renamed from: f */
    public void m56046f(@NonNull TextView textView, @NonNull String str, String str2) {
        textView.setVisibility((InterfaceC20301b.a.f69438p.equals(str) || !C19598b.m55455u(str2)) ? 0 : 8);
    }

    /* renamed from: g */
    public final void m56047g(@NonNull C19643c c19643c) {
        JSONObject jSONObject = this.f66272d;
        C19643c c19643c2 = new C19643c();
        C19655m c19655m = c19643c.f65260a;
        c19643c2.f65260a = c19655m;
        c19643c2.f65262c = C19831g.m56076e(jSONObject, c19643c.f65262c, "PcTextColor");
        if (!C19598b.m55455u(c19655m.f65321b)) {
            c19643c2.f65260a.f65321b = c19655m.f65321b;
        }
        if (!C19598b.m55455u(c19643c.f65261b)) {
            c19643c2.f65261b = c19643c.f65261b;
        }
        c19643c2.f65264e = C19831g.m56075d("", c19643c.f65264e, jSONObject);
        this.f66258E = c19643c2;
        JSONObject jSONObject2 = this.f66272d;
        C19643c c19643c3 = this.f66289u.f65414o;
        C19643c c19643c4 = new C19643c();
        C19655m c19655m2 = c19643c3.f65260a;
        c19643c4.f65260a = c19655m2;
        c19643c4.f65262c = C19831g.m56076e(jSONObject2, c19643c3.f65262c, "PcTextColor");
        if (!C19598b.m55455u(c19655m2.f65321b)) {
            c19643c4.f65260a.f65321b = c19655m2.f65321b;
        }
        if (!C19598b.m55455u(c19643c3.f65261b)) {
            c19643c4.f65261b = c19643c3.f65261b;
        }
        c19643c4.f65264e = C19831g.m56075d("", c19643c3.f65264e, jSONObject2);
        this.f66259F = c19643c4;
    }

    /* renamed from: h */
    public final void m56048h(@NonNull C19643c c19643c, @NonNull C19633e c19633e, @NonNull String str) {
        if (c19633e == this.f66291w) {
            String strOptString = C19598b.m55455u(c19643c.f65264e) ? this.f66272d.optString("AlwaysActiveText", "") : c19643c.f65264e;
            c19633e.f65300c = this.f66271c.m56029b(c19643c.f65262c, this.f66272d.optString(str), "#3860BE", "#3860BE");
            c19633e.f65304g = strOptString;
        } else {
            c19633e.f65300c = this.f66271c.m56029b(c19643c.f65262c, this.f66272d.optString(str), "#696969", "#FFFFFF");
            c19633e.f65224m = 0;
        }
        c19633e.f65225n = (c19633e == this.f66291w && C19598b.m55455u(c19643c.f65261b)) ? "6" : this.f66271c.m56028a(c19643c.f65261b);
        C19655m c19655m = c19643c.f65260a;
        if (!C19598b.m55455u(c19655m.f65321b)) {
            c19633e.f65226o = c19655m.f65321b;
        }
        c19633e.f65298a = c19655m;
    }

    /* renamed from: i */
    public final void m56049i(@NonNull C19643c c19643c, @NonNull C19643c c19643c2, @NonNull C19633e c19633e, @NonNull String str) {
        if (c19633e == this.f66275g && !this.f66272d.optBoolean("IsIabEnabled") && "".equals(this.f66272d.optString("IabType"))) {
            c19633e.f65224m = 8;
        }
        if (c19633e == this.f66276h) {
            c19633e.f65224m = c19643c.f65265f;
        }
        c19633e.f65304g = c19643c.f65264e;
        c19633e.f65300c = this.f66271c.m56029b(c19643c2.f65262c, this.f66272d.optString(str), "#696969", "#FFFFFF");
        c19633e.f65225n = this.f66271c.m56028a(c19643c2.f65261b);
        C19655m c19655m = c19643c2.f65260a;
        if (!C19598b.m55455u(c19655m.f65321b)) {
            c19633e.f65226o = c19655m.f65321b;
        }
        c19633e.f65298a = c19655m;
    }

    /* renamed from: j */
    public final void m56050j(@NonNull C19648f c19648f, @NonNull C19633e c19633e) {
        C19655m c19655m = c19648f.f65298a;
        if (!C19598b.m55455u(c19655m.f65321b)) {
            c19633e.f65226o = c19655m.f65321b;
        }
        c19633e.f65298a = c19655m;
        String strM56029b = this.f66271c.m56029b(c19648f.mo55576c(), this.f66272d.optString("PcButtonTextColor"), "#FFFFFF", "#FFFFFF");
        String strM56029b2 = this.f66271c.m56029b(c19648f.f65299b, this.f66272d.optString("PcButtonColor"), "#6CC04A", "#80BE5A");
        if (c19633e == this.f66281m) {
            strM56029b = this.f66271c.m56029b(c19648f.mo55576c(), this.f66272d.optString("PcButtonTextColor"), "#FFFFFF", "#80BE5A");
            strM56029b2 = this.f66271c.m56029b(c19648f.f65299b, this.f66272d.optString("PcButtonColor"), "#6CC04A", "#FFFFFF");
        }
        c19633e.f65300c = strM56029b;
        c19633e.f65299b = strM56029b2;
        c19633e.f65227p = c19648f;
        if (!C19598b.m55455u(c19648f.f65301d)) {
            c19633e.f65301d = c19648f.f65301d;
        }
        c19633e.f65304g = c19648f.mo55574a();
        if (c19633e == this.f66281m) {
            c19633e.f65224m = 0;
        } else {
            c19633e.f65224m = c19648f.f65305h.equals(String.valueOf(true)) ? 0 : 8;
        }
    }

    /* renamed from: k */
    public final void m56051k(@NonNull C19650h c19650h, @NonNull C19633e c19633e, C19664v c19664v) {
        String strOptString;
        if (!C19573z.m55339y(c19650h.f65314d, false)) {
            c19633e.f65224m = 8;
            c19633e.f65228q = 8;
            c19633e.f65229r = 8;
            return;
        }
        if (!C19573z.m55339y(c19650h.f65313c, false) || C19598b.m55455u(c19650h.f65316f.mo55574a())) {
            String strM56029b = this.f66271c.m56029b(c19650h.f65315e, this.f66272d.optString("PcTextColor"), "#FFFFFF", "#696969");
            c19633e.f65224m = 0;
            c19633e.f65228q = 8;
            c19633e.f65229r = 8;
            c19633e.f65300c = strM56029b;
            strOptString = this.f66272d.optString("CloseText");
        } else {
            if (C19573z.m55339y(c19650h.f65316f.f65305h, false)) {
                c19633e.f65229r = 0;
                c19633e.f65228q = 8;
                c19633e.f65224m = 8;
                String str = c19650h.f65311a;
                C19648f c19648f = c19650h.f65316f;
                C19655m c19655m = c19648f.f65298a;
                if (!C19598b.m55455u(c19655m.f65321b)) {
                    c19633e.f65226o = c19655m.f65321b;
                }
                c19633e.f65298a = c19655m;
                String strMo55576c = c19648f.mo55576c();
                if (!C19598b.m55455u(strMo55576c)) {
                    str = strMo55576c;
                }
                c19633e.f65300c = this.f66271c.m56029b(str, this.f66272d.optString("PcTextColor"), "#696969", "#FFFFFF");
                c19633e.f65299b = c19648f.f65299b;
                c19633e.f65227p = c19648f;
                if (!C19598b.m55455u(c19648f.f65301d)) {
                    c19633e.f65301d = c19648f.f65301d;
                }
            } else {
                String strM56030c = this.f66271c.m56030c(c19650h.f65311a, "PcTextColor", this.f66272d);
                if (c19664v != null && !C19598b.m55455u(c19664v.f65371b)) {
                    strM56030c = c19664v.f65371b;
                }
                if (!C19598b.m55455u(strM56030c)) {
                    c19633e.f65300c = strM56030c;
                }
                c19633e.f65228q = 0;
                c19633e.f65229r = 8;
                c19633e.f65224m = 8;
            }
            strOptString = c19650h.f65316f.mo55574a();
        }
        c19633e.f65304g = strOptString;
    }

    /* renamed from: l */
    public final void m56052l(@NonNull JSONObject jSONObject) {
        this.f66289u.f65425z.f65312b = jSONObject.optString("CloseText");
        this.f66289u.f65388A.f65332c = jSONObject.optString("PCLogoScreenReader");
        this.f66289u.f65394G.f65324a = jSONObject.optString("PCDSIDCopyAriaLabel");
        this.f66289u.f65391D.f65329e = jSONObject.optString("PCPrivacyLinkActionAriaLabel");
    }

    /* renamed from: m */
    public boolean m56053m(@NonNull OTPublishersHeadlessSDK oTPublishersHeadlessSDK, @NonNull Context context, int i14) throws JSONException {
        try {
            JSONObject preferenceCenterData = oTPublishersHeadlessSDK.getPreferenceCenterData();
            this.f66272d = preferenceCenterData;
            int i15 = 0;
            if (preferenceCenterData == null) {
                return false;
            }
            this.f66271c = new C19826b(i14);
            C19638j.m55592A(preferenceCenterData, false);
            C19642b0 c19642b0 = new C19642b0(context);
            C19666x c19666xM55622b = c19642b0.m55622b(i14);
            this.f66289u = c19666xM55622b;
            this.f66289u = m56041b(this.f66272d, c19666xM55622b);
            this.f66290v = c19642b0.f65254a.m55636d();
            this.f66269a = new C19633e();
            this.f66270b = new C19633e();
            this.f66273e = new C19633e();
            this.f66274f = new C19633e();
            this.f66275g = new C19633e();
            this.f66276h = new C19633e();
            this.f66277i = new C19633e();
            this.f66278j = new C19633e();
            this.f66279k = new C19633e();
            this.f66280l = new C19633e();
            this.f66281m = new C19633e();
            this.f66282n = new C19633e();
            this.f66291w = new C19633e();
            this.f66292x = new C19633e();
            this.f66293y = new C19633e();
            this.f66262I = this.f66272d.optString("BConsentText");
            m56055o(this.f66289u.f65410k, this.f66269a, "PcTextColor");
            m56055o(this.f66289u.f65411l, this.f66270b, "PcTextColor");
            C19657o c19657o = this.f66289u.f65391D;
            String string = this.f66272d.getString("PcLinksTextColor");
            C19633e c19633e = this.f66273e;
            C19643c c19643c = c19657o.f65325a;
            m56055o(c19643c, c19633e, "PcLinksTextColor");
            if (!C19598b.m55455u(c19643c.f65262c)) {
                string = c19643c.f65262c;
            }
            c19633e.f65300c = string;
            c19633e.f65224m = C19573z.m55339y(c19657o.f65328d, false) ? 0 : 8;
            m56055o(this.f66289u.f65421v, this.f66274f, "PcTextColor");
            C19666x c19666x = this.f66289u;
            m56049i(c19666x.f65392E.f65325a, c19666x.f65419t, this.f66275g, "PcTextColor");
            C19666x c19666x2 = this.f66289u;
            m56049i(c19666x2.f65393F.f65325a, c19666x2.f65419t, this.f66276h, "PcTextColor");
            C19658p c19658p = this.f66289u.f65388A;
            C19633e c19633e2 = this.f66277i;
            c19633e2.f65304g = (c19658p.m55664a() == null || c19658p.m55664a().equals("")) ? null : c19658p.m55664a();
            if (!c19658p.m55665b()) {
                i15 = 8;
            }
            c19633e2.f65224m = i15;
            m56055o(this.f66289u.f65418s, this.f66278j, "PcTextColor");
            m56050j(this.f66289u.f65422w, this.f66279k);
            m56050j(this.f66289u.f65423x, this.f66280l);
            m56050j(this.f66289u.f65424y, this.f66281m);
            if (this.f66272d.has("LegIntSettings") && !this.f66272d.isNull("LegIntSettings")) {
                this.f66283o = this.f66272d.getJSONObject("LegIntSettings").getBoolean("PAllowLI");
            }
            this.f66284p = C19573z.m55323i(this.f66272d);
            C19666x c19666x3 = this.f66289u;
            this.f66285q = c19666x3.f65391D.f65326b;
            this.f66286r = this.f66271c.m56029b(c19666x3.f65400a, this.f66272d.optString("PcBackgroundColor"), "#FFFFFF", "#2F2F2F");
            this.f66287s = this.f66271c.m56030c(this.f66289u.f65406g, "PcTextColor", this.f66272d);
            this.f66271c.m56030c("", "PcTextColor", this.f66272d);
            this.f66288t = this.f66271c.m56029b(this.f66289u.f65401b, "", "#E8E8E8", "#555555");
            C19666x c19666x4 = this.f66289u;
            this.f66261H = c19666x4.f65407h;
            m56051k(c19666x4.f65425z, this.f66282n, this.f66290v);
            m56048h(this.f66289u.f65420u, this.f66291w, "PcLinksTextColor");
            m56048h(this.f66289u.f65419t, this.f66292x, "PcTextColor");
            m56048h(this.f66289u.f65411l, this.f66293y, "PcTextColor");
            m56043c(context);
            m56052l(this.f66272d);
            this.f66264K = this.f66289u.f65409j;
            this.f66265L = this.f66272d.optBoolean("IsIabEnabled");
            this.f66266M = this.f66272d.optString("IabType");
            this.f66267N = this.f66272d.optString("PCIllusText");
            this.f66268O = this.f66272d.optString("PCVendorsCountText");
            return true;
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "PC Config", "Error in ui property object, error message = " + e14.getMessage());
            return true;
        }
    }

    /* renamed from: n */
    public JSONArray m56054n() {
        return this.f66284p;
    }

    /* renamed from: o */
    public final void m56055o(@NonNull C19643c c19643c, @NonNull C19633e c19633e, @NonNull String str) {
        if (!c19643c.m55628a() || C19598b.m55455u(c19643c.f65264e)) {
            c19633e.f65224m = 8;
            return;
        }
        c19633e.f65304g = c19643c.f65264e;
        c19633e.f65224m = 0;
        String strM56029b = this.f66271c.m56029b(c19643c.f65262c, this.f66272d.optString(str), "#696969", "#FFFFFF");
        if (c19633e == this.f66273e) {
            strM56029b = this.f66271c.m56029b(c19643c.f65262c, this.f66272d.optString(str), "#3860BE", "#3860BE");
        }
        c19633e.f65300c = strM56029b;
        c19633e.f65225n = this.f66271c.m56028a(c19643c.f65261b);
        C19655m c19655m = c19643c.f65260a;
        if (!C19598b.m55455u(c19655m.f65321b)) {
            c19633e.f65226o = c19655m.f65321b;
        }
        c19633e.f65298a = c19655m;
    }
}
