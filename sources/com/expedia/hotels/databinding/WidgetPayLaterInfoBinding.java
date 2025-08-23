package com.expedia.hotels.databinding;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.hotels.C15181R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import com.p063eg.android.p064ui.components.TextView;
import p264g8.C29071b;
import p264g8.InterfaceC29070a;

/* loaded from: classes5.dex */
public final class WidgetPayLaterInfoBinding implements InterfaceC29070a {

    @NonNull
    public final LinearLayout container;

    @NonNull
    public final LinearLayout depositExceedInfoView;

    @NonNull
    public final TextView depositTermsFirstText;

    @NonNull
    public final LinearLayout depositTermsFirstView;

    @NonNull
    public final TextView depositTermsSecondText;

    @NonNull
    public final LinearLayout depositTermsSecondView;

    @NonNull
    public final LinearLayout earnTextLayout;

    @NonNull
    public final TextView etpEarnText;

    @NonNull
    public final TextView etpPayLaterCancellationTextView;

    @NonNull
    public final TextView etpPayLaterCurrencyText;

    @NonNull
    public final TextView etpPayNowCancellationTextView;

    @NonNull
    public final TextView etpPayNowChargesText;

    @NonNull
    public final TextView etpPayNowCurrencyText;

    @NonNull
    public final TextView etpPaymentOptionsTextView;

    @NonNull
    public final LinearLayout etpPreauthorizationsLegalMessaging;

    @NonNull
    public final TextView noChargesText;

    @NonNull
    public final LinearLayout noCreditCardInfo;

    @NonNull
    public final TextView payLaterOptionTitle;

    @NonNull
    public final LinearLayout payLaterOptions;

    @NonNull
    public final LinearLayout payLaterPaymentInfoView;

    @NonNull
    private final View rootView;

    @NonNull
    public final UDSToolbar toolbar;

    private WidgetPayLaterInfoBinding(@NonNull View view, @NonNull LinearLayout linearLayout, @NonNull LinearLayout linearLayout2, @NonNull TextView textView, @NonNull LinearLayout linearLayout3, @NonNull TextView textView2, @NonNull LinearLayout linearLayout4, @NonNull LinearLayout linearLayout5, @NonNull TextView textView3, @NonNull TextView textView4, @NonNull TextView textView5, @NonNull TextView textView6, @NonNull TextView textView7, @NonNull TextView textView8, @NonNull TextView textView9, @NonNull LinearLayout linearLayout6, @NonNull TextView textView10, @NonNull LinearLayout linearLayout7, @NonNull TextView textView11, @NonNull LinearLayout linearLayout8, @NonNull LinearLayout linearLayout9, @NonNull UDSToolbar uDSToolbar) {
        this.rootView = view;
        this.container = linearLayout;
        this.depositExceedInfoView = linearLayout2;
        this.depositTermsFirstText = textView;
        this.depositTermsFirstView = linearLayout3;
        this.depositTermsSecondText = textView2;
        this.depositTermsSecondView = linearLayout4;
        this.earnTextLayout = linearLayout5;
        this.etpEarnText = textView3;
        this.etpPayLaterCancellationTextView = textView4;
        this.etpPayLaterCurrencyText = textView5;
        this.etpPayNowCancellationTextView = textView6;
        this.etpPayNowChargesText = textView7;
        this.etpPayNowCurrencyText = textView8;
        this.etpPaymentOptionsTextView = textView9;
        this.etpPreauthorizationsLegalMessaging = linearLayout6;
        this.noChargesText = textView10;
        this.noCreditCardInfo = linearLayout7;
        this.payLaterOptionTitle = textView11;
        this.payLaterOptions = linearLayout8;
        this.payLaterPaymentInfoView = linearLayout9;
        this.toolbar = uDSToolbar;
    }

