package androidx.compose.material;

import androidx.compose.foundation.layout.C1987a2;
import androidx.compose.foundation.layout.InterfaceC2064y1;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3293b;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ju3.C38171b;
import kotlin.C76927m0;
import kotlin.C76969y1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.C42759h;

/* compiled from: NavigationRail.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a&\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u0003H\u0002ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a8\u0010\u000b\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\b\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0001\u0010\n\u001a\u00020\tH\u0002ø\u0001\u0000¢\u0006\u0004\b\u000b\u0010\f\"\u001a\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\t0\r8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000e\u0010\u000f\"\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013\"\u0014\u0010\u0015\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0013\"\u0014\u0010\u0016\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0013\"\u0014\u0010\u0018\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0013\"\u0014\u0010\u001a\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0013\"\u0014\u0010\u001c\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0013\"\u0014\u0010 \u001a\u00020\u001d8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\"²\u0006\f\u0010!\u001a\u00020\t8\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/c1;", "iconPlaceable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/c1;J)Landroidx/compose/ui/layout/l0;", "labelPlaceable", "", "iconPositionAnimationProgress", "d", "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;JF)Landroidx/compose/ui/layout/l0;", "Lv/y1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lv/y1;", "NavigationRailAnimationSpec", "Ll2/h;", "b", "F", "NavigationRailItemSize", "NavigationRailItemCompactSize", "NavigationRailPadding", "e", "HeaderPadding", PhoneLaunchActivity.TAG, "ItemLabelBaselineBottomOffset", "g", "ItemIconTopOffset", "Landroidx/compose/foundation/layout/y1;", "h", "Landroidx/compose/foundation/layout/y1;", "ZeroInsets", "animationProgress", "material_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material.i2 */
/* loaded from: classes.dex */
public final class C2753i2 {

    /* renamed from: d */
    public static final float f14755d;

    /* renamed from: e */
    public static final float f14756e;

    /* renamed from: a */
    @NotNull
    public static final C76969y1<Float> f14752a = new C76969y1<>(300, 0, C76927m0.m241042d(), 2, null);

    /* renamed from: b */
    public static final float f14753b = C42759h.m134762p(72);

    /* renamed from: c */
    public static final float f14754c = C42759h.m134762p(56);

    /* renamed from: f */
    public static final float f14757f = C42759h.m134762p(16);

    /* renamed from: g */
    public static final float f14758g = C42759h.m134762p(14);

    /* renamed from: h */
    @NotNull
    public static final InterfaceC2064y1 f14759h = C1987a2.m7254c(C42759h.m134762p(0), 0.0f, 0.0f, 0.0f, 14, null);

    /* compiled from: NavigationRail.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.i2$a */
    public static final class a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3298c1 f14760d;

        /* renamed from: e */
        public final /* synthetic */ int f14761e;

        /* renamed from: f */
        public final /* synthetic */ int f14762f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC3298c1 abstractC3298c1, int i14, int i15) {
            super(1);
            this.f14760d = abstractC3298c1;
            this.f14761e = i14;
            this.f14762f = i15;
        }

        /* renamed from: a */
        public final void m10878a(@NotNull AbstractC3298c1.a aVar) {
            AbstractC3298c1.a.m14006m(aVar, this.f14760d, this.f14761e, this.f14762f, 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m10878a(aVar);
            return Unit.f159932a;
        }
    }

    /* compiled from: NavigationRail.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material.i2$b */
    public static final class b extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f14763d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC3298c1 f14764e;

        /* renamed from: f */
        public final /* synthetic */ int f14765f;

        /* renamed from: g */
        public final /* synthetic */ int f14766g;

        /* renamed from: h */
        public final /* synthetic */ int f14767h;

        /* renamed from: i */
        public final /* synthetic */ AbstractC3298c1 f14768i;

        /* renamed from: j */
        public final /* synthetic */ int f14769j;

        /* renamed from: k */
        public final /* synthetic */ int f14770k;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(float f14, AbstractC3298c1 abstractC3298c1, int i14, int i15, int i16, AbstractC3298c1 abstractC3298c12, int i17, int i18) {
            super(1);
            this.f14763d = f14;
            this.f14764e = abstractC3298c1;
            this.f14765f = i14;
            this.f14766g = i15;
            this.f14767h = i16;
            this.f14768i = abstractC3298c12;
            this.f14769j = i17;
            this.f14770k = i18;
        }

        /* renamed from: a */
        public final void m10879a(@NotNull AbstractC3298c1.a aVar) {
            if (this.f14763d != 0.0f) {
                AbstractC3298c1.a.m14006m(aVar, this.f14764e, this.f14765f, this.f14766g + this.f14767h, 0.0f, 4, null);
            }
            AbstractC3298c1.a.m14006m(aVar, this.f14768i, this.f14769j, this.f14770k + this.f14767h, 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m10879a(aVar);
            return Unit.f159932a;
        }
    }

    static {
        float f14 = 8;
        f14755d = C42759h.m134762p(f14);
        f14756e = C42759h.m134762p(f14);
    }

    /* renamed from: c */
    public static final InterfaceC3324l0 m10876c(InterfaceC3327m0 interfaceC3327m0, AbstractC3298c1 abstractC3298c1, long j14) {
        return InterfaceC3327m0.m14130T0(interfaceC3327m0, C42753b.m134727l(j14), C42753b.m134726k(j14), null, new a(abstractC3298c1, Math.max(0, (C42753b.m134727l(j14) - abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) / 2), Math.max(0, (C42753b.m134726k(j14) - abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) / 2)), 4, null);
    }

    /* renamed from: d */
    public static final InterfaceC3324l0 m10877d(InterfaceC3327m0 interfaceC3327m0, AbstractC3298c1 abstractC3298c1, AbstractC3298c1 abstractC3298c12, long j14, float f14) {
        int iM134726k = (C42753b.m134726k(j14) - abstractC3298c1.mo14137Z0(C3293b.m13970b())) - interfaceC3327m0.mo6757S0(f14757f);
        int iM134727l = (C42753b.m134727l(j14) - abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) / 2;
        int iMo6757S0 = interfaceC3327m0.mo6757S0(f14758g);
        int iM134726k2 = (C42753b.m134726k(j14) - abstractC3298c12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) / 2;
        return InterfaceC3327m0.m14130T0(interfaceC3327m0, C42753b.m134727l(j14), C42753b.m134726k(j14), null, new b(f14, abstractC3298c1, iM134727l, iM134726k, C38171b.m114355d((iM134726k2 - iMo6757S0) * (1 - f14)), abstractC3298c12, (C42753b.m134727l(j14) - abstractC3298c12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) / 2, iMo6757S0), 4, null);
    }
}
