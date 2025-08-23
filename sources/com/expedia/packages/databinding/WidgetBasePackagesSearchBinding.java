package com.expedia.packages.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.core.widget.NestedScrollView;
import androidx.viewpager.widget.ViewPager;
import com.expedia.android.design.component.UDSButton;
import com.expedia.android.design.component.UDSTabs;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.bookings.androidcommon.calendar.CalendarWidgetV2;
import com.expedia.bookings.androidcommon.search.suggestion.SearchSuggestionPresenter;
import com.expedia.packages.C16389R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.input.UDSFormField;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes6.dex */
public final class WidgetBasePackagesSearchBinding implements InterfaceC29070a {

    @NonNull
    public final FrameLayout buttonContainer;

    @NonNull
    public final CalendarWidgetV2 calendarCard;

    @NonNull
    public final ViewStub carDriverAgeStub;

    @NonNull
    public final UDSFormField destinationCard;

    @NonNull
    public final ViewStub hotelPartialDatesStub;

    @NonNull
    public final LinearLayout mainContainer;

    @NonNull
    public final ViewStub multiRoomTravelerWidgetStub;

    @NonNull
    public final UDSFormField originCard;

    @NonNull
    public final ViewStub recentSearchWidgetStub;

    @NonNull
    private final View rootView;

    @NonNull
    public final NestedScrollView scrollView;

    @NonNull
    public final UDSButton searchBtn;

    @NonNull
    public final LinearLayout searchContainer;

    @NonNull
    public final SearchSuggestionPresenter searchSuggestionPresenter;

    @NonNull
    public final UDSToolbar searchToolbar;

    @NonNull
    public final UDSTabs tabLayout;

    @NonNull
    public final ViewPager viewpager;

    @NonNull
    public final ViewStub widgetTravelerAndCabinClasStub;

    private WidgetBasePackagesSearchBinding(@NonNull View view, @NonNull FrameLayout frameLayout, @NonNull CalendarWidgetV2 calendarWidgetV2, @NonNull ViewStub viewStub, @NonNull UDSFormField uDSFormField, @NonNull ViewStub viewStub2, @NonNull LinearLayout linearLayout, @NonNull ViewStub viewStub3, @NonNull UDSFormField uDSFormField2, @NonNull ViewStub viewStub4, @NonNull NestedScrollView nestedScrollView, @NonNull UDSButton uDSButton, @NonNull LinearLayout linearLayout2, @NonNull SearchSuggestionPresenter searchSuggestionPresenter, @NonNull UDSToolbar uDSToolbar, @NonNull UDSTabs uDSTabs, @NonNull ViewPager viewPager, @NonNull ViewStub viewStub5) {
        this.rootView = view;
        this.buttonContainer = frameLayout;
        this.calendarCard = calendarWidgetV2;
        this.carDriverAgeStub = viewStub;
        this.destinationCard = uDSFormField;
        this.hotelPartialDatesStub = viewStub2;
        this.mainContainer = linearLayout;
        this.multiRoomTravelerWidgetStub = viewStub3;
        this.originCard = uDSFormField2;
        this.recentSearchWidgetStub = viewStub4;
        this.scrollView = nestedScrollView;
        this.searchBtn = uDSButton;
        this.searchContainer = linearLayout2;
        this.searchSuggestionPresenter = searchSuggestionPresenter;
        this.searchToolbar = uDSToolbar;
        this.tabLayout = uDSTabs;
        this.viewpager = viewPager;
        this.widgetTravelerAndCabinClasStub = viewStub5;
    }

    @NonNull
    public static WidgetBasePackagesSearchBinding bind(@NonNull View view) {
        int i14 = C16389R.id.button_container;
        FrameLayout frameLayout = (FrameLayout) C29071b.m86554a(view, i14);
        if (frameLayout != null) {
            i14 = C16389R.id.calendar_card;
            CalendarWidgetV2 calendarWidgetV2 = (CalendarWidgetV2) C29071b.m86554a(view, i14);
            if (calendarWidgetV2 != null) {
                i14 = C16389R.id.car_driver_age_stub;
                ViewStub viewStub = (ViewStub) C29071b.m86554a(view, i14);
                if (viewStub != null) {
                    i14 = C16389R.id.destination_card;
                    UDSFormField uDSFormField = (UDSFormField) C29071b.m86554a(view, i14);
                    if (uDSFormField != null) {
                        i14 = C16389R.id.hotel_partial_dates_stub;
                        ViewStub viewStub2 = (ViewStub) C29071b.m86554a(view, i14);
                        if (viewStub2 != null) {
                            i14 = C16389R.id.main_container;
                            LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
                            if (linearLayout != null) {
                                i14 = C16389R.id.multi_room_traveler_widget_stub;
                                ViewStub viewStub3 = (ViewStub) C29071b.m86554a(view, i14);
                                if (viewStub3 != null) {
                                    i14 = C16389R.id.origin_card;
                                    UDSFormField uDSFormField2 = (UDSFormField) C29071b.m86554a(view, i14);
                                    if (uDSFormField2 != null) {
                                        i14 = C16389R.id.recent_search_widget_stub;
                                        ViewStub viewStub4 = (ViewStub) C29071b.m86554a(view, i14);
                                        if (viewStub4 != null) {
                                            i14 = C16389R.id.scrollView;
                                            NestedScrollView nestedScrollView = (NestedScrollView) C29071b.m86554a(view, i14);
                                            if (nestedScrollView != null) {
                                                i14 = C16389R.id.search_btn;
                                                UDSButton uDSButton = (UDSButton) C29071b.m86554a(view, i14);
                                                if (uDSButton != null) {
                                                    i14 = C16389R.id.search_container;
                                                    LinearLayout linearLayout2 = (LinearLayout) C29071b.m86554a(view, i14);
                                                    if (linearLayout2 != null) {
                                                        i14 = C16389R.id.search_suggestion_presenter;
                                                        SearchSuggestionPresenter searchSuggestionPresenter = (SearchSuggestionPresenter) C29071b.m86554a(view, i14);
                                                        if (searchSuggestionPresenter != null) {
                                                            i14 = C16389R.id.search_toolbar;
                                                            UDSToolbar uDSToolbar = (UDSToolbar) C29071b.m86554a(view, i14);
                                                            if (uDSToolbar != null) {
                                                                i14 = C16389R.id.tab_layout;
                                                                UDSTabs uDSTabs = (UDSTabs) C29071b.m86554a(view, i14);
                                                                if (uDSTabs != null) {
                                                                    i14 = C16389R.id.viewpager;
                                                                    ViewPager viewPager = (ViewPager) C29071b.m86554a(view, i14);
                                                                    if (viewPager != null) {
                                                                        i14 = C16389R.id.widget_traveler_and_cabin_clas_stub;
                                                                        ViewStub viewStub5 = (ViewStub) C29071b.m86554a(view, i14);
                                                                        if (viewStub5 != null) {
                                                                            return new WidgetBasePackagesSearchBinding(view, frameLayout, calendarWidgetV2, viewStub, uDSFormField, viewStub2, linearLayout, viewStub3, uDSFormField2, viewStub4, nestedScrollView, uDSButton, linearLayout2, searchSuggestionPresenter, uDSToolbar, uDSTabs, viewPager, viewStub5);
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
    public static WidgetBasePackagesSearchBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C16389R.layout.widget_base_packages_search, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
