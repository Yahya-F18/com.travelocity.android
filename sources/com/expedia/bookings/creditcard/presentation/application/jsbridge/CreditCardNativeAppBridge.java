package com.expedia.bookings.creditcard.presentation.application.jsbridge;

import android.webkit.JavascriptInterface;
import com.expedia.bookings.jacoco.NoTestCoverageGenerated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CreditCardNativeAppBridge.kt */
@NoTestCoverageGenerated
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0001\u0018\u00002\u00020\u0001B\u008c\u0001\u0012`\u0010\u0002\u001a\\\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0003\u0012!\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000b0\r¢\u0006\u0004\b\u000f\u0010\u0010J(\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\u00042\u0006\u0010\t\u001a\u00020\u0004H\u0007J\u0010\u0010\u0012\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u0004H\u0007Rh\u0010\u0002\u001a\\\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u0007\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\b\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\t\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\n\u0012\u0004\u0012\u00020\u000b0\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R)\u0010\f\u001a\u001d\u0012\u0013\u0012\u00110\u0004¢\u0006\f\b\u0005\u0012\b\b\u0006\u0012\u0004\b\b(\u000e\u0012\u0004\u0012\u00020\u000b0\rX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/creditcard/presentation/application/jsbridge/CreditCardNativeAppBridge;", "", "fetchCreditCardDataFromWeb", "Lkotlin/Function4;", "", "Lkotlin/ParameterName;", "name", "firstName", "lastName", "last4CardNumber", "cardNickName", "", "onPublishSignal", "Lkotlin/Function1;", "topic", "<init>", "(Lkotlin/jvm/functions/Function4;Lkotlin/jvm/functions/Function1;)V", "initDigitalWallet", "publishSignal", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CreditCardNativeAppBridge {
    public static final int $stable = 0;

    @NotNull
    private final Function4<String, String, String, String, Unit> fetchCreditCardDataFromWeb;

    @NotNull
    private final Function1<String, Unit> onPublishSignal;

    /* JADX WARN: Multi-variable type inference failed */
    public CreditCardNativeAppBridge(@NotNull Function4<? super String, ? super String, ? super String, ? super String, Unit> fetchCreditCardDataFromWeb, @NotNull Function1<? super String, Unit> onPublishSignal) {
        Intrinsics.checkNotNullParameter(fetchCreditCardDataFromWeb, "fetchCreditCardDataFromWeb");
        Intrinsics.checkNotNullParameter(onPublishSignal, "onPublishSignal");
        this.fetchCreditCardDataFromWeb = fetchCreditCardDataFromWeb;
        this.onPublishSignal = onPublishSignal;
    }

    @JavascriptInterface
    public final void initDigitalWallet(@NotNull String firstName, @NotNull String lastName, @NotNull String cardNickName, @NotNull String last4CardNumber) {
        Intrinsics.checkNotNullParameter(firstName, "firstName");
        Intrinsics.checkNotNullParameter(lastName, "lastName");
        Intrinsics.checkNotNullParameter(cardNickName, "cardNickName");
        Intrinsics.checkNotNullParameter(last4CardNumber, "last4CardNumber");
        this.fetchCreditCardDataFromWeb.invoke(firstName, lastName, last4CardNumber, cardNickName);
    }

    @JavascriptInterface
    public final void publishSignal(@NotNull String topic) {
        Intrinsics.checkNotNullParameter(topic, "topic");
        this.onPublishSignal.invoke(topic);
    }
}
