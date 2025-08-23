package com.expedia.account.onetap;

import com.google.android.gms.auth.api.identity.BeginSignInRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OneTapSignInRequestBuilderImpl.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t¢\u0006\u0004\b\n\u0010\u000bJ\b\u0010\f\u001a\u00020\rH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/account/onetap/OneTapSignInRequestBuilderImpl;", "Lcom/expedia/account/onetap/OneTapSignInRequestBuilder;", "googleClientId", "", "beginSignRequestBuilder", "Lcom/google/android/gms/auth/api/identity/BeginSignInRequest$Builder;", "beginSignInRequestPasswordOptionsBuilder", "Lcom/google/android/gms/auth/api/identity/BeginSignInRequest$PasswordRequestOptions$Builder;", "beginSignInRequestGoogleIdTokenRequestOptionsBuilder", "Lcom/google/android/gms/auth/api/identity/BeginSignInRequest$GoogleIdTokenRequestOptions$Builder;", "<init>", "(Ljava/lang/String;Lcom/google/android/gms/auth/api/identity/BeginSignInRequest$Builder;Lcom/google/android/gms/auth/api/identity/BeginSignInRequest$PasswordRequestOptions$Builder;Lcom/google/android/gms/auth/api/identity/BeginSignInRequest$GoogleIdTokenRequestOptions$Builder;)V", "build", "Lcom/google/android/gms/auth/api/identity/BeginSignInRequest;", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class OneTapSignInRequestBuilderImpl implements OneTapSignInRequestBuilder {
    public static final int $stable = 8;

    @NotNull
    private final BeginSignInRequest.GoogleIdTokenRequestOptions.Builder beginSignInRequestGoogleIdTokenRequestOptionsBuilder;

    @NotNull
    private final BeginSignInRequest.PasswordRequestOptions.Builder beginSignInRequestPasswordOptionsBuilder;

    @NotNull
    private final BeginSignInRequest.Builder beginSignRequestBuilder;

    @NotNull
    private final String googleClientId;

    public OneTapSignInRequestBuilderImpl(@NotNull String googleClientId, @NotNull BeginSignInRequest.Builder beginSignRequestBuilder, @NotNull BeginSignInRequest.PasswordRequestOptions.Builder beginSignInRequestPasswordOptionsBuilder, @NotNull BeginSignInRequest.GoogleIdTokenRequestOptions.Builder beginSignInRequestGoogleIdTokenRequestOptionsBuilder) {
        Intrinsics.checkNotNullParameter(googleClientId, "googleClientId");
        Intrinsics.checkNotNullParameter(beginSignRequestBuilder, "beginSignRequestBuilder");
        Intrinsics.checkNotNullParameter(beginSignInRequestPasswordOptionsBuilder, "beginSignInRequestPasswordOptionsBuilder");
        Intrinsics.checkNotNullParameter(beginSignInRequestGoogleIdTokenRequestOptionsBuilder, "beginSignInRequestGoogleIdTokenRequestOptionsBuilder");
        this.googleClientId = googleClientId;
        this.beginSignRequestBuilder = beginSignRequestBuilder;
        this.beginSignInRequestPasswordOptionsBuilder = beginSignInRequestPasswordOptionsBuilder;
        this.beginSignInRequestGoogleIdTokenRequestOptionsBuilder = beginSignInRequestGoogleIdTokenRequestOptionsBuilder;
    }

    @Override // com.expedia.account.onetap.OneTapSignInRequestBuilder
    @NotNull
    public BeginSignInRequest build() {
        BeginSignInRequest beginSignInRequestBuild = this.beginSignRequestBuilder.setPasswordRequestOptions(this.beginSignInRequestPasswordOptionsBuilder.setSupported(true).build()).setGoogleIdTokenRequestOptions(this.beginSignInRequestGoogleIdTokenRequestOptionsBuilder.setSupported(true).setServerClientId(this.googleClientId).setFilterByAuthorizedAccounts(true).build()).setAutoSelectEnabled(true).build();
        Intrinsics.checkNotNullExpressionValue(beginSignInRequestBuild, "build(...)");
        return beginSignInRequestBuild;
    }
}