    @NonNull
    public static WidgetPayLaterInfoBinding bind(@NonNull View view) {
        int i14 = C15181R.id.container;
        LinearLayout linearLayout = (LinearLayout) C29071b.m86554a(view, i14);
        if (linearLayout != null) {
            i14 = C15181R.id.deposit_exceed_info_view;
            LinearLayout linearLayout2 = (LinearLayout) C29071b.m86554a(view, i14);
            if (linearLayout2 != null) {
                i14 = C15181R.id.deposit_terms_first_text;
                TextView textView = (TextView) C29071b.m86554a(view, i14);
                if (textView != null) {
                    i14 = C15181R.id.deposit_terms_first_view;
                    LinearLayout linearLayout3 = (LinearLayout) C29071b.m86554a(view, i14);
                    if (linearLayout3 != null) {
                        i14 = C15181R.id.deposit_terms_second_text;
                        TextView textView2 = (TextView) C29071b.m86554a(view, i14);
                        if (textView2 != null) {
                            i14 = C15181R.id.deposit_terms_second_view;
                            LinearLayout linearLayout4 = (LinearLayout) C29071b.m86554a(view, i14);
                            if (linearLayout4 != null) {
                                i14 = C15181R.id.earn_text_layout;
                                LinearLayout linearLayout5 = (LinearLayout) C29071b.m86554a(view, i14);
                                if (linearLayout5 != null) {
                                    i14 = C15181R.id.etp_earn_text;
                                    TextView textView3 = (TextView) C29071b.m86554a(view, i14);
                                    if (textView3 != null) {
                                        i14 = C15181R.id.etp_pay_later_cancellation_text_view;
                                        TextView textView4 = (TextView) C29071b.m86554a(view, i14);
                                        if (textView4 != null) {
                                            i14 = C15181R.id.etp_pay_later_currency_text;
                                            TextView textView5 = (TextView) C29071b.m86554a(view, i14);
                                            if (textView5 != null) {
                                                i14 = C15181R.id.etp_pay_now_cancellation_text_view;
                                                TextView textView6 = (TextView) C29071b.m86554a(view, i14);
                                                if (textView6 != null) {
                                                    i14 = C15181R.id.etp_pay_now_charges_text;
                                                    TextView textView7 = (TextView) C29071b.m86554a(view, i14);
                                                    if (textView7 != null) {
                                                        i14 = C15181R.id.etp_pay_now_currency_text;
                                                        TextView textView8 = (TextView) C29071b.m86554a(view, i14);
                                                        if (textView8 != null) {
                                                            i14 = C15181R.id.etp_payment_options_text_view;
                                                            TextView textView9 = (TextView) C29071b.m86554a(view, i14);
                                                            if (textView9 != null) {
                                                                i14 = C15181R.id.etp_preauthorizations_legal_messaging;
                                                                LinearLayout linearLayout6 = (LinearLayout) C29071b.m86554a(view, i14);
                                                                if (linearLayout6 != null) {
                                                                    i14 = C15181R.id.no_charges_text;
                                                                    TextView textView10 = (TextView) C29071b.m86554a(view, i14);
                                                                    if (textView10 != null) {
                                                                        i14 = C15181R.id.no_credit_card_info;
                                                                        LinearLayout linearLayout7 = (LinearLayout) C29071b.m86554a(view, i14);
                                                                        if (linearLayout7 != null) {
                                                                            i14 = C15181R.id.pay_later_option_title;
                                                                            TextView textView11 = (TextView) C29071b.m86554a(view, i14);
                                                                            if (textView11 != null) {
                                                                                i14 = C15181R.id.pay_later_options;
                                                                                LinearLayout linearLayout8 = (LinearLayout) C29071b.m86554a(view, i14);
                                                                                if (linearLayout8 != null) {
                                                                                    i14 = C15181R.id.pay_later_payment_info_view;
                                                                                    LinearLayout linearLayout9 = (LinearLayout) C29071b.m86554a(view, i14);
                                                                                    if (linearLayout9 != null) {
                                                                                        i14 = C15181R.id.toolbar;
                                                                                        UDSToolbar uDSToolbar = (UDSToolbar) C29071b.m86554a(view, i14);
                                                                                        if (uDSToolbar != null) {
                                                                                            return new WidgetPayLaterInfoBinding(view, linearLayout, linearLayout2, textView, linearLayout3, textView2, linearLayout4, linearLayout5, textView3, textView4, textView5, textView6, textView7, textView8, textView9, linearLayout6, textView10, linearLayout7, textView11, linearLayout8, linearLayout9, uDSToolbar);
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
    public static WidgetPayLaterInfoBinding inflate(@NonNull LayoutInflater layoutInflater, @NonNull ViewGroup viewGroup) {
        if (viewGroup == null) {
            throw new NullPointerException(LocalState.JSON_PROPERTY_PARENT);
        }
        layoutInflater.inflate(C15181R.layout.widget_pay_later_info, viewGroup);
        return bind(viewGroup);
    }

    @Override // p264g8.InterfaceC29070a
    @NonNull
    public View getRoot() {
        return this.rootView;
    }
}
