package androidx.media3.p022ui;

import android.text.Spannable;
import android.text.SpannableString;
import android.text.Spanned;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.RelativeSizeSpan;
import androidx.media3.common.util.C4176a;
import mm3.InterfaceC52610r;
import p261g5.C28880a;
import p261g5.InterfaceC28884e;

/* compiled from: SubtitleViewUtils.java */
/* renamed from: androidx.media3.ui.j0 */
/* loaded from: classes12.dex */
public final class C4574j0 {
    /* renamed from: a */
    public static /* synthetic */ boolean m21974a(Object obj) {
        return (obj instanceof AbsoluteSizeSpan) || (obj instanceof RelativeSizeSpan);
    }

    /* renamed from: b */
    public static /* synthetic */ boolean m21975b(Object obj) {
        return !(obj instanceof InterfaceC28884e);
    }

    /* renamed from: c */
    public static void m21976c(C28880a.b bVar) {
        bVar.m86018b();
        if (bVar.m86021e() instanceof Spanned) {
            if (!(bVar.m86021e() instanceof Spannable)) {
                bVar.m86031o(SpannableString.valueOf(bVar.m86021e()));
            }
            m21978e((Spannable) C4176a.m19074e(bVar.m86021e()), new InterfaceC52610r() { // from class: androidx.media3.ui.h0
                @Override // mm3.InterfaceC52610r
                public final boolean apply(Object obj) {
                    return C4574j0.m21975b(obj);
                }
            });
        }
        m21977d(bVar);
    }

    /* renamed from: d */
    public static void m21977d(C28880a.b bVar) {
        bVar.m86033q(-3.4028235E38f, Integer.MIN_VALUE);
        if (bVar.m86021e() instanceof Spanned) {
            if (!(bVar.m86021e() instanceof Spannable)) {
                bVar.m86031o(SpannableString.valueOf(bVar.m86021e()));
            }
            m21978e((Spannable) C4176a.m19074e(bVar.m86021e()), new InterfaceC52610r() { // from class: androidx.media3.ui.i0
                @Override // mm3.InterfaceC52610r
                public final boolean apply(Object obj) {
                    return C4574j0.m21974a(obj);
                }
            });
        }
    }

    /* renamed from: e */
    public static void m21978e(Spannable spannable, InterfaceC52610r<Object> interfaceC52610r) {
        for (Object obj : spannable.getSpans(0, spannable.length(), Object.class)) {
            if (interfaceC52610r.apply(obj)) {
                spannable.removeSpan(obj);
            }
        }
    }

    /* renamed from: f */
    public static float m21979f(int i14, float f14, int i15, int i16) {
        float f15;
        if (f14 == -3.4028235E38f) {
            return -3.4028235E38f;
        }
        if (i14 == 0) {
            f15 = i16;
        } else {
            if (i14 != 1) {
                if (i14 != 2) {
                    return -3.4028235E38f;
                }
                return f14;
            }
            f15 = i15;
        }
        return f14 * f15;
    }
}
