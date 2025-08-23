package androidx.compose.material3;

import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import ju3.C38171b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p394l0.C42547h;
import p396l2.C42753b;
import p396l2.C42754c;
import p396l2.C42759h;

/* compiled from: NavigationRail.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a8\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0002ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001aP\u0010\u000f\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\"\u001a\u0010\u0016\u001a\u00020\u00118\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0014\u0010\u0018\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0017\u0010\u0013\"\u001a\u0010\u001b\u001a\u00020\u00118\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u001a\u0010\u0015\"\u001a\u0010\u001e\u001a\u00020\u00118\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010\u0013\u001a\u0004\b\u001d\u0010\u0015\"\u001a\u0010!\u001a\u00020\u00118\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001f\u0010\u0013\u001a\u0004\b \u0010\u0015\"\u0014\u0010\"\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0013\"\u0014\u0010#\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u0013\"\u0014\u0010$\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0013\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006(²\u0006\f\u0010&\u001a\u00020%8\nX\u008a\u0084\u0002²\u0006\f\u0010'\u001a\u00020%8\nX\u008a\u0084\u0002"}, m122960d2 = {"Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/c1;", "iconPlaceable", "indicatorRipplePlaceable", "indicatorPlaceable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", "h", "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;J)Landroidx/compose/ui/layout/l0;", "labelPlaceable", "", "alwaysShowLabel", "", "animationProgress", "i", "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;JZF)Landroidx/compose/ui/layout/l0;", "Ll2/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "getNavigationRailVerticalPadding", "()F", "NavigationRailVerticalPadding", "b", "NavigationRailHeaderPadding", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "NavigationRailItemWidth", "d", PhoneLaunchActivity.TAG, "NavigationRailItemHeight", "e", "getNavigationRailItemVerticalPadding", "NavigationRailItemVerticalPadding", "IndicatorHorizontalPadding", "IndicatorVerticalPaddingWithLabel", "IndicatorVerticalPaddingNoLabel", "Landroidx/compose/ui/graphics/Color;", OTUXParamsKeys.OT_UX_ICON_COLOR, OTUXParamsKeys.OT_UX_TEXT_COLOR, "material3_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material3.f0 */
/* loaded from: classes.dex */
public final class C2938f0 {

    /* renamed from: a */
    public static final float f16818a;

    /* renamed from: b */
    public static final float f16819b = C42759h.m134762p(8);

    /* renamed from: c */
    public static final float f16820c;

    /* renamed from: d */
    public static final float f16821d;

    /* renamed from: e */
    public static final float f16822e;

    /* renamed from: f */
    public static final float f16823f;

    /* renamed from: g */
    public static final float f16824g;

    /* renamed from: h */
    public static final float f16825h;

    /* compiled from: NavigationRail.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.f0$a */
    public static final class a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3298c1 f16826d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC3298c1 f16827e;

        /* renamed from: f */
        public final /* synthetic */ int f16828f;

        /* renamed from: g */
        public final /* synthetic */ int f16829g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC3298c1 f16830h;

        /* renamed from: i */
        public final /* synthetic */ int f16831i;

        /* renamed from: j */
        public final /* synthetic */ int f16832j;

        /* renamed from: k */
        public final /* synthetic */ int f16833k;

