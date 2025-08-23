package com.facebook.login;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.text.TextUtils;
import android.webkit.CookieSyncManager;
import androidx.fragment.app.FragmentActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.AccessToken;
import com.facebook.C18749v;
import com.facebook.EnumC18606g;
import com.facebook.FacebookException;
import com.facebook.FacebookOperationCanceledException;
import com.facebook.FacebookRequestError;
import com.facebook.FacebookServiceException;
import com.facebook.login.LoginClient;
import com.facebook.login.LoginMethodHandler;
import com.google.android.gms.common.Scopes;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import oi3.C57569k0;
import org.jetbrains.annotations.NotNull;

/* compiled from: WebLoginMethodHandler.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u0000 %2\u00020\u0001:\u0001&B\u0011\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u0011\u0010\n\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J+\u0010\u0018\u001a\u00020\u00172\u0006\u0010\r\u001a\u00020\f2\b\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015H\u0017¢\u0006\u0004\b\u0018\u0010\u0019J\u0011\u0010\u001a\u001a\u0004\u0018\u00010\tH\u0002¢\u0006\u0004\b\u001a\u0010\u000bJ\u0017\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u001b\u001a\u00020\tH\u0002¢\u0006\u0004\b\u001c\u0010\u001dR\u0018\u0010 \u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR\u0014\u0010$\u001a\u00020!8&X¦\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010#¨\u0006'"}, m122960d2 = {"Lcom/facebook/login/WebLoginMethodHandler;", "Lcom/facebook/login/LoginMethodHandler;", "Lcom/facebook/login/LoginClient;", "loginClient", "<init>", "(Lcom/facebook/login/LoginClient;)V", "Landroid/os/Parcel;", "source", "(Landroid/os/Parcel;)V", "", "t", "()Ljava/lang/String;", "Lcom/facebook/login/LoginClient$Request;", ReqResponseLog.KEY_REQUEST, "Landroid/os/Bundle;", "s", "(Lcom/facebook/login/LoginClient$Request;)Landroid/os/Bundle;", "parameters", "r", "(Landroid/os/Bundle;Lcom/facebook/login/LoginClient$Request;)Landroid/os/Bundle;", "values", "Lcom/facebook/FacebookException;", "error", "", "x", "(Lcom/facebook/login/LoginClient$Request;Landroid/os/Bundle;Lcom/facebook/FacebookException;)V", "w", "token", "z", "(Ljava/lang/String;)V", "g", "Ljava/lang/String;", "e2e", "Lcom/facebook/g;", "u", "()Lcom/facebook/g;", "tokenSource", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* loaded from: classes9.dex */
public abstract class WebLoginMethodHandler extends LoginMethodHandler {

    /* renamed from: g, reason: from kotlin metadata */
    public String e2e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebLoginMethodHandler(@NotNull LoginClient loginClient) {
        super(loginClient);
        Intrinsics.checkNotNullParameter(loginClient, "loginClient");
    }

    @NotNull
    /* renamed from: r */
    public Bundle m49184r(@NotNull Bundle parameters, @NotNull LoginClient.Request request) {
        Intrinsics.checkNotNullParameter(parameters, "parameters");
        Intrinsics.checkNotNullParameter(request, "request");
        parameters.putString("redirect_uri", getValidRedirectURI());
        if (request.m49137t()) {
            parameters.putString("app_id", request.getApplicationId());
        } else {
            parameters.putString("client_id", request.getApplicationId());
        }
        parameters.putString("e2e", LoginClient.INSTANCE.m49157a());
        if (request.m49137t()) {
            parameters.putString("response_type", "token,signed_request,graph_domain,granted_scopes");
        } else {
            if (request.m49133p().contains(Scopes.OPEN_ID)) {
                parameters.putString("nonce", request.getNonce());
            }
            parameters.putString("response_type", "id_token,token,signed_request,graph_domain");
        }
        parameters.putString("code_challenge", request.getCodeChallenge());
        EnumC18666a codeChallengeMethod = request.getCodeChallengeMethod();
        parameters.putString("code_challenge_method", codeChallengeMethod == null ? null : codeChallengeMethod.name());
        parameters.putString("return_scopes", InterfaceC20301b.a.f69438p);
        parameters.putString("auth_type", request.getAuthType());
        parameters.putString("login_behavior", request.getLoginBehavior().name());
        parameters.putString("sdk", Intrinsics.m123821p("android-", C18749v.m49410B()));
        if (mo49015t() != null) {
            parameters.putString("sso", mo49015t());
        }
        parameters.putString("cct_prefetching", C18749v.hasCustomTabsPrefetching ? "1" : "0");
        if (request.getIsFamilyLogin()) {
            parameters.putString("fx_app", request.getLoginTargetApp().getTargetApp());
        }
        if (request.getShouldSkipAccountDeduplication()) {
            parameters.putString("skip_dedupe", InterfaceC20301b.a.f69438p);
        }
        if (request.getMessengerPageId() != null) {
            parameters.putString("messenger_page_id", request.getMessengerPageId());
            parameters.putString("reset_messenger_state", request.getResetMessengerState() ? "1" : "0");
        }
        return parameters;
    }

