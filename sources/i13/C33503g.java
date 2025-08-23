package i13;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.auth.api.identity.BeginSignInRequest;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OneTapSignInRequestBuilder.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\n\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eR\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000fR\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0007\u001a\u00020\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Li13/g;", "Li13/f;", "", "googleClientId", "Lcom/google/android/gms/auth/api/identity/BeginSignInRequest$Builder;", "beginSignRequestBuilder", "Lcom/google/android/gms/auth/api/identity/BeginSignInRequest$PasswordRequestOptions$Builder;", "beginSignInRequestPasswordOptionsBuilder", "Lcom/google/android/gms/auth/api/identity/BeginSignInRequest$GoogleIdTokenRequestOptions$Builder;", "beginSignInRequestGoogleIdTokenRequestOptionsBuilder", "<init>", "(Ljava/lang/String;Lcom/google/android/gms/auth/api/identity/BeginSignInRequest$Builder;Lcom/google/android/gms/auth/api/identity/BeginSignInRequest$PasswordRequestOptions$Builder;Lcom/google/android/gms/auth/api/identity/BeginSignInRequest$GoogleIdTokenRequestOptions$Builder;)V", "Lcom/google/android/gms/auth/api/identity/BeginSignInRequest;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/google/android/gms/auth/api/identity/BeginSignInRequest;", "Ljava/lang/String;", "b", "Lcom/google/android/gms/auth/api/identity/BeginSignInRequest$Builder;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lcom/google/android/gms/auth/api/identity/BeginSignInRequest$PasswordRequestOptions$Builder;", "d", "Lcom/google/android/gms/auth/api/identity/BeginSignInRequest$GoogleIdTokenRequestOptions$Builder;", "social_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: i13.g */
/* loaded from: classes3.dex */
public final class C33503g implements InterfaceC33502f {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final String googleClientId;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final BeginSignInRequest.Builder beginSignRequestBuilder;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final BeginSignInRequest.PasswordRequestOptions.Builder beginSignInRequestPasswordOptionsBuilder;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final BeginSignInRequest.GoogleIdTokenRequestOptions.Builder beginSignInRequestGoogleIdTokenRequestOptionsBuilder;

    public C33503g(@NotNull String googleClientId, @NotNull BeginSignInRequest.Builder beginSignRequestBuilder, @NotNull BeginSignInRequest.PasswordRequestOptions.Builder beginSignInRequestPasswordOptionsBuilder, @NotNull BeginSignInRequest.GoogleIdTokenRequestOptions.Builder beginSignInRequestGoogleIdTokenRequestOptionsBuilder) {
        Intrinsics.checkNotNullParameter(googleClientId, "googleClientId");
        Intrinsics.checkNotNullParameter(beginSignRequestBuilder, "beginSignRequestBuilder");
        Intrinsics.checkNotNullParameter(beginSignInRequestPasswordOptionsBuilder, "beginSignInRequestPasswordOptionsBuilder");
        Intrinsics.checkNotNullParameter(beginSignInRequestGoogleIdTokenRequestOptionsBuilder, "beginSignInRequestGoogleIdTokenRequestOptionsBuilder");
        this.googleClientId = googleClientId;
        this.beginSignRequestBuilder = beginSignRequestBuilder;
        this.beginSignInRequestPasswordOptionsBuilder = beginSignInRequestPasswordOptionsBuilder;
        this.beginSignInRequestGoogleIdTokenRequestOptionsBuilder = beginSignInRequestGoogleIdTokenRequestOptionsBuilder;
    }

    @Override // i13.InterfaceC33502f
    @NotNull
    /* renamed from: a */
    public BeginSignInRequest mo99390a() {
        BeginSignInRequest beginSignInRequestBuild = this.beginSignRequestBuilder.setPasswordRequestOptions(this.beginSignInRequestPasswordOptionsBuilder.setSupported(true).build()).setGoogleIdTokenRequestOptions(this.beginSignInRequestGoogleIdTokenRequestOptionsBuilder.setSupported(true).setServerClientId(this.googleClientId).setFilterByAuthorizedAccounts(true).build()).setAutoSelectEnabled(true).build();
        Intrinsics.checkNotNullExpressionValue(beginSignInRequestBuild, "build(...)");
        return beginSignInRequestBuild;
    }
}
