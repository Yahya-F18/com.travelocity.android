package androidx.compose.foundation.lazy;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.C42754c;
import p501p1.InterfaceC59308x;

/* compiled from: LazyItemScopeImpl.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B3\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005¢\u0006\u0004\b\t\u0010\nJ&\u0010\u0013\u001a\u00020\u0010*\u00020\u000b2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019R*\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR*\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b \u0010\u001b\u001a\u0004\b!\u0010\u001d\"\u0004\b\"\u0010\u001f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006#"}, m122960d2 = {"Landroidx/compose/foundation/lazy/b0;", "Lp1/x;", "Landroidx/compose/ui/Modifier$a;", "", "fraction", "Ln0/d3;", "", "widthState", "heightState", "<init>", "(FLn0/d3;Ln0/d3;)V", "Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "measurable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;", "measure", "d", "F", "getFraction", "()F", "H1", "(F)V", "e", "Ln0/d3;", "getWidthState", "()Ln0/d3;", "J1", "(Ln0/d3;)V", PhoneLaunchActivity.TAG, "getHeightState", "I1", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.lazy.b0 */
/* loaded from: classes.dex */
public final class C2081b0 extends Modifier.AbstractC3066a implements InterfaceC59308x {

    /* renamed from: d, reason: from kotlin metadata */
    public float fraction;

    /* renamed from: e, reason: from kotlin metadata */
    public InterfaceC53426d3<Integer> widthState;

    /* renamed from: f, reason: from kotlin metadata */
    public InterfaceC53426d3<Integer> heightState;

    /* compiled from: LazyItemScopeImpl.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.lazy.b0$a */
    public static final class a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3298c1 f10472d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC3298c1 abstractC3298c1) {
            super(1);
            this.f10472d = abstractC3298c1;
        }

        /* renamed from: a */
        public final void m7744a(@NotNull AbstractC3298c1.a aVar) {
            AbstractC3298c1.a.m14004i(aVar, this.f10472d, 0, 0, 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m7744a(aVar);
            return Unit.f159932a;
        }
    }

    public C2081b0(float f14, InterfaceC53426d3<Integer> interfaceC53426d3, InterfaceC53426d3<Integer> interfaceC53426d32) {
        this.fraction = f14;
        this.widthState = interfaceC53426d3;
        this.heightState = interfaceC53426d32;
    }

    /* renamed from: H1 */
    public final void m7741H1(float f14) {
        this.fraction = f14;
    }

    /* renamed from: I1 */
    public final void m7742I1(InterfaceC53426d3<Integer> interfaceC53426d3) {
        this.heightState = interfaceC53426d3;
    }

    /* renamed from: J1 */
    public final void m7743J1(InterfaceC53426d3<Integer> interfaceC53426d3) {
        this.widthState = interfaceC53426d3;
    }

    @Override // p501p1.InterfaceC59308x
    @NotNull
    /* renamed from: measure-3p2s80s */
    public InterfaceC3324l0 mo279706measure3p2s80s(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull InterfaceC3318j0 interfaceC3318j0, long j14) {
        InterfaceC53426d3<Integer> interfaceC53426d3 = this.widthState;
        int iRound = (interfaceC53426d3 == null || interfaceC53426d3.getValue().intValue() == Integer.MAX_VALUE) ? Integer.MAX_VALUE : Math.round(interfaceC53426d3.getValue().floatValue() * this.fraction);
        InterfaceC53426d3<Integer> interfaceC53426d32 = this.heightState;
        int iRound2 = (interfaceC53426d32 == null || interfaceC53426d32.getValue().intValue() == Integer.MAX_VALUE) ? Integer.MAX_VALUE : Math.round(interfaceC53426d32.getValue().floatValue() * this.fraction);
        int iM134729n = iRound != Integer.MAX_VALUE ? iRound : C42753b.m134729n(j14);
        int iM134728m = iRound2 != Integer.MAX_VALUE ? iRound2 : C42753b.m134728m(j14);
        if (iRound == Integer.MAX_VALUE) {
            iRound = C42753b.m134727l(j14);
        }
        if (iRound2 == Integer.MAX_VALUE) {
            iRound2 = C42753b.m134726k(j14);
        }
        AbstractC3298c1 abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(C42754c.m134739a(iM134729n, iRound, iM134728m, iRound2));
        return InterfaceC3327m0.m14130T0(interfaceC3327m0, abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), null, new a(abstractC3298c1Mo14089Y0), 4, null);
    }
}