    @NotNull
    /* renamed from: s */
    public Bundle m49185s(@NotNull LoginClient.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Bundle bundle = new Bundle();
        C57569k0 c57569k0 = C57569k0.f228819a;
        if (!C57569k0.m179919Y(request.m49133p())) {
            String strJoin = TextUtils.join(",", request.m49133p());
            bundle.putString("scope", strJoin);
            m49160a("scope", strJoin);
        }
        EnumC18672d defaultAudience = request.getDefaultAudience();
        if (defaultAudience == null) {
            defaultAudience = EnumC18672d.NONE;
        }
        bundle.putString("default_audience", defaultAudience.getNativeProtocolAudience());
        bundle.putString("state", m49161c(request.getAuthId()));
        AccessToken accessTokenM48650e = AccessToken.INSTANCE.m48650e();
        String token = accessTokenM48650e == null ? null : accessTokenM48650e.getToken();
        if (token == null || !Intrinsics.m123810e(token, m49186w())) {
            FragmentActivity fragmentActivityM49102i = m49162d().m49102i();
            if (fragmentActivityM49102i != null) {
                C57569k0.m179934i(fragmentActivityM49102i);
            }
            m49160a("access_token", "0");
        } else {
            bundle.putString("access_token", token);
            m49160a("access_token", "1");
        }
        bundle.putString("cbt", String.valueOf(System.currentTimeMillis()));
        bundle.putString("ies", C18749v.m49446p() ? "1" : "0");
        return bundle;
    }

    /* renamed from: t */
    public String mo49015t() {
        return null;
    }

    @NotNull
    /* renamed from: u */
    public abstract EnumC18606g getTokenSource();

    /* renamed from: w */
    public final String m49186w() {
        Context contextM49102i = m49162d().m49102i();
        if (contextM49102i == null) {
            contextM49102i = C18749v.m49442l();
        }
        return contextM49102i.getSharedPreferences("com.facebook.login.AuthorizationClient.WebViewAuthHandler.TOKEN_STORE_KEY", 0).getString("TOKEN", "");
    }

    /* renamed from: x */
    public void m49187x(@NotNull LoginClient.Request request, Bundle values, FacebookException error) {
        String strValueOf;
        LoginClient.Result resultM49151c;
        Intrinsics.checkNotNullParameter(request, "request");
        LoginClient loginClientM49162d = m49162d();
        this.e2e = null;
        if (values != null) {
            if (values.containsKey("e2e")) {
                this.e2e = values.getString("e2e");
            }
            try {
                LoginMethodHandler.Companion companion = LoginMethodHandler.INSTANCE;
                AccessToken accessTokenM49169b = companion.m49169b(request.m49133p(), values, getTokenSource(), request.getApplicationId());
                resultM49151c = LoginClient.Result.INSTANCE.m49150b(loginClientM49162d.getPendingRequest(), accessTokenM49169b, companion.m49171d(values, request.getNonce()));
                if (loginClientM49162d.m49102i() != null) {
                    try {
                        CookieSyncManager.createInstance(loginClientM49162d.m49102i()).sync();
                    } catch (Exception unused) {
                    }
                    if (accessTokenM49169b != null) {
                        m49188z(accessTokenM49169b.getToken());
                    }
                }
            } catch (FacebookException e14) {
                resultM49151c = LoginClient.Result.Companion.m49148d(LoginClient.Result.INSTANCE, loginClientM49162d.getPendingRequest(), null, e14.getMessage(), null, 8, null);
            }
        } else if (error instanceof FacebookOperationCanceledException) {
            resultM49151c = LoginClient.Result.INSTANCE.m49149a(loginClientM49162d.getPendingRequest(), "User canceled log in.");
        } else {
            this.e2e = null;
            String message = error == null ? null : error.getMessage();
            if (error instanceof FacebookServiceException) {
                FacebookRequestError requestError = ((FacebookServiceException) error).getRequestError();
                strValueOf = String.valueOf(requestError.getErrorCode());
                message = requestError.toString();
            } else {
                strValueOf = null;
            }
            resultM49151c = LoginClient.Result.INSTANCE.m49151c(loginClientM49162d.getPendingRequest(), null, message, strValueOf);
        }
        C57569k0 c57569k0 = C57569k0.f228819a;
        if (!C57569k0.m179918X(this.e2e)) {
            m49164h(this.e2e);
        }
        loginClientM49162d.m49100g(resultM49151c);
    }

    /* renamed from: z */
    public final void m49188z(String token) {
        Context contextM49102i = m49162d().m49102i();
        if (contextM49102i == null) {
            contextM49102i = C18749v.m49442l();
        }
        contextM49102i.getSharedPreferences("com.facebook.login.AuthorizationClient.WebViewAuthHandler.TOKEN_STORE_KEY", 0).edit().putString("TOKEN", token).apply();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebLoginMethodHandler(@NotNull Parcel source) {
        super(source);
        Intrinsics.checkNotNullParameter(source, "source");
    }
}
