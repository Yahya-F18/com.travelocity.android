package com.expedia.communications.data.model;

import as1.AbstractC5359b;
import as1.AnalyticsUiState;
import java.util.List;
import jg1.CommunicationCenterEntryPointQuery;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import qs1.CommunicationNewActivityModel;

/* compiled from: CommunicationNewActivityResource.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\r\u0010\u0004\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u000f\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0007\u0010\b\u001a\u000f\u0010\t\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\t\u0010\b\u001a\u0013\u0010\u000b\u001a\u00020\n*\u00020\u0000H\u0002¢\u0006\u0004\b\u000b\u0010\f\u001a\u0013\u0010\r\u001a\u00020\n*\u00020\u0000H\u0002¢\u0006\u0004\b\r\u0010\f\u001a\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u0006*\u00020\u0000H\u0002¢\u0006\u0004\b\u000e\u0010\u000f\u001a\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0006*\u00020\u0000H\u0002¢\u0006\u0004\b\u0010\u0010\u000f¨\u0006\u0011"}, m122960d2 = {"Ljg1/d$d;", "Lqs1/c;", "toCommunicationNewActivityModel", "(Ljg1/d$d;)Lqs1/c;", "getDefaultNewActivityModel", "()Lqs1/c;", "Las1/c;", "defaultImpressionAnalytics", "()Las1/c;", "defaultClickAnalytics", "", "unseenNotifications", "(Ljg1/d$d;)I", "unreadConversations", "impressionAnalytics", "(Ljg1/d$d;)Las1/c;", "clickAnalytics", "communications_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class CommunicationNewActivityResourceKt {
    private static final AnalyticsUiState clickAnalytics(CommunicationCenterEntryPointQuery.Data data) {
        CommunicationCenterEntryPointQuery.ClickAnalytic clickAnalytic;
        List<CommunicationCenterEntryPointQuery.ClickAnalytic> listM109333a = data.getCommunicationCenterEntryPoint().m109333a();
        if (listM109333a == null || (clickAnalytic = (CommunicationCenterEntryPointQuery.ClickAnalytic) CollectionsKt.firstOrNull(listM109333a)) == null) {
            return null;
        }
        return new AnalyticsUiState(clickAnalytic.getClientSideAnalytics(), false, 2, (DefaultConstructorMarker) null);
    }

    private static final AnalyticsUiState defaultClickAnalytics() {
        return new AnalyticsUiState(new AbstractC5359b.a(""), "", true);
    }

    private static final AnalyticsUiState defaultImpressionAnalytics() {
        return new AnalyticsUiState(new AbstractC5359b.b("", null), "", true);
    }

    @NotNull
    public static final CommunicationNewActivityModel getDefaultNewActivityModel() {
        return new CommunicationNewActivityModel(0, 0, defaultImpressionAnalytics(), defaultClickAnalytics());
    }

    private static final AnalyticsUiState impressionAnalytics(CommunicationCenterEntryPointQuery.Data data) {
        CommunicationCenterEntryPointQuery.ImpressionAnalytic impressionAnalytic;
        List<CommunicationCenterEntryPointQuery.ImpressionAnalytic> listM109336d = data.getCommunicationCenterEntryPoint().m109336d();
        if (listM109336d == null || (impressionAnalytic = (CommunicationCenterEntryPointQuery.ImpressionAnalytic) CollectionsKt.firstOrNull(listM109336d)) == null) {
            return null;
        }
        return new AnalyticsUiState(impressionAnalytic.getClientSideImpressionEventAnalytics(), false, 2, (DefaultConstructorMarker) null);
    }

    @NotNull
    public static final CommunicationNewActivityModel toCommunicationNewActivityModel(@NotNull CommunicationCenterEntryPointQuery.Data data) {
        Intrinsics.checkNotNullParameter(data, "<this>");
        return new CommunicationNewActivityModel(unseenNotifications(data), unreadConversations(data), impressionAnalytics(data), clickAnalytics(data));
    }

    private static final int unreadConversations(CommunicationCenterEntryPointQuery.Data data) {
        Integer messageUnseenCount = data.getCommunicationCenterEntryPoint().getMessageUnseenCount();
        if (messageUnseenCount != null) {
            return messageUnseenCount.intValue();
        }
        return 0;
    }

    private static final int unseenNotifications(CommunicationCenterEntryPointQuery.Data data) {
        Integer notificationUnseenCount = data.getCommunicationCenterEntryPoint().getNotificationUnseenCount();
        if (notificationUnseenCount != null) {
            return notificationUnseenCount.intValue();
        }
        return 0;
    }
}
