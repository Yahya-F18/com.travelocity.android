package com.p063eg.shareduicomponents.common.typeahead.typeaheadservice;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypeAheadResponse.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\u0007\u0010\bJ\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0003HÆ\u0003J9\u0010\u0012\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n¨\u0006\u0019"}, m122960d2 = {"Lcom/eg/shareduicomponents/common/typeahead/typeaheadservice/ListingProps;", "", "listingId", "", "headline", "baseLocation", "expediaId", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getListingId", "()Ljava/lang/String;", "getHeadline", "getBaseLocation", "getExpediaId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "common_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes18.dex */
public final /* data */ class ListingProps {
    public static final int $stable = 0;
    private final String baseLocation;
    private final String expediaId;
    private final String headline;
    private final String listingId;

    public ListingProps() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ ListingProps copy$default(ListingProps listingProps, String str, String str2, String str3, String str4, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = listingProps.listingId;
        }
        if ((i14 & 2) != 0) {
            str2 = listingProps.headline;
        }
        if ((i14 & 4) != 0) {
            str3 = listingProps.baseLocation;
        }
        if ((i14 & 8) != 0) {
            str4 = listingProps.expediaId;
        }
        return listingProps.copy(str, str2, str3, str4);
    }

    /* renamed from: component1, reason: from getter */
    public final String getListingId() {
        return this.listingId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getHeadline() {
        return this.headline;
    }

    /* renamed from: component3, reason: from getter */
    public final String getBaseLocation() {
        return this.baseLocation;
    }

    /* renamed from: component4, reason: from getter */
    public final String getExpediaId() {
        return this.expediaId;
    }

    @NotNull
    public final ListingProps copy(String listingId, String headline, String baseLocation, String expediaId) {
        return new ListingProps(listingId, headline, baseLocation, expediaId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ListingProps)) {
            return false;
        }
        ListingProps listingProps = (ListingProps) other;
        return Intrinsics.m123810e(this.listingId, listingProps.listingId) && Intrinsics.m123810e(this.headline, listingProps.headline) && Intrinsics.m123810e(this.baseLocation, listingProps.baseLocation) && Intrinsics.m123810e(this.expediaId, listingProps.expediaId);
    }

    public final String getBaseLocation() {
        return this.baseLocation;
    }

    public final String getExpediaId() {
        return this.expediaId;
    }

    public final String getHeadline() {
        return this.headline;
    }

    public final String getListingId() {
        return this.listingId;
    }

    public int hashCode() {
        String str = this.listingId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.headline;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.baseLocation;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        String str4 = this.expediaId;
        return iHashCode3 + (str4 != null ? str4.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ListingProps(listingId=" + this.listingId + ", headline=" + this.headline + ", baseLocation=" + this.baseLocation + ", expediaId=" + this.expediaId + ")";
    }

    public ListingProps(String str, String str2, String str3, String str4) {
        this.listingId = str;
        this.headline = str2;
        this.baseLocation = str3;
        this.expediaId = str4;
    }

    public /* synthetic */ ListingProps(String str, String str2, String str3, String str4, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? null : str4);
    }
}
