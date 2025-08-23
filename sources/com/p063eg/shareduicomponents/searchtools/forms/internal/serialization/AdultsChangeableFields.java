package com.p063eg.shareduicomponents.searchtools.forms.internal.serialization;

import android.os.Parcel;
import android.os.Parcelable;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AdultsChangeableFields.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0081\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\f\u001a\u00020\u000b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000e\u001a\u00020\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u000fJ\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u001e\u0010\u001cR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\u000f¨\u0006\""}, m122960d2 = {"Lcom/eg/shareduicomponents/searchtools/forms/internal/serialization/AdultsChangeableFields;", "Landroid/os/Parcelable;", "", "min", "max", "value", "<init>", "(Ljava/lang/Integer;Ljava/lang/Integer;I)V", "Landroid/os/Parcel;", "dest", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/Integer;", "b", "()Ljava/lang/Integer;", "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PhoneLaunchActivity.TAG, "I", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class AdultsChangeableFields implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<AdultsChangeableFields> CREATOR = new C9459a();

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Integer min;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Integer max;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final int value;

    /* compiled from: AdultsChangeableFields.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.shareduicomponents.searchtools.forms.internal.serialization.AdultsChangeableFields$a */
    public static final class C9459a implements Parcelable.Creator<AdultsChangeableFields> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final AdultsChangeableFields createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new AdultsChangeableFields(parcel.readInt() == 0 ? null : Integer.valueOf(parcel.readInt()), parcel.readInt() != 0 ? Integer.valueOf(parcel.readInt()) : null, parcel.readInt());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final AdultsChangeableFields[] newArray(int i14) {
            return new AdultsChangeableFields[i14];
        }
    }

    public AdultsChangeableFields(Integer num, Integer num2, int i14) {
        this.min = num;
        this.max = num2;
        this.value = i14;
    }

    /* renamed from: a, reason: from getter */
    public final Integer getMax() {
        return this.max;
    }

    /* renamed from: b, reason: from getter */
    public final Integer getMin() {
        return this.min;
    }

    /* renamed from: c, reason: from getter */
    public final int getValue() {
        return this.value;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdultsChangeableFields)) {
            return false;
        }
        AdultsChangeableFields adultsChangeableFields = (AdultsChangeableFields) other;
        return Intrinsics.m123810e(this.min, adultsChangeableFields.min) && Intrinsics.m123810e(this.max, adultsChangeableFields.max) && this.value == adultsChangeableFields.value;
    }

    public int hashCode() {
        Integer num = this.min;
        int iHashCode = (num == null ? 0 : num.hashCode()) * 31;
        Integer num2 = this.max;
        return ((iHashCode + (num2 != null ? num2.hashCode() : 0)) * 31) + Integer.hashCode(this.value);
    }

    @NotNull
    public String toString() {
        return "AdultsChangeableFields(min=" + this.min + ", max=" + this.max + ", value=" + this.value + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        Integer num = this.min;
        if (num == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num.intValue());
        }
        Integer num2 = this.max;
        if (num2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(num2.intValue());
        }
        dest.writeInt(this.value);
    }
}
