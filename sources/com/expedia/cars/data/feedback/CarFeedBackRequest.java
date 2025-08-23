package com.expedia.cars.data.feedback;

import com.expedia.analytics.legacy.carnival.model.CarnivalConstants;
import com.expedia.cars.utils.CarConstants;
import com.expedia.cars.utils.CarsBrandResultListing;
import com.p063eg.clickstream.serde.Key;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CarFeedBackRequest.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u0003\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\b\b\u0002\u0010\f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\bHÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\t\u0010&\u001a\u00020\u0003HÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u000eHÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003Jw\u0010+\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010,\u001a\u00020-2\b\u0010.\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010/\u001a\u00020\bHÖ\u0001J\t\u00100\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\t\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013R\u0011\u0010\n\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0013R\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0011\u0010\r\u001a\u00020\u000e¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0013¨\u00061"}, m122960d2 = {"Lcom/expedia/cars/data/feedback/CarFeedBackRequest;", "", "verbatim", "", "referer", "domain", C20314k.a.f69542n, "overall", "", "tuid", CarnivalConstants.APP_OPEN_LAUNCH_RELAUNCH_DUAID, "guid", CarConstants.KEY_PAGE_IDENTITY, Key.METADATA, "Lcom/expedia/cars/data/feedback/MetaData;", "context", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/cars/data/feedback/MetaData;Ljava/lang/String;)V", "getVerbatim", "()Ljava/lang/String;", "getReferer", "getDomain", "getLocale", "getOverall", "()I", "getTuid", "getDuaid", "getGuid", "getPageIdentity", "getMetadata", "()Lcom/expedia/cars/data/feedback/MetaData;", "getContext", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "copy", "equals", "", "other", "hashCode", "toString", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class CarFeedBackRequest {
    public static final int $stable = 0;

    @NotNull
    private final String context;

    @NotNull
    private final String domain;

    @NotNull
    private final String duaid;

    @NotNull
    private final String guid;

    @NotNull
    private final String locale;

    @NotNull
    private final MetaData metadata;
    private final int overall;

    @NotNull
    private final String pageIdentity;

    @NotNull
    private final String referer;

    @NotNull
    private final String tuid;

    @NotNull
    private final String verbatim;

    public CarFeedBackRequest(@NotNull String verbatim, @NotNull String referer, @NotNull String domain, @NotNull String locale, int i14, @NotNull String tuid, @NotNull String duaid, @NotNull String guid, @NotNull String pageIdentity, @NotNull MetaData metadata, @NotNull String context) {
        Intrinsics.checkNotNullParameter(verbatim, "verbatim");
        Intrinsics.checkNotNullParameter(referer, "referer");
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(tuid, "tuid");
        Intrinsics.checkNotNullParameter(duaid, "duaid");
        Intrinsics.checkNotNullParameter(guid, "guid");
        Intrinsics.checkNotNullParameter(pageIdentity, "pageIdentity");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(context, "context");
        this.verbatim = verbatim;
        this.referer = referer;
        this.domain = domain;
        this.locale = locale;
        this.overall = i14;
        this.tuid = tuid;
        this.duaid = duaid;
        this.guid = guid;
        this.pageIdentity = pageIdentity;
        this.metadata = metadata;
        this.context = context;
    }

    public static /* synthetic */ CarFeedBackRequest copy$default(CarFeedBackRequest carFeedBackRequest, String str, String str2, String str3, String str4, int i14, String str5, String str6, String str7, String str8, MetaData metaData, String str9, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            str = carFeedBackRequest.verbatim;
        }
        if ((i15 & 2) != 0) {
            str2 = carFeedBackRequest.referer;
        }
        if ((i15 & 4) != 0) {
            str3 = carFeedBackRequest.domain;
        }
        if ((i15 & 8) != 0) {
            str4 = carFeedBackRequest.locale;
        }
        if ((i15 & 16) != 0) {
            i14 = carFeedBackRequest.overall;
        }
        if ((i15 & 32) != 0) {
            str5 = carFeedBackRequest.tuid;
        }
        if ((i15 & 64) != 0) {
            str6 = carFeedBackRequest.duaid;
        }
        if ((i15 & 128) != 0) {
            str7 = carFeedBackRequest.guid;
        }
        if ((i15 & 256) != 0) {
            str8 = carFeedBackRequest.pageIdentity;
        }
        if ((i15 & 512) != 0) {
            metaData = carFeedBackRequest.metadata;
        }
        if ((i15 & 1024) != 0) {
            str9 = carFeedBackRequest.context;
        }
        MetaData metaData2 = metaData;
        String str10 = str9;
        String str11 = str7;
        String str12 = str8;
        String str13 = str5;
        String str14 = str6;
        int i16 = i14;
        String str15 = str3;
        return carFeedBackRequest.copy(str, str2, str15, str4, i16, str13, str14, str11, str12, metaData2, str10);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getVerbatim() {
        return this.verbatim;
    }

    @NotNull
    /* renamed from: component10, reason: from getter */
    public final MetaData getMetadata() {
        return this.metadata;
    }

    @NotNull
    /* renamed from: component11, reason: from getter */
    public final String getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getReferer() {
        return this.referer;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getDomain() {
        return this.domain;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getLocale() {
        return this.locale;
    }

    /* renamed from: component5, reason: from getter */
    public final int getOverall() {
        return this.overall;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getTuid() {
        return this.tuid;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getDuaid() {
        return this.duaid;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final String getGuid() {
        return this.guid;
    }

    @NotNull
    /* renamed from: component9, reason: from getter */
    public final String getPageIdentity() {
        return this.pageIdentity;
    }

    @NotNull
    public final CarFeedBackRequest copy(@NotNull String verbatim, @NotNull String referer, @NotNull String domain, @NotNull String locale, int overall, @NotNull String tuid, @NotNull String duaid, @NotNull String guid, @NotNull String pageIdentity, @NotNull MetaData metadata, @NotNull String context) {
        Intrinsics.checkNotNullParameter(verbatim, "verbatim");
        Intrinsics.checkNotNullParameter(referer, "referer");
        Intrinsics.checkNotNullParameter(domain, "domain");
        Intrinsics.checkNotNullParameter(locale, "locale");
        Intrinsics.checkNotNullParameter(tuid, "tuid");
        Intrinsics.checkNotNullParameter(duaid, "duaid");
        Intrinsics.checkNotNullParameter(guid, "guid");
        Intrinsics.checkNotNullParameter(pageIdentity, "pageIdentity");
        Intrinsics.checkNotNullParameter(metadata, "metadata");
        Intrinsics.checkNotNullParameter(context, "context");
        return new CarFeedBackRequest(verbatim, referer, domain, locale, overall, tuid, duaid, guid, pageIdentity, metadata, context);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarFeedBackRequest)) {
            return false;
        }
        CarFeedBackRequest carFeedBackRequest = (CarFeedBackRequest) other;
        return Intrinsics.m123810e(this.verbatim, carFeedBackRequest.verbatim) && Intrinsics.m123810e(this.referer, carFeedBackRequest.referer) && Intrinsics.m123810e(this.domain, carFeedBackRequest.domain) && Intrinsics.m123810e(this.locale, carFeedBackRequest.locale) && this.overall == carFeedBackRequest.overall && Intrinsics.m123810e(this.tuid, carFeedBackRequest.tuid) && Intrinsics.m123810e(this.duaid, carFeedBackRequest.duaid) && Intrinsics.m123810e(this.guid, carFeedBackRequest.guid) && Intrinsics.m123810e(this.pageIdentity, carFeedBackRequest.pageIdentity) && Intrinsics.m123810e(this.metadata, carFeedBackRequest.metadata) && Intrinsics.m123810e(this.context, carFeedBackRequest.context);
    }

    @NotNull
    public final String getContext() {
        return this.context;
    }

    @NotNull
    public final String getDomain() {
        return this.domain;
    }

    @NotNull
    public final String getDuaid() {
        return this.duaid;
    }

    @NotNull
    public final String getGuid() {
        return this.guid;
    }

    @NotNull
    public final String getLocale() {
        return this.locale;
    }

    @NotNull
    public final MetaData getMetadata() {
        return this.metadata;
    }

    public final int getOverall() {
        return this.overall;
    }

    @NotNull
    public final String getPageIdentity() {
        return this.pageIdentity;
    }

    @NotNull
    public final String getReferer() {
        return this.referer;
    }

    @NotNull
    public final String getTuid() {
        return this.tuid;
    }

    @NotNull
    public final String getVerbatim() {
        return this.verbatim;
    }

    public int hashCode() {
        return (((((((((((((((((((this.verbatim.hashCode() * 31) + this.referer.hashCode()) * 31) + this.domain.hashCode()) * 31) + this.locale.hashCode()) * 31) + Integer.hashCode(this.overall)) * 31) + this.tuid.hashCode()) * 31) + this.duaid.hashCode()) * 31) + this.guid.hashCode()) * 31) + this.pageIdentity.hashCode()) * 31) + this.metadata.hashCode()) * 31) + this.context.hashCode();
    }

    @NotNull
    public String toString() {
        return "CarFeedBackRequest(verbatim=" + this.verbatim + ", referer=" + this.referer + ", domain=" + this.domain + ", locale=" + this.locale + ", overall=" + this.overall + ", tuid=" + this.tuid + ", duaid=" + this.duaid + ", guid=" + this.guid + ", pageIdentity=" + this.pageIdentity + ", metadata=" + this.metadata + ", context=" + this.context + ")";
    }

    public /* synthetic */ CarFeedBackRequest(String str, String str2, String str3, String str4, int i14, String str5, String str6, String str7, String str8, MetaData metaData, String str9, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i15 & 16) != 0 ? 1 : i14, str5, str6, str7, (i15 & 256) != 0 ? CarsBrandResultListing.PAGE_NAME_APPEND_KEY : str8, (i15 & 512) != 0 ? new MetaData(str2, str5, str6, str7, null, null, null, 112, null) : metaData, (i15 & 1024) != 0 ? "cars-review-breakdown" : str9);
    }
}
