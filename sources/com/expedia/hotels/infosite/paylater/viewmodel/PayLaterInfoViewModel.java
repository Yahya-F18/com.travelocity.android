package com.expedia.hotels.infosite.paylater.viewmodel;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: PayLaterInfoViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\r\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0006H&J\b\u0010\u0007\u001a\u00020\u0006H&J\b\u0010\b\u001a\u00020\u0006H&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\u0003H&J\b\u0010\u000f\u001a\u00020\u0006H&J\b\u0010\u0010\u001a\u00020\u0003H&J\b\u0010\u0011\u001a\u00020\u0003H&J\b\u0010\u0012\u001a\u00020\u0003H&¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/hotels/infosite/paylater/viewmodel/PayLaterInfoViewModel;", "", "getTitle", "", "getPayLaterTitle", "showDepositInfo", "", "showPayLaterInfo", "showNoCreditCardRequired", "getDepositTermsFirstText", "getDepositTermsSecondText", "getPayNowRateText", "getPayNowCurrencyText", "getPayLaterCurrencyText", "getNoChargeText", "showETPPreAuthorizationsLegalMessage", "getPayNowCancellationText", "getPayLaterCancellationText", "getEtpPaymentOptionsTextView", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public interface PayLaterInfoViewModel {
    @NotNull
    String getDepositTermsFirstText();

    @NotNull
    String getDepositTermsSecondText();

    @NotNull
    String getEtpPaymentOptionsTextView();

    @NotNull
    String getNoChargeText();

    @NotNull
    String getPayLaterCancellationText();

    @NotNull
    String getPayLaterCurrencyText();

    @NotNull
    String getPayLaterTitle();

    @NotNull
    String getPayNowCancellationText();

    @NotNull
    String getPayNowCurrencyText();

    @NotNull
    String getPayNowRateText();

    @NotNull
    String getTitle();

    boolean showDepositInfo();

    boolean showETPPreAuthorizationsLegalMessage();

    boolean showNoCreditCardRequired();

    boolean showPayLaterInfo();
}
