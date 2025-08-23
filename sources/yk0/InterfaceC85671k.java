package yk0;

import android.content.Context;
import android.content.Intent;
import com.expedia.creditcard.application.presentation.CreditCardApplicationActivity;
import kotlin.Metadata;
import md0.la0;
import md0.pa0;
import org.jetbrains.annotations.NotNull;

/* compiled from: OKCCApplicationWebViewLauncher.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J3\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0006\u0010\t\u001a\u00020\bH&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lyk0/k;", "", "Landroid/content/Context;", "context", "", "url", "Lmd0/pa0;", CreditCardApplicationActivity.CREDIT_CARD_TYPE, "Lmd0/la0;", CreditCardApplicationActivity.SOURCE_PAGE, "Landroid/content/Intent;", "getOKCCApplicationWebViewIntent", "(Landroid/content/Context;Ljava/lang/String;Lmd0/pa0;Lmd0/la0;)Landroid/content/Intent;", "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: yk0.k */
/* loaded from: classes17.dex */
public interface InterfaceC85671k {
    @NotNull
    Intent getOKCCApplicationWebViewIntent(@NotNull Context context, @NotNull String url, pa0 creditCardType, @NotNull la0 sourcePage);
}
