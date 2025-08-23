package com.expedia.trips.common.navigation;

import android.content.Context;
import android.content.ContextWrapper;
import androidx.fragment.app.FragmentActivity;
import androidx.view.C1525t;
import com.expediagroup.p150ui.platform.mojo.protocol.model.BottomSheetElement;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wt2.InterfaceC80867b;
import wt2.InterfaceC80868c;

/* compiled from: TripsNavigator.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0010\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0013\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0012H\u0002¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0018\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u0017H\u0002¢\u0006\u0004\b\u0018\u0010\u0019J\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u001a\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u001c\u0010\u001dJ\u0017\u0010\u001f\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010!R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\"R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010#¨\u0006$"}, m122960d2 = {"Lcom/expedia/trips/common/navigation/NavigatorImpl;", "Lwt2/b;", "Lcom/expedia/trips/common/navigation/TripsNavigator;", "navigator", "Landroid/content/Context;", "context", "", BottomSheetElement.JSON_PROPERTY_IS_MODAL, "<init>", "(Lcom/expedia/trips/common/navigation/TripsNavigator;Landroid/content/Context;Z)V", "Lwt2/c$b;", "action", "", "navigateToDialPhone", "(Lwt2/c$b;)V", "Lwt2/c$d;", "navigateToSendEmail", "(Lwt2/c$d;)V", "Lwt2/c$e;", "navigateToUrl", "(Lwt2/c$e;)V", "navigateBack", "(Landroid/content/Context;)V", "Lwt2/c$c;", "navigateToInboxConversation", "(Lwt2/c$c;)V", "incomingContext", "Landroidx/fragment/app/FragmentActivity;", "getParentActivity", "(Landroid/content/Context;)Landroidx/fragment/app/FragmentActivity;", "Lwt2/c;", "navigate", "(Lwt2/c;)V", "Lcom/expedia/trips/common/navigation/TripsNavigator;", "Landroid/content/Context;", "Z", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final class NavigatorImpl implements InterfaceC80867b {
    public static final int $stable = 8;

    @NotNull
    private final Context context;
    private final boolean isModal;

    @NotNull
    private final TripsNavigator navigator;

    public NavigatorImpl(@NotNull TripsNavigator navigator, @NotNull Context context, boolean z14) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(context, "context");
        this.navigator = navigator;
        this.context = context;
        this.isModal = z14;
    }

    private final FragmentActivity getParentActivity(Context incomingContext) {
        while (incomingContext instanceof ContextWrapper) {
            if (incomingContext instanceof FragmentActivity) {
                return (FragmentActivity) incomingContext;
            }
            incomingContext = ((ContextWrapper) incomingContext).getBaseContext();
        }
        return null;
    }

    private final void navigateBack(Context context) {
        C1525t onBackPressedDispatcher;
        FragmentActivity parentActivity = getParentActivity(context);
        if (parentActivity == null || (onBackPressedDispatcher = parentActivity.getOnBackPressedDispatcher()) == null) {
            return;
        }
        onBackPressedDispatcher.m4808l();
    }

    private final void navigateToDialPhone(InterfaceC80868c.NavigateToDialTelephone action) {
        this.navigator.launchTel(this.context, action.getPhoneNumber());
    }

    private final void navigateToInboxConversation(InterfaceC80868c.c action) {
        this.navigator.launchCommunicationCenterScreen(this.context, action.getItineraryNumber(), action.getCom.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams.orderNumber java.lang.String(), action.getOrderLineId());
    }

    private final void navigateToSendEmail(InterfaceC80868c.NavigateToSendEmail action) {
        this.navigator.launchEmail(this.context, action.getEmail());
    }

    private final void navigateToUrl(InterfaceC80868c.e action) {
        this.navigator.launchUrl(this.context, action.getResource(), action.getOpenExternally(), this.isModal);
    }

    @Override // wt2.InterfaceC80867b
    public void navigate(@NotNull InterfaceC80868c action) {
        Intrinsics.checkNotNullParameter(action, "action");
        if (Intrinsics.m123810e(action, InterfaceC80868c.a.f334069a)) {
            navigateBack(this.context);
            return;
        }
        if (action instanceof InterfaceC80868c.e) {
            navigateToUrl((InterfaceC80868c.e) action);
            return;
        }
        if (action instanceof InterfaceC80868c.NavigateToSendEmail) {
            navigateToSendEmail((InterfaceC80868c.NavigateToSendEmail) action);
            return;
        }
        if (action instanceof InterfaceC80868c.NavigateToDialTelephone) {
            navigateToDialPhone((InterfaceC80868c.NavigateToDialTelephone) action);
        } else if (action instanceof InterfaceC80868c.c) {
            navigateToInboxConversation((InterfaceC80868c.c) action);
        } else if (!Intrinsics.m123810e(action, InterfaceC80868c.f.f334080a)) {
            throw new NoWhenBranchMatchedException();
        }
    }
}
