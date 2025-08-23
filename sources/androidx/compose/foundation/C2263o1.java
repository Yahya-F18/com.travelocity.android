package androidx.compose.foundation;

import androidx.compose.foundation.gestures.EnumC1906c0;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.layout.InterfaceC3338r;
import androidx.compose.p019ui.layout.InterfaceC3340s;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p501p1.InterfaceC59308x;

/* compiled from: Scroll.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0017\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ&\u0010\u0012\u001a\u00020\u000f*\u00020\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011J#\u0010\u0017\u001a\u00020\u0015*\u00020\u00132\u0006\u0010\f\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J#\u0010\u001a\u001a\u00020\u0015*\u00020\u00132\u0006\u0010\f\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001a\u0010\u0018J#\u0010\u001b\u001a\u00020\u0015*\u00020\u00132\u0006\u0010\f\u001a\u00020\u00142\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001b\u0010\u0018J#\u0010\u001c\u001a\u00020\u0015*\u00020\u00132\u0006\u0010\f\u001a\u00020\u00142\u0006\u0010\u0019\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u001c\u0010\u0018R\"\u0010\u0004\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 \"\u0004\b!\u0010\"R\"\u0010\u0006\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&\"\u0004\b'\u0010(R\"\u0010\u0007\u001a\u00020\u00058\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b)\u0010$\u001a\u0004\b*\u0010&\"\u0004\b+\u0010(\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006,"}, m122960d2 = {"Landroidx/compose/foundation/o1;", "Lp1/x;", "Landroidx/compose/ui/Modifier$a;", "Landroidx/compose/foundation/ScrollState;", "scrollerState", "", "isReversed", "isVertical", "<init>", "(Landroidx/compose/foundation/ScrollState;ZZ)V", "Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "measurable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;", "measure", "Landroidx/compose/ui/layout/s;", "Landroidx/compose/ui/layout/r;", "", OTUXParamsKeys.OT_UX_HEIGHT, "minIntrinsicWidth", "(Landroidx/compose/ui/layout/s;Landroidx/compose/ui/layout/r;I)I", OTUXParamsKeys.OT_UX_WIDTH, "minIntrinsicHeight", "maxIntrinsicWidth", "maxIntrinsicHeight", "d", "Landroidx/compose/foundation/ScrollState;", "H1", "()Landroidx/compose/foundation/ScrollState;", "L1", "(Landroidx/compose/foundation/ScrollState;)V", "e", "Z", "I1", "()Z", "K1", "(Z)V", PhoneLaunchActivity.TAG, "J1", "M1", "foundation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.o1 */
/* loaded from: classes.dex */
public final class C2263o1 extends Modifier.AbstractC3066a implements InterfaceC59308x {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public ScrollState scrollerState;

    /* renamed from: e, reason: from kotlin metadata */
    public boolean isReversed;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean isVertical;

    /* compiled from: Scroll.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.o1$a */
    public static final class a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: e */
        public final /* synthetic */ int f11355e;

        /* renamed from: f */
        public final /* synthetic */ AbstractC3298c1 f11356f;

        /* compiled from: Scroll.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.foundation.o1$a$a, reason: collision with other inner class name */
        public static final class C89104a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

            /* renamed from: d */
            public final /* synthetic */ AbstractC3298c1 f11357d;

            /* renamed from: e */
            public final /* synthetic */ int f11358e;

            /* renamed from: f */
            public final /* synthetic */ int f11359f;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89104a(AbstractC3298c1 abstractC3298c1, int i14, int i15) {
                super(1);
                this.f11357d = abstractC3298c1;
                this.f11358e = i14;
                this.f11359f = i15;
            }

