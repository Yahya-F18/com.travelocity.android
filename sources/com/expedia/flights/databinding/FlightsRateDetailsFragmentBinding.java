package com.expedia.flights.databinding;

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
import com.expedia.android.design.component.UDSExpandoCard;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.flights.C14424R;
import com.expedia.flights.pricedrop.view.PriceDropProtectionLoyaltyCard;
import com.expedia.flights.pricedrop.view.PriceDropProtectionToggleCard;
import com.expedia.flights.rateDetails.ancillary.FlightsAncillaryWrapperView;
import com.expedia.flights.rateDetails.banners.FlightRateDetailsBanners;
import com.expedia.flights.rateDetails.brandPolicies.FlightsBrandPoliciesWidget;
import com.expedia.flights.rateDetails.covid.FlightsRateDetailsCovidWidget;
import com.expedia.flights.rateDetails.cutomerNotificationBanner.CustomerNotificationBanner;
import com.expedia.flights.rateDetails.freecancellation.FreeCancellationCard;
import com.expedia.flights.rateDetails.messagingcard.FlightsRateDetailsMessagingCards;
import com.expedia.flights.rateDetails.messagingcard.SplitTicketMessagingCard;
import com.expedia.flights.rateDetails.priceSummary.FlightsRateDetailsBottomPriceSummaryWidget;
import com.p063eg.android.p064ui.components.TextView;
import com.p063eg.android.p064ui.components.skeleton.EGDSSkeleton;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;
import y23.C84740a;

/* loaded from: classes5.dex */
public final class FlightsRateDetailsFragmentBinding implements InterfaceC29070a {

    @NonNull
    public final FlightsAncillaryWrapperView bagAncillary;

    @NonNull
    public final FlightRateDetailsBanners bannerContainer;

    @NonNull
    public final FlightsRateDetailsBottomPriceSummaryWidget bottomPriceContainer;

    @NonNull
    public final FlightsBrandPoliciesWidget brandPoliciesWidget;

    @NonNull
    public final C84740a changeFeeBannerLoading;

    @NonNull
    public final FrameLayout checkoutDialog;

    @NonNull
    public final UDSExpandoCard covidExpandoCard;

    @NonNull
    public final CustomerNotificationBanner customerNotificationBanner;

    @NonNull
    public final ComposeView detailsAndFaresDialogComposeView;

    @NonNull
    public final FlightsRateDetailsCovidWidget flightRDCovid;

    @NonNull
    public final FreeCancellationCard freeCancellationMessagingCard;

    @NonNull
    public final TextView header;

    @NonNull
    public final EGDSSkeleton headerHolder;

    @NonNull
    public final FrameLayout insurtechShoppingContainer;

    @NonNull
    public final LinearLayout legDetailsContainer;

    @NonNull
    public final FlightsRateDetailsMessagingCards messagingCardContainer;

    @NonNull
    public final FrameLayout oneClickFareUpgradeCard;

    @NonNull
    public final ComposeView pdrpInsurtechDialogComposeView;

    @NonNull
    public final View policies;

    @NonNull
    public final PriceDropProtectionLoyaltyCard priceDropProtectionLoyaltyCard;

    @NonNull
    public final PriceDropProtectionToggleCard priceDropProtectionToggleCard;

    @NonNull
    public final ComposeView priceSummaryDialogComposeView;

    @NonNull
    public final FrameLayout refundabilityFareUpgradeCard;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final NestedScrollView scrollableDetailsContainer;

    @NonNull
    public final FlightsAncillaryWrapperView seatAncillary;

    @NonNull
    public final ComposeView servicingMessagingBanner;

    @NonNull
    public final LinearLayout servicingMessagingContainer;

    @NonNull
    public final ComposeView snackbarView;

    @NonNull
    public final SplitTicketMessagingCard splitTicketMessagingCard;

    @NonNull
    public final FrameLayout splitTicketMessagingCardComposeContainer;

    @NonNull
    public final StepIndicatorWidget stepIndicatorWidget;

    @NonNull
    public final UDSToolbar toolbar;

