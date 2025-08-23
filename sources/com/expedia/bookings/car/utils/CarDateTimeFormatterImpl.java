package com.expedia.bookings.car.utils;

import com.expedia.bookings.androidcommon.pos.PointOfSaleSource;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.joda.time.DateTime;
import org.joda.time.LocalDate;
import org.joda.time.format.DateTimeFormat;
import org.joda.time.format.DateTimeFormatter;

/* compiled from: CarDateTimeFormatterImpl.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0010\u0010\u0011\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0016R\u0018\u0010\u0006\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\tR\u0018\u0010\n\u001a\n \b*\u0004\u0018\u00010\u00070\u0007X\u0082\u0004¢\u0006\u0004\n\u0002\u0010\t¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/bookings/car/utils/CarDateTimeFormatterImpl;", "Lcom/expedia/bookings/car/utils/CarDateTimeFormatter;", "pointOfSaleSource", "Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;", "<init>", "(Lcom/expedia/bookings/androidcommon/pos/PointOfSaleSource;)V", "dateFormatter", "Lorg/joda/time/format/DateTimeFormatter;", "kotlin.jvm.PlatformType", "Lorg/joda/time/format/DateTimeFormatter;", "timeFormatter", "formatDate", "", "dateTime", "Lorg/joda/time/DateTime;", "localDate", "Lorg/joda/time/LocalDate;", "formatTime", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CarDateTimeFormatterImpl implements CarDateTimeFormatter {
    public static final int $stable = 8;
    private final DateTimeFormatter dateFormatter;
    private final DateTimeFormatter timeFormatter;

    public CarDateTimeFormatterImpl(@NotNull PointOfSaleSource pointOfSaleSource) {
        Intrinsics.checkNotNullParameter(pointOfSaleSource, "pointOfSaleSource");
        this.dateFormatter = DateTimeFormat.forPattern(pointOfSaleSource.getPointOfSale().getDateFormat());
        this.timeFormatter = DateTimeFormat.forPattern("hhmmaa");
    }

    @Override // com.expedia.bookings.car.utils.CarDateTimeFormatter
    @NotNull
    public String formatDate(@NotNull DateTime dateTime) {
        Intrinsics.checkNotNullParameter(dateTime, "dateTime");
        String string = dateTime.toString(this.dateFormatter);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // com.expedia.bookings.car.utils.CarDateTimeFormatter
    @NotNull
    public String formatTime(@NotNull DateTime dateTime) {
        Intrinsics.checkNotNullParameter(dateTime, "dateTime");
        String string = dateTime.toString(this.timeFormatter);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @Override // com.expedia.bookings.car.utils.CarDateTimeFormatter
    @NotNull
    public String formatDate(@NotNull LocalDate localDate) {
        Intrinsics.checkNotNullParameter(localDate, "localDate");
        String string = localDate.toString(this.dateFormatter);
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
