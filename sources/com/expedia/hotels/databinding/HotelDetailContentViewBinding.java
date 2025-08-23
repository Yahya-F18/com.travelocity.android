package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.Space;
import androidx.annotation.NonNull;
import androidx.compose.p019ui.platform.ComposeView;
import com.expedia.hotels.C15181R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.TextView;
import com.p063eg.android.p064ui.components.input.UDSFormField;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class HotelDetailContentViewBinding implements InterfaceC29070a {

    @NonNull
    public final ComposeView aboutTheHostComposeView;

    @NonNull
    public final ComposeView absSharedUiHolder;

    @NonNull
    public final LinearLayout bookByPhoneContainer;

    @NonNull
    public final TextView bookByPhoneText;

    @NonNull
    public final Space bottomBarSpacer;

    @NonNull
    public final TextView commonAmenitiesText;

    @NonNull
    public final ComposeView contactHostNewSectionComposeView;

    @NonNull
    public final ComposeView damageIncidentalComposeView;

    @NonNull
    public final UDSFormField dateSelector;

    @NonNull
    public final FrameLayout dealBannerContainer;

    @NonNull
    public final ComposeView fastTrackNavigationBarComposeView;

    @NonNull
    public final ViewStub hotelDetailPromoMessageContainer;

    @NonNull
    public final LinearLayout llSelectRoom;

    @NonNull
    public final TextView offerErrorMessageTextView;

    @NonNull
    public final FrameLayout offerErrorMessageWidget;

    @NonNull
    public final ComposeView partnerGalleryAdComposeView;

    @NonNull
    public final ComposeView propertyCalendarComposeView;

    @NonNull
    public final ComposeView propertyContentComposeView;

    @NonNull
    public final ComposeView propertyOffersComposeView;

    @NonNull
    public final ComposeView propertyPriceSummaryDividerComposeView;

    @NonNull
    public final ComposeView propertyPriceSummaryVrComposeView;

    @NonNull
    public final ComposeView propertyPriceTrackingView;

    @NonNull
    public final ComposeView propertyReportingComposeView;

    @NonNull
    public final ComposeView propertyReviewsListComposeView;

    @NonNull
    public final ComposeView propertySignalsComposeView;

    @NonNull
    public final ComposeView propertySpacesVrComposeView;

    @NonNull
    public final ComposeView propertySummaryComposeView;

    @NonNull
    public final ComposeView rangeIndicatorComponent;

    @NonNull
    public final ComposeView rangeIndicatorComponentSuvr;

    @NonNull
    public final ComposeView recentReviewsComposeView;

    @NonNull
    public final LinearLayout roomContainer;

    @NonNull
    public final LinearLayout roomRateHeader;

    @NonNull
    public final LinearLayout roomRateRegularLoyaltyAppliedContainer;

    @NonNull
    private final View rootView;

    @NonNull
    public final TextView selectARoomHeading;

    @NonNull
    public final ComposeView similarPropertiesComposeHolder;

    @NonNull
    public final Space spaceTopSelectRoom;

    @NonNull
    public final ComposeView travelAdvisoryBannerPdp;

    @NonNull
    public final ComposeView travelerQaComposeView;

    @NonNull
    public final UDSFormField travelerSelector;

    private HotelDetailContentViewBinding(@NonNull View view, @NonNull ComposeView composeView, @NonNull ComposeView composeView2, @NonNull LinearLayout linearLayout, @NonNull TextView textView, @NonNull Space space, @NonNull TextView textView2, @NonNull ComposeView composeView3, @NonNull ComposeView composeView4, @NonNull UDSFormField uDSFormField, @NonNull FrameLayout frameLayout, @NonNull ComposeView composeView5, @NonNull ViewStub viewStub, @NonNull LinearLayout linearLayout2, @NonNull TextView textView3, @NonNull FrameLayout frameLayout2, @NonNull ComposeView composeView6, @NonNull ComposeView composeView7, @NonNull ComposeView composeView8, @NonNull ComposeView composeView9, @NonNull ComposeView composeView10, @NonNull ComposeView composeView11, @NonNull ComposeView composeView12, @NonNull ComposeView composeView13, @NonNull ComposeView composeView14, @NonNull ComposeView composeView15, @NonNull ComposeView composeView16, @NonNull ComposeView composeView17, @NonNull ComposeView composeView18, @NonNull ComposeView composeView19, @NonNull ComposeView composeView20, @NonNull LinearLayout linearLayout3, @NonNull LinearLayout linearLayout4, @NonNull LinearLayout linearLayout5, @NonNull TextView textView4, @NonNull ComposeView composeView21, @NonNull Space space2, @NonNull ComposeView composeView22, @NonNull ComposeView composeView23, @NonNull UDSFormField uDSFormField2) {
        this.rootView = view;
        this.aboutTheHostComposeView = composeView;
        this.absSharedUiHolder = composeView2;
        this.bookByPhoneContainer = linearLayout;
        this.bookByPhoneText = textView;
        this.bottomBarSpacer = space;
        this.commonAmenitiesText = textView2;
        this.contactHostNewSectionComposeView = composeView3;
        this.damageIncidentalComposeView = composeView4;
        this.dateSelector = uDSFormField;
        this.dealBannerContainer = frameLayout;
        this.fastTrackNavigationBarComposeView = composeView5;
        this.hotelDetailPromoMessageContainer = viewStub;
        this.llSelectRoom = linearLayout2;
        this.offerErrorMessageTextView = textView3;
        this.offerErrorMessageWidget = frameLayout2;
        this.partnerGalleryAdComposeView = composeView6;
        this.propertyCalendarComposeView = composeView7;
        this.propertyContentComposeView = composeView8;
        this.propertyOffersComposeView = composeView9;
        this.propertyPriceSummaryDividerComposeView = composeView10;
        this.propertyPriceSummaryVrComposeView = composeView11;
        this.propertyPriceTrackingView = composeView12;
        this.propertyReportingComposeView = composeView13;
        this.propertyReviewsListComposeView = composeView14;
        this.propertySignalsComposeView = composeView15;
        this.propertySpacesVrComposeView = composeView16;
        this.propertySummaryComposeView = composeView17;
        this.rangeIndicatorComponent = composeView18;
        this.rangeIndicatorComponentSuvr = composeView19;
        this.recentReviewsComposeView = composeView20;
        this.roomContainer = linearLayout3;
        this.roomRateHeader = linearLayout4;
        this.roomRateRegularLoyaltyAppliedContainer = linearLayout5;
        this.selectARoomHeading = textView4;
        this.similarPropertiesComposeHolder = composeView21;
        this.spaceTopSelectRoom = space2;
        this.travelAdvisoryBannerPdp = composeView22;
        this.travelerQaComposeView = composeView23;
        this.travelerSelector = uDSFormField2;
    }

    @NonNull
    public static HotelDetailContentViewBinding bind(@NonNull View view) {
        int i14 = C15181R.id.about_the_host_compose_view;
        ComposeView composeView = (ComposeView) C29071b.m86554a(view, i14);
        if (composeView != null) {
            i14 = C15181R.id.abs_shared_ui_holder;
            ComposeView composeView2 = (ComposeView) C29071b.m86554a(view, i14);
            if (composeView2 != null) {
                i14 = C15181R.id.book_by_phone_container;
                LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
                if (linearLayout != null) {
                    i14 = C15181R.id.book_by_phone_text;
                    TextView textView = (TextView) C29071b.m86554a(view, i14);
                    if (textView != null) {
                        i14 = C15181R.id.bottom_bar_spacer;
                        Space space = (Space) C29071b.m86554a(view, i14);
                        if (space != null) {
                            i14 = C15181R.id.common_amenities_text;
                            TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                            if (textView2 != null) {
                                i14 = C15181R.id.contact_host_new_section_compose_view;
                                ComposeView composeView3 = (ComposeView) C29071b.m86554a(view, i14);
                                if (composeView3 != null) {
                                    i14 = C15181R.id.damage_incidental_compose_view;
                                    ComposeView composeView4 = (ComposeView) C29071b.m86554a(view, i14);
                                    if (composeView4 != null) {
                                        i14 = C15181R.id.date_selector;
                                        UDSFormField uDSFormField = (UDSFormField) C29071b.m86554a(view, i14);
                                        if (uDSFormField != null) {
                                            i14 = C15181R.id.deal_banner_container;
                                            FrameLayout frameLayout = (FrameLayout) C29071b.m86554a(view, i14);
                                            if (frameLayout != null) {
                                                i14 = C15181R.id.fast_track_navigation_bar_compose_view;
                                                ComposeView composeView5 = (ComposeView) C29071b.m86554a(view, i14);
                                                if (composeView5 != null) {
                                                    i14 = C15181R.id.hotel_detail_promo_message_container;
                                                    ViewStub viewStub = (ViewStub) C29071b.m86554a(view, i14);
                                                    if (viewStub != null) {
                                                        i14 = C15181R.id.ll_select_room;
                                                        LinearLayout linearLayout2 = (LinearLayout) C29071b.m86554a(view, i14);
                                                        if (linearLayout2 != null) {
                                                            i14 = C15181R.id.offer_error_message_text_view;
                                                            TextView textView3 = (TextView) C29071b.m86554a(view, i14);
                                                            if (textView3 != null) {
                                                                i14 = C15181R.id.offer_error_message_widget;
                                                                FrameLayout frameLayout2 = (FrameLayout) C29071b.m86554a(view, i14);
                                                                if (frameLayout2 != null) {
                                                                    i14 = C15181R.id.partner_gallery_ad_compose_view;
                                                                    ComposeView composeView6 = (ComposeView) C29071b.m86554a(view, i14);
                                                                    if (composeView6 != null) {
                                                                        i14 = C15181R.id.property_calendar_compose_view;
                                                                        ComposeView composeView7 = (ComposeView) C29071b.m86554a(view, i14);
                                                                        if (composeView7 != null) {
                                                                            i14 = C15181R.id.property_content_compose_view;
                                                                            ComposeView composeView8 = (ComposeView) C29071b.m86554a(view, i14);
                                                                            if (composeView8 != null) {
                                                                                i14 = C15181R.id.property_offers_compose_view;
                                                                                ComposeView composeView9 = (ComposeView) C29071b.m86554a(view, i14);
                                                                                if (composeView9 != null) {
                                                                                    i14 = C15181R.id.property_price_summary_divider_compose_view;
                                                                                    ComposeView composeView10 = (ComposeView) C29071b.m86554a(view, i14);
                                                                                    if (composeView10 != null) {
                                                                                        i14 = C15181R.id.property_price_summary_vr_compose_view;
                                                                                        ComposeView composeView11 = (ComposeView) C29071b.m86554a(view, i14);
                                                                                        if (composeView11 != null) {
                                                                                            i14 = C15181R.id.property_price_tracking_view;
                                                                                            ComposeView composeView12 = (ComposeView) C29071b.m86554a(view, i14);
                                                                                            if (composeView12 != null) {
                                                                                                i14 = C15181R.id.property_reporting_compose_view;
                                                                                                ComposeView composeView13 = (ComposeView) C29071b.m86554a(view, i14);
                                                                                                if (composeView13 != null) {
                                                                                                    i14 = C15181R.id.property_reviews_list_compose_view;
                                                                                                    ComposeView composeView14 = (ComposeView) C29071b.m86554a(view, i14);
                                                                                                    if (composeView14 != null) {
                                                                                                        i14 = C15181R.id.property_signals_compose_view;
                                                                                                        ComposeView composeView15 = (ComposeView) C29071b.m86554a(view, i14);
                                                                                                        if (composeView15 != null) {
                                                                                                            i14 = C15181R.id.property_spaces_vr_compose_view;
                                                                                                            ComposeView composeView16 = (ComposeView) C29071b.m86554a(view, i14);
                                                                                                            if (composeView16 != null) {
                                                                                                                i14 = C15181R.id.property_summary_compose_view;
                                                                                                                ComposeView composeView17 = (ComposeView) C29071b.m86554a(view, i14);
                                                                                                                if (composeView17 != null) {
                                                                                                                    i14 = C15181R.id.range_indicator_component;
                                                                                                                    ComposeView composeView18 = (ComposeView) C29071b.m86554a(view, i14);
                                                                                                                    if (composeView18 != null) {
                                                                                                                        i14 = C15181R.id.range_indicator_component_suvr;
                                                                                                                        ComposeView composeView19 = (ComposeView) C29071b.m86554a(view, i14);
                                                                                                                        if (composeView19 != null) {
                                                                                                                            i14 = C15181R.id.recent_reviews_compose_view;
                                                                                                                            ComposeView composeView20 = (ComposeView) C29071b.m86554a(view, i14);
                                                                                                                            if (composeView20 != null) {
                                                                                                                                i14 = C15181R.id.room_container;
                                                                                                                                LinearLayout linearLayout3 = (LinearLayout) C29071b.m86554a(view, i14);
                                                                                                                                if (linearLayout3 != null) {
                                                                                                                                    i14 = C15181R.id.room_rate_header;
                                                                                                                                    LinearLayout linearLayout4 = (LinearLayout) C29071b.m86554a(view, i14);
                                                                                                                                    if (linearLayout4 != null) {
                                                                                                                                        i14 = C15181R.id.room_rate_regular_loyalty_applied_container;
                                                                                                                                        LinearLayout linearLayout5 = (LinearLayout) C29071b.m86554a(view, i14);
                                                                                                                                        if (linearLayout5 != null) {
                                                                                                                                            i14 = C15181R.id.select_a_room_heading;
                                                                                                                                            TextView textView4 = (TextView) C29071b.m86554a(view, i14);
                                                                                                                                            if (textView4 != null) {
                                                                                                                                                i14 = C15181R.id.similar_properties_compose_holder;
                                                                                                                                                ComposeView composeView21 = (ComposeView) C29071b.m86554a(view, i14);
                                                                                                                                                if (composeView21 != null) {
                                                                                                                                                    i14 = C15181R.id.space_top_select_room;
                                                                                                                                                    Space space2 = (Space) C29071b.m86554a(view, i14);
                                                                                                                                                    if (space2 != null) {
                                                                                                                                                        i14 = C15181R.id.travel_advisory_banner_pdp;
                                                                                                                                                        ComposeView composeView22 = (ComposeView) C29071b.m86554a(view, i14);
                                                                                                                                                        if (composeView22 != null) {
                                                                                                                                                            i14 = C15181R.id.traveler_qa_compose_view;
                                                                                                                                                            ComposeView composeView23 = (ComposeView) C29071b.m86554a(view, i14);
                                                                                                                                                            if (composeView23 != null) {
                                                                                                                                                                i14 = C15181R.id.traveler_selector;
                                                                                                                                                                UDSFormField uDSFormField2 = (UDSFormField) C29071b.m86554a(view, i14);
                                                                                                                                                                if (uDSFormField2 != null) {
                                                                                                                                                                    return new HotelDetailContentViewBinding(view, composeView, composeView2, linearLayout, textView, space, textView2, composeView3, composeView4, uDSFormField, frameLayout, composeView5, viewStub, linearLayout2, textView3, frameLayout2, composeView6, composeView7, composeView8, composeView9, composeView10, composeView11, composeView12, composeView13, composeView14, composeView15, composeView16, composeView17, composeView18, composeView19, composeView20, linearLayout3, linearLayout4, linearLayout5, textView4, composeView21, space2, composeView22, composeView23, uDSFormField2);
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
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static HotelDetailContentViewBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C15181R.layout.hotel_detail_content_view, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
