package kotlin;

import androidx.compose.foundation.C1882e;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2035o1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.ConstraintLayoutScope;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import androidx.constraintlayout.compose.InterfaceC3691y;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.searchresults.helpers.TripsIconAnimationConstants;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import du3.C23268a;
import ko2.EnumC41023d;
import kotlin.C37717z;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;
import re.OneKeyUniversalOnboardingWelcomeScreen;
import rz2.C66892f0;
import rz2.C66903q;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import xv3.InterfaceC84103o0;

/* compiled from: OneKeyUniversalOnboardingComponent.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u001aw\u0010\n\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0007¢\u0006\u0004\b\n\u0010\u000b\u001a\u0091\u0001\u0010\u0015\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0091\u0001\u0010\u0017\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0007¢\u0006\u0004\b\u0017\u0010\u0016\u001a\u0091\u0001\u0010\u0018\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\r\u001a\u00020\f2\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\u00102\u0006\u0010\u0014\u001a\u00020\u0013H\u0003¢\u0006\u0004\b\u0018\u0010\u0016¨\u0006\u0019"}, m122960d2 = {"Lre/o70;", "data", "Lkotlin/Function0;", "", "onLearnMoreLinkCLicked", "onTermsAndConditionsCLicked", "onPrivacyStatementCLicked", "onPrimaryButtonClicked", "onDismissIconClicked", "onMutationError", "k", "(Lre/o70;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "Ltz2/v;", "tracking", "Ljo2/h1;", "operationService", "Ln0/i1;", "", "buttonEnabledState", "Lko2/d;", "layoutType", "s", "(Lre/o70;Lkotlin/jvm/functions/Function0;Ltz2/v;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Ljo2/h1;Lkotlin/jvm/functions/Function0;Ln0/i1;Lko2/d;Landroidx/compose/runtime/a;II)V", "w", "u", "loyalty_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: jo2.z */
/* loaded from: classes2.dex */
public final class C37717z {

    /* compiled from: OneKeyUniversalOnboardingComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: jo2.z$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ OneKeyUniversalOnboardingWelcomeScreen f144702d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f144703e;

        /* renamed from: f */
        public final /* synthetic */ EnumC41023d f144704f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f144705g;

        /* renamed from: h */
        public final /* synthetic */ InterfaceC74590v f144706h;

        /* renamed from: i */
        public final /* synthetic */ Function0<Unit> f144707i;

        /* renamed from: j */
        public final /* synthetic */ Function0<Unit> f144708j;

        /* renamed from: k */
        public final /* synthetic */ Function0<Unit> f144709k;

        /* renamed from: l */
        public final /* synthetic */ Function0<Unit> f144710l;

        /* renamed from: m */
        public final /* synthetic */ Function0<Unit> f144711m;

