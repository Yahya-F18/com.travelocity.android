package com.expedia.bookings.data;

import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GaiaSuggestionRequest.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f¢\u0006\u0004\b\r\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001b\u001a\u00020\u0003HÆ\u0003J\t\u0010\u001c\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001d\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001e\u001a\u00020\u0006HÆ\u0003J\t\u0010\u001f\u001a\u00020\nHÆ\u0003J\t\u0010 \u001a\u00020\fHÆ\u0003JO\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\fHÆ\u0001J\u0013\u0010\"\u001a\u00020\f2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010$\u001a\u00020\nHÖ\u0001J\t\u0010%\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u000b\u001a\u00020\f¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019¨\u0006&"}, m122960d2 = {"Lcom/expedia/bookings/data/GaiaSuggestionRequest;", "", "lat", "", "lng", ShareLogConstants.SORT_TYPE, "", "lob", C20314k.a.f69542n, "siteId", "", "misForRealWorldEnabled", "", "<init>", "(DDLjava/lang/String;Ljava/lang/String;Ljava/lang/String;IZ)V", "getLat", "()D", "getLng", "getSortType", "()Ljava/lang/String;", "getLob", "getLocale", "getSiteId", "()I", "getMisForRealWorldEnabled", "()Z", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class GaiaSuggestionRequest {
    private final double lat;
    private final double lng;

    @NotNull
    private final String lob;

    @NotNull
    private final String locale;
    private final boolean misForRealWorldEnabled;
    private final int siteId;

    @NotNull
    private final String sortType;

    public GaiaSuggestionRequest(double d14, double d15, @NotNull String sortType, @NotNull String lob, @NotNull String locale, int i14, boolean z14) {
        Intrinsics.checkNotNullParameter(sortType, "sortType");
        Intrinsics.checkNotNullParameter(lob, "lob");
        Intrinsics.checkNotNullParameter(locale, "locale");
        this.lat = d14;
        this.lng = d15;
        this.sortType = sortType;
        this.lob = lob;
        this.locale = locale;
        this.siteId = i14;
        this.misForRealWorldEnabled = z14;
    }

    public static /* synthetic */ GaiaSuggestionRequest copy$default(GaiaSuggestionRequest gaiaSuggestionRequest, double d14, double d15, String str, String str2, String str3, int i14, boolean z14, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            d14 = gaiaSuggestionRequest.lat;
        }
        double d16 = d14;
        if ((i15 & 2) != 0) {
            d15 = gaiaSuggestionRequest.lng;
        }
        double d17 = d15;
        if ((i15 & 4) != 0) {
            str = gaiaSuggestionRequest.sortType;
        }
        return gaiaSuggestionRequest.copy(d16, d17, str, (i15 & 8) != 0 ? gaiaSuggestionRequest.lob : str2, (i15 & 16) != 0 ? gaiaSuggestionRequest.locale : str3, (i15 & 32) != 0 ? gaiaSuggestionRequest.siteId : i14, (i15 & 64) != 0 ? gaiaSuggestionRequest.misForRealWorldEnabled : z14);
    }

    /* renamed from: component1, reason: from getter */
    public final double getLat() {
        return this.lat;
    }

    /* renamed from: component2, reason: from getter */
    public final double getLng() {
        return this.lng;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getSortType() {
        return this.sortType;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getLob() {
        return this.lob;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final String getLocale() {
        return this.locale;
    }

    /* renamed from: component6, reason: from getter */
    public final int getSiteId() {
        return this.siteId;
    }

    /* renamed from: component7, reason: from getter */
    public final boolean getMisForRealWorldEnabled() {
        return this.misForRealWorldEnabled;
    }

    @NotNull
    public final GaiaSuggestionRequest copy(double lat, double lng, @NotNull String sortType, @NotNull String lob, @NotNull String locale, int siteId, boolean misForRealWorldEnabled) {
        Intrinsics.checkNotNullParameter(sortType, "sortType");
        Intrinsics.checkNotNullParameter(lob, "lob");
        Intrinsics.checkNotNullParameter(locale, "locale");
        return new GaiaSuggestionRequest(lat, lng, sortType, lob, locale, siteId, misForRealWorldEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof GaiaSuggestionRequest)) {
            return false;
        }
        GaiaSuggestionRequest gaiaSuggestionRequest = (GaiaSuggestionRequest) other;
        return Double.compare(this.lat, gaiaSuggestionRequest.lat) == 0 && Double.compare(this.lng, gaiaSuggestionRequest.lng) == 0 && Intrinsics.m123810e(this.sortType, gaiaSuggestionRequest.sortType) && Intrinsics.m123810e(this.lob, gaiaSuggestionRequest.lob) && Intrinsics.m123810e(this.locale, gaiaSuggestionRequest.locale) && this.siteId == gaiaSuggestionRequest.siteId && this.misForRealWorldEnabled == gaiaSuggestionRequest.misForRealWorldEnabled;
    }

    public final double getLat() {
        return this.lat;
    }

    public final double getLng() {
        return this.lng;
    }

    @NotNull
    public final String getLob() {
        return this.lob;
    }

    @NotNull
    public final String getLocale() {
        return this.locale;
    }

    public final boolean getMisForRealWorldEnabled() {
        return this.misForRealWorldEnabled;
    }

    public final int getSiteId() {
        return this.siteId;
    }

    @NotNull
    public final String getSortType() {
        return this.sortType;
    }

    public int hashCode() {
        return (((((((((((Double.hashCode(this.lat) * 31) + Double.hashCode(this.lng)) * 31) + this.sortType.hashCode()) * 31) + this.lob.hashCode()) * 31) + this.locale.hashCode()) * 31) + Integer.hashCode(this.siteId)) * 31) + Boolean.hashCode(this.misForRealWorldEnabled);
    }

    @NotNull
    public String toString() {
        return "GaiaSuggestionRequest(lat=" + this.lat + ", lng=" + this.lng + ", sortType=" + this.sortType + ", lob=" + this.lob + ", locale=" + this.locale + ", siteId=" + this.siteId + ", misForRealWorldEnabled=" + this.misForRealWorldEnabled + ")";
    }
}
