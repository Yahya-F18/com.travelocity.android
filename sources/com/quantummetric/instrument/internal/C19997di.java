package com.quantummetric.instrument.internal;

import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.p125lx.common.MapConstants;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import com.quantummetric.instrument.QuantumMetric;
import com.quantummetric.instrument.internal.C19945bm;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.Objects;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.quantummetric.instrument.internal.di */
/* loaded from: classes11.dex */
public final class C19997di {

    /* renamed from: l */
    private static boolean f67436l;

    /* renamed from: m */
    private static boolean f67437m;

    /* renamed from: a */
    private final C19985cy f67438a;

    /* renamed from: b */
    private final List<e> f67439b = new CopyOnWriteArrayList();

    /* renamed from: c */
    private final List<e> f67440c = new CopyOnWriteArrayList();

    /* renamed from: d */
    private final List<e> f67441d = new CopyOnWriteArrayList();

    /* renamed from: e */
    private final List<e> f67442e = new CopyOnWriteArrayList();

    /* renamed from: f */
    private final Set<String> f67443f = Collections.newSetFromMap(new ConcurrentHashMap());

    /* renamed from: g */
    private final List<i> f67444g = new CopyOnWriteArrayList();

    /* renamed from: h */
    private final List<g> f67445h = new CopyOnWriteArrayList();

    /* renamed from: i */
    private final List<k> f67446i = new CopyOnWriteArrayList();

    /* renamed from: j */
    private final List<k> f67447j = new CopyOnWriteArrayList();

    /* renamed from: k */
    private final List<k> f67448k = new CopyOnWriteArrayList();

    /* renamed from: n */
    private boolean f67449n;

    /* renamed from: o */
    private final C20043s f67450o;

    /* renamed from: com.quantummetric.instrument.internal.di$a */
    public static class a extends b {

        /* renamed from: a */
        String f67456a;

        /* renamed from: b */
        String f67457b;

        /* renamed from: c */
        boolean f67458c;

        /* renamed from: d */
        String f67459d;

        /* renamed from: e */
        int f67460e;

        /* renamed from: f */
        String f67461f;

        /* renamed from: g */
        String f67462g;

        /* renamed from: h */
        String f67463h;

        /* renamed from: i */
        String f67464i;

        /* renamed from: j */
        boolean f67465j;

        /* renamed from: k */
        String f67466k;

        /* renamed from: l */
        String f67467l;

        /* renamed from: m */
        String f67468m;

        /* renamed from: n */
        String f67469n;

        public a(JSONObject jSONObject) throws JSONException {
            super(jSONObject);
            JSONObject jSONObject2 = jSONObject.getJSONObject(C19994df.f67365E);
            JSONObject jSONObject3 = jSONObject.getJSONObject(C19994df.f67364D);
            this.f67456a = jSONObject3.getString("regex");
            this.f67457b = jSONObject3.optString("httpstatus_regex");
            this.f67458c = jSONObject2.optBoolean("value_in_request");
            this.f67459d = jSONObject2.optString("transaction_currency_key");
            this.f67461f = jSONObject2.optString("target_currency_code", "USD");
            this.f67460e = jSONObject2.optInt("multiply_by", 1);
            this.f67462g = jSONObject2.optString("match_res_regex");
            this.f67463h = jSONObject2.optString("get_res_regex");
            this.f67464i = jSONObject2.optString("empty_res_regex");
            this.f67465j = jSONObject2.optBoolean("fire_no_value");
            this.f67466k = jSONObject2.optString("header");
            this.f67467l = jSONObject2.optString("json_key");
            this.f67468m = jSONObject2.optString("javascript");
            this.f67469n = jSONObject2.optString("cookie");
        }
    }

    /* renamed from: com.quantummetric.instrument.internal.di$b */
    public static class b {

        /* renamed from: o */
        String f67470o;

        /* renamed from: p */
        int f67471p;

        /* renamed from: q */
        int f67472q;

        /* renamed from: r */
        String f67473r;

        /* renamed from: s */
        String f67474s;

        /* renamed from: t */
        String f67475t;

        /* renamed from: u */
        boolean f67476u;

        /* renamed from: v */
        boolean f67477v;

        public b(JSONObject jSONObject) throws JSONException {
            this.f67470o = jSONObject.optString("type");
            this.f67471p = jSONObject.getInt("event_id");
            this.f67472q = jSONObject.getInt("flags");
            this.f67473r = jSONObject.optString("session", C19994df.f67361A);
            this.f67474s = jSONObject.optString("hit", C19994df.f67361A);
            this.f67475t = jSONObject.optString("fix_value");
            this.f67476u = jSONObject.optBoolean("reset_session");
            this.f67477v = jSONObject.optBoolean("reset_user");
        }
    }

    /* renamed from: com.quantummetric.instrument.internal.di$c */
    public static class c {

