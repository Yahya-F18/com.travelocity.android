package androidx.compose.material3;

import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ju3.C38171b;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42754c;
import p396l2.C42759h;

/* compiled from: NavigationItem.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0010\b\n\u0002\b\u0002\u001a6\u0010\b\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u0005H\u0002ø\u0001\u0000¢\u0006\u0004\b\b\u0010\t\u001aV\u0010\u000f\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000bH\u0002ø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010\u001aF\u0010\u0012\u001a\u00020\u0007*\u00020\u00002\u0006\u0010\n\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00012\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u000bH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\"\u001a\u0010\u0018\u001a\u00020\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u001a\u0010\u001b\u001a\u00020\u000b8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u001a\u0010\u0017\"\u0014\u0010\u001d\u001a\u00020\u000b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001c\u0010\u0015\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006 ²\u0006\u000e\u0010\u001f\u001a\u00020\u001e8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/c1;", "iconPlaceable", "indicatorRipplePlaceable", "indicatorPlaceable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", "d", "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;J)Landroidx/compose/ui/layout/l0;", "labelPlaceable", "Ll2/h;", "indicatorToLabelVerticalPadding", "indicatorVerticalPadding", "topIconItemVerticalPadding", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;JFFF)Landroidx/compose/ui/layout/l0;", "startIconToLabelHorizontalPadding", "e", "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;Landroidx/compose/ui/layout/c1;JF)Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "F", "getNavigationItemMinWidth", "()F", "NavigationItemMinWidth", "b", "getNavigationItemMinHeight", "NavigationItemMinHeight", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "IndicatorVerticalOffset", "", "itemWidth", "material3_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.material3.e0 */
/* loaded from: classes.dex */
public final class C2935e0 {

    /* renamed from: a */
    public static final float f16774a = C2938f0.m11719g();

    /* renamed from: b */
    public static final float f16775b = C2938f0.m11718f();

    /* renamed from: c */
    public static final float f16776c = C42759h.m134762p(12);

    /* compiled from: NavigationItem.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.e0$a */
    public static final class a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3298c1 f16777d;

        /* renamed from: e */
        public final /* synthetic */ int f16778e;

        /* renamed from: f */
        public final /* synthetic */ int f16779f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC3298c1 f16780g;

        /* renamed from: h */
        public final /* synthetic */ int f16781h;

        /* renamed from: i */
        public final /* synthetic */ int f16782i;

        /* renamed from: j */
        public final /* synthetic */ AbstractC3298c1 f16783j;

        /* renamed from: k */
        public final /* synthetic */ int f16784k;

