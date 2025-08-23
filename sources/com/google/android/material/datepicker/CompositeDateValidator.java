package com.google.android.material.datepicker;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.material.datepicker.CalendarConstraints;
import java.util.ArrayList;
import java.util.List;
import p397l3.C42826i;

/* loaded from: classes10.dex */
public final class CompositeDateValidator implements CalendarConstraints.DateValidator {

    /* renamed from: d */
    @NonNull
    public final InterfaceC18914d f61946d;

    /* renamed from: e */
    @NonNull
    public final List<CalendarConstraints.DateValidator> f61947e;

    /* renamed from: f */
    public static final InterfaceC18914d f61944f = new C18911a();

    /* renamed from: g */
    public static final InterfaceC18914d f61945g = new C18912b();
    public static final Parcelable.Creator<CompositeDateValidator> CREATOR = new C18913c();

    /* renamed from: com.google.android.material.datepicker.CompositeDateValidator$a */
    public class C18911a implements InterfaceC18914d {
        @Override // com.google.android.material.datepicker.CompositeDateValidator.InterfaceC18914d
        public int getId() {
            return 1;
        }

        @Override // com.google.android.material.datepicker.CompositeDateValidator.InterfaceC18914d
        public boolean isValid(@NonNull List<CalendarConstraints.DateValidator> list, long j14) {
            for (CalendarConstraints.DateValidator dateValidator : list) {
                if (dateValidator != null && dateValidator.isValid(j14)) {
                    return true;
                }
            }
            return false;
        }
    }

    /* renamed from: com.google.android.material.datepicker.CompositeDateValidator$b */
    public class C18912b implements InterfaceC18914d {
        @Override // com.google.android.material.datepicker.CompositeDateValidator.InterfaceC18914d
        public int getId() {
            return 2;
        }

        @Override // com.google.android.material.datepicker.CompositeDateValidator.InterfaceC18914d
        public boolean isValid(@NonNull List<CalendarConstraints.DateValidator> list, long j14) {
            for (CalendarConstraints.DateValidator dateValidator : list) {
                if (dateValidator != null && !dateValidator.isValid(j14)) {
                    return false;
                }
            }
            return true;
        }
    }

    /* renamed from: com.google.android.material.datepicker.CompositeDateValidator$c */
    public class C18913c implements Parcelable.Creator<CompositeDateValidator> {
        @Override // android.os.Parcelable.Creator
        @NonNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CompositeDateValidator createFromParcel(@NonNull Parcel parcel) {
            ArrayList arrayList = parcel.readArrayList(CalendarConstraints.DateValidator.class.getClassLoader());
            int i14 = parcel.readInt();
            InterfaceC18914d interfaceC18914d = (i14 != 2 && i14 == 1) ? CompositeDateValidator.f61944f : CompositeDateValidator.f61945g;
            return new CompositeDateValidator((List) C42826i.m135060g(arrayList), interfaceC18914d, null);
        }

        @Override // android.os.Parcelable.Creator
        @NonNull
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CompositeDateValidator[] newArray(int i14) {
            return new CompositeDateValidator[i14];
        }
    }

    /* renamed from: com.google.android.material.datepicker.CompositeDateValidator$d */
    public interface InterfaceC18914d {
        int getId();

        boolean isValid(@NonNull List<CalendarConstraints.DateValidator> list, long j14);
    }

    public /* synthetic */ CompositeDateValidator(List list, InterfaceC18914d interfaceC18914d, C18911a c18911a) {
        this(list, interfaceC18914d);
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CompositeDateValidator)) {
            return false;
        }
        CompositeDateValidator compositeDateValidator = (CompositeDateValidator) obj;
        return this.f61947e.equals(compositeDateValidator.f61947e) && this.f61946d.getId() == compositeDateValidator.f61946d.getId();
    }

    public int hashCode() {
        return this.f61947e.hashCode();
    }

    @Override // com.google.android.material.datepicker.CalendarConstraints.DateValidator
    public boolean isValid(long j14) {
        return this.f61946d.isValid(this.f61947e, j14);
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i14) {
        parcel.writeList(this.f61947e);
        parcel.writeInt(this.f61946d.getId());
    }

    public CompositeDateValidator(@NonNull List<CalendarConstraints.DateValidator> list, InterfaceC18914d interfaceC18914d) {
        this.f61947e = list;
        this.f61946d = interfaceC18914d;
    }
}