        /* renamed from: a */
        String f67478a;

        /* renamed from: b */
        String f67479b;

        /* renamed from: c */
        String f67480c;

        /* renamed from: d */
        boolean f67481d;

        public c(JSONObject jSONObject, e eVar) {
            if (jSONObject != null) {
                this.f67478a = jSONObject.optString("json_key");
                this.f67479b = jSONObject.optString("contains");
                this.f67480c = jSONObject.optString("regex");
                this.f67481d = jSONObject.optBoolean("req", eVar.f67494f);
            }
        }
    }

    /* renamed from: com.quantummetric.instrument.internal.di$d */
    public static class d {

        /* renamed from: a */
        final int f67482a;

        /* renamed from: b */
        final int f67483b;

        /* renamed from: c */
        final boolean f67484c;

        /* renamed from: d */
        public int f67485d = -1;

        /* renamed from: e */
        private String f67486e;

        /* renamed from: f */
        private boolean f67487f;

        /* renamed from: g */
        private boolean f67488g;

        /* renamed from: h */
        private final String f67489h;

        /* renamed from: i */
        private final boolean f67490i;

        /* renamed from: j */
        private final boolean f67491j;

        /* renamed from: k */
        private final Set<f> f67492k;

        public d(b bVar) {
            this.f67486e = bVar.f67470o;
            this.f67482a = bVar.f67471p;
            this.f67483b = bVar.f67472q;
            boolean zEquals = bVar.f67473r.equals(C19994df.f67362B);
            this.f67484c = zEquals;
            this.f67488g = !zEquals && bVar.f67473r.equals(C19994df.f67363C);
            this.f67487f = !bVar.f67474s.equals(C19994df.f67361A);
            this.f67489h = bVar.f67475t;
            this.f67490i = bVar.f67476u;
            this.f67491j = bVar.f67477v;
            this.f67492k = Collections.newSetFromMap(new ConcurrentHashMap());
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: a */
        public boolean m56930a(f fVar) {
            boolean z14 = this.f67484c && this.f67485d != -1;
            boolean z15 = !z14;
            C19985cy c19985cyM56806a = C19985cy.m56806a();
            if (c19985cyM56806a.m56816b() && !z14) {
                int iM57131a = c19985cyM56806a.m56819e().m57131a();
                if (this.f67487f) {
                    z15 = this.f67485d != iM57131a;
                }
                if (z15 && this.f67488g) {
                    z15 = !this.f67492k.contains(fVar);
                }
                if (z15) {
                    this.f67485d = iM57131a;
                    this.f67492k.add(fVar);
                }
            }
            return z15;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: b */
        public void m56932b(f fVar) {
            C19985cy c19985cyM56806a = C19985cy.m56806a();
            if (c19985cyM56806a.m56816b()) {
                if (!C20020ed.m57232b(this.f67489h)) {
                    fVar = new f(this.f67489h);
                }
                c19985cyM56806a.m56819e().m57132a(this.f67482a, fVar.f67512a, fVar.f67513b, C19999dk.m57003b(this.f67483b, fVar.f67514c));
                boolean z14 = this.f67491j;
                if (z14 || this.f67490i) {
                    QuantumMetric.resetSession(z14);
                }
            }
        }

        /* renamed from: a */
        public final boolean m56933a(String str) {
            return m56930a(new f(str));
        }

        /* renamed from: b */
        public final void m56934b(String str) {
            m56932b(new f(str));
        }
    }

    /* renamed from: com.quantummetric.instrument.internal.di$e */
    public static class e extends d {

        /* renamed from: e */
        String f67493e;

        /* renamed from: f */
        boolean f67494f;

        /* renamed from: g */
        String f67495g;

        /* renamed from: h */
        String f67496h;

        /* renamed from: i */
        int f67497i;

        /* renamed from: j */
        String f67498j;

        /* renamed from: k */
        String f67499k;

        /* renamed from: l */
        String f67500l;

        /* renamed from: m */
        String f67501m;

        /* renamed from: n */
        boolean f67502n;

        /* renamed from: o */
        String f67503o;

        /* renamed from: p */
        String f67504p;

        /* renamed from: q */
        public List<c> f67505q;

        /* renamed from: r */
        String f67506r;

        /* renamed from: s */
        String f67507s;

        /* renamed from: t */
        private String f67508t;

        /* renamed from: u */
        private String f67509u;

        /* renamed from: v */
        private String f67510v;

        /* renamed from: w */
        private String f67511w;

        public e(a aVar) {
            super(aVar);
            this.f67493e = aVar.f67456a;
            this.f67508t = aVar.f67457b;
            this.f67494f = aVar.f67458c;
            this.f67496h = aVar.f67459d;
            this.f67498j = aVar.f67461f;
            this.f67497i = aVar.f67460e;
            this.f67505q = new ArrayList();
            this.f67499k = aVar.f67462g;
            this.f67500l = aVar.f67463h;
            this.f67501m = aVar.f67464i;
            this.f67502n = aVar.f67465j;
            this.f67504p = aVar.f67466k;
            String str = aVar.f67467l;
            this.f67495g = str;
            this.f67506r = aVar.f67468m;
            this.f67507s = aVar.f67469n;
            if (str.contains(FlightsConstants.PLUS_OPERATOR)) {
                String[] strArrSplit = this.f67495g.split(Pattern.quote(FlightsConstants.PLUS_OPERATOR));
                if (strArrSplit.length == 2) {
                    this.f67495g = strArrSplit[0];
                    this.f67503o = strArrSplit[1];
                }
            }
        }

        /* renamed from: a */
        public final void m56939a(String str, String str2, String str3) {
            this.f67509u = str;
            this.f67510v = str2;
            this.f67511w = str3;
        }

        /* renamed from: a */
        public final boolean m56940a() {
            return !C20020ed.m57232b(this.f67509u);
        }

        /* renamed from: a */
        public static /* synthetic */ boolean m56936a(e eVar, String str, String str2) {
            if (C20020ed.m57214a(str, eVar.f67493e)) {
                return C20020ed.m57220a(str2, eVar.f67508t) || C20020ed.m57214a(str2, eVar.f67508t);
            }
            return false;
        }
    }

    /* renamed from: com.quantummetric.instrument.internal.di$f */
    public static final class f {

        /* renamed from: a */
        private final String f67512a;

        /* renamed from: b */
        private final JSONObject f67513b;

        /* renamed from: c */
        private C19991dc[] f67514c;

        public f(String str) {
            this.f67512a = str;
            this.f67513b = null;
        }

        /* renamed from: a */
        public final void m56944a(C19991dc... c19991dcArr) {
            this.f67514c = c19991dcArr;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || f.class != obj.getClass()) {
                return false;
            }
            JSONObject jSONObject = this.f67513b;
            if (jSONObject == null) {
                f fVar = (f) obj;
                if (fVar.f67513b == null) {
                    return Objects.equals(this.f67512a, fVar.f67512a);
                }
            }
            return C20019ec.m57181a(jSONObject, ((f) obj).f67513b);
        }

        public final int hashCode() {
            JSONObject jSONObject = this.f67513b;
            return jSONObject != null ? C20019ec.m57178a(jSONObject) : Objects.hashCode(this.f67512a);
        }

        public f(String str, JSONObject jSONObject) {
            this.f67512a = str;
            this.f67513b = jSONObject;
        }
    }

