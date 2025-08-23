package com.expedia.p125lx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.androidcommon.banner.UDSBannerWidgetWithChromeTabsSupport;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.infosite.discount.LXDiscountWidget;
import com.expedia.p125lx.infosite.price.view.LXPriceWidget;
import com.expedia.p125lx.infosite.reviews.widget.LXReviewWidget;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.skeleton.EGDSSkeleton;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes2.dex */
public final class LxInfositeContentWidgetBinding implements InterfaceC29070a {

    @NonNull
    public final ViewStub aboutActivityWidgetViewStub;

    @NonNull
    public final ViewStub amenityWidgetViewStub;

    @NonNull
    public final ViewStub cleanlinessSummaryViewStub;

    @NonNull
    public final ViewStub dateRangeWidgetViewStub;

    @NonNull
    public final UDSBannerWidgetWithChromeTabsSupport detailTravelAdvisory;

    @NonNull
    public final ComposeView directFeedbackLinkComponent;

    @NonNull
    public final ViewStub exclusionsViewStub;

    @NonNull
    public final ComposeView highlightedReviewView;

    @NonNull
    public final ViewStub highlightsWidgetViewStub;

    @NonNull
    public final ViewStub inclusionsViewStub;

    @NonNull
    public final LXDiscountWidget infositeDiscountWidget;

    @NonNull
    public final ComposeView infositeFaqView;

    @NonNull
    public final LinearLayout infositeGalleryContainer;

    @NonNull
    public final LXPriceWidget infositePriceWidget;

    @NonNull
    public final ComposeView infositeRecommendationCarousal;

    @NonNull
    public final LXReviewWidget infositeReviewWidget;

    @NonNull
    public final ComposeView infositeReviewWidgetCompose;

    @NonNull
    public final ViewStub knowBeforeBookViewStub;

    @NonNull
    public final TextView lxInfositeOffersComponentErrorView;

    @NonNull
    public final EGDSSkeleton lxInfositeOffersComponentLoaderView;

    @NonNull
    public final RecyclerView lxInfositeOffersComponentRecyclerView;

    @NonNull
    public final ComposeView lxInfositeProgressView;

    @NonNull
    public final ViewStub mapWidgetViewStub;

    @NonNull
    public final ComposeView oneKeyBanner;

    @NonNull
    public final ComposeView oneKeyComponent;

    @NonNull
    private final View rootView;

    private LxInfositeContentWidgetBinding(@NonNull View view, @NonNull ViewStub viewStub, @NonNull ViewStub viewStub2, @NonNull ViewStub viewStub3, @NonNull ViewStub viewStub4, @NonNull UDSBannerWidgetWithChromeTabsSupport uDSBannerWidgetWithChromeTabsSupport, @NonNull ComposeView composeView, @NonNull ViewStub viewStub5, @NonNull ComposeView composeView2, @NonNull ViewStub viewStub6, @NonNull ViewStub viewStub7, @NonNull LXDiscountWidget lXDiscountWidget, @NonNull ComposeView composeView3, @NonNull LinearLayout linearLayout, @NonNull LXPriceWidget lXPriceWidget, @NonNull ComposeView composeView4, @NonNull LXReviewWidget lXReviewWidget, @NonNull ComposeView composeView5, @NonNull ViewStub viewStub8, @NonNull TextView textView, @NonNull EGDSSkeleton eGDSSkeleton, @NonNull RecyclerView recyclerView, @NonNull ComposeView composeView6, @NonNull ViewStub viewStub9, @NonNull ComposeView composeView7, @NonNull ComposeView composeView8) {
        this.rootView = view;
        this.aboutActivityWidgetViewStub = viewStub;
        this.amenityWidgetViewStub = viewStub2;
        this.cleanlinessSummaryViewStub = viewStub3;
        this.dateRangeWidgetViewStub = viewStub4;
        this.detailTravelAdvisory = uDSBannerWidgetWithChromeTabsSupport;
        this.directFeedbackLinkComponent = composeView;
        this.exclusionsViewStub = viewStub5;
        this.highlightedReviewView = composeView2;
        this.highlightsWidgetViewStub = viewStub6;
        this.inclusionsViewStub = viewStub7;
        this.infositeDiscountWidget = lXDiscountWidget;
        this.infositeFaqView = composeView3;
        this.infositeGalleryContainer = linearLayout;
        this.infositePriceWidget = lXPriceWidget;
        this.infositeRecommendationCarousal = composeView4;
        this.infositeReviewWidget = lXReviewWidget;
        this.infositeReviewWidgetCompose = composeView5;
        this.knowBeforeBookViewStub = viewStub8;
        this.lxInfositeOffersComponentErrorView = textView;
        this.lxInfositeOffersComponentLoaderView = eGDSSkeleton;
        this.lxInfositeOffersComponentRecyclerView = recyclerView;
        this.lxInfositeProgressView = composeView6;
        this.mapWidgetViewStub = viewStub9;
        this.oneKeyBanner = composeView7;
        this.oneKeyComponent = composeView8;
    }

