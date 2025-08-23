package p261g5;

import android.text.Spannable;

/* compiled from: SpanUtil.java */
/* renamed from: g5.g */
/* loaded from: classes.dex */
public final class C28886g {
    /* renamed from: a */
    public static void m86041a(Spannable spannable, Object obj, int i14, int i15, int i16) {
        for (Object obj2 : spannable.getSpans(i14, i15, obj.getClass())) {
            if (spannable.getSpanStart(obj2) == i14 && spannable.getSpanEnd(obj2) == i15 && spannable.getSpanFlags(obj2) == i16) {
                spannable.removeSpan(obj2);
            }
        }
        spannable.setSpan(obj, i14, i15, i16);
    }
}
