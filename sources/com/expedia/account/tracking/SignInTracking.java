package com.expedia.account.tracking;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: SignInTracking.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0012\n\u0002\u0010\u000e\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\b\u0010\u0007\u001a\u00020\u0003H&J\b\u0010\b\u001a\u00020\u0003H&J\b\u0010\t\u001a\u00020\u0003H&J\b\u0010\n\u001a\u00020\u0003H&J\b\u0010\u000b\u001a\u00020\u0003H&J\b\u0010\f\u001a\u00020\u0003H&J\b\u0010\r\u001a\u00020\u0003H&J\b\u0010\u000e\u001a\u00020\u0003H&J\b\u0010\u000f\u001a\u00020\u0003H&J\b\u0010\u0010\u001a\u00020\u0003H&J\b\u0010\u0011\u001a\u00020\u0003H&J\b\u0010\u0012\u001a\u00020\u0003H&J\b\u0010\u0013\u001a\u00020\u0003H&J\u0010\u0010\u0014\u001a\u00020\u00032\u0006\u0010\u0015\u001a\u00020\u0016H&¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/account/tracking/SignInTracking;", "", "verifyLoad", "", "verifyCancelled", "resendTapped", "resendSuccess", "resendFailed", "verifyTapped", "verifySuccess", "verifyFailedInvalid", "verifyFailedLimit", "escalateLoad", "escalateCancelled", "escalateTapped", "escalateSuccess", "escalateFailed", "signInTapped", "signInSuccess", "signInFailed", "generic", "name", "", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface SignInTracking {
    void escalateCancelled();

    void escalateFailed();

    void escalateLoad();

    void escalateSuccess();

    void escalateTapped();

    void generic(@NotNull String name);

    void resendFailed();

    void resendSuccess();

    void resendTapped();

    void signInFailed();

    void signInSuccess();

    void signInTapped();

    void verifyCancelled();

    void verifyFailedInvalid();

    void verifyFailedLimit();

    void verifyLoad();

    void verifySuccess();

    void verifyTapped();
}
