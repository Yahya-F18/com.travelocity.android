package com.expedia.bookings.deeplink;

import java.io.Serializable;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

/* compiled from: AffiliateShopDeepLink.kt */
@Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\u0018\u00002\u00020\u00012\u00020\u0002B7\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tR\u001c\u0010\u0003\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u000b\"\u0004\b\f\u0010\rR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000b\"\u0004\b\u000f\u0010\rR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u000b\"\u0004\b\u0011\u0010\rR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0004X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0012\u0010\u000b\"\u0004\b\u0013\u0010\r¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/bookings/deeplink/AffiliateShopDeepLink;", "Lcom/expedia/bookings/deeplink/DeepLink;", "Ljava/io/Serializable;", "shopName", "", "collectionName", "videoId", "curatedTripHandle", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getShopName", "()Ljava/lang/String;", "setShopName", "(Ljava/lang/String;)V", "getCollectionName", "setCollectionName", "getVideoId", "setVideoId", "getCuratedTripHandle", "setCuratedTripHandle", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class AffiliateShopDeepLink implements DeepLink, Serializable {
    private String collectionName;
    private String curatedTripHandle;
    private String shopName;
    private String videoId;

    public AffiliateShopDeepLink() {
        this(null, null, null, null, 15, null);
    }

    public final String getCollectionName() {
        return this.collectionName;
    }

    public final String getCuratedTripHandle() {
        return this.curatedTripHandle;
    }

    public final String getShopName() {
        return this.shopName;
    }

    public final String getVideoId() {
        return this.videoId;
    }

    public final void setCollectionName(String str) {
        this.collectionName = str;
    }

    public final void setCuratedTripHandle(String str) {
        this.curatedTripHandle = str;
    }

    public final void setShopName(String str) {
        this.shopName = str;
    }

    public final void setVideoId(String str) {
        this.videoId = str;
    }

    public AffiliateShopDeepLink(String str, String str2, String str3, String str4) {
        this.shopName = str;
        this.collectionName = str2;
        this.videoId = str3;
        this.curatedTripHandle = str4;
    }

    public /* synthetic */ AffiliateShopDeepLink(String str, String str2, String str3, String str4, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? null : str4);
    }
}