    @NonNull
    public static LxInfositeContentWidgetBinding bind(@NonNull View view) {
        int i14 = C16007R.id.about_activity_widget_view_stub;
        ViewStub viewStub = (ViewStub) C29071b.m86554a(view, i14);
        if (viewStub != null) {
            i14 = C16007R.id.amenity_widget_view_stub;
            ViewStub viewStub2 = (ViewStub) C29071b.m86554a(view, i14);
            if (viewStub2 != null) {
                i14 = C16007R.id.cleanliness_summary_view_stub;
                ViewStub viewStub3 = (ViewStub) C29071b.m86554a(view, i14);
                if (viewStub3 != null) {
                    i14 = C16007R.id.date_range_widget_view_stub;
                    ViewStub viewStub4 = (ViewStub) C29071b.m86554a(view, i14);
                    if (viewStub4 != null) {
                        i14 = C16007R.id.detail_travel_advisory;
                        UDSBannerWidgetWithChromeTabsSupport uDSBannerWidgetWithChromeTabsSupport = (UDSBannerWidgetWithChromeTabsSupport) C29071b.m86554a(view, i14);
                        if (uDSBannerWidgetWithChromeTabsSupport != null) {
                            i14 = C16007R.id.direct_feedback_link_component;
                            ComposeView composeView = (ComposeView) C29071b.m86554a(view, i14);
                            if (composeView != null) {
                                i14 = C16007R.id.exclusions_view_stub;
                                ViewStub viewStub5 = (ViewStub) C29071b.m86554a(view, i14);
                                if (viewStub5 != null) {
                                    i14 = C16007R.id.highlighted_review_view;
                                    ComposeView composeView2 = (ComposeView) C29071b.m86554a(view, i14);
                                    if (composeView2 != null) {
                                        i14 = C16007R.id.highlights_widget_view_stub;
                                        ViewStub viewStub6 = (ViewStub) C29071b.m86554a(view, i14);
                                        if (viewStub6 != null) {
                                            i14 = C16007R.id.inclusions_view_stub;
                                            ViewStub viewStub7 = (ViewStub) C29071b.m86554a(view, i14);
                                            if (viewStub7 != null) {
                                                i14 = C16007R.id.infosite_discount_widget;
                                                LXDiscountWidget lXDiscountWidget = (LXDiscountWidget) C29071b.m86554a(view, i14);
                                                if (lXDiscountWidget != null) {
                                                    i14 = C16007R.id.infosite_faq_view;
                                                    ComposeView composeView3 = (ComposeView) C29071b.m86554a(view, i14);
                                                    if (composeView3 != null) {
                                                        i14 = C16007R.id.infosite_gallery_container;
                                                        LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
                                                        if (linearLayout != null) {
                                                            i14 = C16007R.id.infosite_price_widget;
                                                            LXPriceWidget lXPriceWidget = (LXPriceWidget) C29071b.m86554a(view, i14);
                                                            if (lXPriceWidget != null) {
                                                                i14 = C16007R.id.infosite_recommendation_carousal;
                                                                ComposeView composeView4 = (ComposeView) C29071b.m86554a(view, i14);
                                                                if (composeView4 != null) {
                                                                    i14 = C16007R.id.infosite_review_widget;
                                                                    LXReviewWidget lXReviewWidget = (LXReviewWidget) C29071b.m86554a(view, i14);
                                                                    if (lXReviewWidget != null) {
                                                                        i14 = C16007R.id.infosite_review_widget_compose;
                                                                        ComposeView composeView5 = (ComposeView) C29071b.m86554a(view, i14);
                                                                        if (composeView5 != null) {
                                                                            i14 = C16007R.id.know_before_book_view_stub;
                                                                            ViewStub viewStub8 = (ViewStub) C29071b.m86554a(view, i14);
                                                                            if (viewStub8 != null) {
                                                                                i14 = C16007R.id.lx_infosite_offers_component_error_view;
                                                                                TextView textView = (TextView) C29071b.m86554a(view, i14);
                                                                                if (textView != null) {
                                                                                    i14 = C16007R.id.lx_infosite_offers_component_loader_view;
                                                                                    EGDSSkeleton eGDSSkeleton = (EGDSSkeleton) C29071b.m86554a(view, i14);
                                                                                    if (eGDSSkeleton != null) {
                                                                                        i14 = C16007R.id.lx_infosite_offers_component_recycler_view;
                                                                                        RecyclerView recyclerView = (RecyclerView) C29071b.m86554a(view, i14);
                                                                                        if (recyclerView != null) {
                                                                                            i14 = C16007R.id.lx_infosite_progress_view;
                                                                                            ComposeView composeView6 = (ComposeView) C29071b.m86554a(view, i14);
                                                                                            if (composeView6 != null) {
                                                                                                i14 = C16007R.id.map_widget_view_stub;
                                                                                                ViewStub viewStub9 = (ViewStub) C29071b.m86554a(view, i14);
                                                                                                if (viewStub9 != null) {
                                                                                                    i14 = C16007R.id.one_key_banner;
                                                                                                    ComposeView composeView7 = (ComposeView) C29071b.m86554a(view, i14);
                                                                                                    if (composeView7 != null) {
                                                                                                        i14 = C16007R.id.one_key_component;
                                                                                                        ComposeView composeView8 = (ComposeView) C29071b.m86554a(view, i14);
                                                                                                        if (composeView8 != null) {
                                                                                                            return new LxInfositeContentWidgetBinding(view, viewStub, viewStub2, viewStub3, viewStub4, uDSBannerWidgetWithChromeTabsSupport, composeView, viewStub5, composeView2, viewStub6, viewStub7, lXDiscountWidget, composeView3, linearLayout, lXPriceWidget, composeView4, lXReviewWidget, composeView5, viewStub8, textView, eGDSSkeleton, recyclerView, composeView6, viewStub9, composeView7, composeView8);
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
    public static LxInfositeContentWidgetBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C16007R.layout.lx_infosite_content_widget, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
