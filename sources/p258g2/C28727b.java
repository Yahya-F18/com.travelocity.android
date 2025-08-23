package p258g2;

import android.text.Spannable;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p004a2.C0124j;
import p370k4.AbstractC38673e;
import p396l2.C42773v;
import p396l2.C42775x;
import p396l2.InterfaceC42755d;
import p724x1.C81400d;
import p724x1.C81442y;
import p724x1.Placeholder;

/* compiled from: PlaceholderExtensions.android.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\u001a/\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00030\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0000¢\u0006\u0004\b\b\u0010\t\u001a3\u0010\u000e\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\n\u001a\u00020\u00032\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u0006\u001a\u00020\u0005H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\"\u001e\u0010\u0015\u001a\u00020\u000b*\u00020\u00108BX\u0082\u0004¢\u0006\f\u0012\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0012\"\u001e\u0010\u001b\u001a\u00020\u000b*\u00020\u00168BX\u0082\u0004¢\u0006\f\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u001c"}, m122960d2 = {"Landroid/text/Spannable;", "", "Lx1/d$c;", "Lx1/x;", "placeholders", "Ll2/d;", "density", "", "d", "(Landroid/text/Spannable;Ljava/util/List;Ll2/d;)V", "placeholder", "", "start", "end", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/text/Spannable;Lx1/x;IILl2/d;)V", "Ll2/v;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(J)I", "getSpanUnit--R2X_6o$annotations", "(J)V", "spanUnit", "Lx1/y;", "b", "(I)I", "getSpanVerticalAlign-do9X-Gg$annotations", "(I)V", "spanVerticalAlign", "ui-text_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: g2.b */
/* loaded from: classes.dex */
public final class C28727b {
    /* renamed from: a */
    public static final int m85632a(long j14) {
        long jM134865g = C42773v.m134865g(j14);
        C42775x.Companion companion = C42775x.INSTANCE;
        if (C42775x.m134886g(jM134865g, companion.m134891b())) {
            return 0;
        }
        return C42775x.m134886g(jM134865g, companion.m134890a()) ? 1 : 2;
    }

    /* renamed from: b */
    public static final int m85633b(int i14) {
        C81442y.Companion companion = C81442y.INSTANCE;
        if (C81442y.m257857i(i14, companion.m257860a())) {
            return 0;
        }
        if (C81442y.m257857i(i14, companion.m257866g())) {
            return 1;
        }
        if (C81442y.m257857i(i14, companion.m257861b())) {
            return 2;
        }
        if (C81442y.m257857i(i14, companion.m257862c())) {
            return 3;
        }
        if (C81442y.m257857i(i14, companion.m257865f())) {
            return 4;
        }
        if (C81442y.m257857i(i14, companion.m257863d())) {
            return 5;
        }
        if (C81442y.m257857i(i14, companion.m257864e())) {
            return 6;
        }
        throw new IllegalStateException("Invalid PlaceholderVerticalAlign");
    }

    /* renamed from: c */
    public static final void m85634c(Spannable spannable, Placeholder placeholder, int i14, int i15, InterfaceC42755d interfaceC42755d) {
        for (Object obj : spannable.getSpans(i14, i15, AbstractC38673e.class)) {
            spannable.removeSpan((AbstractC38673e) obj);
        }
        C28728c.m85656u(spannable, new C0124j(C42773v.m134866h(placeholder.getWidth()), m85632a(placeholder.getWidth()), C42773v.m134866h(placeholder.getHeight()), m85632a(placeholder.getHeight()), interfaceC42755d.getFontScale() * interfaceC42755d.getDensity(), m85633b(placeholder.getPlaceholderVerticalAlign())), i14, i15);
    }

    /* renamed from: d */
    public static final void m85635d(@NotNull Spannable spannable, @NotNull List<C81400d.Range<Placeholder>> list, @NotNull InterfaceC42755d interfaceC42755d) {
        int size = list.size();
        for (int i14 = 0; i14 < size; i14++) {
            C81400d.Range<Placeholder> range = list.get(i14);
            m85634c(spannable, range.m257462a(), range.getStart(), range.getEnd(), interfaceC42755d);
        }
    }
}
