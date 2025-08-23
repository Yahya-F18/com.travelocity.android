package com.expedia.account.signin;

import android.content.Intent;
import com.expedia.bookings.utils.intent.IntentFactory;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: MFAActivityIntentMaker.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J \u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&¨\u0006\n"}, m122960d2 = {"Lcom/expedia/account/signin/MFAActivityIntentMaker;", "", "createIntent", "Landroid/content/Intent;", "intentFactory", "Lcom/expedia/bookings/utils/intent/IntentFactory;", "mfaState", "Lcom/expedia/account/signin/MFAState;", "data", "", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface MFAActivityIntentMaker {
    @NotNull
    Intent createIntent(@NotNull IntentFactory intentFactory, @NotNull MFAState mfaState, @NotNull String data);
}