    private FlightsRateDetailsFragmentBinding(@NonNull ConstraintLayout constraintLayout, @NonNull FlightsAncillaryWrapperView flightsAncillaryWrapperView, @NonNull FlightRateDetailsBanners flightRateDetailsBanners, @NonNull FlightsRateDetailsBottomPriceSummaryWidget flightsRateDetailsBottomPriceSummaryWidget, @NonNull FlightsBrandPoliciesWidget flightsBrandPoliciesWidget, @NonNull C84740a c84740a, @NonNull FrameLayout frameLayout, @NonNull UDSExpandoCard uDSExpandoCard, @NonNull CustomerNotificationBanner customerNotificationBanner, @NonNull ComposeView composeView, @NonNull FlightsRateDetailsCovidWidget flightsRateDetailsCovidWidget, @NonNull FreeCancellationCard freeCancellationCard, @NonNull TextView textView, @NonNull EGDSSkeleton eGDSSkeleton, @NonNull FrameLayout frameLayout2, @NonNull LinearLayout linearLayout, @NonNull FlightsRateDetailsMessagingCards flightsRateDetailsMessagingCards, @NonNull FrameLayout frameLayout3, @NonNull ComposeView composeView2, @NonNull View view, @NonNull PriceDropProtectionLoyaltyCard priceDropProtectionLoyaltyCard, @NonNull PriceDropProtectionToggleCard priceDropProtectionToggleCard, @NonNull ComposeView composeView3, @NonNull FrameLayout frameLayout4, @NonNull NestedScrollView nestedScrollView, @NonNull FlightsAncillaryWrapperView flightsAncillaryWrapperView2, @NonNull ComposeView composeView4, @NonNull LinearLayout linearLayout2, @NonNull ComposeView composeView5, @NonNull SplitTicketMessagingCard splitTicketMessagingCard, @NonNull FrameLayout frameLayout5, @NonNull StepIndicatorWidget stepIndicatorWidget, @NonNull UDSToolbar uDSToolbar) {
        this.rootView = constraintLayout;
        this.bagAncillary = flightsAncillaryWrapperView;
        this.bannerContainer = flightRateDetailsBanners;
        this.bottomPriceContainer = flightsRateDetailsBottomPriceSummaryWidget;
        this.brandPoliciesWidget = flightsBrandPoliciesWidget;
        this.changeFeeBannerLoading = c84740a;
        this.checkoutDialog = frameLayout;
        this.covidExpandoCard = uDSExpandoCard;
        this.customerNotificationBanner = customerNotificationBanner;
        this.detailsAndFaresDialogComposeView = composeView;
        this.flightRDCovid = flightsRateDetailsCovidWidget;
        this.freeCancellationMessagingCard = freeCancellationCard;
        this.header = textView;
        this.headerHolder = eGDSSkeleton;
        this.insurtechShoppingContainer = frameLayout2;
        this.legDetailsContainer = linearLayout;
        this.messagingCardContainer = flightsRateDetailsMessagingCards;
        this.oneClickFareUpgradeCard = frameLayout3;
        this.pdrpInsurtechDialogComposeView = composeView2;
        this.policies = view;
        this.priceDropProtectionLoyaltyCard = priceDropProtectionLoyaltyCard;
        this.priceDropProtectionToggleCard = priceDropProtectionToggleCard;
        this.priceSummaryDialogComposeView = composeView3;
        this.refundabilityFareUpgradeCard = frameLayout4;
        this.scrollableDetailsContainer = nestedScrollView;
        this.seatAncillary = flightsAncillaryWrapperView2;
        this.servicingMessagingBanner = composeView4;
        this.servicingMessagingContainer = linearLayout2;
        this.snackbarView = composeView5;
        this.splitTicketMessagingCard = splitTicketMessagingCard;
        this.splitTicketMessagingCardComposeContainer = frameLayout5;
        this.stepIndicatorWidget = stepIndicatorWidget;
        this.toolbar = uDSToolbar;
    }

