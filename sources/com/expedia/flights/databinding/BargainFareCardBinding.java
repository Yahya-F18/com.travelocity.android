package com.expedia.flights.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.constraintlayout.widget.Barrier;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.android.design.component.UDSCardView;
import com.expedia.android.design.component.UDSPriceLockup;
import com.expedia.flights.C14424R;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class BargainFareCardBinding implements InterfaceC29070a {

    @NonNull
    public final UDSCardView bargainCell;

    @NonNull
    public final ConstraintLayout bargainFareContent;

    @NonNull
    public final TextView bargainFareDesc;

    @NonNull
    public final ComposeView bargainFareExpandoContentView;

    @NonNull
    public final TextView bargainFareHeading;

    @NonNull
    public final UDSPriceLockup bargainFarePriceImportant;

    @NonNull
    public final TextView bargainFarePriceStandard;

    @NonNull
    public final ComposeView flightsPriceCompose;

    @NonNull
    public final Barrier priceBarrier;

    @NonNull
    private final UDSCardView rootView;

    private BargainFareCardBinding(@NonNull UDSCardView uDSCardView, @NonNull UDSCardView uDSCardView2, @NonNull ConstraintLayout constraintLayout, @NonNull TextView textView, @NonNull ComposeView composeView, @NonNull TextView textView2, @NonNull UDSPriceLockup uDSPriceLockup, @NonNull TextView textView3, @NonNull ComposeView composeView2, @NonNull Barrier barrier) {
        this.rootView = uDSCardView;
        this.bargainCell = uDSCardView2;
        this.bargainFareContent = constraintLayout;
        this.bargainFareDesc = textView;
        this.bargainFareExpandoContentView = composeView;
        this.bargainFareHeading = textView2;
        this.bargainFarePriceImportant = uDSPriceLockup;
        this.bargainFarePriceStandard = textView3;
        this.flightsPriceCompose = composeView2;
        this.priceBarrier = barrier;
    }

    @NonNull
    public static BargainFareCardBinding bind(@NonNull View view) {
        UDSCardView uDSCardView = (UDSCardView) view;
        int i14 = C14424R.id.bargainFareContent;
        ConstraintLayout constraintLayout = (ConstraintLayout) C29071b.m86554a(view, i14);
        if (constraintLayout != null) {
            i14 = C14424R.id.bargainFareDesc;
            TextView textView = (TextView) C29071b.m86554a(view, i14);
            if (textView != null) {
                i14 = C14424R.id.bargainFareExpandoContentView;
                ComposeView composeView = (ComposeView) C29071b.m86554a(view, i14);
                if (composeView != null) {
                    i14 = C14424R.id.bargainFareHeading;
                    TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                    if (textView2 != null) {
                        i14 = C14424R.id.bargainFarePriceImportant;
                        UDSPriceLockup uDSPriceLockup = (UDSPriceLockup) C29071b.m86554a(view, i14);
                        if (uDSPriceLockup != null) {
                            i14 = C14424R.id.bargainFarePriceStandard;
                            TextView textView3 = (TextView) C29071b.m86554a(view, i14);
                            if (textView3 != null) {
                                i14 = C14424R.id.flights_price_compose;
                                ComposeView composeView2 = (ComposeView) C29071b.m86554a(view, i14);
                                if (composeView2 != null) {
                                    i14 = C14424R.id.priceBarrier;
                                    Barrier barrier = (Barrier) C29071b.m86554a(view, i14);
                                    if (barrier != null) {
                                        return new BargainFareCardBinding(uDSCardView, uDSCardView, constraintLayout, textView, composeView, textView2, uDSPriceLockup, textView3, composeView2, barrier);
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        throw new NullPointerException("Missing required view with ID: ".concat(view.getResources().getResourceName(i14)));
    }

    @NonNull
    public static BargainFareCardBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static BargainFareCardBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C14424R.layout.bargain_fare_card, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public UDSCardView getRoot() {
        return this.rootView;
    }
}
