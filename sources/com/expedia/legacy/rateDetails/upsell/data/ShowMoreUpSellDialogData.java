package com.expedia.legacy.rateDetails.upsell.data;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UpSellCardData.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0085\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0018\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\b0\u0007\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0018\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\b0\u0007\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0018\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\b0\u0007\u0012\u0006\u0010\u000e\u001a\u00020\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\t\u0010\u001c\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\u001b\u0010\u001f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\b0\u0007HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\u001b\u0010!\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\b0\u0007HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\u001b\u0010#\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\b0\u0007HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\u0099\u0001\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u001a\b\u0002\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\b0\u00072\b\b\u0002\u0010\n\u001a\u00020\u00032\u001a\b\u0002\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\b0\u00072\b\b\u0002\u0010\f\u001a\u00020\u00032\u001a\b\u0002\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\b0\u00072\b\b\u0002\u0010\u000e\u001a\u00020\u0003HÆ\u0001J\u0006\u0010&\u001a\u00020\tJ\u0013\u0010'\u001a\u00020(2\b\u0010)\u001a\u0004\u0018\u00010*HÖ\u0003J\t\u0010+\u001a\u00020\tHÖ\u0001J\t\u0010,\u001a\u00020\u0003HÖ\u0001J\u0016\u0010-\u001a\u00020.2\u0006\u0010/\u001a\u0002002\u0006\u00101\u001a\u00020\tR\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0012R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0012R#\u0010\u0006\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0012R#\u0010\u000b\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0016R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0012R#\u0010\r\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00030\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0016R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0012¨\u00062"}, m122960d2 = {"Lcom/expedia/legacy/rateDetails/upsell/data/ShowMoreUpSellDialogData;", "Landroid/os/Parcelable;", "fareFamilyName", "", "airline", "includedListHeading", "includedAmenityList", "", "Lkotlin/Pair;", "", "paidListHeading", "paidAmenityList", "notIncludedHeading", "notIncludedAmenityList", "doneButtonText", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getFareFamilyName", "()Ljava/lang/String;", "getAirline", "getIncludedListHeading", "getIncludedAmenityList", "()Ljava/util/List;", "getPaidListHeading", "getPaidAmenityList", "getNotIncludedHeading", "getNotIncludedAmenityList", "getDoneButtonText", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "describeContents", "equals", "", "other", "", "hashCode", "toString", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class ShowMoreUpSellDialogData implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<ShowMoreUpSellDialogData> CREATOR = new Creator();

    @NotNull
    private final String airline;

    @NotNull
    private final String doneButtonText;

    @NotNull
    private final String fareFamilyName;

    @NotNull
    private final List<Pair<Integer, String>> includedAmenityList;

    @NotNull
    private final String includedListHeading;

    @NotNull
    private final List<Pair<Integer, String>> notIncludedAmenityList;

    @NotNull
    private final String notIncludedHeading;

    @NotNull
    private final List<Pair<Integer, String>> paidAmenityList;

    @NotNull
    private final String paidListHeading;

    /* compiled from: UpSellCardData.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Creator implements Parcelable.Creator<ShowMoreUpSellDialogData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ShowMoreUpSellDialogData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            int i14 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i14);
            for (int i15 = 0; i15 != i14; i15++) {
                arrayList.add(parcel.readSerializable());
            }
            String string4 = parcel.readString();
            int i16 = parcel.readInt();
            ArrayList arrayList2 = new ArrayList(i16);
            for (int i17 = 0; i17 != i16; i17++) {
                arrayList2.add(parcel.readSerializable());
            }
            String string5 = parcel.readString();
            int i18 = parcel.readInt();
            ArrayList arrayList3 = new ArrayList(i18);
            for (int i19 = 0; i19 != i18; i19++) {
                arrayList3.add(parcel.readSerializable());
            }
            return new ShowMoreUpSellDialogData(string, string2, string3, arrayList, string4, arrayList2, string5, arrayList3, parcel.readString());
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final ShowMoreUpSellDialogData[] newArray(int i14) {
            return new ShowMoreUpSellDialogData[i14];
        }
    }

    public ShowMoreUpSellDialogData(@NotNull String fareFamilyName, @NotNull String airline, @NotNull String includedListHeading, @NotNull List<Pair<Integer, String>> includedAmenityList, @NotNull String paidListHeading, @NotNull List<Pair<Integer, String>> paidAmenityList, @NotNull String notIncludedHeading, @NotNull List<Pair<Integer, String>> notIncludedAmenityList, @NotNull String doneButtonText) {
        Intrinsics.checkNotNullParameter(fareFamilyName, "fareFamilyName");
        Intrinsics.checkNotNullParameter(airline, "airline");
        Intrinsics.checkNotNullParameter(includedListHeading, "includedListHeading");
        Intrinsics.checkNotNullParameter(includedAmenityList, "includedAmenityList");
        Intrinsics.checkNotNullParameter(paidListHeading, "paidListHeading");
        Intrinsics.checkNotNullParameter(paidAmenityList, "paidAmenityList");
        Intrinsics.checkNotNullParameter(notIncludedHeading, "notIncludedHeading");
        Intrinsics.checkNotNullParameter(notIncludedAmenityList, "notIncludedAmenityList");
        Intrinsics.checkNotNullParameter(doneButtonText, "doneButtonText");
        this.fareFamilyName = fareFamilyName;
        this.airline = airline;
        this.includedListHeading = includedListHeading;
        this.includedAmenityList = includedAmenityList;
        this.paidListHeading = paidListHeading;
        this.paidAmenityList = paidAmenityList;
        this.notIncludedHeading = notIncludedHeading;
        this.notIncludedAmenityList = notIncludedAmenityList;
        this.doneButtonText = doneButtonText;
    }

    public static /* synthetic */ ShowMoreUpSellDialogData copy$default(ShowMoreUpSellDialogData showMoreUpSellDialogData, String str, String str2, String str3, List list, String str4, List list2, String str5, List list3, String str6, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = showMoreUpSellDialogData.fareFamilyName;
        }
        if ((i14 & 2) != 0) {
            str2 = showMoreUpSellDialogData.airline;
        }
        if ((i14 & 4) != 0) {
            str3 = showMoreUpSellDialogData.includedListHeading;
        }
        if ((i14 & 8) != 0) {
            list = showMoreUpSellDialogData.includedAmenityList;
        }
        if ((i14 & 16) != 0) {
            str4 = showMoreUpSellDialogData.paidListHeading;
        }
        if ((i14 & 32) != 0) {
            list2 = showMoreUpSellDialogData.paidAmenityList;
        }
        if ((i14 & 64) != 0) {
            str5 = showMoreUpSellDialogData.notIncludedHeading;
        }
        if ((i14 & 128) != 0) {
            list3 = showMoreUpSellDialogData.notIncludedAmenityList;
        }
        if ((i14 & 256) != 0) {
            str6 = showMoreUpSellDialogData.doneButtonText;
        }
        List list4 = list3;
        String str7 = str6;
        List list5 = list2;
        String str8 = str5;
        String str9 = str4;
        String str10 = str3;
        return showMoreUpSellDialogData.copy(str, str2, str10, list, str9, list5, str8, list4, str7);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getFareFamilyName() {
        return this.fareFamilyName;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getAirline() {
        return this.airline;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getIncludedListHeading() {
        return this.includedListHeading;
    }

    @NotNull
    public final List<Pair<Integer, String>> component4() {
        return this.includedAmenityList;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getPaidListHeading() {
        return this.paidListHeading;
    }

    @NotNull
    public final List<Pair<Integer, String>> component6() {
        return this.paidAmenityList;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getNotIncludedHeading() {
        return this.notIncludedHeading;
    }

    @NotNull
    public final List<Pair<Integer, String>> component8() {
        return this.notIncludedAmenityList;
    }

    @NotNull
    /* renamed from: component9, reason: from getter */
    public final String getDoneButtonText() {
        return this.doneButtonText;
    }

    @NotNull
    public final ShowMoreUpSellDialogData copy(@NotNull String fareFamilyName, @NotNull String airline, @NotNull String includedListHeading, @NotNull List<Pair<Integer, String>> includedAmenityList, @NotNull String paidListHeading, @NotNull List<Pair<Integer, String>> paidAmenityList, @NotNull String notIncludedHeading, @NotNull List<Pair<Integer, String>> notIncludedAmenityList, @NotNull String doneButtonText) {
        Intrinsics.checkNotNullParameter(fareFamilyName, "fareFamilyName");
        Intrinsics.checkNotNullParameter(airline, "airline");
        Intrinsics.checkNotNullParameter(includedListHeading, "includedListHeading");
        Intrinsics.checkNotNullParameter(includedAmenityList, "includedAmenityList");
        Intrinsics.checkNotNullParameter(paidListHeading, "paidListHeading");
        Intrinsics.checkNotNullParameter(paidAmenityList, "paidAmenityList");
        Intrinsics.checkNotNullParameter(notIncludedHeading, "notIncludedHeading");
        Intrinsics.checkNotNullParameter(notIncludedAmenityList, "notIncludedAmenityList");
        Intrinsics.checkNotNullParameter(doneButtonText, "doneButtonText");
        return new ShowMoreUpSellDialogData(fareFamilyName, airline, includedListHeading, includedAmenityList, paidListHeading, paidAmenityList, notIncludedHeading, notIncludedAmenityList, doneButtonText);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShowMoreUpSellDialogData)) {
            return false;
        }
        ShowMoreUpSellDialogData showMoreUpSellDialogData = (ShowMoreUpSellDialogData) other;
        return Intrinsics.m123810e(this.fareFamilyName, showMoreUpSellDialogData.fareFamilyName) && Intrinsics.m123810e(this.airline, showMoreUpSellDialogData.airline) && Intrinsics.m123810e(this.includedListHeading, showMoreUpSellDialogData.includedListHeading) && Intrinsics.m123810e(this.includedAmenityList, showMoreUpSellDialogData.includedAmenityList) && Intrinsics.m123810e(this.paidListHeading, showMoreUpSellDialogData.paidListHeading) && Intrinsics.m123810e(this.paidAmenityList, showMoreUpSellDialogData.paidAmenityList) && Intrinsics.m123810e(this.notIncludedHeading, showMoreUpSellDialogData.notIncludedHeading) && Intrinsics.m123810e(this.notIncludedAmenityList, showMoreUpSellDialogData.notIncludedAmenityList) && Intrinsics.m123810e(this.doneButtonText, showMoreUpSellDialogData.doneButtonText);
    }

    @NotNull
    public final String getAirline() {
        return this.airline;
    }

    @NotNull
    public final String getDoneButtonText() {
        return this.doneButtonText;
    }

    @NotNull
    public final String getFareFamilyName() {
        return this.fareFamilyName;
    }

    @NotNull
    public final List<Pair<Integer, String>> getIncludedAmenityList() {
        return this.includedAmenityList;
    }

    @NotNull
    public final String getIncludedListHeading() {
        return this.includedListHeading;
    }

    @NotNull
    public final List<Pair<Integer, String>> getNotIncludedAmenityList() {
        return this.notIncludedAmenityList;
    }

    @NotNull
    public final String getNotIncludedHeading() {
        return this.notIncludedHeading;
    }

    @NotNull
    public final List<Pair<Integer, String>> getPaidAmenityList() {
        return this.paidAmenityList;
    }

    @NotNull
    public final String getPaidListHeading() {
        return this.paidListHeading;
    }

    public int hashCode() {
        return (((((((((((((((this.fareFamilyName.hashCode() * 31) + this.airline.hashCode()) * 31) + this.includedListHeading.hashCode()) * 31) + this.includedAmenityList.hashCode()) * 31) + this.paidListHeading.hashCode()) * 31) + this.paidAmenityList.hashCode()) * 31) + this.notIncludedHeading.hashCode()) * 31) + this.notIncludedAmenityList.hashCode()) * 31) + this.doneButtonText.hashCode();
    }

    @NotNull
    public String toString() {
        return "ShowMoreUpSellDialogData(fareFamilyName=" + this.fareFamilyName + ", airline=" + this.airline + ", includedListHeading=" + this.includedListHeading + ", includedAmenityList=" + this.includedAmenityList + ", paidListHeading=" + this.paidListHeading + ", paidAmenityList=" + this.paidAmenityList + ", notIncludedHeading=" + this.notIncludedHeading + ", notIncludedAmenityList=" + this.notIncludedAmenityList + ", doneButtonText=" + this.doneButtonText + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.fareFamilyName);
        dest.writeString(this.airline);
        dest.writeString(this.includedListHeading);
        List<Pair<Integer, String>> list = this.includedAmenityList;
        dest.writeInt(list.size());
        Iterator<Pair<Integer, String>> it = list.iterator();
        while (it.hasNext()) {
            dest.writeSerializable(it.next());
        }
        dest.writeString(this.paidListHeading);
        List<Pair<Integer, String>> list2 = this.paidAmenityList;
        dest.writeInt(list2.size());
        Iterator<Pair<Integer, String>> it4 = list2.iterator();
        while (it4.hasNext()) {
            dest.writeSerializable(it4.next());
        }
        dest.writeString(this.notIncludedHeading);
        List<Pair<Integer, String>> list3 = this.notIncludedAmenityList;
        dest.writeInt(list3.size());
        Iterator<Pair<Integer, String>> it5 = list3.iterator();
        while (it5.hasNext()) {
            dest.writeSerializable(it5.next());
        }
        dest.writeString(this.doneButtonText);
    }
}
