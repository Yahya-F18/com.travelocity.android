package com.expedia.bookings.itin.confirmation.hotel;

import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.expedia.bookings.itin.confirmation.hotel.HotelItinConfirmationTimingInfoViewModelImpl;
import com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel;
import com.expedia.bookings.itin.tripstore.data.HotelPropertyInfo;
import com.expedia.bookings.itin.tripstore.data.HotelRoom;
import com.expedia.bookings.itin.tripstore.data.ItinHotel;
import com.expedia.bookings.itin.tripstore.data.ItinTime;
import com.expedia.bookings.itin.tripstore.data.TimePolicy;
import com.expedia.bookings.utils.Constants;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelItinConfirmationTimingInfoViewModelImpl.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\r\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u00104\u001a\u00020\u000bH\u0016J \u00105\u001a\u00020\n2\u0006\u00106\u001a\u00020#2\u0006\u00107\u001a\u00020#2\u0006\u0010\u0002\u001a\u00020\u0003H\u0002J \u00108\u001a\u00020\n2\u0006\u00109\u001a\u00020\n2\u0006\u0010:\u001a\u00020#2\u0006\u0010;\u001a\u00020\nH\u0002J\u0018\u0010<\u001a\u00020\n2\u0006\u00109\u001a\u00020\n2\u0006\u0010;\u001a\u00020\nH\u0002R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR&\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR&\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR&\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000fR&\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000fR&\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\r\"\u0004\b\u001e\u0010\u000fR&\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\r\"\u0004\b!\u0010\u000fR&\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020#\u0012\u0004\u0012\u00020\u000b0\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\r\"\u0004\b%\u0010\u000fR&\u0010&\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\r\"\u0004\b(\u0010\u000fR&\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\r\"\u0004\b+\u0010\u000fR&\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\r\"\u0004\b.\u0010\u000fR\u0010\u0010/\u001a\u0004\u0018\u000100X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00101\u001a\u0004\u0018\u000100X\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00102\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000R\u0010\u00103\u001a\u0004\u0018\u00010\nX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006="}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/hotel/HotelItinConfirmationTimingInfoViewModelImpl;", "Lcom/expedia/bookings/itin/confirmation/timingInfo/ItinConfirmationTimingInfoViewModel;", Constants.PRODUCT_HOTEL, "Lcom/expedia/bookings/itin/tripstore/data/ItinHotel;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "<init>", "(Lcom/expedia/bookings/itin/tripstore/data/ItinHotel;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "setStartDate", "Lkotlin/Function1;", "", "", "getSetStartDate", "()Lkotlin/jvm/functions/Function1;", "setSetStartDate", "(Lkotlin/jvm/functions/Function1;)V", "setEndDate", "getSetEndDate", "setSetEndDate", "setEndTime", "getSetEndTime", "setSetEndTime", "setStartTime", "getSetStartTime", "setSetStartTime", "setStartTitle", "getSetStartTitle", "setSetStartTitle", "setEndTitle", "getSetEndTitle", "setSetEndTitle", "setBookingInfoText", "getSetBookingInfoText", "setSetBookingInfoText", "setEndDateTextColor", "", "getSetEndDateTextColor", "setSetEndDateTextColor", "setEndTimeAuxillaryText", "getSetEndTimeAuxillaryText", "setSetEndTimeAuxillaryText", "setEndTimeAuxillaryTextContDesc", "getSetEndTimeAuxillaryTextContDesc", "setSetEndTimeAuxillaryTextContDesc", "setHeaderText", "getSetHeaderText", "setSetHeaderText", "checkInDate", "Lcom/expedia/bookings/itin/tripstore/data/ItinTime;", "checkOutDate", "checkInTime", "checkOutTime", "bindView", "getBookingString", "numberOfNights", "travelers", "getNightsRoomsTravelersString", "numberOfNightsText", "numberOfRooms", "numberOfTravelersText", "getNightsAndTravelersString", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class HotelItinConfirmationTimingInfoViewModelImpl implements ItinConfirmationTimingInfoViewModel {
    public static final int $stable = 8;
    private final ItinTime checkInDate;
    private final String checkInTime;
    private final ItinTime checkOutDate;
    private final String checkOutTime;
    private final ItinHotel hotel;

    @NotNull
    private Function1<? super String, Unit> setBookingInfoText;

    @NotNull
    private Function1<? super String, Unit> setEndDate;

    @NotNull
    private Function1<? super Integer, Unit> setEndDateTextColor;

    @NotNull
    private Function1<? super String, Unit> setEndTime;

    @NotNull
    private Function1<? super String, Unit> setEndTimeAuxillaryText;

    @NotNull
    private Function1<? super String, Unit> setEndTimeAuxillaryTextContDesc;

    @NotNull
    private Function1<? super String, Unit> setEndTitle;

    @NotNull
    private Function1<? super String, Unit> setHeaderText;

    @NotNull
    private Function1<? super String, Unit> setStartDate;

    @NotNull
    private Function1<? super String, Unit> setStartTime;

    @NotNull
    private Function1<? super String, Unit> setStartTitle;

    @NotNull
    private final StringSource stringSource;

    public HotelItinConfirmationTimingInfoViewModelImpl(ItinHotel itinHotel, @NotNull StringSource stringSource) {
        HotelPropertyInfo hotelPropertyInfo;
        TimePolicy checkOutTimePolicy;
        HotelPropertyInfo hotelPropertyInfo2;
        TimePolicy checkInStartTimePolicy;
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.hotel = itinHotel;
        this.stringSource = stringSource;
        this.setStartDate = new Function1() { // from class: q63.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HotelItinConfirmationTimingInfoViewModelImpl.setStartDate$lambda$0((String) obj);
            }
        };
        this.setEndDate = new Function1() { // from class: q63.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HotelItinConfirmationTimingInfoViewModelImpl.setEndDate$lambda$1((String) obj);
            }
        };
        this.setEndTime = new Function1() { // from class: q63.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HotelItinConfirmationTimingInfoViewModelImpl.setEndTime$lambda$2((String) obj);
            }
        };
        this.setStartTime = new Function1() { // from class: q63.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HotelItinConfirmationTimingInfoViewModelImpl.setStartTime$lambda$3((String) obj);
            }
        };
        this.setStartTitle = new Function1() { // from class: q63.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HotelItinConfirmationTimingInfoViewModelImpl.setStartTitle$lambda$4((String) obj);
            }
        };
        this.setEndTitle = new Function1() { // from class: q63.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HotelItinConfirmationTimingInfoViewModelImpl.setEndTitle$lambda$5((String) obj);
            }
        };
        this.setBookingInfoText = new Function1() { // from class: q63.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HotelItinConfirmationTimingInfoViewModelImpl.setBookingInfoText$lambda$6((String) obj);
            }
        };
        this.setEndDateTextColor = new Function1() { // from class: q63.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HotelItinConfirmationTimingInfoViewModelImpl.setEndDateTextColor$lambda$7(((Integer) obj).intValue());
            }
        };
        this.setEndTimeAuxillaryText = new Function1() { // from class: q63.l
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HotelItinConfirmationTimingInfoViewModelImpl.setEndTimeAuxillaryText$lambda$8((String) obj);
            }
        };
        this.setEndTimeAuxillaryTextContDesc = new Function1() { // from class: q63.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HotelItinConfirmationTimingInfoViewModelImpl.setEndTimeAuxillaryTextContDesc$lambda$9((String) obj);
            }
        };
        this.setHeaderText = new Function1() { // from class: q63.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return HotelItinConfirmationTimingInfoViewModelImpl.setHeaderText$lambda$10((String) obj);
            }
        };
        String value = null;
        this.checkInDate = itinHotel != null ? itinHotel.getCheckInDateTime() : null;
        this.checkOutDate = itinHotel != null ? itinHotel.getCheckOutDateTime() : null;
        this.checkInTime = (itinHotel == null || (hotelPropertyInfo2 = itinHotel.getHotelPropertyInfo()) == null || (checkInStartTimePolicy = hotelPropertyInfo2.getCheckInStartTimePolicy()) == null) ? null : checkInStartTimePolicy.getValue();
        if (itinHotel != null && (hotelPropertyInfo = itinHotel.getHotelPropertyInfo()) != null && (checkOutTimePolicy = hotelPropertyInfo.getCheckOutTimePolicy()) != null) {
            value = checkOutTimePolicy.getValue();
        }
        this.checkOutTime = value;
    }

    private final String getBookingString(int numberOfNights, int travelers, ItinHotel hotel) {
        String strFetchQuantityString = this.stringSource.fetchQuantityString(C9867R.plurals.itin_number_of_nights_TEMPLATE, numberOfNights, Integer.valueOf(numberOfNights));
        String strFetchQuantityString2 = this.stringSource.fetchQuantityString(C9867R.plurals.itin_number_of_travelers_TEMPLATE, travelers, Integer.valueOf(travelers));
        List<HotelRoom> rooms = hotel.getRooms();
        int size = rooms != null ? rooms.size() : 0;
        return size > 1 ? getNightsRoomsTravelersString(strFetchQuantityString, size, strFetchQuantityString2) : getNightsAndTravelersString(strFetchQuantityString, strFetchQuantityString2);
    }

    private final String getNightsAndTravelersString(String numberOfNightsText, String numberOfTravelersText) {
        return this.stringSource.fetchWithPhrase(C9867R.string.itin_confirmation_number_of_nights_and_travelers_TEMPLATE, C41077t.m123594n(TuplesKt.m122991a("nights", numberOfNightsText), TuplesKt.m122991a("travelers", numberOfTravelersText)));
    }

    private final String getNightsRoomsTravelersString(String numberOfNightsText, int numberOfRooms, String numberOfTravelersText) {
        return this.stringSource.fetchWithPhrase(C9867R.string.itin_confirmation_number_of_nights_rooms_and_travelers_TEMPLATE, C41077t.m123594n(TuplesKt.m122991a("nights", numberOfNightsText), TuplesKt.m122991a(ShareLogConstants.ROOMS, this.stringSource.fetchQuantityString(C9867R.plurals.itin_number_of_rooms_TEMPLATE, numberOfRooms, Integer.valueOf(numberOfRooms))), TuplesKt.m122991a("travelers", numberOfTravelersText)));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setBookingInfoText$lambda$6(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setEndDate$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setEndDateTextColor$lambda$7(int i14) {
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setEndTime$lambda$2(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setEndTimeAuxillaryText$lambda$8(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setEndTimeAuxillaryTextContDesc$lambda$9(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setEndTitle$lambda$5(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setHeaderText$lambda$10(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setStartDate$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setStartTime$lambda$3(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setStartTitle$lambda$4(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    @Override // com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel
    public void bindView() {
        String localizedFullDate;
        String localizedFullDate2;
        ItinTime itinTime = this.checkInDate;
        if (itinTime != null && (localizedFullDate2 = itinTime.getLocalizedFullDate()) != null) {
            getSetStartDate().invoke(localizedFullDate2);
        }
        String str = this.checkInTime;
        if (str != null) {
            getSetStartTime().invoke(str);
        }
        ItinTime itinTime2 = this.checkOutDate;
        if (itinTime2 != null && (localizedFullDate = itinTime2.getLocalizedFullDate()) != null) {
            getSetEndDate().invoke(localizedFullDate);
        }
        String str2 = this.checkOutTime;
        if (str2 != null) {
            getSetEndTime().invoke(str2);
        }
        getSetStartTitle().invoke(this.stringSource.fetch(C9867R.string.itin_confirmation_check_in_text));
        getSetEndTitle().invoke(this.stringSource.fetch(C9867R.string.itin_confirmation_check_out_text));
        ItinHotel itinHotel = this.hotel;
        if (itinHotel != null) {
            String numberOfNights = itinHotel.getNumberOfNights();
            Integer numValueOf = numberOfNights != null ? Integer.valueOf(Integer.parseInt(numberOfNights)) : null;
            int travelerCount = this.hotel.getTravelerCount();
            if (travelerCount <= 0 || numValueOf == null) {
                return;
            }
            getSetBookingInfoText().invoke(getBookingString(numValueOf.intValue(), travelerCount, itinHotel));
        }
    }

    @Override // com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel
    @NotNull
    public Function1<String, Unit> getSetBookingInfoText() {
        return this.setBookingInfoText;
    }

    @Override // com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel
    @NotNull
    public Function1<String, Unit> getSetEndDate() {
        return this.setEndDate;
    }

    @Override // com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel
    @NotNull
    public Function1<Integer, Unit> getSetEndDateTextColor() {
        return this.setEndDateTextColor;
    }

    @Override // com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel
    @NotNull
    public Function1<String, Unit> getSetEndTime() {
        return this.setEndTime;
    }

    @Override // com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel
    @NotNull
    public Function1<String, Unit> getSetEndTimeAuxillaryText() {
        return this.setEndTimeAuxillaryText;
    }

    @Override // com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel
    @NotNull
    public Function1<String, Unit> getSetEndTimeAuxillaryTextContDesc() {
        return this.setEndTimeAuxillaryTextContDesc;
    }

    @Override // com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel
    @NotNull
    public Function1<String, Unit> getSetEndTitle() {
        return this.setEndTitle;
    }

    @Override // com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel
    @NotNull
    public Function1<String, Unit> getSetHeaderText() {
        return this.setHeaderText;
    }

    @Override // com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel
    @NotNull
    public Function1<String, Unit> getSetStartDate() {
        return this.setStartDate;
    }

    @Override // com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel
    @NotNull
    public Function1<String, Unit> getSetStartTime() {
        return this.setStartTime;
    }

    @Override // com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel
    @NotNull
    public Function1<String, Unit> getSetStartTitle() {
        return this.setStartTitle;
    }

    @Override // com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel
    public void setSetBookingInfoText(@NotNull Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.setBookingInfoText = function1;
    }

    @Override // com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel
    public void setSetEndDate(@NotNull Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.setEndDate = function1;
    }

    @Override // com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel
    public void setSetEndDateTextColor(@NotNull Function1<? super Integer, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.setEndDateTextColor = function1;
    }

    @Override // com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel
    public void setSetEndTime(@NotNull Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.setEndTime = function1;
    }

    @Override // com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel
    public void setSetEndTimeAuxillaryText(@NotNull Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.setEndTimeAuxillaryText = function1;
    }

    @Override // com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel
    public void setSetEndTimeAuxillaryTextContDesc(@NotNull Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.setEndTimeAuxillaryTextContDesc = function1;
    }

    @Override // com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel
    public void setSetEndTitle(@NotNull Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.setEndTitle = function1;
    }

    @Override // com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel
    public void setSetHeaderText(@NotNull Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.setHeaderText = function1;
    }

    @Override // com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel
    public void setSetStartDate(@NotNull Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.setStartDate = function1;
    }

    @Override // com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel
    public void setSetStartTime(@NotNull Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.setStartTime = function1;
    }

    @Override // com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel
    public void setSetStartTitle(@NotNull Function1<? super String, Unit> function1) {
        Intrinsics.checkNotNullParameter(function1, "<set-?>");
        this.setStartTitle = function1;
    }
}
