package com.expedia.android.trips.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.itin.confirmation.p078lx.LxConfirmationCrossSellView;
import com.expediagroup.egds.components.core.views.EGDSLink;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes3.dex */
public final class ItinLxConfirmationCrossSellViewBinding implements InterfaceC29070a {

    @NonNull
    public final TextView lxConfirmationCrossSellText;

    @NonNull
    private final LxConfirmationCrossSellView rootView;

    @NonNull
    public final EGDSLink shopMoreActivitiesLink;

    private ItinLxConfirmationCrossSellViewBinding(@NonNull LxConfirmationCrossSellView lxConfirmationCrossSellView, @NonNull TextView textView, @NonNull EGDSLink eGDSLink) {
        this.rootView = lxConfirmationCrossSellView;
        this.lxConfirmationCrossSellText = textView;
        this.shopMoreActivitiesLink = eGDSLink;
    }

    @NonNull
    public static ItinLxConfirmationCrossSellViewBinding bind(@NonNull View view) {
        int i14 = C9867R.id.lx_confirmation_cross_sell_text;
        TextView textView = (TextView) C29071b.m86554a(view, i14);
        if (textView != null) {
            i14 = C9867R.id.shop_more_activities_link;
            EGDSLink eGDSLink = (EGDSLink) C29071b.m86554a(view, i14);
            if (eGDSLink != null) {
                return new ItinLxConfirmationCrossSellViewBinding((LxConfirmationCrossSellView) view, textView, eGDSLink);
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static ItinLxConfirmationCrossSellViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static ItinLxConfirmationCrossSellViewBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C9867R.layout.itin_lx_confirmation_cross_sell_view, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public LxConfirmationCrossSellView getRoot() {
        return this.rootView;
    }
}
