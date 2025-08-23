package com.expedia.flights.searchresults.navigation;

import android.net.Uri;
import androidx.compose.foundation.C1882e;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.view.AbstractC4086d1;
import androidx.view.C4095g1;
import androidx.view.InterfaceC4101i1;
import androidx.view.InterfaceC4121o;
import com.expedia.flights.searchresults.navigation.FlightsNavigation;
import com.expedia.flights.searchresults.presentation.FlightSearchResultsScreenKt;
import com.expedia.flights.searchresults.presentation.FlightSearchResultsViewModel;
import com.expediagroup.egds.tokens.C18516a;
import kotlin.AbstractC33731g0;
import kotlin.C33725d0;
import kotlin.C33730g;
import kotlin.C33742m;
import kotlin.C33744n;
import kotlin.C33747p;
import kotlin.C33756y;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p338j7.C36207i;
import p595s4.C67895a;
import p658v0.C76975c;
import p692w4.AbstractC78835a;
import p727x4.C81550a;
import p727x4.C81552c;

/* compiled from: FlightSearchResultsNavigation.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a%\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007\u001a'\u0010\f\u001a\u00020\u0005*\u00020\b2\u0014\b\u0002\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00050\t¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Li7/p;", "", "uri", "Li7/d0;", "navOptions", "", "navigateToFlightSearchResults", "(Li7/p;Ljava/lang/String;Li7/d0;)V", "Li7/y;", "Lkotlin/Function1;", "Lcom/expedia/flights/searchresults/navigation/FlightsNavigation;", "onNavAction", "flightSearchResultsRoute", "(Li7/y;Lkotlin/jvm/functions/Function1;)V", "search-results_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightSearchResultsNavigationKt {
    public static final void flightSearchResultsRoute(@NotNull C33756y c33756y, @NotNull final Function1<? super FlightsNavigation, Unit> onNavAction) {
        Intrinsics.checkNotNullParameter(c33756y, "<this>");
        Intrinsics.checkNotNullParameter(onNavAction, "onNavAction");
        C36207i.m108290b(c33756y, FlightsNavigation.FSR.INSTANCE.getRoute(), C41062e.m123518e(C33730g.m100094a("deeplink", new Function1() { // from class: com.expedia.flights.searchresults.navigation.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return FlightSearchResultsNavigationKt.flightSearchResultsRoute$lambda$2((C33742m) obj);
            }
        })), null, C76975c.m241306c(-118473831, true, new Function3<C33744n, InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.searchresults.navigation.FlightSearchResultsNavigationKt.flightSearchResultsRoute.3
            @Override // kotlin.jvm.functions.Function3
            public /* bridge */ /* synthetic */ Unit invoke(C33744n c33744n, InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(c33744n, interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(C33744n unused$var$, InterfaceC3048a interfaceC3048a, int i14) {
                Intrinsics.checkNotNullParameter(unused$var$, "$unused$var$");
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-118473831, i14, -1, "com.expedia.flights.searchresults.navigation.flightSearchResultsRoute.<anonymous> (FlightSearchResultsNavigation.kt:40)");
                }
                interfaceC3048a.mo12197N(1890788296);
                InterfaceC4101i1 interfaceC4101i1M258235a = C81550a.f337110a.m258235a(interfaceC3048a, C81550a.f337112c);
                if (interfaceC4101i1M258235a == null) {
                    throw new IllegalStateException("No ViewModelStoreOwner was provided via LocalViewModelStoreOwner");
                }
                C4095g1.c cVarM213168a = C67895a.m213168a(interfaceC4101i1M258235a, interfaceC3048a, 8);
                interfaceC3048a.mo12197N(1729797275);
                AbstractC4086d1 abstractC4086d1M258241d = C81552c.m258241d(FlightSearchResultsViewModel.class, interfaceC4101i1M258235a, null, cVarM213168a, interfaceC4101i1M258235a instanceof InterfaceC4121o ? ((InterfaceC4121o) interfaceC4101i1M258235a).getDefaultViewModelCreationExtras() : AbstractC78835a.a.f323498b, interfaceC3048a, 36936, 0);
                interfaceC3048a.mo12221Z();
                interfaceC3048a.mo12221Z();
                FlightSearchResultsScreenKt.FlightSearchResultsScreen((FlightSearchResultsViewModel) abstractC4086d1M258241d, C1882e.m6778d(Modifier.INSTANCE, C18516a.f60310a.m46865F0(interfaceC3048a, C18516a.f60311b), null, 2, null), onNavAction, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }), 4, null);
    }

    public static /* synthetic */ void flightSearchResultsRoute$default(C33756y c33756y, Function1 function1, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            function1 = new Function1() { // from class: com.expedia.flights.searchresults.navigation.a
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj2) {
                    return FlightSearchResultsNavigationKt.flightSearchResultsRoute$lambda$1((FlightsNavigation) obj2);
                }
            };
        }
        flightSearchResultsRoute(c33756y, function1);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit flightSearchResultsRoute$lambda$1(FlightsNavigation it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit flightSearchResultsRoute$lambda$2(C33742m navArgument) {
        Intrinsics.checkNotNullParameter(navArgument, "$this$navArgument");
        navArgument.m100205d(AbstractC33731g0.f127391m);
        navArgument.m100204c(false);
        return Unit.f159932a;
    }

    public static final void navigateToFlightSearchResults(@NotNull C33747p c33747p, @NotNull String uri, C33725d0 c33725d0) {
        Intrinsics.checkNotNullParameter(c33747p, "<this>");
        Intrinsics.checkNotNullParameter(uri, "uri");
        String strEncode = Uri.encode(uri);
        if (strEncode != null) {
            C33747p.m100233b0(c33747p, FlightsNavigation.FSR.INSTANCE.createRoute(strEncode), c33725d0, null, 4, null);
        }
    }

    public static /* synthetic */ void navigateToFlightSearchResults$default(C33747p c33747p, String str, C33725d0 c33725d0, int i14, Object obj) {
        if ((i14 & 2) != 0) {
            c33725d0 = null;
        }
        navigateToFlightSearchResults(c33747p, str, c33725d0);
    }
}
