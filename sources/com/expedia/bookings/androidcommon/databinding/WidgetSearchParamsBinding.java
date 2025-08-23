package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.core.widget.NestedScrollView;
import com.expedia.android.design.component.UDSButton;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.calendar.CalendarWidgetV2;
import com.expedia.bookings.androidcommon.search.suggestion.SearchSuggestionPresenter;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.input.UDSFormField;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class WidgetSearchParamsBinding implements InterfaceC29070a {

    @NonNull
    public final CalendarWidgetV2 calendarCard;

    @NonNull
    public final UDSFormField destinationCard;

    @NonNull
    public final LinearLayout mainContainer;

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

    private WidgetSearchParamsBinding(@NonNull View view, @NonNull CalendarWidgetV2 calendarWidgetV2, @NonNull UDSFormField uDSFormField, @NonNull LinearLayout linearLayout, @NonNull NestedScrollView nestedScrollView, @NonNull UDSButton uDSButton, @NonNull LinearLayout linearLayout2, @NonNull SearchSuggestionPresenter searchSuggestionPresenter, @NonNull UDSToolbar uDSToolbar) {
        this.rootView = view;
        this.calendarCard = calendarWidgetV2;
        this.destinationCard = uDSFormField;
        this.mainContainer = linearLayout;
        this.scrollView = nestedScrollView;
        this.searchBtn = uDSButton;
        this.searchContainer = linearLayout2;
        this.searchSuggestionPresenter = searchSuggestionPresenter;
        this.searchToolbar = uDSToolbar;
    }

    @NonNull
    public static WidgetSearchParamsBinding bind(@NonNull View view) {
        int i14 = C10001R.id.calendar_card;
        CalendarWidgetV2 calendarWidgetV2 = (CalendarWidgetV2) C29071b.m86554a(view, i14);
        if (calendarWidgetV2 != null) {
            i14 = C10001R.id.destination_card;
            UDSFormField uDSFormField = (UDSFormField) C29071b.m86554a(view, i14);
            if (uDSFormField != null) {
                i14 = C10001R.id.main_container;
                LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
                if (linearLayout != null) {
                    i14 = C10001R.id.scrollView;
                    NestedScrollView nestedScrollView = (NestedScrollView) C29071b.m86554a(view, i14);
                    if (nestedScrollView != null) {
                        i14 = C10001R.id.search_btn;
                        UDSButton uDSButton = (UDSButton) C29071b.m86554a(view, i14);
                        if (uDSButton != null) {
                            i14 = C10001R.id.search_container;
                            LinearLayout linearLayout2 = (LinearLayout) C29071b.m86554a(view, i14);
                            if (linearLayout2 != null) {
                                i14 = C10001R.id.search_suggestion_presenter;
                                SearchSuggestionPresenter searchSuggestionPresenter = (SearchSuggestionPresenter) C29071b.m86554a(view, i14);
                                if (searchSuggestionPresenter != null) {
                                    i14 = C10001R.id.search_toolbar;
                                    UDSToolbar uDSToolbar = (UDSToolbar) C29071b.m86554a(view, i14);
                                    if (uDSToolbar != null) {
                                        return new WidgetSearchParamsBinding(view, calendarWidgetV2, uDSFormField, linearLayout, nestedScrollView, uDSButton, linearLayout2, searchSuggestionPresenter, uDSToolbar);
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
    public static WidgetSearchParamsBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C10001R.layout.widget_search_params, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
