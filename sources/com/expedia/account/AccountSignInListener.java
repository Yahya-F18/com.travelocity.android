package com.expedia.account;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: AccountSignInListener.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0003\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\b\u0010\u0006\u001a\u00020\u0003H&J\u0010\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00032\u0006\u0010\u000b\u001a\u00020\tH&¨\u0006\f"}, m122960d2 = {"Lcom/expedia/account/AccountSignInListener;", "", "onSignInSuccessful", "", "onFacebookSignInSuccess", "onSignInCancelled", "onForgotPassword", "onRecaptchaError", "e", "", "onGenericSignInError", "exception", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface AccountSignInListener {
    void onFacebookSignInSuccess();

    void onForgotPassword();

    void onGenericSignInError(@NotNull Throwable exception);

    void onRecaptchaError(@NotNull Throwable e14);

    void onSignInCancelled();

    void onSignInSuccessful();
}
