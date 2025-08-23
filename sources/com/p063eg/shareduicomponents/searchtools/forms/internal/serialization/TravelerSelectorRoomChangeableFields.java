package com.p063eg.shareduicomponents.searchtools.forms.internal.serialization;

import android.os.Parcel;
import android.os.Parcelable;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelerSelectorRoomChangeableFields.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0081\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nJ\u001d\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u0010\u0010\u0011J\r\u0010\u0012\u001a\u00020\r¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0015\u001a\u00020\u0014HÖ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0013J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b\u001d\u0010'R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b(\u0010&\u001a\u0004\b)\u0010'¨\u0006*"}, m122960d2 = {"Lcom/eg/shareduicomponents/searchtools/forms/internal/serialization/TravelerSelectorRoomChangeableFields;", "Landroid/os/Parcelable;", "Lcom/eg/shareduicomponents/searchtools/forms/internal/serialization/AdultsChangeableFields;", "adults", "Lcom/eg/shareduicomponents/searchtools/forms/internal/serialization/ChildrenChangeableFields;", "children", "Lcom/eg/shareduicomponents/searchtools/forms/internal/serialization/InfantsChangeableFields;", "infantsOnLap", "infantsInSeat", "<init>", "(Lcom/eg/shareduicomponents/searchtools/forms/internal/serialization/AdultsChangeableFields;Lcom/eg/shareduicomponents/searchtools/forms/internal/serialization/ChildrenChangeableFields;Lcom/eg/shareduicomponents/searchtools/forms/internal/serialization/InfantsChangeableFields;Lcom/eg/shareduicomponents/searchtools/forms/internal/serialization/InfantsChangeableFields;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lcom/eg/shareduicomponents/searchtools/forms/internal/serialization/AdultsChangeableFields;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/eg/shareduicomponents/searchtools/forms/internal/serialization/AdultsChangeableFields;", "e", "Lcom/eg/shareduicomponents/searchtools/forms/internal/serialization/ChildrenChangeableFields;", "b", "()Lcom/eg/shareduicomponents/searchtools/forms/internal/serialization/ChildrenChangeableFields;", PhoneLaunchActivity.TAG, "Lcom/eg/shareduicomponents/searchtools/forms/internal/serialization/InfantsChangeableFields;", "()Lcom/eg/shareduicomponents/searchtools/forms/internal/serialization/InfantsChangeableFields;", "g", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes2.dex */
public final /* data */ class TravelerSelectorRoomChangeableFields implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<TravelerSelectorRoomChangeableFields> CREATOR = new C9464a();

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AdultsChangeableFields adults;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final ChildrenChangeableFields children;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final InfantsChangeableFields infantsOnLap;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final InfantsChangeableFields infantsInSeat;

    /* compiled from: TravelerSelectorRoomChangeableFields.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.shareduicomponents.searchtools.forms.internal.serialization.TravelerSelectorRoomChangeableFields$a */
    public static final class C9464a implements Parcelable.Creator<TravelerSelectorRoomChangeableFields> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final TravelerSelectorRoomChangeableFields createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new TravelerSelectorRoomChangeableFields(AdultsChangeableFields.CREATOR.createFromParcel(parcel), ChildrenChangeableFields.CREATOR.createFromParcel(parcel), parcel.readInt() == 0 ? null : InfantsChangeableFields.CREATOR.createFromParcel(parcel), parcel.readInt() != 0 ? InfantsChangeableFields.CREATOR.createFromParcel(parcel) : null);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final TravelerSelectorRoomChangeableFields[] newArray(int i14) {
            return new TravelerSelectorRoomChangeableFields[i14];
        }
    }

    public TravelerSelectorRoomChangeableFields(@NotNull AdultsChangeableFields adults, @NotNull ChildrenChangeableFields children, InfantsChangeableFields infantsChangeableFields, InfantsChangeableFields infantsChangeableFields2) {
        Intrinsics.checkNotNullParameter(adults, "adults");
        Intrinsics.checkNotNullParameter(children, "children");
        this.adults = adults;
        this.children = children;
        this.infantsOnLap = infantsChangeableFields;
        this.infantsInSeat = infantsChangeableFields2;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final AdultsChangeableFields getAdults() {
        return this.adults;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ChildrenChangeableFields getChildren() {
        return this.children;
    }

    /* renamed from: c, reason: from getter */
    public final InfantsChangeableFields getInfantsInSeat() {
        return this.infantsInSeat;
    }

    /* renamed from: d, reason: from getter */
    public final InfantsChangeableFields getInfantsOnLap() {
        return this.infantsOnLap;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TravelerSelectorRoomChangeableFields)) {
            return false;
        }
        TravelerSelectorRoomChangeableFields travelerSelectorRoomChangeableFields = (TravelerSelectorRoomChangeableFields) other;
        return Intrinsics.m123810e(this.adults, travelerSelectorRoomChangeableFields.adults) && Intrinsics.m123810e(this.children, travelerSelectorRoomChangeableFields.children) && Intrinsics.m123810e(this.infantsOnLap, travelerSelectorRoomChangeableFields.infantsOnLap) && Intrinsics.m123810e(this.infantsInSeat, travelerSelectorRoomChangeableFields.infantsInSeat);
    }

    public int hashCode() {
        int iHashCode = ((this.adults.hashCode() * 31) + this.children.hashCode()) * 31;
        InfantsChangeableFields infantsChangeableFields = this.infantsOnLap;
        int iHashCode2 = (iHashCode + (infantsChangeableFields == null ? 0 : infantsChangeableFields.hashCode())) * 31;
        InfantsChangeableFields infantsChangeableFields2 = this.infantsInSeat;
        return iHashCode2 + (infantsChangeableFields2 != null ? infantsChangeableFields2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TravelerSelectorRoomChangeableFields(adults=" + this.adults + ", children=" + this.children + ", infantsOnLap=" + this.infantsOnLap + ", infantsInSeat=" + this.infantsInSeat + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        this.adults.writeToParcel(dest, flags);
        this.children.writeToParcel(dest, flags);
        InfantsChangeableFields infantsChangeableFields = this.infantsOnLap;
        if (infantsChangeableFields == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            infantsChangeableFields.writeToParcel(dest, flags);
        }
        InfantsChangeableFields infantsChangeableFields2 = this.infantsInSeat;
        if (infantsChangeableFields2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            infantsChangeableFields2.writeToParcel(dest, flags);
        }
    }
}
