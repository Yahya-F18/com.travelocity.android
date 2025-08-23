package com.expedia.analytics.platformentry;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PlatformEntryDeeplinkData.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b5\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0083\u0001\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0003\u0012\b\b\u0002\u0010\n\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\f\u0012\b\b\u0002\u0010\r\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0003¢\u0006\u0004\b\u0012\u0010\u0013J\t\u00104\u001a\u00020\u0003HÆ\u0003J\t\u00105\u001a\u00020\u0003HÆ\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\t\u00108\u001a\u00020\bHÆ\u0003J\t\u00109\u001a\u00020\u0003HÆ\u0003J\t\u0010:\u001a\u00020\u0003HÆ\u0003J\t\u0010;\u001a\u00020\fHÆ\u0003J\t\u0010<\u001a\u00020\u000eHÆ\u0003J\t\u0010=\u001a\u00020\u0003HÆ\u0003J\t\u0010>\u001a\u00020\u0003HÆ\u0003J\t\u0010?\u001a\u00020\u0003HÆ\u0003J\u0085\u0001\u0010@\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\b\b\u0002\u0010\n\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\f2\b\b\u0002\u0010\r\u001a\u00020\u000e2\b\b\u0002\u0010\u000f\u001a\u00020\u00032\b\b\u0002\u0010\u0010\u001a\u00020\u00032\b\b\u0002\u0010\u0011\u001a\u00020\u0003HÆ\u0001J\u0013\u0010A\u001a\u00020\f2\b\u0010B\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010C\u001a\u00020DHÖ\u0001J\t\u0010E\u001a\u00020\u0003HÖ\u0001R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R\u001a\u0010\u0004\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u0018\u0010\u0015\"\u0004\b\u0019\u0010\u0017R\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001a\u0010\u0015\"\u0004\b\u001b\u0010\u0017R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0015\"\u0004\b\u001d\u0010\u0017R\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!R\u001a\u0010\t\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u0015\"\u0004\b#\u0010\u0017R\u001a\u0010\n\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u0015\"\u0004\b%\u0010\u0017R\u001a\u0010\u000b\u001a\u00020\fX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R\u001a\u0010\r\u001a\u00020\u000eX\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001a\u0010\u000f\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u0015\"\u0004\b/\u0010\u0017R\u001a\u0010\u0010\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u0015\"\u0004\b1\u0010\u0017R\u001a\u0010\u0011\u001a\u00020\u0003X\u0086\u000e¢\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u0015\"\u0004\b3\u0010\u0017¨\u0006F"}, m122960d2 = {"Lcom/expedia/analytics/platformentry/PlatformEntryDeeplinkData;", "", PlatformEntrySystemEvent.DATA_INCOMING_URL, "", "host", PlatformEntrySystemEvent.DATA_TARGET_URL, "resolvedUrl", "type", "Lcom/expedia/analytics/platformentry/PlatformEntryDeeplinkType;", "branchPosbackUrl", "branchReferrer", "branchFirstLaunch", "", "branchClickTimestamp", "", "mktCode", "mktCodeDetail", "referer", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/analytics/platformentry/PlatformEntryDeeplinkType;Ljava/lang/String;Ljava/lang/String;ZJLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getIncomingUrl", "()Ljava/lang/String;", "setIncomingUrl", "(Ljava/lang/String;)V", "getHost", "setHost", "getTargetUrl", "setTargetUrl", "getResolvedUrl", "setResolvedUrl", "getType", "()Lcom/expedia/analytics/platformentry/PlatformEntryDeeplinkType;", "setType", "(Lcom/expedia/analytics/platformentry/PlatformEntryDeeplinkType;)V", "getBranchPosbackUrl", "setBranchPosbackUrl", "getBranchReferrer", "setBranchReferrer", "getBranchFirstLaunch", "()Z", "setBranchFirstLaunch", "(Z)V", "getBranchClickTimestamp", "()J", "setBranchClickTimestamp", "(J)V", "getMktCode", "setMktCode", "getMktCodeDetail", "setMktCodeDetail", "getReferer", "setReferer", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "other", "hashCode", "", "toString", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class PlatformEntryDeeplinkData {
    private long branchClickTimestamp;
    private boolean branchFirstLaunch;

    @NotNull
    private String branchPosbackUrl;

    @NotNull
    private String branchReferrer;

    @NotNull
    private String host;

    @NotNull
    private String incomingUrl;

    @NotNull
    private String mktCode;

    @NotNull
    private String mktCodeDetail;

    @NotNull
    private String referer;
    private String resolvedUrl;
    private String targetUrl;

    @NotNull
    private PlatformEntryDeeplinkType type;

    public PlatformEntryDeeplinkData() {
        this(null, null, null, null, null, null, null, false, 0L, null, null, null, 4095, null);
    }

    public static /* synthetic */ PlatformEntryDeeplinkData copy$default(PlatformEntryDeeplinkData platformEntryDeeplinkData, String str, String str2, String str3, String str4, PlatformEntryDeeplinkType platformEntryDeeplinkType, String str5, String str6, boolean z14, long j14, String str7, String str8, String str9, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = platformEntryDeeplinkData.incomingUrl;
        }
        return platformEntryDeeplinkData.copy(str, (i14 & 2) != 0 ? platformEntryDeeplinkData.host : str2, (i14 & 4) != 0 ? platformEntryDeeplinkData.targetUrl : str3, (i14 & 8) != 0 ? platformEntryDeeplinkData.resolvedUrl : str4, (i14 & 16) != 0 ? platformEntryDeeplinkData.type : platformEntryDeeplinkType, (i14 & 32) != 0 ? platformEntryDeeplinkData.branchPosbackUrl : str5, (i14 & 64) != 0 ? platformEntryDeeplinkData.branchReferrer : str6, (i14 & 128) != 0 ? platformEntryDeeplinkData.branchFirstLaunch : z14, (i14 & 256) != 0 ? platformEntryDeeplinkData.branchClickTimestamp : j14, (i14 & 512) != 0 ? platformEntryDeeplinkData.mktCode : str7, (i14 & 1024) != 0 ? platformEntryDeeplinkData.mktCodeDetail : str8, (i14 & 2048) != 0 ? platformEntryDeeplinkData.referer : str9);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getIncomingUrl() {
        return this.incomingUrl;
    }

    @NotNull
    /* renamed from: component10, reason: from getter */
    public final String getMktCode() {
        return this.mktCode;
    }

    @NotNull
    /* renamed from: component11, reason: from getter */
    public final String getMktCodeDetail() {
        return this.mktCodeDetail;
    }

    @NotNull
    /* renamed from: component12, reason: from getter */
    public final String getReferer() {
        return this.referer;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getHost() {
        return this.host;
    }

    /* renamed from: component3, reason: from getter */
    public final String getTargetUrl() {
        return this.targetUrl;
    }

    /* renamed from: component4, reason: from getter */
    public final String getResolvedUrl() {
        return this.resolvedUrl;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final PlatformEntryDeeplinkType getType() {
        return this.type;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final String getBranchPosbackUrl() {
        return this.branchPosbackUrl;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final String getBranchReferrer() {
        return this.branchReferrer;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getBranchFirstLaunch() {
        return this.branchFirstLaunch;
    }

    /* renamed from: component9, reason: from getter */
    public final long getBranchClickTimestamp() {
        return this.branchClickTimestamp;
    }

    @NotNull
    public final PlatformEntryDeeplinkData copy(@NotNull String incomingUrl, @NotNull String host, String targetUrl, String resolvedUrl, @NotNull PlatformEntryDeeplinkType type, @NotNull String branchPosbackUrl, @NotNull String branchReferrer, boolean branchFirstLaunch, long branchClickTimestamp, @NotNull String mktCode, @NotNull String mktCodeDetail, @NotNull String referer) {
        Intrinsics.checkNotNullParameter(incomingUrl, "incomingUrl");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(branchPosbackUrl, "branchPosbackUrl");
        Intrinsics.checkNotNullParameter(branchReferrer, "branchReferrer");
        Intrinsics.checkNotNullParameter(mktCode, "mktCode");
        Intrinsics.checkNotNullParameter(mktCodeDetail, "mktCodeDetail");
        Intrinsics.checkNotNullParameter(referer, "referer");
        return new PlatformEntryDeeplinkData(incomingUrl, host, targetUrl, resolvedUrl, type, branchPosbackUrl, branchReferrer, branchFirstLaunch, branchClickTimestamp, mktCode, mktCodeDetail, referer);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PlatformEntryDeeplinkData)) {
            return false;
        }
        PlatformEntryDeeplinkData platformEntryDeeplinkData = (PlatformEntryDeeplinkData) other;
        return Intrinsics.m123810e(this.incomingUrl, platformEntryDeeplinkData.incomingUrl) && Intrinsics.m123810e(this.host, platformEntryDeeplinkData.host) && Intrinsics.m123810e(this.targetUrl, platformEntryDeeplinkData.targetUrl) && Intrinsics.m123810e(this.resolvedUrl, platformEntryDeeplinkData.resolvedUrl) && this.type == platformEntryDeeplinkData.type && Intrinsics.m123810e(this.branchPosbackUrl, platformEntryDeeplinkData.branchPosbackUrl) && Intrinsics.m123810e(this.branchReferrer, platformEntryDeeplinkData.branchReferrer) && this.branchFirstLaunch == platformEntryDeeplinkData.branchFirstLaunch && this.branchClickTimestamp == platformEntryDeeplinkData.branchClickTimestamp && Intrinsics.m123810e(this.mktCode, platformEntryDeeplinkData.mktCode) && Intrinsics.m123810e(this.mktCodeDetail, platformEntryDeeplinkData.mktCodeDetail) && Intrinsics.m123810e(this.referer, platformEntryDeeplinkData.referer);
    }

    public final long getBranchClickTimestamp() {
        return this.branchClickTimestamp;
    }

    public final boolean getBranchFirstLaunch() {
        return this.branchFirstLaunch;
    }

    @NotNull
    public final String getBranchPosbackUrl() {
        return this.branchPosbackUrl;
    }

    @NotNull
    public final String getBranchReferrer() {
        return this.branchReferrer;
    }

    @NotNull
    public final String getHost() {
        return this.host;
    }

    @NotNull
    public final String getIncomingUrl() {
        return this.incomingUrl;
    }

    @NotNull
    public final String getMktCode() {
        return this.mktCode;
    }

    @NotNull
    public final String getMktCodeDetail() {
        return this.mktCodeDetail;
    }

    @NotNull
    public final String getReferer() {
        return this.referer;
    }

    public final String getResolvedUrl() {
        return this.resolvedUrl;
    }

    public final String getTargetUrl() {
        return this.targetUrl;
    }

    @NotNull
    public final PlatformEntryDeeplinkType getType() {
        return this.type;
    }

    public int hashCode() {
        int iHashCode = ((this.incomingUrl.hashCode() * 31) + this.host.hashCode()) * 31;
        String str = this.targetUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.resolvedUrl;
        return ((((((((((((((((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.type.hashCode()) * 31) + this.branchPosbackUrl.hashCode()) * 31) + this.branchReferrer.hashCode()) * 31) + Boolean.hashCode(this.branchFirstLaunch)) * 31) + Long.hashCode(this.branchClickTimestamp)) * 31) + this.mktCode.hashCode()) * 31) + this.mktCodeDetail.hashCode()) * 31) + this.referer.hashCode();
    }

    public final void setBranchClickTimestamp(long j14) {
        this.branchClickTimestamp = j14;
    }

    public final void setBranchFirstLaunch(boolean z14) {
        this.branchFirstLaunch = z14;
    }

    public final void setBranchPosbackUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.branchPosbackUrl = str;
    }

    public final void setBranchReferrer(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.branchReferrer = str;
    }

    public final void setHost(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.host = str;
    }

    public final void setIncomingUrl(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.incomingUrl = str;
    }

    public final void setMktCode(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mktCode = str;
    }

    public final void setMktCodeDetail(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.mktCodeDetail = str;
    }

    public final void setReferer(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.referer = str;
    }

    public final void setResolvedUrl(String str) {
        this.resolvedUrl = str;
    }

    public final void setTargetUrl(String str) {
        this.targetUrl = str;
    }

    public final void setType(@NotNull PlatformEntryDeeplinkType platformEntryDeeplinkType) {
        Intrinsics.checkNotNullParameter(platformEntryDeeplinkType, "<set-?>");
        this.type = platformEntryDeeplinkType;
    }

    @NotNull
    public String toString() {
        return "PlatformEntryDeeplinkData(incomingUrl=" + this.incomingUrl + ", host=" + this.host + ", targetUrl=" + this.targetUrl + ", resolvedUrl=" + this.resolvedUrl + ", type=" + this.type + ", branchPosbackUrl=" + this.branchPosbackUrl + ", branchReferrer=" + this.branchReferrer + ", branchFirstLaunch=" + this.branchFirstLaunch + ", branchClickTimestamp=" + this.branchClickTimestamp + ", mktCode=" + this.mktCode + ", mktCodeDetail=" + this.mktCodeDetail + ", referer=" + this.referer + ")";
    }

    public PlatformEntryDeeplinkData(@NotNull String incomingUrl, @NotNull String host, String str, String str2, @NotNull PlatformEntryDeeplinkType type, @NotNull String branchPosbackUrl, @NotNull String branchReferrer, boolean z14, long j14, @NotNull String mktCode, @NotNull String mktCodeDetail, @NotNull String referer) {
        Intrinsics.checkNotNullParameter(incomingUrl, "incomingUrl");
        Intrinsics.checkNotNullParameter(host, "host");
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(branchPosbackUrl, "branchPosbackUrl");
        Intrinsics.checkNotNullParameter(branchReferrer, "branchReferrer");
        Intrinsics.checkNotNullParameter(mktCode, "mktCode");
        Intrinsics.checkNotNullParameter(mktCodeDetail, "mktCodeDetail");
        Intrinsics.checkNotNullParameter(referer, "referer");
        this.incomingUrl = incomingUrl;
        this.host = host;
        this.targetUrl = str;
        this.resolvedUrl = str2;
        this.type = type;
        this.branchPosbackUrl = branchPosbackUrl;
        this.branchReferrer = branchReferrer;
        this.branchFirstLaunch = z14;
        this.branchClickTimestamp = j14;
        this.mktCode = mktCode;
        this.mktCodeDetail = mktCodeDetail;
        this.referer = referer;
    }

    public /* synthetic */ PlatformEntryDeeplinkData(String str, String str2, String str3, String str4, PlatformEntryDeeplinkType platformEntryDeeplinkType, String str5, String str6, boolean z14, long j14, String str7, String str8, String str9, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? "" : str, (i14 & 2) != 0 ? "" : str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) == 0 ? str4 : null, (i14 & 16) != 0 ? PlatformEntryDeeplinkType.UNIVERSAL : platformEntryDeeplinkType, (i14 & 32) != 0 ? "" : str5, (i14 & 64) != 0 ? "" : str6, (i14 & 128) != 0 ? false : z14, (i14 & 256) != 0 ? 0L : j14, (i14 & 512) != 0 ? "" : str7, (i14 & 1024) != 0 ? "" : str8, (i14 & 2048) != 0 ? "" : str9);
    }
}
