package com.expedia.packages.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.core.widget.NestedScrollView;
import com.egcomponents.stepIndicator.StepIndicatorWidget;
import com.expedia.android.design.component.UDSFloatingLoader;
import com.expedia.android.design.component.UDSLoader;
import com.expedia.android.design.component.UDSScrim;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.flights.rateDetails.cutomerNotificationBanner.CustomerNotificationBanner;
import com.expedia.flights.rateDetails.freecancellation.FreeCancellationCard;
import com.expedia.flights.rateDetails.messagingcard.FlightsRateDetailsMessagingCards;
import com.expedia.flights.rateDetails.messagingcard.SplitTicketMessagingCard;
import com.expedia.packages.C16389R;
import com.expedia.packages.udp.PackagesUDPBottomPriceSummaryWidget;
import com.expedia.packages.udp.ancillary.PackageAncillaryWrapperView;
import com.p063eg.android.p064ui.components.TextView;
import com.p063eg.android.p064ui.components.skeleton.EGDSSkeleton;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes6.dex */
public final class PackageUdpFragmentBinding implements InterfaceC29070a {

    @NonNull
    public final ComposeView appShellHeaderAndPadding;

    @NonNull
    public final PackageAncillaryWrapperView bagAncillary;

    @NonNull
    public final FrameLayout checkoutDialog;

    @NonNull
    public final FrameLayout checkoutLoading;

    @NonNull
    public final ComposeView flightLegDetailContainerCompose;

    @NonNull
    public final TextView flightsHeading;

    @NonNull
    public final EGDSSkeleton flightsHeadingHolder;

    @NonNull
    public final LinearLayout flightsSubheadingContainer;

    @NonNull
    public final TextView hotelsHeading;

    @NonNull
    public final EGDSSkeleton hotelsHeadingHolder;

    @NonNull
    public final TextView hotelsSubheading;

    @NonNull
    public final EGDSSkeleton hotelsSubheadingHolder;

    @NonNull
    public final ComposeView loadingScreen;

    @NonNull
    public final FreeCancellationCard packageUdpFreeCancellationMessagingCard;

    @NonNull
    public final FreeCancellationCard packageUdpFreeCancellationMessagingCardV2;

    @NonNull
    public final CustomerNotificationBanner packagesCustomerNotificationBanner;

    @NonNull
    public final ComposeView packagesGtMessageCard;

    @NonNull
    public final ComposeView packagesGtProductCarouselCompose;

    @NonNull
    public final ComposeView packagesLoader;

    @NonNull
    public final FrameLayout packagesLoaderContainer;

    @NonNull
    public final ComposeView packagesLxCarouselCompose;

    @NonNull
    public final FlightsRateDetailsMessagingCards packagesMessagingCardContainer;

    @NonNull
    public final FlightsRateDetailsMessagingCards packagesMessagingCardContainerV2;

    @NonNull
    public final UDSFloatingLoader packagesSaveLoader;

    @NonNull
    public final SplitTicketMessagingCard packagesSplitTicketMessagingCard;

    @NonNull
    public final ComposeView packagesToast;

    @NonNull
    public final FrameLayout packagesToastContainer;

    @NonNull
    public final UDSScrim packagesUdpBottomScrim;

    @NonNull
    public final ComposeView packagesUdpLodgingDetails;

    @NonNull
    public final ComposeView packagesUdpOnekeyLoyalty;

    @NonNull
    public final UDSToolbar packagesUdpToolbar;

    @NonNull
    public final PackagesUDPBottomPriceSummaryWidget pkgBottomPriceContainer;

    @NonNull
    public final UDSLoader progressBar;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final NestedScrollView scrollableDetailsContainer;

    @NonNull
    public final PackageAncillaryWrapperView seatAncillary;

    @NonNull
    public final StepIndicatorWidget stepIndicatorWidget;

    @NonNull
    public final ComposeView udpPackageComposeTripsCoachmark;

