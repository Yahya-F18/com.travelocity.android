package lz2;

import android.content.res.Configuration;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3082j;
import androidx.compose.p019ui.layout.C3343t0;
import androidx.compose.p019ui.layout.C3350x;
import androidx.compose.p019ui.layout.InterfaceC3348w;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4139u;
import androidx.view.InterfaceC4149x;
import ju3.C38171b;
import kotlin.C53423d0;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53418c0;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import lz2.C45704f;
import org.jetbrains.annotations.NotNull;
import p165d1.C21061g;
import p226f1.InterfaceC26241c;
import p396l2.C42759h;
import p396l2.C42769r;
import p396l2.InterfaceC42755d;
import p501p1.C59262e1;

/* compiled from: PerformanceUtils.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a'\u0010\u0005\u001a\u00020\u0000*\u00020\u00002\u0012\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\r\u001a\u00020\f2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\r\u0010\u000e\u001a?\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\u0006\u0010\u0014\u001a\u00020\u000f2\u0006\u0010\u0015\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001f\u0010\u001b\u001a\u00020\u000f2\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001a\u001a\u00020\u000fH\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a%\u0010!\u001a\u00020\u00032\u0006\u0010\u001e\u001a\u00020\u001d2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030\u001fH\u0001¢\u0006\u0004\b!\u0010\"¨\u0006#"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "Lkotlin/Function1;", "Landroidx/compose/ui/layout/w;", "", "callback", "k", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;)Landroidx/compose/ui/Modifier;", "Landroid/content/res/Configuration;", "deviceConfiguration", "Ll2/d;", "localDensity", "coordinates", "", "h", "(Landroid/content/res/Configuration;Ll2/d;Landroidx/compose/ui/layout/w;)I", "", "x", "y", "compHeight", "compWidth", "screenHeight", "screenWidth", "i", "(FFFFFF)I", "Ll2/h;", "dp", "density", "j", "(FF)F", "Landroidx/lifecycle/x;", "lifecycleOwner", "Lkotlin/Function0;", "onResume", "d", "(Landroidx/lifecycle/x;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "shared-ui-core_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: lz2.f */
/* loaded from: classes2.dex */
public final class C45704f {

    /* compiled from: Effects.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"lz2/f$a", "Ln0/c0;", "", "dispose", "()V", "runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: lz2.f$a */
    public static final class a implements InterfaceC53418c0 {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC4149x f183531a;

        /* renamed from: b */
        public final /* synthetic */ InterfaceC4139u f183532b;

        public a(InterfaceC4149x interfaceC4149x, InterfaceC4139u interfaceC4139u) {
            this.f183531a = interfaceC4149x;
            this.f183532b = interfaceC4139u;
        }

        @Override // kotlin.InterfaceC53418c0
        public void dispose() {
            this.f183531a.getLifecycle().mo18746d(this.f183532b);
        }
    }

    /* compiled from: PerformanceUtils.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lz2.f$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f183533a;

        static {
            int[] iArr = new int[AbstractC4126q.a.values().length];
            try {
                iArr[AbstractC4126q.a.ON_RESUME.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f183533a = iArr;
        }
    }

    /* compiled from: PerformanceUtils.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: lz2.f$c */
    public static final class c implements Function3<Modifier, InterfaceC3048a, Integer, Modifier> {

        /* renamed from: d */
        public final /* synthetic */ Function1<InterfaceC3348w, Unit> f183534d;

        /* JADX WARN: Multi-variable type inference failed */
        public c(Function1<? super InterfaceC3348w, Unit> function1) {
            this.f183534d = function1;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: i */
        public static final Unit m143987i(C59262e1 c59262e1, InterfaceC3348w coordinates) {
            Intrinsics.checkNotNullParameter(coordinates, "coordinates");
            c59262e1.m185256b(coordinates);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: k */
        public static final Unit m143988k(C59262e1 c59262e1, Function1 function1, InterfaceC26241c drawWithContent) {
            Intrinsics.checkNotNullParameter(drawWithContent, "$this$drawWithContent");
            drawWithContent.mo77875z0();
            InterfaceC3348w interfaceC3348w = (InterfaceC3348w) c59262e1.m185255a();
            if (interfaceC3348w != null) {
                function1.invoke(interfaceC3348w);
            }
            return Unit.f159932a;
        }

        /* renamed from: h */
        public final Modifier m143989h(Modifier composed, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(composed, "$this$composed");
            interfaceC3048a.mo12271u(1440783289);
            if (C3049b.m12463J()) {
                C3049b.m12472S(1440783289, i14, -1, "com.eg.shareduicore.analytics.performance.onDrawContent.<anonymous> (PerformanceUtils.kt:29)");
            }
            interfaceC3048a.mo12271u(745217566);
            Object objMo12199O = interfaceC3048a.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = new C59262e1();
                interfaceC3048a.mo12187I(objMo12199O);
            }
            final C59262e1 c59262e1 = (C59262e1) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(745220103);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(c59262e1);
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: lz2.g
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C45704f.c.m143987i(c59262e1, (InterfaceC3348w) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM14150a = C3343t0.m14150a(composed, (Function1) objMo12199O2);
            interfaceC3048a.mo12271u(745223484);
            boolean zMo12203Q2 = interfaceC3048a.mo12203Q(c59262e1) | interfaceC3048a.mo12268t(this.f183534d);
            final Function1<InterfaceC3348w, Unit> function1 = this.f183534d;
            Object objMo12199O3 = interfaceC3048a.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: lz2.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C45704f.c.m143988k(c59262e1, function1, (InterfaceC26241c) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O3);
            }
            interfaceC3048a.mo12262r();
            Modifier modifierM12849d = C3082j.m12849d(modifierM14150a, (Function1) objMo12199O3);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            interfaceC3048a.mo12262r();
            return modifierM12849d;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Modifier invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            return m143989h(modifier, interfaceC3048a, num.intValue());
        }
    }

