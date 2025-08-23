package kotlin;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import java.util.List;
import java.util.UUID;
import ke.ClientSideAnalytics;
import kotlin.C33721b0;
import kotlin.C33725d0;
import kotlin.C33744n;
import kotlin.C33747p;
import kotlin.C33756y;
import kotlin.C38614f;
import kotlin.C53512x1;
import kotlin.C90440l;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KFunction;
import md0.TriviaStartRequestInput;
import md0.vr0;
import md0.xy4;
import n12.SweepstakesDashboardData;
import p338j7.C36207i;
import p353jl.SweepstakesDashboardQuery;
import p658v0.C76975c;
import p662v4.C77246a;
import p692w4.AbstractC78835a;
import p723x0.C81225c;
import p727x4.C81550a;
import p727x4.C81552c;
import rz2.C66892f0;
import t12.SweepstakesSignUpAnalytics;
import t12.SweepstakesSignUpData;
import tz2.InterfaceC74590v;
import vz2.AbstractC78634e;

/* compiled from: SweepstakesNavController.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a\u0098\u0001\u0010\u0010\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002<\u0010\t\u001a8\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00010\u00032'\u0010\u000b\u001a#\u0012\u0019\u0012\u0017\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\u00010\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000eH\u0007¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u000f\u0010\u0012\u001a\u00020\u000eH\u0003¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0014\u001a\u00020\u0001*\u00020\fH\u0002¢\u0006\u0004\b\u0014\u0010\u0015\u001a\u0013\u0010\u0016\u001a\u00020\u0001*\u00020\fH\u0002¢\u0006\u0004\b\u0016\u0010\u0015\u001a\u0013\u0010\u0017\u001a\u00020\u0001*\u00020\fH\u0002¢\u0006\u0004\b\u0017\u0010\u0015\u001a\u0013\u0010\u0018\u001a\u00020\u0001*\u00020\fH\u0002¢\u0006\u0004\b\u0018\u0010\u0015¨\u0006\u0019"}, m122960d2 = {"Lkotlin/Function0;", "", "onFinish", "Lkotlin/Function2;", "", "Lkotlin/ParameterName;", "name", "shareText", "completion", "onShare", "Lkotlin/Function1;", "onLogin", "Li7/b0;", "navController", "Ls12/p;", "viewModel", "h", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Li7/b0;Ls12/p;Landroidx/compose/runtime/a;II)V", "u", "(Landroidx/compose/runtime/a;I)Ls12/p;", "z", "(Li7/b0;)V", "y", "w", "x", "engagement_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: s12.l, reason: from Kotlin metadata and case insensitive filesystem */
/* loaded from: classes19.dex */
public final class C90440l {

    /* compiled from: SweepstakesNavController.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: s12.l$a */
    public static final class a implements Function3<C33744n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC67038p f268324d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f268325e;

        /* renamed from: f */
        public final /* synthetic */ Function0<Unit> f268326f;

        /* renamed from: g */
        public final /* synthetic */ C33721b0 f268327g;

        /* renamed from: h */
        public final /* synthetic */ Function2<String, Function0<Unit>, Unit> f268328h;

        /* renamed from: i */
        public final /* synthetic */ InterfaceC74590v f268329i;

        /* compiled from: SweepstakesNavController.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: s12.l$a$a, reason: collision with other inner class name */
        public /* synthetic */ class C90107a extends FunctionReferenceImpl implements Function0<Unit> {
            public C90107a(Object obj) {
                super(0, obj, C90440l.class, "navigateToTravelTriviaHowTo", "navigateToTravelTriviaHowTo(Landroidx/navigation/NavHostController;)V", 1);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                C90440l.m210158x((C33721b0) this.receiver);
            }
        }