    /* renamed from: com.quantummetric.instrument.internal.di$g */
    public static class g extends d {

        /* renamed from: e */
        String f67515e;

        public g(h hVar) {
            super(hVar);
            this.f67515e = hVar.f67516a;
        }
    }

    /* renamed from: com.quantummetric.instrument.internal.di$h */
    public static class h extends b {

        /* renamed from: a */
        String f67516a;

        public h(JSONObject jSONObject) throws JSONException {
            JSONObject jSONObjectOptJSONObject;
            super(jSONObject);
            JSONObject jSONObjectOptJSONObject2 = jSONObject.optJSONObject(C19994df.f67364D);
            if (jSONObjectOptJSONObject2 == null || (jSONObjectOptJSONObject = jSONObjectOptJSONObject2.optJSONObject("class_matches")) == null) {
                return;
            }
            this.f67516a = jSONObjectOptJSONObject.optString("class_name");
        }
    }

    /* renamed from: com.quantummetric.instrument.internal.di$i */
    public static class i extends d {

        /* renamed from: e */
        String f67517e;

        /* renamed from: f */
        String f67518f;

        /* renamed from: g */
        String f67519g;

        /* renamed from: h */
        String f67520h;

        /* renamed from: i */
        boolean f67521i;

        /* renamed from: j */
        private int[] f67522j;

        /* renamed from: k */
        private int[] f67523k;

        public i(j jVar) {
            super(jVar);
            this.f67517e = jVar.f67524a;
            this.f67518f = jVar.f67525b;
            this.f67519g = jVar.f67526c;
            this.f67520h = jVar.f67527d;
            this.f67522j = C20020ed.m57259i(jVar.f67528e);
            this.f67523k = C20020ed.m57259i(jVar.f67529f);
            this.f67521i = jVar.f67530g;
        }

        /* renamed from: b */
        private boolean m56946b(View view) {
            if (!(view instanceof ViewGroup)) {
                return m56949e(view);
            }
            int i14 = 0;
            while (true) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (i14 >= viewGroup.getChildCount()) {
                    return false;
                }
                if (m56946b(viewGroup.getChildAt(i14))) {
                    return true;
                }
                i14++;
            }
        }

