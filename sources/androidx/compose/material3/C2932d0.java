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
import p394l0.C42546g;
import p396l2.C42753b;
import p396l2.C42754c;
import p396l2.C42759h;

/* compiled from: NavigationBar.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\u001a8\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0002ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001aP\u0010\u000f\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\b\u0010\u0004\u001a\u0004\u0018\u00010\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\"\u0014\u0010\u0014\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013\"\u001a\u0010\u0018\u001a\u00020\u00118\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0016\u0010\u0017\"\u001a\u0010\u001b\u001a\u00020\u00118\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0013\u001a\u0004\b\u001a\u0010\u0017\"\u0014\u0010\u001d\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0013\"\u001a\u0010\u001e\u001a\u00020\u00118\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u001c\u0010\u0017\"\u0014\u0010\u001f\u001a\u00020\u00118\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0013\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006%²\u0006\f\u0010!\u001a\u00020 8\nX\u008a\u0084\u0002²\u0006\f\u0010\"\u001a\u00020 8\nX\u008a\u0084\u0002²\u0006\u000e\u0010$\u001a\u00020#8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/c1;", "iconPlaceable", "indicatorRipplePlaceable", "indicatorPlaceable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", "e", "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;J)Landroidx/compose/ui/layout/l0;", "labelPlaceable", "", "alwaysShowLabel", "", "animationProgress", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;JZF)Landroidx/compose/ui/layout/l0;", "Ll2/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "NavigationBarHeight", "b", "getNavigationBarItemHorizontalPadding", "()F", "NavigationBarItemHorizontalPadding", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getNavigationBarIndicatorToLabelPadding", "NavigationBarIndicatorToLabelPadding", "d", "IndicatorHorizontalPadding", "IndicatorVerticalPadding", "IndicatorVerticalOffset", "Landroidx/compose/ui/graphics/Color;", OTUXParamsKeys.OT_UX_ICON_COLOR, OTUXParamsKeys.OT_UX_TEXT_COLOR, "", "itemWidth", "material3_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material3.d0 */
/* loaded from: classes.dex */
public final class C2932d0 {

    /* renamed from: a */
    public static final float f16645a;

    /* renamed from: b */
    public static final float f16646b;

    /* renamed from: c */
    public static final float f16647c;

    /* renamed from: d */
    public static final float f16648d;

    /* renamed from: e */
    public static final float f16649e;

    /* renamed from: f */
    public static final float f16650f;

    /* compiled from: NavigationBar.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.d0$a */
    public static final class a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3298c1 f16651d;

        /* renamed from: e */
        public final /* synthetic */ AbstractC3298c1 f16652e;

        /* renamed from: f */
        public final /* synthetic */ int f16653f;

        /* renamed from: g */
        public final /* synthetic */ int f16654g;

        /* renamed from: h */
        public final /* synthetic */ AbstractC3298c1 f16655h;

        /* renamed from: i */
        public final /* synthetic */ int f16656i;

        /* renamed from: j */
        public final /* synthetic */ int f16657j;

        /* renamed from: k */
        public final /* synthetic */ int f16658k;

