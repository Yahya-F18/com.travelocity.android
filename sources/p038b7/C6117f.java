package p038b7;

import android.text.Spannable;
import android.text.SpannableStringBuilder;
import android.text.style.AbsoluteSizeSpan;
import android.text.style.BackgroundColorSpan;
import android.text.style.ForegroundColorSpan;
import android.text.style.RelativeSizeSpan;
import android.text.style.StrikethroughSpan;
import android.text.style.StyleSpan;
import android.text.style.TypefaceSpan;
import android.text.style.UnderlineSpan;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import androidx.media3.common.util.C4203p;
import java.util.ArrayDeque;
import java.util.Map;
import p261g5.C28883d;
import p261g5.C28885f;
import p261g5.C28886g;
import p261g5.C28887h;

/* compiled from: TtmlRenderUtil.java */
/* renamed from: b7.f */
/* loaded from: classes12.dex */
public final class C6117f {
    /* renamed from: a */
    public static void m27145a(Spannable spannable, int i14, int i15, C6118g c6118g, C6114c c6114c, Map<String, C6118g> map, int i16) {
        C6114c c6114cM27149e;
        C6118g c6118gM27150f;
        int i17;
        if (c6118g.m27173l() != -1) {
            spannable.setSpan(new StyleSpan(c6118g.m27173l()), i14, i15, 33);
        }
        if (c6118g.m27180s()) {
            spannable.setSpan(new StrikethroughSpan(), i14, i15, 33);
        }
        if (c6118g.m27181t()) {
            spannable.setSpan(new UnderlineSpan(), i14, i15, 33);
        }
        if (c6118g.m27178q()) {
            C28886g.m86041a(spannable, new ForegroundColorSpan(c6118g.m27164c()), i14, i15, 33);
        }
        if (c6118g.m27177p()) {
            C28886g.m86041a(spannable, new BackgroundColorSpan(c6118g.m27163b()), i14, i15, 33);
        }
        if (c6118g.m27165d() != null) {
            C28886g.m86041a(spannable, new TypefaceSpan(c6118g.m27165d()), i14, i15, 33);
        }
        if (c6118g.m27176o() != null) {
            C6113b c6113b = (C6113b) C4176a.m19074e(c6118g.m27176o());
            int i18 = c6113b.f31978a;
            if (i18 == -1) {
                i18 = (i16 == 2 || i16 == 1) ? 3 : 1;
                i17 = 1;
            } else {
                i17 = c6113b.f31979b;
            }
            int i19 = c6113b.f31980c;
            if (i19 == -2) {
                i19 = 1;
            }
            C28886g.m86041a(spannable, new C28887h(i18, i17, i19), i14, i15, 33);
        }
        int iM27171j = c6118g.m27171j();
        if (iM27171j == 2) {
            C6114c c6114cM27148d = m27148d(c6114c, map);
            if (c6114cM27148d != null && (c6114cM27149e = m27149e(c6114cM27148d, map)) != null) {
                if (c6114cM27149e.m27120g() != 1 || c6114cM27149e.m27119f(0).f31982b == null) {
                    C4203p.m19340f("TtmlRenderUtil", "Skipping rubyText node without exactly one text child.");
                } else {
                    String str = (String) C4197k0.m19260i(c6114cM27149e.m27119f(0).f31982b);
                    C6118g c6118gM27150f2 = m27150f(c6114cM27149e.f31986f, c6114cM27149e.m27124l(), map);
                    int iM27170i = c6118gM27150f2 != null ? c6118gM27150f2.m27170i() : -1;
                    if (iM27170i == -1 && (c6118gM27150f = m27150f(c6114cM27148d.f31986f, c6114cM27148d.m27124l(), map)) != null) {
                        iM27170i = c6118gM27150f.m27170i();
                    }
                    spannable.setSpan(new C28885f(str, iM27170i), i14, i15, 33);
                }
            }
        } else if (iM27171j == 3 || iM27171j == 4) {
            spannable.setSpan(new C6112a(), i14, i15, 33);
        }
        if (c6118g.m27175n()) {
            C28886g.m86041a(spannable, new C28883d(), i14, i15, 33);
        }
        int iM27167f = c6118g.m27167f();
        if (iM27167f == 1) {
            C28886g.m86041a(spannable, new AbsoluteSizeSpan((int) c6118g.m27166e(), true), i14, i15, 33);
        } else if (iM27167f == 2) {
            C28886g.m86041a(spannable, new RelativeSizeSpan(c6118g.m27166e()), i14, i15, 33);
        } else {
            if (iM27167f != 3) {
                return;
            }
            C28886g.m86041a(spannable, new RelativeSizeSpan(c6118g.m27166e() / 100.0f), i14, i15, 33);
        }
    }

    /* renamed from: b */
    public static String m27146b(String str) {
        return str.replaceAll("\r\n", "\n").replaceAll(" *\n *", "\n").replaceAll("\n", " ").replaceAll("[ \t\\x0B\f\r]+", " ");
    }

    /* renamed from: c */
    public static void m27147c(SpannableStringBuilder spannableStringBuilder) {
        int length = spannableStringBuilder.length() - 1;
        while (length >= 0 && spannableStringBuilder.charAt(length) == ' ') {
            length--;
        }
        if (length < 0 || spannableStringBuilder.charAt(length) == '\n') {
            return;
        }
        spannableStringBuilder.append('\n');
    }

    /* renamed from: d */
    public static C6114c m27148d(C6114c c6114c, Map<String, C6118g> map) {
        while (c6114c != null) {
            C6118g c6118gM27150f = m27150f(c6114c.f31986f, c6114c.m27124l(), map);
            if (c6118gM27150f != null && c6118gM27150f.m27171j() == 1) {
                return c6114c;
            }
            c6114c = c6114c.f31990j;
        }
        return null;
    }

    /* renamed from: e */
    public static C6114c m27149e(C6114c c6114c, Map<String, C6118g> map) {
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.push(c6114c);
        while (!arrayDeque.isEmpty()) {
            C6114c c6114c2 = (C6114c) arrayDeque.pop();
            C6118g c6118gM27150f = m27150f(c6114c2.f31986f, c6114c2.m27124l(), map);
            if (c6118gM27150f != null && c6118gM27150f.m27171j() == 3) {
                return c6114c2;
            }
            for (int iM27120g = c6114c2.m27120g() - 1; iM27120g >= 0; iM27120g--) {
                arrayDeque.push(c6114c2.m27119f(iM27120g));
            }
        }
        return null;
    }

    /* renamed from: f */
    public static C6118g m27150f(C6118g c6118g, String[] strArr, Map<String, C6118g> map) {
        int i14 = 0;
        if (c6118g == null) {
            if (strArr == null) {
                return null;
            }
            if (strArr.length == 1) {
                return map.get(strArr[0]);
            }
            if (strArr.length > 1) {
                C6118g c6118g2 = new C6118g();
                int length = strArr.length;
                while (i14 < length) {
                    c6118g2.m27162a(map.get(strArr[i14]));
                    i14++;
                }
                return c6118g2;
            }
        } else {
            if (strArr != null && strArr.length == 1) {
                return c6118g.m27162a(map.get(strArr[0]));
            }
            if (strArr != null && strArr.length > 1) {
                int length2 = strArr.length;
                while (i14 < length2) {
                    c6118g.m27162a(map.get(strArr[i14]));
                    i14++;
                }
            }
        }
        return c6118g;
    }
}
