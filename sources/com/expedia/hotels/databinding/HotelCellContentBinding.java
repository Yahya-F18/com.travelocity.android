package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.egcomponents.badge.BadgeWidget;
import com.expedia.android.design.component.UDSImage;
import com.expedia.android.design.component.UDSLink;
import com.expedia.bookings.androidcommon.trips.TripsFavouriteIcon;
import com.expedia.bookings.widget.FavoriteIcon;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.searchresults.cell.widget.HotelCellAmenities;
import com.expedia.hotels.searchresults.cell.widget.HotelCellDetail;
import com.expedia.hotels.searchresults.cell.widget.HotelCellNameStarAmenityDistance;
import com.expedia.hotels.searchresults.cell.widget.HotelCellPrice;
import com.expedia.hotels.searchresults.cell.widget.HotelCellUrgencyBadge;
import com.p063eg.android.p064ui.components.TextView;
import com.p063eg.android.p064ui.components.UDSBadge;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class HotelCellContentBinding implements InterfaceC29070a {

    @NonNull
    public final View actionDivider;

    @NonNull
    public final Barrier bottomBarrier;

    @NonNull
    public final Guideline centerLine;

    @NonNull
    public final TextView collectStampsLoyaltyMessage;

    @NonNull
    public final LinearLayout earnMessageContainer;

    @NonNull
    public final TextView earnMessaging;

    @NonNull
    public final TextView earnMessagingText;

    @NonNull
    public final ImageView exclusiveTierIcon;

    @NonNull
    public final TextView exclusiveTierMessage;

    @NonNull
    public final LinearLayout exclusiveTierMessageContainer;

    @NonNull
    public final RelativeLayout footer;

    @NonNull
    public final LinearLayout franceBreakfastWifiLegalContainer;

    @NonNull
    public final TextView franceBreakfastWifiLegalTextView;

    @NonNull
    public final HotelCellGuestRatingRecommendTextBinding guestRatingContainer;

    @NonNull
    public final HotelCellAmenities hotelCellAmenities;

    @NonNull
    public final LinearLayout hotelCellBottomLeftDetail;

    @NonNull
    public final HotelCellPrice hotelCellPrice;

    @NonNull
    public final HotelCellDetail hotelCellTopAmenity;

    @NonNull
    public final LinearLayout hotelContentContainer;

    @NonNull
    public final ConstraintLayout hotelContentContainer2;

    @NonNull
    public final FavoriteIcon hotelFavoriteIcon;

    @NonNull
    public final FrameLayout hotelFavoriteTouchTarget;

    @NonNull
    public final HotelCellNameStarAmenityDistance hotelNameStarAmenityDistance;

    @NonNull
    public final UDSLink link;

    @NonNull
    public final ImageView loyaltyMessageIcon;

    @NonNull
    public final LinearLayout messagesContainer;

    @NonNull
    public final ViewStub packageHotelInfoStub;

    @NonNull
    public final TextView pinnedHotelView;

    @NonNull
    public final BadgeWidget primaryBadge;

    @NonNull
    public final UDSImage propertyImage;

    @NonNull
    public final LinearLayout ratingEarnContainer;

    @NonNull
    private final LinearLayout rootView;

    @NonNull
    public final BadgeWidget secondaryBadge;

    @NonNull
    public final UDSBadge sponsoredBadge;

    @NonNull
    public final TextView topAmenityTextView;

    @NonNull
    public final TripsFavouriteIcon tripsFavoriteIcon;

    @NonNull
    public final HotelCellUrgencyBadge urgencyBadge;

    @NonNull
    public final LinearLayout urgentOfferMessageContainer;

    private HotelCellContentBinding(@NonNull LinearLayout linearLayout, @NonNull View view, @NonNull Barrier barrier, @NonNull Guideline guideline, @NonNull TextView textView, @NonNull LinearLayout linearLayout2, @NonNull TextView textView2, @NonNull TextView textView3, @NonNull ImageView imageView, @NonNull TextView textView4, @NonNull LinearLayout linearLayout3, @NonNull RelativeLayout relativeLayout, @NonNull LinearLayout linearLayout4, @NonNull TextView textView5, @NonNull HotelCellGuestRatingRecommendTextBinding hotelCellGuestRatingRecommendTextBinding, @NonNull HotelCellAmenities hotelCellAmenities, @NonNull LinearLayout linearLayout5, @NonNull HotelCellPrice hotelCellPrice, @NonNull HotelCellDetail hotelCellDetail, @NonNull LinearLayout linearLayout6, @NonNull ConstraintLayout constraintLayout, @NonNull FavoriteIcon favoriteIcon, @NonNull FrameLayout frameLayout, @NonNull HotelCellNameStarAmenityDistance hotelCellNameStarAmenityDistance, @NonNull UDSLink uDSLink, @NonNull ImageView imageView2, @NonNull LinearLayout linearLayout7, @NonNull ViewStub viewStub, @NonNull TextView textView6, @NonNull BadgeWidget badgeWidget, @NonNull UDSImage uDSImage, @NonNull LinearLayout linearLayout8, @NonNull BadgeWidget badgeWidget2, @NonNull UDSBadge uDSBadge, @NonNull TextView textView7, @NonNull TripsFavouriteIcon tripsFavouriteIcon, @NonNull HotelCellUrgencyBadge hotelCellUrgencyBadge, @NonNull LinearLayout linearLayout9) {
        this.rootView = linearLayout;
        this.actionDivider = view;
        this.bottomBarrier = barrier;
        this.centerLine = guideline;
        this.collectStampsLoyaltyMessage = textView;
        this.earnMessageContainer = linearLayout2;
        this.earnMessaging = textView2;
        this.earnMessagingText = textView3;
        this.exclusiveTierIcon = imageView;
        this.exclusiveTierMessage = textView4;
        this.exclusiveTierMessageContainer = linearLayout3;
        this.footer = relativeLayout;
        this.franceBreakfastWifiLegalContainer = linearLayout4;
        this.franceBreakfastWifiLegalTextView = textView5;
        this.guestRatingContainer = hotelCellGuestRatingRecommendTextBinding;
        this.hotelCellAmenities = hotelCellAmenities;
        this.hotelCellBottomLeftDetail = linearLayout5;
        this.hotelCellPrice = hotelCellPrice;
        this.hotelCellTopAmenity = hotelCellDetail;
        this.hotelContentContainer = linearLayout6;
        this.hotelContentContainer2 = constraintLayout;
        this.hotelFavoriteIcon = favoriteIcon;
        this.hotelFavoriteTouchTarget = frameLayout;
        this.hotelNameStarAmenityDistance = hotelCellNameStarAmenityDistance;
        this.link = uDSLink;
        this.loyaltyMessageIcon = imageView2;
        this.messagesContainer = linearLayout7;
        this.packageHotelInfoStub = viewStub;
        this.pinnedHotelView = textView6;
        this.primaryBadge = badgeWidget;
        this.propertyImage = uDSImage;
        this.ratingEarnContainer = linearLayout8;
        this.secondaryBadge = badgeWidget2;
        this.sponsoredBadge = uDSBadge;
        this.topAmenityTextView = textView7;
        this.tripsFavoriteIcon = tripsFavouriteIcon;
        this.urgencyBadge = hotelCellUrgencyBadge;
        this.urgentOfferMessageContainer = linearLayout9;
    }

    @NonNull
    public static HotelCellContentBinding bind(@NonNull View view) {
        View viewM86554a;
        int i14 = C15181R.id.action_divider;
        View viewM86554a2 = C29071b.m86554a(view, i14);
        if (viewM86554a2 != null) {
            i14 = C15181R.id.bottom_barrier;
            Barrier barrier = (Barrier) C29071b.m86554a(view, i14);
            if (barrier != null) {
                i14 = C15181R.id.center_line;
                Guideline guideline = (Guideline) C29071b.m86554a(view, i14);
                if (guideline != null) {
                    i14 = C15181R.id.collect_stamps_loyalty_message;
                    TextView textView = (TextView) C29071b.m86554a(view, i14);
                    if (textView != null) {
                        i14 = C15181R.id.earn_message_container;
                        LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
                        if (linearLayout != null) {
                            i14 = C15181R.id.earn_messaging;
                            TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                            if (textView2 != null) {
                                i14 = C15181R.id.earn_messaging_text;
                                TextView textView3 = (TextView) C29071b.m86554a(view, i14);
                                if (textView3 != null) {
                                    i14 = C15181R.id.exclusive_tier_icon;
                                    ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
                                    if (imageView != null) {
                                        i14 = C15181R.id.exclusive_tier_message;
                                        TextView textView4 = (TextView) C29071b.m86554a(view, i14);
                                        if (textView4 != null) {
                                            i14 = C15181R.id.exclusive_tier_message_container;
                                            LinearLayout linearLayout2 = (LinearLayout) C29071b.m86554a(view, i14);
                                            if (linearLayout2 != null) {
                                                i14 = C15181R.id.footer;
                                                RelativeLayout relativeLayout = (RelativeLayout) C29071b.m86554a(view, i14);
                                                if (relativeLayout != null) {
                                                    i14 = C15181R.id.france_breakfast_wifi_legal_container;
                                                    LinearLayout linearLayout3 = (LinearLayout) C29071b.m86554a(view, i14);
                                                    if (linearLayout3 != null) {
                                                        i14 = C15181R.id.france_breakfast_wifi_legal_text_view;
                                                        TextView textView5 = (TextView) C29071b.m86554a(view, i14);
                                                        if (textView5 != null && (viewM86554a = C29071b.m86554a(view, (i14 = C15181R.id.guest_rating_container))) != null) {
                                                            HotelCellGuestRatingRecommendTextBinding hotelCellGuestRatingRecommendTextBindingBind = HotelCellGuestRatingRecommendTextBinding.bind(viewM86554a);
                                                            i14 = C15181R.id.hotel_cell_amenities;
                                                            HotelCellAmenities hotelCellAmenities = (HotelCellAmenities) C29071b.m86554a(view, i14);
                                                            if (hotelCellAmenities != null) {
                                                                i14 = C15181R.id.hotel_cell_bottom_left_detail;
                                                                LinearLayout linearLayout4 = (LinearLayout) C29071b.m86554a(view, i14);
                                                                if (linearLayout4 != null) {
                                                                    i14 = C15181R.id.hotel_cell_price;
                                                                    HotelCellPrice hotelCellPrice = (HotelCellPrice) C29071b.m86554a(view, i14);
                                                                    if (hotelCellPrice != null) {
                                                                        i14 = C15181R.id.hotel_cell_top_amenity;
                                                                        HotelCellDetail hotelCellDetail = (HotelCellDetail) C29071b.m86554a(view, i14);
                                                                        if (hotelCellDetail != null) {
                                                                            i14 = C15181R.id.hotel_content_container;
                                                                            LinearLayout linearLayout5 = (LinearLayout) C29071b.m86554a(view, i14);
                                                                            if (linearLayout5 != null) {
                                                                                i14 = C15181R.id.hotel_content_container_2;
                                                                                ConstraintLayout constraintLayout = (ConstraintLayout) C29071b.m86554a(view, i14);
                                                                                if (constraintLayout != null) {
                                                                                    i14 = C15181R.id.hotel_favorite_icon;
                                                                                    FavoriteIcon favoriteIcon = (FavoriteIcon) C29071b.m86554a(view, i14);
                                                                                    if (favoriteIcon != null) {
                                                                                        i14 = C15181R.id.hotel_favorite_touch_target;
                                                                                        FrameLayout frameLayout = (FrameLayout) C29071b.m86554a(view, i14);
                                                                                        if (frameLayout != null) {
                                                                                            i14 = C15181R.id.hotel_name_star_amenity_distance;
                                                                                            HotelCellNameStarAmenityDistance hotelCellNameStarAmenityDistance = (HotelCellNameStarAmenityDistance) C29071b.m86554a(view, i14);
                                                                                            if (hotelCellNameStarAmenityDistance != null) {
                                                                                                i14 = C15181R.id.link;
                                                                                                UDSLink uDSLink = (UDSLink) C29071b.m86554a(view, i14);
                                                                                                if (uDSLink != null) {
                                                                                                    i14 = C15181R.id.loyalty_message_icon;
                                                                                                    ImageView imageView2 = (ImageView) C29071b.m86554a(view, i14);
                                                                                                    if (imageView2 != null) {
                                                                                                        i14 = C15181R.id.messages_container;
                                                                                                        LinearLayout linearLayout6 = (LinearLayout) C29071b.m86554a(view, i14);
                                                                                                        if (linearLayout6 != null) {
                                                                                                            i14 = C15181R.id.package_hotel_info_stub;
                                                                                                            ViewStub viewStub = (ViewStub) C29071b.m86554a(view, i14);
                                                                                                            if (viewStub != null) {
                                                                                                                i14 = C15181R.id.pinned_hotel_view;
                                                                                                                TextView textView6 = (TextView) C29071b.m86554a(view, i14);
                                                                                                                if (textView6 != null) {
                                                                                                                    i14 = C15181R.id.primary_badge;
                                                                                                                    BadgeWidget badgeWidget = (BadgeWidget) C29071b.m86554a(view, i14);
                                                                                                                    if (badgeWidget != null) {
                                                                                                                        i14 = C15181R.id.propertyImage;
                                                                                                                        UDSImage uDSImage = (UDSImage) C29071b.m86554a(view, i14);
                                                                                                                        if (uDSImage != null) {
                                                                                                                            i14 = C15181R.id.rating_earn_container;
                                                                                                                            LinearLayout linearLayout7 = (LinearLayout) C29071b.m86554a(view, i14);
                                                                                                                            if (linearLayout7 != null) {
                                                                                                                                i14 = C15181R.id.secondary_badge;
                                                                                                                                BadgeWidget badgeWidget2 = (BadgeWidget) C29071b.m86554a(view, i14);
                                                                                                                                if (badgeWidget2 != null) {
                                                                                                                                    i14 = C15181R.id.sponsored_badge;
                                                                                                                                    UDSBadge uDSBadge = (UDSBadge) C29071b.m86554a(view, i14);
                                                                                                                                    if (uDSBadge != null) {
                                                                                                                                        i14 = C15181R.id.top_amenity_text_view;
                                                                                                                                        TextView textView7 = (TextView) C29071b.m86554a(view, i14);
                                                                                                                                        if (textView7 != null) {
                                                                                                                                            i14 = C15181R.id.trips_favorite_icon;
                                                                                                                                            TripsFavouriteIcon tripsFavouriteIcon = (TripsFavouriteIcon) C29071b.m86554a(view, i14);
                                                                                                                                            if (tripsFavouriteIcon != null) {
                                                                                                                                                i14 = C15181R.id.urgency_badge;
                                                                                                                                                HotelCellUrgencyBadge hotelCellUrgencyBadge = (HotelCellUrgencyBadge) C29071b.m86554a(view, i14);
                                                                                                                                                if (hotelCellUrgencyBadge != null) {
                                                                                                                                                    i14 = C15181R.id.urgent_offer_message_container;
                                                                                                                                                    LinearLayout linearLayout8 = (LinearLayout) C29071b.m86554a(view, i14);
                                                                                                                                                    if (linearLayout8 != null) {
                                                                                                                                                        return new HotelCellContentBinding((LinearLayout) view, viewM86554a2, barrier, guideline, textView, linearLayout, textView2, textView3, imageView, textView4, linearLayout2, relativeLayout, linearLayout3, textView5, hotelCellGuestRatingRecommendTextBindingBind, hotelCellAmenities, linearLayout4, hotelCellPrice, hotelCellDetail, linearLayout5, constraintLayout, favoriteIcon, frameLayout, hotelCellNameStarAmenityDistance, uDSLink, imageView2, linearLayout6, viewStub, textView6, badgeWidget, uDSImage, linearLayout7, badgeWidget2, uDSBadge, textView7, tripsFavouriteIcon, hotelCellUrgencyBadge, linearLayout8);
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
    public static HotelCellContentBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static HotelCellContentBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C15181R.layout.hotel_cell_content, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