    private PackageUdpFragmentBinding(@NonNull ConstraintLayout constraintLayout, @NonNull ComposeView composeView, @NonNull PackageAncillaryWrapperView packageAncillaryWrapperView, @NonNull FrameLayout frameLayout, @NonNull FrameLayout frameLayout2, @NonNull ComposeView composeView2, @NonNull TextView textView, @NonNull EGDSSkeleton eGDSSkeleton, @NonNull LinearLayout linearLayout, @NonNull TextView textView2, @NonNull EGDSSkeleton eGDSSkeleton2, @NonNull TextView textView3, @NonNull EGDSSkeleton eGDSSkeleton3, @NonNull ComposeView composeView3, @NonNull FreeCancellationCard freeCancellationCard, @NonNull FreeCancellationCard freeCancellationCard2, @NonNull CustomerNotificationBanner customerNotificationBanner, @NonNull ComposeView composeView4, @NonNull ComposeView composeView5, @NonNull ComposeView composeView6, @NonNull FrameLayout frameLayout3, @NonNull ComposeView composeView7, @NonNull FlightsRateDetailsMessagingCards flightsRateDetailsMessagingCards, @NonNull FlightsRateDetailsMessagingCards flightsRateDetailsMessagingCards2, @NonNull UDSFloatingLoader uDSFloatingLoader, @NonNull SplitTicketMessagingCard splitTicketMessagingCard, @NonNull ComposeView composeView8, @NonNull FrameLayout frameLayout4, @NonNull UDSScrim uDSScrim, @NonNull ComposeView composeView9, @NonNull ComposeView composeView10, @NonNull UDSToolbar uDSToolbar, @NonNull PackagesUDPBottomPriceSummaryWidget packagesUDPBottomPriceSummaryWidget, @NonNull UDSLoader uDSLoader, @NonNull NestedScrollView nestedScrollView, @NonNull PackageAncillaryWrapperView packageAncillaryWrapperView2, @NonNull StepIndicatorWidget stepIndicatorWidget, @NonNull ComposeView composeView11) {
        this.rootView = constraintLayout;
        this.appShellHeaderAndPadding = composeView;
        this.bagAncillary = packageAncillaryWrapperView;
        this.checkoutDialog = frameLayout;
        this.checkoutLoading = frameLayout2;
        this.flightLegDetailContainerCompose = composeView2;
        this.flightsHeading = textView;
        this.flightsHeadingHolder = eGDSSkeleton;
        this.flightsSubheadingContainer = linearLayout;
        this.hotelsHeading = textView2;
        this.hotelsHeadingHolder = eGDSSkeleton2;
        this.hotelsSubheading = textView3;
        this.hotelsSubheadingHolder = eGDSSkeleton3;
        this.loadingScreen = composeView3;
        this.packageUdpFreeCancellationMessagingCard = freeCancellationCard;
        this.packageUdpFreeCancellationMessagingCardV2 = freeCancellationCard2;
        this.packagesCustomerNotificationBanner = customerNotificationBanner;
        this.packagesGtMessageCard = composeView4;
        this.packagesGtProductCarouselCompose = composeView5;
        this.packagesLoader = composeView6;
        this.packagesLoaderContainer = frameLayout3;
        this.packagesLxCarouselCompose = composeView7;
        this.packagesMessagingCardContainer = flightsRateDetailsMessagingCards;
        this.packagesMessagingCardContainerV2 = flightsRateDetailsMessagingCards2;
        this.packagesSaveLoader = uDSFloatingLoader;
        this.packagesSplitTicketMessagingCard = splitTicketMessagingCard;
        this.packagesToast = composeView8;
        this.packagesToastContainer = frameLayout4;
        this.packagesUdpBottomScrim = uDSScrim;
        this.packagesUdpLodgingDetails = composeView9;
        this.packagesUdpOnekeyLoyalty = composeView10;
        this.packagesUdpToolbar = uDSToolbar;
        this.pkgBottomPriceContainer = packagesUDPBottomPriceSummaryWidget;
        this.progressBar = uDSLoader;
        this.scrollableDetailsContainer = nestedScrollView;
        this.seatAncillary = packageAncillaryWrapperView2;
        this.stepIndicatorWidget = stepIndicatorWidget;
        this.udpPackageComposeTripsCoachmark = composeView11;
    }

