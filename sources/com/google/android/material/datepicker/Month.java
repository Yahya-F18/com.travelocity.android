package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import java.util.Arrays;
import java.util.Calendar;
import java.util.GregorianCalendar;

/* loaded from: classes10.dex */
final class Month implements Comparable<Month>, Parcelable {
    public static final Parcelable.Creator<Month> CREATOR = new C18918a();

    /* renamed from: d */
    @NonNull
    public final Calendar f61953d;

    /* renamed from: e */
    public final int f61954e;

    /* renamed from: f */
    public final int f61955f;

    /* renamed from: g */
    public final int f61956g;

    /* renamed from: h */
    public final int f61957h;

    /* renamed from: i */
    public final long f61958i;

    /* renamed from: j */
    public String f61959j;

    /* renamed from: com.google.android.material.datepicker.Month$a */
    public class C18918a implements Parcelable.Creator<Month> {
        @Override // android.os.Parcelable.Creator
        @NonNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public Month createFromParcel(@NonNull Parcel parcel) {
            return Month.m50658b(parcel.readInt(), parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        @NonNull
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public Month[] newArray(int i14) {
            return new Month[i14];
        }
    }

    public Month(@NonNull Calendar calendar) {
        calendar.set(5, 1);
        Calendar calendarM50799e = C18942s.m50799e(calendar);
        this.f61953d = calendarM50799e;
        this.f61954e = calendarM50799e.get(2);
        this.f61955f = calendarM50799e.get(1);
        this.f61956g = calendarM50799e.getMaximum(7);
        this.f61957h = calendarM50799e.getActualMaximum(5);
        this.f61958i = calendarM50799e.getTimeInMillis();
    }

    @NonNull
    /* renamed from: b */
    public static Month m50658b(int i14, int i15) {
        Calendar calendarM50806l = C18942s.m50806l();
        calendarM50806l.set(1, i14);
        calendarM50806l.set(2, i15);
        return new Month(calendarM50806l);
    }

    @NonNull
    /* renamed from: i */
    public static Month m50659i(long j14) {
        Calendar calendarM50806l = C18942s.m50806l();
        calendarM50806l.setTimeInMillis(j14);
        return new Month(calendarM50806l);
    }

    @NonNull
    /* renamed from: k */
    public static Month m50660k() {
        return new Month(C18942s.m50804j());
    }

    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(@NonNull Month month) {
        return this.f61953d.compareTo(month.f61953d);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Month)) {
            return false;
        }
        Month month = (Month) obj;
        return this.f61954e == month.f61954e && this.f61955f == month.f61955f;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f61954e), Integer.valueOf(this.f61955f)});
    }

    /* renamed from: p */
    public int m50662p(int i14) {
        int i15 = this.f61953d.get(7);
        if (i14 <= 0) {
            i14 = this.f61953d.getFirstDayOfWeek();
        }
        int i16 = i15 - i14;
        return i16 < 0 ? i16 + this.f61956g : i16;
    }

    /* renamed from: q */
    public long m50663q(int i14) {
        Calendar calendarM50799e = C18942s.m50799e(this.f61953d);
        calendarM50799e.set(5, i14);
        return calendarM50799e.getTimeInMillis();
    }

    /* renamed from: r */
    public int m50664r(long j14) {
        Calendar calendarM50799e = C18942s.m50799e(this.f61953d);
        calendarM50799e.setTimeInMillis(j14);
        return calendarM50799e.get(5);
    }

    @NonNull
    /* renamed from: s */
    public String m50665s() {
        if (this.f61959j == null) {
            this.f61959j = C18930g.m50714l(this.f61953d.getTimeInMillis());
        }
        return this.f61959j;
    }

    /* renamed from: t */
    public long m50666t() {
        return this.f61953d.getTimeInMillis();
    }

    @NonNull
    /* renamed from: u */
    public Month m50667u(int i14) {
        Calendar calendarM50799e = C18942s.m50799e(this.f61953d);
        calendarM50799e.add(2, i14);
        return new Month(calendarM50799e);
    }

    /* renamed from: w */
    public int m50668w(@NonNull Month month) {
        if (this.f61953d instanceof GregorianCalendar) {
            return ((month.f61955f - this.f61955f) * 12) + (month.f61954e - this.f61954e);
        }
        throw new IllegalArgumentException("Only Gregorian calendars are supported.");
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i14) {
        parcel.writeInt(this.f61955f);
        parcel.writeInt(this.f61954e);
    }
}
