package com.quantummetric.instrument.internal;

import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import org.json.JSONArray;

/* renamed from: com.quantummetric.instrument.internal.dd */
/* loaded from: classes11.dex */
public interface InterfaceC19992dd {
    /* renamed from: a */
    String mo56568a();

    /* renamed from: b */
    String mo56569b();

    /* renamed from: c */
    String mo56570c();

    /* renamed from: d */
    String mo56571d();

    /* renamed from: e */
    String mo56572e();

    /* renamed from: f */
    String mo56573f();

    /* renamed from: g */
    String mo56574g();

    /* renamed from: h */
    String mo56575h();

    /* renamed from: i */
    String mo56576i();

    /* renamed from: j */
    String mo56577j();

    /* renamed from: k */
    String mo56578k();

    /* renamed from: l */
    JSONArray mo56579l();

    /* renamed from: m */
    default String m56881m() {
        return mo56578k().replace(" ", "");
    }

    /* renamed from: n */
    default String m56882n() {
        String strMo56575h;
        try {
            strMo56575h = mo56575h();
            if (!C20020ed.m57232b(strMo56575h) && !C20020ed.m57246d(String.valueOf(strMo56575h.charAt(0)))) {
                strMo56575h = C20020ed.m57227b(strMo56575h, "[0-9.]+");
            }
        } catch (Throwable unused) {
            strMo56575h = null;
        }
        return (C20020ed.m57232b(strMo56575h) || strMo56575h.startsWith(TypeaheadConstants.DOT_VALUE)) ? mo56576i() : strMo56575h;
    }
}
