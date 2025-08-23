package com.expedia.flights.pricedrop.data;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PriceDropProtectionCardModels.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0018\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bu\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\u001a\u0010\b\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\n\u0018\u00010\t\u0012\u001a\u0010\u000b\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\n\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u001d\u0010\u001e\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\n\u0018\u00010\tHÆ\u0003J\u001d\u0010\u001f\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\n\u0018\u00010\tHÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0087\u0001\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\u001c\b\u0002\u0010\b\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\n\u0018\u00010\t2\u001c\b\u0002\u0010\u000b\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\n\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010%\u001a\u00020&HÖ\u0001J\t\u0010'\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R%\u0010\b\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R%\u0010\u000b\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00030\n\u0018\u00010\t¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0016R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010¨\u0006("}, m122960d2 = {"Lcom/expedia/flights/pricedrop/data/PriceDropProtectionMessagingCard;", "", "heading", "", GrowthMobileProviderImpl.MESSAGE, "linkText", "illustrationLink", "linkAccessibility", "linkAnalytics", "", "Lkotlin/Pair;", "displayAnalytics", "dialogId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "getHeading", "()Ljava/lang/String;", "getMessage", "getLinkText", "getIllustrationLink", "getLinkAccessibility", "getLinkAnalytics", "()Ljava/util/List;", "getDisplayAnalytics", "getDialogId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "", "toString", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class PriceDropProtectionMessagingCard {
    public static final int $stable = 8;
    private final String dialogId;
    private final List<Pair<String, String>> displayAnalytics;

    @NotNull
    private final String heading;
    private final String illustrationLink;
    private final String linkAccessibility;
    private final List<Pair<String, String>> linkAnalytics;

    @NotNull
    private final String linkText;

    @NotNull
    private final String message;

    public PriceDropProtectionMessagingCard(@NotNull String heading, @NotNull String message, @NotNull String linkText, String str, String str2, List<Pair<String, String>> list, List<Pair<String, String>> list2, String str3) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(linkText, "linkText");
        this.heading = heading;
        this.message = message;
        this.linkText = linkText;
        this.illustrationLink = str;
        this.linkAccessibility = str2;
        this.linkAnalytics = list;
        this.displayAnalytics = list2;
        this.dialogId = str3;
    }

    public static /* synthetic */ PriceDropProtectionMessagingCard copy$default(PriceDropProtectionMessagingCard priceDropProtectionMessagingCard, String str, String str2, String str3, String str4, String str5, List list, List list2, String str6, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = priceDropProtectionMessagingCard.heading;
        }
        if ((i14 & 2) != 0) {
            str2 = priceDropProtectionMessagingCard.message;
        }
        if ((i14 & 4) != 0) {
            str3 = priceDropProtectionMessagingCard.linkText;
        }
        if ((i14 & 8) != 0) {
            str4 = priceDropProtectionMessagingCard.illustrationLink;
        }
        if ((i14 & 16) != 0) {
            str5 = priceDropProtectionMessagingCard.linkAccessibility;
        }
        if ((i14 & 32) != 0) {
            list = priceDropProtectionMessagingCard.linkAnalytics;
        }
        if ((i14 & 64) != 0) {
            list2 = priceDropProtectionMessagingCard.displayAnalytics;
        }
        if ((i14 & 128) != 0) {
            str6 = priceDropProtectionMessagingCard.dialogId;
        }
        List list3 = list2;
        String str7 = str6;
        String str8 = str5;
        List list4 = list;
        return priceDropProtectionMessagingCard.copy(str, str2, str3, str4, str8, list4, list3, str7);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getLinkText() {
        return this.linkText;
    }

    /* renamed from: component4, reason: from getter */
    public final String getIllustrationLink() {
        return this.illustrationLink;
    }

    /* renamed from: component5, reason: from getter */
    public final String getLinkAccessibility() {
        return this.linkAccessibility;
    }

    public final List<Pair<String, String>> component6() {
        return this.linkAnalytics;
    }

    public final List<Pair<String, String>> component7() {
        return this.displayAnalytics;
    }

    /* renamed from: component8, reason: from getter */
    public final String getDialogId() {
        return this.dialogId;
    }

    @NotNull
    public final PriceDropProtectionMessagingCard copy(@NotNull String heading, @NotNull String message, @NotNull String linkText, String illustrationLink, String linkAccessibility, List<Pair<String, String>> linkAnalytics, List<Pair<String, String>> displayAnalytics, String dialogId) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(linkText, "linkText");
        return new PriceDropProtectionMessagingCard(heading, message, linkText, illustrationLink, linkAccessibility, linkAnalytics, displayAnalytics, dialogId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PriceDropProtectionMessagingCard)) {
            return false;
        }
        PriceDropProtectionMessagingCard priceDropProtectionMessagingCard = (PriceDropProtectionMessagingCard) other;
        return Intrinsics.m123810e(this.heading, priceDropProtectionMessagingCard.heading) && Intrinsics.m123810e(this.message, priceDropProtectionMessagingCard.message) && Intrinsics.m123810e(this.linkText, priceDropProtectionMessagingCard.linkText) && Intrinsics.m123810e(this.illustrationLink, priceDropProtectionMessagingCard.illustrationLink) && Intrinsics.m123810e(this.linkAccessibility, priceDropProtectionMessagingCard.linkAccessibility) && Intrinsics.m123810e(this.linkAnalytics, priceDropProtectionMessagingCard.linkAnalytics) && Intrinsics.m123810e(this.displayAnalytics, priceDropProtectionMessagingCard.displayAnalytics) && Intrinsics.m123810e(this.dialogId, priceDropProtectionMessagingCard.dialogId);
    }

    public final String getDialogId() {
        return this.dialogId;
    }

    public final List<Pair<String, String>> getDisplayAnalytics() {
        return this.displayAnalytics;
    }

    @NotNull
    public final String getHeading() {
        return this.heading;
    }

    public final String getIllustrationLink() {
        return this.illustrationLink;
    }

    public final String getLinkAccessibility() {
        return this.linkAccessibility;
    }

    public final List<Pair<String, String>> getLinkAnalytics() {
        return this.linkAnalytics;
    }

    @NotNull
    public final String getLinkText() {
        return this.linkText;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    public int hashCode() {
        int iHashCode = ((((this.heading.hashCode() * 31) + this.message.hashCode()) * 31) + this.linkText.hashCode()) * 31;
        String str = this.illustrationLink;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.linkAccessibility;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<Pair<String, String>> list = this.linkAnalytics;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<Pair<String, String>> list2 = this.displayAnalytics;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str3 = this.dialogId;
        return iHashCode5 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PriceDropProtectionMessagingCard(heading=" + this.heading + ", message=" + this.message + ", linkText=" + this.linkText + ", illustrationLink=" + this.illustrationLink + ", linkAccessibility=" + this.linkAccessibility + ", linkAnalytics=" + this.linkAnalytics + ", displayAnalytics=" + this.displayAnalytics + ", dialogId=" + this.dialogId + ")";
    }
}
