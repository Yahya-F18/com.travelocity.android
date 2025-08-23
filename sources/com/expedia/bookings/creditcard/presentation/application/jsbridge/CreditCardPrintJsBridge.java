package com.expedia.bookings.creditcard.presentation.application.jsbridge;

import android.webkit.JavascriptInterface;
import com.expedia.bookings.jacoco.NoTestCoverageGenerated;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CreditCardPrintJsBridge.kt */
@NoTestCoverageGenerated
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0001\u0018\u00002\u00020\u0001B\u001b\u0012\u0012\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0004H\u0007R\u001a\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/creditcard/presentation/application/jsbridge/CreditCardPrintJsBridge;", "", "onPrintButtonClick", "Lkotlin/Function1;", "", "", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "showPrintMessageInNative", "data", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CreditCardPrintJsBridge {
    public static final int $stable = 0;

    @NotNull
    private final Function1<String, Unit> onPrintButtonClick;

    /* JADX WARN: Multi-variable type inference failed */
    public CreditCardPrintJsBridge(@NotNull Function1<? super String, Unit> onPrintButtonClick) {
        Intrinsics.checkNotNullParameter(onPrintButtonClick, "onPrintButtonClick");
        this.onPrintButtonClick = onPrintButtonClick;
    }

    @JavascriptInterface
    public final void showPrintMessageInNative(@NotNull String data) {
        Intrinsics.checkNotNullParameter(data, "data");
        this.onPrintButtonClick.invoke(data);
    }
}