        /* renamed from: l */
        public final /* synthetic */ int f16659l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC3298c1 abstractC3298c1, AbstractC3298c1 abstractC3298c12, int i14, int i15, AbstractC3298c1 abstractC3298c13, int i16, int i17, int i18, int i19) {
            super(1);
            this.f16651d = abstractC3298c1;
            this.f16652e = abstractC3298c12;
            this.f16653f = i14;
            this.f16654g = i15;
            this.f16655h = abstractC3298c13;
            this.f16656i = i16;
            this.f16657j = i17;
            this.f16658k = i18;
            this.f16659l = i19;
        }

        /* renamed from: a */
        public final void m11625a(@NotNull AbstractC3298c1.a aVar) {
            AbstractC3298c1.a aVar2;
            AbstractC3298c1 abstractC3298c1 = this.f16651d;
            if (abstractC3298c1 != null) {
                AbstractC3298c1.a.m14006m(aVar, abstractC3298c1, (this.f16658k - abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) / 2, (this.f16659l - abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) / 2, 0.0f, 4, null);
                aVar2 = aVar;
            } else {
                aVar2 = aVar;
            }
            AbstractC3298c1.a.m14006m(aVar2, this.f16652e, this.f16653f, this.f16654g, 0.0f, 4, null);
            AbstractC3298c1.a.m14006m(aVar2, this.f16655h, this.f16656i, this.f16657j, 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m11625a(aVar);
            return Unit.f159932a;
        }
    }

    /* compiled from: NavigationBar.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.d0$b */
    public static final class b extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3298c1 f16660d;

        /* renamed from: e */
        public final /* synthetic */ boolean f16661e;

        /* renamed from: f */
        public final /* synthetic */ float f16662f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC3298c1 f16663g;

        /* renamed from: h */
        public final /* synthetic */ int f16664h;

        /* renamed from: i */
        public final /* synthetic */ float f16665i;

        /* renamed from: j */
        public final /* synthetic */ float f16666j;

        /* renamed from: k */
        public final /* synthetic */ AbstractC3298c1 f16667k;

        /* renamed from: l */
        public final /* synthetic */ int f16668l;

        /* renamed from: m */
        public final /* synthetic */ float f16669m;

        /* renamed from: n */
        public final /* synthetic */ AbstractC3298c1 f16670n;

        /* renamed from: o */
        public final /* synthetic */ int f16671o;

        /* renamed from: p */
        public final /* synthetic */ float f16672p;

        /* renamed from: q */
        public final /* synthetic */ int f16673q;

        /* renamed from: r */
        public final /* synthetic */ InterfaceC3327m0 f16674r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractC3298c1 abstractC3298c1, boolean z14, float f14, AbstractC3298c1 abstractC3298c12, int i14, float f15, float f16, AbstractC3298c1 abstractC3298c13, int i15, float f17, AbstractC3298c1 abstractC3298c14, int i16, float f18, int i17, InterfaceC3327m0 interfaceC3327m0) {
            super(1);
            this.f16660d = abstractC3298c1;
            this.f16661e = z14;
            this.f16662f = f14;
            this.f16663g = abstractC3298c12;
            this.f16664h = i14;
            this.f16665i = f15;
            this.f16666j = f16;
            this.f16667k = abstractC3298c13;
            this.f16668l = i15;
            this.f16669m = f17;
            this.f16670n = abstractC3298c14;
            this.f16671o = i16;
            this.f16672p = f18;
            this.f16673q = i17;
            this.f16674r = interfaceC3327m0;
        }

        /* renamed from: a */
        public final void m11626a(@NotNull AbstractC3298c1.a aVar) {
            AbstractC3298c1.a aVar2;
            AbstractC3298c1 abstractC3298c1 = this.f16660d;
            if (abstractC3298c1 != null) {
                int i14 = this.f16673q;
                float f14 = this.f16669m;
                InterfaceC3327m0 interfaceC3327m0 = this.f16674r;
                AbstractC3298c1.a.m14006m(aVar, abstractC3298c1, (i14 - abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) / 2, C38171b.m114355d((f14 - interfaceC3327m0.mo6757S0(C2932d0.m11622d())) + this.f16666j), 0.0f, 4, null);
                aVar2 = aVar;
            } else {
                aVar2 = aVar;
            }
            if (this.f16661e || this.f16662f != 0.0f) {
                AbstractC3298c1.a.m14006m(aVar2, this.f16663g, this.f16664h, C38171b.m114355d(this.f16665i + this.f16666j), 0.0f, 4, null);
            }
            AbstractC3298c1.a.m14006m(aVar2, this.f16667k, this.f16668l, C38171b.m114355d(this.f16669m + this.f16666j), 0.0f, 4, null);
            AbstractC3298c1.a.m14006m(aVar2, this.f16670n, this.f16671o, C38171b.m114355d(this.f16672p + this.f16666j), 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m11626a(aVar);
            return Unit.f159932a;
        }
    }

    static {
        C42546g c42546g = C42546g.f169155a;
        f16645a = c42546g.m133959c();
        f16646b = C42759h.m134762p(8);
        f16647c = C42759h.m134762p(4);
        float f14 = 2;
        f16648d = C42759h.m134762p(C42759h.m134762p(c42546g.m133958b() - c42546g.m133960d()) / f14);
        f16649e = C42759h.m134762p(C42759h.m134762p(c42546g.m133957a() - c42546g.m133960d()) / f14);
        f16650f = C42759h.m134762p(12);
    }

    /* renamed from: d */
    public static final float m11622d() {
        return f16649e;
    }

    /* renamed from: e */
    public static final InterfaceC3324l0 m11623e(InterfaceC3327m0 interfaceC3327m0, AbstractC3298c1 abstractC3298c1, AbstractC3298c1 abstractC3298c12, AbstractC3298c1 abstractC3298c13, long j14) {
        int iM134727l = C42753b.m134727l(j14);
        int iM134746h = C42754c.m134746h(j14, interfaceC3327m0.mo6757S0(f16645a));
        return InterfaceC3327m0.m14130T0(interfaceC3327m0, iM134727l, iM134746h, null, new a(abstractC3298c13, abstractC3298c1, (iM134727l - abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) / 2, (iM134746h - abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) / 2, abstractC3298c12, (iM134727l - abstractC3298c12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) / 2, (iM134746h - abstractC3298c12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) / 2, iM134727l, iM134746h), 4, null);
    }

    /* renamed from: f */
    public static final InterfaceC3324l0 m11624f(InterfaceC3327m0 interfaceC3327m0, AbstractC3298c1 abstractC3298c1, AbstractC3298c1 abstractC3298c12, AbstractC3298c1 abstractC3298c13, AbstractC3298c1 abstractC3298c14, long j14, boolean z14, float f14) {
        float f15 = abstractC3298c12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
        float f16 = f16649e;
        float fMo6765w1 = f15 + interfaceC3327m0.mo6765w1(f16);
        float f17 = f16647c;
        float fMo6765w12 = fMo6765w1 + interfaceC3327m0.mo6765w1(f17) + abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
        float f18 = 2;
        float fM123968f = C41123b.m123968f((C42753b.m134728m(j14) - fMo6765w12) / f18, interfaceC3327m0.mo6765w1(f16));
        float f19 = fMo6765w12 + (fM123968f * f18);
        float f24 = ((z14 ? fM123968f : (f19 - abstractC3298c12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) / f18) - fM123968f) * (1 - f14);
        float f25 = abstractC3298c12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() + fM123968f + interfaceC3327m0.mo6765w1(f16) + interfaceC3327m0.mo6765w1(f17);
        int iM134727l = C42753b.m134727l(j14);
        return InterfaceC3327m0.m14130T0(interfaceC3327m0, iM134727l, C38171b.m114355d(f19), null, new b(abstractC3298c14, z14, f14, abstractC3298c1, (iM134727l - abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) / 2, f25, f24, abstractC3298c12, (iM134727l - abstractC3298c12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) / 2, fM123968f, abstractC3298c13, (iM134727l - abstractC3298c13.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) / 2, fM123968f - interfaceC3327m0.mo6765w1(f16), iM134727l, interfaceC3327m0), 4, null);
    }
}
