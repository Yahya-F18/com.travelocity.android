package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.compose.p019ui.platform.ComposeView;
import com.egcomponents.stepIndicator.price.StepIndicatorWithPriceWidget;
import com.expedia.android.design.component.UDSFloatingLoader;
import com.expedia.android.design.component.UDSLoader;
import com.expedia.bookings.androidcommon.filters.pill.SortFilterFloatingActionPill;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.widget.HotelResultsInfoWebView;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class WidgetHotelResultsBinding implements InterfaceC29070a {

    @NonNull
    public final ViewStub hotelFilterViewStub;

    @NonNull
    public final ComposeView hotelPlaybackComponent;

    @NonNull
    public final LinearLayout hotelResults;

    @NonNull
    public final SortFilterFloatingActionPill hotelResultsFloatingPill;

    @NonNull
    public final UDSFloatingLoader hotelSearchProgressView;

    @NonNull
    public final LinearLayout mapAreaSearchContainer;

    @NonNull
    public final ComposeView mapLoadingOverlay;

    @NonNull
    public final TextView narrowResultPrompt;

    @NonNull
    public final UDSLoader progressBar;

    @NonNull
    public final View recyclerViewTempBackground;

    @NonNull
    private final View rootView;

    @NonNull
    public final TextView searchThisAreaPill;

    @NonNull
    public final StepIndicatorWithPriceWidget sharedUiHeaderStepIndicator;

    @NonNull
    public final HotelResultsInfoWebView sortFaqWebView;

    @NonNull
    public final ComposeView srpComposeToolbar;

    @NonNull
    public final ComposeView srpComposeView;

    @NonNull
    public final ComposeView srpMapComposeView;

    @NonNull
    public final ComposeView srpSplitView;

    @NonNull
    public final View toolbarDropshadow;

    private WidgetHotelResultsBinding(@NonNull View view, @NonNull ViewStub viewStub, @NonNull ComposeView composeView, @NonNull LinearLayout linearLayout, @NonNull SortFilterFloatingActionPill sortFilterFloatingActionPill, @NonNull UDSFloatingLoader uDSFloatingLoader, @NonNull LinearLayout linearLayout2, @NonNull ComposeView composeView2, @NonNull TextView textView, @NonNull UDSLoader uDSLoader, @NonNull View view2, @NonNull TextView textView2, @NonNull StepIndicatorWithPriceWidget stepIndicatorWithPriceWidget, @NonNull HotelResultsInfoWebView hotelResultsInfoWebView, @NonNull ComposeView composeView3, @NonNull ComposeView composeView4, @NonNull ComposeView composeView5, @NonNull ComposeView composeView6, @NonNull View view3) {
        this.rootView = view;
        this.hotelFilterViewStub = viewStub;
        this.hotelPlaybackComponent = composeView;
        this.hotelResults = linearLayout;
        this.hotelResultsFloatingPill = sortFilterFloatingActionPill;
        this.hotelSearchProgressView = uDSFloatingLoader;
        this.mapAreaSearchContainer = linearLayout2;
        this.mapLoadingOverlay = composeView2;
        this.narrowResultPrompt = textView;
        this.progressBar = uDSLoader;
        this.recyclerViewTempBackground = view2;
        this.searchThisAreaPill = textView2;
        this.sharedUiHeaderStepIndicator = stepIndicatorWithPriceWidget;
        this.sortFaqWebView = hotelResultsInfoWebView;
        this.srpComposeToolbar = composeView3;
        this.srpComposeView = composeView4;
        this.srpMapComposeView = composeView5;
        this.srpSplitView = composeView6;
        this.toolbarDropshadow = view3;
    }

    @NonNull
    public static WidgetHotelResultsBinding bind(@NonNull View view) {
        View viewM86554a;
        View viewM86554a2;
        int i14 = C15181R.id.hotel_filter_view_stub;
        ViewStub viewStub = (ViewStub) C29071b.m86554a(view, i14);
        if (viewStub != null) {
            i14 = C15181R.id.hotel_playback_component;
            ComposeView composeView = (ComposeView) C29071b.m86554a(view, i14);
            if (composeView != null) {
                i14 = C15181R.id.hotel_results;
                LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
                if (linearLayout != null) {
                    i14 = C15181R.id.hotel_results_floating_pill;
                    SortFilterFloatingActionPill sortFilterFloatingActionPill = (SortFilterFloatingActionPill) C29071b.m86554a(view, i14);
                    if (sortFilterFloatingActionPill != null) {
                        i14 = C15181R.id.hotel_search_progress_view;
                        UDSFloatingLoader uDSFloatingLoader = (UDSFloatingLoader) C29071b.m86554a(view, i14);
                        if (uDSFloatingLoader != null) {
                            i14 = C15181R.id.map_area_search_container;
                            LinearLayout linearLayout2 = (LinearLayout) C29071b.m86554a(view, i14);
                            if (linearLayout2 != null) {
                                i14 = C15181R.id.map_loading_overlay;
                                ComposeView composeView2 = (ComposeView) C29071b.m86554a(view, i14);
                                if (composeView2 != null) {
                                    i14 = C15181R.id.narrow_result_prompt;
                                    TextView textView = (TextView) C29071b.m86554a(view, i14);
                                    if (textView != null) {
                                        i14 = C15181R.id.progress_bar;
                                        UDSLoader uDSLoader = (UDSLoader) C29071b.m86554a(view, i14);
                                        if (uDSLoader != null && (viewM86554a = C29071b.m86554a(view, (i14 = C15181R.id.recycler_view_temp_background))) != null) {
                                            i14 = C15181R.id.search_this_area_pill;
                                            TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                                            if (textView2 != null) {
                                                i14 = C15181R.id.shared_ui_header_step_indicator;
                                                StepIndicatorWithPriceWidget stepIndicatorWithPriceWidget = (StepIndicatorWithPriceWidget) C29071b.m86554a(view, i14);
                                                if (stepIndicatorWithPriceWidget != null) {
                                                    i14 = C15181R.id.sort_faq_web_view;
                                                    HotelResultsInfoWebView hotelResultsInfoWebView = (HotelResultsInfoWebView) C29071b.m86554a(view, i14);
                                                    if (hotelResultsInfoWebView != null) {
                                                        i14 = C15181R.id.srp_compose_toolbar;
                                                        ComposeView composeView3 = (ComposeView) C29071b.m86554a(view, i14);
                                                        if (composeView3 != null) {
                                                            i14 = C15181R.id.srp_compose_view;
                                                            ComposeView composeView4 = (ComposeView) C29071b.m86554a(view, i14);
                                                            if (composeView4 != null) {
                                                                i14 = C15181R.id.srp_map_compose_view;
                                                                ComposeView composeView5 = (ComposeView) C29071b.m86554a(view, i14);
                                                                if (composeView5 != null) {
                                                                    i14 = C15181R.id.srp_split_view;
                                                                    ComposeView composeView6 = (ComposeView) C29071b.m86554a(view, i14);
                                                                    if (composeView6 != null && (viewM86554a2 = C29071b.m86554a(view, (i14 = C15181R.id.toolbar_dropshadow))) != null) {
                                                                        return new WidgetHotelResultsBinding(view, viewStub, composeView, linearLayout, sortFilterFloatingActionPill, uDSFloatingLoader, linearLayout2, composeView2, textView, uDSLoader, viewM86554a, textView2, stepIndicatorWithPriceWidget, hotelResultsInfoWebView, composeView3, composeView4, composeView5, composeView6, viewM86554a2);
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
    public static WidgetHotelResultsBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C15181R.layout.widget_hotel_results, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
