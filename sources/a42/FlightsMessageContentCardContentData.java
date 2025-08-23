package a42;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import mp.FlightsClickStreamAnalyticsFragment;
import org.jetbrains.annotations.NotNull;

/* compiled from: BagsSizeAndWeightRowData.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0014\u0010\u001aR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"La42/d;", "", "La42/e;", "header", "", "content", "Lmp/s4;", "egcsAnalytics", "<init>", "(La42/e;Ljava/util/List;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "La42/e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()La42/e;", "b", "Ljava/util/List;", "()Ljava/util/List;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: a42.d, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightsMessageContentCardContentData {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final FlightsMessageContentRowData header;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<FlightsMessageContentRowData> content;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<FlightsClickStreamAnalyticsFragment> egcsAnalytics;

    public FlightsMessageContentCardContentData(FlightsMessageContentRowData flightsMessageContentRowData, @NotNull List<FlightsMessageContentRowData> content, @NotNull List<FlightsClickStreamAnalyticsFragment> egcsAnalytics) {
        Intrinsics.checkNotNullParameter(content, "content");
        Intrinsics.checkNotNullParameter(egcsAnalytics, "egcsAnalytics");
        this.header = flightsMessageContentRowData;
        this.content = content;
        this.egcsAnalytics = egcsAnalytics;
    }

    @NotNull
    /* renamed from: a */
    public final List<FlightsMessageContentRowData> m689a() {
        return this.content;
    }

    @NotNull
    /* renamed from: b */
    public final List<FlightsClickStreamAnalyticsFragment> m690b() {
        return this.egcsAnalytics;
    }

    /* renamed from: c, reason: from getter */
    public final FlightsMessageContentRowData getHeader() {
        return this.header;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsMessageContentCardContentData)) {
            return false;
        }
        FlightsMessageContentCardContentData flightsMessageContentCardContentData = (FlightsMessageContentCardContentData) other;
        return Intrinsics.m123810e(this.header, flightsMessageContentCardContentData.header) && Intrinsics.m123810e(this.content, flightsMessageContentCardContentData.content) && Intrinsics.m123810e(this.egcsAnalytics, flightsMessageContentCardContentData.egcsAnalytics);
    }

    public int hashCode() {
        FlightsMessageContentRowData flightsMessageContentRowData = this.header;
        return ((((flightsMessageContentRowData == null ? 0 : flightsMessageContentRowData.hashCode()) * 31) + this.content.hashCode()) * 31) + this.egcsAnalytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsMessageContentCardContentData(header=" + this.header + ", content=" + this.content + ", egcsAnalytics=" + this.egcsAnalytics + ")";
    }
}