        /* compiled from: SweepstakesNavController.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: s12.l$a$b */
        public /* synthetic */ class b extends FunctionReferenceImpl implements Function0<Unit> {
            public b(Object obj) {
                super(0, obj, InterfaceC67038p.class, "loadDashboard", "loadDashboard()V", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ((InterfaceC67038p) this.receiver).mo210177j3();
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC67038p interfaceC67038p, Function0<Unit> function0, Function0<Unit> function02, C33721b0 c33721b0, Function2<? super String, ? super Function0<Unit>, Unit> function2, InterfaceC74590v interfaceC74590v) {
            this.f268324d = interfaceC67038p;
            this.f268325e = function0;
            this.f268326f = function02;
            this.f268327g = c33721b0;
            this.f268328h = function2;
            this.f268329i = interfaceC74590v;
        }

        /* renamed from: a */
        public final void m210161a(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1656217398, i14, -1, "com.eg.shareduicomponents.engagement.sweepstakes.navigation.SweepstakesNavController.<anonymous>.<anonymous>.<anonymous> (SweepstakesNavController.kt:64)");
            }
            InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(this.f268324d.getState(), null, null, null, interfaceC3048a, 0, 7);
            Function0<Unit> function0 = this.f268325e;
            Function1 function1M210143i = C90440l.m210143i(this.f268328h, this.f268329i, this.f268324d, this.f268327g, "Dashboard");
            Function0<Unit> function02 = this.f268326f;
            C33721b0 c33721b0 = this.f268327g;
            interfaceC3048a.mo12271u(-2066783261);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(c33721b0);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new C90107a(c33721b0);
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            Function0 function03 = (Function0) ((KFunction) objMo12199O);
            InterfaceC67038p interfaceC67038p = this.f268324d;
            interfaceC3048a.mo12271u(-2066780911);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(interfaceC67038p);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new b(interfaceC67038p);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C67026d.m210133g(interfaceC53426d3M242495c, function0, function1M210143i, function02, function03, (Function0) ((KFunction) objMo12199O2), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
            m210161a(c33744n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SweepstakesNavController.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: s12.l$b */
    public static final class b implements Function3<C33744n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC67038p f268330d;

        /* renamed from: e */
        public final /* synthetic */ C33721b0 f268331e;

        /* compiled from: SweepstakesNavController.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: s12.l$b$a */
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<Unit> {
            public a(Object obj) {
                super(0, obj, C90440l.class, "popBackStackUpToDashboard", "popBackStackUpToDashboard(Landroidx/navigation/NavHostController;)V", 1);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                C90440l.m210160z((C33721b0) this.receiver);
            }
        }

        /* compiled from: SweepstakesNavController.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: s12.l$b$b, reason: collision with other inner class name */
        public /* synthetic */ class C90108b extends FunctionReferenceImpl implements Function0<Unit> {
            public C90108b(Object obj) {
                super(0, obj, InterfaceC67038p.class, "loadDashboard", "loadDashboard()V", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ((InterfaceC67038p) this.receiver).mo210177j3();
            }
        }

        public b(InterfaceC67038p interfaceC67038p, C33721b0 c33721b0) {
            this.f268330d = interfaceC67038p;
            this.f268331e = c33721b0;
        }

        /* renamed from: h */
        public static final Unit m210163h(InterfaceC67038p interfaceC67038p, C33721b0 c33721b0) {
            interfaceC67038p.mo210178z1();
            C90440l.m210159y(c33721b0);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m210164g(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(1592042483, i14, -1, "com.eg.shareduicomponents.engagement.sweepstakes.navigation.SweepstakesNavController.<anonymous>.<anonymous>.<anonymous> (SweepstakesNavController.kt:74)");
            }
            TriviaStartRequestInput triviaStartRequestInputMo210173N1 = this.f268330d.getTriviaStartRequestInput();
            interfaceC3048a.mo12271u(-2066771976);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f268330d) | interfaceC3048a.mo12203Q(this.f268331e);
            final InterfaceC67038p interfaceC67038p = this.f268330d;
            final C33721b0 c33721b0 = this.f268331e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: s12.m
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C90440l.b.m210163h(interfaceC67038p, c33721b0);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048a.mo12262r();
            C33721b0 c33721b02 = this.f268331e;
            interfaceC3048a.mo12271u(-2066767103);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(c33721b02);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new a(c33721b02);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            Function0 function02 = (Function0) ((KFunction) objMo12199O2);
            InterfaceC67038p interfaceC67038p2 = this.f268330d;
            interfaceC3048a.mo12271u(-2066764815);
            boolean zMo12203Q3 = interfaceC3048a.mo12203Q(interfaceC67038p2);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new C90108b(interfaceC67038p2);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            C67046x.m210197d(triviaStartRequestInputMo210173N1, function0, function02, (Function0) ((KFunction) objMo12199O3), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
            m210164g(c33744n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SweepstakesNavController.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: s12.l$c */
    public static final class c implements Function3<C33744n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC67038p f268332d;

        /* renamed from: e */
        public final /* synthetic */ C33721b0 f268333e;

        /* compiled from: SweepstakesNavController.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: s12.l$c$a */
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<Unit> {
            public a(Object obj) {
                super(0, obj, C90440l.class, "popBackStackUpToDashboard", "popBackStackUpToDashboard(Landroidx/navigation/NavHostController;)V", 1);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                C90440l.m210160z((C33721b0) this.receiver);
            }
        }

        /* compiled from: SweepstakesNavController.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: s12.l$c$b */
        public /* synthetic */ class b extends FunctionReferenceImpl implements Function0<Unit> {
            public b(Object obj) {
                super(0, obj, InterfaceC67038p.class, "startTrivia", "startTrivia()V", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ((InterfaceC67038p) this.receiver).mo210178z1();
            }
        }

        public c(InterfaceC67038p interfaceC67038p, C33721b0 c33721b0) {
            this.f268332d = interfaceC67038p;
            this.f268333e = c33721b0;
        }

        /* renamed from: h */
        public static final Unit m210166h(InterfaceC67038p interfaceC67038p, C33721b0 c33721b0, List answers) {
            Intrinsics.checkNotNullParameter(answers, "answers");
            interfaceC67038p.mo210174T(answers);
            interfaceC67038p.mo210171A2();
            C90440l.m210157w(c33721b0);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m210167g(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2044541934, i14, -1, "com.eg.shareduicomponents.engagement.sweepstakes.navigation.SweepstakesNavController.<anonymous>.<anonymous>.<anonymous> (SweepstakesNavController.kt:85)");
            }
            InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(this.f268332d.mo210172B1(), null, null, null, interfaceC3048a, 0, 7);
            interfaceC3048a.mo12271u(-2066755555);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f268332d) | interfaceC3048a.mo12203Q(this.f268333e);
            final InterfaceC67038p interfaceC67038p = this.f268332d;
            final C33721b0 c33721b0 = this.f268333e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: s12.n
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C90440l.c.m210166h(interfaceC67038p, c33721b0, (List) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function1 function1 = (Function1) objMo12199O;
            interfaceC3048a.mo12262r();
            C33721b0 c33721b02 = this.f268333e;
            interfaceC3048a.mo12271u(-2066748543);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(c33721b02);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new a(c33721b02);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            Function0 function0 = (Function0) ((KFunction) objMo12199O2);
            InterfaceC67038p interfaceC67038p2 = this.f268332d;
            interfaceC3048a.mo12271u(-2066746065);
            boolean zMo12203Q3 = interfaceC3048a.mo12203Q(interfaceC67038p2);
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12203Q3 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new b(interfaceC67038p2);
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            C67024b0.m210121d(interfaceC53426d3M242495c, function1, function0, (Function0) ((KFunction) objMo12199O3), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
            m210167g(c33744n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SweepstakesNavController.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: s12.l$d */
    public static final class d implements Function3<C33744n, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC67038p f268334d;

        /* renamed from: e */
        public final /* synthetic */ C33721b0 f268335e;

        /* compiled from: SweepstakesNavController.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: s12.l$d$a */
        public /* synthetic */ class a extends FunctionReferenceImpl implements Function0<Unit> {
            public a(Object obj) {
                super(0, obj, InterfaceC67038p.class, "submitTrivia", "submitTrivia()V", 0);
            }

            @Override // kotlin.jvm.functions.Function0
            public /* bridge */ /* synthetic */ Unit invoke() {
                invoke2();
                return Unit.f159932a;
            }

            /* renamed from: invoke, reason: avoid collision after fix types in other method */
            public final void invoke2() {
                ((InterfaceC67038p) this.receiver).mo210171A2();
            }
        }

        public d(InterfaceC67038p interfaceC67038p, C33721b0 c33721b0) {
            this.f268334d = interfaceC67038p;
            this.f268335e = c33721b0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m210169h(InterfaceC67038p interfaceC67038p, C33721b0 c33721b0) {
            interfaceC67038p.mo210177j3();
            C90440l.m210160z(c33721b0);
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m210170g(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1386159055, i14, -1, "com.eg.shareduicomponents.engagement.sweepstakes.navigation.SweepstakesNavController.<anonymous>.<anonymous>.<anonymous> (SweepstakesNavController.kt:97)");
            }
            InterfaceC53426d3 interfaceC53426d3M242495c = C77246a.m242495c(this.f268334d.mo210176g3(), null, null, null, interfaceC3048a, 0, 7);
            interfaceC3048a.mo12271u(-2066737192);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f268334d) | interfaceC3048a.mo12203Q(this.f268335e);
            final InterfaceC67038p interfaceC67038p = this.f268334d;
            final C33721b0 c33721b0 = this.f268335e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: s12.o
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C90440l.d.m210169h(interfaceC67038p, c33721b0);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048a.mo12262r();
            InterfaceC67038p interfaceC67038p2 = this.f268334d;
            interfaceC3048a.mo12271u(-2066731792);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(interfaceC67038p2);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new a(interfaceC67038p2);
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C67042t.m210192b(interfaceC53426d3M242495c, function0, (Function0) ((KFunction) objMo12199O2), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
            m210170g(c33744n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:110:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0171  */
    /* JADX WARN: Removed duplicated region for block: B:114:0x0177  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x018e  */
    /* JADX WARN: Removed duplicated region for block: B:121:0x0199  */
    /* JADX WARN: Removed duplicated region for block: B:124:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a2  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00fb  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x011d  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x011f  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x0149  */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m210142h(@org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r17, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super java.lang.String, ? super kotlin.jvm.functions.Function0<kotlin.Unit>, kotlin.Unit> r18, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super kotlin.jvm.functions.Function0<kotlin.Unit>, kotlin.Unit> r19, kotlin.C33721b0 r20, kotlin.InterfaceC67038p r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 476
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.C90440l.m210142h(kotlin.jvm.functions.Function0, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, i7.b0, s12.p, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Function1<String, Unit> m210143i(final Function2<? super String, ? super Function0<Unit>, Unit> function2, final InterfaceC74590v interfaceC74590v, final InterfaceC67038p interfaceC67038p, final C33721b0 c33721b0, final String str) {
        return new Function1() { // from class: s12.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C90440l.m210144j(function2, interfaceC74590v, str, interfaceC67038p, c33721b0, (String) obj);
            }
        };
    }

    /* renamed from: j */
    public static final Unit m210144j(Function2 function2, final InterfaceC74590v interfaceC74590v, final String str, final InterfaceC67038p interfaceC67038p, final C33721b0 c33721b0, String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function2.invoke(it, new Function0() { // from class: s12.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C90440l.m210145k(interfaceC74590v, str, interfaceC67038p, c33721b0);
            }
        });
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m210145k(InterfaceC74590v interfaceC74590v, String str, InterfaceC67038p interfaceC67038p, C33721b0 c33721b0) {
        InterfaceC74590v.a.m234672f(interfaceC74590v, "APP.GRW.TravelTrivia." + str + ".Share.Success", "APPTRAVELTRIVIASHARELINK", vr0.f205000g.getRawValue(), null, 8, null);
        interfaceC67038p.mo210175U0(xy4.f206435h);
        if (Intrinsics.m123810e(str, "Trivia.Finish")) {
            m210160z(c33721b0);
        }
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m210146l(Function1 function1, final InterfaceC67038p interfaceC67038p, final InterfaceC74590v interfaceC74590v) {
        function1.invoke(new Function0() { // from class: s12.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C90440l.m210147m(interfaceC67038p, interfaceC74590v);
            }
        });
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m210147m(InterfaceC67038p interfaceC67038p, InterfaceC74590v interfaceC74590v) {
        SweepstakesSignUpData signUpScreen;
        SweepstakesSignUpAnalytics analytics;
        ClientSideAnalytics loginAnalytics;
        SweepstakesDashboardData sweepstakesDashboardDataMo240752a = interfaceC67038p.getState().getValue().mo240752a();
        if (sweepstakesDashboardDataMo240752a != null && (signUpScreen = sweepstakesDashboardDataMo240752a.getSignUpScreen()) != null && (analytics = signUpScreen.getAnalytics()) != null && (loginAnalytics = analytics.getLoginAnalytics()) != null) {
            C38614f.m115481a(loginAnalytics, interfaceC74590v);
        }
        interfaceC67038p.mo210175U0(xy4.f206434g);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m210148n(InterfaceC67038p interfaceC67038p, Function0 function0, Function0 function02, C33721b0 c33721b0, Function2 function2, InterfaceC74590v interfaceC74590v, C33756y NavHost) {
        Intrinsics.checkNotNullParameter(NavHost, "$this$NavHost");
        C36207i.m108290b(NavHost, "SWEEPSTAKES_DASHBOARD", null, null, C76975c.m241306c(-1656217398, true, new a(interfaceC67038p, function0, function02, c33721b0, function2, interfaceC74590v)), 6, null);
        C36207i.m108290b(NavHost, "TRAVEL_TRIVIA_HOW_TO", null, null, C76975c.m241306c(1592042483, true, new b(interfaceC67038p, c33721b0)), 6, null);
        C36207i.m108290b(NavHost, "TRAVEL_TRIVIA_START", null, null, C76975c.m241306c(-2044541934, true, new c(interfaceC67038p, c33721b0)), 6, null);
        C36207i.m108290b(NavHost, "TRAVEL_TRIVIA_COMPLETION", null, null, C76975c.m241306c(-1386159055, true, new d(interfaceC67038p, c33721b0)), 6, null);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m210149o(Function0 function0, Function2 function2, Function1 function1, C33721b0 c33721b0, InterfaceC67038p interfaceC67038p, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m210142h(function0, function2, function1, c33721b0, interfaceC67038p, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final InterfaceC67038p m210155u(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-368114762);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-368114762, i14, -1, "com.eg.shareduicomponents.engagement.sweepstakes.navigation.createSweepstakesViewModel (SweepstakesNavController.kt:110)");
        }
        C67039q c67039q = new C67039q(C66892f0.m209699x(new SweepstakesDashboardQuery(C66892f0.m209675E(interfaceC3048a, 0)), AbstractC78634e.b.f322201b, false, false, interfaceC3048a, (AbstractC78634e.b.f322202c << 3) | 384, 8), C66892f0.m209693r(interfaceC3048a, 0), C66892f0.m209693r(interfaceC3048a, 0), C66892f0.m209693r(interfaceC3048a, 0), C66892f0.m209675E(interfaceC3048a, 0));
        Object[] objArr = new Object[0];
        interfaceC3048a.mo12271u(873793565);
        Object objMo12199O = interfaceC3048a.mo12199O();
        if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
            objMo12199O = new Function0() { // from class: s12.h
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return C90440l.m210156v();
                }
            };
            interfaceC3048a.mo12187I(objMo12199O);
        }
        interfaceC3048a.mo12262r();
        Object objM256795d = C81225c.m256795d(objArr, null, null, (Function0) objMo12199O, interfaceC3048a, 3072, 6);
        Intrinsics.checkNotNullExpressionValue(objM256795d, "rememberSaveable(...)");
        String str = (String) objM256795d;
        interfaceC3048a.mo12197N(1729797275);
        InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048a, 6);
        if (interfaceC4101i1M258235a == null) {
            throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
        }
        AbstractC4086d1 abstractC4086d1M258242e = C81552c.m258242e(Reflection.m123839c(C67040r.class), interfaceC4101i1M258235a, str, c67039q, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, 0, 0);
        interfaceC3048a.mo12221Z();
        C67040r c67040r = (C67040r) abstractC4086d1M258242e;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return c67040r;
    }

    /* renamed from: v */
    public static final String m210156v() {
        return UUID.randomUUID().toString();
    }

    /* renamed from: w */
    public static final void m210157w(C33721b0 c33721b0) {
        C33747p.m100233b0(c33721b0, "TRAVEL_TRIVIA_COMPLETION", C33725d0.a.m100071j(new C33725d0.a(), "SWEEPSTAKES_DASHBOARD", false, false, 4, null).m100072a(), null, 4, null);
    }

    /* renamed from: x */
    public static final void m210158x(C33721b0 c33721b0) {
        C33747p.m100233b0(c33721b0, "TRAVEL_TRIVIA_HOW_TO", C33725d0.a.m100071j(new C33725d0.a(), "SWEEPSTAKES_DASHBOARD", false, false, 4, null).m100072a(), null, 4, null);
    }

    /* renamed from: y */
    public static final void m210159y(C33721b0 c33721b0) {
        C33747p.m100233b0(c33721b0, "TRAVEL_TRIVIA_START", C33725d0.a.m100071j(new C33725d0.a(), "SWEEPSTAKES_DASHBOARD", false, false, 4, null).m100072a(), null, 4, null);
    }

    /* renamed from: z */
    public static final void m210160z(C33721b0 c33721b0) {
        C33747p.m100242j0(c33721b0, "SWEEPSTAKES_DASHBOARD", false, false, 4, null);
    }
}
