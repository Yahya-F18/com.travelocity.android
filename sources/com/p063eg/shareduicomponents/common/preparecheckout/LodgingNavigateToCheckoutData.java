package com.p063eg.shareduicomponents.common.preparecheckout;

import android.os.Parcel;
import android.os.Parcelable;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.packages.data.PackagesConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingNavigateToCheckoutData.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\t\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u0000\n\u0002\b\u0019\b\u0087\b\u0018\u00002\u00020\u0001B\u007f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\u0011\u0010\u0012J\u001d\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001a\u001a\u00020\u0015¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001bJ\u001a\u0010!\u001a\u00020\b2\b\u0010 \u001a\u0004\u0018\u00010\u001fHÖ\u0003¢\u0006\u0004\b!\u0010\"R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b#\u0010\u001dR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010$\u001a\u0004\b&\u0010\u001dR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b'\u0010$\u001a\u0004\b(\u0010\u001dR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b)\u0010$\u001a\u0004\b*\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b+\u0010$\u001a\u0004\b,\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b)\u0010/R\u0019\u0010\n\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b0\u0010.\u001a\u0004\b'\u0010/R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b&\u0010.\u001a\u0004\b0\u0010/R\u0019\u0010\f\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b1\u0010.\u001a\u0004\b-\u0010/R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b+\u00104R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b5\u00103\u001a\u0004\b%\u00104R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b6\u0010.\u001a\u0004\b7\u0010/¨\u00068"}, m122960d2 = {"Lcom/eg/shareduicomponents/common/preparecheckout/LodgingNavigateToCheckoutData;", "Landroid/os/Parcelable;", "", PackagesConstants.PACKAGES_CHECKOUT_URL, "tripId", "checkoutSessionId", "checkoutSessionToken", "checkoutErrorToken", "", "rateUpsell", "rateUpgradeEligible", "roomUpsell", "roomUpgradeEligible", "", "rateUpsellAmount", "propertyUpsellAmount", "guestChoice", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "toString", "()Ljava/lang/String;", "hashCode", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "k", PhoneLaunchActivity.TAG, "b", "g", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "i", "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "j", "l", "m", "Ljava/lang/Long;", "()Ljava/lang/Long;", "n", "o", "getGuestChoice", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes18.dex */
public final /* data */ class LodgingNavigateToCheckoutData implements Parcelable {

    @NotNull
    public static final Parcelable.Creator<LodgingNavigateToCheckoutData> CREATOR = new C9101a();

    /* renamed from: p */
    public static final int f44842p = 0;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String checkoutUrl;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String tripId;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String checkoutSessionId;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String checkoutSessionToken;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String checkoutErrorToken;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final Boolean rateUpsell;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final Boolean rateUpgradeEligible;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final Boolean roomUpsell;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final Boolean roomUpgradeEligible;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final Long rateUpsellAmount;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final Long propertyUpsellAmount;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final Boolean guestChoice;

    /* compiled from: LodgingNavigateToCheckoutData.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: com.eg.shareduicomponents.common.preparecheckout.LodgingNavigateToCheckoutData$a */
    public static final class C9101a implements Parcelable.Creator<LodgingNavigateToCheckoutData> {
        @Override // android.os.Parcelable.Creator
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public final LodgingNavigateToCheckoutData createFromParcel(Parcel parcel) {
            Boolean boolValueOf;
            Boolean boolValueOf2;
            Boolean boolValueOf3;
            Boolean boolValueOf4;
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            String string = parcel.readString();
            String string2 = parcel.readString();
            String string3 = parcel.readString();
            String string4 = parcel.readString();
            String string5 = parcel.readString();
            Boolean boolValueOf5 = null;
            if (parcel.readInt() == 0) {
                boolValueOf = null;
            } else {
                boolValueOf = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                boolValueOf2 = null;
            } else {
                boolValueOf2 = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                boolValueOf3 = null;
            } else {
                boolValueOf3 = Boolean.valueOf(parcel.readInt() != 0);
            }
            if (parcel.readInt() == 0) {
                boolValueOf4 = null;
            } else {
                boolValueOf4 = Boolean.valueOf(parcel.readInt() != 0);
            }
            Long lValueOf = parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong());
            Long lValueOf2 = parcel.readInt() == 0 ? null : Long.valueOf(parcel.readLong());
            if (parcel.readInt() != 0) {
                boolValueOf5 = Boolean.valueOf(parcel.readInt() != 0);
            }
            return new LodgingNavigateToCheckoutData(string, string2, string3, string4, string5, boolValueOf, boolValueOf2, boolValueOf3, boolValueOf4, lValueOf, lValueOf2, boolValueOf5);
        }

        @Override // android.os.Parcelable.Creator
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public final LodgingNavigateToCheckoutData[] newArray(int i14) {
            return new LodgingNavigateToCheckoutData[i14];
        }
    }

    public LodgingNavigateToCheckoutData(String str, String str2, String str3, String str4, String str5, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Long l14, Long l15, Boolean bool5) {
        this.checkoutUrl = str;
        this.tripId = str2;
        this.checkoutSessionId = str3;
        this.checkoutSessionToken = str4;
        this.checkoutErrorToken = str5;
        this.rateUpsell = bool;
        this.rateUpgradeEligible = bool2;
        this.roomUpsell = bool3;
        this.roomUpgradeEligible = bool4;
        this.rateUpsellAmount = l14;
        this.propertyUpsellAmount = l15;
        this.guestChoice = bool5;
    }

    /* renamed from: a, reason: from getter */
    public final String getCheckoutErrorToken() {
        return this.checkoutErrorToken;
    }

    /* renamed from: b, reason: from getter */
    public final String getCheckoutSessionId() {
        return this.checkoutSessionId;
    }

    /* renamed from: c, reason: from getter */
    public final String getCheckoutSessionToken() {
        return this.checkoutSessionToken;
    }

    /* renamed from: d, reason: from getter */
    public final String getCheckoutUrl() {
        return this.checkoutUrl;
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    /* renamed from: e, reason: from getter */
    public final Long getPropertyUpsellAmount() {
        return this.propertyUpsellAmount;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingNavigateToCheckoutData)) {
            return false;
        }
        LodgingNavigateToCheckoutData lodgingNavigateToCheckoutData = (LodgingNavigateToCheckoutData) other;
        return Intrinsics.m123810e(this.checkoutUrl, lodgingNavigateToCheckoutData.checkoutUrl) && Intrinsics.m123810e(this.tripId, lodgingNavigateToCheckoutData.tripId) && Intrinsics.m123810e(this.checkoutSessionId, lodgingNavigateToCheckoutData.checkoutSessionId) && Intrinsics.m123810e(this.checkoutSessionToken, lodgingNavigateToCheckoutData.checkoutSessionToken) && Intrinsics.m123810e(this.checkoutErrorToken, lodgingNavigateToCheckoutData.checkoutErrorToken) && Intrinsics.m123810e(this.rateUpsell, lodgingNavigateToCheckoutData.rateUpsell) && Intrinsics.m123810e(this.rateUpgradeEligible, lodgingNavigateToCheckoutData.rateUpgradeEligible) && Intrinsics.m123810e(this.roomUpsell, lodgingNavigateToCheckoutData.roomUpsell) && Intrinsics.m123810e(this.roomUpgradeEligible, lodgingNavigateToCheckoutData.roomUpgradeEligible) && Intrinsics.m123810e(this.rateUpsellAmount, lodgingNavigateToCheckoutData.rateUpsellAmount) && Intrinsics.m123810e(this.propertyUpsellAmount, lodgingNavigateToCheckoutData.propertyUpsellAmount) && Intrinsics.m123810e(this.guestChoice, lodgingNavigateToCheckoutData.guestChoice);
    }

    /* renamed from: f, reason: from getter */
    public final Boolean getRateUpgradeEligible() {
        return this.rateUpgradeEligible;
    }

    /* renamed from: g, reason: from getter */
    public final Boolean getRateUpsell() {
        return this.rateUpsell;
    }

    /* renamed from: h, reason: from getter */
    public final Long getRateUpsellAmount() {
        return this.rateUpsellAmount;
    }

    public int hashCode() {
        String str = this.checkoutUrl;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.tripId;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.checkoutSessionId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.checkoutSessionToken;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.checkoutErrorToken;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        Boolean bool = this.rateUpsell;
        int iHashCode6 = (iHashCode5 + (bool == null ? 0 : bool.hashCode())) * 31;
        Boolean bool2 = this.rateUpgradeEligible;
        int iHashCode7 = (iHashCode6 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
        Boolean bool3 = this.roomUpsell;
        int iHashCode8 = (iHashCode7 + (bool3 == null ? 0 : bool3.hashCode())) * 31;
        Boolean bool4 = this.roomUpgradeEligible;
        int iHashCode9 = (iHashCode8 + (bool4 == null ? 0 : bool4.hashCode())) * 31;
        Long l14 = this.rateUpsellAmount;
        int iHashCode10 = (iHashCode9 + (l14 == null ? 0 : l14.hashCode())) * 31;
        Long l15 = this.propertyUpsellAmount;
        int iHashCode11 = (iHashCode10 + (l15 == null ? 0 : l15.hashCode())) * 31;
        Boolean bool5 = this.guestChoice;
        return iHashCode11 + (bool5 != null ? bool5.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final Boolean getRoomUpgradeEligible() {
        return this.roomUpgradeEligible;
    }

    /* renamed from: j, reason: from getter */
    public final Boolean getRoomUpsell() {
        return this.roomUpsell;
    }

    /* renamed from: k, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    @NotNull
    public String toString() {
        return "LodgingNavigateToCheckoutData(checkoutUrl=" + this.checkoutUrl + ", tripId=" + this.tripId + ", checkoutSessionId=" + this.checkoutSessionId + ", checkoutSessionToken=" + this.checkoutSessionToken + ", checkoutErrorToken=" + this.checkoutErrorToken + ", rateUpsell=" + this.rateUpsell + ", rateUpgradeEligible=" + this.rateUpgradeEligible + ", roomUpsell=" + this.roomUpsell + ", roomUpgradeEligible=" + this.roomUpgradeEligible + ", rateUpsellAmount=" + this.rateUpsellAmount + ", propertyUpsellAmount=" + this.propertyUpsellAmount + ", guestChoice=" + this.guestChoice + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.checkoutUrl);
        dest.writeString(this.tripId);
        dest.writeString(this.checkoutSessionId);
        dest.writeString(this.checkoutSessionToken);
        dest.writeString(this.checkoutErrorToken);
        Boolean bool = this.rateUpsell;
        if (bool == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool.booleanValue() ? 1 : 0);
        }
        Boolean bool2 = this.rateUpgradeEligible;
        if (bool2 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool2.booleanValue() ? 1 : 0);
        }
        Boolean bool3 = this.roomUpsell;
        if (bool3 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool3.booleanValue() ? 1 : 0);
        }
        Boolean bool4 = this.roomUpgradeEligible;
        if (bool4 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool4.booleanValue() ? 1 : 0);
        }
        Long l14 = this.rateUpsellAmount;
        if (l14 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l14.longValue());
        }
        Long l15 = this.propertyUpsellAmount;
        if (l15 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeLong(l15.longValue());
        }
        Boolean bool5 = this.guestChoice;
        if (bool5 == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            dest.writeInt(bool5.booleanValue() ? 1 : 0);
        }
    }
}
