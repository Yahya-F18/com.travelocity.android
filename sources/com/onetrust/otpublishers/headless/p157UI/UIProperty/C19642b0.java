package com.onetrust.otpublishers.headless.p157UI.UIProperty;

import android.content.Context;
import androidx.annotation.NonNull;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import com.onetrust.otpublishers.headless.Public.OTVendorListMode;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import java.util.Objects;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.onetrust.otpublishers.headless.UI.UIProperty.b0 */
/* loaded from: classes11.dex */
public class C19642b0 {

    /* renamed from: a */
    public C19649g f65254a;

    /* renamed from: b */
    public C19660r f65255b;

    /* renamed from: e */
    public C19641b f65258e;

    /* renamed from: f */
    public C19645d f65259f;

    /* renamed from: d */
    public C19652j f65257d = new C19652j();

    /* renamed from: c */
    public C19647e f65256c = new C19647e();

    public C19642b0(@NonNull Context context) {
        this.f65254a = new C19649g(context);
        this.f65255b = new C19660r(context);
        this.f65258e = new C19641b(context);
        this.f65259f = new C19645d(context);
    }

    /* JADX WARN: Removed duplicated region for block: B:95:0x0268  */
    @androidx.annotation.NonNull
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.onetrust.otpublishers.headless.p157UI.UIProperty.C19661s m55621a() {
        /*
            Method dump skipped, instructions count: 847
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.p157UI.UIProperty.C19642b0.m55621a():com.onetrust.otpublishers.headless.UI.UIProperty.s");
    }

    @NonNull
    /* renamed from: b */
    public C19666x m55622b(int i14) throws JSONException {
        C19666x c19666x;
        C19649g c19649g = this.f65254a;
        JSONObject jSONObjectM55635b = c19649g.m55635b();
        JSONObject jSONObject = (jSONObjectM55635b == null || !jSONObjectM55635b.has(OTUXParamsKeys.OT_PREFERENCE_CENTER_THEME)) ? null : jSONObjectM55635b.getJSONObject(OTUXParamsKeys.OT_PREFERENCE_CENTER_THEME);
        if (jSONObject != null) {
            c19666x = new C19666x();
            if (jSONObject.has("backgroundColor")) {
                c19666x.f65400a = jSONObject.getString("backgroundColor");
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR)) {
                c19666x.f65401b = jSONObject.getString(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_ON)) {
                c19666x.f65402c = jSONObject.getString(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_ON);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_OFF)) {
                c19666x.f65403d = jSONObject.getString(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_OFF);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_TOGGLE_TRACK_COLOR)) {
                c19666x.f65404e = jSONObject.getString(OTUXParamsKeys.OT_UX_TOGGLE_TRACK_COLOR);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_RIGHT_CHEVRON_COLOR)) {
                c19666x.f65406g = jSONObject.getString(OTUXParamsKeys.OT_UX_RIGHT_CHEVRON_COLOR);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_SHOW_LOGO_ON_PC)) {
                C19658p c19658p = new C19658p();
                c19658p.f65330a = String.valueOf(jSONObject.getBoolean(OTUXParamsKeys.OT_UX_SHOW_LOGO_ON_PC));
                c19666x.f65388A = c19658p;
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_SUMMARY)) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_SUMMARY);
                if (jSONObject2.has("title")) {
                    JSONObject jSONObject3 = jSONObject2.getJSONObject("title");
                    c19666x.f65410k = c19649g.m55638g(jSONObject3);
                    c19666x.f65418s = c19649g.m55638g(jSONObject3);
                    c19666x.f65421v = c19649g.m55638g(jSONObject3);
                    c19666x.f65412m = c19649g.m55638g(jSONObject3);
                }
                if (jSONObject2.has("description")) {
                    JSONObject jSONObject4 = jSONObject2.getJSONObject("description");
                    c19666x.f65411l = c19649g.m55638g(jSONObject4);
                    c19666x.f65417r = c19649g.m55638g(jSONObject4);
                }
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_PURPOSE_TITLE)) {
                JSONObject jSONObject5 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_PURPOSE_TITLE);
                c19666x.f65419t = c19649g.m55638g(jSONObject5);
                c19666x.f65413n = c19649g.m55638g(jSONObject5);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_TOGGLE_ALWAYS_ACTIVE_STATUS)) {
                c19666x.f65420u = c19649g.m55638g(jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_TOGGLE_ALWAYS_ACTIVE_STATUS));
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_BUTTONS)) {
                JSONObject jSONObject6 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_BUTTONS);
                if (jSONObject6.has(OTUXParamsKeys.OT_UX_CLOSE_BUTTON_COLOR)) {
                    String string = jSONObject6.getString(OTUXParamsKeys.OT_UX_CLOSE_BUTTON_COLOR);
                    C19650h c19650h = new C19650h();
                    c19650h.f65315e = string;
                    c19666x.f65425z = c19650h;
                }
                if (jSONObject6.has(OTUXParamsKeys.OT_UX_CLOSE_BUTTON)) {
                    JSONObject jSONObject7 = jSONObject6.getJSONObject(OTUXParamsKeys.OT_UX_CLOSE_BUTTON);
                    C19650h c19650h2 = c19666x.f65425z;
                    C19648f c19648fM55634a = c19649g.m55634a(jSONObject7);
                    if (!C19598b.m55455u(c19648fM55634a.f65299b)) {
                        c19648fM55634a.f65305h = InterfaceC20301b.a.f69438p;
                        c19650h2.f65316f = c19648fM55634a;
                        c19666x.f65425z = c19650h2;
                    }
                }
                if (jSONObject6.has(OTUXParamsKeys.OT_UX_BACK_BUTTON_COLOR)) {
                    c19666x.f65390C = jSONObject6.getString(OTUXParamsKeys.OT_UX_BACK_BUTTON_COLOR);
                }
                if (jSONObject6.has(OTUXParamsKeys.OT_UX_ACCEPT_ALL)) {
                    c19666x.f65422w = c19649g.m55634a(jSONObject6.getJSONObject(OTUXParamsKeys.OT_UX_ACCEPT_ALL));
                }
                if (jSONObject6.has(OTUXParamsKeys.OT_UX_REJECT_ALL)) {
                    c19666x.f65423x = c19649g.m55634a(jSONObject6.getJSONObject(OTUXParamsKeys.OT_UX_REJECT_ALL));
                }
                if (jSONObject6.has(OTUXParamsKeys.OT_UX_CONFIRM_CHOICE)) {
                    c19666x.f65424y = c19649g.m55634a(jSONObject6.getJSONObject(OTUXParamsKeys.OT_UX_CONFIRM_CHOICE));
                }
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_LINKS)) {
                JSONObject jSONObject8 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_LINKS);
                if (jSONObject8.has(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK)) {
                    c19666x.f65391D = c19649g.m55637e(jSONObject8.getJSONObject(OTUXParamsKeys.OT_UX_LINK_POLICY_LINK));
                }
                if (jSONObject8.has(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST)) {
                    c19666x.f65392E = c19649g.m55637e(jSONObject8.getJSONObject(OTUXParamsKeys.OT_UX_LINK_VENDOR_LIST));
                }
            }
        } else {
            c19666x = null;
        }
        C19666x c19666xM55676g = this.f65255b.m55676g(i14);
        C19652j c19652j = this.f65257d;
        C19664v c19664vM55636d = this.f65254a.m55636d();
        c19652j.getClass();
        if (c19666x == null) {
            if (c19664vM55636d != null && !C19598b.m55455u(c19664vM55636d.f65371b)) {
                String str = c19664vM55636d.f65371b;
                if (c19666xM55676g == null) {
                    return null;
                }
                C19657o c19657o = c19666xM55676g.f65391D;
                C19643c c19643c = c19657o.f65325a;
                c19643c.f65262c = str;
                c19657o.f65325a = c19643c;
                c19666xM55676g.f65391D = c19657o;
            }
            return c19666xM55676g;
        }
        if (c19666xM55676g != null) {
            String strM55653j = C19652j.m55653j(c19666x.f65400a, c19666xM55676g.f65400a);
            if (strM55653j != null && !C19598b.m55455u(strM55653j)) {
                c19666x.f65400a = strM55653j;
            }
            String strM55653j2 = C19652j.m55653j(c19666x.f65407h, c19666xM55676g.f65407h);
            if (strM55653j2 != null && !C19598b.m55455u(strM55653j2)) {
                c19666x.f65407h = strM55653j2;
            }
            String strM55653j3 = C19652j.m55653j(c19666x.f65406g, c19666xM55676g.f65406g);
            if (strM55653j3 != null && !C19598b.m55455u(strM55653j3)) {
                c19666x.f65406g = strM55653j3;
            }
            c19666x.f65408i = c19666xM55676g.f65408i;
            c19666x.f65410k = C19652j.m55656m(c19666x.f65410k, c19666xM55676g.f65410k);
            c19666x.f65412m = C19652j.m55656m(c19666x.f65412m, c19666xM55676g.f65412m);
            c19666x.f65416q = C19652j.m55656m(c19666x.f65416q, c19666xM55676g.f65416q);
            c19666x.f65414o = C19652j.m55656m(c19666x.f65414o, c19666xM55676g.f65414o);
            c19666x.f65415p = C19652j.m55656m(c19666x.f65415p, c19666xM55676g.f65415p);
            c19666x.f65398K = C19652j.m55653j(c19666x.f65398K, c19666xM55676g.f65398K);
            c19666x.f65411l = C19652j.m55656m(c19666x.f65411l, c19666xM55676g.f65411l);
            c19666x.f65417r = C19652j.m55656m(c19666x.f65417r, c19666xM55676g.f65417r);
            c19666x.f65418s = C19652j.m55656m(c19666x.f65418s, c19666xM55676g.f65418s);
            c19666x.f65421v = C19652j.m55656m(c19666x.f65421v, c19666xM55676g.f65421v);
            c19666x.f65413n = C19652j.m55656m(c19666x.f65413n, c19666xM55676g.f65413n);
            c19666x.f65396I = C19652j.m55653j(c19666x.f65396I, c19666xM55676g.f65396I);
            c19666x.f65397J = C19652j.m55653j(c19666x.f65397J, c19666xM55676g.f65397J);
            C19657o c19657oM55650g = C19652j.m55650g(c19666x.f65391D, c19666xM55676g.f65391D, c19664vM55636d);
            c19657oM55650g.f65328d = c19666xM55676g.f65391D.f65328d;
            c19666x.f65391D = c19657oM55650g;
            c19666x.f65392E = C19652j.m55649f(c19666x.f65392E, c19666xM55676g.f65392E);
            C19657o c19657oM55649f = C19652j.m55649f(c19666x.f65393F, c19666xM55676g.f65393F);
            C19643c c19643c2 = c19666xM55676g.f65393F.f65325a;
            String str2 = c19643c2.f65264e;
            if (str2 != null) {
                c19657oM55649f.f65325a.f65264e = str2;
            }
            c19657oM55649f.f65325a.f65265f = c19643c2.f65265f;
            c19666x.f65393F = c19657oM55649f;
            c19666x.f65409j = c19666xM55676g.f65409j;
            c19666x.f65422w = C19652j.m55655l(c19666x.f65422w, c19666xM55676g.f65422w);
            c19666x.f65423x = C19652j.m55655l(c19666x.f65423x, c19666xM55676g.f65423x);
            c19666x.f65424y = C19652j.m55655l(c19666x.f65424y, c19666xM55676g.f65424y);
            c19666x.f65425z = C19652j.m55647d(c19666x.f65425z, c19666xM55676g.f65425z);
            C19643c c19643cM55654k = C19652j.m55654k(c19666x.f65420u, c19666xM55676g.f65420u);
            if (!C19598b.m55455u(c19666xM55676g.f65420u.f65264e)) {
                c19643cM55654k.f65264e = c19666xM55676g.f65420u.f65264e;
            }
            c19666x.f65420u = c19643cM55654k;
            c19666x.f65419t = C19652j.m55654k(c19666x.f65419t, c19666xM55676g.f65419t);
            c19666x.f65388A = C19652j.m55651h(c19666x.f65388A, c19666xM55676g.f65388A);
            String strM55653j4 = C19652j.m55653j(c19666x.f65402c, c19666xM55676g.f65402c);
            if (strM55653j4 != null && !C19598b.m55455u(strM55653j4)) {
                c19666x.f65402c = strM55653j4;
            }
            String strM55653j5 = C19652j.m55653j(c19666x.f65403d, c19666xM55676g.f65403d);
            if (strM55653j5 != null && !C19598b.m55455u(strM55653j5)) {
                c19666x.f65403d = strM55653j5;
            }
            String strM55653j6 = C19652j.m55653j(c19666x.f65401b, c19666xM55676g.f65401b);
            if (strM55653j6 != null && !C19598b.m55455u(strM55653j6)) {
                c19666x.f65401b = strM55653j6;
            }
        }
        return c19666x;
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x00ca  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x014a  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x01d5  */
    @androidx.annotation.NonNull
    /* renamed from: c */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.onetrust.otpublishers.headless.p157UI.UIProperty.C19640a0 m55623c(com.onetrust.otpublishers.headless.Internal.Helper.C19552e0 r18, int r19) {
        /*
            Method dump skipped, instructions count: 562
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.p157UI.UIProperty.C19642b0.m55623c(com.onetrust.otpublishers.headless.Internal.Helper.e0, int):com.onetrust.otpublishers.headless.UI.UIProperty.a0");
    }

    /* JADX WARN: Removed duplicated region for block: B:66:0x0165  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x017f  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0196  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x019f  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.onetrust.otpublishers.headless.p157UI.UIProperty.C19665w m55624d() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 826
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.p157UI.UIProperty.C19642b0.m55624d():com.onetrust.otpublishers.headless.UI.UIProperty.w");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x01f2  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x0257  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x0268  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x0271  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0194  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x019a  */
    @androidx.annotation.NonNull
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public com.onetrust.otpublishers.headless.p157UI.UIProperty.C19668z m55625e(int r18) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 828
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.onetrust.otpublishers.headless.p157UI.UIProperty.C19642b0.m55625e(int):com.onetrust.otpublishers.headless.UI.UIProperty.z");
    }

    @NonNull
    /* renamed from: f */
    public C19644c0 m55626f() throws JSONException {
        C19649g c19649g = this.f65254a;
        JSONObject jSONObjectM55635b = c19649g.m55635b();
        C19644c0 c19644c0 = null;
        JSONObject jSONObject = (jSONObjectM55635b == null || !jSONObjectM55635b.has(OTUXParamsKeys.OT_VENDOR_DETAILS_THEME)) ? null : jSONObjectM55635b.getJSONObject(OTUXParamsKeys.OT_VENDOR_DETAILS_THEME);
        if (jSONObject != null) {
            c19644c0 = new C19644c0();
            if (jSONObject.has("backgroundColor")) {
                c19644c0.f65266a = jSONObject.getString("backgroundColor");
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_ON)) {
                c19644c0.f65267b = jSONObject.getString(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_ON);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_OFF)) {
                c19644c0.f65268c = jSONObject.getString(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_OFF);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_TOGGLE_TRACK_COLOR)) {
                c19644c0.f65269d = jSONObject.getString(OTUXParamsKeys.OT_UX_TOGGLE_TRACK_COLOR);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_BACK_BUTTON_COLOR)) {
                c19644c0.f65276k = jSONObject.getString(OTUXParamsKeys.OT_UX_BACK_BUTTON_COLOR);
            }
            if (jSONObject.has("title")) {
                c19644c0.f65270e = c19649g.m55638g(jSONObject.getJSONObject("title"));
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_DETAILS_SUMMARY)) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_DETAILS_SUMMARY);
                if (jSONObject2.has("title")) {
                    c19644c0.f65271f = c19649g.m55638g(jSONObject2.getJSONObject("title"));
                }
                if (jSONObject2.has("description")) {
                    c19644c0.f65272g = c19649g.m55638g(jSONObject2.getJSONObject("description"));
                }
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_CONSENT_TITLE)) {
                c19644c0.f65273h = c19649g.m55638g(jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_CONSENT_TITLE));
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_LEGITIMATE_INTEREST_TITLE)) {
                c19644c0.f65274i = c19649g.m55638g(jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_LEGITIMATE_INTEREST_TITLE));
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_LINKS)) {
                JSONObject jSONObject3 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_LINKS);
                if (jSONObject3.has(OTUXParamsKeys.OT_UX_PRIVACY_NOTICE_BUTTON)) {
                    c19644c0.f65275j = c19649g.m55637e(jSONObject3.getJSONObject(OTUXParamsKeys.OT_UX_PRIVACY_NOTICE_BUTTON));
                }
            }
        }
        C19660r c19660r = this.f65255b;
        c19660r.getClass();
        C19653k c19653k = new C19653k();
        C19644c0 c19644c02 = new C19644c0();
        JSONObject jSONObjectM55677h = c19660r.m55677h();
        if (jSONObjectM55677h.has(OTVendorListMode.GENERAL)) {
            JSONObject jSONObject4 = jSONObjectM55677h.getJSONObject(OTVendorListMode.GENERAL);
            c19644c02.f65266a = c19653k.m55657a(c19660r.f65339a, jSONObject4.optString("backgroundColor"), jSONObject4.optString("backgroundColorDark"));
            String strM55657a = c19653k.m55657a(c19660r.f65339a, jSONObject4.optString("toggleActiveColor"), jSONObject4.optString("toggleActiveColorDark"));
            String strM55657a2 = c19653k.m55657a(c19660r.f65339a, jSONObject4.optString("toggleInactiveColor"), jSONObject4.optString("toggleInactiveColorDark"));
            c19644c02.f65267b = strM55657a;
            c19644c02.f65268c = strM55657a2;
        }
        if (jSONObjectM55677h.has(OTUXParamsKeys.OT_UX_SUMMARY)) {
            JSONObject jSONObject5 = jSONObjectM55677h.getJSONObject(OTUXParamsKeys.OT_UX_SUMMARY);
            if (jSONObject5.has("description")) {
                JSONObject jSONObject6 = jSONObject5.getJSONObject("description");
                C19643c c19643cM55668c = C19660r.m55668c(jSONObject6, c19660r.f65339a, OTUXParamsKeys.OT_UX_TEXT_COLOR, "textColorDark", OTUXParamsKeys.OT_UX_FONT_SIZE);
                c19644c02.f65272g = c19643cM55668c;
                c19644c02.f65271f = c19643cM55668c;
                c19644c02.f65273h = c19643cM55668c;
                c19644c02.f65274i = c19643cM55668c;
                c19644c02.f65276k = c19653k.m55657a(c19660r.f65339a, jSONObject6.optString(OTUXParamsKeys.OT_UX_TEXT_COLOR), jSONObject6.optString("textColorDark"));
            }
        }
        JSONObject jSONObjectM55658b = c19653k.m55658b(jSONObjectM55677h, OTUXParamsKeys.OT_UX_LINKS, OTUXParamsKeys.OT_UX_LINK_POLICY_LINK);
        if (jSONObjectM55658b != null) {
            c19644c02.f65275j = C19660r.m55670e(jSONObjectM55658b, c19660r.f65339a, false);
        }
        JSONObject jSONObjectM55658b2 = c19653k.m55658b(jSONObjectM55677h, OTUXParamsKeys.OT_UX_SUMMARY, "title");
        C19643c c19643c = new C19643c();
        if (jSONObjectM55658b2 != null) {
            C19655m c19655m = new C19655m();
            if (jSONObjectM55658b2.has(OTUXParamsKeys.OT_UX_FONT_SIZE)) {
                c19655m.f65321b = jSONObjectM55658b2.getString(OTUXParamsKeys.OT_UX_FONT_SIZE);
            }
            c19643c.f65260a = c19655m;
        }
        if (jSONObjectM55677h.has("purposeListItem")) {
            JSONObject jSONObject7 = jSONObjectM55677h.getJSONObject("purposeListItem");
            c19643c.f65262c = c19653k.m55657a(c19660r.f65339a, jSONObject7.optString("titleTextColor"), jSONObject7.optString("titleTextColorDark"));
        }
        c19644c02.f65270e = c19643c;
        C19652j c19652j = this.f65257d;
        C19664v c19664vM55636d = this.f65254a.m55636d();
        c19652j.getClass();
        if (c19644c0 == null) {
            if (c19664vM55636d != null && !C19598b.m55455u(c19664vM55636d.f65371b)) {
                String str = c19664vM55636d.f65371b;
                C19657o c19657o = c19644c02.f65275j;
                C19643c c19643c2 = c19657o.f65325a;
                c19643c2.f65262c = str;
                c19657o.f65325a = c19643c2;
                c19644c02.f65275j = c19657o;
            }
            return c19644c02;
        }
        String strM55653j = C19652j.m55653j(c19644c0.f65266a, c19644c02.f65266a);
        if (strM55653j != null && !C19598b.m55455u(strM55653j)) {
            c19644c0.f65266a = strM55653j;
        }
        String strM55653j2 = C19652j.m55653j(c19644c0.f65276k, c19644c02.f65276k);
        if (strM55653j2 != null && !C19598b.m55455u(strM55653j2)) {
            c19644c0.f65276k = strM55653j2;
        }
        String strM55653j3 = C19652j.m55653j(c19644c0.f65267b, c19644c02.f65267b);
        if (strM55653j3 != null && !C19598b.m55455u(strM55653j3)) {
            c19644c0.f65267b = strM55653j3;
        }
        String strM55653j4 = C19652j.m55653j(c19644c0.f65268c, c19644c02.f65268c);
        if (strM55653j4 != null && !C19598b.m55455u(strM55653j4)) {
            c19644c0.f65268c = strM55653j4;
        }
        c19644c0.f65270e = C19652j.m55656m(c19644c0.f65270e, c19644c02.f65270e);
        c19644c0.f65271f = C19652j.m55656m(c19644c0.f65271f, c19644c02.f65272g);
        c19644c0.f65272g = C19652j.m55656m(c19644c0.f65272g, c19644c02.f65272g);
        c19644c0.f65275j = C19652j.m55650g(c19644c0.f65275j, c19644c02.f65275j, c19664vM55636d);
        c19644c0.f65273h = C19652j.m55656m(c19644c0.f65273h, c19644c02.f65273h);
        c19644c0.f65274i = C19652j.m55656m(c19644c0.f65274i, c19644c02.f65274i);
        return c19644c0;
    }

    /* renamed from: g */
    public C19646d0 m55627g(int i14) {
        C19646d0 c19646d0;
        C19649g c19649g = this.f65254a;
        JSONObject jSONObjectM55635b = c19649g.m55635b();
        C19667y c19667y = null;
        JSONObject jSONObject = (jSONObjectM55635b == null || !jSONObjectM55635b.has(OTUXParamsKeys.OT_VENDOR_LIST_THEME)) ? null : jSONObjectM55635b.getJSONObject(OTUXParamsKeys.OT_VENDOR_LIST_THEME);
        if (jSONObject != null) {
            c19646d0 = new C19646d0();
            if (jSONObject.has("backgroundColor")) {
                c19646d0.f65278a = jSONObject.getString("backgroundColor");
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR)) {
                c19646d0.f65279b = jSONObject.getString(OTUXParamsKeys.OT_UX_LINE_BREAK_COLOR);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_FILTER_COLOR_ON)) {
                c19646d0.f65283f = jSONObject.getString(OTUXParamsKeys.OT_UX_FILTER_COLOR_ON);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_FILTER_COLOR_OFF)) {
                c19646d0.f65284g = jSONObject.getString(OTUXParamsKeys.OT_UX_FILTER_COLOR_OFF);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_FILTER_SELECTION_COLOR)) {
                c19646d0.f65285h = jSONObject.getString(OTUXParamsKeys.OT_UX_FILTER_SELECTION_COLOR);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_ON)) {
                c19646d0.f65280c = jSONObject.getString(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_ON);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_OFF)) {
                c19646d0.f65281d = jSONObject.getString(OTUXParamsKeys.OT_UX_TOGGLE_THUMB_COLOR_OFF);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_TOGGLE_TRACK_COLOR)) {
                c19646d0.f65282e = jSONObject.getString(OTUXParamsKeys.OT_UX_TOGGLE_TRACK_COLOR);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_RIGHT_CHEVRON_COLOR)) {
                c19646d0.f65286i = jSONObject.getString(OTUXParamsKeys.OT_UX_RIGHT_CHEVRON_COLOR);
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_SEARCH_BAR)) {
                c19646d0.f65291n = C19649g.m55633f(jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_SEARCH_BAR));
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_FILTER_NAVIGATION_TEXT)) {
                c19646d0.f65287j = c19649g.m55638g(jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_FILTER_NAVIGATION_TEXT));
            }
            if (jSONObject.has("title")) {
                c19646d0.f65288k = c19649g.m55638g(jSONObject.getJSONObject("title"));
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_ALLOW_ALL_TOGGLE_TEXT)) {
                c19646d0.f65289l = c19649g.m55638g(jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_ALLOW_ALL_TOGGLE_TEXT));
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_FILTER_ITEM_TITLE_TEXT)) {
                c19646d0.f65290m = c19649g.m55638g(jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_FILTER_ITEM_TITLE_TEXT));
            }
            if (jSONObject.has(OTUXParamsKeys.OT_UX_BUTTONS)) {
                JSONObject jSONObject2 = jSONObject.getJSONObject(OTUXParamsKeys.OT_UX_BUTTONS);
                if (jSONObject2.has(OTUXParamsKeys.OT_UX_BACK_BUTTON_COLOR)) {
                    c19646d0.f65294q = jSONObject2.getString(OTUXParamsKeys.OT_UX_BACK_BUTTON_COLOR);
                }
                if (jSONObject2.has(OTUXParamsKeys.OT_UX_VL_CONFIRM_CHOICE)) {
                    c19646d0.f65292o = c19649g.m55634a(jSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_VL_CONFIRM_CHOICE));
                }
                if (jSONObject2.has(OTUXParamsKeys.OT_UX_APPLY_FILTER_BUTTON)) {
                    c19646d0.f65293p = c19649g.m55634a(jSONObject2.getJSONObject(OTUXParamsKeys.OT_UX_APPLY_FILTER_BUTTON));
                }
            }
        } else {
            c19646d0 = null;
        }
        JSONObject jSONObjectM55635b2 = c19649g.m55635b();
        JSONObject jSONObject3 = (jSONObjectM55635b2 == null || !jSONObjectM55635b2.has("pageHeader")) ? null : jSONObjectM55635b2.getJSONObject("pageHeader");
        if (jSONObject3 != null) {
            c19667y = new C19667y();
            C19643c c19643c = new C19643c();
            c19643c.f65260a = C19649g.m55632c(jSONObject3);
            if (jSONObject3.has(OTUXParamsKeys.OT_UX_TEXT_COLOR)) {
                c19643c.f65262c = jSONObject3.getString(OTUXParamsKeys.OT_UX_TEXT_COLOR);
            }
            c19667y.f65426a = c19643c;
        }
        if (c19667y != null) {
            (c19646d0 == null ? new C19646d0() : c19646d0).f65295r = c19667y;
        }
        C19646d0 c19646d0M55679k = this.f65255b.m55679k(i14);
        this.f65257d.getClass();
        if (c19646d0 == null) {
            return c19646d0M55679k;
        }
        if (c19646d0M55679k != null) {
            String strM55653j = C19652j.m55653j(c19646d0.f65294q, c19646d0M55679k.f65294q);
            if (strM55653j != null && !C19598b.m55455u(strM55653j)) {
                c19646d0.f65294q = strM55653j;
            }
            String strM55653j2 = C19652j.m55653j(c19646d0.f65278a, c19646d0M55679k.f65278a);
            if (strM55653j2 != null && !C19598b.m55455u(strM55653j2)) {
                c19646d0.f65278a = strM55653j2;
            }
            String strM55653j3 = C19652j.m55653j(c19646d0.f65286i, c19646d0M55679k.f65286i);
            if (strM55653j3 != null && !C19598b.m55455u(strM55653j3)) {
                c19646d0.f65286i = strM55653j3;
            }
            c19646d0.f65288k = C19652j.m55656m(c19646d0.f65288k, c19646d0M55679k.f65288k);
            c19646d0.f65287j = C19652j.m55656m(c19646d0.f65287j, c19646d0M55679k.f65287j);
            c19646d0.f65290m = C19652j.m55654k(c19646d0.f65290m, c19646d0M55679k.f65290m);
            String strM55653j4 = C19652j.m55653j(c19646d0.f65285h, c19646d0M55679k.f65285h);
            Objects.requireNonNull(strM55653j4);
            c19646d0.f65285h = strM55653j4;
            c19646d0.f65291n = C19652j.m55644a(c19646d0.f65291n, c19646d0M55679k.f65291n);
            c19646d0.f65292o = C19652j.m55655l(c19646d0.f65292o, c19646d0M55679k.f65292o);
            c19646d0.f65293p = C19652j.m55655l(c19646d0.f65293p, c19646d0M55679k.f65293p);
            String strM55653j5 = C19652j.m55653j(c19646d0.f65283f, c19646d0M55679k.f65283f);
            Objects.requireNonNull(strM55653j5);
            c19646d0.f65283f = strM55653j5;
            String strM55653j6 = C19652j.m55653j(c19646d0.f65284g, c19646d0M55679k.f65284g);
            Objects.requireNonNull(strM55653j6);
            c19646d0.f65284g = strM55653j6;
            c19646d0.f65289l = C19652j.m55656m(c19646d0.f65289l, c19646d0M55679k.f65289l);
            String strM55653j7 = C19652j.m55653j(c19646d0.f65280c, c19646d0M55679k.f65280c);
            if (strM55653j7 != null && !C19598b.m55455u(strM55653j7)) {
                c19646d0.f65280c = strM55653j7;
            }
            String strM55653j8 = C19652j.m55653j(c19646d0.f65281d, c19646d0M55679k.f65281d);
            if (strM55653j8 != null && !C19598b.m55455u(strM55653j8)) {
                c19646d0.f65281d = strM55653j8;
            }
        }
        return c19646d0;
    }

    public C19642b0(@NonNull Context context, int i14) {
        this.f65254a = new C19649g(context);
        this.f65255b = new C19660r(context, i14);
    }
}
