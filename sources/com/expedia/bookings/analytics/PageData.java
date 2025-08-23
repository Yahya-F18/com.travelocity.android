package com.expedia.bookings.analytics;

import com.expedia.cars.utils.CarConstants;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PageData.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\u0005¢\u0006\u0004\b\b\u0010\tJ\u0006\u0010\u0010\u001a\u00020\u0005J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0005HÆ\u0003J\t\u0010\u0014\u001a\u00020\u0005HÆ\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0019\u001a\u00020\u0003HÖ\u0001J\t\u0010\u001a\u001a\u00020\u0005HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/analytics/PageData;", "", CarConstants.KEY_FUNNEL_LOCATION, "", CarConstants.KEY_LINE_OF_BUSINESS, "", CarConstants.KEY_PAGE_IDENTIFIER, "traceIdOfTheView", "<init>", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getFunnelLocation", "()I", "getLineOfBusiness", "()Ljava/lang/String;", "getPageIdentifier", "getTraceIdOfTheView", "getPageIdHeaderString", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class PageData {
    private final int funnelLocation;

    @NotNull
    private final String lineOfBusiness;

    @NotNull
    private final String pageIdentifier;

    @NotNull
    private final String traceIdOfTheView;

    public PageData(int i14, @NotNull String lineOfBusiness, @NotNull String pageIdentifier, @NotNull String traceIdOfTheView) {
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(pageIdentifier, "pageIdentifier");
        Intrinsics.checkNotNullParameter(traceIdOfTheView, "traceIdOfTheView");
        this.funnelLocation = i14;
        this.lineOfBusiness = lineOfBusiness;
        this.pageIdentifier = pageIdentifier;
        this.traceIdOfTheView = traceIdOfTheView;
    }

    public static /* synthetic */ PageData copy$default(PageData pageData, int i14, String str, String str2, String str3, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            i14 = pageData.funnelLocation;
        }
        if ((i15 & 2) != 0) {
            str = pageData.lineOfBusiness;
        }
        if ((i15 & 4) != 0) {
            str2 = pageData.pageIdentifier;
        }
        if ((i15 & 8) != 0) {
            str3 = pageData.traceIdOfTheView;
        }
        return pageData.copy(i14, str, str2, str3);
    }

    /* renamed from: component1, reason: from getter */
    public final int getFunnelLocation() {
        return this.funnelLocation;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getLineOfBusiness() {
        return this.lineOfBusiness;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getPageIdentifier() {
        return this.pageIdentifier;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final String getTraceIdOfTheView() {
        return this.traceIdOfTheView;
    }

    @NotNull
    public final PageData copy(int funnelLocation, @NotNull String lineOfBusiness, @NotNull String pageIdentifier, @NotNull String traceIdOfTheView) {
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(pageIdentifier, "pageIdentifier");
        Intrinsics.checkNotNullParameter(traceIdOfTheView, "traceIdOfTheView");
        return new PageData(funnelLocation, lineOfBusiness, pageIdentifier, traceIdOfTheView);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PageData)) {
            return false;
        }
        PageData pageData = (PageData) other;
        return this.funnelLocation == pageData.funnelLocation && Intrinsics.m123810e(this.lineOfBusiness, pageData.lineOfBusiness) && Intrinsics.m123810e(this.pageIdentifier, pageData.pageIdentifier) && Intrinsics.m123810e(this.traceIdOfTheView, pageData.traceIdOfTheView);
    }

    public final int getFunnelLocation() {
        return this.funnelLocation;
    }

    @NotNull
    public final String getLineOfBusiness() {
        return this.lineOfBusiness;
    }

    @NotNull
    public final String getPageIdHeaderString() {
        return this.pageIdentifier + "," + this.lineOfBusiness + "," + this.funnelLocation;
    }

    @NotNull
    public final String getPageIdentifier() {
        return this.pageIdentifier;
    }

    @NotNull
    public final String getTraceIdOfTheView() {
        return this.traceIdOfTheView;
    }

    public int hashCode() {
        return (((((Integer.hashCode(this.funnelLocation) * 31) + this.lineOfBusiness.hashCode()) * 31) + this.pageIdentifier.hashCode()) * 31) + this.traceIdOfTheView.hashCode();
    }

    @NotNull
    public String toString() {
        return "PageData(funnelLocation=" + this.funnelLocation + ", lineOfBusiness=" + this.lineOfBusiness + ", pageIdentifier=" + this.pageIdentifier + ", traceIdOfTheView=" + this.traceIdOfTheView + ")";
    }
}
