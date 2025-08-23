package com.expedia.account.recaptcha;

/* loaded from: classes3.dex */
public interface RecaptchaHandler {
    void onRecaptchaFailure(RecaptchaError recaptchaError);

    void onRecaptchaSuccess(String str);
}
