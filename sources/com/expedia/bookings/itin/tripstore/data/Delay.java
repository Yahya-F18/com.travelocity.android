package com.expedia.bookings.itin.tripstore.data;

import com.expedia.bookings.data.ShareConsent;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripFolder.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u000b\u0010\fJ\t\u0010\u0016\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u0017\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\t\u0010\u0018\u001a\u00020\u0007HÆ\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003JM\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010 \u001a\u00020!HÖ\u0001J\t\u0010\"\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u000e¨\u0006#"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/Delay;", "", "bannerText", "", "type", "Lcom/expedia/bookings/itin/tripstore/data/DelayType;", "userConsent", "Lcom/expedia/bookings/data/ShareConsent;", "headerText", "contactNumber", "contactText", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/itin/tripstore/data/DelayType;Lcom/expedia/bookings/data/ShareConsent;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBannerText", "()Ljava/lang/String;", "getType", "()Lcom/expedia/bookings/itin/tripstore/data/DelayType;", "getUserConsent", "()Lcom/expedia/bookings/data/ShareConsent;", "getHeaderText", "getContactNumber", "getContactText", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class Delay {

    @NotNull
    private final String bannerText;
    private final String contactNumber;
    private final String contactText;
    private final String headerText;
    private final DelayType type;

    @NotNull
    private final ShareConsent userConsent;

    public Delay(@NotNull String bannerText, DelayType delayType, @NotNull ShareConsent userConsent, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(bannerText, "bannerText");
        Intrinsics.checkNotNullParameter(userConsent, "userConsent");
        this.bannerText = bannerText;
        this.type = delayType;
        this.userConsent = userConsent;
        this.headerText = str;
        this.contactNumber = str2;
        this.contactText = str3;
    }

    public static /* synthetic */ Delay copy$default(Delay delay, String str, DelayType delayType, ShareConsent shareConsent, String str2, String str3, String str4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = delay.bannerText;
        }
        if ((i14 & 2) != 0) {
            delayType = delay.type;
        }
        if ((i14 & 4) != 0) {
            shareConsent = delay.userConsent;
        }
        if ((i14 & 8) != 0) {
            str2 = delay.headerText;
        }
        if ((i14 & 16) != 0) {
            str3 = delay.contactNumber;
        }
        if ((i14 & 32) != 0) {
            str4 = delay.contactText;
        }
        String str5 = str3;
        String str6 = str4;
        return delay.copy(str, delayType, shareConsent, str2, str5, str6);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getBannerText() {
        return this.bannerText;
    }

    /* renamed from: component2, reason: from getter */
    public final DelayType getType() {
        return this.type;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final ShareConsent getUserConsent() {
        return this.userConsent;
    }

    /* renamed from: component4, reason: from getter */
    public final String getHeaderText() {
        return this.headerText;
    }

    /* renamed from: component5, reason: from getter */
    public final String getContactNumber() {
        return this.contactNumber;
    }

    /* renamed from: component6, reason: from getter */
    public final String getContactText() {
        return this.contactText;
    }

    @NotNull
    public final Delay copy(@NotNull String bannerText, DelayType type, @NotNull ShareConsent userConsent, String headerText, String contactNumber, String contactText) {
        Intrinsics.checkNotNullParameter(bannerText, "bannerText");
        Intrinsics.checkNotNullParameter(userConsent, "userConsent");
        return new Delay(bannerText, type, userConsent, headerText, contactNumber, contactText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Delay)) {
            return false;
        }
        Delay delay = (Delay) other;
        return Intrinsics.m123810e(this.bannerText, delay.bannerText) && this.type == delay.type && this.userConsent == delay.userConsent && Intrinsics.m123810e(this.headerText, delay.headerText) && Intrinsics.m123810e(this.contactNumber, delay.contactNumber) && Intrinsics.m123810e(this.contactText, delay.contactText);
    }

    @NotNull
    public final String getBannerText() {
        return this.bannerText;
    }

    public final String getContactNumber() {
        return this.contactNumber;
    }

    public final String getContactText() {
        return this.contactText;
    }

    public final String getHeaderText() {
        return this.headerText;
    }

    public final DelayType getType() {
        return this.type;
    }

    @NotNull
    public final ShareConsent getUserConsent() {
        return this.userConsent;
    }

    public int hashCode() {
        int iHashCode = this.bannerText.hashCode() * 31;
        DelayType delayType = this.type;
        int iHashCode2 = (((iHashCode + (delayType == null ? 0 : delayType.hashCode())) * 31) + this.userConsent.hashCode()) * 31;
        String str = this.headerText;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.contactNumber;
        int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.contactText;
        return iHashCode4 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "Delay(bannerText=" + this.bannerText + ", type=" + this.type + ", userConsent=" + this.userConsent + ", headerText=" + this.headerText + ", contactNumber=" + this.contactNumber + ", contactText=" + this.contactText + ")";
    }
}
