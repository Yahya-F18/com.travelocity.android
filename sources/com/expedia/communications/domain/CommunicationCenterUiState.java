package com.expedia.communications.domain;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qs1.AbstractC63015x;
import qs1.EmptyStateModel;
import qs1.PushOptInReminderModel;

/* compiled from: GetCommunicationCenterDataUseCase.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0081\b\u0018\u00002\u00020\u0001B)\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0016\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J8\u0010\u0011\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001d\u001a\u0004\b\u001e\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001f\u001a\u0004\b \u0010\u000eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010!\u001a\u0004\b\"\u0010\u0010¨\u0006#"}, m122960d2 = {"Lcom/expedia/communications/domain/CommunicationCenterUiState;", "", "", "Lqs1/x;", "notifications", "Lqs1/h;", "emptyState", "Lqs1/z;", "pushOptInReminder", "<init>", "(Ljava/util/List;Lqs1/h;Lqs1/z;)V", "component1", "()Ljava/util/List;", "component2", "()Lqs1/h;", "component3", "()Lqs1/z;", "copy", "(Ljava/util/List;Lqs1/h;Lqs1/z;)Lcom/expedia/communications/domain/CommunicationCenterUiState;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getNotifications", "Lqs1/h;", "getEmptyState", "Lqs1/z;", "getPushOptInReminder", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class CommunicationCenterUiState {
    public static final int $stable = 8;
    private final EmptyStateModel emptyState;

    @NotNull
    private final List<AbstractC63015x> notifications;
    private final PushOptInReminderModel pushOptInReminder;

    /* JADX WARN: Multi-variable type inference failed */
    public CommunicationCenterUiState(@NotNull List<? extends AbstractC63015x> notifications, EmptyStateModel emptyStateModel, PushOptInReminderModel pushOptInReminderModel) {
        Intrinsics.checkNotNullParameter(notifications, "notifications");
        this.notifications = notifications;
        this.emptyState = emptyStateModel;
        this.pushOptInReminder = pushOptInReminderModel;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CommunicationCenterUiState copy$default(CommunicationCenterUiState communicationCenterUiState, List list, EmptyStateModel emptyStateModel, PushOptInReminderModel pushOptInReminderModel, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = communicationCenterUiState.notifications;
        }
        if ((i14 & 2) != 0) {
            emptyStateModel = communicationCenterUiState.emptyState;
        }
        if ((i14 & 4) != 0) {
            pushOptInReminderModel = communicationCenterUiState.pushOptInReminder;
        }
        return communicationCenterUiState.copy(list, emptyStateModel, pushOptInReminderModel);
    }

    @NotNull
    public final List<AbstractC63015x> component1() {
        return this.notifications;
    }

    /* renamed from: component2, reason: from getter */
    public final EmptyStateModel getEmptyState() {
        return this.emptyState;
    }

    /* renamed from: component3, reason: from getter */
    public final PushOptInReminderModel getPushOptInReminder() {
        return this.pushOptInReminder;
    }

    @NotNull
    public final CommunicationCenterUiState copy(@NotNull List<? extends AbstractC63015x> notifications, EmptyStateModel emptyState, PushOptInReminderModel pushOptInReminder) {
        Intrinsics.checkNotNullParameter(notifications, "notifications");
        return new CommunicationCenterUiState(notifications, emptyState, pushOptInReminder);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CommunicationCenterUiState)) {
            return false;
        }
        CommunicationCenterUiState communicationCenterUiState = (CommunicationCenterUiState) other;
        return Intrinsics.m123810e(this.notifications, communicationCenterUiState.notifications) && Intrinsics.m123810e(this.emptyState, communicationCenterUiState.emptyState) && Intrinsics.m123810e(this.pushOptInReminder, communicationCenterUiState.pushOptInReminder);
    }

    public final EmptyStateModel getEmptyState() {
        return this.emptyState;
    }

    @NotNull
    public final List<AbstractC63015x> getNotifications() {
        return this.notifications;
    }

    public final PushOptInReminderModel getPushOptInReminder() {
        return this.pushOptInReminder;
    }

    public int hashCode() {
        int iHashCode = this.notifications.hashCode() * 31;
        EmptyStateModel emptyStateModel = this.emptyState;
        int iHashCode2 = (iHashCode + (emptyStateModel == null ? 0 : emptyStateModel.hashCode())) * 31;
        PushOptInReminderModel pushOptInReminderModel = this.pushOptInReminder;
        return iHashCode2 + (pushOptInReminderModel != null ? pushOptInReminderModel.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CommunicationCenterUiState(notifications=" + this.notifications + ", emptyState=" + this.emptyState + ", pushOptInReminder=" + this.pushOptInReminder + ")";
    }
}
