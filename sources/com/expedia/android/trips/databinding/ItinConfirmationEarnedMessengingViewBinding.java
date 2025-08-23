package com.expedia.android.trips.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.itin.confirmation.earnedmessaging.ItinConfirmationEarnedMessagingView;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class ItinConfirmationEarnedMessengingViewBinding implements InterfaceC29070a {

    @NonNull
    public final ImageView earnedMessagingLogo;

    @NonNull
    public final TextView earnedMessagingText;

    @NonNull
    private final ItinConfirmationEarnedMessagingView rootView;

    private ItinConfirmationEarnedMessengingViewBinding(@NonNull ItinConfirmationEarnedMessagingView itinConfirmationEarnedMessagingView, @NonNull ImageView imageView, @NonNull TextView textView) {
        this.rootView = itinConfirmationEarnedMessagingView;
        this.earnedMessagingLogo = imageView;
        this.earnedMessagingText = textView;
    }

    @NonNull
    public static ItinConfirmationEarnedMessengingViewBinding bind(@NonNull View view) {
        int i14 = C9867R.id.earnedMessagingLogo;
        ImageView imageView = (ImageView) C29071b.m86554a(view, i14);
        if (imageView != null) {
            i14 = C9867R.id.earnedMessagingText;
            TextView textView = (TextView) C29071b.m86554a(view, i14);
            if (textView != null) {
                return new ItinConfirmationEarnedMessengingViewBinding((ItinConfirmationEarnedMessagingView) view, imageView, textView);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static ItinConfirmationEarnedMessengingViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItinConfirmationEarnedMessengingViewBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9867R.layout.itin_confirmation_earned_messenging_view, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public ItinConfirmationEarnedMessagingView getRoot() {
        return this.rootView;
    }
}
