package com.quantummetric.instrument.internal;

import android.R;
import android.content.res.ColorStateList;
import android.content.res.TypedArray;
import android.graphics.drawable.Drawable;
import android.util.TypedValue;
import android.view.View;
import android.widget.ProgressBar;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* renamed from: com.quantummetric.instrument.internal.bf */
/* loaded from: classes11.dex */
public final class C19938bf extends C19965ce {

    /* renamed from: A */
    public static boolean f66957A = true;

    /* renamed from: B */
    public static boolean f66958B = true;

    /* renamed from: C */
    public static int f66959C = 6;

    /* renamed from: D */
    static List<String> f66960D = new ArrayList();

    /* renamed from: F */
    private static List<a> f66961F = new ArrayList();

    /* renamed from: G */
    private boolean f66962G;

    /* renamed from: H */
    private int f66963H;

    /* renamed from: I */
    private int f66964I;

    /* renamed from: J */
    private int f66965J;

    /* renamed from: K */
    private int f66966K;

    /* renamed from: com.quantummetric.instrument.internal.bf$a */
    public static class a {

        /* renamed from: a */
        int f66968a;

        /* renamed from: b */
        String f66969b;

        /* renamed from: c */
        String f66970c;

        /* renamed from: d */
        String f66971d;

        public a(JSONObject jSONObject) {
            this.f66968a = jSONObject.optInt("event_id");
            this.f66969b = jSONObject.optString("id");
            this.f66970c = jSONObject.optString("class");
            this.f66971d = jSONObject.optString("page_regex");
        }
    }

    public C19938bf(View view) {
        super(view);
        this.f66962G = false;
        this.f66963H = 0;
        this.f66964I = 0;
        this.f66965J = 3;
        this.f66966K = 0;
    }

    /* renamed from: a */
    public static int m56486a(View view) {
        for (a aVar : f66961F) {
            boolean zEquals = !C20020ed.m57232b(aVar.f66969b) ? aVar.f66969b.equals(C20020ed.m57195a(view)) : true;
            if (zEquals && !C20020ed.m57232b(aVar.f66970c)) {
                zEquals = aVar.f66970c.equals(view.getClass().getSimpleName());
            }
            if (zEquals && !C20020ed.m57232b(aVar.f66971d)) {
                zEquals = C19985cy.m56806a().m56829o().m56460f(aVar.f66971d);
            }
            if (zEquals) {
                return aVar.f66968a;
            }
        }
        return 0;
    }

    /* renamed from: b */
    private static int m56488b(View view) {
        int color = 0;
        try {
            TypedArray typedArrayObtainStyledAttributes = view.getContext().obtainStyledAttributes(new TypedValue().data, new int[]{R.attr.colorAccent});
            color = typedArrayObtainStyledAttributes.getColor(0, 0);
            typedArrayObtainStyledAttributes.recycle();
            return color;
        } catch (Throwable unused) {
            return color;
        }
    }

    /* renamed from: f */
    public final void m56490f(C20001dm c20001dm) {
        int i14 = this.f66781j - this.f66963H;
        int i15 = this.f66782k - this.f66964I;
        int iMin = Math.min(i14, i15);
        int i16 = (this.f66781j - iMin) / 2;
        int i17 = (this.f66782k - iMin) / 2;
        if (i15 * i14 <= 0) {
            iMin = 0;
        }
        c20001dm.m57009a(C19994df.f67384X, (String) Integer.valueOf(iMin)).m57009a(C19994df.f67383W, (String) Integer.valueOf(iMin));
        if (i14 > 0) {
            int iRound = Math.round(iMin / 10);
            if (iRound > this.f66965J) {
                this.f66965J = iRound;
            }
            c20001dm.m57010a(C19994df.f67388aa, (String) Integer.valueOf(i16), C19994df.f67397e).m57010a(C19994df.f67389ab, (String) Integer.valueOf(i17), C19994df.f67397e).m57009a("border", this.f66965J + "px solid #f3f3f3").m57009a("border-top", this.f66965J + "px solid " + C20020ed.m57225b(this.f66966K));
        }
    }

