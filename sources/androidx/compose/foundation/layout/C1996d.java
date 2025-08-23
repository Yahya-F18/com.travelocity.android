package androidx.compose.foundation.layout;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.AbstractC3290a;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.C42774w;
import p501p1.InterfaceC59308x;

/* compiled from: AlignmentLine.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ&\u0010\u0012\u001a\u00020\u000f*\u00020\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R(\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR(\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u001f\u0010\u001a\u001a\u0004\b \u0010\u001c\"\u0004\b!\u0010\u001e\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\""}, m122960d2 = {"Landroidx/compose/foundation/layout/d;", "Lp1/x;", "Landroidx/compose/ui/Modifier$a;", "Landroidx/compose/ui/layout/a;", "alignmentLine", "Ll2/v;", "before", "after", "<init>", "(Landroidx/compose/ui/layout/a;JJLkotlin/jvm/internal/DefaultConstructorMarker;)V", "Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "measurable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;", "measure", "d", "Landroidx/compose/ui/layout/a;", "getAlignmentLine", "()Landroidx/compose/ui/layout/a;", "I1", "(Landroidx/compose/ui/layout/a;)V", "e", "J", "getBefore-XSAIIZE", "()J", "J1", "(J)V", PhoneLaunchActivity.TAG, "getAfter-XSAIIZE", "H1", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.layout.d */
/* loaded from: classes.dex */
public final class C1996d extends Modifier.AbstractC3066a implements InterfaceC59308x {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public AbstractC3290a alignmentLine;

    /* renamed from: e, reason: from kotlin metadata */
    public long before;

    /* renamed from: f, reason: from kotlin metadata */
    public long after;

    public /* synthetic */ C1996d(AbstractC3290a abstractC3290a, long j14, long j15, DefaultConstructorMarker defaultConstructorMarker) {
        this(abstractC3290a, j14, j15);
    }

    /* renamed from: H1 */
    public final void m7315H1(long j14) {
        this.after = j14;
    }

    /* renamed from: I1 */
    public final void m7316I1(@NotNull AbstractC3290a abstractC3290a) {
        this.alignmentLine = abstractC3290a;
    }

    /* renamed from: J1 */
    public final void m7317J1(long j14) {
        this.before = j14;
    }

    @Override // p501p1.InterfaceC59308x
    @NotNull
    /* renamed from: measure-3p2s80s */
    public InterfaceC3324l0 mo279706measure3p2s80s(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull InterfaceC3318j0 interfaceC3318j0, long j14) {
        return C1988b.m7264c(interfaceC3327m0, this.alignmentLine, !C42774w.m134877g(this.before) ? interfaceC3327m0.mo6761o(this.before) : C42759h.INSTANCE.m134772c(), !C42774w.m134877g(this.after) ? interfaceC3327m0.mo6761o(this.after) : C42759h.INSTANCE.m134772c(), interfaceC3318j0, j14);
    }

    public C1996d(AbstractC3290a abstractC3290a, long j14, long j15) {
        this.alignmentLine = abstractC3290a;
        this.before = j14;
        this.after = j15;
    }
}
