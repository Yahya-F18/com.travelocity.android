package com.expedia.bookings.androidcommon.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSMessagingCard;
import com.expedia.bookings.androidcommon.C10001R;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class MessagingCardHolderBinding implements InterfaceC29070a {

    @NonNull
    public final UDSMessagingCard messagingCard;

    @NonNull
    private final UDSMessagingCard rootView;

    private MessagingCardHolderBinding(@NonNull UDSMessagingCard uDSMessagingCard, @NonNull UDSMessagingCard uDSMessagingCard2) {
        this.rootView = uDSMessagingCard;
        this.messagingCard = uDSMessagingCard2;
    }

    @NonNull
    public static MessagingCardHolderBinding bind(@NonNull View view) {
        if (view == null) {
            throw new NullPointerException("rootView");
        }
        UDSMessagingCard uDSMessagingCard = (UDSMessagingCard) view;
        return new MessagingCardHolderBinding(uDSMessagingCard, uDSMessagingCard);
    }

    @NonNull
    public static MessagingCardHolderBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static MessagingCardHolderBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C10001R.layout.messaging_card_holder, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public UDSMessagingCard getRoot() {
        return this.rootView;
    }
}
