package com.onetrust.otpublishers.headless.p157UI.UIProperty;

import android.content.Context;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import org.json.JSONObject;

/* renamed from: com.onetrust.otpublishers.headless.UI.UIProperty.g */
/* loaded from: classes11.dex */
public class C19649g {

    /* renamed from: a */
    public JSONObject f65310a;

    public C19649g(@NonNull Context context) {
        this.f65310a = new JSONObject();
        String string = context.getSharedPreferences("com.onetrust.otpublishers.headless.preferenceOT_SDK_APP_CONFIGURATION", 0).getString("OTT_UX_PARAMS_JSON", "");
        if (C19598b.m55455u(string)) {
            return;
        }
        this.f65310a = new JSONObject(string);
    }

    @NonNull
    /* renamed from: c */
    public static C19655m m55632c(@NonNull JSONObject jSONObject) {
        C19655m c19655m = new C19655m();
        if (jSONObject.has(OTUXParamsKeys.OT_UX_FONT_NAME)) {
            c19655m.f65320a = jSONObject.getString(OTUXParamsKeys.OT_UX_FONT_NAME);
        }
        if (jSONObject.has(OTUXParamsKeys.OT_UX_FONT_SIZE)) {
            c19655m.f65321b = jSONObject.getString(OTUXParamsKeys.OT_UX_FONT_SIZE);
        }
        if (jSONObject.has(OTUXParamsKeys.OT_UX_FONT_TEXT_STYLE)) {
            c19655m.f65322c = jSONObject.getInt(OTUXParamsKeys.OT_UX_FONT_TEXT_STYLE);
        }
        if (jSONObject.has(OTUXParamsKeys.OT_UX_FONT_TYPE_FACE_KEY)) {
            c19655m.f65323d = jSONObject.getString(OTUXParamsKeys.OT_UX_FONT_TYPE_FACE_KEY);
        }
        return c19655m;
    }

    @NonNull
    /* renamed from: f */
    public static C19639a m55633f(@NonNull JSONObject jSONObject) {
        C19639a c19639a = new C19639a();
        if (jSONObject.has("backgroundColor")) {
            c19639a.f65235a = jSONObject.getString("backgroundColor");
        }
        if (jSONObject.has(OTUXParamsKeys.OT_UX_TEXT_COLOR)) {
            c19639a.f65236b = jSONObject.getString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
        }
        if (jSONObject.has(OTUXParamsKeys.OT_UX_PLACEHOLDER_TEXT_COLOR)) {
            c19639a.f65237c = jSONObject.getString(OTUXParamsKeys.OT_UX_PLACEHOLDER_TEXT_COLOR);
        }
        if (jSONObject.has(OTUXParamsKeys.OT_UX_ICON_COLOR)) {
            c19639a.f65238d = jSONObject.getString(OTUXParamsKeys.OT_UX_ICON_COLOR);
        }
        if (jSONObject.has(OTUXParamsKeys.OT_UX_CLEAR_BUTTON_COLOR)) {
            c19639a.f65240f = jSONObject.getString(OTUXParamsKeys.OT_UX_CLEAR_BUTTON_COLOR);
        }
        if (jSONObject.has(OTUXParamsKeys.OT_UX_BORDER_COLOR)) {
            c19639a.f65239e = jSONObject.getString(OTUXParamsKeys.OT_UX_BORDER_COLOR);
        }
        if (jSONObject.has(OTUXParamsKeys.OT_UX_BORDER_WIDTH)) {
            c19639a.f65241g = jSONObject.getString(OTUXParamsKeys.OT_UX_BORDER_WIDTH);
        }
        if (jSONObject.has(OTUXParamsKeys.OT_UX_BORDER_RADIUS)) {
            c19639a.f65242h = jSONObject.getString(OTUXParamsKeys.OT_UX_BORDER_RADIUS);
        }
        if (jSONObject.has(OTUXParamsKeys.OT_UX_FONT_TYPE_FACE_KEY)) {
            c19639a.f65244j.f65260a.f65323d = jSONObject.getString(OTUXParamsKeys.OT_UX_FONT_TYPE_FACE_KEY);
        }
        return c19639a;
    }

    @NonNull
    /* renamed from: a */
    public C19648f m55634a(@NonNull JSONObject jSONObject) {
        C19648f c19648f = new C19648f();
        c19648f.f65298a = m55632c(jSONObject);
        if (jSONObject.has("backgroundColor")) {
            c19648f.f65299b = jSONObject.getString("backgroundColor");
        }
        if (jSONObject.has(OTUXParamsKeys.OT_UX_TEXT_COLOR)) {
            c19648f.f65300c = jSONObject.getString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
        }
        if (jSONObject.has(OTUXParamsKeys.OT_UX_BORDER_COLOR)) {
            c19648f.f65301d = jSONObject.getString(OTUXParamsKeys.OT_UX_BORDER_COLOR);
        }
        if (jSONObject.has(OTUXParamsKeys.OT_UX_BORDER_WIDTH)) {
            c19648f.f65302e = jSONObject.getString(OTUXParamsKeys.OT_UX_BORDER_WIDTH);
        }
        if (jSONObject.has(OTUXParamsKeys.OT_UX_BORDER_RADIUS)) {
            c19648f.f65303f = jSONObject.getString(OTUXParamsKeys.OT_UX_BORDER_RADIUS);
        }
        return c19648f;
    }

    /* renamed from: b */
    public JSONObject m55635b() {
        if (this.f65310a.has(OTUXParamsKeys.OT_UI_CONFIG)) {
            return this.f65310a.getJSONObject(OTUXParamsKeys.OT_UI_CONFIG);
        }
        return null;
    }

    /* renamed from: d */
    public C19664v m55636d() {
        JSONObject jSONObjectM55635b = m55635b();
        C19664v c19664v = null;
        JSONObject jSONObject = (jSONObjectM55635b == null || !jSONObjectM55635b.has(OTUXParamsKeys.OT_GLOBAL_THEME)) ? null : jSONObjectM55635b.getJSONObject(OTUXParamsKeys.OT_GLOBAL_THEME);
        if (jSONObject != null) {
            c19664v = new C19664v();
            if (jSONObject.has(OTUXParamsKeys.OT_UX_LINK_UNDERLINE)) {
                c19664v.f65370a = jSONObject.getBoolean(OTUXParamsKeys.OT_UX_LINK_UNDERLINE);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_LINK_COLOR)) {
                c19664v.f65371b = jSONObject.getString(OTUXParamsKeys.OT_UX_LINK_COLOR);
            }
        }
        return c19664v;
    }

    @NonNull
    /* renamed from: e */
    public final C19657o m55637e(@NonNull JSONObject jSONObject) {
        C19657o c19657o = new C19657o();
        c19657o.f65325a = m55638g(jSONObject);
        return c19657o;
    }

    @NonNull
    /* renamed from: g */
    public C19643c m55638g(@NonNull JSONObject jSONObject) {
        C19643c c19643c = new C19643c();
        c19643c.f65260a = m55632c(jSONObject);
        if (jSONObject.has(OTUXParamsKeys.OT_UX_TEXT_ALIGNMENT)) {
            c19643c.f65261b = jSONObject.getString(OTUXParamsKeys.OT_UX_TEXT_ALIGNMENT);
        }
        if (jSONObject.has(OTUXParamsKeys.OT_UX_TEXT_COLOR)) {
            c19643c.f65262c = jSONObject.getString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
        }
        return c19643c;
    }
}
