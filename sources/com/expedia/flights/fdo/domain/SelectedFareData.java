package com.expedia.flights.fdo.domain;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.ak2;
import org.jetbrains.annotations.NotNull;

/* compiled from: SelectedFareData.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u001d\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0014\u0010\u0015J\r\u0010\u0016\u001a\u00020\u0011¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0019J\u0018\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u0019J\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u0019J\u0010\u0010 \u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b \u0010!Jf\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\f\u001a\u00020\u000bHÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010\u0019J\u0010\u0010%\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b%\u0010\u0017J\u001a\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010+\u001a\u0004\b,\u0010\u0019R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010+\u001a\u0004\b-\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010+\u001a\u0004\b.\u0010\u0019R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010/\u001a\u0004\b0\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\t\u0010+\u001a\u0004\b1\u0010\u0019R\u0019\u0010\n\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010+\u001a\u0004\b2\u0010\u0019R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u00103\u001a\u0004\b4\u0010!¨\u00065"}, m122960d2 = {"Lcom/expedia/flights/fdo/domain/SelectedFareData;", "Landroid/os/Parcelable;", "", "journeyIdentifier", "upsellToken", "lastSelectedOfferToken", "", "Lcom/expedia/flights/fdo/domain/TravelerDetailInput;", "travelerDetails", "multiItemId", "tripType", "Lmd0/ak2;", "packageType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lmd0/ak2;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Ljava/util/List;", "component5", "component6", "component7", "()Lmd0/ak2;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Lmd0/ak2;)Lcom/expedia/flights/fdo/domain/SelectedFareData;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getJourneyIdentifier", "getUpsellToken", "getLastSelectedOfferToken", "Ljava/util/List;", "getTravelerDetails", "getMultiItemId", "getTripType", "Lmd0/ak2;", "getPackageType", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class SelectedFareData implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<SelectedFareData> CREATOR = new Creator();

    @NotNull
    private final String journeyIdentifier;
    private final String lastSelectedOfferToken;
    private final String multiItemId;

    @NotNull
    private final ak2 packageType;
    private final List<TravelerDetailInput> travelerDetails;
    private final String tripType;
    private final String upsellToken;

    /* compiled from: SelectedFareData.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Creator implements Parcelable.Creator<SelectedFareData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SelectedFareData createFromParcel(Parcel parcel) {
            ArrayList arrayList;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            if (parcel.readInt() == 0) {
                arrayList = null;
            } else {
                int i14 = parcel.readInt();
                ArrayList arrayList2 = new ArrayList(i14);
                for (int i15 = 0; i15 != i14; i15++) {
                    arrayList2.add(TravelerDetailInput.CREATOR.createFromParcel(parcel));
                }
                arrayList = arrayList2;
            }
            return new SelectedFareData(string, string2, string3, arrayList, parcel.readString(), parcel.readString(), ak2.valueOf(parcel.readString()));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final SelectedFareData[] newArray(int i14) {
            return new SelectedFareData[i14];
        }
    }

    public SelectedFareData(@NotNull String journeyIdentifier, String str, String str2, List<TravelerDetailInput> list, String str3, String str4, @NotNull ak2 packageType) {
        Intrinsics.checkNotNullParameter(journeyIdentifier, "journeyIdentifier");
        Intrinsics.checkNotNullParameter(packageType, "packageType");
        this.journeyIdentifier = journeyIdentifier;
        this.upsellToken = str;
        this.lastSelectedOfferToken = str2;
        this.travelerDetails = list;
        this.multiItemId = str3;
        this.tripType = str4;
        this.packageType = packageType;
    }

    public static /* synthetic */ SelectedFareData copy$default(SelectedFareData selectedFareData, String str, String str2, String str3, List list, String str4, String str5, ak2 ak2Var, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = selectedFareData.journeyIdentifier;
        }
        if ((i14 & 2) != 0) {
            str2 = selectedFareData.upsellToken;
        }
        if ((i14 & 4) != 0) {
            str3 = selectedFareData.lastSelectedOfferToken;
        }
        if ((i14 & 8) != 0) {
            list = selectedFareData.travelerDetails;
        }
        if ((i14 & 16) != 0) {
            str4 = selectedFareData.multiItemId;
        }
        if ((i14 & 32) != 0) {
            str5 = selectedFareData.tripType;
        }
        if ((i14 & 64) != 0) {
            ak2Var = selectedFareData.packageType;
        }
        String str6 = str5;
        ak2 ak2Var2 = ak2Var;
        String str7 = str4;
        String str8 = str3;
        return selectedFareData.copy(str, str2, str8, list, str7, str6, ak2Var2);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getJourneyIdentifier() {
        return this.journeyIdentifier;
    }

    /* renamed from: component2, reason: from getter */
    public final String getUpsellToken() {
        return this.upsellToken;
    }

    /* renamed from: component3, reason: from getter */
    public final String getLastSelectedOfferToken() {
        return this.lastSelectedOfferToken;
    }

    public final List<TravelerDetailInput> component4() {
        return this.travelerDetails;
    }

    /* renamed from: component5, reason: from getter */
    public final String getMultiItemId() {
        return this.multiItemId;
    }

    /* renamed from: component6, reason: from getter */
    public final String getTripType() {
        return this.tripType;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final ak2 getPackageType() {
        return this.packageType;
    }

    @NotNull
    public final SelectedFareData copy(@NotNull String journeyIdentifier, String upsellToken, String lastSelectedOfferToken, List<TravelerDetailInput> travelerDetails, String multiItemId, String tripType, @NotNull ak2 packageType) {
        Intrinsics.checkNotNullParameter(journeyIdentifier, "journeyIdentifier");
        Intrinsics.checkNotNullParameter(packageType, "packageType");
        return new SelectedFareData(journeyIdentifier, upsellToken, lastSelectedOfferToken, travelerDetails, multiItemId, tripType, packageType);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectedFareData)) {
            return false;
        }
        SelectedFareData selectedFareData = (SelectedFareData) other;
        return Intrinsics.m123810e(this.journeyIdentifier, selectedFareData.journeyIdentifier) && Intrinsics.m123810e(this.upsellToken, selectedFareData.upsellToken) && Intrinsics.m123810e(this.lastSelectedOfferToken, selectedFareData.lastSelectedOfferToken) && Intrinsics.m123810e(this.travelerDetails, selectedFareData.travelerDetails) && Intrinsics.m123810e(this.multiItemId, selectedFareData.multiItemId) && Intrinsics.m123810e(this.tripType, selectedFareData.tripType) && this.packageType == selectedFareData.packageType;
    }

    @NotNull
    public final String getJourneyIdentifier() {
        return this.journeyIdentifier;
    }

    public final String getLastSelectedOfferToken() {
        return this.lastSelectedOfferToken;
    }

    public final String getMultiItemId() {
        return this.multiItemId;
    }

    @NotNull
    public final ak2 getPackageType() {
        return this.packageType;
    }

    public final List<TravelerDetailInput> getTravelerDetails() {
        return this.travelerDetails;
    }

    public final String getTripType() {
        return this.tripType;
    }

    public final String getUpsellToken() {
        return this.upsellToken;
    }

    public int hashCode() {
        int iHashCode = this.journeyIdentifier.hashCode() * 31;
        String str = this.upsellToken;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.lastSelectedOfferToken;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<TravelerDetailInput> list = this.travelerDetails;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.multiItemId;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.tripType;
        return ((iHashCode5 + (str4 != null ? str4.hashCode() : 0)) * 31) + this.packageType.hashCode();
    }

    @NotNull
    public String toString() {
        return "SelectedFareData(journeyIdentifier=" + this.journeyIdentifier + ", upsellToken=" + this.upsellToken + ", lastSelectedOfferToken=" + this.lastSelectedOfferToken + ", travelerDetails=" + this.travelerDetails + ", multiItemId=" + this.multiItemId + ", tripType=" + this.tripType + ", packageType=" + this.packageType + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.journeyIdentifier);
        dest.writeString(this.upsellToken);
        dest.writeString(this.lastSelectedOfferToken);
        List<TravelerDetailInput> list = this.travelerDetails;
        if (list == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(list.size());
            Iterator<TravelerDetailInput> it = list.iterator();
            while (it.hasNext()) {
                it.next().writeToParcel(dest, flags);
            }
        }
        dest.writeString(this.multiItemId);
        dest.writeString(this.tripType);
        dest.writeString(this.packageType.name());
    }

    public /* synthetic */ SelectedFareData(String str, String str2, String str3, List list, String str4, String str5, ak2 ak2Var, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? null : list, (i14 & 16) != 0 ? null : str4, (i14 & 32) != 0 ? null : str5, (i14 & 64) != 0 ? ak2.f187883l : ak2Var);
    }
}
