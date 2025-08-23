package com.quantummetric.instrument.internal;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import java.util.ArrayList;
import java.util.List;

/* renamed from: com.quantummetric.instrument.internal.au */
/* loaded from: classes11.dex */
public final class C19925au extends C19965ce {

    /* renamed from: A */
    private static List<String> f66813A;

    public C19925au(View view) {
        super(view);
        if (f66813A == null) {
            f66813A = new ArrayList();
        }
        String strM56352a = m56352a("alertTitle", view);
        String strM56352a2 = m56352a(GrowthMobileProviderImpl.MESSAGE, view);
        if (C20020ed.m57232b(strM56352a) && C20020ed.m57232b(strM56352a2)) {
            return;
        }
        String str = strM56352a + "\n" + strM56352a2;
        if (C20020ed.m57216a(str, f66813A)) {
            return;
        }
        C20012dx.m57161a(-23, str, null, new C19991dc[0]);
    }

    /* renamed from: a */
    private String m56352a(String str, View view) {
        try {
            View viewM56354b = m56354b(str, view);
            if ((viewM56354b instanceof TextView) && ((TextView) viewM56354b).getText() != null) {
                C19963cc c19963cc = C19915ak.m56211a().get(Integer.valueOf(viewM56354b.hashCode()));
                if (c19963cc instanceof C19962cb) {
                    C19962cb c19962cb = (C19962cb) c19963cc;
                    if (c19962cb.f67108p || c19962cb.f67109q) {
                        return "";
                    }
                }
                return ((TextView) viewM56354b).getText().toString();
            }
        } catch (Exception unused) {
        }
        return "";
    }

    /* renamed from: b */
    private View m56354b(String str, View view) {
        View viewM56354b = null;
        if (!(view instanceof ViewGroup)) {
            if ((view instanceof TextView) && ((TextView) view).getText() != null && C20020ed.m57195a(view).equals(str)) {
                return view;
            }
            return null;
        }
        int i14 = 0;
        while (true) {
            ViewGroup viewGroup = (ViewGroup) view;
            if (i14 >= viewGroup.getChildCount() || (viewM56354b = m56354b(str, viewGroup.getChildAt(i14))) != null) {
                break;
            }
            i14++;
        }
        return viewM56354b;
    }

    /* renamed from: a */
    public static void m56353a(List<String> list) {
        f66813A = list;
    }
}
