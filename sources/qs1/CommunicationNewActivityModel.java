package qs1;

import as1.AnalyticsUiState;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CommunicationNewActivityModel.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\u000eR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0019\u001a\u0004\b\u001d\u0010\u001b¨\u0006\u001e"}, m122960d2 = {"Lqs1/c;", "", "", "unseenNotifications", "unreadConversations", "Las1/c;", "impressionAnalytics", "clickAnalytics", "<init>", "(IILas1/c;Las1/c;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "I", "getUnseenNotifications", "b", "getUnreadConversations", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Las1/c;", "getImpressionAnalytics", "()Las1/c;", "d", "getClickAnalytics", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qs1.c, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class CommunicationNewActivityModel {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final int unseenNotifications;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final int unreadConversations;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final AnalyticsUiState impressionAnalytics;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final AnalyticsUiState clickAnalytics;

    public CommunicationNewActivityModel(int i14, int i15, AnalyticsUiState analyticsUiState, AnalyticsUiState analyticsUiState2) {
        this.unseenNotifications = i14;
        this.unreadConversations = i15;
        this.impressionAnalytics = analyticsUiState;
        this.clickAnalytics = analyticsUiState2;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommunicationNewActivityModel)) {
            return false;
        }
        CommunicationNewActivityModel communicationNewActivityModel = (CommunicationNewActivityModel) other;
        return this.unseenNotifications == communicationNewActivityModel.unseenNotifications && this.unreadConversations == communicationNewActivityModel.unreadConversations && Intrinsics.m123810e(this.impressionAnalytics, communicationNewActivityModel.impressionAnalytics) && Intrinsics.m123810e(this.clickAnalytics, communicationNewActivityModel.clickAnalytics);
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.unseenNotifications) * 31) + Integer.hashCode(this.unreadConversations)) * 31;
        AnalyticsUiState analyticsUiState = this.impressionAnalytics;
        int iHashCode2 = (iHashCode + (analyticsUiState == null ? 0 : analyticsUiState.hashCode())) * 31;
        AnalyticsUiState analyticsUiState2 = this.clickAnalytics;
        return iHashCode2 + (analyticsUiState2 != null ? analyticsUiState2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CommunicationNewActivityModel(unseenNotifications=" + this.unseenNotifications + ", unreadConversations=" + this.unreadConversations + ", impressionAnalytics=" + this.impressionAnalytics + ", clickAnalytics=" + this.clickAnalytics + ")";
    }
}