        /* renamed from: c */
        private String m56947c(View view) {
            String strM56947c = null;
            if (!(view instanceof ViewGroup)) {
                if (view instanceof TextView) {
                    TextView textView = (TextView) view;
                    if (textView.getText() != null && textView.getText().length() > 1) {
                        return textView.getText().toString();
                    }
                }
                return null;
            }
            int i14 = 0;
            while (true) {
                ViewGroup viewGroup = (ViewGroup) view;
                if (i14 >= viewGroup.getChildCount()) {
                    break;
                }
                strM56947c = m56947c(viewGroup.getChildAt(i14));
                if (!C20020ed.m57232b(strM56947c)) {
                    break;
                }
                i14++;
            }
            return strM56947c;
        }

        /* renamed from: d */
        private boolean m56948d(View view) {
            try {
                return m56949e(C20020ed.m57193a(view, this.f67522j));
            } catch (Exception unused) {
                return false;
            }
        }

        /* renamed from: e */
        private boolean m56949e(View view) {
            if (!(view instanceof TextView)) {
                return false;
            }
            TextView textView = (TextView) view;
            return (textView.getText() == null || C20020ed.m57232b(this.f67520h) || !C20020ed.m57214a(textView.getText().toString(), this.f67520h)) ? false : true;
        }

        /* renamed from: a */
        public final String m56950a(View view) {
            CharSequence text;
            try {
                View viewM57193a = C20020ed.m57193a(view, this.f67523k);
                return (!(viewM57193a instanceof TextView) || (text = ((TextView) viewM57193a).getText()) == null || text.length() <= 0) ? "" : text.toString();
            } catch (Exception unused) {
                return "";
            }
        }

        /* renamed from: a */
        public static /* synthetic */ String m56945a(i iVar, View view) {
            if (view instanceof TextView) {
                TextView textView = (TextView) view;
                if (textView.getText() != null) {
                    return textView.getText().toString();
                }
            }
            return iVar.m56947c(view);
        }

        /* renamed from: a */
        public final boolean m56951a(Object obj, String str) {
            boolean zM57232b = C20020ed.m57232b(this.f67520h);
            if (!zM57232b && C20029j.m57339c(obj) && !C20020ed.m57232b(str)) {
                zM57232b = C20020ed.m57214a(str, this.f67520h);
            }
            if (zM57232b || !(obj instanceof View)) {
                return zM57232b;
            }
            View view = (View) obj;
            return this.f67522j.length == 0 ? m56946b(view) : m56948d(view);
        }
    }

    /* renamed from: com.quantummetric.instrument.internal.di$j */
    public static class j extends b {

        /* renamed from: a */
        String f67524a;

        /* renamed from: b */
        String f67525b;

        /* renamed from: c */
        String f67526c;

        /* renamed from: d */
        String f67527d;

        /* renamed from: e */
        String f67528e;

        /* renamed from: f */
        String f67529f;

        /* renamed from: g */
        public boolean f67530g;

        public j(JSONObject jSONObject) throws JSONException {
            super(jSONObject);
            JSONObject jSONObject2 = jSONObject.getJSONObject(C19994df.f67364D);
            this.f67524a = jSONObject2.optString("view_class");
            this.f67525b = jSONObject2.optString("activity_class");
            this.f67526c = jSONObject2.optString("view_rid");
            this.f67527d = jSONObject2.optString("button_text");
            this.f67528e = jSONObject2.optString("indexes");
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(C19994df.f67365E);
            if (jSONObjectOptJSONObject != null) {
                this.f67529f = jSONObjectOptJSONObject.optString("path");
                this.f67530g = jSONObjectOptJSONObject.optBoolean("search_text");
            }
        }
    }

    /* renamed from: com.quantummetric.instrument.internal.di$k */
    public static class k extends d {

        /* renamed from: e */
        String f67531e;

        /* renamed from: f */
        String f67532f;

        /* renamed from: g */
        boolean f67533g;

        /* renamed from: h */
        Pattern f67534h;

        /* renamed from: i */
        private String f67535i;

        /* renamed from: j */
        private String f67536j;

        /* renamed from: k */
        private boolean f67537k;

        /* renamed from: l */
        private boolean f67538l;

        /* renamed from: m */
        private String f67539m;

        /* renamed from: n */
        private boolean f67540n;

        /* renamed from: o */
        private String f67541o;