    @NonNull
    public static FlightsRateDetailsFragmentBinding bind(@NonNull View view) {
        View viewM86554a;
        View viewM86554a2;
        int i14 = C14424R.id.bag_ancillary;
        FlightsAncillaryWrapperView flightsAncillaryWrapperView = (FlightsAncillaryWrapperView) C29071b.m86554a(view, i14);
        if (flightsAncillaryWrapperView != null) {
            i14 = C14424R.id.banner_container;
            FlightRateDetailsBanners flightRateDetailsBanners = (FlightRateDetailsBanners) C29071b.m86554a(view, i14);
            if (flightRateDetailsBanners != null) {
                i14 = C14424R.id.bottom_price_container;
                FlightsRateDetailsBottomPriceSummaryWidget flightsRateDetailsBottomPriceSummaryWidget = (FlightsRateDetailsBottomPriceSummaryWidget) C29071b.m86554a(view, i14);
                if (flightsRateDetailsBottomPriceSummaryWidget != null) {
                    i14 = C14424R.id.brandPoliciesWidget;
                    FlightsBrandPoliciesWidget flightsBrandPoliciesWidget = (FlightsBrandPoliciesWidget) C29071b.m86554a(view, i14);
                    if (flightsBrandPoliciesWidget != null && (viewM86554a = C29071b.m86554a(view, (i14 = C14424R.id.change_fee_banner_loading))) != null) {
                        C84740a c84740aM266767a = C84740a.m266767a(viewM86554a);
                        i14 = C14424R.id.checkout_dialog;
                        FrameLayout frameLayout = (FrameLayout) C29071b.m86554a(view, i14);
                        if (frameLayout != null) {
                            i14 = C14424R.id.covidExpandoCard;
                            UDSExpandoCard uDSExpandoCard = (UDSExpandoCard) C29071b.m86554a(view, i14);
                            if (uDSExpandoCard != null) {
                                i14 = C14424R.id.customer_notification_banner;
                                CustomerNotificationBanner customerNotificationBanner = (CustomerNotificationBanner) C29071b.m86554a(view, i14);
                                if (customerNotificationBanner != null) {
                                    i14 = C14424R.id.details_and_fares_dialog_compose_view;
                                    ComposeView composeView = (ComposeView) C29071b.m86554a(view, i14);
                                    if (composeView != null) {
                                        i14 = C14424R.id.flightRDCovid;
                                        FlightsRateDetailsCovidWidget flightsRateDetailsCovidWidget = (FlightsRateDetailsCovidWidget) C29071b.m86554a(view, i14);
                                        if (flightsRateDetailsCovidWidget != null) {
                                            i14 = C14424R.id.free_cancellation_messaging_card;
                                            FreeCancellationCard freeCancellationCard = (FreeCancellationCard) C29071b.m86554a(view, i14);
                                            if (freeCancellationCard != null) {
                                                i14 = C14424R.id.header;
                                                TextView textView = (TextView) C29071b.m86554a(view, i14);
                                                if (textView != null) {
                                                    i14 = C14424R.id.header_holder;
                                                    EGDSSkeleton eGDSSkeleton = (EGDSSkeleton) C29071b.m86554a(view, i14);
                                                    if (eGDSSkeleton != null) {
                                                        i14 = C14424R.id.insurtech_shopping_container;
                                                        FrameLayout frameLayout2 = (FrameLayout) C29071b.m86554a(view, i14);
                                                        if (frameLayout2 != null) {
                                                            i14 = C14424R.id.leg_details_container;
                                                            LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
                                                            if (linearLayout != null) {
                                                                i14 = C14424R.id.messaging_card_container;
                                                                FlightsRateDetailsMessagingCards flightsRateDetailsMessagingCards = (FlightsRateDetailsMessagingCards) C29071b.m86554a(view, i14);
                                                                if (flightsRateDetailsMessagingCards != null) {
                                                                    i14 = C14424R.id.one_click_fare_upgrade_card;
                                                                    FrameLayout frameLayout3 = (FrameLayout) C29071b.m86554a(view, i14);
                                                                    if (frameLayout3 != null) {
                                                                        i14 = C14424R.id.pdrp_insurtech_dialog_compose_view;
                                                                        ComposeView composeView2 = (ComposeView) C29071b.m86554a(view, i14);
                                                                        if (composeView2 != null && (viewM86554a2 = C29071b.m86554a(view, (i14 = C14424R.id.policies))) != null) {
                                                                            i14 = C14424R.id.price_drop_protection_loyalty_card;
                                                                            PriceDropProtectionLoyaltyCard priceDropProtectionLoyaltyCard = (PriceDropProtectionLoyaltyCard) C29071b.m86554a(view, i14);
                                                                            if (priceDropProtectionLoyaltyCard != null) {
                                                                                i14 = C14424R.id.priceDropProtectionToggleCard;
                                                                                PriceDropProtectionToggleCard priceDropProtectionToggleCard = (PriceDropProtectionToggleCard) C29071b.m86554a(view, i14);
                                                                                if (priceDropProtectionToggleCard != null) {
                                                                                    i14 = C14424R.id.price_summary_dialog_compose_view;
                                                                                    ComposeView composeView3 = (ComposeView) C29071b.m86554a(view, i14);
                                                                                    if (composeView3 != null) {
                                                                                        i14 = C14424R.id.refundability_fare_upgrade_card;
                                                                                        FrameLayout frameLayout4 = (FrameLayout) C29071b.m86554a(view, i14);
                                                                                        if (frameLayout4 != null) {
                                                                                            i14 = C14424R.id.scrollable_details_container;
                                                                                            NestedScrollView nestedScrollView = (NestedScrollView) C29071b.m86554a(view, i14);
                                                                                            if (nestedScrollView != null) {
                                                                                                i14 = C14424R.id.seat_ancillary;
                                                                                                FlightsAncillaryWrapperView flightsAncillaryWrapperView2 = (FlightsAncillaryWrapperView) C29071b.m86554a(view, i14);
                                                                                                if (flightsAncillaryWrapperView2 != null) {
                                                                                                    i14 = C14424R.id.servicing_messaging_banner;
                                                                                                    ComposeView composeView4 = (ComposeView) C29071b.m86554a(view, i14);
                                                                                                    if (composeView4 != null) {
                                                                                                        i14 = C14424R.id.servicing_messaging_container;
                                                                                                        LinearLayout linearLayout2 = (LinearLayout) C29071b.m86554a(view, i14);
                                                                                                        if (linearLayout2 != null) {
                                                                                                            i14 = C14424R.id.snackbar_view;
                                                                                                            ComposeView composeView5 = (ComposeView) C29071b.m86554a(view, i14);
                                                                                                            if (composeView5 != null) {
                                                                                                                i14 = C14424R.id.splitTicketMessagingCard;
                                                                                                                SplitTicketMessagingCard splitTicketMessagingCard = (SplitTicketMessagingCard) C29071b.m86554a(view, i14);
                                                                                                                if (splitTicketMessagingCard != null) {
                                                                                                                    i14 = C14424R.id.splitTicketMessagingCardComposeContainer;
                                                                                                                    FrameLayout frameLayout5 = (FrameLayout) C29071b.m86554a(view, i14);
                                                                                                                    if (frameLayout5 != null) {
                                                                                                                        i14 = C14424R.id.step_indicator_widget;
                                                                                                                        StepIndicatorWidget stepIndicatorWidget = (StepIndicatorWidget) C29071b.m86554a(view, i14);
                                                                                                                        if (stepIndicatorWidget != null) {
                                                                                                                            i14 = C14424R.id.toolbar;
                                                                                                                            UDSToolbar uDSToolbar = (UDSToolbar) C29071b.m86554a(view, i14);
                                                                                                                            if (uDSToolbar != null) {
                                                                                                                                return new FlightsRateDetailsFragmentBinding((ConstraintLayout) view, flightsAncillaryWrapperView, flightRateDetailsBanners, flightsRateDetailsBottomPriceSummaryWidget, flightsBrandPoliciesWidget, c84740aM266767a, frameLayout, uDSExpandoCard, customerNotificationBanner, composeView, flightsRateDetailsCovidWidget, freeCancellationCard, textView, eGDSSkeleton, frameLayout2, linearLayout, flightsRateDetailsMessagingCards, frameLayout3, composeView2, viewM86554a2, priceDropProtectionLoyaltyCard, priceDropProtectionToggleCard, composeView3, frameLayout4, nestedScrollView, flightsAncillaryWrapperView2, composeView4, linearLayout2, composeView5, splitTicketMessagingCard, frameLayout5, stepIndicatorWidget, uDSToolbar);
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
    public static FlightsRateDetailsFragmentBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FlightsRateDetailsFragmentBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C14424R.layout.flights_rate_details_fragment, viewGroup, false);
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
