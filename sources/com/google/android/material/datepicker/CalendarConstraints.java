package com.google.android.material.datepicker;

import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Arrays;
import java.util.Objects;
import p397l3.C42821d;

/* loaded from: classes10.dex */
public final class CalendarConstraints implements Parcelable {
    public static final Parcelable.Creator<CalendarConstraints> CREATOR = new C18909a();

    /* renamed from: d */
    @NonNull
    public final Month f61930d;

    /* renamed from: e */
    @NonNull
    public final Month f61931e;

    /* renamed from: f */
    @NonNull
    public final DateValidator f61932f;

    /* renamed from: g */
    public Month f61933g;

    /* renamed from: h */
    public final int f61934h;

    /* renamed from: i */
    public final int f61935i;

    /* renamed from: j */
    public final int f61936j;

    public interface DateValidator extends Parcelable {
        boolean isValid(long j14);
    }

    /* renamed from: com.google.android.material.datepicker.CalendarConstraints$a */
    public class C18909a implements Parcelable.Creator<CalendarConstraints> {
        @Override // android.os.Parcelable.Creator
        @NonNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CalendarConstraints createFromParcel(@NonNull Parcel parcel) {
            return new CalendarConstraints((Month) parcel.readParcelable(Month.class.getClassLoader()), (Month) parcel.readParcelable(Month.class.getClassLoader()), (DateValidator) parcel.readParcelable(DateValidator.class.getClassLoader()), (Month) parcel.readParcelable(Month.class.getClassLoader()), parcel.readInt(), null);
        }

        @Override // android.os.Parcelable.Creator
        @NonNull
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CalendarConstraints[] newArray(int i14) {
            return new CalendarConstraints[i14];
        }
    }

    /* renamed from: com.google.android.material.datepicker.CalendarConstraints$b */
    public static final class C18910b {

        /* renamed from: f */
        public static final long f61937f = C18942s.m50795a(Month.m50658b(1900, 0).f61958i);

        /* renamed from: g */
        public static final long f61938g = C18942s.m50795a(Month.m50658b(2100, 11).f61958i);

        /* renamed from: a */
        public long f61939a;

        /* renamed from: b */
        public long f61940b;

        /* renamed from: c */
        public Long f61941c;

        /* renamed from: d */
        public int f61942d;

        /* renamed from: e */
        public DateValidator f61943e;

        public C18910b(@NonNull CalendarConstraints calendarConstraints) {
            this.f61939a = f61937f;
            this.f61940b = f61938g;
            this.f61943e = DateValidatorPointForward.m50643a(Long.MIN_VALUE);
            this.f61939a = calendarConstraints.f61930d.f61958i;
            this.f61940b = calendarConstraints.f61931e.f61958i;
            this.f61941c = Long.valueOf(calendarConstraints.f61933g.f61958i);
            this.f61942d = calendarConstraints.f61934h;
            this.f61943e = calendarConstraints.f61932f;
        }

        @NonNull
        /* renamed from: a */
        public CalendarConstraints m50629a() {
            Bundle bundle = new Bundle();
            bundle.putParcelable("DEEP_COPY_VALIDATOR_KEY", this.f61943e);
            Month monthM50659i = Month.m50659i(this.f61939a);
            Month monthM50659i2 = Month.m50659i(this.f61940b);
            DateValidator dateValidator = (DateValidator) bundle.getParcelable("DEEP_COPY_VALIDATOR_KEY");
            Long l14 = this.f61941c;
            return new CalendarConstraints(monthM50659i, monthM50659i2, dateValidator, l14 == null ? null : Month.m50659i(l14.longValue()), this.f61942d, null);
        }

        @NonNull
        /* renamed from: b */
        public C18910b m50630b(long j14) {
            this.f61941c = Long.valueOf(j14);
            return this;
        }
    }

    public /* synthetic */ CalendarConstraints(Month month, Month month2, DateValidator dateValidator, Month month3, int i14, C18909a c18909a) {
        this(month, month2, dateValidator, month3, i14);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CalendarConstraints)) {
            return false;
        }
        CalendarConstraints calendarConstraints = (CalendarConstraints) obj;
        return this.f61930d.equals(calendarConstraints.f61930d) && this.f61931e.equals(calendarConstraints.f61931e) && C42821d.m135045a(this.f61933g, calendarConstraints.f61933g) && this.f61934h == calendarConstraints.f61934h && this.f61932f.equals(calendarConstraints.f61932f);
    }

    /* renamed from: f */
    public Month m50618f(Month month) {
        return month.compareTo(this.f61930d) < 0 ? this.f61930d : month.compareTo(this.f61931e) > 0 ? this.f61931e : month;
    }

    /* renamed from: g */
    public DateValidator m50619g() {
        return this.f61932f;
    }

    @NonNull
    /* renamed from: h */
    public Month m50620h() {
        return this.f61931e;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{this.f61930d, this.f61931e, this.f61933g, Integer.valueOf(this.f61934h), this.f61932f});
    }

    /* renamed from: i */
    public int m50621i() {
        return this.f61934h;
    }

    /* renamed from: j */
    public int m50622j() {
        return this.f61936j;
    }

    /* renamed from: k */
    public Month m50623k() {
        return this.f61933g;
    }

    @NonNull
    /* renamed from: n */
    public Month m50624n() {
        return this.f61930d;
    }

    /* renamed from: o */
    public int m50625o() {
        return this.f61935i;
    }

    /* renamed from: p */
    public boolean m50626p(long j14) {
        if (this.f61930d.m50663q(1) > j14) {
            return false;
        }
        Month month = this.f61931e;
        return j14 <= month.m50663q(month.f61957h);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        parcel.writeParcelable(this.f61930d, 0);
        parcel.writeParcelable(this.f61931e, 0);
        parcel.writeParcelable(this.f61933g, 0);
        parcel.writeParcelable(this.f61932f, 0);
        parcel.writeInt(this.f61934h);
    }

    public CalendarConstraints(@NonNull Month month, @NonNull Month month2, @NonNull DateValidator dateValidator, Month month3, int i14) {
        Objects.requireNonNull(month, "start cannot be null");
        Objects.requireNonNull(month2, "end cannot be null");
        Objects.requireNonNull(dateValidator, "validator cannot be null");
        this.f61930d = month;
        this.f61931e = month2;
        this.f61933g = month3;
        this.f61934h = i14;
        this.f61932f = dateValidator;
        if (month3 != null && month.compareTo(month3) > 0) {
            throw new IllegalArgumentException("start Month cannot be after current Month");
        }
        if (month3 != null && month3.compareTo(month2) > 0) {
            throw new IllegalArgumentException("current Month cannot be after end Month");
        }
        if (i14 < 0 || i14 > C18942s.m50806l().getMaximum(7)) {
            throw new IllegalArgumentException("firstDayOfWeek is not valid");
        }
        this.f61936j = month.m50668w(month2) + 1;
        this.f61935i = (month2.f61955f - month.f61955f) + 1;
    }
}
