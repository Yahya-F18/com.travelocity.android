package androidx.compose.animation;

import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.graphics.C3208o2;
import androidx.compose.p019ui.graphics.InterfaceC3247z0;
import androidx.compose.p019ui.layout.AbstractC3298c1;
import androidx.compose.p019ui.layout.C3313h1;
import androidx.compose.p019ui.layout.C3316i1;
import androidx.compose.p019ui.layout.InterfaceC3318j0;
import androidx.compose.p019ui.layout.InterfaceC3324l0;
import androidx.compose.p019ui.layout.InterfaceC3327m0;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ju3.C38171b;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p396l2.C42753b;
import p396l2.C42754c;
import p396l2.C42765n;
import p396l2.C42769r;
import p396l2.C42770s;
import p501p1.InterfaceC59308x;

/* compiled from: SharedTransitionScope.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u001f\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ&\u0010\u0012\u001a\u00020\u000f*\u00020\n2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0016ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011R*\u0010\u0019\u001a\u0004\u0018\u00010\r8\u0006@\u0006X\u0086\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R/\u0010\u0004\u001a\u0004\u0018\u00010\u00032\b\u0010\u001a\u001a\u0004\u0018\u00010\u00038F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001e\"\u0004\b\u001f\u0010 R7\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b!\u0010\u001c\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006&"}, m122960d2 = {"Landroidx/compose/animation/v0;", "Lp1/x;", "Landroidx/compose/ui/Modifier$a;", "Landroidx/compose/animation/g0;", "scaleToBounds", "Lkotlin/Function0;", "", "isEnabled", "<init>", "(Landroidx/compose/animation/g0;Lkotlin/jvm/functions/Function0;)V", "Landroidx/compose/ui/layout/m0;", "Landroidx/compose/ui/layout/j0;", "measurable", "Ll2/b;", "constraints", "Landroidx/compose/ui/layout/l0;", "measure-3p2s80s", "(Landroidx/compose/ui/layout/m0;Landroidx/compose/ui/layout/j0;J)Landroidx/compose/ui/layout/l0;", "measure", "d", "Ll2/b;", "getLookaheadConstraints-DWUhwKw", "()Ll2/b;", "setLookaheadConstraints-_Sx5XlM", "(Ll2/b;)V", "lookaheadConstraints", "<set-?>", "e", "Ln0/i1;", "H1", "()Landroidx/compose/animation/g0;", "K1", "(Landroidx/compose/animation/g0;)V", PhoneLaunchActivity.TAG, "I1", "()Lkotlin/jvm/functions/Function0;", "J1", "(Lkotlin/jvm/functions/Function0;)V", "animation_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.animation.v0 */
/* loaded from: classes.dex */
public final class C1843v0 extends Modifier.AbstractC3066a implements InterfaceC59308x {

    /* renamed from: d, reason: from kotlin metadata */
    public C42753b lookaheadConstraints;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 scaleToBounds;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC53449i1 isEnabled;

    /* compiled from: SharedTransitionScope.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/layout/c1$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/layout/c1$a;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    @SourceDebugExtension
    /* renamed from: androidx.compose.animation.v0$a */
    public static final class a extends Lambda implements Function1<AbstractC3298c1.a, Unit> {

        /* renamed from: e */
        public final /* synthetic */ AbstractC3298c1 f8995e;

        /* renamed from: f */
        public final /* synthetic */ long f8996f;

        /* renamed from: g */
        public final /* synthetic */ long f8997g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC3327m0 f8998h;

        /* compiled from: SharedTransitionScope.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Landroidx/compose/ui/graphics/z0;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/graphics/z0;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
        /* renamed from: androidx.compose.animation.v0$a$a, reason: collision with other inner class name */
        public static final class C89070a extends Lambda implements Function1<InterfaceC3247z0, Unit> {

            /* renamed from: d */
            public final /* synthetic */ long f8999d;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public C89070a(long j14) {
                super(1);
                this.f8999d = j14;
            }

            /* renamed from: a */
            public final void m6612a(@NotNull InterfaceC3247z0 interfaceC3247z0) {
                interfaceC3247z0.mo13171j(C3313h1.m14067b(this.f8999d));
                interfaceC3247z0.mo13174l(C3313h1.m14068c(this.f8999d));
                interfaceC3247z0.mo13159W(C3208o2.m13518a(0.0f, 0.0f));
            }