        public k(l lVar) {
            super(lVar);
            this.f67541o = "";
            this.f67531e = lVar.f67542a;
            this.f67532f = lVar.f67543b;
            this.f67535i = lVar.f67544c;
            this.f67536j = lVar.f67545d;
            boolean zM57232b = C20020ed.m57232b(lVar.f67546e);
            this.f67533g = !zM57232b;
            this.f67534h = !zM57232b ? C20020ed.m57240c(lVar.f67546e) : null;
            this.f67537k = lVar.f67550i;
            this.f67538l = lVar.f67548g;
            this.f67539m = lVar.f67547f;
            this.f67540n = lVar.f67549h;
            if (!C19997di.f67436l && !C20020ed.m57232b(this.f67532f)) {
                C19997di.m56913d();
            }
            if (C19997di.f67437m || this.f67534h == null) {
                return;
            }
            C19997di.m56915f();
        }

        /* renamed from: a */
        public final void m56952a() {
            if ((C20020ed.m57232b(this.f67531e) && C20020ed.m57232b(this.f67532f) && this.f67534h == null) || C20020ed.m57232b(this.f67541o) || !m56933a(this.f67541o)) {
                return;
            }
            m56934b(this.f67541o);
        }

        /* renamed from: a */
        public final void m56953a(CharSequence charSequence, C19945bm.b bVar) {
            String string;
            if (bVar == null || charSequence == null) {
                string = null;
            } else {
                try {
                    string = charSequence.toString();
                } catch (Exception unused) {
                    return;
                }
            }
            boolean zM56458e = !C20020ed.m57232b(string) && !(this.f67540n && (bVar.mo56510a() || bVar.mo56512b())) && (C20020ed.m57232b(this.f67539m) || !C20020ed.m57214a(string, this.f67539m));
            if (zM56458e && this.f67538l && (bVar.mo56518h() instanceof View)) {
                zM56458e = C20020ed.m57245d((View) bVar.mo56518h());
            }
            if (zM56458e && !C20020ed.m57232b(this.f67535i)) {
                zM56458e = C19985cy.m56806a().m56829o().m56458e(this.f67535i);
            }
            if (zM56458e) {
                this.f67541o = string;
                if (!C20020ed.m57232b(this.f67536j)) {
                    StringBuilder sb4 = new StringBuilder();
                    Matcher matcher = Pattern.compile(this.f67536j, 2).matcher(this.f67541o);
                    while (matcher.find()) {
                        sb4.append(matcher.group());
                    }
                    this.f67541o = sb4.toString();
                }
                if (this.f67537k) {
                    m56952a();
                }
            }
        }
    }

    /* renamed from: com.quantummetric.instrument.internal.di$l */
    public static class l extends b {

        /* renamed from: a */
        String f67542a;

        /* renamed from: b */
        String f67543b;

        /* renamed from: c */
        String f67544c;

        /* renamed from: d */
        String f67545d;

        /* renamed from: e */
        String f67546e;

        /* renamed from: f */
        String f67547f;

        /* renamed from: g */
        boolean f67548g;

        /* renamed from: h */
        boolean f67549h;

        /* renamed from: i */
        boolean f67550i;

        public l(JSONObject jSONObject) throws JSONException {
            super(jSONObject);
            this.f67542a = null;
            JSONObject jSONObjectOptJSONObject = jSONObject.optJSONObject(C19994df.f67364D);
            JSONObject jSONObject2 = jSONObject.getJSONObject(C19994df.f67365E);
            if (jSONObjectOptJSONObject != null) {
                this.f67550i = jSONObjectOptJSONObject.optBoolean("self");
                this.f67544c = jSONObjectOptJSONObject.optString("activity");
            }
            this.f67542a = jSONObject2.optString("id");
            this.f67543b = jSONObject2.optString("contain");
            this.f67546e = jSONObject2.optString("regex");
            this.f67545d = jSONObject2.optString("result_regex");
            this.f67548g = jSONObject2.optBoolean("require_visibility");
            this.f67549h = jSONObject2.optBoolean("ignore_masked");
            this.f67547f = jSONObject2.optString("ignore_regex");
        }
    }

    public C19997di(C19985cy c19985cy) {
        this.f67450o = new C20043s(c19985cy.m56829o(), c19985cy.m56826l());
        this.f67438a = c19985cy;
    }

    /* renamed from: d */
    public static /* synthetic */ boolean m56913d() {
        f67436l = true;
        return true;
    }

    /* renamed from: f */
    public static /* synthetic */ boolean m56915f() {
        f67437m = true;
        return true;
    }

    /* renamed from: a */
    public final C20043s m56916a() {
        return this.f67450o;
    }

    /* renamed from: b */
    public final void m56925b() {
        this.f67439b.clear();
        this.f67441d.clear();
        this.f67440c.clear();
        this.f67442e.clear();
        this.f67443f.clear();
        this.f67444g.clear();
        this.f67445h.clear();
        this.f67446i.clear();
        this.f67447j.clear();
        this.f67448k.clear();
        f67436l = false;
        f67437m = false;
        this.f67450o.m57421a();
    }