        /* renamed from: l */
        public final /* synthetic */ int f16785l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC3298c1 abstractC3298c1, int i14, int i15, AbstractC3298c1 abstractC3298c12, int i16, int i17, AbstractC3298c1 abstractC3298c13, int i18, int i19) {
            super(1);
            this.f16777d = abstractC3298c1;
            this.f16778e = i14;
            this.f16779f = i15;
            this.f16780g = abstractC3298c12;
            this.f16781h = i16;
            this.f16782i = i17;
            this.f16783j = abstractC3298c13;
            this.f16784k = i18;
            this.f16785l = i19;
        }

        /* renamed from: a */
        public final void m11689a(@NotNull AbstractC3298c1.a aVar) {
            AbstractC3298c1.a.m14006m(aVar, this.f16777d, this.f16778e, this.f16779f, 0.0f, 4, null);
            AbstractC3298c1.a.m14006m(aVar, this.f16780g, this.f16781h, this.f16782i, 0.0f, 4, null);
            AbstractC3298c1.a.m14006m(aVar, this.f16783j, this.f16784k, this.f16785l, 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m11689a(aVar);
            return Unit.f159932a;
        }
    }

    /* compiled from: NavigationItem.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.e0$b */
    public static final class b extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3298c1 f16786d;

        /* renamed from: e */
        public final /* synthetic */ int f16787e;

        /* renamed from: f */
        public final /* synthetic */ int f16788f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC3298c1 f16789g;

        /* renamed from: h */
        public final /* synthetic */ int f16790h;

        /* renamed from: i */
        public final /* synthetic */ int f16791i;

        /* renamed from: j */
        public final /* synthetic */ AbstractC3298c1 f16792j;

        /* renamed from: k */
        public final /* synthetic */ int f16793k;

        /* renamed from: l */
        public final /* synthetic */ int f16794l;

        /* renamed from: m */
        public final /* synthetic */ AbstractC3298c1 f16795m;

        /* renamed from: n */
        public final /* synthetic */ int f16796n;

        /* renamed from: o */
        public final /* synthetic */ int f16797o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractC3298c1 abstractC3298c1, int i14, int i15, AbstractC3298c1 abstractC3298c12, int i16, int i17, AbstractC3298c1 abstractC3298c13, int i18, int i19, AbstractC3298c1 abstractC3298c14, int i24, int i25) {
            super(1);
            this.f16786d = abstractC3298c1;
            this.f16787e = i14;
            this.f16788f = i15;
            this.f16789g = abstractC3298c12;
            this.f16790h = i16;
            this.f16791i = i17;
            this.f16792j = abstractC3298c13;
            this.f16793k = i18;
            this.f16794l = i19;
            this.f16795m = abstractC3298c14;
            this.f16796n = i24;
            this.f16797o = i25;
        }

        /* renamed from: a */
        public final void m11690a(@NotNull AbstractC3298c1.a aVar) {
            AbstractC3298c1.a.m14006m(aVar, this.f16786d, this.f16787e, this.f16788f, 0.0f, 4, null);
            AbstractC3298c1.a.m14006m(aVar, this.f16789g, this.f16790h, this.f16791i, 0.0f, 4, null);
            AbstractC3298c1.a.m14006m(aVar, this.f16792j, this.f16793k, this.f16794l, 0.0f, 4, null);
            AbstractC3298c1.a.m14006m(aVar, this.f16795m, this.f16796n, this.f16797o, 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m11690a(aVar);
            return Unit.f159932a;
        }
    }

    /* compiled from: NavigationItem.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.material3.e0$c */
    public static final class c extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3298c1 f16798d;

        /* renamed from: e */
        public final /* synthetic */ int f16799e;

        /* renamed from: f */
        public final /* synthetic */ int f16800f;

        /* renamed from: g */
        public final /* synthetic */ AbstractC3298c1 f16801g;

        /* renamed from: h */
        public final /* synthetic */ int f16802h;

        /* renamed from: i */
        public final /* synthetic */ int f16803i;

        /* renamed from: j */
        public final /* synthetic */ AbstractC3298c1 f16804j;

        /* renamed from: k */
        public final /* synthetic */ int f16805k;

        /* renamed from: l */
        public final /* synthetic */ int f16806l;

        /* renamed from: m */
        public final /* synthetic */ AbstractC3298c1 f16807m;

        /* renamed from: n */
        public final /* synthetic */ int f16808n;

        /* renamed from: o */
        public final /* synthetic */ int f16809o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AbstractC3298c1 abstractC3298c1, int i14, int i15, AbstractC3298c1 abstractC3298c12, int i16, int i17, AbstractC3298c1 abstractC3298c13, int i18, int i19, AbstractC3298c1 abstractC3298c14, int i24, int i25) {
            super(1);
            this.f16798d = abstractC3298c1;
            this.f16799e = i14;
            this.f16800f = i15;
            this.f16801g = abstractC3298c12;
            this.f16802h = i16;
            this.f16803i = i17;
            this.f16804j = abstractC3298c13;
            this.f16805k = i18;
            this.f16806l = i19;
            this.f16807m = abstractC3298c14;
            this.f16808n = i24;
            this.f16809o = i25;
        }

        /* renamed from: a */
        public final void m11691a(@NotNull AbstractC3298c1.a aVar) {
            AbstractC3298c1.a.m14006m(aVar, this.f16798d, this.f16799e, this.f16800f, 0.0f, 4, null);
            AbstractC3298c1.a.m14006m(aVar, this.f16801g, this.f16802h, this.f16803i, 0.0f, 4, null);
            AbstractC3298c1.a.m14006m(aVar, this.f16804j, this.f16805k, this.f16806l, 0.0f, 4, null);
            AbstractC3298c1.a.m14006m(aVar, this.f16807m, this.f16808n, this.f16809o, 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m11691a(aVar);
            return Unit.f159932a;
        }
    }

    /* renamed from: d */
    public static final InterfaceC3324l0 m11686d(InterfaceC3327m0 interfaceC3327m0, AbstractC3298c1 abstractC3298c1, AbstractC3298c1 abstractC3298c12, AbstractC3298c1 abstractC3298c13, long j14) {
        int iM134747i = C42754c.m134747i(j14, abstractC3298c12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String());
        int iM134746h = C42754c.m134746h(j14, abstractC3298c12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String());
        return InterfaceC3327m0.m14130T0(interfaceC3327m0, iM134747i, iM134746h, null, new a(abstractC3298c13, (iM134747i - abstractC3298c13.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) / 2, (iM134746h - abstractC3298c13.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) / 2, abstractC3298c1, (iM134747i - abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) / 2, (iM134746h - abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) / 2, abstractC3298c12, (iM134747i - abstractC3298c12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) / 2, (iM134746h - abstractC3298c12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) / 2), 4, null);
    }

    /* renamed from: e */
    public static final InterfaceC3324l0 m11687e(InterfaceC3327m0 interfaceC3327m0, AbstractC3298c1 abstractC3298c1, AbstractC3298c1 abstractC3298c12, AbstractC3298c1 abstractC3298c13, AbstractC3298c1 abstractC3298c14, long j14, float f14) {
        int iM134747i = C42754c.m134747i(j14, abstractC3298c13.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String());
        int iM134746h = C42754c.m134746h(j14, abstractC3298c13.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String());
        int i14 = (iM134747i - abstractC3298c14.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) / 2;
        int i15 = (iM134746h - abstractC3298c14.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) / 2;
        int i16 = (iM134746h - abstractC3298c12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) / 2;
        int i17 = (iM134746h - abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) / 2;
        int i18 = (iM134747i - ((abstractC3298c12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() + interfaceC3327m0.mo6757S0(f14)) + abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String())) / 2;
        return InterfaceC3327m0.m14130T0(interfaceC3327m0, iM134747i, iM134746h, null, new b(abstractC3298c14, i14, i15, abstractC3298c1, abstractC3298c12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() + i18 + interfaceC3327m0.mo6757S0(f14), i17, abstractC3298c12, i18, i16, abstractC3298c13, (iM134747i - abstractC3298c13.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) / 2, (iM134746h - abstractC3298c13.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String()) / 2), 4, null);
    }

    /* renamed from: f */
    public static final InterfaceC3324l0 m11688f(InterfaceC3327m0 interfaceC3327m0, AbstractC3298c1 abstractC3298c1, AbstractC3298c1 abstractC3298c12, AbstractC3298c1 abstractC3298c13, AbstractC3298c1 abstractC3298c14, long j14, float f14, float f15, float f16) {
        int iM134747i = C42754c.m134747i(j14, Math.max(abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC3298c13.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()));
        int iM134746h = C42754c.m134746h(j14, C38171b.m114355d(abstractC3298c13.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() + interfaceC3327m0.mo6765w1(f14) + abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() + (interfaceC3327m0.mo6765w1(f16) * 2)));
        int iMo6757S0 = interfaceC3327m0.mo6757S0(C42759h.m134762p(f16 + f15));
        int i14 = (iM134747i - abstractC3298c12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) / 2;
        int i15 = (iM134747i - abstractC3298c14.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) / 2;
        int iMo6757S02 = iMo6757S0 - interfaceC3327m0.mo6757S0(f15);
        return InterfaceC3327m0.m14130T0(interfaceC3327m0, iM134747i, iM134746h, null, new c(abstractC3298c14, i15, iMo6757S02, abstractC3298c1, (iM134747i - abstractC3298c1.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) / 2, iMo6757S0 + abstractC3298c12.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() + interfaceC3327m0.mo6757S0(C42759h.m134762p(f14 + f15)), abstractC3298c12, i14, iMo6757S0, abstractC3298c13, (iM134747i - abstractC3298c13.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String()) / 2, iMo6757S02), 4, null);
    }
}
