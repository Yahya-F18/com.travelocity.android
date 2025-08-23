package com.expedia.android.trips.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSBanner;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.itin.confirmation.flight.failedSplitTicket.FailedSplitTicketView;
import com.expediagroup.egds.components.core.views.EGDSLink;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class ItinConfirmationFailedSplitTicketViewBinding implements InterfaceC29070a {

    @NonNull
    public final UDSBanner failedSplitTicketBanner;

    @NonNull
    public final EGDSLink failedSplitTicketRetryLink;

    @NonNull
    private final FailedSplitTicketView rootView;

    private ItinConfirmationFailedSplitTicketViewBinding(@NonNull FailedSplitTicketView failedSplitTicketView, @NonNull UDSBanner uDSBanner, @NonNull EGDSLink eGDSLink) {
        this.rootView = failedSplitTicketView;
        this.failedSplitTicketBanner = uDSBanner;
        this.failedSplitTicketRetryLink = eGDSLink;
    }

    @NonNull
    public static ItinConfirmationFailedSplitTicketViewBinding bind(@NonNull View view) {
        int i14 = C9867R.id.failed_split_ticket_banner;
        UDSBanner uDSBanner = (UDSBanner) C29071b.m86554a(view, i14);
        if (uDSBanner != null) {
            i14 = C9867R.id.failed_split_ticket_retry_link;
            EGDSLink eGDSLink = (EGDSLink) C29071b.m86554a(view, i14);
            if (eGDSLink != null) {
                return new ItinConfirmationFailedSplitTicketViewBinding((FailedSplitTicketView) view, uDSBanner, eGDSLink);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static ItinConfirmationFailedSplitTicketViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItinConfirmationFailedSplitTicketViewBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9867R.layout.itin_confirmation_failed_split_ticket_view, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public FailedSplitTicketView getRoot() {
        return this.rootView;
    }
}
