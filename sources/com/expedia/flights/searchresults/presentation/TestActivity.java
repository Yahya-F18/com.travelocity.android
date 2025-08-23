package com.expedia.flights.searchresults.presentation;

import android.os.Bundle;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.utils.Constants;
import com.expedia.flights.searchresults.navigation.FlightSearchResultsNavigationKt;
import com.expedia.flights.searchresults.navigation.FlightsNavigation;
import com.expedia.flights.searchresults.presentation.TestActivity;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import hz2.C33416e;
import kotlin.AbstractC33737j0;
import kotlin.C33721b0;
import kotlin.C33744n;
import kotlin.C33756y;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p163d.C21021e;
import p338j7.C36207i;
import p338j7.C36208j;
import p338j7.C36209k;
import p658v0.C76975c;
import xb3.AbstractC82436f;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: TestActivity.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J#\u0010\b\u001a\u00020\u0006*\u00020\u00042\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u0002¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00020\u00062\b\u0010\u000b\u001a\u0004\u0018\u00010\nH\u0014¢\u0006\u0004\b\f\u0010\rR\"\u0010\u000f\u001a\u00020\u000e8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/flights/searchresults/presentation/TestActivity;", "Lcom/expedia/bookings/androidcommon/ui/AbstractAppCompatActivity;", "<init>", "()V", "Li7/y;", "Lkotlin/Function0;", "", "onNavAction", "flightSearchFormRoute", "(Li7/y;Lkotlin/jvm/functions/Function0;)V", "Landroid/os/Bundle;", "savedInstanceState", "onCreate", "(Landroid/os/Bundle;)V", "Li7/b0;", "navController", "Li7/b0;", "getNavController", "()Li7/b0;", "setNavController", "(Li7/b0;)V", "search-results_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class TestActivity extends Hilt_TestActivity {
    public static final int $stable = 8;
    public C33721b0 navController;

    /* compiled from: TestActivity.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.flights.searchresults.presentation.TestActivity$flightSearchFormRoute$2 */
    public static final class C151212 implements Function3<C33744n, InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ Function0<Unit> $onNavAction;

        public C151212(Function0<Unit> function0) {
            this.$onNavAction = function0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$2$lambda$1$lambda$0(Function0 function0) {
            function0.invoke();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(c33744n, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(C33744n it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(1640672160, i14, -1, "com.expedia.flights.searchresults.presentation.TestActivity.flightSearchFormRoute.<anonymous> (TestActivity.kt:70)");
            }
            Modifier modifierM7571f = C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null);
            InterfaceC3070c interfaceC3070cM12802e = InterfaceC3070c.INSTANCE.m12802e();
            final Function0<Unit> function0 = this.$onNavAction;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(interfaceC3070cM12802e, false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7571f);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.mo12169B()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.mo12169B() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Primary(EnumC82438h.f340253g), AbstractC82436f.d.f340245d, "Launch FSR Container", false, false, false, null, Constants.SWIPE_MIN_DISTANCE, null);
            interfaceC3048a.mo12271u(1003990877);
            boolean zMo12268t = interfaceC3048a.mo12268t(function0);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.flights.searchresults.presentation.p
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return TestActivity.C151212.invoke$lambda$2$lambda$1$lambda$0(function0);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, null, null, interfaceC3048a, 6, 12);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void flightSearchFormRoute(C33756y c33756y, Function0<Unit> function0) {
        C36207i.m108290b(c33756y, FlightsNavigation.FSF.INSTANCE.getRoute(), null, null, C76975c.m241306c(1640672160, true, new C151212(function0)), 6, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ void flightSearchFormRoute$default(TestActivity testActivity, C33756y c33756y, Function0 function0, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            function0 = new Function0() { // from class: com.expedia.flights.searchresults.presentation.o
                @Override // kotlin.jvm.functions.Function0
                public final Object invoke() {
                    return Unit.f159932a;
                }
            };
        }
        testActivity.flightSearchFormRoute(c33756y, function0);
    }

    @NotNull
    public final C33721b0 getNavController() {
        C33721b0 c33721b0 = this.navController;
        if (c33721b0 != null) {
            return c33721b0;
        }
        Intrinsics.m123828w("navController");
        return null;
    }

    @Override // com.expedia.flights.searchresults.presentation.Hilt_TestActivity, com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        C21021e.m61612b(this, null, C76975c.m241306c(1052132438, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.searchresults.presentation.TestActivity.onCreate.1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1052132438, i14, -1, "com.expedia.flights.searchresults.presentation.TestActivity.onCreate.<anonymous> (TestActivity.kt:38)");
                }
                C33416e c33416e = C33416e.f126056a;
                final TestActivity testActivity = TestActivity.this;
                c33416e.m99020b(C76975c.m241308e(-1424253010, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.searchresults.presentation.TestActivity.onCreate.1.1

                    /* compiled from: TestActivity.kt */
                    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
                    @SourceDebugExtension
                    /* renamed from: com.expedia.flights.searchresults.presentation.TestActivity$onCreate$1$1$1, reason: invalid class name and collision with other inner class name */
                    public static final class C894911 implements Function2<InterfaceC3048a, Integer, Unit> {
                        final /* synthetic */ TestActivity this$0;

                        public C894911(TestActivity testActivity) {
                            this.this$0 = testActivity;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$3$lambda$2(final TestActivity testActivity, C33756y NavHost) {
                            Intrinsics.checkNotNullParameter(NavHost, "$this$NavHost");
                            testActivity.flightSearchFormRoute(NavHost, new Function0() { // from class: com.expedia.flights.searchresults.presentation.q
                                @Override // kotlin.jvm.functions.Function0
                                public final Object invoke() {
                                    return TestActivity.C151221.AnonymousClass1.C894911.invoke$lambda$3$lambda$2$lambda$0(testActivity);
                                }
                            });
                            FlightSearchResultsNavigationKt.flightSearchResultsRoute(NavHost, new Function1() { // from class: com.expedia.flights.searchresults.presentation.r
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return TestActivity.C151221.AnonymousClass1.C894911.invoke$lambda$3$lambda$2$lambda$1((FlightsNavigation) obj);
                                }
                            });
                            return Unit.f159932a;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$3$lambda$2$lambda$0(TestActivity testActivity) {
                            FlightSearchResultsNavigationKt.navigateToFlightSearchResults$default(testActivity.getNavController(), "place-holder-URL", null, 2, null);
                            return Unit.f159932a;
                        }

                        /* JADX INFO: Access modifiers changed from: private */
                        public static final Unit invoke$lambda$3$lambda$2$lambda$1(FlightsNavigation it) {
                            Intrinsics.checkNotNullParameter(it, "it");
                            return Unit.f159932a;
                        }

                        @Override // kotlin.jvm.functions.Function2
                        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                            invoke(interfaceC3048a, num.intValue());
                            return Unit.f159932a;
                        }

                        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                                interfaceC3048a.mo12256p();
                                return;
                            }
                            if (C3049b.m12463J()) {
                                C3049b.m12472S(-1002361309, i14, -1, "com.expedia.flights.searchresults.presentation.TestActivity.onCreate.<anonymous>.<anonymous>.<anonymous> (TestActivity.kt:40)");
                            }
                            this.this$0.setNavController(C36208j.m108295e(new AbstractC33737j0[0], interfaceC3048a, 0));
                            C33721b0 navController = this.this$0.getNavController();
                            String route = FlightsNavigation.FSF.INSTANCE.getRoute();
                            interfaceC3048a.mo12271u(-1487112684);
                            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.this$0);
                            final TestActivity testActivity = this.this$0;
                            Object objMo12199O = interfaceC3048a.mo12199O();
                            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                                objMo12199O = new Function1() { // from class: com.expedia.flights.searchresults.presentation.s
                                    @Override // kotlin.jvm.functions.Function1
                                    public final Object invoke(Object obj) {
                                        return TestActivity.C151221.AnonymousClass1.C894911.invoke$lambda$3$lambda$2(testActivity, (C33756y) obj);
                                    }
                                };
                                interfaceC3048a.mo12187I(objMo12199O);
                            }
                            interfaceC3048a.mo12262r();
                            C36209k.m108300b(navController, route, null, null, (Function1) objMo12199O, interfaceC3048a, 0, 12);
                            if (C3049b.m12463J()) {
                                C3049b.m12471R();
                            }
                        }
                    }

                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                        invoke(interfaceC3048a2, num.intValue());
                        return Unit.f159932a;
                    }

                    public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                        if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                            interfaceC3048a2.mo12256p();
                            return;
                        }
                        if (C3049b.m12463J()) {
                            C3049b.m12472S(-1424253010, i15, -1, "com.expedia.flights.searchresults.presentation.TestActivity.onCreate.<anonymous>.<anonymous> (TestActivity.kt:39)");
                        }
                        kotlin.Function0.m31514c(C76975c.m241308e(-1002361309, true, new C894911(testActivity), interfaceC3048a2, 54), interfaceC3048a2, 6);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048a, 54), interfaceC3048a, (C33416e.f126058c << 3) | 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 1, null);
    }

    public final void setNavController(@NotNull C33721b0 c33721b0) {
        Intrinsics.checkNotNullParameter(c33721b0, "<set-?>");
        this.navController = c33721b0;
    }
}
