package com.google.android.material.timepicker;

import android.content.res.Resources;
import android.os.Parcel;
import android.os.Parcelable;
import java.util.Arrays;

/* loaded from: classes10.dex */
class TimeModel implements Parcelable {
    public static final Parcelable.Creator<TimeModel> CREATOR = new C19096a();

    /* renamed from: d */
    public final C19103b f63168d;

    /* renamed from: e */
    public final C19103b f63169e;

    /* renamed from: f */
    public final int f63170f;

    /* renamed from: g */
    public int f63171g;

    /* renamed from: h */
    public int f63172h;

    /* renamed from: i */
    public int f63173i;

    /* renamed from: j */
    public int f63174j;

    /* renamed from: com.google.android.material.timepicker.TimeModel$a */
    public class C19096a implements Parcelable.Creator<TimeModel> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public TimeModel createFromParcel(Parcel parcel) {
            return new TimeModel(parcel);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public TimeModel[] newArray(int i14) {
            return new TimeModel[i14];
        }
    }

    public TimeModel() {
        this(0);
    }

    /* renamed from: a */
    public static String m52078a(Resources resources, CharSequence charSequence) {
        return m52079b(resources, charSequence, "%02d");
    }

    /* renamed from: b */
    public static String m52079b(Resources resources, CharSequence charSequence, String str) {
        try {
            return String.format(resources.getConfiguration().locale, str, Integer.valueOf(Integer.parseInt(String.valueOf(charSequence))));
        } catch (NumberFormatException unused) {
            return null;
        }
    }

    /* renamed from: c */
    public static int m52080c(int i14) {
        return i14 >= 12 ? 1 : 0;
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof TimeModel)) {
            return false;
        }
        TimeModel timeModel = (TimeModel) obj;
        return this.f63171g == timeModel.f63171g && this.f63172h == timeModel.f63172h && this.f63170f == timeModel.f63170f && this.f63173i == timeModel.f63173i;
    }

    public int hashCode() {
        return Arrays.hashCode(new Object[]{Integer.valueOf(this.f63170f), Integer.valueOf(this.f63171g), Integer.valueOf(this.f63172h), Integer.valueOf(this.f63173i)});
    }

    @Override // android.os.Parcelable
    public void writeToParcel(Parcel parcel, int i14) {
        parcel.writeInt(this.f63171g);
        parcel.writeInt(this.f63172h);
        parcel.writeInt(this.f63173i);
        parcel.writeInt(this.f63170f);
    }

    public TimeModel(int i14) {
        this(0, 0, 10, i14);
    }

    public TimeModel(int i14, int i15, int i16, int i17) {
        this.f63171g = i14;
        this.f63172h = i15;
        this.f63173i = i16;
        this.f63170f = i17;
        this.f63174j = m52080c(i14);
        this.f63168d = new C19103b(59);
        this.f63169e = new C19103b(i17 == 1 ? 23 : 12);
    }

    public TimeModel(Parcel parcel) {
        this(parcel.readInt(), parcel.readInt(), parcel.readInt(), parcel.readInt());
    }
}
