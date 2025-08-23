package com.expedia.android.design.component.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: CalendarConstraints.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001:\u0002#$B+\b\u0000\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\b\u0010\tJ\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u001bH\u0096\u0002J\b\u0010\u001c\u001a\u00020\u0013H\u0016J\u0006\u0010\u001d\u001a\u00020\u0013J\u0016\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u0013R\u0014\u0010\u0002\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0004\u001a\u00020\u0003X\u0080\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0080\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000f\u0010\u000b\"\u0004\b\u0010\u0010\u0011R\u001a\u0010\u0012\u001a\u00020\u0013X\u0080\u0004¢\u0006\u000e\n\u0000\u0012\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017¨\u0006%"}, m122960d2 = {"Lcom/expedia/android/design/component/datepicker/CalendarConstraints;", "Landroid/os/Parcelable;", "start", "Lcom/expedia/android/design/component/datepicker/Month;", "end", "dateValidator", "Lcom/expedia/android/design/component/datepicker/CalendarConstraints$DateValidator;", "openAt", "<init>", "(Lcom/expedia/android/design/component/datepicker/Month;Lcom/expedia/android/design/component/datepicker/Month;Lcom/expedia/android/design/component/datepicker/CalendarConstraints$DateValidator;Lcom/expedia/android/design/component/datepicker/Month;)V", "getStart$design_release", "()Lcom/expedia/android/design/component/datepicker/Month;", "getEnd$design_release", "getDateValidator", "()Lcom/expedia/android/design/component/datepicker/CalendarConstraints$DateValidator;", "getOpenAt$design_release", "setOpenAt$design_release", "(Lcom/expedia/android/design/component/datepicker/Month;)V", "monthSpan", "", "getMonthSpan$design_release$annotations", "()V", "getMonthSpan$design_release", "()I", "equals", "", "other", "", "hashCode", "describeContents", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "DateValidator", "Builder", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class CalendarConstraints implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<CalendarConstraints> CREATOR = new Creator();

    @NotNull
    private final DateValidator dateValidator;

    @NotNull
    private final Month end;
    private final int monthSpan;
    private Month openAt;

    @NotNull
    private final Month start;

    /* compiled from: CalendarConstraints.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Creator implements Parcelable.Creator<CalendarConstraints> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CalendarConstraints createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CalendarConstraints((Month) parcel.readParcelable(CalendarConstraints.class.getClassLoader()), (Month) parcel.readParcelable(CalendarConstraints.class.getClassLoader()), (DateValidator) parcel.readParcelable(CalendarConstraints.class.getClassLoader()), (Month) parcel.readParcelable(CalendarConstraints.class.getClassLoader()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CalendarConstraints[] newArray(int i14) {
            return new CalendarConstraints[i14];
        }
    }

    /* compiled from: CalendarConstraints.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H&¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/android/design/component/datepicker/CalendarConstraints$DateValidator;", "Landroid/os/Parcelable;", "isValid", "", "date", "", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public interface DateValidator extends Parcelable {
        boolean isValid(long date);
    }

    public CalendarConstraints(@NotNull Month start, @NotNull Month end, @NotNull DateValidator dateValidator, Month month) {
        Intrinsics.checkNotNullParameter(start, "start");
        Intrinsics.checkNotNullParameter(end, "end");
        Intrinsics.checkNotNullParameter(dateValidator, "dateValidator");
        this.start = start;
        this.end = end;
        this.dateValidator = dateValidator;
        this.openAt = month;
        if (month != null) {
            if (start.compareTo(month) > 0) {
                throw new IllegalArgumentException(("start Month (" + start + ") cannot be after current Month (" + month + ")").toString());
            }
            if (month.compareTo(end) > 0) {
                throw new IllegalArgumentException(("current Month cannot (" + month + ") be after end Month (" + end + ")").toString());
            }
        }
        this.monthSpan = start.monthsUntil(end) + 1;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CalendarConstraints)) {
            return false;
        }
        CalendarConstraints calendarConstraints = (CalendarConstraints) other;
        return Intrinsics.m123810e(this.start, calendarConstraints.start) && Intrinsics.m123810e(this.end, calendarConstraints.end) && Intrinsics.m123810e(this.openAt, calendarConstraints.openAt) && Intrinsics.m123810e(this.dateValidator, calendarConstraints.dateValidator);
    }

    @NotNull
    public final DateValidator getDateValidator() {
        return this.dateValidator;
    }

    @NotNull
    /* renamed from: getEnd$design_release, reason: from getter */
    public final Month getEnd() {
        return this.end;
    }

    /* renamed from: getMonthSpan$design_release, reason: from getter */
    public final int getMonthSpan() {
        return this.monthSpan;
    }

    /* renamed from: getOpenAt$design_release, reason: from getter */
    public final Month getOpenAt() {
        return this.openAt;
    }

    @NotNull
    /* renamed from: getStart$design_release, reason: from getter */
    public final Month getStart() {
        return this.start;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.start, this.end, this.openAt, this.dateValidator});
    }

    public final void setOpenAt$design_release(Month month) {
        this.openAt = month;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeParcelable(this.start, flags);
        dest.writeParcelable(this.end, flags);
        dest.writeParcelable(this.dateValidator, flags);
        dest.writeParcelable(this.openAt, flags);
    }

    /* compiled from: CalendarConstraints.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\t\b\u0016¢\u0006\u0004\b\u0002\u0010\u0003B\u0011\b\u0010\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0002\u0010\u0006J\u000e\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\bJ\u000e\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\bJ\u000e\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\bJ\u000e\u0010\u0012\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\rJ\u0006\u0010\u0013\u001a\u00020\u0005R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\bX\u0082\u000e¢\u0006\u0002\n\u0000R\u0012\u0010\n\u001a\u0004\u0018\u00010\bX\u0082\u000e¢\u0006\u0004\n\u0002\u0010\u000bR\u000e\u0010\f\u001a\u00020\rX\u0082\u000e¢\u0006\u0002\n\u0000¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/android/design/component/datepicker/CalendarConstraints$Builder;", "", "<init>", "()V", "clone", "Lcom/expedia/android/design/component/datepicker/CalendarConstraints;", "(Lcom/expedia/android/design/component/datepicker/CalendarConstraints;)V", "start", "", "end", "openAt", "Ljava/lang/Long;", "validator", "Lcom/expedia/android/design/component/datepicker/CalendarConstraints$DateValidator;", "setStart", "month", "setEnd", "setOpenAt", "setValidator", "build", "Companion", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @UDSCalendarMarker
    @SourceDebugExtension
    public static final class Builder {

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);
        private static final long DEFAULT_END;
        private static final long DEFAULT_MAX_SELECTION_DURATION;
        private static final long DEFAULT_START;
        private long end;
        private Long openAt;
        private long start;

        @NotNull
        private DateValidator validator;

        /* compiled from: CalendarConstraints.kt */
        @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\b\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\u0007R\u0011\u0010\n\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\u0007¨\u0006\f"}, m122960d2 = {"Lcom/expedia/android/design/component/datepicker/CalendarConstraints$Builder$Companion;", "", "<init>", "()V", "DEFAULT_START", "", "getDEFAULT_START", "()J", "DEFAULT_END", "getDEFAULT_END", "DEFAULT_MAX_SELECTION_DURATION", "getDEFAULT_MAX_SELECTION_DURATION", "design_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            public final long getDEFAULT_END() {
                return Builder.DEFAULT_END;
            }

            public final long getDEFAULT_MAX_SELECTION_DURATION() {
                return Builder.DEFAULT_MAX_SELECTION_DURATION;
            }

            public final long getDEFAULT_START() {
                return Builder.DEFAULT_START;
            }

            private Companion() {
            }
        }

        static {
            long jCanonicalYearMonthDay = UtcDates.canonicalYearMonthDay(Month.create(1900, 0).timeInMillis);
            DEFAULT_START = jCanonicalYearMonthDay;
            long jCanonicalYearMonthDay2 = UtcDates.canonicalYearMonthDay(Month.create(2100, 11).timeInMillis);
            DEFAULT_END = jCanonicalYearMonthDay2;
            DEFAULT_MAX_SELECTION_DURATION = jCanonicalYearMonthDay2 - jCanonicalYearMonthDay;
        }

        public Builder() {
            this.start = DEFAULT_START;
            this.end = DEFAULT_END;
            DateValidatorPointForward dateValidatorPointForwardFrom = DateValidatorPointForward.from(Long.MIN_VALUE);
            Intrinsics.checkNotNullExpressionValue(dateValidatorPointForwardFrom, "from(...)");
            this.validator = dateValidatorPointForwardFrom;
        }

        @NotNull
        public final CalendarConstraints build() {
            Month monthCreate = Month.create(this.start);
            Intrinsics.checkNotNullExpressionValue(monthCreate, "create(...)");
            Month monthCreate2 = Month.create(this.end);
            Intrinsics.checkNotNullExpressionValue(monthCreate2, "create(...)");
            DateValidator dateValidator = this.validator;
            Long l14 = this.openAt;
            return new CalendarConstraints(monthCreate, monthCreate2, dateValidator, l14 != null ? Month.create(l14.longValue()) : null);
        }

        @NotNull
        public final Builder setEnd(long month) {
            this.end = month;
            return this;
        }

        @NotNull
        public final Builder setOpenAt(long month) {
            this.openAt = Long.valueOf(month);
            return this;
        }

        @NotNull
        public final Builder setStart(long month) {
            this.start = month;
            return this;
        }

        @NotNull
        public final Builder setValidator(@NotNull DateValidator validator) {
            Intrinsics.checkNotNullParameter(validator, "validator");
            this.validator = validator;
            return this;
        }

        public Builder(@NotNull CalendarConstraints clone) {
            Intrinsics.checkNotNullParameter(clone, "clone");
            this.start = DEFAULT_START;
            this.end = DEFAULT_END;
            DateValidatorPointForward dateValidatorPointForwardFrom = DateValidatorPointForward.from(Long.MIN_VALUE);
            Intrinsics.checkNotNullExpressionValue(dateValidatorPointForwardFrom, "from(...)");
            this.validator = dateValidatorPointForwardFrom;
            this.start = clone.getStart().timeInMillis;
            this.end = clone.getEnd().timeInMillis;
            Month openAt = clone.getOpenAt();
            Intrinsics.m123812g(openAt);
            this.openAt = Long.valueOf(openAt.timeInMillis);
            this.validator = clone.getDateValidator();
        }
    }

    public static /* synthetic */ void getMonthSpan$design_release$annotations() {
    }
}
