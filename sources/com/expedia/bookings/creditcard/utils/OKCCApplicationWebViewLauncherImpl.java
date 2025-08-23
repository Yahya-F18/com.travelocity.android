package com.expedia.bookings.creditcard.utils;

import android.content.Context;
import android.content.Intent;
import com.expedia.bookings.creditcard.presentation.application.webview.CreditCardApplicationWebViewActivity;
import com.expedia.creditcard.application.presentation.CreditCardApplicationActivity;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.la0;
import md0.pa0;
import org.jetbrains.annotations.NotNull;
import yk0.InterfaceC85671k;

/* compiled from: OKCCApplicationWebViewLauncherImpl.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\u0010\t\u001a\u0004\u0018\u00010\b2\u0006\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/creditcard/utils/OKCCApplicationWebViewLauncherImpl;", "Lyk0/k;", "<init>", "()V", "Landroid/content/Context;", "context", "", "url", "Lmd0/pa0;", CreditCardApplicationActivity.CREDIT_CARD_TYPE, "Lmd0/la0;", CreditCardApplicationActivity.SOURCE_PAGE, "Landroid/content/Intent;", "getOKCCApplicationWebViewIntent", "(Landroid/content/Context;Ljava/lang/String;Lmd0/pa0;Lmd0/la0;)Landroid/content/Intent;", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class OKCCApplicationWebViewLauncherImpl implements InterfaceC85671k {
    public static final int $stable = 0;

    @Override // yk0.InterfaceC85671k
    @NotNull
    public Intent getOKCCApplicationWebViewIntent(@NotNull Context context, @NotNull String url, pa0 creditCardType, @NotNull la0 sourcePage) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(url, "url");
        Intrinsics.checkNotNullParameter(sourcePage, "sourcePage");
        Intent intent = new CreditCardApplicationWebViewActivity.IntentBuilder(context, url, sourcePage, creditCardType).getIntent();
        Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
        return intent;
    }
}
