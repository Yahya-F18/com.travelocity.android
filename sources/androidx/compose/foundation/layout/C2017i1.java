package androidx.compose.foundation.layout;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42754c;
import p396l2.C42759h;
import p501p1.InterfaceC59308x;

/* compiled from: Padding.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J&\u0010\u000f\u001a\u00020\f*\u00020\u00072\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016ø\u0001\u0000¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\u0013\"\u0004\b\u0014\u0010\u0006\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0015"}, m122960d2 = {"Landroidx/compose/foundation/layout/i1;", "Lp1/x;", "Landroidx/compose/ui/Modifier$a;", "Landroidx/compose/foundation/layout/f1;", "paddingValues", "<init>", "(Landroidx/compose/foundation/layout/f1;)V", "Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "measurable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;", "measure", "d", "Landroidx/compose/foundation/layout/f1;", "H1", "()Landroidx/compose/foundation/layout/f1;", "I1", "foundation-layout_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.layout.i1 */
/* loaded from: classes.dex */
public final class C2017i1 extends Modifier.AbstractC3066a implements InterfaceC59308x {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public InterfaceC2006f1 paddingValues;

    /* compiled from: Padding.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.layout.i1$a */
    public static final class a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3298c1 f10196d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC3327m0 f10197e;

        /* renamed from: f */
        public final /* synthetic */ C2017i1 f10198f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC3298c1 abstractC3298c1, InterfaceC3327m0 interfaceC3327m0, C2017i1 c2017i1) {
            super(1);
            this.f10196d = abstractC3298c1;
            this.f10197e = interfaceC3327m0;
            this.f10198f = c2017i1;
        }

        /* renamed from: a */
        public final void m7494a(@NotNull AbstractC3298c1.a aVar) {
            AbstractC3298c1.a.m14004i(aVar, this.f10196d, this.f10197e.mo6757S0(this.f10198f.getPaddingValues().mo7410b(this.f10197e.getLayoutDirection())), this.f10197e.mo6757S0(this.f10198f.getPaddingValues().getTop()), 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m7494a(aVar);
            return Unit.f159932a;
        }
    }

    public C2017i1(@NotNull InterfaceC2006f1 interfaceC2006f1) {
        this.paddingValues = interfaceC2006f1;
    }

    @NotNull
    /* renamed from: H1, reason: from getter */
    public final InterfaceC2006f1 getPaddingValues() {
        return this.paddingValues;
    }

    /* renamed from: I1 */
    public final void m7493I1(@NotNull InterfaceC2006f1 interfaceC2006f1) {
        this.paddingValues = interfaceC2006f1;
    }

    @Override // p501p1.InterfaceC59308x
    @NotNull
    /* renamed from: measure-3p2s80s */
    public InterfaceC3324l0 mo279706measure3p2s80s(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull InterfaceC3318j0 interfaceC3318j0, long j14) {
        float f14 = 0;
        if (C42759h.m134761m(this.paddingValues.mo7410b(interfaceC3327m0.getLayoutDirection()), C42759h.m134762p(f14)) < 0 || C42759h.m134761m(this.paddingValues.getTop(), C42759h.m134762p(f14)) < 0 || C42759h.m134761m(this.paddingValues.mo7411c(interfaceC3327m0.getLayoutDirection()), C42759h.m134762p(f14)) < 0 || C42759h.m134761m(this.paddingValues.getBottom(), C42759h.m134762p(f14)) < 0) {
            throw new IllegalArgumentException("Padding must be non-negative");
        }
        int iMo6757S0 = interfaceC3327m0.mo6757S0(this.paddingValues.mo7410b(interfaceC3327m0.getLayoutDirection())) + interfaceC3327m0.mo6757S0(this.paddingValues.mo7411c(interfaceC3327m0.getLayoutDirection()));
        int iMo6757S02 = interfaceC3327m0.mo6757S0(this.paddingValues.getTop()) + interfaceC3327m0.mo6757S0(this.paddingValues.getBottom());
        AbstractC3298c1 abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(C42754c.m134753o(j14, -iMo6757S0, -iMo6757S02));
        return InterfaceC3327m0.m14130T0(interfaceC3327m0, C42754c.m134747i(j14, abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() + iMo6757S0), C42754c.m134746h(j14, abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() + iMo6757S02), null, new a(abstractC3298c1Mo14089Y0, interfaceC3327m0, this), 4, null);
    }
}
