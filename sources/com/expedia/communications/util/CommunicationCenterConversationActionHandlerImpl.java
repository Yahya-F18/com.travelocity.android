package com.expedia.communications.util;

import android.content.Context;
import as1.AnalyticsUiState;
import com.expedia.bookings.notification.util.CommunicationCenterConversationAction;
import com.expedia.bookings.notification.util.CommunicationCenterConversationActionHandler;
import com.expedia.bookings.utils.navigation.DeepLinkActionHandler;
import com.expedia.communications.fragment.CommunicationCenterCreateTripInvitationDialogFragment;
import com.expedia.communications.tracking.CommunicationCenterTracking;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import qs1.InterfaceC63011t;

/* compiled from: CommunicationCenterConversationActionHandlerImpl.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0019\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\b\u0010\u000b\u001a\u0004\u0018\u00010\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0002¢\u0006\u0004\b\u0011\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0014\u0010\u0017R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0018R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/communications/util/CommunicationCenterConversationActionHandlerImpl;", "Lcom/expedia/bookings/notification/util/CommunicationCenterConversationActionHandler;", "Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;", "deeplinkHandler", "Lcom/expedia/communications/tracking/CommunicationCenterTracking;", "tracking", "<init>", "(Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;Lcom/expedia/communications/tracking/CommunicationCenterTracking;)V", "Landroid/content/Context;", "context", "", "deeplink", "Las1/c;", "analyticsUiState", "", "viewDetailsAction", "(Landroid/content/Context;Ljava/lang/String;Las1/c;)V", "openTripBoard", "Lqs1/t;", "action", "handle", "(Landroid/content/Context;Lqs1/t;)V", "Lcom/expedia/bookings/notification/util/CommunicationCenterConversationAction;", "(Lcom/expedia/bookings/notification/util/CommunicationCenterConversationAction;)V", "Lcom/expedia/bookings/utils/navigation/DeepLinkActionHandler;", "Lcom/expedia/communications/tracking/CommunicationCenterTracking;", "communications_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class CommunicationCenterConversationActionHandlerImpl implements CommunicationCenterConversationActionHandler {
    public static final int $stable = 8;

    @NotNull
    private final DeepLinkActionHandler deeplinkHandler;

    @NotNull
    private final CommunicationCenterTracking tracking;

    public CommunicationCenterConversationActionHandlerImpl(@NotNull DeepLinkActionHandler deeplinkHandler, @NotNull CommunicationCenterTracking tracking) {
        Intrinsics.checkNotNullParameter(deeplinkHandler, "deeplinkHandler");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        this.deeplinkHandler = deeplinkHandler;
        this.tracking = tracking;
    }

    private final void openTripBoard(Context context, String deeplink, AnalyticsUiState analyticsUiState) {
        if (analyticsUiState != null) {
            this.tracking.trackAnalyticsUiState(analyticsUiState);
        }
        if (deeplink.length() == 0) {
            return;
        }
        DeepLinkActionHandler.DefaultImpls.handleDeepLink$default(this.deeplinkHandler, deeplink, context, false, 4, null);
    }

    private final void viewDetailsAction(Context context, String deeplink, AnalyticsUiState analyticsUiState) {
        if (analyticsUiState != null) {
            this.tracking.trackAnalyticsUiState(analyticsUiState);
        }
        if (deeplink != null) {
            DeepLinkActionHandler.DefaultImpls.handleDeepLink$default(this.deeplinkHandler, deeplink, context, false, 4, null);
        }
    }

    @Override // com.expedia.bookings.notification.util.CommunicationCenterConversationActionHandler
    public void handle(@NotNull Context context, @NotNull InterfaceC63011t action) {
        CommunicationCenterConversationAction tripBoardNavigation;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof InterfaceC63011t.CreateTripInvite) {
            tripBoardNavigation = new CommunicationCenterConversationAction.CreateTripInvite(context, ((InterfaceC63011t.CreateTripInvite) action).getTripId());
        } else if (action instanceof InterfaceC63011t.TripBoardNavigation) {
            InterfaceC63011t.TripBoardNavigation tripBoardNavigation2 = (InterfaceC63011t.TripBoardNavigation) action;
            tripBoardNavigation = new CommunicationCenterConversationAction.TripBoardNavigation(context, tripBoardNavigation2.getDeeplink(), tripBoardNavigation2.getAnalytics());
        } else {
            tripBoardNavigation = CommunicationCenterConversationAction.NotDefined.INSTANCE;
        }
        handle(tripBoardNavigation);
    }

    @Override // com.expedia.bookings.notification.util.CommunicationCenterConversationActionHandler
    public void handle(@NotNull CommunicationCenterConversationAction action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (action instanceof CommunicationCenterConversationAction.CreateTripInvite) {
            CommunicationCenterConversationAction.CreateTripInvite createTripInvite = (CommunicationCenterConversationAction.CreateTripInvite) action;
            CommunicationCenterCreateTripInvitationDialogFragment.INSTANCE.showDialog(createTripInvite.getContext(), createTripInvite.getTripId());
        } else if (action instanceof CommunicationCenterConversationAction.ViewBookingDetails) {
            CommunicationCenterConversationAction.ViewBookingDetails viewBookingDetails = (CommunicationCenterConversationAction.ViewBookingDetails) action;
            viewDetailsAction(viewBookingDetails.getContext(), viewBookingDetails.getDeeplink(), viewBookingDetails.getClickAnalytics());
        } else if (action instanceof CommunicationCenterConversationAction.TripBoardNavigation) {
            CommunicationCenterConversationAction.TripBoardNavigation tripBoardNavigation = (CommunicationCenterConversationAction.TripBoardNavigation) action;
            openTripBoard(tripBoardNavigation.getContext(), tripBoardNavigation.getDeeplink(), tripBoardNavigation.getAnalyticsUiState());
        }
    }
}
