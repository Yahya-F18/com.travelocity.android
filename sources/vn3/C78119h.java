package vn3;

import kn3.C40948g;
import nn3.InterfaceC55691e0;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: SettingsJsonParser.java */
/* renamed from: vn3.h */
/* loaded from: classes10.dex */
public class C78119h {

    /* renamed from: a */
    public final InterfaceC55691e0 f320034a;

    public C78119h(InterfaceC55691e0 interfaceC55691e0) {
        this.f320034a = interfaceC55691e0;
    }

    /* renamed from: a */
    public static InterfaceC78120i m245439a(int i14) {
        if (i14 == 3) {
            return new C78124m();
        }
        C40948g.m122788f().m122792d("Could not determine SettingsJsonTransform for settings version " + i14 + ". Using default settings values.");
        return new C78113b();
    }

    /* renamed from: b */
    public C78115d m245440b(JSONObject jSONObject) throws JSONException {
        return m245439a(jSONObject.getInt("settings_version")).mo245408a(this.f320034a, jSONObject);
    }
}