    @Override // com.quantummetric.instrument.internal.C19965ce, com.quantummetric.instrument.internal.AbstractC19923as
    /* renamed from: j */
    public final void mo56335j() {
        super.mo56335j();
        View view = this.f67128E.get();
        if (f66957A && (view instanceof ProgressBar)) {
            ProgressBar progressBar = (ProgressBar) view;
            boolean zIsIndeterminate = progressBar.isIndeterminate();
            this.f66962G = zIsIndeterminate;
            if (zIsIndeterminate) {
                this.f66963H = C20020ed.m57222b(view.getPaddingLeft() + view.getPaddingRight());
                this.f66964I = C20020ed.m57222b(view.getPaddingTop() + view.getPaddingBottom());
                ColorStateList indeterminateTintList = progressBar.getIndeterminateTintList();
                if (indeterminateTintList != null) {
                    this.f66966K = indeterminateTintList.getDefaultColor();
                }
                if (this.f66966K == 0) {
                    this.f66966K = m56488b(view);
                }
            }
        }
    }

    /* renamed from: u */
    public final boolean m56491u() {
        return this.f66962G;
    }

    @Override // com.quantummetric.instrument.internal.C19965ce
    /* renamed from: a */
    public final void mo56489a(C19981cu c19981cu) {
        super.mo56489a(c19981cu);
        View view = this.f67128E.get();
        if (f66957A && !this.f66795x && (view instanceof ProgressBar)) {
            ProgressBar progressBar = (ProgressBar) view;
            boolean zIsIndeterminate = progressBar.isIndeterminate();
            Drawable indeterminateDrawable = zIsIndeterminate ? progressBar.getIndeterminateDrawable() : progressBar.getProgressDrawable();
            if (indeterminateDrawable != null && indeterminateDrawable.isVisible() && C20020ed.m57232b(this.f66775d)) {
                if (zIsIndeterminate && this.f66962G) {
                    return;
                }
                c19981cu.m56726a((C19963cc) this.f66776e, indeterminateDrawable, this.f66775d, new InterfaceC19990db<String>() { // from class: com.quantummetric.instrument.internal.bf.1
                    @Override // com.quantummetric.instrument.internal.InterfaceC19990db
                    /* renamed from: a */
                    public final /* bridge */ /* synthetic */ void mo56149a(String str) {
                        C19938bf.this.mo56321a(str);
                    }
                });
            }
        }
    }

    @Override // com.quantummetric.instrument.internal.C19965ce, com.quantummetric.instrument.internal.AbstractC19923as
    /* renamed from: a */
    public final void mo56320a(C20001dm c20001dm) {
        m56328d(c20001dm);
        if (this.f66962G) {
            c20001dm.m57008a((C20001dm) "<div id=\"").m57008a((C20001dm) (C19989da.m56874d(this.f66777f) + "-inner")).m57008a((C20001dm) "\"class=\"pb\" style=\"");
            m56490f(c20001dm);
            c20001dm.m57008a((C20001dm) "\"></div>");
        }
    }

    /* renamed from: a */
    public static void m56487a(JSONObject jSONObject) {
        if (jSONObject != null) {
            f66957A = jSONObject.optBoolean("enabled", f66957A);
            f66958B = jSONObject.optBoolean("lrs_enabled", f66958B);
            f66959C = jSONObject.optInt("lrs_threshold_sec", f66959C);
            f66960D = C19973cm.m56649a(jSONObject, "block_lrs");
            f66961F.clear();
            JSONArray jSONArrayOptJSONArray = jSONObject.optJSONArray("spinner_timing");
            if (jSONArrayOptJSONArray != null) {
                for (int i14 = 0; i14 < jSONArrayOptJSONArray.length(); i14++) {
                    JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i14);
                    if (jSONObjectOptJSONObject != null) {
                        a aVar = new a(jSONObjectOptJSONObject);
                        if (aVar.f66968a != 0) {
                            f66961F.add(aVar);
                        }
                    }
                }
            }
        }
    }
}
