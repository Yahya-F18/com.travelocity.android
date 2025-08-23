package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.bookings.androidcommon.loading.LoadingOverlayWidget;
import com.expedia.bookings.androidcommon.search.suggestion.SearchSuggestionPresenter;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.infosite.details.HotelDetailView;
import com.expedia.hotels.infosite.details.content.roomOffers.information.RoomInformationWidget;
import com.expedia.hotels.infosite.details.map.HotelDetailSharedUIMapView;
import com.expedia.hotels.infosite.details.vipinfo.VIPAccessInfoWidget;
import com.expedia.hotels.infosite.paylater.view.PayLaterInfoWidget;
import com.expedia.hotels.widget.SpecialNoticeWidget;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class WidgetHotelDetailPresenterBinding implements InterfaceC29070a {

    @NonNull
    public final HotelDetailView hotelDetail;

    @NonNull
    public final SpecialNoticeWidget hotelDetailDesc;

    @NonNull
    public final HotelDetailSharedUIMapView hotelDetailMapView;

    @NonNull
    public final LoadingOverlayWidget hotelDetailsLoadingOverlay;

    @NonNull
    public final PayLaterInfoWidget hotelPayLaterInfo;

    @NonNull
    public final VIPAccessInfoWidget hotelVipAccessInfo;

    @NonNull
    public final RoomInformationWidget roomInfo;

    @NonNull
    public final LinearLayout roomInfoAbs;

    @NonNull
    private final View rootView;

    @NonNull
    public final SearchSuggestionPresenter searchSuggestionPresenter;

    private WidgetHotelDetailPresenterBinding(@NonNull View view, @NonNull HotelDetailView hotelDetailView, @NonNull SpecialNoticeWidget specialNoticeWidget, @NonNull HotelDetailSharedUIMapView hotelDetailSharedUIMapView, @NonNull LoadingOverlayWidget loadingOverlayWidget, @NonNull PayLaterInfoWidget payLaterInfoWidget, @NonNull VIPAccessInfoWidget vIPAccessInfoWidget, @NonNull RoomInformationWidget roomInformationWidget, @NonNull LinearLayout linearLayout, @NonNull SearchSuggestionPresenter searchSuggestionPresenter) {
        this.rootView = view;
        this.hotelDetail = hotelDetailView;
        this.hotelDetailDesc = specialNoticeWidget;
        this.hotelDetailMapView = hotelDetailSharedUIMapView;
        this.hotelDetailsLoadingOverlay = loadingOverlayWidget;
        this.hotelPayLaterInfo = payLaterInfoWidget;
        this.hotelVipAccessInfo = vIPAccessInfoWidget;
        this.roomInfo = roomInformationWidget;
        this.roomInfoAbs = linearLayout;
        this.searchSuggestionPresenter = searchSuggestionPresenter;
    }

    @NonNull
    public static WidgetHotelDetailPresenterBinding bind(@NonNull View view) {
        int i14 = C15181R.id.hotel_detail;
        HotelDetailView hotelDetailView = (HotelDetailView) C29071b.m86554a(view, i14);
        if (hotelDetailView != null) {
            i14 = C15181R.id.hotel_detail_desc;
            SpecialNoticeWidget specialNoticeWidget = (SpecialNoticeWidget) C29071b.m86554a(view, i14);
            if (specialNoticeWidget != null) {
                i14 = C15181R.id.hotel_detail_map_view;
                HotelDetailSharedUIMapView hotelDetailSharedUIMapView = (HotelDetailSharedUIMapView) C29071b.m86554a(view, i14);
                if (hotelDetailSharedUIMapView != null) {
                    i14 = C15181R.id.hotel_details_loading_overlay;
                    LoadingOverlayWidget loadingOverlayWidget = (LoadingOverlayWidget) C29071b.m86554a(view, i14);
                    if (loadingOverlayWidget != null) {
                        i14 = C15181R.id.hotel_pay_later_info;
                        PayLaterInfoWidget payLaterInfoWidget = (PayLaterInfoWidget) C29071b.m86554a(view, i14);
                        if (payLaterInfoWidget != null) {
                            i14 = C15181R.id.hotel_vip_access_info;
                            VIPAccessInfoWidget vIPAccessInfoWidget = (VIPAccessInfoWidget) C29071b.m86554a(view, i14);
                            if (vIPAccessInfoWidget != null) {
                                i14 = C15181R.id.room_info;
                                RoomInformationWidget roomInformationWidget = (RoomInformationWidget) C29071b.m86554a(view, i14);
                                if (roomInformationWidget != null) {
                                    i14 = C15181R.id.room_info_abs;
                                    LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
                                    if (linearLayout != null) {
                                        i14 = C15181R.id.search_suggestion_presenter;
                                        SearchSuggestionPresenter searchSuggestionPresenter = (SearchSuggestionPresenter) C29071b.m86554a(view, i14);
                                        if (searchSuggestionPresenter != null) {
                                            return new WidgetHotelDetailPresenterBinding(view, hotelDetailView, specialNoticeWidget, hotelDetailSharedUIMapView, loadingOverlayWidget, payLaterInfoWidget, vIPAccessInfoWidget, roomInformationWidget, linearLayout, searchSuggestionPresenter);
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
    public static WidgetHotelDetailPresenterBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C15181R.layout.widget_hotel_detail_presenter, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
