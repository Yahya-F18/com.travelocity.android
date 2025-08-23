package com.expedia.flights.results.managedBanner.presentation.view;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.fragment.app.Fragment;
import com.expedia.analytics.legacy.uisprime.UISConstants;
import com.expedia.bookings.utils.navigation.DeepLinkActionHandler;
import com.expedia.flights.shared.FlightsConstants;
import com.expedia.flights.shared.navigation.FlightsNavigationSource;
import com.expedia.flights.shared.navigation.FlightsNavigationSourceProviderFactory;
import com.expediagroup.egds.tokens.C18518c;
import hz2.C33416e;
import kotlin.Function0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import li2.C44050f;
import li2.InterfaceC44046b;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import s72.UISPrimePageIdentity;

/* compiled from: MangedBannerFragment.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0016J$\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010 2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0016R\u001e\u0010\u0004\u001a\u00020\u00058\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\tR\u001e\u0010\n\u001a\u00020\u000b8\u0006@\u0006X\u0087.¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR$\u0010\u0010\u001a\u00020\u00118\u0006@\u0006X\u0087.¢\u0006\u0014\n\u0000\u0012\u0004\b\u0012\u0010\u0003\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016¨\u0006#"}, m122960d2 = {"Lcom/expedia/flights/results/managedBanner/presentation/view/MangedBannerFragment;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "deepLinkActionHandler", "Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;", "getDeepLinkActionHandler", "()Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;", "setDeepLinkActionHandler", "(Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;)V", "flightsNavigationSourceProviderFactory", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSourceProviderFactory;", "getFlightsNavigationSourceProviderFactory", "()Lcom/expedia/flights/shared/navigation/FlightsNavigationSourceProviderFactory;", "setFlightsNavigationSourceProviderFactory", "(Lcom/expedia/flights/shared/navigation/FlightsNavigationSourceProviderFactory;)V", "navigationSource", "Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "getNavigationSource$annotations", "getNavigationSource", "()Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;", "setNavigationSource", "(Lcom/expedia/flights/shared/navigation/FlightsNavigationSource;)V", "onAttach", "", "context", "Landroid/content/Context;", "onCreateView", "Landroid/view/View;", "inflater", "Landroid/view/LayoutInflater;", "container", "Landroid/view/ViewGroup;", "savedInstanceState", "Landroid/os/Bundle;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class MangedBannerFragment extends Fragment {
    public static final int $stable = 8;
    public DeepLinkActionHandler deepLinkActionHandler;
    public FlightsNavigationSourceProviderFactory flightsNavigationSourceProviderFactory;
    public FlightsNavigationSource navigationSource;

    @NotNull
    public final DeepLinkActionHandler getDeepLinkActionHandler() {
        DeepLinkActionHandler deepLinkActionHandler = this.deepLinkActionHandler;
        if (deepLinkActionHandler != null) {
            return deepLinkActionHandler;
        }
        Intrinsics.m123828w("deepLinkActionHandler");
        return null;
    }

    @NotNull
    public final FlightsNavigationSourceProviderFactory getFlightsNavigationSourceProviderFactory() {
        FlightsNavigationSourceProviderFactory flightsNavigationSourceProviderFactory = this.flightsNavigationSourceProviderFactory;
        if (flightsNavigationSourceProviderFactory != null) {
            return flightsNavigationSourceProviderFactory;
        }
        Intrinsics.m123828w("flightsNavigationSourceProviderFactory");
        return null;
    }

    @NotNull
    public final FlightsNavigationSource getNavigationSource() {
        FlightsNavigationSource flightsNavigationSource = this.navigationSource;
        if (flightsNavigationSource != null) {
            return flightsNavigationSource;
        }
        Intrinsics.m123828w("navigationSource");
        return null;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.onAttach(context);
        setNavigationSource(getFlightsNavigationSourceProviderFactory().getFlightsNavSourceProvider(context));
        getNavigationSource().setFragmentArguments(getArguments());
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        Context contextRequireContext = requireContext();
        Intrinsics.checkNotNullExpressionValue(contextRequireContext, "requireContext(...)");
        ComposeView composeView = new ComposeView(contextRequireContext, null, 0, 6, null);
        composeView.setContent(C76975c.m241306c(2047527064, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.managedBanner.presentation.view.MangedBannerFragment$onCreateView$1$1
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
                    C3049b.m12472S(2047527064, i14, -1, "com.expedia.flights.results.managedBanner.presentation.view.MangedBannerFragment.onCreateView.<anonymous>.<anonymous> (MangedBannerFragment.kt:50)");
                }
                final MangedBannerFragment mangedBannerFragment = this.this$0;
                Function0.m31514c(C76975c.m241308e(876913411, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.managedBanner.presentation.view.MangedBannerFragment$onCreateView$1$1.1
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
                            C3049b.m12472S(876913411, i15, -1, "com.expedia.flights.results.managedBanner.presentation.view.MangedBannerFragment.onCreateView.<anonymous>.<anonymous>.<anonymous> (MangedBannerFragment.kt:51)");
                        }
                        C33416e c33416e = C33416e.f126056a;
                        final MangedBannerFragment mangedBannerFragment2 = mangedBannerFragment;
                        c33416e.m99020b(C76975c.m241308e(-758152021, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.flights.results.managedBanner.presentation.view.MangedBannerFragment.onCreateView.1.1.1.1
                            @Override // kotlin.jvm.functions.Function2
                            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a3, Integer num) {
                                invoke(interfaceC3048a3, num.intValue());
                                return Unit.f159932a;
                            }

                            public final void invoke(InterfaceC3048a interfaceC3048a3, int i16) {
                                if ((i16 & 3) == 2 && interfaceC3048a3.mo12229d()) {
                                    interfaceC3048a3.mo12256p();
                                    return;
                                }
                                if (C3049b.m12463J()) {
                                    C3049b.m12472S(-758152021, i16, -1, "com.expedia.flights.results.managedBanner.presentation.view.MangedBannerFragment.onCreateView.<anonymous>.<anonymous>.<anonymous>.<anonymous> (MangedBannerFragment.kt:52)");
                                }
                                Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "ManagedBannerFlights");
                                C18518c c18518c = C18518c.f60317a;
                                int i17 = C18518c.f60318b;
                                Modifier modifierM7352o = C1998d1.m7352o(modifierM15206a, c18518c.m48120B5(interfaceC3048a3, i17), 0.0f, c18518c.m48120B5(interfaceC3048a3, i17), c18518c.m48120B5(interfaceC3048a3, i17), 2, null);
                                final MangedBannerFragment mangedBannerFragment3 = mangedBannerFragment2;
                                C44050f.m138465e(modifierM7352o, "signin-banner_fsr-above-search-results", new UISPrimePageIdentity(UISConstants.UISPrimeFunnelLocationType.SEARCH.getValue(), UISConstants.UISPrimeProductType.FLIGHTS.getValue(), FlightsConstants.FLIGHTS_SEARCH_RESULTS), null, null, new InterfaceC44046b() { // from class: com.expedia.flights.results.managedBanner.presentation.view.MangedBannerFragment.onCreateView.1.1.1.1.1
                                    @Override // li2.InterfaceC44046b
                                    public void onButtonClicked(String uri) {
                                        DeepLinkActionHandler deepLinkActionHandler = mangedBannerFragment3.getDeepLinkActionHandler();
                                        Context contextRequireContext2 = mangedBannerFragment3.requireContext();
                                        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                                        deepLinkActionHandler.handleDeepLink(uri, contextRequireContext2, false);
                                    }

                                    @Override // li2.InterfaceC44046b
                                    public void onError(Throwable e14, InterfaceC3048a interfaceC3048a4, int i18) {
                                        Intrinsics.checkNotNullParameter(e14, "e");
                                        interfaceC3048a4.mo12271u(-1344760708);
                                        if (C3049b.m12463J()) {
                                            C3049b.m12472S(-1344760708, i18, -1, "com.expedia.flights.results.managedBanner.presentation.view.MangedBannerFragment.onCreateView.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<no name provided>.onError (MangedBannerFragment.kt:66)");
                                        }
                                        if (C3049b.m12463J()) {
                                            C3049b.m12471R();
                                        }
                                        interfaceC3048a4.mo12262r();
                                    }

                                    @Override // li2.InterfaceC44046b
                                    public void onLinkClicked(String uri) {
                                        DeepLinkActionHandler deepLinkActionHandler = mangedBannerFragment3.getDeepLinkActionHandler();
                                        Context contextRequireContext2 = mangedBannerFragment3.requireContext();
                                        Intrinsics.checkNotNullExpressionValue(contextRequireContext2, "requireContext(...)");
                                        deepLinkActionHandler.handleDeepLink(uri, contextRequireContext2, false);
                                    }
                                }, null, interfaceC3048a3, (UISPrimePageIdentity.f272094d << 6) | 48, 88);
                                if (C3049b.m12463J()) {
                                    C3049b.m12471R();
                                }
                            }
                        }, interfaceC3048a2, 54), interfaceC3048a2, (C33416e.f126058c << 3) | 6);
                        if (C3049b.m12463J()) {
                            C3049b.m12471R();
                        }
                    }
                }, interfaceC3048a, 54), interfaceC3048a, 6);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
        return composeView;
    }

    public final void setDeepLinkActionHandler(@NotNull DeepLinkActionHandler deepLinkActionHandler) {
        Intrinsics.checkNotNullParameter(deepLinkActionHandler, "<set-?>");
        this.deepLinkActionHandler = deepLinkActionHandler;
    }

    public final void setFlightsNavigationSourceProviderFactory(@NotNull FlightsNavigationSourceProviderFactory flightsNavigationSourceProviderFactory) {
        Intrinsics.checkNotNullParameter(flightsNavigationSourceProviderFactory, "<set-?>");
        this.flightsNavigationSourceProviderFactory = flightsNavigationSourceProviderFactory;
    }

    public final void setNavigationSource(@NotNull FlightsNavigationSource flightsNavigationSource) {
        Intrinsics.checkNotNullParameter(flightsNavigationSource, "<set-?>");
        this.navigationSource = flightsNavigationSource;
    }

    public static /* synthetic */ void getNavigationSource$annotations() {
    }
}
