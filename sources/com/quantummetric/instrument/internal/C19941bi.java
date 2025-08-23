package com.quantummetric.instrument.internal;

import android.view.View;
import android.widget.AbsListView;
import android.widget.HorizontalScrollView;
import android.widget.ScrollView;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import java.util.ArrayList;
import java.util.List;
import org.json.JSONObject;

/* renamed from: com.quantummetric.instrument.internal.bi */
/* loaded from: classes11.dex */
public final class C19941bi extends C19965ce {

    /* renamed from: A */
    static boolean f66972A = true;

    /* renamed from: B */
    static boolean f66973B = false;

    /* renamed from: C */
    private static int f66974C;

    /* renamed from: D */
    private static List<String> f66975D = new ArrayList();

    public C19941bi(View view) {
        super(view);
    }

    /* renamed from: b */
    public static boolean m56494b(View view) {
        return C20029j.m57328a(view) || (view instanceof AbsListView) || C20029j.m57333b(view);
    }

    /* renamed from: c */
    public static boolean m56495c(View view) {
        if (view != null) {
            return (view instanceof ScrollView) || (view instanceof HorizontalScrollView) || C20029j.m57351g((Object) view) || C20029j.m57333b(view) || f66975D.contains(view.getClass().getSimpleName());
        }
        return false;
    }

    @Override // com.quantummetric.instrument.internal.C19965ce, com.quantummetric.instrument.internal.AbstractC19923as
    /* renamed from: a */
    public final void mo56320a(C20001dm c20001dm) {
        int i14;
        if (this.f67128E.get() != null) {
            super.mo56320a(c20001dm);
            c20001dm.m57008a((C20001dm) "<div id=\"").m57008a((C20001dm) C19989da.m56850a(this.f67128E.get())).m57008a((C20001dm) "\" style=\"");
            AbstractC19924at abstractC19924at = this.f66776e;
            if (abstractC19924at instanceof C19958bz) {
                if (((C19958bz) abstractC19924at).f67073A) {
                    c20001dm.m57009a(HeadingElement.JSON_PROPERTY_OVERFLOW, "scroll");
                } else {
                    c20001dm.m57010a(C19994df.f67388aa, (String) Integer.valueOf(C20020ed.m57222b(-r0.f67076t)), C19994df.f67397e);
                    c20001dm.m57010a(C19994df.f67389ab, (String) Integer.valueOf(C20020ed.m57222b(-r0.f67077u)), C19994df.f67397e);
                }
                int i15 = f66974C;
                if (i15 > 0 && (i14 = this.f66781j) > i15) {
                    c20001dm.m57009a(C19994df.f67384X, (String) Integer.valueOf((i14 - f66974C) - 1));
                }
            }
            c20001dm.m57008a((C20001dm) "\" class=\"s\">");
        }
    }

    @Override // com.quantummetric.instrument.internal.C19965ce, com.quantummetric.instrument.internal.AbstractC19923as
    /* renamed from: j */
    public final void mo56335j() {
        super.mo56335j();
        if (this.f67128E.get() != null) {
            f66974C = C20020ed.m57222b(r2.getPaddingRight());
        }
    }

    /* renamed from: a */
    public static void m56492a(JSONObject jSONObject) {
        f66975D = C19973cm.m56649a(jSONObject, "custom_scroll");
        f66972A = jSONObject.optBoolean("scroll_divs", f66972A);
        f66973B = jSONObject.optBoolean("scroll_divs_lists", f66973B);
    }

    /* renamed from: a */
    public static boolean m56493a(View view) {
        return m56495c(view) || C20029j.m57328a(view) || (view instanceof AbsListView) || C20029j.m57333b(view);
    }
}
