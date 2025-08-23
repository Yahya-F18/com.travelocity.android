package com.expedia.bookings.itin.confirmation.car;

import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.itin.confirmation.timingInfo.ItinConfirmationTimingInfoViewModel;
import com.expedia.bookings.itin.tripstore.data.CarCategory;
import com.expedia.bookings.itin.tripstore.data.ItinCar;
import com.expedia.bookings.itin.tripstore.data.ItinTime;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarItinConfirmationTimingInfoViewModelImpl.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u000b\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010/\u001a\u00020\u000bH\u0016J\n\u00100\u001a\u0004\u0018\u00010\nH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R&\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u000fR&\u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0011\u0010\r\"\u0004\b\u0012\u0010\u000fR&\u0010\u0013\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\r\"\u0004\b\u0015\u0010\u000fR&\u0010\u0016\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\r\"\u0004\b\u0018\u0010\u000fR&\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\r\"\u0004\b\u001b\u0010\u000fR&\u0010\u001c\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001d\u0010\r\"\u0004\b\u001e\u0010\u000fR&\u0010\u001f\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b \u0010\r\"\u0004\b!\u0010\u000fR&\u0010\"\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\r\"\u0004\b$\u0010\u000fR&\u0010%\u001a\u000e\u0012\u0004\u0012\u00020&\u0012\u0004\u0012\u00020\u000b0\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b'\u0010\r\"\u0004\b(\u0010\u000fR&\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\r\"\u0004\b+\u0010\u000fR&\u0010,\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u000b0\tX\u0096\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b-\u0010\r\"\u0004\b.\u0010\u000f¨\u00061"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/car/CarItinConfirmationTimingInfoViewModelImpl;", "Lcom/expedia/bookings/itin/confirmation/timingInfo/ItinConfirmationTimingInfoViewModel;", "car", "Lcom/expedia/bookings/itin/tripstore/data/ItinCar;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "<init>", "(Lcom/expedia/bookings/itin/tripstore/data/ItinCar;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "setStartDate", "Lkotlin/Function1;", "", "", "getSetStartDate", "()Lkotlin/jvm/functions/Function1;", "setSetStartDate", "(Lkotlin/jvm/functions/Function1;)V", "setEndDate", "getSetEndDate", "setSetEndDate", "setStartTime", "getSetStartTime", "setSetStartTime", "setEndTime", "getSetEndTime", "setSetEndTime", "setStartTitle", "getSetStartTitle", "setSetStartTitle", "setEndTitle", "getSetEndTitle", "setSetEndTitle", "setHeaderText", "getSetHeaderText", "setSetHeaderText", "setBookingInfoText", "getSetBookingInfoText", "setSetBookingInfoText", "setEndDateTextColor", "", "getSetEndDateTextColor", "setSetEndDateTextColor", "setEndTimeAuxillaryText", "getSetEndTimeAuxillaryText", "setSetEndTimeAuxillaryText", "setEndTimeAuxillaryTextContDesc", "getSetEndTimeAuxillaryTextContDesc", "setSetEndTimeAuxillaryTextContDesc", "bindView", "getBookingInfoText", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CarItinConfirmationTimingInfoViewModelImpl implements ItinConfirmationTimingInfoViewModel {
    public static final int $stable = 8;

    @NotNull
    private final ItinCar car;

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

    public CarItinConfirmationTimingInfoViewModelImpl(@NotNull ItinCar car, @NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(car, "car");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.car = car;
        this.stringSource = stringSource;
        this.setStartDate = new Function1() { // from class: com.expedia.bookings.itin.confirmation.car.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarItinConfirmationTimingInfoViewModelImpl.setStartDate$lambda$0((String) obj);
            }
        };
        this.setEndDate = new Function1() { // from class: com.expedia.bookings.itin.confirmation.car.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarItinConfirmationTimingInfoViewModelImpl.setEndDate$lambda$1((String) obj);
            }
        };
        this.setStartTime = new Function1() { // from class: com.expedia.bookings.itin.confirmation.car.e
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarItinConfirmationTimingInfoViewModelImpl.setStartTime$lambda$2((String) obj);
            }
        };
        this.setEndTime = new Function1() { // from class: com.expedia.bookings.itin.confirmation.car.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarItinConfirmationTimingInfoViewModelImpl.setEndTime$lambda$3((String) obj);
            }
        };
        this.setStartTitle = new Function1() { // from class: com.expedia.bookings.itin.confirmation.car.g
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarItinConfirmationTimingInfoViewModelImpl.setStartTitle$lambda$4((String) obj);
            }
        };
        this.setEndTitle = new Function1() { // from class: com.expedia.bookings.itin.confirmation.car.h
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarItinConfirmationTimingInfoViewModelImpl.setEndTitle$lambda$5((String) obj);
            }
        };
        this.setHeaderText = new Function1() { // from class: com.expedia.bookings.itin.confirmation.car.i
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarItinConfirmationTimingInfoViewModelImpl.setHeaderText$lambda$6((String) obj);
            }
        };
        this.setBookingInfoText = new Function1() { // from class: com.expedia.bookings.itin.confirmation.car.j
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarItinConfirmationTimingInfoViewModelImpl.setBookingInfoText$lambda$7((String) obj);
            }
        };
        this.setEndDateTextColor = new Function1() { // from class: com.expedia.bookings.itin.confirmation.car.k
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarItinConfirmationTimingInfoViewModelImpl.setEndDateTextColor$lambda$8(((Integer) obj).intValue());
            }
        };
        this.setEndTimeAuxillaryText = new Function1() { // from class: com.expedia.bookings.itin.confirmation.car.b
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarItinConfirmationTimingInfoViewModelImpl.setEndTimeAuxillaryText$lambda$9((String) obj);
            }
        };
        this.setEndTimeAuxillaryTextContDesc = new Function1() { // from class: com.expedia.bookings.itin.confirmation.car.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CarItinConfirmationTimingInfoViewModelImpl.setEndTimeAuxillaryTextContDesc$lambda$10((String) obj);
            }
        };
    }

    private final String getBookingInfoText() {
        CarCategory carCategory = this.car.getCarCategory();
        String str = null;
        String string = carCategory != null ? carCategory.toString() : null;
        String carTypeLocalized = this.car.getCarTypeLocalized();
        if (string == null || StringsKt.m130339n0(string)) {
            if (carTypeLocalized == null || StringsKt.m130339n0(carTypeLocalized)) {
                return null;
            }
            return carTypeLocalized;
        }
        if (carTypeLocalized != null) {
            str = " • " + carTypeLocalized;
        }
        if (str == null) {
            str = "";
        }
        return string + str;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setBookingInfoText$lambda$7(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setEndDate$lambda$1(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setEndDateTextColor$lambda$8(int i14) {
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setEndTime$lambda$3(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setEndTimeAuxillaryText$lambda$9(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setEndTimeAuxillaryTextContDesc$lambda$10(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setEndTitle$lambda$5(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setHeaderText$lambda$6(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setStartDate$lambda$0(String it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setStartTime$lambda$2(String it) {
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
        getSetStartTitle().invoke(this.stringSource.fetch(C9867R.string.itin_pick_up_title));
        getSetEndTitle().invoke(this.stringSource.fetch(C9867R.string.itin_drop_off_title));
        ItinTime pickupTime = this.car.getPickupTime();
        if (pickupTime != null) {
            String localizedFullDate = pickupTime.getLocalizedFullDate();
            if (localizedFullDate != null) {
                getSetStartDate().invoke(localizedFullDate);
            }
            String localizedShortTime = pickupTime.getLocalizedShortTime();
            if (localizedShortTime != null) {
                getSetStartTime().invoke(localizedShortTime);
            }
        }
        ItinTime dropOffTime = this.car.getDropOffTime();
        if (dropOffTime != null) {
            String localizedFullDate2 = dropOffTime.getLocalizedFullDate();
            if (localizedFullDate2 != null) {
                getSetEndDate().invoke(localizedFullDate2);
            }
            String localizedShortTime2 = dropOffTime.getLocalizedShortTime();
            if (localizedShortTime2 != null) {
                getSetEndTime().invoke(localizedShortTime2);
            }
        }
        String bookingInfoText = getBookingInfoText();
        if (bookingInfoText != null) {
            getSetBookingInfoText().invoke(bookingInfoText);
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
