package com.expedia.communications.data;

import as1.AnalyticsUiState;
import aw3.InterfaceC5597e0;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EntryPointUiState.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0006¢\u0006\u0004\b\f\u0010\rJ\u0016\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u000e\u0010\u000fJ\u0016\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0010\u0010\u000fJ\u0016\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0016\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0012J\u0016\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\n0\u0006HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0012J`\u0010\u0015\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u0006HÆ\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0017HÖ\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0010\u0010\u001a\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001d\u001a\u00020\n2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001d\u0010\u001eR(\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0004\u0010\u001f\u001a\u0004\b \u0010\u000f\"\u0004\b!\u0010\"R(\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0005\u0010\u001f\u001a\u0004\b#\u0010\u000f\"\u0004\b$\u0010\"R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010%\u001a\u0004\b&\u0010\u0012R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\t\u0010%\u001a\u0004\b'\u0010\u0012R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00068\u0006¢\u0006\f\n\u0004\b\u000b\u0010%\u001a\u0004\b(\u0010\u0012¨\u0006)"}, m122960d2 = {"Lcom/expedia/communications/data/EntryPointUiState;", "", "", "Las1/c;", "impressionAnalytics", "clickAnalytics", "Law3/e0;", "", "unseenNotifications", "unreadConversations", "", "unseenActivity", "<init>", "(Ljava/util/List;Ljava/util/List;Law3/e0;Law3/e0;Law3/e0;)V", "component1", "()Ljava/util/List;", "component2", "component3", "()Law3/e0;", "component4", "component5", "copy", "(Ljava/util/List;Ljava/util/List;Law3/e0;Law3/e0;Law3/e0;)Lcom/expedia/communications/data/EntryPointUiState;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getImpressionAnalytics", "setImpressionAnalytics", "(Ljava/util/List;)V", "getClickAnalytics", "setClickAnalytics", "Law3/e0;", "getUnseenNotifications", "getUnreadConversations", "getUnseenActivity", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class EntryPointUiState {
    public static final int $stable = 8;

    @NotNull
    private List<AnalyticsUiState> clickAnalytics;

    @NotNull
    private List<AnalyticsUiState> impressionAnalytics;

    @NotNull
    private final InterfaceC5597e0<Integer> unreadConversations;

    @NotNull
    private final InterfaceC5597e0<Boolean> unseenActivity;

    @NotNull
    private final InterfaceC5597e0<Integer> unseenNotifications;

    public EntryPointUiState(@NotNull List<AnalyticsUiState> impressionAnalytics, @NotNull List<AnalyticsUiState> clickAnalytics, @NotNull InterfaceC5597e0<Integer> unseenNotifications, @NotNull InterfaceC5597e0<Integer> unreadConversations, @NotNull InterfaceC5597e0<Boolean> unseenActivity) {
        Intrinsics.checkNotNullParameter(impressionAnalytics, "impressionAnalytics");
        Intrinsics.checkNotNullParameter(clickAnalytics, "clickAnalytics");
        Intrinsics.checkNotNullParameter(unseenNotifications, "unseenNotifications");
        Intrinsics.checkNotNullParameter(unreadConversations, "unreadConversations");
        Intrinsics.checkNotNullParameter(unseenActivity, "unseenActivity");
        this.impressionAnalytics = impressionAnalytics;
        this.clickAnalytics = clickAnalytics;
        this.unseenNotifications = unseenNotifications;
        this.unreadConversations = unreadConversations;
        this.unseenActivity = unseenActivity;
    }

    public static /* synthetic */ EntryPointUiState copy$default(EntryPointUiState entryPointUiState, List list, List list2, InterfaceC5597e0 interfaceC5597e0, InterfaceC5597e0 interfaceC5597e02, InterfaceC5597e0 interfaceC5597e03, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = entryPointUiState.impressionAnalytics;
        }
        if ((i14 & 2) != 0) {
            list2 = entryPointUiState.clickAnalytics;
        }
        if ((i14 & 4) != 0) {
            interfaceC5597e0 = entryPointUiState.unseenNotifications;
        }
        if ((i14 & 8) != 0) {
            interfaceC5597e02 = entryPointUiState.unreadConversations;
        }
        if ((i14 & 16) != 0) {
            interfaceC5597e03 = entryPointUiState.unseenActivity;
        }
        InterfaceC5597e0 interfaceC5597e04 = interfaceC5597e03;
        InterfaceC5597e0 interfaceC5597e05 = interfaceC5597e0;
        return entryPointUiState.copy(list, list2, interfaceC5597e05, interfaceC5597e02, interfaceC5597e04);
    }

    @NotNull
    public final List<AnalyticsUiState> component1() {
        return this.impressionAnalytics;
    }

    @NotNull
    public final List<AnalyticsUiState> component2() {
        return this.clickAnalytics;
    }

    @NotNull
    public final InterfaceC5597e0<Integer> component3() {
        return this.unseenNotifications;
    }

    @NotNull
    public final InterfaceC5597e0<Integer> component4() {
        return this.unreadConversations;
    }

    @NotNull
    public final InterfaceC5597e0<Boolean> component5() {
        return this.unseenActivity;
    }

    @NotNull
    public final EntryPointUiState copy(@NotNull List<AnalyticsUiState> impressionAnalytics, @NotNull List<AnalyticsUiState> clickAnalytics, @NotNull InterfaceC5597e0<Integer> unseenNotifications, @NotNull InterfaceC5597e0<Integer> unreadConversations, @NotNull InterfaceC5597e0<Boolean> unseenActivity) {
        Intrinsics.checkNotNullParameter(impressionAnalytics, "impressionAnalytics");
        Intrinsics.checkNotNullParameter(clickAnalytics, "clickAnalytics");
        Intrinsics.checkNotNullParameter(unseenNotifications, "unseenNotifications");
        Intrinsics.checkNotNullParameter(unreadConversations, "unreadConversations");
        Intrinsics.checkNotNullParameter(unseenActivity, "unseenActivity");
        return new EntryPointUiState(impressionAnalytics, clickAnalytics, unseenNotifications, unreadConversations, unseenActivity);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EntryPointUiState)) {
            return false;
        }
        EntryPointUiState entryPointUiState = (EntryPointUiState) other;
        return Intrinsics.m123810e(this.impressionAnalytics, entryPointUiState.impressionAnalytics) && Intrinsics.m123810e(this.clickAnalytics, entryPointUiState.clickAnalytics) && Intrinsics.m123810e(this.unseenNotifications, entryPointUiState.unseenNotifications) && Intrinsics.m123810e(this.unreadConversations, entryPointUiState.unreadConversations) && Intrinsics.m123810e(this.unseenActivity, entryPointUiState.unseenActivity);
    }

    @NotNull
    public final List<AnalyticsUiState> getClickAnalytics() {
        return this.clickAnalytics;
    }

    @NotNull
    public final List<AnalyticsUiState> getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    @NotNull
    public final InterfaceC5597e0<Integer> getUnreadConversations() {
        return this.unreadConversations;
    }

    @NotNull
    public final InterfaceC5597e0<Boolean> getUnseenActivity() {
        return this.unseenActivity;
    }

    @NotNull
    public final InterfaceC5597e0<Integer> getUnseenNotifications() {
        return this.unseenNotifications;
    }

    public int hashCode() {
        return (((((((this.impressionAnalytics.hashCode() * 31) + this.clickAnalytics.hashCode()) * 31) + this.unseenNotifications.hashCode()) * 31) + this.unreadConversations.hashCode()) * 31) + this.unseenActivity.hashCode();
    }

    public final void setClickAnalytics(@NotNull List<AnalyticsUiState> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.clickAnalytics = list;
    }

    public final void setImpressionAnalytics(@NotNull List<AnalyticsUiState> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.impressionAnalytics = list;
    }

    @NotNull
    public String toString() {
        return "EntryPointUiState(impressionAnalytics=" + this.impressionAnalytics + ", clickAnalytics=" + this.clickAnalytics + ", unseenNotifications=" + this.unseenNotifications + ", unreadConversations=" + this.unreadConversations + ", unseenActivity=" + this.unseenActivity + ")";
    }

    public /* synthetic */ EntryPointUiState(List list, List list2, InterfaceC5597e0 interfaceC5597e0, InterfaceC5597e0 interfaceC5597e02, InterfaceC5597e0 interfaceC5597e03, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? C41063f.m123527n() : list, (i14 & 2) != 0 ? C41063f.m123527n() : list2, interfaceC5597e0, interfaceC5597e02, interfaceC5597e03);
    }
}
