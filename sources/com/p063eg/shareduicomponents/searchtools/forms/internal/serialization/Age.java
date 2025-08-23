package com.p063eg.shareduicomponents.searchtools.forms.internal.serialization;

import android.os.Parcel;
import android.os.Parcelable;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Age.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\b\u0081\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u001d\u0010\r\u001a\u00020\f2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0010J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0012R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\u0012R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001a\u001a\u0004\b\u001f\u0010\u0012¨\u0006 "}, m122960d2 = {"Lcom/eg/shareduicomponents/searchtools/forms/internal/serialization/Age;", "Landroid/os/Parcelable;", "", "errorMessage", "optionLabel", "optionValue", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class Age implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<Age> CREATOR = new C9460a();

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String errorMessage;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String optionLabel;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String optionValue;

    /* compiled from: Age.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.shareduicomponents.searchtools.forms.internal.serialization.Age$a */
    public static final class C9460a implements Parcelable.Creator<Age> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final Age createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new Age(parcel.readString(), parcel.readString(), parcel.readString());
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final Age[] newArray(int i14) {
            return new Age[i14];
        }
    }

    public Age(String str, @NotNull String optionLabel, @NotNull String optionValue) {
        Intrinsics.checkNotNullParameter(optionLabel, "optionLabel");
        Intrinsics.checkNotNullParameter(optionValue, "optionValue");
        this.errorMessage = str;
        this.optionLabel = optionLabel;
        this.optionValue = optionValue;
    }

    /* renamed from: a, reason: from getter */
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getOptionLabel() {
        return this.optionLabel;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getOptionValue() {
        return this.optionValue;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Age)) {
            return false;
        }
        Age age = (Age) other;
        return Intrinsics.m123810e(this.errorMessage, age.errorMessage) && Intrinsics.m123810e(this.optionLabel, age.optionLabel) && Intrinsics.m123810e(this.optionValue, age.optionValue);
    }

    public int hashCode() {
        String str = this.errorMessage;
        return ((((str == null ? 0 : str.hashCode()) * 31) + this.optionLabel.hashCode()) * 31) + this.optionValue.hashCode();
    }

    @NotNull
    public String toString() {
        return "Age(errorMessage=" + this.errorMessage + ", optionLabel=" + this.optionLabel + ", optionValue=" + this.optionValue + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.errorMessage);
        dest.writeString(this.optionLabel);
        dest.writeString(this.optionValue);
    }
}
