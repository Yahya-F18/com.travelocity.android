package com.expedia.bookings.androidcommon.calendar;

import com.expedia.android.design.component.datepicker.CalendarBuilderExtensionsKt;
import com.expedia.android.design.component.datepicker.CalendarConstraints;
import com.expedia.android.design.component.datepicker.CalendarTracking;
import com.expedia.android.design.component.datepicker.CustomDateTitleProvider;
import com.expedia.android.design.component.datepicker.UDSDatePicker;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.utils.LocalDateTimeSource;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTimeZone;
import org.joda.time.LocalDate;
import p397l3.C42822e;

/* compiled from: UDSDatePickerFactory.kt */
@Metadata(m122959d1 = {"\u0000d\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJy\u0010\n\u001a\f\u0012\b\b\u0001\u0012\u0004\u0018\u00010\f0\u000b2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u0016\u001a\u00020\u00172\b\b\u0001\u0010\u0018\u001a\u00020\u00192\b\b\u0001\u0010\u001a\u001a\u00020\u00192\u0014\u0010\u001b\u001a\u0010\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0004\u0012\u00020\u001d0\u001cH\u0016¢\u0006\u0002\u0010\u001eJ0\u0010\u001f\u001a\u00020\u001d\"\u0004\b\u0000\u0010 2\f\u0010!\u001a\b\u0012\u0004\u0012\u0002H 0\"2\u0012\u0010\u001b\u001a\u000e\u0012\u0004\u0012\u0002H \u0012\u0004\u0012\u00020\u001d0\u001cH\u0002J3\u0010#\u001a\u00020\u001d\"\u0004\b\u0000\u0010 2\f\u0010!\u001a\b\u0012\u0004\u0012\u0002H 0\"2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0012\u001a\u00020\u0013H\u0002¢\u0006\u0002\u0010$J&\u0010%\u001a\u00020\u001d\"\u0004\b\u0000\u0010 2\f\u0010!\u001a\b\u0012\u0004\u0012\u0002H 0\"2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006&"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/calendar/UDSDatePickerFactoryImpl;", "Lcom/expedia/bookings/androidcommon/calendar/UDSDatePickerFactory;", "stringSource", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "localDateTimeSource", "Lcom/expedia/bookings/utils/LocalDateTimeSource;", "productFlavourFeatureConfig", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "<init>", "(Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;Lcom/expedia/bookings/utils/LocalDateTimeSource;Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;)V", "create", "Lcom/expedia/android/design/component/datepicker/UDSDatePicker;", "", "oldStart", "", "oldEnd", "bottomMessage", "", "calendarRules", "Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;", "customDateTitleProvider", "Lcom/expedia/android/design/component/datepicker/CustomDateTitleProvider;", "calendarTracking", "Lcom/expedia/android/design/component/datepicker/CalendarTracking;", "startDatePlaceHolder", "", "endDatePlaceHolder", "onClick", "Lkotlin/Function1;", "", "(Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/String;Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;Lcom/expedia/android/design/component/datepicker/CustomDateTitleProvider;Lcom/expedia/android/design/component/datepicker/CalendarTracking;IILkotlin/jvm/functions/Function1;)Lcom/expedia/android/design/component/datepicker/UDSDatePicker;", "setPositiveButton", "S", "builder", "Lcom/expedia/android/design/component/datepicker/UDSDatePicker$Builder;", "setCalendarConstraint", "(Lcom/expedia/android/design/component/datepicker/UDSDatePicker$Builder;Ljava/lang/Long;Lcom/expedia/bookings/androidcommon/calendar/CalendarRules;)V", "setBottomMessage", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class UDSDatePickerFactoryImpl implements UDSDatePickerFactory {
    public static final int $stable = 8;

    @NotNull
    private final LocalDateTimeSource localDateTimeSource;

    @NotNull
    private final ProductFlavourFeatureConfig productFlavourFeatureConfig;

    @NotNull
    private final StringSource stringSource;

    public UDSDatePickerFactoryImpl(@NotNull StringSource stringSource, @NotNull LocalDateTimeSource localDateTimeSource, @NotNull ProductFlavourFeatureConfig productFlavourFeatureConfig) {
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        Intrinsics.checkNotNullParameter(localDateTimeSource, "localDateTimeSource");
        Intrinsics.checkNotNullParameter(productFlavourFeatureConfig, "productFlavourFeatureConfig");
        this.stringSource = stringSource;
        this.localDateTimeSource = localDateTimeSource;
        this.productFlavourFeatureConfig = productFlavourFeatureConfig;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit create$lambda$0(Long l14, UDSDatePickerFactoryImpl uDSDatePickerFactoryImpl, Function1 function1, CalendarRules calendarRules, String str, CustomDateTitleProvider customDateTitleProvider, CalendarTracking calendarTracking, UDSDatePicker.Builder singleDatePicker) {
        Intrinsics.checkNotNullParameter(singleDatePicker, "$this$singleDatePicker");
        singleDatePicker.setSelection(l14);
        uDSDatePickerFactoryImpl.setPositiveButton(singleDatePicker, function1);
        uDSDatePickerFactoryImpl.setCalendarConstraint(singleDatePicker, l14, calendarRules);
        uDSDatePickerFactoryImpl.setBottomMessage(singleDatePicker, str);
        CalendarBuilderExtensionsKt.customDateTitleProvider(singleDatePicker, customDateTitleProvider);
        CalendarBuilderExtensionsKt.calendarTracking(singleDatePicker, calendarTracking);
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit create$lambda$1(Long l14, Long l15, UDSDatePickerFactoryImpl uDSDatePickerFactoryImpl, Function1 function1, CalendarRules calendarRules, String str, CustomDateTitleProvider customDateTitleProvider, CalendarTracking calendarTracking, UDSDatePicker.Builder dateRangePicker) {
        Intrinsics.checkNotNullParameter(dateRangePicker, "$this$dateRangePicker");
        dateRangePicker.setSelection(new C42822e(l14, l15));
        uDSDatePickerFactoryImpl.setPositiveButton(dateRangePicker, function1);
        uDSDatePickerFactoryImpl.setCalendarConstraint(dateRangePicker, l14, calendarRules);
        uDSDatePickerFactoryImpl.setBottomMessage(dateRangePicker, str);
        CalendarBuilderExtensionsKt.customDateTitleProvider(dateRangePicker, customDateTitleProvider);
        CalendarBuilderExtensionsKt.calendarTracking(dateRangePicker, calendarTracking);
        return Unit.f159932a;
    }

    private final <S> void setBottomMessage(UDSDatePicker.Builder<S> builder, String bottomMessage) {
        if (bottomMessage != null) {
            CalendarBuilderExtensionsKt.bottomMessage(builder, bottomMessage);
        }
    }

    private final <S> void setCalendarConstraint(UDSDatePicker.Builder<S> builder, final Long oldStart, final CalendarRules calendarRules) {
        CalendarBuilderExtensionsKt.calendarConstraints(builder, new Function1() { // from class: com.expedia.bookings.androidcommon.calendar.c
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UDSDatePickerFactoryImpl.setCalendarConstraint$lambda$3(calendarRules, this, oldStart, (CalendarConstraints.Builder) obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setCalendarConstraint$lambda$3(CalendarRules calendarRules, UDSDatePickerFactoryImpl uDSDatePickerFactoryImpl, Long l14, CalendarConstraints.Builder calendarConstraints) {
        Intrinsics.checkNotNullParameter(calendarConstraints, "$this$calendarConstraints");
        LocalDate firstAvailableDate = calendarRules.getFirstAvailableDate();
        DateTimeZone dateTimeZone = DateTimeZone.UTC;
        long millis = firstAvailableDate.toDateTimeAtStartOfDay(dateTimeZone).getMillis();
        long millis2 = uDSDatePickerFactoryImpl.localDateTimeSource.nowDate().toDateTimeAtStartOfDay(dateTimeZone).plusDays(calendarRules.getMaxRangeFromToday()).getMillis();
        long jLongValue = l14 != null ? l14.longValue() : millis;
        CalendarBuilderExtensionsKt.openAt(calendarConstraints, jLongValue);
        CalendarBuilderExtensionsKt.validDates(calendarConstraints, Long.valueOf(millis), Long.valueOf(millis2));
        if (millis > jLongValue) {
            millis = jLongValue;
        }
        CalendarBuilderExtensionsKt.start(calendarConstraints, millis);
        if (millis2 <= jLongValue) {
            millis2 = jLongValue;
        }
        CalendarBuilderExtensionsKt.end(calendarConstraints, millis2);
        return Unit.f159932a;
    }

    private final <S> void setPositiveButton(UDSDatePicker.Builder<S> builder, final Function1<? super S, Unit> onClick) {
        CalendarBuilderExtensionsKt.positiveButton(builder, this.stringSource.fetch(C10001R.string.done), new Function1() { // from class: com.expedia.bookings.androidcommon.calendar.d
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UDSDatePickerFactoryImpl.setPositiveButton$lambda$2(onClick, obj);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setPositiveButton$lambda$2(Function1 function1, Object obj) {
        function1.invoke(obj);
        return Unit.f159932a;
    }

    @Override // com.expedia.bookings.androidcommon.calendar.UDSDatePickerFactory
    @NotNull
    public UDSDatePicker<? extends Object> create(final Long oldStart, final Long oldEnd, final String bottomMessage, @NotNull final CalendarRules calendarRules, final CustomDateTitleProvider customDateTitleProvider, @NotNull final CalendarTracking calendarTracking, int startDatePlaceHolder, int endDatePlaceHolder, @NotNull final Function1<Object, Unit> onClick) {
        Intrinsics.checkNotNullParameter(calendarRules, "calendarRules");
        Intrinsics.checkNotNullParameter(calendarTracking, "calendarTracking");
        Intrinsics.checkNotNullParameter(onClick, "onClick");
        if (calendarRules.getMaxDuration() == 0) {
            return CalendarBuilderExtensionsKt.singleDatePicker$default(this.stringSource.fetch(startDatePlaceHolder), false, new Function1() { // from class: com.expedia.bookings.androidcommon.calendar.e
                @Override // kotlin.jvm.functions.Function1
                public final Object invoke(Object obj) {
                    return UDSDatePickerFactoryImpl.create$lambda$0(oldStart, this, onClick, calendarRules, bottomMessage, customDateTitleProvider, calendarTracking, (UDSDatePicker.Builder) obj);
                }
            }, 2, null);
        }
        return CalendarBuilderExtensionsKt.dateRangePicker(this.stringSource.fetch(startDatePlaceHolder), this.stringSource.fetch(endDatePlaceHolder), (48 & 4) != 0 ? CalendarConstraints.Builder.INSTANCE.getDEFAULT_MAX_SELECTION_DURATION() : TimeUnit.DAYS.toMillis(calendarRules.getMaxDuration()), (48 & 8) != 0 ? true : calendarRules.getSameStartEndDateAllowed(), (48 & 16) != 0 ? false : false, (48 & 32) != 0 ? false : false, (48 & 64) != 0 ? null : this.stringSource.template(C10001R.plurals.max_date_range_exceeded_message_TEMPLATE, calendarRules.getMaxDuration() + 1).put("number", calendarRules.getMaxDuration() + 1).format().toString(), (48 & 128) != 0 ? false : this.productFlavourFeatureConfig.shouldAllowDateless(), new Function1() { // from class: com.expedia.bookings.androidcommon.calendar.f
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return UDSDatePickerFactoryImpl.create$lambda$1(oldStart, oldEnd, this, onClick, calendarRules, bottomMessage, customDateTitleProvider, calendarTracking, (UDSDatePicker.Builder) obj);
            }
        });
    }
}
