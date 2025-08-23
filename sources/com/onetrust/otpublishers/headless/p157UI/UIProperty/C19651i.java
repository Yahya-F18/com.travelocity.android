package com.onetrust.otpublishers.headless.p157UI.UIProperty;

import androidx.annotation.NonNull;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.onetrust.otpublishers.headless.UI.UIProperty.i */
/* loaded from: classes11.dex */
public class C19651i {
    @NonNull
    /* renamed from: d */
    public static C19655m m55639d(@NonNull JSONObject jSONObject) {
        C19655m c19655m = new C19655m();
        if (jSONObject.has(OTUXParamsKeys.OT_UX_FONT_SIZE)) {
            c19655m.f65321b = jSONObject.getString(OTUXParamsKeys.OT_UX_FONT_SIZE);
        }
        return c19655m;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x002e  */
    @androidx.annotation.NonNull
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.onetrust.otpublishers.headless.p157UI.UIProperty.C19643c m55640a(@androidx.annotation.NonNull org.json.JSONObject r3, int r4, java.lang.String r5) throws org.json.JSONException {
        /*
            r2 = this;
            com.onetrust.otpublishers.headless.UI.UIProperty.c r2 = new com.onetrust.otpublishers.headless.UI.UIProperty.c
            r2.<init>()
            boolean r0 = r3.has(r5)
            if (r0 == 0) goto L38
            org.json.JSONObject r3 = r3.getJSONObject(r5)
            java.lang.String r5 = "textColor"
            java.lang.String r5 = r3.optString(r5)
            java.lang.String r0 = "textColorDark"
            java.lang.String r0 = r3.optString(r0)
            r1 = 11
            if (r4 != r1) goto L28
            boolean r4 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r0)
            if (r4 == 0) goto L26
            goto L2e
        L26:
            r5 = r0
            goto L30
        L28:
            boolean r4 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r5)
            if (r4 == 0) goto L30
        L2e:
            java.lang.String r5 = ""
        L30:
            r2.f65262c = r5
            com.onetrust.otpublishers.headless.UI.UIProperty.m r3 = m55639d(r3)
            r2.f65260a = r3
        L38:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.p157UI.UIProperty.C19651i.m55640a(org.json.JSONObject, int, java.lang.String):com.onetrust.otpublishers.headless.UI.UIProperty.c");
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0096  */
    @androidx.annotation.NonNull
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.onetrust.otpublishers.headless.p157UI.UIProperty.C19643c m55641b(org.json.JSONObject r3, int r4, boolean r5, android.content.Context r6) throws org.json.JSONException {
        /*
            r2 = this;
            com.onetrust.otpublishers.headless.UI.UIProperty.c r2 = new com.onetrust.otpublishers.headless.UI.UIProperty.c
            r2.<init>()
            java.lang.String r0 = "text"
            boolean r1 = r3.has(r0)
            if (r1 == 0) goto L55
            if (r5 == 0) goto L55
            if (r6 != 0) goto L18
            java.lang.String r5 = r3.getString(r0)
            r2.f65264e = r5
            goto L55
        L18:
            java.lang.String r5 = r3.getString(r0)
            com.onetrust.otpublishers.headless.Internal.Preferences.e r0 = new com.onetrust.otpublishers.headless.Internal.Preferences.e
            r0.<init>(r6)
            boolean r6 = r0.m55397D()
            if (r6 == 0) goto L53
            boolean r6 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r5)
            if (r6 != 0) goto L53
            org.json.JSONObject r6 = r0.m55425z()
            java.lang.String r0 = "activeIabVendorsCount"
            java.lang.String r6 = com.onetrust.otpublishers.headless.p157UI.Helper.C19638j.m55595i(r6, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            java.lang.String r1 = "<b>"
            r0.append(r1)
            r0.append(r6)
            java.lang.String r6 = "</b> "
            r0.append(r6)
            java.lang.String r6 = r0.toString()
            java.lang.String r0 = "[VENDOR_NUMBER]"
            java.lang.String r5 = r5.replace(r0, r6)
        L53:
            r2.f65264e = r5
        L55:
            java.lang.String r5 = "textAlign"
            boolean r6 = r3.has(r5)
            if (r6 == 0) goto L67
            java.lang.String r5 = r3.getString(r5)
            java.lang.String r5 = com.onetrust.otpublishers.headless.p157UI.Helper.C19638j.m55594f(r5)
            r2.f65261b = r5
        L67:
            java.lang.String r5 = "show"
            boolean r6 = r3.has(r5)
            if (r6 == 0) goto L75
            java.lang.String r5 = r3.getString(r5)
            r2.f65263d = r5
        L75:
            java.lang.String r5 = "textColor"
            java.lang.String r5 = r3.optString(r5)
            java.lang.String r6 = "textColorDark"
            java.lang.String r6 = r3.optString(r6)
            r0 = 11
            java.lang.String r1 = ""
            if (r4 != r0) goto L90
            boolean r4 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r6)
            if (r4 == 0) goto L8e
            goto L96
        L8e:
            r5 = r6
            goto L97
        L90:
            boolean r4 = com.onetrust.otpublishers.headless.Internal.C19598b.m55455u(r5)
            if (r4 == 0) goto L97
        L96:
            r5 = r1
        L97:
            r2.f65262c = r5
            com.onetrust.otpublishers.headless.UI.UIProperty.m r3 = m55639d(r3)
            r2.f65260a = r3
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.p157UI.UIProperty.C19651i.m55641b(org.json.JSONObject, int, boolean, android.content.Context):com.onetrust.otpublishers.headless.UI.UIProperty.c");
    }

    /* renamed from: c */
    public C19648f m55642c(JSONObject jSONObject, int i14) {
        C19648f c19648f = new C19648f();
        try {
            if (jSONObject.has(OTUXParamsKeys.OT_UX_BORDER_RADIUS)) {
                c19648f.f65303f = jSONObject.getString(OTUXParamsKeys.OT_UX_BORDER_RADIUS);
            }
            if (jSONObject.has(TextNodeElement.JSON_PROPERTY_TEXT)) {
                c19648f.f65304g = jSONObject.getString(TextNodeElement.JSON_PROPERTY_TEXT);
            }
            if (jSONObject.has("show")) {
                c19648f.f65305h = jSONObject.getString("show");
            }
            String strOptString = jSONObject.optString("color");
            String strOptString2 = jSONObject.optString("colorDark");
            String str = "";
            if (i14 == 11) {
                strOptString = C19598b.m55455u(strOptString2) ? "" : strOptString2;
            } else if (C19598b.m55455u(strOptString)) {
            }
            c19648f.f65299b = strOptString;
            String strOptString3 = jSONObject.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
            String strOptString4 = jSONObject.optString("textColorDark");
            if (i14 == 11) {
                if (!C19598b.m55455u(strOptString4)) {
                    str = strOptString4;
                }
            } else if (!C19598b.m55455u(strOptString3)) {
                str = strOptString3;
            }
            c19648f.f65300c = str;
            c19648f.f65298a = m55639d(jSONObject);
            return c19648f;
        } catch (JSONException e14) {
            OTLogger.m55341a(6, "OneTrust", "Error in parsing button property :" + e14.getMessage());
            return c19648f;
        }
    }

    /* renamed from: e */
    public void m55643e(@NonNull JSONObject jSONObject, C19643c c19643c, @NonNull String str) throws JSONException {
        if (jSONObject.has(str)) {
            JSONObject jSONObject2 = jSONObject.getJSONObject(str);
            if (jSONObject2.has(TextNodeElement.JSON_PROPERTY_TEXT)) {
                c19643c.f65264e = jSONObject2.getString(TextNodeElement.JSON_PROPERTY_TEXT);
            }
            if (jSONObject2.has("show")) {
                c19643c.f65263d = jSONObject2.getString("show");
            }
        }
    }
}