        /* compiled from: OneKeyUniversalOnboardingComponent.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: jo2.z$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C89847a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f144712a;

            static {
                int[] iArr = new int[EnumC41023d.values().length];
                try {
                    iArr[EnumC41023d.f159815d.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[EnumC41023d.f159816e.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[EnumC41023d.f159817f.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                f144712a = iArr;
            }
        }

        public a(OneKeyUniversalOnboardingWelcomeScreen oneKeyUniversalOnboardingWelcomeScreen, InterfaceC53449i1<Boolean> interfaceC53449i1, EnumC41023d enumC41023d, Function0<Unit> function0, InterfaceC74590v interfaceC74590v, Function0<Unit> function02, Function0<Unit> function03, Function0<Unit> function04, Function0<Unit> function05, Function0<Unit> function06) {
            this.f144702d = oneKeyUniversalOnboardingWelcomeScreen;
            this.f144703e = interfaceC53449i1;
            this.f144704f = enumC41023d;
            this.f144705g = function0;
            this.f144706h = interfaceC74590v;
            this.f144707i = function02;
            this.f144708j = function03;
            this.f144709k = function04;
            this.f144710l = function05;
            this.f144711m = function06;
        }

        /* renamed from: h */
        public static final Unit m112872h(InterfaceC53449i1 interfaceC53449i1) {
            interfaceC53449i1.setValue(Boolean.TRUE);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m112873g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(932443663, i14, -1, "com.eg.shareduicomponents.rowonboarding.OneKeyUniversalOnboardingWelcomeScreenComponent.<anonymous> (OneKeyUniversalOnboardingComponent.kt:58)");
            }
            C37667h1 c37667h1 = new C37667h1(C66892f0.m209675E(interfaceC3048a, 0), C66892f0.m209696u(interfaceC3048a, 0), (InterfaceC74589u) interfaceC3048a.mo12231e(C66903q.m209721T()));
            OneKeyUniversalOnboardingWelcomeScreen.OnLoadOperation onLoadOperation = this.f144702d.getOnLoadOperation();
            String actionType = onLoadOperation != null ? onLoadOperation.getActionType() : null;
            interfaceC3048a.mo12271u(1205479096);
            if (actionType != null) {
                final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.f144703e;
                interfaceC3048a.mo12271u(1324545572);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: jo2.y
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C37717z.a.m112872h(interfaceC53449i1);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                C37667h1.m112696g(c37667h1, actionType, null, (Function0) objMo12199O, 2, null);
                Unit unit = Unit.f159932a;
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7571f(C1882e.m6778d(Modifier.INSTANCE, C18516a.f60310a.m47704kp(interfaceC3048a, C18516a.f60311b), null, 2, null), 0.0f, 1, null), "WelcomeScreenParentView");
            EnumC41023d enumC41023d = this.f144704f;
            OneKeyUniversalOnboardingWelcomeScreen oneKeyUniversalOnboardingWelcomeScreen = this.f144702d;
            Function0<Unit> function0 = this.f144705g;
            InterfaceC74590v interfaceC74590v = this.f144706h;
            Function0<Unit> function02 = this.f144707i;
            Function0<Unit> function03 = this.f144708j;
            Function0<Unit> function04 = this.f144709k;
            Function0<Unit> function05 = this.f144710l;
            Function0<Unit> function06 = this.f144711m;
            InterfaceC53449i1<Boolean> interfaceC53449i12 = this.f144703e;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15206a);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            int i15 = C89847a.f144712a[enumC41023d.ordinal()];
            if (i15 == 1) {
                interfaceC3048a.mo12271u(-1888375919);
                C37717z.m112866u(oneKeyUniversalOnboardingWelcomeScreen, function0, interfaceC74590v, function02, function03, function04, function05, c37667h1, function06, interfaceC53449i12, enumC41023d, interfaceC3048a, 805306368, 0);
                interfaceC3048a.mo12262r();
            } else if (i15 == 2) {
                interfaceC3048a.mo12271u(-1887772752);
                C37717z.m112868w(oneKeyUniversalOnboardingWelcomeScreen, function0, interfaceC74590v, function02, function03, function04, function05, c37667h1, function06, interfaceC53449i12, enumC41023d, interfaceC3048a, 805306368, 0);
                interfaceC3048a.mo12262r();
            } else {
                if (i15 != 3) {
                    interfaceC3048a.mo12271u(1324557183);
                    interfaceC3048a.mo12262r();
                    throw new NoWhenBranchMatchedException();
                }
                interfaceC3048a.mo12271u(-1887174483);
                C37717z.m112864s(oneKeyUniversalOnboardingWelcomeScreen, function0, interfaceC74590v, function02, function03, function04, function05, c37667h1, function06, interfaceC53449i12, enumC41023d, interfaceC3048a, 805306368, 0);
                interfaceC3048a.mo12262r();
            }
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m112873g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: OneKeyUniversalOnboardingComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo2.z$b */
    public static final class b implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f144713d;

        public b(C3662g c3662g) {
            this.f144713d = c3662g;
        }

        /* renamed from: a */
        public final void m112874a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), this.f144713d.getTop(), 0.0f, 0.0f, 6, null);
            constrainAs.m15652s(InterfaceC3691y.INSTANCE.m15787c());
            C3660f.m15634c(constrainAs, constrainAs.getParent(), 0.0f, 2, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m112874a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: OneKeyUniversalOnboardingComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo2.z$c */
    public static final class c implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f144714d;

        public c(C3662g c3662g) {
            this.f144714d = c3662g;
        }

        /* renamed from: a */
        public final void m112875a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f144714d.getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            constrainAs.m15652s(InterfaceC3691y.INSTANCE.m15788d());
            C3660f.m15634c(constrainAs, constrainAs.getParent(), 0.0f, 2, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m112875a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo2.z$d */
    public static final class d extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f144715d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C3673l0 c3673l0) {
            super(1);
            this.f144715d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f144715d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: jo2.z$e */
    public static final class e extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f144716d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f144717e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f144718f;

        /* renamed from: g */
        public final /* synthetic */ OneKeyUniversalOnboardingWelcomeScreen f144719g;

        /* renamed from: h */
        public final /* synthetic */ Function0 f144720h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC74590v f144721i;

        /* renamed from: j */
        public final /* synthetic */ EnumC41023d f144722j;

        /* renamed from: k */
        public final /* synthetic */ Function0 f144723k;

        /* renamed from: l */
        public final /* synthetic */ Function0 f144724l;

        /* renamed from: m */
        public final /* synthetic */ Function0 f144725m;

        /* renamed from: n */
        public final /* synthetic */ C37667h1 f144726n;

        /* renamed from: o */
        public final /* synthetic */ Function0 f144727o;

        /* renamed from: p */
        public final /* synthetic */ InterfaceC53449i1 f144728p;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public e(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, OneKeyUniversalOnboardingWelcomeScreen oneKeyUniversalOnboardingWelcomeScreen, Function0 function02, InterfaceC74590v interfaceC74590v, EnumC41023d enumC41023d, Function0 function03, Function0 function04, Function0 function05, C37667h1 c37667h1, Function0 function06, InterfaceC53449i1 interfaceC53449i1) {
            super(2);
            this.f144717e = constraintLayoutScope;
            this.f144718f = function0;
            this.f144719g = oneKeyUniversalOnboardingWelcomeScreen;
            this.f144720h = function02;
            this.f144721i = interfaceC74590v;
            this.f144722j = enumC41023d;
            this.f144723k = function03;
            this.f144724l = function04;
            this.f144725m = function05;
            this.f144726n = c37667h1;
            this.f144727o = function06;
            this.f144728p = interfaceC53449i1;
            this.f144716d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            int helpersHashCode = this.f144717e.getHelpersHashCode();
            this.f144717e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f144717e;
            interfaceC3048a.mo12271u(-627166676);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM6667f = ScrollKt.m6667f(companion, ScrollKt.m6664c(0, interfaceC3048a, 0, 1), false, null, false, 14, null);
            interfaceC3048a.mo12271u(-1959888989);
            boolean zMo12268t = interfaceC3048a.mo12268t(c3662gM15584b);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new b(c3662gM15584b);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15580o = constraintLayoutScope.m15580o(modifierM6667f, c3662gM15583a, (Function1) objMo12199O);
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15580o);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C37712w1.m112747H(this.f144719g, this.f144720h, this.f144721i, this.f144722j, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b), 0.0f, 0.0f, 13, null);
            interfaceC3048a.mo12271u(-1959865932);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(c3662gM15583a);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new c(c3662gM15583a);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15580o2 = constraintLayoutScope.m15580o(modifierM7352o, c3662gM15584b, (Function1) objMo12199O2);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM15580o2);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C37712w1.m112741B(this.f144719g, this.f144723k, this.f144724l, this.f144725m, this.f144726n, this.f144727o, this.f144721i, this.f144728p, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12262r();
            if (this.f144717e.getHelpersHashCode() != helpersHashCode) {
                this.f144718f.invoke();
            }
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo2.z$f */
    public static final class f extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f144729d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public f(C3673l0 c3673l0) {
            super(1);
            this.f144729d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f144729d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: jo2.z$g */
    public static final class g extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f144730d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f144731e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f144732f;

        /* renamed from: g */
        public final /* synthetic */ ScrollState f144733g;

        /* renamed from: h */
        public final /* synthetic */ OneKeyUniversalOnboardingWelcomeScreen f144734h;

        /* renamed from: i */
        public final /* synthetic */ Function0 f144735i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC74590v f144736j;

        /* renamed from: k */
        public final /* synthetic */ EnumC41023d f144737k;

        /* renamed from: l */
        public final /* synthetic */ Function0 f144738l;

        /* renamed from: m */
        public final /* synthetic */ Function0 f144739m;

        /* renamed from: n */
        public final /* synthetic */ Function0 f144740n;

        /* renamed from: o */
        public final /* synthetic */ Function0 f144741o;

        /* renamed from: p */
        public final /* synthetic */ C37667h1 f144742p;

        /* renamed from: q */
        public final /* synthetic */ Function0 f144743q;

        /* renamed from: r */
        public final /* synthetic */ InterfaceC53449i1 f144744r;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, ScrollState scrollState, OneKeyUniversalOnboardingWelcomeScreen oneKeyUniversalOnboardingWelcomeScreen, Function0 function02, InterfaceC74590v interfaceC74590v, EnumC41023d enumC41023d, Function0 function03, Function0 function04, Function0 function05, Function0 function06, C37667h1 c37667h1, Function0 function07, InterfaceC53449i1 interfaceC53449i1) {
            super(2);
            this.f144731e = constraintLayoutScope;
            this.f144732f = function0;
            this.f144733g = scrollState;
            this.f144734h = oneKeyUniversalOnboardingWelcomeScreen;
            this.f144735i = function02;
            this.f144736j = interfaceC74590v;
            this.f144737k = enumC41023d;
            this.f144738l = function03;
            this.f144739m = function04;
            this.f144740n = function05;
            this.f144741o = function06;
            this.f144742p = c37667h1;
            this.f144743q = function07;
            this.f144744r = interfaceC53449i1;
            this.f144730d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            int helpersHashCode = this.f144731e.getHelpersHashCode();
            this.f144731e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f144731e;
            interfaceC3048a.mo12271u(-1781736045);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            float fM48152F5 = c18518c.m48152F5(interfaceC3048a, i15);
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM6667f = ScrollKt.m6667f(companion, this.f144733g, false, null, false, 14, null);
            interfaceC3048a.mo12271u(358173016);
            boolean zMo12268t = interfaceC3048a.mo12268t(c3662gM15583a);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new i(c3662gM15583a);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15580o = constraintLayoutScope.m15580o(modifierM6667f, c3662gM15584b, (Function1) objMo12199O);
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15580o);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C37712w1.m112744E(this.f144734h, this.f144735i, this.f144736j, this.f144737k, interfaceC3048a, 0);
            C37712w1.m112747H(this.f144734h, this.f144738l, this.f144736j, this.f144737k, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            Modifier modifierM7352o = C1998d1.m7352o(companion, 0.0f, 0.0f, 0.0f, c18518c.m48128C5(interfaceC3048a, i15), 7, null);
            interfaceC3048a.mo12271u(358195612);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(c3662gM15584b) | interfaceC3048a.mo12277w(fM48152F5);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new j(c3662gM15584b, fM48152F5);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15580o2 = constraintLayoutScope.m15580o(modifierM7352o, c3662gM15583a, (Function1) objMo12199O2);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM15580o2);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C37712w1.m112741B(this.f144734h, this.f144739m, this.f144740n, this.f144741o, this.f144742p, this.f144743q, this.f144736j, this.f144744r, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12262r();
            if (this.f144731e.getHelpersHashCode() != helpersHashCode) {
                this.f144732f.invoke();
            }
        }
    }

    /* compiled from: OneKeyUniversalOnboardingComponent.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.rowonboarding.OneKeyUniversalOnboardingComponentKt$WelcomeScreenPhoneVersion$1$1", m123675f = "OneKeyUniversalOnboardingComponent.kt", m123676l = {318}, m123677m = "invokeSuspend")
    /* renamed from: jo2.z$h */
    public static final class h extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f144745d;

        /* renamed from: e */
        public final /* synthetic */ ScrollState f144746e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(ScrollState scrollState, Continuation<? super h> continuation) {
            super(2, continuation);
            this.f144746e = scrollState;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new h(this.f144746e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f144745d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                ScrollState scrollState = this.f144746e;
                this.f144745d = 1;
                if (ScrollState.m6674g(scrollState, TripsIconAnimationConstants.RingAnimation.ANIMATION_SCALE_DELAY, null, this, 2, null) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((h) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: OneKeyUniversalOnboardingComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo2.z$i */
    public static final class i implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f144747d;

        public i(C3662g c3662g) {
            this.f144747d = c3662g;
        }

        /* renamed from: a */
        public final void m112876a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), this.f144747d.getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            constrainAs.m15652s(InterfaceC3691y.INSTANCE.m15787c());
            C3660f.m15634c(constrainAs, constrainAs.getParent(), 0.0f, 2, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m112876a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: OneKeyUniversalOnboardingComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo2.z$j */
    public static final class j implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f144748d;

        /* renamed from: e */
        public final /* synthetic */ float f144749e;

        public j(C3662g c3662g, float f14) {
            this.f144748d = c3662g;
            this.f144749e = f14;
        }

        /* renamed from: a */
        public final void m112877a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f144748d.getBottom(), this.f144749e, 0.0f, 4, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            constrainAs.m15652s(InterfaceC3691y.INSTANCE.m15788d());
            C3660f.m15634c(constrainAs, constrainAs.getParent(), 0.0f, 2, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m112877a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo2.z$k */
    public static final class k extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f144750d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(C3673l0 c3673l0) {
            super(1);
            this.f144750d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f144750d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: jo2.z$l */
    public static final class l extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f144751d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f144752e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f144753f;

        /* renamed from: g */
        public final /* synthetic */ OneKeyUniversalOnboardingWelcomeScreen f144754g;

        /* renamed from: h */
        public final /* synthetic */ Function0 f144755h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC74590v f144756i;

        /* renamed from: j */
        public final /* synthetic */ EnumC41023d f144757j;

        /* renamed from: k */
        public final /* synthetic */ Function0 f144758k;

        /* renamed from: l */
        public final /* synthetic */ Function0 f144759l;

        /* renamed from: m */
        public final /* synthetic */ Function0 f144760m;

        /* renamed from: n */
        public final /* synthetic */ Function0 f144761n;

        /* renamed from: o */
        public final /* synthetic */ C37667h1 f144762o;

        /* renamed from: p */
        public final /* synthetic */ Function0 f144763p;

        /* renamed from: q */
        public final /* synthetic */ InterfaceC53449i1 f144764q;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public l(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, OneKeyUniversalOnboardingWelcomeScreen oneKeyUniversalOnboardingWelcomeScreen, Function0 function02, InterfaceC74590v interfaceC74590v, EnumC41023d enumC41023d, Function0 function03, Function0 function04, Function0 function05, Function0 function06, C37667h1 c37667h1, Function0 function07, InterfaceC53449i1 interfaceC53449i1) {
            super(2);
            this.f144752e = constraintLayoutScope;
            this.f144753f = function0;
            this.f144754g = oneKeyUniversalOnboardingWelcomeScreen;
            this.f144755h = function02;
            this.f144756i = interfaceC74590v;
            this.f144757j = enumC41023d;
            this.f144758k = function03;
            this.f144759l = function04;
            this.f144760m = function05;
            this.f144761n = function06;
            this.f144762o = c37667h1;
            this.f144763p = function07;
            this.f144764q = interfaceC53449i1;
            this.f144751d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            int helpersHashCode = this.f144752e.getHelpersHashCode();
            this.f144752e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f144752e;
            interfaceC3048a.mo12271u(-720785188);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            float fM48128C5 = C18518c.f60317a.m48128C5(interfaceC3048a, C18518c.f60318b);
            float fM134762p = C42759h.m134762p(600);
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM6667f = ScrollKt.m6667f(companion, ScrollKt.m6664c(0, interfaceC3048a, 0, 1), false, null, false, 14, null);
            interfaceC3048a.mo12271u(-1962906947);
            boolean zMo12268t = interfaceC3048a.mo12268t(c3662gM15583a);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new m(c3662gM15583a);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15580o = constraintLayoutScope.m15580o(modifierM6667f, c3662gM15584b, (Function1) objMo12199O);
            interfaceC3048a.mo12197N(-270267587);
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = new C3673l0();
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12221Z();
            C3673l0 c3673l0 = (C3673l0) objMo12199O2;
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (objMo12199O3 == companion2.m12453a()) {
                objMo12199O3 = new ConstraintLayoutScope();
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12221Z();
            ConstraintLayoutScope constraintLayoutScope2 = (ConstraintLayoutScope) objMo12199O3;
            interfaceC3048a.mo12197N(-3687241);
            Object objMo12199O4 = interfaceC3048a.mo12199O();
            if (objMo12199O4 == companion2.m12453a()) {
                objMo12199O4 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048a.mo12187I(objMo12199O4);
            }
            interfaceC3048a.mo12221Z();
            Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope2, (InterfaceC53449i1) objMo12199O4, c3673l0, interfaceC3048a, 4544);
            C3297c0.m13978a(C77028m.m241498f(modifierM15580o, false, new q(c3673l0), 1, null), C76975c.m241305b(interfaceC3048a, -819894182, true, new r(constraintLayoutScope2, 0, pairM15574j.m122968b(), fM134762p, this.f144754g, this.f144755h, this.f144756i, this.f144757j, this.f144758k)), pairM15574j.m122967a(), interfaceC3048a, 48, 0);
            interfaceC3048a.mo12221Z();
            Modifier modifierM7559C = C2043r1.m7559C(companion, 0.0f, fM134762p, 1, null);
            interfaceC3048a.mo12271u(-1962855346);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(c3662gM15584b) | interfaceC3048a.mo12277w(fM48128C5);
            Object objMo12199O5 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O5 == companion2.m12453a()) {
                objMo12199O5 = new p(c3662gM15584b, fM48128C5);
                interfaceC3048a.mo12187I(objMo12199O5);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15580o2 = constraintLayoutScope.m15580o(modifierM7559C, c3662gM15583a, (Function1) objMo12199O5);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15580o2);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C37712w1.m112741B(this.f144754g, this.f144759l, this.f144760m, this.f144761n, this.f144762o, this.f144763p, this.f144756i, this.f144764q, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12262r();
            if (this.f144752e.getHelpersHashCode() != helpersHashCode) {
                this.f144753f.invoke();
            }
        }
    }

    /* compiled from: OneKeyUniversalOnboardingComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo2.z$m */
    public static final class m implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f144765d;

        public m(C3662g c3662g) {
            this.f144765d = c3662g;
        }

        /* renamed from: a */
        public final void m112878a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), this.f144765d.getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getStart(), constrainAs.getParent().getStart(), 0.0f, 0.0f, 6, null);
            InterfaceC3681p0.a.m15753a(constrainAs.getEnd(), constrainAs.getParent().getEnd(), 0.0f, 0.0f, 6, null);
            constrainAs.m15652s(InterfaceC3691y.INSTANCE.m15787c());
            C3660f.m15634c(constrainAs, this.f144765d, 0.0f, 2, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m112878a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: OneKeyUniversalOnboardingComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo2.z$n */
    public static final class n implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f144766d;

        public n(C3662g c3662g) {
            this.f144766d = c3662g;
        }

        /* renamed from: a */
        public final void m112879a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), constrainAs.getParent().getTop(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), this.f144766d.getTop(), 0.0f, 0.0f, 6, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m112879a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: OneKeyUniversalOnboardingComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo2.z$o */
    public static final class o implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f144767d;

        public o(C3662g c3662g) {
            this.f144767d = c3662g;
        }

        /* renamed from: a */
        public final void m112880a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f144767d.getBottom(), 0.0f, 0.0f, 6, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            C3660f.m15634c(constrainAs, constrainAs.getParent(), 0.0f, 2, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m112880a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: OneKeyUniversalOnboardingComponent.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo2.z$p */
    public static final class p implements Function1<C3660f, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3662g f144768d;

        /* renamed from: e */
        public final /* synthetic */ float f144769e;

        public p(C3662g c3662g, float f14) {
            this.f144768d = c3662g;
            this.f144769e = f14;
        }

        /* renamed from: a */
        public final void m112881a(C3660f constrainAs) {
            Intrinsics.checkNotNullParameter(constrainAs, "$this$constrainAs");
            InterfaceC3661f0.a.m15662a(constrainAs.getTop(), this.f144768d.getBottom(), this.f144769e, 0.0f, 4, null);
            InterfaceC3661f0.a.m15662a(constrainAs.getBottom(), constrainAs.getParent().getBottom(), 0.0f, 0.0f, 6, null);
            constrainAs.m15652s(InterfaceC3691y.INSTANCE.m15788d());
            C3660f.m15634c(constrainAs, constrainAs.getParent(), 0.0f, 2, null);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(C3660f c3660f) {
            m112881a(c3660f);
            return Unit.f159932a;
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo2.z$q */
    public static final class q extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f144770d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public q(C3673l0 c3673l0) {
            super(1);
            this.f144770d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f144770d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: jo2.z$r */
    public static final class r extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f144771d;

        /* renamed from: e */
        public final /* synthetic */ ConstraintLayoutScope f144772e;

        /* renamed from: f */
        public final /* synthetic */ Function0 f144773f;

        /* renamed from: g */
        public final /* synthetic */ float f144774g;

        /* renamed from: h */
        public final /* synthetic */ OneKeyUniversalOnboardingWelcomeScreen f144775h;

        /* renamed from: i */
        public final /* synthetic */ Function0 f144776i;

        /* renamed from: j */
        public final /* synthetic */ InterfaceC74590v f144777j;

        /* renamed from: k */
        public final /* synthetic */ EnumC41023d f144778k;

        /* renamed from: l */
        public final /* synthetic */ Function0 f144779l;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public r(ConstraintLayoutScope constraintLayoutScope, int i14, Function0 function0, float f14, OneKeyUniversalOnboardingWelcomeScreen oneKeyUniversalOnboardingWelcomeScreen, Function0 function02, InterfaceC74590v interfaceC74590v, EnumC41023d enumC41023d, Function0 function03) {
            super(2);
            this.f144772e = constraintLayoutScope;
            this.f144773f = function0;
            this.f144774g = f14;
            this.f144775h = oneKeyUniversalOnboardingWelcomeScreen;
            this.f144776i = function02;
            this.f144777j = interfaceC74590v;
            this.f144778k = enumC41023d;
            this.f144779l = function03;
            this.f144771d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            int helpersHashCode = this.f144772e.getHelpersHashCode();
            this.f144772e.mo15579m();
            ConstraintLayoutScope constraintLayoutScope = this.f144772e;
            interfaceC3048a.mo12271u(-1691180317);
            ConstraintLayoutScope.C3648a c3648aM15582q = constraintLayoutScope.m15582q();
            C3662g c3662gM15583a = c3648aM15582q.m15583a();
            C3662g c3662gM15584b = c3648aM15582q.m15584b();
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048a.mo12271u(-193098290);
            boolean zMo12268t = interfaceC3048a.mo12268t(c3662gM15583a);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new n(c3662gM15583a);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15580o = constraintLayoutScope.m15580o(companion, c3662gM15584b, (Function1) objMo12199O);
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM15580o);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C37712w1.m112744E(this.f144775h, this.f144776i, this.f144777j, this.f144778k, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            Modifier modifierM7559C = C2043r1.m7559C(companion, 0.0f, this.f144774g, 1, null);
            interfaceC3048a.mo12271u(-193081355);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(c3662gM15584b);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new o(c3662gM15584b);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM15580o2 = constraintLayoutScope.m15580o(modifierM7559C, c3662gM15583a, (Function1) objMo12199O2);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048a, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048a.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048a, modifierM15580o2);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a2);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C37712w1.m112747H(this.f144775h, this.f144779l, this.f144777j, this.f144778k, interfaceC3048a, 0);
            interfaceC3048a.mo12244l();
            interfaceC3048a.mo12262r();
            if (this.f144772e.getHelpersHashCode() != helpersHashCode) {
                this.f144773f.invoke();
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:107:0x0178  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x01bd  */
    /* JADX WARN: Removed duplicated region for block: B:120:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:123:0x01d4  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01d9  */
    /* JADX WARN: Removed duplicated region for block: B:127:0x01de  */
    /* JADX WARN: Removed duplicated region for block: B:128:0x01e0  */
    /* JADX WARN: Removed duplicated region for block: B:131:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:134:0x0256  */
    /* JADX WARN: Removed duplicated region for block: B:138:0x0266  */
    /* JADX WARN: Removed duplicated region for block: B:140:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0048  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x007e  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00ed  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00ef  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0112  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0134  */
    /* renamed from: k */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m112856k(@org.jetbrains.annotations.NotNull final re.OneKeyUniversalOnboardingWelcomeScreen r18, kotlin.jvm.functions.Function0<kotlin.Unit> r19, kotlin.jvm.functions.Function0<kotlin.Unit> r20, kotlin.jvm.functions.Function0<kotlin.Unit> r21, kotlin.jvm.functions.Function0<kotlin.Unit> r22, kotlin.jvm.functions.Function0<kotlin.Unit> r23, kotlin.jvm.functions.Function0<kotlin.Unit> r24, androidx.compose.runtime.InterfaceC3048a r25, final int r26, final int r27) {
        /*
            Method dump skipped, instructions count: 628
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C37717z.m112856k(re.o70, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: l */
    public static final Unit m112857l() {
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m112858m() {
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m112859n(OneKeyUniversalOnboardingWelcomeScreen oneKeyUniversalOnboardingWelcomeScreen, Function0 function0, Function0 function02, Function0 function03, Function0 function04, Function0 function05, Function0 function06, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m112856k(oneKeyUniversalOnboardingWelcomeScreen, function0, function02, function03, function04, function05, function06, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m112860o() {
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m112861p() {
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m112862q() {
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m112863r() {
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m112864s(@NotNull final OneKeyUniversalOnboardingWelcomeScreen data, @NotNull final Function0<Unit> onDismissIconClicked, @NotNull final InterfaceC74590v tracking, @NotNull final Function0<Unit> onLearnMoreLinkCLicked, @NotNull final Function0<Unit> onPrimaryButtonClicked, @NotNull final Function0<Unit> onTermsAndConditionsCLicked, @NotNull final Function0<Unit> onPrivacyStatementCLicked, @NotNull final C37667h1 operationService, @NotNull final Function0<Unit> onMutationError, @NotNull final InterfaceC53449i1<Boolean> buttonEnabledState, @NotNull final EnumC41023d layoutType, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        int i17;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onDismissIconClicked, "onDismissIconClicked");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(onLearnMoreLinkCLicked, "onLearnMoreLinkCLicked");
        Intrinsics.checkNotNullParameter(onPrimaryButtonClicked, "onPrimaryButtonClicked");
        Intrinsics.checkNotNullParameter(onTermsAndConditionsCLicked, "onTermsAndConditionsCLicked");
        Intrinsics.checkNotNullParameter(onPrivacyStatementCLicked, "onPrivacyStatementCLicked");
        Intrinsics.checkNotNullParameter(operationService, "operationService");
        Intrinsics.checkNotNullParameter(onMutationError, "onMutationError");
        Intrinsics.checkNotNullParameter(buttonEnabledState, "buttonEnabledState");
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(20068546);
        if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onDismissIconClicked) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onLearnMoreLinkCLicked) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onPrimaryButtonClicked) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onTermsAndConditionsCLicked) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onPrivacyStatementCLicked) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(operationService) ? 8388608 : 4194304;
        }
        if ((100663296 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onMutationError) ? 67108864 : 33554432;
        }
        if ((805306368 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(buttonEnabledState) ? 536870912 : 268435456;
        }
        if ((i15 & 6) == 0) {
            i17 = i15 | (interfaceC3048aMo12172C.mo12268t(layoutType) ? 4 : 2);
        } else {
            i17 = i15;
        }
        if ((i16 & 306783379) == 306783378 && (i17 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(20068546, i16, i17, "com.eg.shareduicomponents.rowonboarding.WelcomeScreenLandscapeVersion (OneKeyUniversalOnboardingComponent.kt:147)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            int i18 = i17;
            Modifier modifierM7571f = C2043r1.m7571f(companion, 0.0f, 1, null);
            C2008g c2008g = C2008g.f10113a;
            C2008g.e eVarM7426g = c2008g.m7426g();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(eVarM7426g, companion2.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7571f);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            Modifier modifierM7538e = InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null);
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7427h(), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7538e);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C37712w1.m112744E(data, onDismissIconClicked, tracking, layoutType, interfaceC3048aMo12172C, (i16 & 1022) | ((i18 << 9) & 7168));
            interfaceC3048aMo12172C.mo12244l();
            Modifier modifierM7559C = C2043r1.m7559C(c2038p1.mo7513c(C1998d1.m7350m(InterfaceC2035o1.m7538e(c2038p1, companion, 1.0f, false, 2, null), C18518c.f60317a.m48152F5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 2, null), companion2.m12806i()), 0.0f, C42759h.m134762p(600), 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7427h(), companion2.m12804g(), interfaceC3048aMo12172C, 48);
            int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7559C);
            Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a3);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            interfaceC3048aMo12172C.mo12197N(-270267587);
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion4 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion4.m12453a()) {
                objMo12199O = new C3673l0();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12221Z();
            C3673l0 c3673l0 = (C3673l0) objMo12199O;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion4.m12453a()) {
                objMo12199O2 = new ConstraintLayoutScope();
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12221Z();
            ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O2;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion4.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12221Z();
            Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O3, c3673l0, interfaceC3048aMo12172C, 4544);
            C3297c0.m13978a(C77028m.m241498f(companion, false, new d(c3673l0), 1, null), C76975c.m241305b(interfaceC3048aMo12172C, -819894182, true, new e(constraintLayoutScope, 0, pairM15574j.m122968b(), data, onLearnMoreLinkCLicked, tracking, layoutType, onPrimaryButtonClicked, onTermsAndConditionsCLicked, onPrivacyStatementCLicked, operationService, onMutationError, buttonEnabledState)), pairM15574j.m122967a(), interfaceC3048aMo12172C, 48, 0);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12221Z();
            interfaceC3048a2.mo12244l();
            interfaceC3048a2.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jo2.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C37717z.m112865t(data, onDismissIconClicked, tracking, onLearnMoreLinkCLicked, onPrimaryButtonClicked, onTermsAndConditionsCLicked, onPrivacyStatementCLicked, operationService, onMutationError, buttonEnabledState, layoutType, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final Unit m112865t(OneKeyUniversalOnboardingWelcomeScreen oneKeyUniversalOnboardingWelcomeScreen, Function0 function0, InterfaceC74590v interfaceC74590v, Function0 function02, Function0 function03, Function0 function04, Function0 function05, C37667h1 c37667h1, Function0 function06, InterfaceC53449i1 interfaceC53449i1, EnumC41023d enumC41023d, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m112864s(oneKeyUniversalOnboardingWelcomeScreen, function0, interfaceC74590v, function02, function03, function04, function05, c37667h1, function06, interfaceC53449i1, enumC41023d, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15));
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final void m112866u(final OneKeyUniversalOnboardingWelcomeScreen oneKeyUniversalOnboardingWelcomeScreen, final Function0<Unit> function0, final InterfaceC74590v interfaceC74590v, final Function0<Unit> function02, final Function0<Unit> function03, final Function0<Unit> function04, final Function0<Unit> function05, final C37667h1 c37667h1, final Function0<Unit> function06, final InterfaceC53449i1<Boolean> interfaceC53449i1, final EnumC41023d enumC41023d, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        int i17;
        C3673l0 c3673l0;
        Object obj;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2080373359);
        if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(oneKeyUniversalOnboardingWelcomeScreen) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function02) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function03) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function04) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function05) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(c37667h1) ? 8388608 : 4194304;
        }
        if ((100663296 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(function06) ? 67108864 : 33554432;
        }
        if ((805306368 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i1) ? 536870912 : 268435456;
        }
        if ((i15 & 6) == 0) {
            i17 = i15 | (interfaceC3048aMo12172C.mo12268t(enumC41023d) ? 4 : 2);
        } else {
            i17 = i15;
        }
        if ((i16 & 306783379) == 306783378 && (i17 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2080373359, i16, i17, "com.eg.shareduicomponents.rowonboarding.WelcomeScreenPhoneVersion (OneKeyUniversalOnboardingComponent.kt:315)");
            }
            ScrollState scrollStateM6664c = ScrollKt.m6664c(0, interfaceC3048aMo12172C, 0, 1);
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(708871843);
            boolean zMo12268t = interfaceC3048aMo12172C.mo12268t(scrollStateM6664c);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new h(scrollStateM6664c, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            interfaceC3048aMo12172C.mo12197N(-270267587);
            Modifier.Companion companion = Modifier.INSTANCE;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = new C3673l0();
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12221Z();
            C3673l0 c3673l02 = (C3673l0) objMo12199O2;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion2.m12453a()) {
                objMo12199O3 = new ConstraintLayoutScope();
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12221Z();
            ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O3;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O4 == companion2.m12453a()) {
                c3673l0 = c3673l02;
                obj = null;
                objMo12199O4 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            } else {
                c3673l0 = c3673l02;
                obj = null;
            }
            interfaceC3048aMo12172C.mo12221Z();
            C3673l0 c3673l03 = c3673l0;
            Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O4, c3673l03, interfaceC3048aMo12172C, 4544);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            C3297c0.m13978a(C77028m.m241498f(companion, false, new f(c3673l03), 1, obj), C76975c.m241305b(interfaceC3048aMo12172C, -819894182, true, new g(constraintLayoutScope, 0, pairM15574j.m122968b(), scrollStateM6664c, oneKeyUniversalOnboardingWelcomeScreen, function0, interfaceC74590v, enumC41023d, function02, function03, function04, function05, c37667h1, function06, interfaceC53449i1)), pairM15574j.m122967a(), interfaceC3048aMo12172C, 48, 0);
            interfaceC3048aMo12172C.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jo2.x
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj2, Object obj3) {
                    return C37717z.m112867v(oneKeyUniversalOnboardingWelcomeScreen, function0, interfaceC74590v, function02, function03, function04, function05, c37667h1, function06, interfaceC53449i1, enumC41023d, i14, i15, (InterfaceC3048a) obj2, ((Integer) obj3).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m112867v(OneKeyUniversalOnboardingWelcomeScreen oneKeyUniversalOnboardingWelcomeScreen, Function0 function0, InterfaceC74590v interfaceC74590v, Function0 function02, Function0 function03, Function0 function04, Function0 function05, C37667h1 c37667h1, Function0 function06, InterfaceC53449i1 interfaceC53449i1, EnumC41023d enumC41023d, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m112866u(oneKeyUniversalOnboardingWelcomeScreen, function0, interfaceC74590v, function02, function03, function04, function05, c37667h1, function06, interfaceC53449i1, enumC41023d, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final void m112868w(@NotNull final OneKeyUniversalOnboardingWelcomeScreen data, @NotNull final Function0<Unit> onDismissIconClicked, @NotNull final InterfaceC74590v tracking, @NotNull final Function0<Unit> onLearnMoreLinkCLicked, @NotNull final Function0<Unit> onPrimaryButtonClicked, @NotNull final Function0<Unit> onTermsAndConditionsCLicked, @NotNull final Function0<Unit> onPrivacyStatementCLicked, @NotNull final C37667h1 operationService, @NotNull final Function0<Unit> onMutationError, @NotNull final InterfaceC53449i1<Boolean> buttonEnabledState, @NotNull final EnumC41023d layoutType, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        int i17;
        InterfaceC3048a interfaceC3048a2;
        Intrinsics.checkNotNullParameter(data, "data");
        Intrinsics.checkNotNullParameter(onDismissIconClicked, "onDismissIconClicked");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(onLearnMoreLinkCLicked, "onLearnMoreLinkCLicked");
        Intrinsics.checkNotNullParameter(onPrimaryButtonClicked, "onPrimaryButtonClicked");
        Intrinsics.checkNotNullParameter(onTermsAndConditionsCLicked, "onTermsAndConditionsCLicked");
        Intrinsics.checkNotNullParameter(onPrivacyStatementCLicked, "onPrivacyStatementCLicked");
        Intrinsics.checkNotNullParameter(operationService, "operationService");
        Intrinsics.checkNotNullParameter(onMutationError, "onMutationError");
        Intrinsics.checkNotNullParameter(buttonEnabledState, "buttonEnabledState");
        Intrinsics.checkNotNullParameter(layoutType, "layoutType");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(279285559);
        if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(data) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onDismissIconClicked) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(tracking) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onLearnMoreLinkCLicked) ? 2048 : 1024;
        }
        if ((i14 & 24576) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onPrimaryButtonClicked) ? Http2.INITIAL_MAX_FRAME_SIZE : Segment.SIZE;
        }
        if ((196608 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onTermsAndConditionsCLicked) ? 131072 : 65536;
        }
        if ((1572864 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onPrivacyStatementCLicked) ? Constants.DEFAULT_MAX_CACHE_SIZE : 524288;
        }
        if ((12582912 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(operationService) ? 8388608 : 4194304;
        }
        if ((100663296 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onMutationError) ? 67108864 : 33554432;
        }
        if ((805306368 & i14) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(buttonEnabledState) ? 536870912 : 268435456;
        }
        if ((i15 & 6) == 0) {
            i17 = i15 | (interfaceC3048aMo12172C.mo12268t(layoutType) ? 4 : 2);
        } else {
            i17 = i15;
        }
        if ((i16 & 306783379) == 306783378 && (i17 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(279285559, i16, i17, "com.eg.shareduicomponents.rowonboarding.WelcomeScreenTabletVersion (OneKeyUniversalOnboardingComponent.kt:227)");
            }
            Modifier modifierM7352o = C1998d1.m7352o(Modifier.INSTANCE, 0.0f, 0.0f, 0.0f, C18518c.f60317a.m48152F5(interfaceC3048aMo12172C, C18518c.f60318b), 7, null);
            interfaceC3048aMo12172C.mo12197N(-270267587);
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C3673l0();
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12221Z();
            C3673l0 c3673l0 = (C3673l0) objMo12199O;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new ConstraintLayoutScope();
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12221Z();
            ConstraintLayoutScope constraintLayoutScope = (ConstraintLayoutScope) objMo12199O2;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12221Z();
            Pair<InterfaceC3321k0, Function0<Unit>> pairM15574j = ConstraintLayoutKt.m15574j(257, constraintLayoutScope, (InterfaceC53449i1) objMo12199O3, c3673l0, interfaceC3048aMo12172C, 4544);
            C3297c0.m13978a(C77028m.m241498f(modifierM7352o, false, new k(c3673l0), 1, null), C76975c.m241305b(interfaceC3048aMo12172C, -819894182, true, new l(constraintLayoutScope, 0, pairM15574j.m122968b(), data, onDismissIconClicked, tracking, layoutType, onLearnMoreLinkCLicked, onPrimaryButtonClicked, onTermsAndConditionsCLicked, onPrivacyStatementCLicked, operationService, onMutationError, buttonEnabledState)), pairM15574j.m122967a(), interfaceC3048aMo12172C, 48, 0);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            interfaceC3048a2.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: jo2.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C37717z.m112869x(data, onDismissIconClicked, tracking, onLearnMoreLinkCLicked, onPrimaryButtonClicked, onTermsAndConditionsCLicked, onPrivacyStatementCLicked, operationService, onMutationError, buttonEnabledState, layoutType, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: x */
    public static final Unit m112869x(OneKeyUniversalOnboardingWelcomeScreen oneKeyUniversalOnboardingWelcomeScreen, Function0 function0, InterfaceC74590v interfaceC74590v, Function0 function02, Function0 function03, Function0 function04, Function0 function05, C37667h1 c37667h1, Function0 function06, InterfaceC53449i1 interfaceC53449i1, EnumC41023d enumC41023d, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m112868w(oneKeyUniversalOnboardingWelcomeScreen, function0, interfaceC74590v, function02, function03, function04, function05, c37667h1, function06, interfaceC53449i1, enumC41023d, interfaceC3048a, C53512x1.m167679a(i14 | 1), C53512x1.m167679a(i15));
        return Unit.f159932a;
    }
}