        /* renamed from: l */
        public final /* synthetic */ int f16834l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC3298c1 abstractC3298c1, AbstractC3298c1 abstractC3298c12, int i14, int i15, AbstractC3298c1 abstractC3298c13, int i16, int i17, int i18, int i19) {
            super(1);
            this.f16826d = abstractC3298c1;
            this.f16827e = abstractC3298c12;
            this.f16828f = i14;
            this.f16829g = i15;
            this.f16830h = abstractC3298c13;
            this.f16831i = i16;
            this.f16832j = i17;
            this.f16833k = i18;
            this.f16834l = i19;
        }

        /* renamed from: a */
        public final void m11722a(@NotNull AbstractC3298c1.a aVar) {
            AbstractC3298c1.a aVar2;
            AbstractC3298c1 abstractC3298c1 = this.f16826d;
            if (abstractC3298c1 != null) {
                AbstractC3298c1.a.m14006m(aVar, abstractC3298c1, (this.f16833k - abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) / 2, (this.f16834l - abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) / 2, 0.0f, 4, null);
                aVar2 = aVar;
            } else {
                aVar2 = aVar;
            }
            AbstractC3298c1.a.m14006m(aVar2, this.f16827e, this.f16828f, this.f16829g, 0.0f, 4, null);
            AbstractC3298c1.a.m14006m(aVar2, this.f16830h, this.f16831i, this.f16832j, 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m11722a(aVar);
            return Unit.f159932a;
        }
    }

    /* compiled from: NavigationRail.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.f0$b */
    public static final class b extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3298c1 f16835d;

        /* renamed from: e */
        public final /* synthetic */ boolean f16836e;

        /* renamed from: f */
        public final /* synthetic */ float f16837f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC3298c1 f16838g;

        /* renamed from: h */
        public final /* synthetic */ int f16839h;

        /* renamed from: i */
        public final /* synthetic */ float f16840i;

        /* renamed from: j */
        public final /* synthetic */ float f16841j;

        /* renamed from: k */
        public final /* synthetic */ AbstractC3298c1 f16842k;

        /* renamed from: l */
        public final /* synthetic */ int f16843l;

        /* renamed from: m */
        public final /* synthetic */ float f16844m;

        /* renamed from: n */
        public final /* synthetic */ AbstractC3298c1 f16845n;

        /* renamed from: o */
        public final /* synthetic */ int f16846o;

        /* renamed from: p */
        public final /* synthetic */ float f16847p;

        /* renamed from: q */
        public final /* synthetic */ int f16848q;

        /* renamed from: r */
        public final /* synthetic */ InterfaceC3327m0 f16849r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractC3298c1 abstractC3298c1, boolean z14, float f14, AbstractC3298c1 abstractC3298c12, int i14, float f15, float f16, AbstractC3298c1 abstractC3298c13, int i15, float f17, AbstractC3298c1 abstractC3298c14, int i16, float f18, int i17, InterfaceC3327m0 interfaceC3327m0) {
            super(1);
            this.f16835d = abstractC3298c1;
            this.f16836e = z14;
            this.f16837f = f14;
            this.f16838g = abstractC3298c12;
            this.f16839h = i14;
            this.f16840i = f15;
            this.f16841j = f16;
            this.f16842k = abstractC3298c13;
            this.f16843l = i15;
            this.f16844m = f17;
            this.f16845n = abstractC3298c14;
            this.f16846o = i16;
            this.f16847p = f18;
            this.f16848q = i17;
            this.f16849r = interfaceC3327m0;
        }

        /* renamed from: a */
        public final void m11723a(@NotNull AbstractC3298c1.a aVar) {
            AbstractC3298c1.a aVar2;
            AbstractC3298c1 abstractC3298c1 = this.f16835d;
            if (abstractC3298c1 != null) {
                int i14 = this.f16848q;
                float f14 = this.f16844m;
                InterfaceC3327m0 interfaceC3327m0 = this.f16849r;
                AbstractC3298c1.a.m14006m(aVar, abstractC3298c1, (i14 - abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) / 2, C38171b.m114355d((f14 - interfaceC3327m0.mo6765w1(C2938f0.f16824g)) + this.f16841j), 0.0f, 4, null);
                aVar2 = aVar;
            } else {
                aVar2 = aVar;
            }
            if (this.f16836e || this.f16837f != 0.0f) {
                AbstractC3298c1.a.m14006m(aVar2, this.f16838g, this.f16839h, C38171b.m114355d(this.f16840i + this.f16841j), 0.0f, 4, null);
            }
            AbstractC3298c1.a.m14006m(aVar2, this.f16842k, this.f16843l, C38171b.m114355d(this.f16844m + this.f16841j), 0.0f, 4, null);
            AbstractC3298c1.a.m14006m(aVar2, this.f16845n, this.f16846o, C38171b.m114355d(this.f16847p + this.f16841j), 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m11723a(aVar);
            return Unit.f159932a;
        }
    }

    static {
        float f14 = 4;
        f16818a = C42759h.m134762p(f14);
        C42547h c42547h = C42547h.f169189a;
        f16820c = c42547h.m133963c();
        f16821d = c42547h.m133965e();
        f16822e = C42759h.m134762p(f14);
        float f15 = 2;
        f16823f = C42759h.m134762p(C42759h.m134762p(c42547h.m133962b() - c42547h.m133964d()) / f15);
        f16824g = C42759h.m134762p(C42759h.m134762p(c42547h.m133961a() - c42547h.m133964d()) / f15);
        f16825h = C42759h.m134762p(C42759h.m134762p(c42547h.m133965e() - c42547h.m133964d()) / f15);
    }

    /* renamed from: f */
    public static final float m11718f() {
        return f16821d;
    }

    /* renamed from: g */
    public static final float m11719g() {
        return f16820c;
    }

    /* renamed from: h */
    public static final InterfaceC3324l0 m11720h(InterfaceC3327m0 interfaceC3327m0, AbstractC3298c1 abstractC3298c1, AbstractC3298c1 abstractC3298c12, AbstractC3298c1 abstractC3298c13, long j14) {
        int iM134747i = C42754c.m134747i(j14, Math.max(abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), Math.max(abstractC3298c12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC3298c13 != null ? abstractC3298c13.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() : 0)));
        int iM134746h = C42754c.m134746h(j14, interfaceC3327m0.mo6757S0(f16821d));
        return InterfaceC3327m0.m14130T0(interfaceC3327m0, iM134747i, iM134746h, null, new a(abstractC3298c13, abstractC3298c1, (iM134747i - abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) / 2, (iM134746h - abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) / 2, abstractC3298c12, (iM134747i - abstractC3298c12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) / 2, (iM134746h - abstractC3298c12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) / 2, iM134747i, iM134746h), 4, null);
    }

    /* renamed from: i */
    public static final InterfaceC3324l0 m11721i(InterfaceC3327m0 interfaceC3327m0, AbstractC3298c1 abstractC3298c1, AbstractC3298c1 abstractC3298c12, AbstractC3298c1 abstractC3298c13, AbstractC3298c1 abstractC3298c14, long j14, boolean z14, float f14) {
        float f15 = abstractC3298c12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
        float f16 = f16824g;
        float fMo6765w1 = f15 + interfaceC3327m0.mo6765w1(f16);
        float f17 = f16822e;
        float fMo6765w12 = fMo6765w1 + interfaceC3327m0.mo6765w1(f17) + abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
        float f18 = 2;
        float fM123968f = C41123b.m123968f((C42753b.m134728m(j14) - fMo6765w12) / f18, interfaceC3327m0.mo6765w1(f16));
        float f19 = fMo6765w12 + (fM123968f * f18);
        float f24 = ((z14 ? fM123968f : (f19 - abstractC3298c12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) / f18) - fM123968f) * (1 - f14);
        float f25 = abstractC3298c12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() + fM123968f + interfaceC3327m0.mo6765w1(f16) + interfaceC3327m0.mo6765w1(f17);
        int iM134747i = C42754c.m134747i(j14, Math.max(abstractC3298c12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), Math.max(abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC3298c14 != null ? abstractC3298c14.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() : 0)));
        return InterfaceC3327m0.m14130T0(interfaceC3327m0, iM134747i, C38171b.m114355d(f19), null, new b(abstractC3298c14, z14, f14, abstractC3298c1, (iM134747i - abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) / 2, f25, f24, abstractC3298c12, (iM134747i - abstractC3298c12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) / 2, fM123968f, abstractC3298c13, (iM134747i - abstractC3298c13.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) / 2, fM123968f - interfaceC3327m0.mo6765w1(f16), iM134747i, interfaceC3327m0), 4, null);
    }
}
