package com.expedia.p125lx.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.compose.p019ui.platform.ComposeView;
import com.expedia.p125lx.C16007R;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes2.dex */
public final class LxSharedUiOffersAdapterItemBinding implements InterfaceC29070a {

    @NonNull
    public final ComposeView lxOfferCardComposeView;

    @NonNull
    private final LinearLayout rootView;

    private LxSharedUiOffersAdapterItemBinding(@NonNull LinearLayout linearLayout, @NonNull ComposeView composeView) {
        this.rootView = linearLayout;
        this.lxOfferCardComposeView = composeView;
    }

    @NonNull
    public static LxSharedUiOffersAdapterItemBinding bind(@NonNull View view) {
        int i14 = C16007R.id.lx_offer_card_compose_view;
        ComposeView composeView = (ComposeView) C29071b.m86554a(view, i14);
        if (composeView != null) {
            return new LxSharedUiOffersAdapterItemBinding((LinearLayout) view, composeView);
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static LxSharedUiOffersAdapterItemBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static LxSharedUiOffersAdapterItemBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C16007R.layout.lx_shared_ui_offers_adapter_item, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public LinearLayout getRoot() {
        return this.rootView;
    }
}
