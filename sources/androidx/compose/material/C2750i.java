package androidx.compose.material;

import androidx.compose.foundation.layout.C1987a2;
import androidx.compose.foundation.layout.InterfaceC2064y1;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3293b;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ju3.C38171b;
import kotlin.C76927m0;
import kotlin.C76969y1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p396l2.C42754c;
import p396l2.C42759h;

/* compiled from: BottomNavigation.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a&\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a8\u0010\u000b\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0001\u0010\n\u001a\u00020\tH\u0002ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\"\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\"\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013\"\u0014\u0010\u0015\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0013\"\u0014\u0010\u0016\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0013\"\u0014\u0010\u001a\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u001c²\u0006\f\u0010\u001b\u001a\u00020\t8\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/c1;", "iconPlaceable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/c1;J)Landroidx/compose/ui/layout/l0;", "labelPlaceable", "", "iconPositionAnimationProgress", "d", "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;JF)Landroidx/compose/ui/layout/l0;", "Lv/y1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lv/y1;", "BottomNavigationAnimationSpec", "Ll2/h;", "b", "F", "BottomNavigationHeight", "BottomNavigationItemHorizontalPadding", "CombinedItemTextBaseline", "Landroidx/compose/foundation/layout/y1;", "e", "Landroidx/compose/foundation/layout/y1;", "ZeroInsets", "animationProgress", "material_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material.i */
/* loaded from: classes.dex */
public final class C2750i {

    /* renamed from: a */
    @NotNull
    public static final C76969y1<Float> f14731a = new C76969y1<>(300, 0, C76927m0.m241042d(), 2, null);

    /* renamed from: b */
    public static final float f14732b = C42759h.m134762p(56);

    /* renamed from: c */
    public static final float f14733c;

    /* renamed from: d */
    public static final float f14734d;

    /* renamed from: e */
    @NotNull
    public static final InterfaceC2064y1 f14735e;

    /* compiled from: BottomNavigation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.i$a */
    public static final class a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3298c1 f14736d;

        /* renamed from: e */
        public final /* synthetic */ int f14737e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC3298c1 abstractC3298c1, int i14) {
            super(1);
            this.f14736d = abstractC3298c1;
            this.f14737e = i14;
        }

        /* renamed from: a */
        public final void m10867a(@NotNull AbstractC3298c1.a aVar) {
            AbstractC3298c1.a.m14006m(aVar, this.f14736d, 0, this.f14737e, 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m10867a(aVar);
            return Unit.f159932a;
        }
    }

    /* compiled from: BottomNavigation.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.i$b */
    public static final class b extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f14738d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC3298c1 f14739e;

        /* renamed from: f */
        public final /* synthetic */ int f14740f;

        /* renamed from: g */
        public final /* synthetic */ int f14741g;

        /* renamed from: h */
        public final /* synthetic */ int f14742h;

        /* renamed from: i */
        public final /* synthetic */ AbstractC3298c1 f14743i;

        /* renamed from: j */
        public final /* synthetic */ int f14744j;

        /* renamed from: k */
        public final /* synthetic */ int f14745k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(float f14, AbstractC3298c1 abstractC3298c1, int i14, int i15, int i16, AbstractC3298c1 abstractC3298c12, int i17, int i18) {
            super(1);
            this.f14738d = f14;
            this.f14739e = abstractC3298c1;
            this.f14740f = i14;
            this.f14741g = i15;
            this.f14742h = i16;
            this.f14743i = abstractC3298c12;
            this.f14744j = i17;
            this.f14745k = i18;
        }

        /* renamed from: a */
        public final void m10868a(@NotNull AbstractC3298c1.a aVar) {
            if (this.f14738d != 0.0f) {
                AbstractC3298c1.a.m14006m(aVar, this.f14739e, this.f14740f, this.f14741g + this.f14742h, 0.0f, 4, null);
            }
            AbstractC3298c1.a.m14006m(aVar, this.f14743i, this.f14744j, this.f14745k + this.f14742h, 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m10868a(aVar);
            return Unit.f159932a;
        }
    }

    static {
        float f14 = 12;
        f14733c = C42759h.m134762p(f14);
        f14734d = C42759h.m134762p(f14);
        float f15 = 0;
        f14735e = C1987a2.m7253b(C42759h.m134762p(f15), C42759h.m134762p(f15), C42759h.m134762p(f15), C42759h.m134762p(f15));
    }

    /* renamed from: c */
    public static final InterfaceC3324l0 m10865c(InterfaceC3327m0 interfaceC3327m0, AbstractC3298c1 abstractC3298c1, long j14) {
        int iM134746h = C42754c.m134746h(j14, interfaceC3327m0.mo6757S0(f14732b));
        return InterfaceC3327m0.m14130T0(interfaceC3327m0, abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), iM134746h, null, new a(abstractC3298c1, (iM134746h - abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) / 2), 4, null);
    }

    /* renamed from: d */
    public static final InterfaceC3324l0 m10866d(InterfaceC3327m0 interfaceC3327m0, AbstractC3298c1 abstractC3298c1, AbstractC3298c1 abstractC3298c12, long j14, float f14) {
        int iMo6757S0 = interfaceC3327m0.mo6757S0(f14734d) - abstractC3298c1.mo14137Z0(C3293b.m13969a());
        int i14 = abstractC3298c12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() + abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() + iMo6757S0;
        int iM134746h = C42754c.m134746h(j14, Math.max(i14, interfaceC3327m0.mo6757S0(f14732b)));
        int iM123969g = C41123b.m123969g((iM134746h - i14) / 2, 0);
        int i15 = (iM134746h - abstractC3298c12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) / 2;
        int i16 = abstractC3298c12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() + iM123969g + iMo6757S0;
        int iMax = Math.max(abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC3298c12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String());
        return InterfaceC3327m0.m14130T0(interfaceC3327m0, iMax, iM134746h, null, new b(f14, abstractC3298c1, (iMax - abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) / 2, i16, C38171b.m114355d((i15 - iM123969g) * (1 - f14)), abstractC3298c12, (iMax - abstractC3298c12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) / 2, iM123969g), 4, null);
    }
}
