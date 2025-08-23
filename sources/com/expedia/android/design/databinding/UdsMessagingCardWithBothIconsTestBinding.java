package com.expedia.android.design.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.UDSMessagingCard;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class UdsMessagingCardWithBothIconsTestBinding implements InterfaceC29070a {

    @NonNull
    private final UDSMessagingCard rootView;

    private UdsMessagingCardWithBothIconsTestBinding(@NonNull UDSMessagingCard uDSMessagingCard) {
        this.rootView = uDSMessagingCard;
    }

    @NonNull
    public static UdsMessagingCardWithBothIconsTestBinding bind(@NonNull View view) {
        if (view != null) {
            return new UdsMessagingCardWithBothIconsTestBinding((UDSMessagingCard) view);
        }
        throw new NullPointerException("rootView");
    }

    @NonNull
    public static UdsMessagingCardWithBothIconsTestBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static UdsMessagingCardWithBothIconsTestBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9671R.layout.uds_messaging_card_with_both_icons_test, viewGroup, false);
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
