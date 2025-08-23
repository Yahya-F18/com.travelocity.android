package p724x1;

import android.os.Build;
import android.text.Spannable;
import android.text.SpannableString;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import kotlin.Metadata;
import p004a2.C0117c;
import p258g2.C28728c;
import p307i2.C33514e;
import p307i2.C33515f;
import p307i2.C33519j;
import p396l2.C42773v;
import p396l2.C42774w;
import p724x1.C81409h0;
import p761y1.C84582x0;

/* compiled from: AndroidParagraph.android.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\r\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u001a\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001a\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u0005H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0007\u0010\u0004\u001a\u001a\u0010\n\u001a\u00020\u00022\u0006\u0010\t\u001a\u00020\bH\u0002ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u0004\u001a\u001a\u0010\r\u001a\u00020\u00022\u0006\u0010\f\u001a\u00020\u000bH\u0002ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u0004\u001a\u001a\u0010\u0010\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000eH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0004\u001a\u001b\u0010\u0013\u001a\u00020\u0002*\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0002H\u0002¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001f\u0010\u0019\u001a\u00020\u00172\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0013\u0010\u001c\u001a\u00020\u001b*\u00020\u001bH\u0002¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u0016\u0010\u001f\u001a\u00020\u0002*\u00020\u001eH\u0002ø\u0001\u0000¢\u0006\u0004\b\u001f\u0010\u0004\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006 "}, m122960d2 = {"Li2/j;", "align", "", "m", "(I)I", "Li2/e;", HeadingElement.JSON_PROPERTY_HYPHENS, "o", "Li2/f$b;", "breakStrategy", "n", "Li2/f$c;", "lineBreakStrictness", "p", "Li2/f$d;", "lineBreakWordStyle", "q", "Ly1/x0;", "maxHeight", "k", "(Ly1/x0;I)I", "Lx1/v0;", HeadingElement.JSON_PROPERTY_TEXT_STYLE, "", "ellipsis", "l", "(Lx1/v0;Z)Z", "", "j", "(Ljava/lang/CharSequence;)Ljava/lang/CharSequence;", "Lx1/h0;", "r", "ui-text_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: x1.b */
/* loaded from: classes.dex */
public final class C81396b {
    /* renamed from: j */
    public static final CharSequence m257409j(CharSequence charSequence) {
        if (charSequence.length() == 0) {
            return charSequence;
        }
        Spannable spannableString = charSequence instanceof Spannable ? (Spannable) charSequence : new SpannableString(charSequence);
        C28728c.m85656u(spannableString, new C0117c(), spannableString.length() - 1, spannableString.length() - 1);
        return spannableString;
    }

    /* renamed from: k */
    public static final int m257410k(C84582x0 c84582x0, int i14) {
        int lineCount = c84582x0.getLineCount();
        for (int i15 = 0; i15 < lineCount; i15++) {
            if (c84582x0.m266199l(i15) > i14) {
                return i15;
            }
        }
        return c84582x0.getLineCount();
    }

    /* renamed from: l */
    public static final boolean m257411l(TextStyle textStyle, boolean z14) {
        if (z14 && !C42773v.m134863e(textStyle.m257825q(), C42774w.m134876f(0)) && !C42773v.m134863e(textStyle.m257825q(), C42773v.INSTANCE.m134870a())) {
            int iM257797A = textStyle.m257797A();
            C33519j.Companion companion = C33519j.INSTANCE;
            if (!C33519j.m99521k(iM257797A, companion.m99531g()) && !C33519j.m99521k(textStyle.m257797A(), companion.m99530f()) && !C33519j.m99521k(textStyle.m257797A(), companion.m99527c())) {
                return true;
            }
        }
        return false;
    }

    /* renamed from: m */
    public static final int m257412m(int i14) {
        C33519j.Companion companion = C33519j.INSTANCE;
        if (C33519j.m99521k(i14, companion.m99528d())) {
            return 3;
        }
        if (C33519j.m99521k(i14, companion.m99529e())) {
            return 4;
        }
        if (C33519j.m99521k(i14, companion.m99525a())) {
            return 2;
        }
        return (!C33519j.m99521k(i14, companion.m99530f()) && C33519j.m99521k(i14, companion.m99526b())) ? 1 : 0;
    }

    /* renamed from: n */
    public static final int m257413n(int i14) {
        C33515f.b.Companion companion = C33515f.b.INSTANCE;
        if (C33515f.b.m99457e(i14, companion.m99461c())) {
            return 0;
        }
        if (C33515f.b.m99457e(i14, companion.m99460b())) {
            return 1;
        }
        return C33515f.b.m99457e(i14, companion.m99459a()) ? 2 : 0;
    }

    /* renamed from: o */
    public static final int m257414o(int i14) {
        C33514e.Companion companion = C33514e.INSTANCE;
        if (C33514e.m99432g(i14, companion.m99436a())) {
            return Build.VERSION.SDK_INT <= 32 ? 2 : 4;
        }
        C33514e.m99432g(i14, companion.m99437b());
        return 0;
    }

    /* renamed from: p */
    public static final int m257415p(int i14) {
        C33515f.c.Companion companion = C33515f.c.INSTANCE;
        if (C33515f.c.m99467f(i14, companion.m99469a())) {
            return 0;
        }
        if (C33515f.c.m99467f(i14, companion.m99470b())) {
            return 1;
        }
        if (C33515f.c.m99467f(i14, companion.m99471c())) {
            return 2;
        }
        return C33515f.c.m99467f(i14, companion.m99472d()) ? 3 : 0;
    }

    /* renamed from: q */
    public static final int m257416q(int i14) {
        C33515f.d.Companion companion = C33515f.d.INSTANCE;
        return (!C33515f.d.m99476d(i14, companion.m99478a()) && C33515f.d.m99476d(i14, companion.m99479b())) ? 1 : 0;
    }

    /* renamed from: r */
    public static final int m257417r(int i14) {
        C81409h0.Companion companion = C81409h0.INSTANCE;
        return (!C81409h0.m257608d(i14, companion.m257609a()) && C81409h0.m257608d(i14, companion.m257610b())) ? 1 : 0;
    }
}