    /* renamed from: d */
    public static final void m143977d(@NotNull final InterfaceC4149x lifecycleOwner, @NotNull final Function0<Unit> onResume, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(lifecycleOwner, "lifecycleOwner");
        Intrinsics.checkNotNullParameter(onResume, "onResume");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1676148843);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(lifecycleOwner) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onResume) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1676148843, i15, -1, "com.eg.shareduicore.analytics.performance.OnResumeListener (PerformanceUtils.kt:124)");
            }
            interfaceC3048aMo12172C.mo12271u(-606354070);
            boolean zMo12203Q = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(lifecycleOwner);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: lz2.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C45704f.m143978e(lifecycleOwner, onResume, (C53423d0) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167423c(lifecycleOwner, (Function1) objMo12199O, interfaceC3048aMo12172C, i15 & 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: lz2.d
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C45704f.m143980g(lifecycleOwner, onResume, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final InterfaceC53418c0 m143978e(InterfaceC4149x interfaceC4149x, final Function0 function0, C53423d0 DisposableEffect) {
        Intrinsics.checkNotNullParameter(DisposableEffect, "$this$DisposableEffect");
        InterfaceC4139u interfaceC4139u = new InterfaceC4139u() { // from class: lz2.e
            @Override // androidx.view.InterfaceC4139u
            public final void onStateChanged(InterfaceC4149x interfaceC4149x2, AbstractC4126q.a aVar) {
                C45704f.m143979f(function0, interfaceC4149x2, aVar);
            }
        };
        interfaceC4149x.getLifecycle().mo18743a(interfaceC4139u);
        return new a(interfaceC4149x, interfaceC4139u);
    }

    /* renamed from: f */
    public static final void m143979f(Function0 function0, InterfaceC4149x interfaceC4149x, AbstractC4126q.a event) {
        Intrinsics.checkNotNullParameter(interfaceC4149x, "<unused var>");
        Intrinsics.checkNotNullParameter(event, "event");
        if (b.f183533a[event.ordinal()] == 1) {
            function0.invoke();
        }
    }

    /* renamed from: g */
    public static final Unit m143980g(InterfaceC4149x interfaceC4149x, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m143977d(interfaceC4149x, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final int m143981h(@NotNull Configuration deviceConfiguration, @NotNull InterfaceC42755d localDensity, @NotNull InterfaceC3348w coordinates) {
        Intrinsics.checkNotNullParameter(deviceConfiguration, "deviceConfiguration");
        Intrinsics.checkNotNullParameter(localDensity, "localDensity");
        Intrinsics.checkNotNullParameter(coordinates, "coordinates");
        return C41123b.m123969g(m143982i(C21061g.m61896m(C3350x.m14162g(coordinates)), C21061g.m61897n(C3350x.m14162g(coordinates)), C42759h.m134762p(C42769r.m134845f(coordinates.mo14052b())), C42759h.m134762p(C42769r.m134846g(coordinates.mo14052b())), m143983j(C42759h.m134762p(deviceConfiguration.screenHeightDp), localDensity.getDensity()), m143983j(C42759h.m134762p(deviceConfiguration.screenWidthDp), localDensity.getDensity())), 0);
    }

    /* renamed from: i */
    public static final int m143982i(float f14, float f15, float f16, float f17, float f18, float f19) {
        return C38171b.m114355d((((C41123b.m123973k(f17 + f14, f19) - f14) * (C41123b.m123973k(f16 + f15, f18) - f15)) / (f19 * f18)) * 100);
    }

    /* renamed from: j */
    public static final float m143983j(float f14, float f15) {
        return f14 * f15;
    }

    @NotNull
    /* renamed from: k */
    public static final Modifier m143984k(@NotNull Modifier modifier, @NotNull Function1<? super InterfaceC3348w, Unit> callback) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        Intrinsics.checkNotNullParameter(callback, "callback");
        return C3093f.m12880c(modifier, null, new c(callback), 1, null);
    }
}
