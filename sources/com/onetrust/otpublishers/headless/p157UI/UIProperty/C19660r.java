package com.onetrust.otpublishers.headless.p157UI.UIProperty;

import android.content.Context;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Internal.Preferences.C19593d;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.onetrust.otpublishers.headless.UI.UIProperty.r */
/* loaded from: classes11.dex */
public class C19660r {

    /* renamed from: a */
    public final int f65339a;

    /* renamed from: b */
    public JSONObject f65340b;

    /* renamed from: c */
    public Context f65341c;

    public C19660r(@NonNull Context context) {
        String string;
        this.f65341c = context;
        try {
            string = new C19593d(context, "OTT_DEFAULT_USER").m55392a().getString("OT_MOBILE_DATA", "");
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OneTrust", "error while getting mobile data json, err: " + e14.getMessage());
        }
        JSONObject jSONObject = !C19598b.m55455u(string) ? new JSONObject(string) : new JSONObject();
        this.f65340b = jSONObject;
        this.f65339a = 22;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    @androidx.annotation.NonNull
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.onetrust.otpublishers.headless.p157UI.UIProperty.C19643c m55666a(@androidx.annotation.NonNull org.json.JSONObject r5, int r6) {
        /*
            com.onetrust.otpublishers.headless.UI.UIProperty.c r0 = new com.onetrust.otpublishers.headless.UI.UIProperty.c
            r0.<init>()
            java.lang.String r1 = "alwaysActiveLabelColor"
            java.lang.String r1 = r5.optString(r1)
            java.lang.String r2 = "alwaysActiveLabelColorDark"
            java.lang.String r2 = r5.optString(r2)
            r3 = 11
            java.lang.String r4 = ""
            if (r6 != r3) goto L20
            boolean r6 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r2)
            if (r6 == 0) goto L1e
            goto L26
        L1e:
            r1 = r2
            goto L27
        L20:
            boolean r6 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r1)
            if (r6 == 0) goto L27
        L26:
            r1 = r4
        L27:
            r0.f65262c = r1
            java.lang.String r6 = "alwaysActiveLabelText"
            boolean r1 = r5.has(r6)
            if (r1 == 0) goto L37
            java.lang.String r6 = r5.getString(r6)
            r0.f65264e = r6
        L37:
            com.onetrust.otpublishers.headless.UI.UIProperty.m r6 = new com.onetrust.otpublishers.headless.UI.UIProperty.m
            r6.<init>()
            java.lang.String r1 = "alwaysActiveLabelFontSize"
            boolean r2 = r5.has(r1)
            if (r2 == 0) goto L4a
            java.lang.String r5 = r5.getString(r1)
            r6.f65321b = r5
        L4a:
            r0.f65260a = r6
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.p157UI.UIProperty.C19660r.m55666a(org.json.JSONObject, int):com.onetrust.otpublishers.headless.UI.UIProperty.c");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x003a  */
    @androidx.annotation.NonNull
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.onetrust.otpublishers.headless.p157UI.UIProperty.C19643c m55667b(@androidx.annotation.NonNull org.json.JSONObject r4, int r5, @androidx.annotation.NonNull java.lang.String r6) {
        /*
            com.onetrust.otpublishers.headless.UI.UIProperty.c r0 = new com.onetrust.otpublishers.headless.UI.UIProperty.c
            r0.<init>()
            java.lang.String r1 = "titleTextAlign"
            boolean r2 = r4.has(r1)
            if (r2 == 0) goto L17
            java.lang.String r1 = r4.getString(r1)
            java.lang.String r1 = com.onetrust.otpublishers.headless.p157UI.Helper.C19638j.m55594f(r1)
            r0.f65261b = r1
        L17:
            r0.f65264e = r6
            java.lang.String r6 = "textColor"
            java.lang.String r6 = r4.optString(r6)
            java.lang.String r1 = "textColorDark"
            java.lang.String r1 = r4.optString(r1)
            r2 = 11
            java.lang.String r3 = ""
            if (r5 != r2) goto L34
            boolean r5 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r1)
            if (r5 == 0) goto L32
            goto L3a
        L32:
            r6 = r1
            goto L3b
        L34:
            boolean r5 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r6)
            if (r5 == 0) goto L3b
        L3a:
            r6 = r3
        L3b:
            r0.f65262c = r6
            com.onetrust.otpublishers.headless.UI.UIProperty.m r5 = new com.onetrust.otpublishers.headless.UI.UIProperty.m
            r5.<init>()
            java.lang.String r6 = "titleFontSize"
            boolean r1 = r4.has(r6)
            if (r1 == 0) goto L50
            java.lang.String r4 = r4.getString(r6)
            r5.f65321b = r4
        L50:
            r0.f65260a = r5
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.p157UI.UIProperty.C19660r.m55667b(org.json.JSONObject, int, java.lang.String):com.onetrust.otpublishers.headless.UI.UIProperty.c");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0020  */
    @androidx.annotation.NonNull
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.onetrust.otpublishers.headless.p157UI.UIProperty.C19643c m55668c(@androidx.annotation.NonNull org.json.JSONObject r2, int r3, @androidx.annotation.NonNull java.lang.String r4, @androidx.annotation.NonNull java.lang.String r5, @androidx.annotation.NonNull java.lang.String r6) {
        /*
            com.onetrust.otpublishers.headless.UI.UIProperty.c r0 = new com.onetrust.otpublishers.headless.UI.UIProperty.c
            r0.<init>()
            java.lang.String r4 = r2.optString(r4)
            java.lang.String r5 = r2.optString(r5)
            r1 = 11
            if (r3 != r1) goto L1a
            boolean r3 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r5)
            if (r3 == 0) goto L18
            goto L20
        L18:
            r4 = r5
            goto L22
        L1a:
            boolean r3 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r4)
            if (r3 == 0) goto L22
        L20:
            java.lang.String r4 = ""
        L22:
            r0.f65262c = r4
            com.onetrust.otpublishers.headless.UI.UIProperty.m r3 = new com.onetrust.otpublishers.headless.UI.UIProperty.m
            r3.<init>()
            boolean r4 = r2.has(r6)
            if (r4 == 0) goto L35
            java.lang.String r2 = r2.getString(r6)
            r3.f65321b = r2
        L35:
            r0.f65260a = r3
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.p157UI.UIProperty.C19660r.m55668c(org.json.JSONObject, int, java.lang.String, java.lang.String, java.lang.String):com.onetrust.otpublishers.headless.UI.UIProperty.c");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0042  */
    @androidx.annotation.NonNull
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.onetrust.otpublishers.headless.p157UI.UIProperty.C19643c m55669d(@androidx.annotation.NonNull org.json.JSONObject r3, @androidx.annotation.NonNull org.json.JSONObject r4, int r5, @androidx.annotation.NonNull java.lang.String r6) {
        /*
            com.onetrust.otpublishers.headless.UI.UIProperty.c r0 = new com.onetrust.otpublishers.headless.UI.UIProperty.c
            r0.<init>()
            java.lang.String r1 = "titleTextAlign"
            boolean r2 = r3.has(r1)
            if (r2 == 0) goto L17
            java.lang.String r1 = r3.getString(r1)
            java.lang.String r1 = com.onetrust.otpublishers.headless.p157UI.Helper.C19638j.m55594f(r1)
            r0.f65261b = r1
        L17:
            boolean r1 = r4.has(r6)
            if (r1 == 0) goto L23
            java.lang.String r4 = r4.getString(r6)
            r0.f65264e = r4
        L23:
            java.lang.String r4 = "titleTextColor"
            java.lang.String r4 = r3.optString(r4)
            java.lang.String r6 = "titleTextColorDark"
            java.lang.String r6 = r3.optString(r6)
            r1 = 11
            if (r5 != r1) goto L3c
            boolean r4 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r6)
            if (r4 == 0) goto L3a
            goto L42
        L3a:
            r4 = r6
            goto L44
        L3c:
            boolean r5 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r4)
            if (r5 == 0) goto L44
        L42:
            java.lang.String r4 = ""
        L44:
            r0.f65262c = r4
            com.onetrust.otpublishers.headless.UI.UIProperty.m r4 = new com.onetrust.otpublishers.headless.UI.UIProperty.m
            r4.<init>()
            java.lang.String r5 = "titleFontSize"
            boolean r6 = r3.has(r5)
            if (r6 == 0) goto L59
            java.lang.String r3 = r3.getString(r5)
            r4.f65321b = r3
        L59:
            r0.f65260a = r4
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.p157UI.UIProperty.C19660r.m55669d(org.json.JSONObject, org.json.JSONObject, int, java.lang.String):com.onetrust.otpublishers.headless.UI.UIProperty.c");
    }

    @NonNull
    /* renamed from: e */
    public static C19657o m55670e(JSONObject jSONObject, int i14, boolean z14) {
        C19657o c19657o = new C19657o();
        if (jSONObject.has("url")) {
            c19657o.f65326b = jSONObject.getString("url");
        }
        if (jSONObject.has("show")) {
            c19657o.f65328d = String.valueOf(jSONObject.getBoolean("show"));
        }
        c19657o.f65325a = new C19651i().m55641b(jSONObject, i14, z14, null);
        return c19657o;
    }

    @NonNull
    /* renamed from: f */
    public static C19658p m55671f(@NonNull JSONObject jSONObject) {
        C19658p c19658p = new C19658p();
        if (jSONObject.has("show")) {
            c19658p.f65330a = jSONObject.getString("show");
        }
        if (jSONObject.has("url")) {
            c19658p.f65331b = jSONObject.getString("url");
        }
        return c19658p;
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0042  */
    /* renamed from: i */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.onetrust.otpublishers.headless.p157UI.UIProperty.C19650h m55672i(@androidx.annotation.NonNull org.json.JSONObject r6, int r7) {
        /*
            com.onetrust.otpublishers.headless.UI.UIProperty.h r0 = new com.onetrust.otpublishers.headless.UI.UIProperty.h
            r0.<init>()
            java.lang.String r1 = "show"
            boolean r2 = r6.has(r1)
            if (r2 == 0) goto L13
            java.lang.String r1 = r6.getString(r1)
            r0.f65314d = r1
        L13:
            java.lang.String r1 = "showText"
            boolean r2 = r6.has(r1)
            if (r2 == 0) goto L21
            java.lang.String r1 = r6.getString(r1)
            r0.f65313c = r1
        L21:
            java.lang.String r1 = "textColor"
            java.lang.String r1 = r6.optString(r1)
            java.lang.String r2 = "textColorDark"
            java.lang.String r2 = r6.optString(r2)
            java.lang.String r3 = ""
            r4 = 11
            if (r7 != r4) goto L3c
            boolean r1 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r2)
            if (r1 == 0) goto L3a
            goto L42
        L3a:
            r1 = r2
            goto L43
        L3c:
            boolean r2 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r1)
            if (r2 == 0) goto L43
        L42:
            r1 = r3
        L43:
            r0.f65311a = r1
            r0.f65315e = r1
            com.onetrust.otpublishers.headless.UI.UIProperty.f r1 = new com.onetrust.otpublishers.headless.UI.UIProperty.f
            r1.<init>()
            java.lang.String r2 = "color"
            java.lang.String r2 = r6.optString(r2)
            java.lang.String r5 = "colorDark"
            java.lang.String r5 = r6.optString(r5)
            if (r7 != r4) goto L63
            boolean r7 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r5)
            if (r7 == 0) goto L61
            goto L6b
        L61:
            r3 = r5
            goto L6b
        L63:
            boolean r7 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r2)
            if (r7 == 0) goto L6a
            goto L6b
        L6a:
            r3 = r2
        L6b:
            r1.f65299b = r3
            com.onetrust.otpublishers.headless.UI.UIProperty.m r7 = new com.onetrust.otpublishers.headless.UI.UIProperty.m
            r7.<init>()
            java.lang.String r2 = "fontSize"
            boolean r3 = r6.has(r2)
            if (r3 == 0) goto L80
            java.lang.String r2 = r6.getString(r2)
            r7.f65321b = r2
        L80:
            r1.f65298a = r7
            java.lang.String r7 = "borderRadius"
            boolean r2 = r6.has(r7)
            if (r2 == 0) goto L90
            java.lang.String r7 = r6.getString(r7)
            r1.f65303f = r7
        L90:
            java.lang.String r7 = "showAsLink"
            boolean r2 = r6.has(r7)
            if (r2 == 0) goto La4
            boolean r7 = r6.getBoolean(r7)
            r7 = r7 ^ 1
            java.lang.String r7 = java.lang.String.valueOf(r7)
            r1.f65305h = r7
        La4:
            java.lang.String r7 = "text"
            boolean r2 = r6.has(r7)
            if (r2 == 0) goto Lb2
            java.lang.String r6 = r6.getString(r7)
            r1.f65304g = r6
        Lb2:
            r0.f65316f = r1
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.p157UI.UIProperty.C19660r.m55672i(org.json.JSONObject, int):com.onetrust.otpublishers.headless.UI.UIProperty.h");
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0046  */
    @androidx.annotation.NonNull
    /* renamed from: l */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.onetrust.otpublishers.headless.p157UI.UIProperty.C19643c m55673l(@androidx.annotation.NonNull org.json.JSONObject r5, int r6) {
        /*
            com.onetrust.otpublishers.headless.UI.UIProperty.c r0 = new com.onetrust.otpublishers.headless.UI.UIProperty.c
            r0.<init>()
            java.lang.String r1 = "titleTextAlign"
            boolean r2 = r5.has(r1)
            if (r2 == 0) goto L17
            java.lang.String r1 = r5.getString(r1)
            java.lang.String r1 = com.onetrust.otpublishers.headless.p157UI.Helper.C19638j.m55594f(r1)
            r0.f65261b = r1
        L17:
            java.lang.String r1 = "titleText"
            boolean r2 = r5.has(r1)
            if (r2 == 0) goto L25
            java.lang.String r1 = r5.getString(r1)
            r0.f65264e = r1
        L25:
            java.lang.String r1 = "titleTextColor"
            java.lang.String r1 = r5.optString(r1)
            java.lang.String r2 = "titleTextColorDark"
            java.lang.String r2 = r5.optString(r2)
            r3 = 11
            java.lang.String r4 = ""
            if (r6 != r3) goto L40
            boolean r6 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r2)
            if (r6 == 0) goto L3e
            goto L46
        L3e:
            r1 = r2
            goto L47
        L40:
            boolean r6 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r1)
            if (r6 == 0) goto L47
        L46:
            r1 = r4
        L47:
            r0.f65262c = r1
            com.onetrust.otpublishers.headless.UI.UIProperty.m r6 = new com.onetrust.otpublishers.headless.UI.UIProperty.m
            r6.<init>()
            java.lang.String r1 = "titleFontSize"
            boolean r2 = r5.has(r1)
            if (r2 == 0) goto L5c
            java.lang.String r5 = r5.getString(r1)
            r6.f65321b = r5
        L5c:
            r0.f65260a = r6
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.p157UI.UIProperty.C19660r.m55673l(org.json.JSONObject, int):com.onetrust.otpublishers.headless.UI.UIProperty.c");
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0026  */
    @androidx.annotation.NonNull
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.onetrust.otpublishers.headless.p157UI.UIProperty.C19643c m55674m(@androidx.annotation.NonNull org.json.JSONObject r5, int r6) {
        /*
            com.onetrust.otpublishers.headless.UI.UIProperty.c r0 = new com.onetrust.otpublishers.headless.UI.UIProperty.c
            r0.<init>()
            java.lang.String r1 = "titleTextColor"
            java.lang.String r1 = r5.optString(r1)
            java.lang.String r2 = "titleTextColorDark"
            java.lang.String r2 = r5.optString(r2)
            r3 = 11
            java.lang.String r4 = ""
            if (r6 != r3) goto L20
            boolean r6 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r2)
            if (r6 == 0) goto L1e
            goto L26
        L1e:
            r1 = r2
            goto L27
        L20:
            boolean r6 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r1)
            if (r6 == 0) goto L27
        L26:
            r1 = r4
        L27:
            r0.f65262c = r1
            java.lang.String r6 = "titleShow"
            boolean r1 = r5.has(r6)
            if (r1 == 0) goto L37
            java.lang.String r6 = r5.getString(r6)
            r0.f65263d = r6
        L37:
            com.onetrust.otpublishers.headless.UI.UIProperty.m r6 = new com.onetrust.otpublishers.headless.UI.UIProperty.m
            r6.<init>()
            java.lang.String r1 = "titleFontSize"
            boolean r2 = r5.has(r1)
            if (r2 == 0) goto L4a
            java.lang.String r5 = r5.getString(r1)
            r6.f65321b = r5
        L4a:
            r0.f65260a = r6
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.p157UI.UIProperty.C19660r.m55674m(org.json.JSONObject, int):com.onetrust.otpublishers.headless.UI.UIProperty.c");
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002c  */
    @androidx.annotation.NonNull
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static com.onetrust.otpublishers.headless.p157UI.UIProperty.C19639a m55675n(@androidx.annotation.NonNull org.json.JSONObject r5, int r6) {
        /*
            com.onetrust.otpublishers.headless.UI.UIProperty.a r0 = new com.onetrust.otpublishers.headless.UI.UIProperty.a
            r0.<init>()
            java.lang.String r1 = "textColor"
            boolean r2 = r5.has(r1)
            r3 = 11
            java.lang.String r4 = ""
            if (r2 == 0) goto L35
            java.lang.String r1 = r5.optString(r1)
            java.lang.String r2 = "textColorDark"
            java.lang.String r2 = r5.optString(r2)
            if (r6 != r3) goto L26
            boolean r1 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r2)
            if (r1 == 0) goto L24
            goto L2c
        L24:
            r1 = r2
            goto L2d
        L26:
            boolean r2 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r1)
            if (r2 == 0) goto L2d
        L2c:
            r1 = r4
        L2d:
            r0.f65236b = r1
            r0.f65237c = r1
            r0.f65238d = r1
            r0.f65240f = r1
        L35:
            java.lang.String r1 = "backgroundColorDark"
            boolean r2 = r5.has(r1)
            if (r2 == 0) goto L5c
            java.lang.String r2 = "backgroundColor"
            java.lang.String r2 = r5.optString(r2)
            java.lang.String r5 = r5.optString(r1)
            if (r6 != r3) goto L52
            boolean r6 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r5)
            if (r6 == 0) goto L50
            goto L5a
        L50:
            r4 = r5
            goto L5a
        L52:
            boolean r5 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r2)
            if (r5 == 0) goto L59
            goto L5a
        L59:
            r4 = r2
        L5a:
            r0.f65235a = r4
        L5c:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.p157UI.UIProperty.C19660r.m55675n(org.json.JSONObject, int):com.onetrust.otpublishers.headless.UI.UIProperty.a");
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x003e  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x0049  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x0057  */
    /* JADX WARN: Removed duplicated region for block: B:23:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x008e  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x00a5  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00d6  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00f6  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x011c  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.onetrust.otpublishers.headless.p157UI.UIProperty.C19666x m55676g(int r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1430
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.p157UI.UIProperty.C19660r.m55676g(int):com.onetrust.otpublishers.headless.UI.UIProperty.x");
    }

    @NonNull
    /* renamed from: h */
    public JSONObject m55677h() {
        return this.f65340b.has("preferenceCenterData") ? this.f65340b.getJSONObject("preferenceCenterData") : new JSONObject();
    }

    /* JADX WARN: Removed duplicated region for block: B:21:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00df  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0136  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x01ed  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.onetrust.otpublishers.headless.p157UI.UIProperty.C19663u m55678j() {
        /*
            Method dump skipped, instructions count: 611
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.p157UI.UIProperty.C19660r.m55678j():com.onetrust.otpublishers.headless.UI.UIProperty.u");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01ab  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x01b0  */
    /* JADX WARN: Removed duplicated region for block: B:122:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x022f  */
    /* JADX WARN: Removed duplicated region for block: B:146:0x0270  */
    /* JADX WARN: Removed duplicated region for block: B:160:0x02a3  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x02b5  */
    /* JADX WARN: Removed duplicated region for block: B:167:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:169:0x02c4  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x009a  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0117  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x013d  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0147  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x019c  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.onetrust.otpublishers.headless.p157UI.UIProperty.C19646d0 m55679k(int r21) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 715
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.p157UI.UIProperty.C19660r.m55679k(int):com.onetrust.otpublishers.headless.UI.UIProperty.d0");
    }

    public C19660r(@NonNull Context context, int i14) {
        String string;
        this.f65341c = context;
        try {
            string = new C19593d(context, "OTT_DEFAULT_USER").m55392a().getString("OT_MOBILE_DATA", "");
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OneTrust", "error while getting mobile data json, err: " + e14.getMessage());
        }
        JSONObject jSONObject = !C19598b.m55455u(string) ? new JSONObject(string) : new JSONObject();
        this.f65340b = jSONObject;
        this.f65339a = i14;
    }
}
