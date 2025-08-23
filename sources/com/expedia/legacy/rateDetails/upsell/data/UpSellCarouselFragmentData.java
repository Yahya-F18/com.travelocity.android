package com.expedia.legacy.rateDetails.upsell.data;

import android.os.Parcel;
import android.os.Parcelable;
import com.expedia.analytics.appsflyer.AppsFlyerConstants;
import com.expedia.bookings.platformfeatures.Money;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: UpSellCardData.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B=\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\n\u001a\u00020\u000b¢\u0006\u0004\b\f\u0010\rJ\u000e\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019J\u0018\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002J\t\u0010\u001e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001f\u001a\u00020\u0003HÆ\u0003J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\t0\bHÆ\u0003J\t\u0010#\u001a\u00020\u000bHÆ\u0003JK\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\n\u001a\u00020\u000bHÆ\u0001J\u0006\u0010%\u001a\u00020\u0019J\u0013\u0010&\u001a\u00020\u000b2\b\u0010'\u001a\u0004\u0018\u00010(HÖ\u0003J\t\u0010)\u001a\u00020\u0019HÖ\u0001J\t\u0010*\u001a\u00020\u0003HÖ\u0001J\u0016\u0010+\u001a\u00020\u00172\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020\u0019R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u0015¨\u0006/"}, m122960d2 = {"Lcom/expedia/legacy/rateDetails/upsell/data/UpSellCarouselFragmentData;", "Landroid/os/Parcelable;", "upgradeFareString", "", "originDestinationString", "airlineWithTimeString", "airlineString", "upsellDataCard", "", "Lcom/expedia/legacy/rateDetails/upsell/data/UpSellCardData;", "isSplitTicket", "", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Z)V", "getUpgradeFareString", "()Ljava/lang/String;", "getOriginDestinationString", "getAirlineWithTimeString", "getAirlineString", "getUpsellDataCard", "()Ljava/util/List;", "()Z", "updateDeltaPrices", "", "selectedOption", "", "subtract", AppsFlyerConstants.PRICE, "Lcom/expedia/bookings/platformfeatures/Money;", "selectedPrice", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "describeContents", "equals", "other", "", "hashCode", "toString", "writeToParcel", "dest", "Landroid/os/Parcel;", "flags", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final /* data */ class UpSellCarouselFragmentData implements Parcelable {
    public static final int $stable = 8;

    @NotNull
    public static final Parcelable.Creator<UpSellCarouselFragmentData> CREATOR = new Creator();

    @NotNull
    private final String airlineString;

    @NotNull
    private final String airlineWithTimeString;
    private final boolean isSplitTicket;

    @NotNull
    private final String originDestinationString;

    @NotNull
    private final String upgradeFareString;

    @NotNull
    private final List<UpSellCardData> upsellDataCard;

    /* compiled from: UpSellCardData.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Creator implements Parcelable.Creator<UpSellCarouselFragmentData> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final UpSellCarouselFragmentData createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            int i14 = parcel.readInt();
            ArrayList arrayList = new ArrayList(i14);
            for (int i15 = 0; i15 != i14; i15++) {
                arrayList.add(UpSellCardData.CREATOR.createFromParcel(parcel));
            }
            return new UpSellCarouselFragmentData(string, string2, string3, string4, arrayList, parcel.readInt() != 0);
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final UpSellCarouselFragmentData[] newArray(int i14) {
            return new UpSellCarouselFragmentData[i14];
        }
    }

    public UpSellCarouselFragmentData(@NotNull String upgradeFareString, @NotNull String originDestinationString, @NotNull String airlineWithTimeString, @NotNull String airlineString, @NotNull List<UpSellCardData> upsellDataCard, boolean z14) {
        Intrinsics.checkNotNullParameter(upgradeFareString, "upgradeFareString");
        Intrinsics.checkNotNullParameter(originDestinationString, "originDestinationString");
        Intrinsics.checkNotNullParameter(airlineWithTimeString, "airlineWithTimeString");
        Intrinsics.checkNotNullParameter(airlineString, "airlineString");
        Intrinsics.checkNotNullParameter(upsellDataCard, "upsellDataCard");
        this.upgradeFareString = upgradeFareString;
        this.originDestinationString = originDestinationString;
        this.airlineWithTimeString = airlineWithTimeString;
        this.airlineString = airlineString;
        this.upsellDataCard = upsellDataCard;
        this.isSplitTicket = z14;
    }

    public static /* synthetic */ UpSellCarouselFragmentData copy$default(UpSellCarouselFragmentData upSellCarouselFragmentData, String str, String str2, String str3, String str4, List list, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = upSellCarouselFragmentData.upgradeFareString;
        }
        if ((i14 & 2) != 0) {
            str2 = upSellCarouselFragmentData.originDestinationString;
        }
        if ((i14 & 4) != 0) {
            str3 = upSellCarouselFragmentData.airlineWithTimeString;
        }
        if ((i14 & 8) != 0) {
            str4 = upSellCarouselFragmentData.airlineString;
        }
        if ((i14 & 16) != 0) {
            list = upSellCarouselFragmentData.upsellDataCard;
        }
        if ((i14 & 32) != 0) {
            z14 = upSellCarouselFragmentData.isSplitTicket;
        }
        List list2 = list;
        boolean z15 = z14;
        return upSellCarouselFragmentData.copy(str, str2, str3, str4, list2, z15);
    }

    private final void subtract(Money price, Money selectedPrice) {
        price.subtract(selectedPrice);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getUpgradeFareString() {
        return this.upgradeFareString;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getOriginDestinationString() {
        return this.originDestinationString;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getAirlineWithTimeString() {
        return this.airlineWithTimeString;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getAirlineString() {
        return this.airlineString;
    }

    @NotNull
    public final List<UpSellCardData> component5() {
        return this.upsellDataCard;
    }

    /* renamed from: component6, reason: from getter */
    public final boolean getIsSplitTicket() {
        return this.isSplitTicket;
    }

    @NotNull
    public final UpSellCarouselFragmentData copy(@NotNull String upgradeFareString, @NotNull String originDestinationString, @NotNull String airlineWithTimeString, @NotNull String airlineString, @NotNull List<UpSellCardData> upsellDataCard, boolean isSplitTicket) {
        Intrinsics.checkNotNullParameter(upgradeFareString, "upgradeFareString");
        Intrinsics.checkNotNullParameter(originDestinationString, "originDestinationString");
        Intrinsics.checkNotNullParameter(airlineWithTimeString, "airlineWithTimeString");
        Intrinsics.checkNotNullParameter(airlineString, "airlineString");
        Intrinsics.checkNotNullParameter(upsellDataCard, "upsellDataCard");
        return new UpSellCarouselFragmentData(upgradeFareString, originDestinationString, airlineWithTimeString, airlineString, upsellDataCard, isSplitTicket);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UpSellCarouselFragmentData)) {
            return false;
        }
        UpSellCarouselFragmentData upSellCarouselFragmentData = (UpSellCarouselFragmentData) other;
        return Intrinsics.m123810e(this.upgradeFareString, upSellCarouselFragmentData.upgradeFareString) && Intrinsics.m123810e(this.originDestinationString, upSellCarouselFragmentData.originDestinationString) && Intrinsics.m123810e(this.airlineWithTimeString, upSellCarouselFragmentData.airlineWithTimeString) && Intrinsics.m123810e(this.airlineString, upSellCarouselFragmentData.airlineString) && Intrinsics.m123810e(this.upsellDataCard, upSellCarouselFragmentData.upsellDataCard) && this.isSplitTicket == upSellCarouselFragmentData.isSplitTicket;
    }

    @NotNull
    public final String getAirlineString() {
        return this.airlineString;
    }

    @NotNull
    public final String getAirlineWithTimeString() {
        return this.airlineWithTimeString;
    }

    @NotNull
    public final String getOriginDestinationString() {
        return this.originDestinationString;
    }

    @NotNull
    public final String getUpgradeFareString() {
        return this.upgradeFareString;
    }

    @NotNull
    public final List<UpSellCardData> getUpsellDataCard() {
        return this.upsellDataCard;
    }

    public int hashCode() {
        return (((((((((this.upgradeFareString.hashCode() * 31) + this.originDestinationString.hashCode()) * 31) + this.airlineWithTimeString.hashCode()) * 31) + this.airlineString.hashCode()) * 31) + this.upsellDataCard.hashCode()) * 31) + Boolean.hashCode(this.isSplitTicket);
    }

    public final boolean isSplitTicket() {
        return this.isSplitTicket;
    }

    @NotNull
    public String toString() {
        return "UpSellCarouselFragmentData(upgradeFareString=" + this.upgradeFareString + ", originDestinationString=" + this.originDestinationString + ", airlineWithTimeString=" + this.airlineWithTimeString + ", airlineString=" + this.airlineString + ", upsellDataCard=" + this.upsellDataCard + ", isSplitTicket=" + this.isSplitTicket + ")";
    }

    public final void updateDeltaPrices(int selectedOption) {
        int i14 = 0;
        for (Object obj : this.upsellDataCard) {
            int i15 = i14 + 1;
            if (i14 < 0) {
                C41063f.m123537x();
            }
            UpSellCardData upSellCardData = (UpSellCardData) obj;
            if (i14 != selectedOption) {
                subtract(upSellCardData.getPrice().getDisplayPrice(), this.upsellDataCard.get(selectedOption).getPrice().getDisplayPrice());
            }
            i14 = i15;
        }
        subtract(this.upsellDataCard.get(selectedOption).getPrice().getDisplayPrice(), this.upsellDataCard.get(selectedOption).getPrice().getDisplayPrice());
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.upgradeFareString);
        dest.writeString(this.originDestinationString);
        dest.writeString(this.airlineWithTimeString);
        dest.writeString(this.airlineString);
        List<UpSellCardData> list = this.upsellDataCard;
        dest.writeInt(list.size());
        Iterator<UpSellCardData> it = list.iterator();
        while (it.hasNext()) {
            it.next().writeToParcel(dest, flags);
        }
        dest.writeInt(this.isSplitTicket ? 1 : 0);
    }
}