            @Override // kotlin.jvm.functions.Function1
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3247z0 interfaceC3247z0) {
                m6612a(interfaceC3247z0);
                return Unit.f159932a;
            }
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(AbstractC3298c1 abstractC3298c1, long j14, long j15, InterfaceC3327m0 interfaceC3327m0) {
            super(1);
            this.f8995e = abstractC3298c1;
            this.f8996f = j14;
            this.f8997g = j15;
            this.f8998h = interfaceC3327m0;
        }

        /* renamed from: a */
        public final void m6611a(@NotNull AbstractC3298c1.a aVar) {
            C1814g0 c1814g0M6607H1 = C1843v0.this.m6607H1();
            if (!C1843v0.this.m6608I1().invoke().booleanValue() || c1814g0M6607H1 == null) {
                AbstractC3298c1.a.m14004i(aVar, this.f8995e, 0, 0, 0.0f, 4, null);
                return;
            }
            long jM14085a = (C42769r.m134846g(this.f8996f) == 0 || C42769r.m134845f(this.f8996f) == 0) ? C3316i1.m14085a(1.0f, 1.0f) : c1814g0M6607H1.getContentScale().mo14102a(C42770s.m134855e(this.f8996f), C42770s.m134855e(this.f8997g));
            long jMo12797a = c1814g0M6607H1.getAlignment().mo12797a(C42770s.m134851a(C38171b.m114355d(C42769r.m134846g(this.f8996f) * C3313h1.m14067b(jM14085a)), C38171b.m114355d(C42769r.m134845f(this.f8996f) * C3313h1.m14068c(jM14085a))), this.f8997g, this.f8998h.getLayoutDirection());
            AbstractC3298c1.a.m14011w(aVar, this.f8995e, C42765n.m134810j(jMo12797a), C42765n.m134811k(jMo12797a), 0.0f, new C89070a(jM14085a), 4, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AbstractC3298c1.a aVar) {
            m6611a(aVar);
            return Unit.f159932a;
        }
    }

    public C1843v0(C1814g0 c1814g0, @NotNull Function0<Boolean> function0) {
        this.scaleToBounds = C53513x2.m167685f(c1814g0, null, 2, null);
        this.isEnabled = C53513x2.m167685f(function0, null, 2, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: H1 */
    public final C1814g0 m6607H1() {
        return (C1814g0) this.scaleToBounds.getValue();
    }

    @NotNull
    /* renamed from: I1 */
    public final Function0<Boolean> m6608I1() {
        return (Function0) this.isEnabled.getValue();
    }

    /* renamed from: J1 */
    public final void m6609J1(@NotNull Function0<Boolean> function0) {
        this.isEnabled.setValue(function0);
    }

    /* renamed from: K1 */
    public final void m6610K1(C1814g0 c1814g0) {
        this.scaleToBounds.setValue(c1814g0);
    }

    @Override // p501p1.InterfaceC59308x
    @NotNull
    /* renamed from: measure-3p2s80s */
    public InterfaceC3324l0 mo279706measure3p2s80s(@NotNull InterfaceC3327m0 interfaceC3327m0, @NotNull InterfaceC3318j0 interfaceC3318j0, long j14) {
        if (interfaceC3327m0.mo8220N0()) {
            this.lookaheadConstraints = C42753b.m134716a(j14);
        }
        C42753b c42753b = this.lookaheadConstraints;
        Intrinsics.m123812g(c42753b);
        AbstractC3298c1 abstractC3298c1Mo14089Y0 = interfaceC3318j0.mo14089Y0(c42753b.getValue());
        long jM134851a = C42770s.m134851a(abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_WIDTH java.lang.String(), abstractC3298c1Mo14089Y0.getCom.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys.OT_UX_HEIGHT java.lang.String());
        long jM134744f = C42754c.m134744f(j14, jM134851a);
        return InterfaceC3327m0.m14130T0(interfaceC3327m0, C42769r.m134846g(jM134744f), C42769r.m134845f(jM134744f), null, new a(abstractC3298c1Mo14089Y0, jM134851a, jM134744f, interfaceC3327m0), 4, null);
    }
}