    @NonNull
    public static PackageUdpFragmentBinding bind(@NonNull View view) {
        int i14 = C16389R.id.app_shell_header_and_padding;
        ComposeView composeView = (ComposeView) C29071b.m86554a(view, i14);
        if (composeView != null) {
            i14 = C16389R.id.bag_ancillary;
            PackageAncillaryWrapperView packageAncillaryWrapperView = (PackageAncillaryWrapperView) C29071b.m86554a(view, i14);
            if (packageAncillaryWrapperView != null) {
                i14 = C16389R.id.checkout_dialog;
                FrameLayout frameLayout = (FrameLayout) C29071b.m86554a(view, i14);
                if (frameLayout != null) {
                    i14 = C16389R.id.checkoutLoading;
                    FrameLayout frameLayout2 = (FrameLayout) C29071b.m86554a(view, i14);
                    if (frameLayout2 != null) {
                        i14 = C16389R.id.flight_leg_detail_container_compose;
                        ComposeView composeView2 = (ComposeView) C29071b.m86554a(view, i14);
                        if (composeView2 != null) {
                            i14 = C16389R.id.flights_heading;
                            TextView textView = (TextView) C29071b.m86554a(view, i14);
                            if (textView != null) {
                                i14 = C16389R.id.flights_heading_holder;
                                EGDSSkeleton eGDSSkeleton = (EGDSSkeleton) C29071b.m86554a(view, i14);
                                if (eGDSSkeleton != null) {
                                    i14 = C16389R.id.flights_subheading_container;
                                    LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
                                    if (linearLayout != null) {
                                        i14 = C16389R.id.hotels_heading;
                                        TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                                        if (textView2 != null) {
                                            i14 = C16389R.id.hotels_heading_holder;
                                            EGDSSkeleton eGDSSkeleton2 = (EGDSSkeleton) C29071b.m86554a(view, i14);
                                            if (eGDSSkeleton2 != null) {
                                                i14 = C16389R.id.hotels_subheading;
                                                TextView textView3 = (TextView) C29071b.m86554a(view, i14);
                                                if (textView3 != null) {
                                                    i14 = C16389R.id.hotels_subheading_holder;
                                                    EGDSSkeleton eGDSSkeleton3 = (EGDSSkeleton) C29071b.m86554a(view, i14);
                                                    if (eGDSSkeleton3 != null) {
                                                        i14 = C16389R.id.loading_screen;
                                                        ComposeView composeView3 = (ComposeView) C29071b.m86554a(view, i14);
                                                        if (composeView3 != null) {
                                                            i14 = C16389R.id.package_udp_free_cancellation_messaging_card;
                                                            FreeCancellationCard freeCancellationCard = (FreeCancellationCard) C29071b.m86554a(view, i14);
                                                            if (freeCancellationCard != null) {
                                                                i14 = C16389R.id.package_udp_free_cancellation_messaging_card_v2;
                                                                FreeCancellationCard freeCancellationCard2 = (FreeCancellationCard) C29071b.m86554a(view, i14);
                                                                if (freeCancellationCard2 != null) {
                                                                    i14 = C16389R.id.packages_customer_notification_banner;
                                                                    CustomerNotificationBanner customerNotificationBanner = (CustomerNotificationBanner) C29071b.m86554a(view, i14);
                                                                    if (customerNotificationBanner != null) {
                                                                        i14 = C16389R.id.packages_gt_message_card;
                                                                        ComposeView composeView4 = (ComposeView) C29071b.m86554a(view, i14);
                                                                        if (composeView4 != null) {
                                                                            i14 = C16389R.id.packages_gt_product_carousel_compose;
                                                                            ComposeView composeView5 = (ComposeView) C29071b.m86554a(view, i14);
                                                                            if (composeView5 != null) {
                                                                                i14 = C16389R.id.packages_loader;
                                                                                ComposeView composeView6 = (ComposeView) C29071b.m86554a(view, i14);
                                                                                if (composeView6 != null) {
                                                                                    i14 = C16389R.id.packages_loader_container;
                                                                                    FrameLayout frameLayout3 = (FrameLayout) C29071b.m86554a(view, i14);
                                                                                    if (frameLayout3 != null) {
                                                                                        i14 = C16389R.id.packages_lx_carousel_compose;
                                                                                        ComposeView composeView7 = (ComposeView) C29071b.m86554a(view, i14);
                                                                                        if (composeView7 != null) {
                                                                                            i14 = C16389R.id.packages_messaging_card_container;
                                                                                            FlightsRateDetailsMessagingCards flightsRateDetailsMessagingCards = (FlightsRateDetailsMessagingCards) C29071b.m86554a(view, i14);
                                                                                            if (flightsRateDetailsMessagingCards != null) {
                                                                                                i14 = C16389R.id.packages_messaging_card_container_v2;
                                                                                                FlightsRateDetailsMessagingCards flightsRateDetailsMessagingCards2 = (FlightsRateDetailsMessagingCards) C29071b.m86554a(view, i14);
                                                                                                if (flightsRateDetailsMessagingCards2 != null) {
                                                                                                    i14 = C16389R.id.packages_save_loader;
                                                                                                    UDSFloatingLoader uDSFloatingLoader = (UDSFloatingLoader) C29071b.m86554a(view, i14);
                                                                                                    if (uDSFloatingLoader != null) {
                                                                                                        i14 = C16389R.id.packagesSplitTicketMessagingCard;
                                                                                                        SplitTicketMessagingCard splitTicketMessagingCard = (SplitTicketMessagingCard) C29071b.m86554a(view, i14);
                                                                                                        if (splitTicketMessagingCard != null) {
                                                                                                            i14 = C16389R.id.packages_toast;
                                                                                                            ComposeView composeView8 = (ComposeView) C29071b.m86554a(view, i14);
                                                                                                            if (composeView8 != null) {
                                                                                                                i14 = C16389R.id.packages_toast_container;
                                                                                                                FrameLayout frameLayout4 = (FrameLayout) C29071b.m86554a(view, i14);
                                                                                                                if (frameLayout4 != null) {
                                                                                                                    i14 = C16389R.id.packages_udp_bottom_scrim;
                                                                                                                    UDSScrim uDSScrim = (UDSScrim) C29071b.m86554a(view, i14);
                                                                                                                    if (uDSScrim != null) {
                                                                                                                        i14 = C16389R.id.packages_udp_lodging_details;
                                                                                                                        ComposeView composeView9 = (ComposeView) C29071b.m86554a(view, i14);
                                                                                                                        if (composeView9 != null) {
                                                                                                                            i14 = C16389R.id.packages_udp_onekey_loyalty;
                                                                                                                            ComposeView composeView10 = (ComposeView) C29071b.m86554a(view, i14);
                                                                                                                            if (composeView10 != null) {
                                                                                                                                i14 = C16389R.id.packages_udp_toolbar;
                                                                                                                                UDSToolbar uDSToolbar = (UDSToolbar) C29071b.m86554a(view, i14);
                                                                                                                                if (uDSToolbar != null) {
                                                                                                                                    i14 = C16389R.id.pkg_bottom_price_container;
                                                                                                                                    PackagesUDPBottomPriceSummaryWidget packagesUDPBottomPriceSummaryWidget = (PackagesUDPBottomPriceSummaryWidget) C29071b.m86554a(view, i14);
                                                                                                                                    if (packagesUDPBottomPriceSummaryWidget != null) {
                                                                                                                                        i14 = C16389R.id.progress_bar;
                                                                                                                                        UDSLoader uDSLoader = (UDSLoader) C29071b.m86554a(view, i14);
                                                                                                                                        if (uDSLoader != null) {
                                                                                                                                            i14 = C16389R.id.scrollable_details_container;
                                                                                                                                            NestedScrollView nestedScrollView = (NestedScrollView) C29071b.m86554a(view, i14);
                                                                                                                                            if (nestedScrollView != null) {
                                                                                                                                                i14 = C16389R.id.seat_ancillary;
                                                                                                                                                PackageAncillaryWrapperView packageAncillaryWrapperView2 = (PackageAncillaryWrapperView) C29071b.m86554a(view, i14);
                                                                                                                                                if (packageAncillaryWrapperView2 != null) {
                                                                                                                                                    i14 = C16389R.id.step_indicator_widget;
                                                                                                                                                    StepIndicatorWidget stepIndicatorWidget = (StepIndicatorWidget) C29071b.m86554a(view, i14);
                                                                                                                                                    if (stepIndicatorWidget != null) {
                                                                                                                                                        i14 = C16389R.id.udp_package_compose_trips_coachmark;
                                                                                                                                                        ComposeView composeView11 = (ComposeView) C29071b.m86554a(view, i14);
                                                                                                                                                        if (composeView11 != null) {
                                                                                                                                                            return new PackageUdpFragmentBinding((ConstraintLayout) view, composeView, packageAncillaryWrapperView, frameLayout, frameLayout2, composeView2, textView, eGDSSkeleton, linearLayout, textView2, eGDSSkeleton2, textView3, eGDSSkeleton3, composeView3, freeCancellationCard, freeCancellationCard2, customerNotificationBanner, composeView4, composeView5, composeView6, frameLayout3, composeView7, flightsRateDetailsMessagingCards, flightsRateDetailsMessagingCards2, uDSFloatingLoader, splitTicketMessagingCard, composeView8, frameLayout4, uDSScrim, composeView9, composeView10, uDSToolbar, packagesUDPBottomPriceSummaryWidget, uDSLoader, nestedScrollView, packageAncillaryWrapperView2, stepIndicatorWidget, composeView11);
                                                                                                                                                        }
                                                                                                                                                    }
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                        }
                                                                                                                    }
                                                                                                                }
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static PackageUdpFragmentBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static PackageUdpFragmentBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C16389R.layout.package_udp_fragment, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
