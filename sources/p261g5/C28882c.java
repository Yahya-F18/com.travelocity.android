package p261g5;

import android.os.Bundle;
import android.text.Spannable;
import android.text.Spanned;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import java.util.ArrayList;

/* compiled from: CustomSpanBundler.java */
/* renamed from: g5.c */
/* loaded from: classes.dex */
public final class C28882c {

    /* renamed from: a */
    public static final String f107154a = C4197k0.m19193E0(0);

    /* renamed from: b */
    public static final String f107155b = C4197k0.m19193E0(1);

    /* renamed from: c */
    public static final String f107156c = C4197k0.m19193E0(2);

    /* renamed from: d */
    public static final String f107157d = C4197k0.m19193E0(3);

    /* renamed from: e */
    public static final String f107158e = C4197k0.m19193E0(4);

    /* renamed from: a */
    public static ArrayList<Bundle> m86036a(Spanned spanned) {
        ArrayList<Bundle> arrayList = new ArrayList<>();
        for (C28885f c28885f : (C28885f[]) spanned.getSpans(0, spanned.length(), C28885f.class)) {
            arrayList.add(m86037b(spanned, c28885f, 1, c28885f.m86040b()));
        }
        for (C28887h c28887h : (C28887h[]) spanned.getSpans(0, spanned.length(), C28887h.class)) {
            arrayList.add(m86037b(spanned, c28887h, 2, c28887h.m86043b()));
        }
        for (C28883d c28883d : (C28883d[]) spanned.getSpans(0, spanned.length(), C28883d.class)) {
            arrayList.add(m86037b(spanned, c28883d, 3, null));
        }
        return arrayList;
    }

    /* renamed from: b */
    public static Bundle m86037b(Spanned spanned, Object obj, int i14, Bundle bundle) {
        Bundle bundle2 = new Bundle();
        bundle2.putInt(f107154a, spanned.getSpanStart(obj));
        bundle2.putInt(f107155b, spanned.getSpanEnd(obj));
        bundle2.putInt(f107156c, spanned.getSpanFlags(obj));
        bundle2.putInt(f107157d, i14);
        if (bundle != null) {
            bundle2.putBundle(f107158e, bundle);
        }
        return bundle2;
    }

    /* renamed from: c */
    public static void m86038c(Bundle bundle, Spannable spannable) {
        int i14 = bundle.getInt(f107154a);
        int i15 = bundle.getInt(f107155b);
        int i16 = bundle.getInt(f107156c);
        int i17 = bundle.getInt(f107157d, -1);
        Bundle bundle2 = bundle.getBundle(f107158e);
        if (i17 == 1) {
            spannable.setSpan(C28885f.m86039a((Bundle) C4176a.m19074e(bundle2)), i14, i15, i16);
        } else if (i17 == 2) {
            spannable.setSpan(C28887h.m86042a((Bundle) C4176a.m19074e(bundle2)), i14, i15, i16);
        } else {
            if (i17 != 3) {
                return;
            }
            spannable.setSpan(new C28883d(), i14, i15, i16);
        }
    }
}
