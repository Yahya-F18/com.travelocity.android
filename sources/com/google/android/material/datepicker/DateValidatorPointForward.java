package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.material.datepicker.CalendarConstraints;
import java.util.Arrays;

/* loaded from: classes10.dex */
public class DateValidatorPointForward implements CalendarConstraints.DateValidator {
    public static final Parcelable.Creator<DateValidatorPointForward> CREATOR = new C18916a();

    /* renamed from: d */
    public final long f61949d;

    /* renamed from: com.google.android.material.datepicker.DateValidatorPointForward$a */
    public class C18916a implements Parcelable.Creator<DateValidatorPointForward> {
        @Override // android.os.Parcelable.Creator
        @NonNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public DateValidatorPointForward createFromParcel(@NonNull Parcel parcel) {
            return new DateValidatorPointForward(parcel.readLong(), null);
        }

        @Override // android.os.Parcelable.Creator
        @NonNull
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public DateValidatorPointForward[] newArray(int i14) {
            return new DateValidatorPointForward[i14];
        }
    }

    public /* synthetic */ DateValidatorPointForward(long j14, C18916a c18916a) {
        this(j14);
    }

    @NonNull
    /* renamed from: a */
    public static DateValidatorPointForward m50643a(long j14) {
        return new DateValidatorPointForward(j14);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof DateValidatorPointForward) && this.f61949d == ((DateValidatorPointForward) obj).f61949d;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Long.valueOf(this.f61949d)});
    }

    @Override // com.google.android.material.datepicker.CalendarConstraints.DateValidator
    public boolean isValid(long j14) {
        return j14 >= this.f61949d;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i14) {
        parcel.writeLong(this.f61949d);
    }

    public DateValidatorPointForward(long j14) {
        this.f61949d = j14;
    }
}