            /* renamed from: a */
            public final void m8498a(@NotNull AbstractC3298c1.a aVar) {
                AbstractC3298c1.a.m14008q(aVar, this.f11357d, this.f11358e, this.f11359f, 0.0f, null, 12, null);
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
                m8498a(aVar);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(int i14, AbstractC3298c1 abstractC3298c1) {
            super(1);
            this.f11355e = i14;
            this.f11356f = abstractC3298c1;
        }

        /* renamed from: a */
        public final void m8497a(@NotNull AbstractC3298c1.a aVar) {
            int iM123979q = C41123b.m123979q(C2263o1.this.getScrollerState().m6678j(), 0, this.f11355e);
            int i14 = C2263o1.this.getIsReversed() ? iM123979q - this.f11355e : -iM123979q;
            aVar.m14013B(new C89104a(this.f11356f, C2263o1.this.getIsVertical() ? 0 : i14, C2263o1.this.getIsVertical() ? i14 : 0));
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m8497a(aVar);
            return Unit.f159932a;
        }
    }

    public C2263o1(@NotNull ScrollState scrollState, boolean z14, boolean z15) {
        this.scrollerState = scrollState;
        this.isReversed = z14;
        this.isVertical = z15;
    }

    @NotNull
    /* renamed from: H1, reason: from getter */
    public final ScrollState getScrollerState() {
        return this.scrollerState;
    }

    /* renamed from: I1, reason: from getter */
    public final boolean getIsReversed() {
        return this.isReversed;
    }

    /* renamed from: J1, reason: from getter */
    public final boolean getIsVertical() {
        return this.isVertical;
    }

    /* renamed from: K1 */
    public final void m8494K1(boolean z14) {
        this.isReversed = z14;
    }

    /* renamed from: L1 */
    public final void m8495L1(@NotNull ScrollState scrollState) {
        this.scrollerState = scrollState;
    }

    /* renamed from: M1 */
    public final void m8496M1(boolean z14) {
        this.isVertical = z14;
    }

    @Override // p501p1.InterfaceC59308x
    public int maxIntrinsicHeight(@NotNull InterfaceC3340s interfaceC3340s, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        return this.isVertical ? interfaceC3338r.mo14136o0(i14) : interfaceC3338r.mo14136o0(Integer.MAX_VALUE);
    }

    @Override // p501p1.InterfaceC59308x
    public int maxIntrinsicWidth(@NotNull InterfaceC3340s interfaceC3340s, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        return this.isVertical ? interfaceC3338r.mo14134W0(Integer.MAX_VALUE) : interfaceC3338r.mo14134W0(i14);
    }

    @Override // p501p1.InterfaceC59308x
    @NotNull
    /* renamed from: measure-3p2s80s */
    public InterfaceC3324l0 mo279706measure3p2s80s(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull InterfaceC3318j0 interfaceC3318j0, long j14) {
        C2255m.m8460a(j14, this.isVertical ? EnumC1906c0.Vertical : EnumC1906c0.Horizontal);
        AbstractC3298c1 abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(C42753b.m134719d(j14, 0, this.isVertical ? C42753b.m134727l(j14) : Integer.MAX_VALUE, 0, this.isVertical ? Integer.MAX_VALUE : C42753b.m134726k(j14), 5, null));
        int iM123974l = C41123b.m123974l(abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), C42753b.m134727l(j14));
        int iM123974l2 = C41123b.m123974l(abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String(), C42753b.m134726k(j14));
        int i14 = abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() - iM123974l2;
        int i15 = abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() - iM123974l;
        if (!this.isVertical) {
            i14 = i15;
        }
        this.scrollerState.m6680l(i14);
        this.scrollerState.m6682n(this.isVertical ? iM123974l2 : iM123974l);
        return InterfaceC3327m0.m14130T0(interfaceC3327m0, iM123974l, iM123974l2, null, new a(i14, abstractC3298c1Mo14089Y0), 4, null);
    }

    @Override // p501p1.InterfaceC59308x
    public int minIntrinsicHeight(@NotNull InterfaceC3340s interfaceC3340s, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        return this.isVertical ? interfaceC3338r.mo14132I0(i14) : interfaceC3338r.mo14132I0(Integer.MAX_VALUE);
    }

    @Override // p501p1.InterfaceC59308x
    public int minIntrinsicWidth(@NotNull InterfaceC3340s interfaceC3340s, @NotNull InterfaceC3338r interfaceC3338r, int i14) {
        return this.isVertical ? interfaceC3338r.mo14133R0(Integer.MAX_VALUE) : interfaceC3338r.mo14133R0(i14);
    }
}