    /* renamed from: c */
    public final k m56928c(String str) {
        for (k kVar : this.f67446i) {
            if (kVar.f67531e.equals(str)) {
                return kVar;
            }
        }
        return null;
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public String m56906a(e eVar, String str, String str2) throws NumberFormatException {
        try {
            str = str.replaceAll("[^.0123456789]", "");
            double dM57183a = Double.parseDouble(str);
            if (!C20020ed.m57232b(str2) && this.f67438a.m56817c()) {
                C19973cm c19973cmM56820f = this.f67438a.m56820f();
                double dM56654a = c19973cmM56820f.m56654a(eVar.f67498j);
                double dM56654a2 = c19973cmM56820f.m56654a(str2);
                if (dM56654a > MapConstants.DEFAULT_COORDINATE && dM56654a2 > MapConstants.DEFAULT_COORDINATE) {
                    dM57183a = C20020ed.m57183a(dM56654a, dM56654a2, dM57183a);
                }
            }
            return Long.toString(Math.round(eVar.f67497i * dM57183a));
        } catch (Exception unused) {
            return str;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public final void m56926b(String str, C19945bm.b bVar) {
        if (f67437m) {
            for (k kVar : this.f67448k) {
                if (C20020ed.m57217a(str, kVar.f67534h)) {
                    AbstractC19924at abstractC19924at = (AbstractC19924at) bVar;
                    if ((C20020ed.m57232b(kVar.f67531e) || abstractC19924at == null) ? true : kVar.f67531e.equals(abstractC19924at.mo56350a_())) {
                        kVar.m56953a(str, bVar);
                    }
                }
            }
        }
    }

    /* renamed from: b */
    public final boolean m56927b(String str) {
        if (C20020ed.m57232b(str)) {
            return false;
        }
        return C20020ed.m57216a(str, this.f67443f);
    }

    /* renamed from: a */
    private String m56908a(String str, String str2) {
        if (C20020ed.m57232b(str)) {
            return null;
        }
        String[] strArrSplit = str.split(Pattern.quote(TypeaheadConstants.DOT_VALUE));
        if (str2.contains(strArrSplit[strArrSplit.length - 1])) {
            return m56909a(strArrSplit, str2);
        }
        return null;
    }

    /* renamed from: a */
    private String m56909a(String[] strArr, Object obj) throws JSONException, NumberFormatException {
        int i14;
        try {
            Object obj2 = obj instanceof String ? new Object() : obj;
            for (int i15 = 0; i15 < strArr.length; i15++) {
                try {
                    i14 = Integer.parseInt(strArr[i15]);
                    if (i15 == 0 && (obj instanceof String)) {
                        obj2 = new JSONArray((String) obj);
                    }
                } catch (NumberFormatException unused) {
                }
                if (obj2 instanceof JSONArray) {
                    obj2 = ((JSONArray) obj2).get(i14);
                } else {
                    if (i15 == 0 && (obj instanceof String)) {
                        obj2 = new JSONObject((String) obj);
                    }
                    if (strArr[i15].equals("*")) {
                        if (i15 < strArr.length - 1 && (obj2 instanceof JSONArray)) {
                            JSONArray jSONArray = (JSONArray) obj2;
                            int length = (strArr.length - i15) - 1;
                            String[] strArr2 = new String[length];
                            System.arraycopy(strArr, i15 + 1, strArr2, 0, length);
                            for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                                String strM56909a = m56909a(strArr2, jSONArray.get(i16));
                                if (!C20020ed.m57232b(strM56909a)) {
                                    return strM56909a;
                                }
                            }
                        }
                        return null;
                    }
                    if (obj2 instanceof JSONObject) {
                        obj2 = ((JSONObject) obj2).get(strArr[i15]);
                    }
                }
            }
            return obj2.toString();
        } catch (Exception unused2) {
            return null;
        }
    }

    /* renamed from: a */
    public final void m56917a(int i14, String str, JSONObject jSONObject, C19991dc... c19991dcArr) {
        if (i14 >= 0) {
            try {
                Iterator it = Arrays.asList(this.f67439b, this.f67440c, this.f67441d, this.f67442e, this.f67444g, this.f67445h, this.f67446i, this.f67447j, this.f67448k).iterator();
                loop0: while (it.hasNext()) {
                    for (d dVar : (List) it.next()) {
                        if (dVar.f67482a == i14) {
                            break loop0;
                        }
                    }
                }
                dVar = null;
            } catch (Throwable unused) {
                return;
            }
        } else {
            dVar = null;
        }
        if (dVar == null) {
            this.f67438a.m56819e().m57132a(i14, str, jSONObject, c19991dcArr);
            return;
        }
        f fVar = new f(str, jSONObject);
        fVar.m56944a(c19991dcArr);
        if (dVar.m56930a(fVar) || !this.f67449n) {
            dVar.m56932b(fVar);
        }
    }

    /* renamed from: a */
    public final void m56918a(TextView textView, C19962cb c19962cb) throws Resources.NotFoundException {
        k kVarM56928c;
        String strM57195a = C20020ed.m57195a((View) textView);
        if (C20020ed.m57232b(strM57195a) || (kVarM56928c = m56928c(strM57195a)) == null) {
            return;
        }
        kVarM56928c.m56953a(textView.getText(), c19962cb);
    }

    /* JADX INFO: Access modifiers changed from: private */
    /* renamed from: a */
    public void m56910a(e eVar, String str) {
        k kVarM56928c;
        if (str.equals("EMPTY_RESULT_KEY")) {
            str = "";
        }
        eVar.m56934b(str);
        if (C20020ed.m57232b(eVar.f67503o) || (kVarM56928c = m56928c(eVar.f67503o)) == null) {
            return;
        }
        kVarM56928c.m56952a();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:107:0x01a3  */
    /* JADX WARN: Removed duplicated region for block: B:184:0x0127 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:187:0x0010 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:191:0x007e A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:195:? A[LOOP:1: B:14:0x003e->B:195:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:28:0x007b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a1  */
    /* JADX WARN: Type inference failed for: r9v33, types: [com.quantummetric.instrument.internal.di$1] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m56919a(com.quantummetric.instrument.internal.C20008dt.c r18) {
        /*
            Method dump skipped, instructions count: 665
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.quantummetric.instrument.internal.C19997di.m56919a(com.quantummetric.instrument.internal.dt$c):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:56:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x009c A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0018 A[SYNTHETIC] */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m56920a(java.lang.Object r6, java.lang.String r7, java.lang.String r8, java.lang.String r9, java.lang.String r10, boolean r11) {
        /*
            r5 = this;
            if (r6 == 0) goto Lc3
            com.quantummetric.instrument.internal.cy r0 = r5.f67438a     // Catch: java.lang.Exception -> Lc3
            boolean r0 = r0.m56816b()     // Catch: java.lang.Exception -> Lc3
            if (r0 == 0) goto Lc3
            java.util.List<com.quantummetric.instrument.internal.di$i> r0 = r5.f67444g     // Catch: java.lang.Exception -> Lc3
            int r0 = r0.size()     // Catch: java.lang.Exception -> Lc3
            if (r0 <= 0) goto Lc3
            java.util.List<com.quantummetric.instrument.internal.di$i> r0 = r5.f67444g     // Catch: java.lang.Exception -> Lc3
            java.util.Iterator r0 = r0.iterator()     // Catch: java.lang.Exception -> Lc3
        L18:
            boolean r1 = r0.hasNext()     // Catch: java.lang.Exception -> Lc3
            if (r1 == 0) goto Lc3
            java.lang.Object r1 = r0.next()     // Catch: java.lang.Exception -> Lc3
            com.quantummetric.instrument.internal.di$i r1 = (com.quantummetric.instrument.internal.C19997di.i) r1     // Catch: java.lang.Exception -> Lc3
            boolean r2 = r1.f67484c     // Catch: java.lang.Exception -> Lc3
            if (r2 == 0) goto L2e
            int r2 = r1.f67485d     // Catch: java.lang.Exception -> Lc3
            r3 = -1
            if (r2 == r3) goto L2e
            goto L18
        L2e:
            java.lang.String r2 = r1.f67518f     // Catch: java.lang.Exception -> Lc3
            boolean r2 = com.quantummetric.instrument.internal.C20020ed.m57232b(r2)     // Catch: java.lang.Exception -> Lc3
            if (r2 != 0) goto L44
            com.quantummetric.instrument.internal.cy r2 = r5.f67438a     // Catch: java.lang.Exception -> Lc3
            com.quantummetric.instrument.internal.b r2 = r2.m56829o()     // Catch: java.lang.Exception -> Lc3
            java.lang.String r3 = r1.f67518f     // Catch: java.lang.Exception -> Lc3
            boolean r2 = r2.m56458e(r3)     // Catch: java.lang.Exception -> Lc3
            if (r2 == 0) goto L18
        L44:
            if (r11 != 0) goto L5d
            java.lang.String r2 = r1.f67519g     // Catch: java.lang.Exception -> Lc3
            boolean r2 = com.quantummetric.instrument.internal.C20020ed.m57232b(r2)     // Catch: java.lang.Exception -> Lc3
            if (r2 != 0) goto L5d
            java.lang.String r2 = r1.f67519g     // Catch: java.lang.Exception -> Lc3
            boolean r2 = r2.equals(r8)     // Catch: java.lang.Exception -> Lc3
            if (r2 == 0) goto L5d
            boolean r2 = r1.m56951a(r6, r10)     // Catch: java.lang.Exception -> Lc3
            if (r2 == 0) goto L5d
        L5c:
            goto L94
        L5d:
            if (r11 != 0) goto L74
            boolean r2 = com.quantummetric.instrument.internal.C20020ed.m57232b(r9)     // Catch: java.lang.Exception -> Lc3
            if (r2 != 0) goto L74
            java.lang.String r2 = r1.f67517e     // Catch: java.lang.Exception -> Lc3
            boolean r2 = r2.equals(r9)     // Catch: java.lang.Exception -> Lc3
            if (r2 == 0) goto L74
            boolean r2 = r1.m56951a(r6, r10)     // Catch: java.lang.Exception -> Lc3
            if (r2 == 0) goto L74
            goto L5c
        L74:
            java.lang.String r2 = r1.f67520h     // Catch: java.lang.Exception -> Lc3
            boolean r2 = com.quantummetric.instrument.internal.C20020ed.m57232b(r2)     // Catch: java.lang.Exception -> Lc3
            if (r2 != 0) goto L99
            java.lang.String r2 = r1.f67519g     // Catch: java.lang.Exception -> Lc3
            boolean r2 = com.quantummetric.instrument.internal.C20020ed.m57232b(r2)     // Catch: java.lang.Exception -> Lc3
            if (r2 == 0) goto L99
            java.lang.String r2 = r1.f67517e     // Catch: java.lang.Exception -> Lc3
            boolean r2 = com.quantummetric.instrument.internal.C20020ed.m57232b(r2)     // Catch: java.lang.Exception -> Lc3
            if (r2 == 0) goto L99
            java.lang.String r2 = r1.f67520h     // Catch: java.lang.Exception -> Lc3
            boolean r2 = com.quantummetric.instrument.internal.C20020ed.m57214a(r7, r2)     // Catch: java.lang.Exception -> Lc3
            if (r2 == 0) goto L99
        L94:
            boolean r2 = r1.m56933a(r7)     // Catch: java.lang.Exception -> Lc3
            goto L9a
        L99:
            r2 = 0
        L9a:
            if (r2 == 0) goto L18
            boolean r2 = r6 instanceof android.view.View     // Catch: java.lang.Exception -> Lc3
            if (r2 == 0) goto Lbd
            r2 = r6
            android.view.View r2 = (android.view.View) r2     // Catch: java.lang.Exception -> Lc3
            java.lang.String r3 = r1.m56950a(r2)     // Catch: java.lang.Exception -> Lc3
            boolean r4 = com.quantummetric.instrument.internal.C20020ed.m57232b(r3)     // Catch: java.lang.Exception -> Lc3
            if (r4 != 0) goto Lae
            goto Lbe
        Lae:
            boolean r3 = r1.f67521i     // Catch: java.lang.Exception -> Lc3
            if (r3 == 0) goto Lbd
            java.lang.String r3 = com.quantummetric.instrument.internal.C19997di.i.m56945a(r1, r2)     // Catch: java.lang.Exception -> Lc3
            boolean r2 = com.quantummetric.instrument.internal.C20020ed.m57232b(r3)     // Catch: java.lang.Exception -> Lc3
            if (r2 != 0) goto Lbd
            goto Lbe
        Lbd:
            r3 = r7
        Lbe:
            r1.m56934b(r3)     // Catch: java.lang.Exception -> Lc3
            goto L18
        Lc3:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.quantummetric.instrument.internal.C19997di.m56920a(java.lang.Object, java.lang.String, java.lang.String, java.lang.String, java.lang.String, boolean):void");
    }

    /* renamed from: a */
    public final void m56921a(String str) {
        if (C20020ed.m57232b(str) || !this.f67438a.m56816b()) {
            return;
        }
        for (g gVar : this.f67445h) {
            if (!gVar.f67484c || gVar.f67485d == -1) {
                if (gVar.f67515e.equals(str) && gVar.m56933a("")) {
                    gVar.m56934b("");
                    return;
                }
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: a */
    public final void m56922a(String str, C19945bm.b bVar) {
        if (f67436l) {
            for (k kVar : this.f67447j) {
                if (str.contains(kVar.f67532f)) {
                    AbstractC19924at abstractC19924at = (AbstractC19924at) bVar;
                    if ((C20020ed.m57232b(kVar.f67531e) || abstractC19924at == null) ? true : kVar.f67531e.equals(abstractC19924at.mo56350a_())) {
                        kVar.m56953a(str, bVar);
                    }
                }
            }
        }
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Removed duplicated region for block: B:46:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:4:0x0024  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x00f6  */
    /* renamed from: a */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final void m56923a(org.json.JSONObject r17) throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 474
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: com.quantummetric.instrument.internal.C19997di.m56923a(org.json.JSONObject):void");
    }

    /* renamed from: a */
    public final void m56924a(boolean z14) {
        this.f67449n = z14;
    }
}
