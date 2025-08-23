package com.expedia.flights.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Space;
import androidx.annotation.NonNull;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.android.design.component.UDSCardView;
import com.expedia.android.design.component.UDSImage;
import com.expedia.android.design.component.UDSLink;
import com.expedia.android.design.component.UDSPriceLockup;
import com.expedia.flights.C14424R;
import com.expedia.flights.results.loyaltymessage.LoyaltyEarnMessageWidget;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class FlightsResultCardBinding implements InterfaceC29070a {

    @NonNull
    public final UDSImage airlineLogo;

    @NonNull
    public final TextView airlineName;

    @NonNull
    public final Barrier badgeRowBarrier;

    @NonNull
    public final TextView covidHygieneMessage;

    @NonNull
    public final TextView differentialDayArrival;

    @NonNull
    public final TextView durationAndStops;

    @NonNull
    public final ComposeView faresExpandedContent;

    @NonNull
    public final ComposeView flightBadgeRow;

    @NonNull
    public final Space flightCardBottomSpace;

    @NonNull
    public final UDSCardView flightCell;

    @NonNull
    public final View flightDetailComponentDivider;

    @NonNull
    public final UDSLink flightDetailLink;

    @NonNull
    public final Space flightDetailSpace;

    @NonNull
    public final TextView flightTime;

    @NonNull
    public final UDSPriceLockup flightsPrice;

    @NonNull
    public final ComposeView flightsPriceCompose;

    @NonNull
    public final ComposeView flightsUpsell;

    @NonNull
    public final ComposeView fslComponent;

    @NonNull
    public final View fslComponentDivider;

    @NonNull
    public final TextView layoverInfo;

    @NonNull
    public final TextView location;

    @NonNull
    public final Barrier loyaltyBarrier;

    @NonNull
    public final LoyaltyEarnMessageWidget loyaltyEarnMessage;

    @NonNull
    public final Barrier loyaltyPriceBarrier;

    @NonNull
    public final ComposeView newDesignCardContent;

    @NonNull
    public final ComposeView offerInfoLink;

    @NonNull
    public final Barrier offerInfoLinkBarrier;

    @NonNull
    private final UDSCardView rootView;

    @NonNull
    public final ConstraintLayout standardFare;

    @NonNull
    public final TextView urgencyMessaging;

    private FlightsResultCardBinding(@NonNull UDSCardView uDSCardView, @NonNull UDSImage uDSImage, @NonNull TextView textView, @NonNull Barrier barrier, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull ComposeView composeView, @NonNull ComposeView composeView2, @NonNull Space space, @NonNull UDSCardView uDSCardView2, @NonNull View view, @NonNull UDSLink uDSLink, @NonNull Space space2, @NonNull TextView textView5, @NonNull UDSPriceLockup uDSPriceLockup, @NonNull ComposeView composeView3, @NonNull ComposeView composeView4, @NonNull ComposeView composeView5, @NonNull View view2, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull Barrier barrier2, @NonNull LoyaltyEarnMessageWidget loyaltyEarnMessageWidget, @NonNull Barrier barrier3, @NonNull ComposeView composeView6, @NonNull ComposeView composeView7, @NonNull Barrier barrier4, @NonNull ConstraintLayout constraintLayout, @NonNull TextView textView8) {
        this.rootView = uDSCardView;
        this.airlineLogo = uDSImage;
        this.airlineName = textView;
        this.badgeRowBarrier = barrier;
        this.covidHygieneMessage = textView2;
        this.differentialDayArrival = textView3;
        this.durationAndStops = textView4;
        this.faresExpandedContent = composeView;
        this.flightBadgeRow = composeView2;
        this.flightCardBottomSpace = space;
        this.flightCell = uDSCardView2;
        this.flightDetailComponentDivider = view;
        this.flightDetailLink = uDSLink;
        this.flightDetailSpace = space2;
        this.flightTime = textView5;
        this.flightsPrice = uDSPriceLockup;
        this.flightsPriceCompose = composeView3;
        this.flightsUpsell = composeView4;
        this.fslComponent = composeView5;
        this.fslComponentDivider = view2;
        this.layoverInfo = textView6;
        this.location = textView7;
        this.loyaltyBarrier = barrier2;
        this.loyaltyEarnMessage = loyaltyEarnMessageWidget;
        this.loyaltyPriceBarrier = barrier3;
        this.newDesignCardContent = composeView6;
        this.offerInfoLink = composeView7;
        this.offerInfoLinkBarrier = barrier4;
        this.standardFare = constraintLayout;
        this.urgencyMessaging = textView8;
    }

    @NonNull
    public static FlightsResultCardBinding bind(@NonNull View view) {
        View viewM86554a;
        int i14 = C14424R.id.airline_logo;
        UDSImage uDSImage = (UDSImage) C29071b.m86554a(view, i14);
        if (uDSImage != null) {
            i14 = C14424R.id.airline_name;
            TextView textView = (TextView) C29071b.m86554a(view, i14);
            if (textView != null) {
                i14 = C14424R.id.badgeRowBarrier;
                Barrier barrier = (Barrier) C29071b.m86554a(view, i14);
                if (barrier != null) {
                    i14 = C14424R.id.covidHygieneMessage;
                    TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                    if (textView2 != null) {
                        i14 = C14424R.id.differential_day_arrival;
                        TextView textView3 = (TextView) C29071b.m86554a(view, i14);
                        if (textView3 != null) {
                            i14 = C14424R.id.duration_and_stops;
                            TextView textView4 = (TextView) C29071b.m86554a(view, i14);
                            if (textView4 != null) {
                                i14 = C14424R.id.fares_expanded_content;
                                ComposeView composeView = (ComposeView) C29071b.m86554a(view, i14);
                                if (composeView != null) {
                                    i14 = C14424R.id.flight_badge_row;
                                    ComposeView composeView2 = (ComposeView) C29071b.m86554a(view, i14);
                                    if (composeView2 != null) {
                                        i14 = C14424R.id.flight_card_bottom_space;
                                        Space space = (Space) C29071b.m86554a(view, i14);
                                        if (space != null) {
                                            UDSCardView uDSCardView = (UDSCardView) view;
                                            i14 = C14424R.id.flight_detail_component_divider;
                                            View viewM86554a2 = C29071b.m86554a(view, i14);
                                            if (viewM86554a2 != null) {
                                                i14 = C14424R.id.flight_detail_link;
                                                UDSLink uDSLink = (UDSLink) C29071b.m86554a(view, i14);
                                                if (uDSLink != null) {
                                                    i14 = C14424R.id.flight_detail_space;
                                                    Space space2 = (Space) C29071b.m86554a(view, i14);
                                                    if (space2 != null) {
                                                        i14 = C14424R.id.flight_time;
                                                        TextView textView5 = (TextView) C29071b.m86554a(view, i14);
                                                        if (textView5 != null) {
                                                            i14 = C14424R.id.flights_price;
                                                            UDSPriceLockup uDSPriceLockup = (UDSPriceLockup) C29071b.m86554a(view, i14);
                                                            if (uDSPriceLockup != null) {
                                                                i14 = C14424R.id.flights_price_compose;
                                                                ComposeView composeView3 = (ComposeView) C29071b.m86554a(view, i14);
                                                                if (composeView3 != null) {
                                                                    i14 = C14424R.id.flights_upsell;
                                                                    ComposeView composeView4 = (ComposeView) C29071b.m86554a(view, i14);
                                                                    if (composeView4 != null) {
                                                                        i14 = C14424R.id.fsl_component;
                                                                        ComposeView composeView5 = (ComposeView) C29071b.m86554a(view, i14);
                                                                        if (composeView5 != null && (viewM86554a = C29071b.m86554a(view, (i14 = C14424R.id.fsl_component_divider))) != null) {
                                                                            i14 = C14424R.id.layover_info;
                                                                            TextView textView6 = (TextView) C29071b.m86554a(view, i14);
                                                                            if (textView6 != null) {
                                                                                i14 = C14424R.id.location;
                                                                                TextView textView7 = (TextView) C29071b.m86554a(view, i14);
                                                                                if (textView7 != null) {
                                                                                    i14 = C14424R.id.loyaltyBarrier;
                                                                                    Barrier barrier2 = (Barrier) C29071b.m86554a(view, i14);
                                                                                    if (barrier2 != null) {
                                                                                        i14 = C14424R.id.loyaltyEarnMessage;
                                                                                        LoyaltyEarnMessageWidget loyaltyEarnMessageWidget = (LoyaltyEarnMessageWidget) C29071b.m86554a(view, i14);
                                                                                        if (loyaltyEarnMessageWidget != null) {
                                                                                            i14 = C14424R.id.loyaltyPriceBarrier;
                                                                                            Barrier barrier3 = (Barrier) C29071b.m86554a(view, i14);
                                                                                            if (barrier3 != null) {
                                                                                                i14 = C14424R.id.newDesignCardContent;
                                                                                                ComposeView composeView6 = (ComposeView) C29071b.m86554a(view, i14);
                                                                                                if (composeView6 != null) {
                                                                                                    i14 = C14424R.id.offer_info_link;
                                                                                                    ComposeView composeView7 = (ComposeView) C29071b.m86554a(view, i14);
                                                                                                    if (composeView7 != null) {
                                                                                                        i14 = C14424R.id.offerInfoLinkBarrier;
                                                                                                        Barrier barrier4 = (Barrier) C29071b.m86554a(view, i14);
                                                                                                        if (barrier4 != null) {
                                                                                                            i14 = C14424R.id.standard_fare;
                                                                                                            ConstraintLayout constraintLayout = (ConstraintLayout) C29071b.m86554a(view, i14);
                                                                                                            if (constraintLayout != null) {
                                                                                                                i14 = C14424R.id.urgency_messaging;
                                                                                                                TextView textView8 = (TextView) C29071b.m86554a(view, i14);
                                                                                                                if (textView8 != null) {
                                                                                                                    return new FlightsResultCardBinding(uDSCardView, uDSImage, textView, barrier, textView2, textView3, textView4, composeView, composeView2, space, uDSCardView, viewM86554a2, uDSLink, space2, textView5, uDSPriceLockup, composeView3, composeView4, composeView5, viewM86554a, textView6, textView7, barrier2, loyaltyEarnMessageWidget, barrier3, composeView6, composeView7, barrier4, constraintLayout, textView8);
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
    public static FlightsResultCardBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static FlightsResultCardBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C14424R.layout.flights_result_card, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public UDSCardView getRoot() {
        return this.rootView;
    }
}
