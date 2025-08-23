package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.expedia.android.design.component.UDSButton;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.infosite.pricebreakdown.PriceSummaryWrapper;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class EtpPriceOptionViewBinding implements InterfaceC29070a {

    @NonNull
    public final Guideline guidelineCenter;

    @NonNull
    public final TextView perRoomPerNightLabel;

    @NonNull
    public final LinearLayout policyTermsContainer;

    @NonNull
    public final TextView price;

    @NonNull
    public final LinearLayout priceContainer;

    @NonNull
    public final LinearLayout priceMessageContainer;

    @NonNull
    public final PriceSummaryWrapper priceSummary;

    @NonNull
    public final UDSButton primaryButton;

    @NonNull
    public final TextView roomTotalPriceMessage;

    @NonNull
    private final ConstraintLayout rootView;

    @NonNull
    public final UDSButton secondaryButton;

    @NonNull
    public final TextView titlePaymentType;

    private EtpPriceOptionViewBinding(@NonNull ConstraintLayout constraintLayout, @NonNull Guideline guideline, @NonNull TextView textView, @NonNull LinearLayout linearLayout, @NonNull TextView textView2, @NonNull LinearLayout linearLayout2, @NonNull LinearLayout linearLayout3, @NonNull PriceSummaryWrapper priceSummaryWrapper, @NonNull UDSButton uDSButton, @NonNull TextView textView3, @NonNull UDSButton uDSButton2, @NonNull TextView textView4) {
        this.rootView = constraintLayout;
        this.guidelineCenter = guideline;
        this.perRoomPerNightLabel = textView;
        this.policyTermsContainer = linearLayout;
        this.price = textView2;
        this.priceContainer = linearLayout2;
        this.priceMessageContainer = linearLayout3;
        this.priceSummary = priceSummaryWrapper;
        this.primaryButton = uDSButton;
        this.roomTotalPriceMessage = textView3;
        this.secondaryButton = uDSButton2;
        this.titlePaymentType = textView4;
    }

    @NonNull
    public static EtpPriceOptionViewBinding bind(@NonNull View view) {
        int i14 = C15181R.id.guideline_center;
        Guideline guideline = (Guideline) C29071b.m86554a(view, i14);
        if (guideline != null) {
            i14 = C15181R.id.per_room_per_night_label;
            TextView textView = (TextView) C29071b.m86554a(view, i14);
            if (textView != null) {
                i14 = C15181R.id.policy_terms_container;
                LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
                if (linearLayout != null) {
                    i14 = C15181R.id.price;
                    TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                    if (textView2 != null) {
                        i14 = C15181R.id.price_container;
                        LinearLayout linearLayout2 = (LinearLayout) C29071b.m86554a(view, i14);
                        if (linearLayout2 != null) {
                            i14 = C15181R.id.price_message_container;
                            LinearLayout linearLayout3 = (LinearLayout) C29071b.m86554a(view, i14);
                            if (linearLayout3 != null) {
                                i14 = C15181R.id.price_summary;
                                PriceSummaryWrapper priceSummaryWrapper = (PriceSummaryWrapper) C29071b.m86554a(view, i14);
                                if (priceSummaryWrapper != null) {
                                    i14 = C15181R.id.primary_button;
                                    UDSButton uDSButton = (UDSButton) C29071b.m86554a(view, i14);
                                    if (uDSButton != null) {
                                        i14 = C15181R.id.room_total_price_message;
                                        TextView textView3 = (TextView) C29071b.m86554a(view, i14);
                                        if (textView3 != null) {
                                            i14 = C15181R.id.secondary_button;
                                            UDSButton uDSButton2 = (UDSButton) C29071b.m86554a(view, i14);
                                            if (uDSButton2 != null) {
                                                i14 = C15181R.id.title_payment_type;
                                                TextView textView4 = (TextView) C29071b.m86554a(view, i14);
                                                if (textView4 != null) {
                                                    return new EtpPriceOptionViewBinding((ConstraintLayout) view, guideline, textView, linearLayout, textView2, linearLayout2, linearLayout3, priceSummaryWrapper, uDSButton, textView3, uDSButton2, textView4);
                                                }
                                            }
                                        }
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
    public static EtpPriceOptionViewBinding inflate(@NonNull LayoutInflater layoutInflater) {
        return inflate(layoutInflater, null, false);
    }

    @NonNull
    public static EtpPriceOptionViewBinding inflate(@NonNull LayoutInflater layoutInflater, ViewGroup viewGroup, boolean z14) {
        View viewInflate = layoutInflater.inflate(C15181R.layout.etp_price_option_view, viewGroup, false);
        if (z14) {
            viewGroup.addView(viewInflate);
        }
        return bind(viewInflate);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public ConstraintLayout getRoot() {
        return this.rootView;
    }
}
