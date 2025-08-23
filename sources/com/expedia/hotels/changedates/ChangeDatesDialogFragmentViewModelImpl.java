package com.expedia.hotels.changedates;

import com.expedia.bookings.androidcommon.calendar.CalendarRules;
import com.expedia.hotels.utils.HotelCalendarDirections;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: ChangeDatesDialogFragmentViewModelImpl.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u0019\u0010\u000f\u001a\u00020\n2\b\u0010\u000e\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0014\u0010\u0012J\u000f\u0010\u0015\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0015\u0010\u0012J\u0019\u0010\u0017\u001a\u00020\n2\b\u0010\u0016\u001a\u0004\u0018\u00010\rH\u0016¢\u0006\u0004\b\u0017\u0010\u0010J\u000f\u0010\u0018\u001a\u00020\nH\u0016¢\u0006\u0004\b\u0018\u0010\u0012R\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0005\u001a\u00020\u00048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR(\u0010!\u001a\u0010\u0012\f\u0012\n  *\u0004\u0018\u00010\r0\r0\u001f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R(\u0010%\u001a\u0010\u0012\f\u0012\n  *\u0004\u0018\u00010\n0\n0\u001f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b%\u0010\"\u001a\u0004\b&\u0010$R(\u0010'\u001a\u0010\u0012\f\u0012\n  *\u0004\u0018\u00010\n0\n0\u001f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b'\u0010\"\u001a\u0004\b(\u0010$R(\u0010)\u001a\u0010\u0012\f\u0012\n  *\u0004\u0018\u00010\b0\b0\u001f8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010\"\u001a\u0004\b*\u0010$R\"\u0010+\u001a\u00020\b8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b+\u0010-\"\u0004\b.\u0010\fR$\u0010/\u001a\u0004\u0018\u00010\r8\u0016@\u0016X\u0096\u000e¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b1\u00102\"\u0004\b3\u0010\u0010R\u0018\u00104\u001a\u0004\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b4\u00100R\u0016\u00105\u001a\u00020\b8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u0010,¨\u00066"}, m122960d2 = {"Lcom/expedia/hotels/changedates/ChangeDatesDialogFragmentViewModelImpl;", "Lcom/expedia/hotels/changedates/ChangeDatesDialogFragmentViewModel;", "Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;", "calendarRules", "Lcom/expedia/hotels/utils/HotelCalendarDirections;", "hotelCalendarDirections", "<init>", "(Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;Lcom/expedia/hotels/utils/HotelCalendarDirections;)V", "", "enabled", "", "setButtonEnabled", "(Z)V", "Lcom/expedia/hotels/changedates/HotelStayDates;", "hotelStayDates", "presetDates", "(Lcom/expedia/hotels/changedates/HotelStayDates;)V", "onViewCreated", "()V", "onShow", "onDestroyView", "onDismiss", "dates", "datesUpdated", "doneClicked", "Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;", "getCalendarRules", "()Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;", "Lcom/expedia/hotels/utils/HotelCalendarDirections;", "getHotelCalendarDirections", "()Lcom/expedia/hotels/utils/HotelCalendarDirections;", "Lvt3/b;", "kotlin.jvm.PlatformType", "datesChangedSubject", "Lvt3/b;", "getDatesChangedSubject", "()Lvt3/b;", "dismissSubject", "getDismissSubject", "pickerViewHideToolTipSubject", "getPickerViewHideToolTipSubject", "doneButtonEnabledSubject", "getDoneButtonEnabledSubject", "isShowInitiated", "Z", "()Z", "setShowInitiated", "initialDates", "Lcom/expedia/hotels/changedates/HotelStayDates;", "getInitialDates", "()Lcom/expedia/hotels/changedates/HotelStayDates;", "setInitialDates", "newDates", "userTappedDone", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ChangeDatesDialogFragmentViewModelImpl implements ChangeDatesDialogFragmentViewModel {
    public static final int $stable = 8;

    @NotNull
    private final CalendarRules calendarRules;

    @NotNull
    private final C78332b<HotelStayDates> datesChangedSubject;

    @NotNull
    private final C78332b<Unit> dismissSubject;

    @NotNull
    private final C78332b<Boolean> doneButtonEnabledSubject;

    @NotNull
    private final HotelCalendarDirections hotelCalendarDirections;
    private HotelStayDates initialDates;
    private boolean isShowInitiated;
    private HotelStayDates newDates;

    @NotNull
    private final C78332b<Unit> pickerViewHideToolTipSubject;
    private boolean userTappedDone;

    public ChangeDatesDialogFragmentViewModelImpl(@NotNull CalendarRules calendarRules, @NotNull HotelCalendarDirections hotelCalendarDirections) {
        Intrinsics.checkNotNullParameter(calendarRules, "calendarRules");
        Intrinsics.checkNotNullParameter(hotelCalendarDirections, "hotelCalendarDirections");
        this.calendarRules = calendarRules;
        this.hotelCalendarDirections = hotelCalendarDirections;
        C78332b<HotelStayDates> c78332bM246056c = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c, "create(...)");
        this.datesChangedSubject = c78332bM246056c;
        C78332b<Unit> c78332bM246056c2 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c2, "create(...)");
        this.dismissSubject = c78332bM246056c2;
        C78332b<Unit> c78332bM246056c3 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c3, "create(...)");
        this.pickerViewHideToolTipSubject = c78332bM246056c3;
        C78332b<Boolean> c78332bM246056c4 = C78332b.m246056c();
        Intrinsics.checkNotNullExpressionValue(c78332bM246056c4, "create(...)");
        this.doneButtonEnabledSubject = c78332bM246056c4;
    }

    private final void setButtonEnabled(boolean enabled) {
        getDoneButtonEnabledSubject().onNext(Boolean.valueOf(enabled));
    }

    @Override // com.expedia.hotels.changedates.ChangeDatesDialogFragmentViewModel
    public void datesUpdated(HotelStayDates dates) {
        setButtonEnabled(dates != null);
        this.newDates = dates;
    }

    @Override // com.expedia.hotels.changedates.ChangeDatesDialogFragmentViewModel
    public void doneClicked() {
        this.userTappedDone = true;
        getDismissSubject().onNext(Unit.f159932a);
    }

    @Override // com.expedia.hotels.changedates.ChangeDatesDialogFragmentViewModel
    @NotNull
    public CalendarRules getCalendarRules() {
        return this.calendarRules;
    }

    @Override // com.expedia.hotels.changedates.ChangeDatesDialogFragmentViewModel
    @NotNull
    public C78332b<HotelStayDates> getDatesChangedSubject() {
        return this.datesChangedSubject;
    }

    @Override // com.expedia.hotels.changedates.ChangeDatesDialogFragmentViewModel
    @NotNull
    public C78332b<Unit> getDismissSubject() {
        return this.dismissSubject;
    }

    @Override // com.expedia.hotels.changedates.ChangeDatesDialogFragmentViewModel
    @NotNull
    public C78332b<Boolean> getDoneButtonEnabledSubject() {
        return this.doneButtonEnabledSubject;
    }

    @Override // com.expedia.hotels.changedates.ChangeDatesDialogFragmentViewModel
    @NotNull
    public HotelCalendarDirections getHotelCalendarDirections() {
        return this.hotelCalendarDirections;
    }

    @Override // com.expedia.hotels.changedates.ChangeDatesDialogFragmentViewModel
    public HotelStayDates getInitialDates() {
        return this.initialDates;
    }

    @Override // com.expedia.hotels.changedates.ChangeDatesDialogFragmentViewModel
    @NotNull
    public C78332b<Unit> getPickerViewHideToolTipSubject() {
        return this.pickerViewHideToolTipSubject;
    }

    @Override // com.expedia.hotels.changedates.ChangeDatesDialogFragmentViewModel
    /* renamed from: isShowInitiated, reason: from getter */
    public boolean getIsShowInitiated() {
        return this.isShowInitiated;
    }

    @Override // com.expedia.hotels.changedates.ChangeDatesDialogFragmentViewModel
    public void onDestroyView() {
        setShowInitiated(false);
    }

    @Override // com.expedia.hotels.changedates.ChangeDatesDialogFragmentViewModel
    public void onDismiss() {
        HotelStayDates hotelStayDates = this.newDates;
        if (this.userTappedDone && hotelStayDates != null && !hotelStayDates.sameHotelStayDates(getInitialDates()) && hotelStayDates.getStartDate() != null && hotelStayDates.getEndDate() != null) {
            getDatesChangedSubject().onNext(hotelStayDates);
        }
        this.userTappedDone = false;
        getPickerViewHideToolTipSubject().onNext(Unit.f159932a);
    }

    @Override // com.expedia.hotels.changedates.ChangeDatesDialogFragmentViewModel
    public void onShow() {
        setShowInitiated(true);
    }

    @Override // com.expedia.hotels.changedates.ChangeDatesDialogFragmentViewModel
    public void onViewCreated() {
        setButtonEnabled(getInitialDates() != null);
    }

    @Override // com.expedia.hotels.changedates.ChangeDatesDialogFragmentViewModel
    public void presetDates(HotelStayDates hotelStayDates) {
        setInitialDates(hotelStayDates);
    }

    @Override // com.expedia.hotels.changedates.ChangeDatesDialogFragmentViewModel
    public void setInitialDates(HotelStayDates hotelStayDates) {
        this.initialDates = hotelStayDates;
    }

    @Override // com.expedia.hotels.changedates.ChangeDatesDialogFragmentViewModel
    public void setShowInitiated(boolean z14) {
        this.isShowInitiated = z14;
    }
}
