package androidx.compose.foundation.layout;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.AbstractC3290a;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3293b;
import androidx.compose.p019ui.layout.C3336q;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import androidx.compose.p019ui.platform.C3513p1;
import androidx.compose.p019ui.platform.C3523r1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.C42759h;

/* compiled from: AlignmentLine.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\u001a2\u0010\u0006\u001a\u00020\u0000*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0003H\u0007ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a*\u0010\n\u001a\u00020\u0000*\u00020\u00002\b\b\u0002\u0010\b\u001a\u00020\u00032\b\b\u0002\u0010\t\u001a\u00020\u0003H\u0007ø\u0001\u0000¢\u0006\u0004\b\n\u0010\u000b\u001a>\u0010\u0012\u001a\u00020\u0011*\u00020\f2\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0013\"\u0018\u0010\u0017\u001a\u00020\u0014*\u00020\u00018BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0018"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/layout/a;", "alignmentLine", "Ll2/h;", "before", "after", "e", "(Landroidx/compose/ui/Modifier;Landroidx/compose/ui/layout/a;FF)Landroidx/compose/ui/Modifier;", "top", "bottom", "g", "(Landroidx/compose/ui/Modifier;FF)Landroidx/compose/ui/Modifier;", "Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "measurable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/a;FFLandroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;", "", "d", "(Landroidx/compose/ui/layout/a;)Z", "horizontal", "foundation-layout_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.foundation.layout.b */
/* loaded from: classes.dex */
public final class C1988b {

    /* compiled from: AlignmentLine.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.foundation.layout.b$a */
    public static final class a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3290a f9983d;

        /* renamed from: e */
        public final /* synthetic */ float f9984e;

        /* renamed from: f */
        public final /* synthetic */ int f9985f;

        /* renamed from: g */
        public final /* synthetic */ int f9986g;

        /* renamed from: h */
        public final /* synthetic */ int f9987h;

        /* renamed from: i */
        public final /* synthetic */ AbstractC3298c1 f9988i;

