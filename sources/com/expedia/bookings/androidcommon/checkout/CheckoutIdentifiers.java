package com.expedia.bookings.androidcommon.checkout;

import android.os.Parcel;
import android.os.Parcelable;
import com.expedia.cars.utils.CarConstants;
import com.expedia.packages.data.PackagesConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.xx1;
import org.jetbrains.annotations.NotNull;

/* compiled from: CheckoutIdentifiers.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001Bq\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\b\b\u0002\u0010\n\u001a\u00020\t\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u001d\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012¢\u0006\u0004\b\u0015\u0010\u0016J\r\u0010\u0017\u001a\u00020\u0012¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001aJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001aJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001aJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001aJ\u0010\u0010 \u001a\u00020\tHÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u001aJ\u0012\u0010#\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b#\u0010$Jz\u0010%\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\n\u001a\u00020\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\fHÆ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b'\u0010\u001aJ\u0010\u0010(\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b(\u0010\u0018J\u001a\u0010,\u001a\u00020+2\b\u0010*\u001a\u0004\u0018\u00010)HÖ\u0003¢\u0006\u0004\b,\u0010-R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010.\u001a\u0004\b/\u0010\u001aR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010.\u001a\u0004\b0\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010.\u001a\u0004\b1\u0010\u001aR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010.\u001a\u0004\b2\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u0010.\u001a\u0004\b3\u0010\u001aR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010.\u001a\u0004\b4\u0010\u001aR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u00105\u001a\u0004\b6\u0010!R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000b\u0010.\u001a\u0004\b7\u0010\u001aR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u00108\u001a\u0004\b9\u0010$¨\u0006:"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/checkout/CheckoutIdentifiers;", "Landroid/os/Parcelable;", "", "sessionId", "checkoutToken", "tripId", "classicCheckoutRedirectUrl", "checkoutErrorToken", PackagesConstants.PACKAGES_CHECKOUT_URL, "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "launchScreen", "Lcom/expedia/bookings/androidcommon/checkout/CheckoutUpsellOptions;", "upsellOptions", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/xx1;Ljava/lang/String;Lcom/expedia/bookings/androidcommon/checkout/CheckoutUpsellOptions;)V", "Landroid/os/Parcel;", "dest", "", "flags", "", "writeToParcel", "(Landroid/os/Parcel;I)V", "describeContents", "()I", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "component5", "component6", "component7", "()Lmd0/xx1;", "component8", "component9", "()Lcom/expedia/bookings/androidcommon/checkout/CheckoutUpsellOptions;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/xx1;Ljava/lang/String;Lcom/expedia/bookings/androidcommon/checkout/CheckoutUpsellOptions;)Lcom/expedia/bookings/androidcommon/checkout/CheckoutIdentifiers;", "toString", "hashCode", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getSessionId", "getCheckoutToken", "getTripId", "getClassicCheckoutRedirectUrl", "getCheckoutErrorToken", "getCheckoutUrl", "Lmd0/xx1;", "getLineOfBusiness", "getLaunchScreen", "Lcom/expedia/bookings/androidcommon/checkout/CheckoutUpsellOptions;", "getUpsellOptions", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class CheckoutIdentifiers implements Parcelable {
    public static final int $stable = 0;

    @NotNull
    public static final Parcelable.Creator<CheckoutIdentifiers> CREATOR = new Creator();
    private final String checkoutErrorToken;
    private final String checkoutToken;
    private final String checkoutUrl;
    private final String classicCheckoutRedirectUrl;
    private final String launchScreen;

    @NotNull
    private final xx1 lineOfBusiness;
    private final String sessionId;
    private final String tripId;
    private final CheckoutUpsellOptions upsellOptions;

    /* compiled from: CheckoutIdentifiers.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Creator implements Parcelable.Creator<CheckoutIdentifiers> {
        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CheckoutIdentifiers createFromParcel(Parcel parcel) {
            Intrinsics.checkNotNullParameter(parcel, "parcel");
            return new CheckoutIdentifiers(parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), parcel.readString(), xx1.valueOf(parcel.readString()), parcel.readString(), parcel.readInt() == 0 ? null : CheckoutUpsellOptions.CREATOR.createFromParcel(parcel));
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // android.os.Parcelable.Creator
        public final CheckoutIdentifiers[] newArray(int i14) {
            return new CheckoutIdentifiers[i14];
        }
    }

    public CheckoutIdentifiers() {
        this(null, null, null, null, null, null, null, null, null, 511, null);
    }

    public static /* synthetic */ CheckoutIdentifiers copy$default(CheckoutIdentifiers checkoutIdentifiers, String str, String str2, String str3, String str4, String str5, String str6, xx1 xx1Var, String str7, CheckoutUpsellOptions checkoutUpsellOptions, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = checkoutIdentifiers.sessionId;
        }
        if ((i14 & 2) != 0) {
            str2 = checkoutIdentifiers.checkoutToken;
        }
        if ((i14 & 4) != 0) {
            str3 = checkoutIdentifiers.tripId;
        }
        if ((i14 & 8) != 0) {
            str4 = checkoutIdentifiers.classicCheckoutRedirectUrl;
        }
        if ((i14 & 16) != 0) {
            str5 = checkoutIdentifiers.checkoutErrorToken;
        }
        if ((i14 & 32) != 0) {
            str6 = checkoutIdentifiers.checkoutUrl;
        }
        if ((i14 & 64) != 0) {
            xx1Var = checkoutIdentifiers.lineOfBusiness;
        }
        if ((i14 & 128) != 0) {
            str7 = checkoutIdentifiers.launchScreen;
        }
        if ((i14 & 256) != 0) {
            checkoutUpsellOptions = checkoutIdentifiers.upsellOptions;
        }
        String str8 = str7;
        CheckoutUpsellOptions checkoutUpsellOptions2 = checkoutUpsellOptions;
        String str9 = str6;
        xx1 xx1Var2 = xx1Var;
        String str10 = str5;
        String str11 = str3;
        return checkoutIdentifiers.copy(str, str2, str11, str4, str10, str9, xx1Var2, str8, checkoutUpsellOptions2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getCheckoutToken() {
        return this.checkoutToken;
    }

    /* renamed from: component3, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    /* renamed from: component4, reason: from getter */
    public final String getClassicCheckoutRedirectUrl() {
        return this.classicCheckoutRedirectUrl;
    }

    /* renamed from: component5, reason: from getter */
    public final String getCheckoutErrorToken() {
        return this.checkoutErrorToken;
    }

    /* renamed from: component6, reason: from getter */
    public final String getCheckoutUrl() {
        return this.checkoutUrl;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final xx1 getLineOfBusiness() {
        return this.lineOfBusiness;
    }

    /* renamed from: component8, reason: from getter */
    public final String getLaunchScreen() {
        return this.launchScreen;
    }

    /* renamed from: component9, reason: from getter */
    public final CheckoutUpsellOptions getUpsellOptions() {
        return this.upsellOptions;
    }

    @NotNull
    public final CheckoutIdentifiers copy(String sessionId, String checkoutToken, String tripId, String classicCheckoutRedirectUrl, String checkoutErrorToken, String checkoutUrl, @NotNull xx1 lineOfBusiness, String launchScreen, CheckoutUpsellOptions upsellOptions) {
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        return new CheckoutIdentifiers(sessionId, checkoutToken, tripId, classicCheckoutRedirectUrl, checkoutErrorToken, checkoutUrl, lineOfBusiness, launchScreen, upsellOptions);
    }

    @Override // android.os.Parcelable
    public final int describeContents() {
        return 0;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CheckoutIdentifiers)) {
            return false;
        }
        CheckoutIdentifiers checkoutIdentifiers = (CheckoutIdentifiers) other;
        return Intrinsics.m123810e(this.sessionId, checkoutIdentifiers.sessionId) && Intrinsics.m123810e(this.checkoutToken, checkoutIdentifiers.checkoutToken) && Intrinsics.m123810e(this.tripId, checkoutIdentifiers.tripId) && Intrinsics.m123810e(this.classicCheckoutRedirectUrl, checkoutIdentifiers.classicCheckoutRedirectUrl) && Intrinsics.m123810e(this.checkoutErrorToken, checkoutIdentifiers.checkoutErrorToken) && Intrinsics.m123810e(this.checkoutUrl, checkoutIdentifiers.checkoutUrl) && this.lineOfBusiness == checkoutIdentifiers.lineOfBusiness && Intrinsics.m123810e(this.launchScreen, checkoutIdentifiers.launchScreen) && Intrinsics.m123810e(this.upsellOptions, checkoutIdentifiers.upsellOptions);
    }

    public final String getCheckoutErrorToken() {
        return this.checkoutErrorToken;
    }

    public final String getCheckoutToken() {
        return this.checkoutToken;
    }

    public final String getCheckoutUrl() {
        return this.checkoutUrl;
    }

    public final String getClassicCheckoutRedirectUrl() {
        return this.classicCheckoutRedirectUrl;
    }

    public final String getLaunchScreen() {
        return this.launchScreen;
    }

    @NotNull
    public final xx1 getLineOfBusiness() {
        return this.lineOfBusiness;
    }

    public final String getSessionId() {
        return this.sessionId;
    }

    public final String getTripId() {
        return this.tripId;
    }

    public final CheckoutUpsellOptions getUpsellOptions() {
        return this.upsellOptions;
    }

    public int hashCode() {
        String str = this.sessionId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.checkoutToken;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.tripId;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.classicCheckoutRedirectUrl;
        int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.checkoutErrorToken;
        int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.checkoutUrl;
        int iHashCode6 = (((iHashCode5 + (str6 == null ? 0 : str6.hashCode())) * 31) + this.lineOfBusiness.hashCode()) * 31;
        String str7 = this.launchScreen;
        int iHashCode7 = (iHashCode6 + (str7 == null ? 0 : str7.hashCode())) * 31;
        CheckoutUpsellOptions checkoutUpsellOptions = this.upsellOptions;
        return iHashCode7 + (checkoutUpsellOptions != null ? checkoutUpsellOptions.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CheckoutIdentifiers(sessionId=" + this.sessionId + ", checkoutToken=" + this.checkoutToken + ", tripId=" + this.tripId + ", classicCheckoutRedirectUrl=" + this.classicCheckoutRedirectUrl + ", checkoutErrorToken=" + this.checkoutErrorToken + ", checkoutUrl=" + this.checkoutUrl + ", lineOfBusiness=" + this.lineOfBusiness + ", launchScreen=" + this.launchScreen + ", upsellOptions=" + this.upsellOptions + ")";
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        dest.writeString(this.sessionId);
        dest.writeString(this.checkoutToken);
        dest.writeString(this.tripId);
        dest.writeString(this.classicCheckoutRedirectUrl);
        dest.writeString(this.checkoutErrorToken);
        dest.writeString(this.checkoutUrl);
        dest.writeString(this.lineOfBusiness.name());
        dest.writeString(this.launchScreen);
        CheckoutUpsellOptions checkoutUpsellOptions = this.upsellOptions;
        if (checkoutUpsellOptions == null) {
            dest.writeInt(0);
        } else {
            dest.writeInt(1);
            checkoutUpsellOptions.writeToParcel(dest, flags);
        }
    }

    public CheckoutIdentifiers(String str, String str2, String str3, String str4, String str5, String str6, @NotNull xx1 lineOfBusiness, String str7, CheckoutUpsellOptions checkoutUpsellOptions) {
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        this.sessionId = str;
        this.checkoutToken = str2;
        this.tripId = str3;
        this.classicCheckoutRedirectUrl = str4;
        this.checkoutErrorToken = str5;
        this.checkoutUrl = str6;
        this.lineOfBusiness = lineOfBusiness;
        this.launchScreen = str7;
        this.upsellOptions = checkoutUpsellOptions;
    }

    public /* synthetic */ CheckoutIdentifiers(String str, String str2, String str3, String str4, String str5, String str6, xx1 xx1Var, String str7, CheckoutUpsellOptions checkoutUpsellOptions, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? null : str4, (i14 & 16) != 0 ? null : str5, (i14 & 32) != 0 ? null : str6, (i14 & 64) != 0 ? xx1.f206412p : xx1Var, (i14 & 128) != 0 ? null : str7, (i14 & 256) != 0 ? null : checkoutUpsellOptions);
    }
}
