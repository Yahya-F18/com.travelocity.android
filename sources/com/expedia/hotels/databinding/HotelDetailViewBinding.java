package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import androidx.annotation.NonNull;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.egcomponents.stepIndicator.price.StepIndicatorWithPriceWidget;
import com.expedia.android.design.component.UDSFloatingLoader;
import com.expedia.android.design.component.UDSLoader;
import com.expedia.bookings.androidcommon.banner.UDSBannerWidgetWithChromeTabsSupport;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.infosite.details.content.HotelDetailContentView;
import com.expedia.hotels.infosite.details.resortfee.ResortFeeWidget;
import com.expedia.hotels.infosite.gallery.content.HotelDetailGalleryView;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class HotelDetailViewBinding implements InterfaceC29070a {

    @NonNull
    public final ComposeView addCollectionContainer;

    @NonNull
    public final ConstraintLayout bottomAreaContainer;

    @NonNull
    public final ComposeView bottomPriceBarComposeView;

    @NonNull
    public final ComposeView descriptiveSheet;

    @NonNull
    public final ScrollView detailContainer;

    @NonNull
    public final UDSBannerWidgetWithChromeTabsSupport detailHawaiiMessagingBanner;

    @NonNull
    public final HotelDetailGalleryView detailHotelGallery;

    @NonNull
    public final LinearLayout detailTravelAdvisoryContainer;

    @NonNull
    public final View dummyBackgroundView;

    @NonNull
    public final HotelDetailContentView hotelDetailContentView;

    @NonNull
    public final ComposeView hotelDetailSignalsComposeView;

    @NonNull
    public final UDSFloatingLoader hotelDetailsProgressView;

    @NonNull
    public final ComposeView interstitialAdView;

    @NonNull
    public final ConstraintLayout mainContainer;

    @NonNull
    public final StepIndicatorWithPriceWidget pHISStepIndicator;

    @NonNull
    public final ComposeView pdpComposeToolbar;

    @NonNull
    public final ComposeView pdpComposeTripsCoachmark;

    @NonNull
    public final ComposeView priceAlertSheet;

    @NonNull
    public final ComposeView productCarousel;

    @NonNull
    public final UDSLoader progressBar;

    @NonNull
    public final ResortFeeWidget resortFeeWidget;

    @NonNull
    private final View rootView;

    @NonNull
    public final ComposeView shareBannerContainerPdpBottom;

    @NonNull
    public final ComposeView shareBannerContainerPdpTop;

    @NonNull
    public final ComposeView shareSheet;

    @NonNull
    public final ComposeView shareSheetAction;

    @NonNull
    public final ComposeView snackbarAboveBottomBarComposeView;

    @NonNull
    public final ComposeView standoutStaysRibbon;

    private HotelDetailViewBinding(@NonNull View view, @NonNull ComposeView composeView, @NonNull ConstraintLayout constraintLayout, @NonNull ComposeView composeView2, @NonNull ComposeView composeView3, @NonNull ScrollView scrollView, @NonNull UDSBannerWidgetWithChromeTabsSupport uDSBannerWidgetWithChromeTabsSupport, @NonNull HotelDetailGalleryView hotelDetailGalleryView, @NonNull LinearLayout linearLayout, @NonNull View view2, @NonNull HotelDetailContentView hotelDetailContentView, @NonNull ComposeView composeView4, @NonNull UDSFloatingLoader uDSFloatingLoader, @NonNull ComposeView composeView5, @NonNull ConstraintLayout constraintLayout2, @NonNull StepIndicatorWithPriceWidget stepIndicatorWithPriceWidget, @NonNull ComposeView composeView6, @NonNull ComposeView composeView7, @NonNull ComposeView composeView8, @NonNull ComposeView composeView9, @NonNull UDSLoader uDSLoader, @NonNull ResortFeeWidget resortFeeWidget, @NonNull ComposeView composeView10, @NonNull ComposeView composeView11, @NonNull ComposeView composeView12, @NonNull ComposeView composeView13, @NonNull ComposeView composeView14, @NonNull ComposeView composeView15) {
        this.rootView = view;
        this.addCollectionContainer = composeView;
        this.bottomAreaContainer = constraintLayout;
        this.bottomPriceBarComposeView = composeView2;
        this.descriptiveSheet = composeView3;
        this.detailContainer = scrollView;
        this.detailHawaiiMessagingBanner = uDSBannerWidgetWithChromeTabsSupport;
        this.detailHotelGallery = hotelDetailGalleryView;
        this.detailTravelAdvisoryContainer = linearLayout;
        this.dummyBackgroundView = view2;
        this.hotelDetailContentView = hotelDetailContentView;
        this.hotelDetailSignalsComposeView = composeView4;
        this.hotelDetailsProgressView = uDSFloatingLoader;
        this.interstitialAdView = composeView5;
        this.mainContainer = constraintLayout2;
        this.pHISStepIndicator = stepIndicatorWithPriceWidget;
        this.pdpComposeToolbar = composeView6;
        this.pdpComposeTripsCoachmark = composeView7;
        this.priceAlertSheet = composeView8;
        this.productCarousel = composeView9;
        this.progressBar = uDSLoader;
        this.resortFeeWidget = resortFeeWidget;
        this.shareBannerContainerPdpBottom = composeView10;
        this.shareBannerContainerPdpTop = composeView11;
        this.shareSheet = composeView12;
        this.shareSheetAction = composeView13;
        this.snackbarAboveBottomBarComposeView = composeView14;
        this.standoutStaysRibbon = composeView15;
    }

    @NonNull
    public static HotelDetailViewBinding bind(@NonNull View view) {
        View viewM86554a;
        int i14 = C15181R.id.add_collection_container;
        ComposeView composeView = (ComposeView) C29071b.m86554a(view, i14);
        if (composeView != null) {
            i14 = C15181R.id.bottom_area_container;
            ConstraintLayout constraintLayout = (ConstraintLayout) C29071b.m86554a(view, i14);
            if (constraintLayout != null) {
                i14 = C15181R.id.bottom_price_bar_compose_view;
                ComposeView composeView2 = (ComposeView) C29071b.m86554a(view, i14);
                if (composeView2 != null) {
                    i14 = C15181R.id.descriptive_sheet;
                    ComposeView composeView3 = (ComposeView) C29071b.m86554a(view, i14);
                    if (composeView3 != null) {
                        i14 = C15181R.id.detail_container;
                        ScrollView scrollView = (ScrollView) C29071b.m86554a(view, i14);
                        if (scrollView != null) {
                            i14 = C15181R.id.detail_hawaii_messaging_banner;
                            UDSBannerWidgetWithChromeTabsSupport uDSBannerWidgetWithChromeTabsSupport = (UDSBannerWidgetWithChromeTabsSupport) C29071b.m86554a(view, i14);
                            if (uDSBannerWidgetWithChromeTabsSupport != null) {
                                i14 = C15181R.id.detail_hotel_gallery;
                                HotelDetailGalleryView hotelDetailGalleryView = (HotelDetailGalleryView) C29071b.m86554a(view, i14);
                                if (hotelDetailGalleryView != null) {
                                    i14 = C15181R.id.detail_travel_advisory_container;
                                    LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
                                    if (linearLayout != null && (viewM86554a = C29071b.m86554a(view, (i14 = C15181R.id.dummy_background_view))) != null) {
                                        i14 = C15181R.id.hotel_detail_content_view;
                                        HotelDetailContentView hotelDetailContentView = (HotelDetailContentView) C29071b.m86554a(view, i14);
                                        if (hotelDetailContentView != null) {
                                            i14 = C15181R.id.hotel_detail_signals_compose_view;
                                            ComposeView composeView4 = (ComposeView) C29071b.m86554a(view, i14);
                                            if (composeView4 != null) {
                                                i14 = C15181R.id.hotel_details_progress_view;
                                                UDSFloatingLoader uDSFloatingLoader = (UDSFloatingLoader) C29071b.m86554a(view, i14);
                                                if (uDSFloatingLoader != null) {
                                                    i14 = C15181R.id.interstitialAdView;
                                                    ComposeView composeView5 = (ComposeView) C29071b.m86554a(view, i14);
                                                    if (composeView5 != null) {
                                                        i14 = C15181R.id.main_container;
                                                        ConstraintLayout constraintLayout2 = (ConstraintLayout) C29071b.m86554a(view, i14);
                                                        if (constraintLayout2 != null) {
                                                            i14 = C15181R.id.pHISStepIndicator;
                                                            StepIndicatorWithPriceWidget stepIndicatorWithPriceWidget = (StepIndicatorWithPriceWidget) C29071b.m86554a(view, i14);
                                                            if (stepIndicatorWithPriceWidget != null) {
                                                                i14 = C15181R.id.pdp_compose_toolbar;
                                                                ComposeView composeView6 = (ComposeView) C29071b.m86554a(view, i14);
                                                                if (composeView6 != null) {
                                                                    i14 = C15181R.id.pdp_compose_trips_coachmark;
                                                                    ComposeView composeView7 = (ComposeView) C29071b.m86554a(view, i14);
                                                                    if (composeView7 != null) {
                                                                        i14 = C15181R.id.price_alert_sheet;
                                                                        ComposeView composeView8 = (ComposeView) C29071b.m86554a(view, i14);
                                                                        if (composeView8 != null) {
                                                                            i14 = C15181R.id.product_carousel;
                                                                            ComposeView composeView9 = (ComposeView) C29071b.m86554a(view, i14);
                                                                            if (composeView9 != null) {
                                                                                i14 = C15181R.id.progress_bar;
                                                                                UDSLoader uDSLoader = (UDSLoader) C29071b.m86554a(view, i14);
                                                                                if (uDSLoader != null) {
                                                                                    i14 = C15181R.id.resort_fee_widget;
                                                                                    ResortFeeWidget resortFeeWidget = (ResortFeeWidget) C29071b.m86554a(view, i14);
                                                                                    if (resortFeeWidget != null) {
                                                                                        i14 = C15181R.id.share_banner_container_pdp_bottom;
                                                                                        ComposeView composeView10 = (ComposeView) C29071b.m86554a(view, i14);
                                                                                        if (composeView10 != null) {
                                                                                            i14 = C15181R.id.share_banner_container_pdp_top;
                                                                                            ComposeView composeView11 = (ComposeView) C29071b.m86554a(view, i14);
                                                                                            if (composeView11 != null) {
                                                                                                i14 = C15181R.id.share_sheet;
                                                                                                ComposeView composeView12 = (ComposeView) C29071b.m86554a(view, i14);
                                                                                                if (composeView12 != null) {
                                                                                                    i14 = C15181R.id.share_sheet_action;
                                                                                                    ComposeView composeView13 = (ComposeView) C29071b.m86554a(view, i14);
                                                                                                    if (composeView13 != null) {
                                                                                                        i14 = C15181R.id.snackbar_above_bottom_bar_compose_view;
                                                                                                        ComposeView composeView14 = (ComposeView) C29071b.m86554a(view, i14);
                                                                                                        if (composeView14 != null) {
                                                                                                            i14 = C15181R.id.standout_stays_ribbon;
                                                                                                            ComposeView composeView15 = (ComposeView) C29071b.m86554a(view, i14);
                                                                                                            if (composeView15 != null) {
                                                                                                                return new HotelDetailViewBinding(view, composeView, constraintLayout, composeView2, composeView3, scrollView, uDSBannerWidgetWithChromeTabsSupport, hotelDetailGalleryView, linearLayout, viewM86554a, hotelDetailContentView, composeView4, uDSFloatingLoader, composeView5, constraintLayout2, stepIndicatorWithPriceWidget, composeView6, composeView7, composeView8, composeView9, uDSLoader, resortFeeWidget, composeView10, composeView11, composeView12, composeView13, composeView14, composeView15);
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
    public static HotelDetailViewBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C15181R.layout.hotel_detail_view, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
