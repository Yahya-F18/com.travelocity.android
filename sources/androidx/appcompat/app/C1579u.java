package androidx.appcompat.app;

import java.util.LinkedHashSet;
import java.util.Locale;
import p308i3.C33550h;

/* compiled from: LocaleOverlayHelper.java */
/* renamed from: androidx.appcompat.app.u */
/* loaded from: classes.dex */
public final class C1579u {
    /* renamed from: a */
    public static C33550h m5095a(C33550h c33550h, C33550h c33550h2) {
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        int i14 = 0;
        while (i14 < c33550h.m99664f() + c33550h2.m99664f()) {
            Locale localeM99662c = i14 < c33550h.m99664f() ? c33550h.m99662c(i14) : c33550h2.m99662c(i14 - c33550h.m99664f());
            if (localeM99662c != null) {
                linkedHashSet.add(localeM99662c);
            }
            i14++;
        }
        return C33550h.m99658a((Locale[]) linkedHashSet.toArray(new Locale[linkedHashSet.size()]));
    }

    /* renamed from: b */
    public static C33550h m5096b(C33550h c33550h, C33550h c33550h2) {
        return (c33550h == null || c33550h.m99663e()) ? C33550h.m99660d() : m5095a(c33550h, c33550h2);
    }
}