        /* renamed from: j */
        public final /* synthetic */ int f9989j;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC3290a abstractC3290a, float f14, int i14, int i15, int i16, AbstractC3298c1 abstractC3298c1, int i17) {
            super(1);
            this.f9983d = abstractC3290a;
            this.f9984e = f14;
            this.f9985f = i14;
            this.f9986g = i15;
            this.f9987h = i16;
            this.f9988i = abstractC3298c1;
            this.f9989j = i17;
        }

        /* renamed from: a */
        public final void m7269a(@NotNull AbstractC3298c1.a aVar) {
            int i14;
            if (C1988b.m7265d(this.f9983d)) {
                i14 = 0;
            } else {
                i14 = !C42759h.m134764r(this.f9984e, C42759h.INSTANCE.m134772c()) ? this.f9985f : (this.f9986g - this.f9987h) - this.f9988i.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
            }
            AbstractC3298c1.a.m14006m(aVar, this.f9988i, i14, C1988b.m7265d(this.f9983d) ? !C42759h.m134764r(this.f9984e, C42759h.INSTANCE.m134772c()) ? this.f9985f : (this.f9989j - this.f9987h) - this.f9988i.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() : 0, 0.0f, 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m7269a(aVar);
            return Unit.f159932a;
        }
    }

    /* compiled from: InspectableValue.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0010\u0004\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/platform/r1;", "", "invoke", "(Landroidx/compose/ui/platform/r1;)V", "<anonymous>"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.foundation.layout.b$b */
    public static final class b extends Lambda implements Function1<C3523r1, Unit> {

        /* renamed from: d */
        public final /* synthetic */ AbstractC3290a f9990d;

        /* renamed from: e */
        public final /* synthetic */ float f9991e;

        /* renamed from: f */
        public final /* synthetic */ float f9992f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(AbstractC3290a abstractC3290a, float f14, float f15) {
            super(1);
            this.f9990d = abstractC3290a;
            this.f9991e = f14;
            this.f9992f = f15;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3523r1 c3523r1) {
            invoke2(c3523r1);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull C3523r1 c3523r1) {
            c3523r1.m15214d("paddingFrom");
            c3523r1.getProperties().m15356c("alignmentLine", this.f9990d);
            c3523r1.getProperties().m15356c("before", C42759h.m134760k(this.f9991e));
            c3523r1.getProperties().m15356c("after", C42759h.m134760k(this.f9992f));
        }
    }

    /* renamed from: c */
    public static final InterfaceC3324l0 m7264c(InterfaceC3327m0 interfaceC3327m0, AbstractC3290a abstractC3290a, float f14, float f15, InterfaceC3318j0 interfaceC3318j0, long j14) {
        AbstractC3298c1 abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(m7265d(abstractC3290a) ? C42753b.m134719d(j14, 0, 0, 0, 0, 11, null) : C42753b.m134719d(j14, 0, 0, 0, 0, 14, null));
        int iMo14137Z0 = abstractC3298c1Mo14089Y0.mo14137Z0(abstractC3290a);
        if (iMo14137Z0 == Integer.MIN_VALUE) {
            iMo14137Z0 = 0;
        }
        int i14 = m7265d(abstractC3290a) ? abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() : abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String();
        int iM134726k = m7265d(abstractC3290a) ? C42753b.m134726k(j14) : C42753b.m134727l(j14);
        C42759h.Companion companion = C42759h.INSTANCE;
        int i15 = iM134726k - i14;
        int iM123979q = C41123b.m123979q((!C42759h.m134764r(f14, companion.m134772c()) ? interfaceC3327m0.mo6757S0(f14) : 0) - iMo14137Z0, 0, i15);
        int iM123979q2 = C41123b.m123979q(((!C42759h.m134764r(f15, companion.m134772c()) ? interfaceC3327m0.mo6757S0(f15) : 0) - i14) + iMo14137Z0, 0, i15 - iM123979q);
        int i16 = m7265d(abstractC3290a) ? abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() : Math.max(abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String() + iM123979q + iM123979q2, C42753b.m134729n(j14));
        int iMax = m7265d(abstractC3290a) ? Math.max(abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String() + iM123979q + iM123979q2, C42753b.m134728m(j14)) : abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String();
        int i17 = i16;
        return InterfaceC3327m0.m14130T0(interfaceC3327m0, i17, iMax, null, new a(abstractC3290a, f14, iM123979q, i17, iM123979q2, abstractC3298c1Mo14089Y0, iMax), 4, null);
    }

    /* renamed from: d */
    public static final boolean m7265d(AbstractC3290a abstractC3290a) {
        return abstractC3290a instanceof C3336q;
    }

    @NotNull
    /* renamed from: e */
    public static final Modifier m7266e(@NotNull Modifier modifier, @NotNull AbstractC3290a abstractC3290a, float f14, float f15) {
        return modifier.then(new AlignmentLineOffsetDpElement(abstractC3290a, f14, f15, C3513p1.m15203b() ? new b(abstractC3290a, f14, f15) : C3513p1.m15202a(), null));
    }

    /* renamed from: f */
    public static /* synthetic */ Modifier m7267f(Modifier modifier, AbstractC3290a abstractC3290a, float f14, float f15, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            f14 = C42759h.INSTANCE.m134772c();
        }
        if ((i14 & 4) != 0) {
            f15 = C42759h.INSTANCE.m134772c();
        }
        return m7266e(modifier, abstractC3290a, f14, f15);
    }

    @NotNull
    /* renamed from: g */
    public static final Modifier m7268g(@NotNull Modifier modifier, float f14, float f15) {
        C42759h.Companion companion = C42759h.INSTANCE;
        return modifier.then(!C42759h.m134764r(f14, companion.m134772c()) ? m7267f(Modifier.INSTANCE, C3293b.m13969a(), f14, 0.0f, 4, null) : Modifier.INSTANCE).then(!C42759h.m134764r(f15, companion.m134772c()) ? m7267f(Modifier.INSTANCE, C3293b.m13970b(), 0.0f, f15, 2, null) : Modifier.INSTANCE);
    }
}
