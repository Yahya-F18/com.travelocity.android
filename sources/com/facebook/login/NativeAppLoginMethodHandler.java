package com.facebook.login;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcel;
import androidx.fragment.app.Fragment;
import com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.cars.utils.ReqResponseLog;
import com.facebook.C18749v;
import com.facebook.EnumC18606g;
import com.facebook.FacebookException;
import com.facebook.FacebookRequestError;
import com.facebook.FacebookServiceException;
import com.facebook.login.LoginClient;
import com.facebook.login.LoginMethodHandler;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import oi3.C57561g0;
import oi3.C57569k0;
import org.jetbrains.annotations.NotNull;
import p224f.AbstractC26144b;

/* compiled from: NativeAppLoginMethodHandler.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\b'\u0018\u00002\u00020\u0001B\u0011\b\u0010\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ)\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\u000b\u001a\u00020\t2\b\u0010\r\u001a\u0004\u0018\u00010\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J7\u0010\u0018\u001a\u00020\u00172\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\b\u0010\u0014\u001a\u0004\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u00132\b\u0010\u0016\u001a\u0004\u0018\u00010\u0013H\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001c\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001aH\u0014¢\u0006\u0004\b\u001c\u0010\u001dJ!\u0010\u001e\u001a\u00020\u00172\b\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\r\u001a\u00020\fH\u0014¢\u0006\u0004\b\u001e\u0010\u001fJ\u001b\u0010 \u001a\u0004\u0018\u00010\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0014¢\u0006\u0004\b \u0010!J\u001b\u0010\"\u001a\u0004\u0018\u00010\u00132\b\u0010\u001b\u001a\u0004\u0018\u00010\u001aH\u0014¢\u0006\u0004\b\"\u0010!J!\u0010$\u001a\u00020\u000e2\b\u0010#\u001a\u0004\u0018\u00010\f2\u0006\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b$\u0010%J\u001f\u0010&\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u001aH\u0002¢\u0006\u0004\b&\u0010\u001dJ\u0019\u0010)\u001a\u00020\u00172\b\u0010(\u001a\u0004\u0018\u00010'H\u0002¢\u0006\u0004\b)\u0010*J\u0017\u0010+\u001a\u00020\u000e2\u0006\u0010#\u001a\u00020\fH\u0002¢\u0006\u0004\b+\u0010,R\u001a\u00102\u001a\u00020-8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101¨\u00063"}, m122960d2 = {"Lcom/facebook/login/NativeAppLoginMethodHandler;", "Lcom/facebook/login/LoginMethodHandler;", "Lcom/facebook/login/LoginClient;", "loginClient", "<init>", "(Lcom/facebook/login/LoginClient;)V", "Landroid/os/Parcel;", "source", "(Landroid/os/Parcel;)V", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "", "j", "(IILandroid/content/Intent;)Z", "Lcom/facebook/login/LoginClient$Request;", ReqResponseLog.KEY_REQUEST, "", "error", "errorMessage", "errorCode", "", "z", "(Lcom/facebook/login/LoginClient$Request;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "Landroid/os/Bundle;", "extras", "B", "(Lcom/facebook/login/LoginClient$Request;Landroid/os/Bundle;)V", "x", "(Lcom/facebook/login/LoginClient$Request;Landroid/content/Intent;)V", "t", "(Landroid/os/Bundle;)Ljava/lang/String;", "u", CancelUrlParams.intent, "F", "(Landroid/content/Intent;I)Z", "D", "Lcom/facebook/login/LoginClient$Result;", "outcome", "s", "(Lcom/facebook/login/LoginClient$Result;)V", "C", "(Landroid/content/Intent;)Z", "Lcom/facebook/g;", "g", "Lcom/facebook/g;", "w", "()Lcom/facebook/g;", "tokenSource", "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* loaded from: classes9.dex */
public abstract class NativeAppLoginMethodHandler extends LoginMethodHandler {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final EnumC18606g tokenSource;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeAppLoginMethodHandler(@NotNull LoginClient loginClient) {
        super(loginClient);
        Intrinsics.checkNotNullParameter(loginClient, "loginClient");
        this.tokenSource = EnumC18606g.FACEBOOK_APPLICATION_WEB;
    }

    /* renamed from: E */
    public static final void m49173E(NativeAppLoginMethodHandler this$0, LoginClient.Request request, Bundle extras) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(request, "$request");
        Intrinsics.checkNotNullParameter(extras, "$extras");
        try {
            this$0.m49175B(request, this$0.m49166k(request, extras));
        } catch (FacebookServiceException e14) {
            FacebookRequestError requestError = e14.getRequestError();
            this$0.m49183z(request, requestError.getErrorType(), requestError.m48692c(), String.valueOf(requestError.getErrorCode()));
        } catch (FacebookException e15) {
            this$0.m49183z(request, null, e15.getMessage(), null);
        }
    }

    /* renamed from: B */
    public void m49175B(@NotNull LoginClient.Request request, @NotNull Bundle extras) throws NumberFormatException {
        Intrinsics.checkNotNullParameter(request, "request");
        Intrinsics.checkNotNullParameter(extras, "extras");
        try {
            LoginMethodHandler.Companion companion = LoginMethodHandler.INSTANCE;
            m49179s(LoginClient.Result.INSTANCE.m49150b(request, companion.m49169b(request.m49133p(), extras, getTokenSource(), request.getApplicationId()), companion.m49171d(extras, request.getNonce())));
        } catch (FacebookException e14) {
            m49179s(LoginClient.Result.Companion.m49148d(LoginClient.Result.INSTANCE, request, null, e14.getMessage(), null, 8, null));
        }
    }

    /* renamed from: C */
    public final boolean m49176C(Intent intent) {
        Intrinsics.checkNotNullExpressionValue(C18749v.m49442l().getPackageManager().queryIntentActivities(intent, 65536), "FacebookSdk.getApplicationContext()\n            .packageManager\n            .queryIntentActivities(intent, PackageManager.MATCH_DEFAULT_ONLY)");
        return !r1.isEmpty();
    }

    /* renamed from: D */
    public final void m49177D(final LoginClient.Request request, final Bundle extras) throws NumberFormatException {
        if (extras.containsKey(UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE)) {
            C57569k0 c57569k0 = C57569k0.f228819a;
            if (!C57569k0.m179918X(extras.getString(UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE))) {
                C18749v.m49450t().execute(new Runnable() { // from class: com.facebook.login.a0
                    @Override // java.lang.Runnable
                    public final void run() throws NumberFormatException {
                        NativeAppLoginMethodHandler.m49173E(this.f60778d, request, extras);
                    }
                });
                return;
            }
        }
        m49175B(request, extras);
    }

    /* renamed from: F */
    public boolean m49178F(Intent intent, int requestCode) {
        AbstractC26144b<Intent> abstractC26144bM49240h;
        if (intent == null || !m49176C(intent)) {
            return false;
        }
        Fragment fragment = m49162d().getFragment();
        Unit unit = null;
        C18687s c18687s = fragment instanceof C18687s ? (C18687s) fragment : null;
        if (c18687s != null && (abstractC26144bM49240h = c18687s.m49240h()) != null) {
            abstractC26144bM49240h.m77483a(intent);
            unit = Unit.f159932a;
        }
        return unit != null;
    }

    @Override // com.facebook.login.LoginMethodHandler
    /* renamed from: j */
    public boolean mo49012j(int requestCode, int resultCode, Intent data) throws NumberFormatException {
        LoginClient.Request pendingRequest = m49162d().getPendingRequest();
        if (data == null) {
            m49179s(LoginClient.Result.INSTANCE.m49149a(pendingRequest, "Operation canceled"));
        } else if (resultCode == 0) {
            m49182x(pendingRequest, data);
        } else if (resultCode != -1) {
            m49179s(LoginClient.Result.Companion.m49148d(LoginClient.Result.INSTANCE, pendingRequest, "Unexpected resultCode from authorization.", null, null, 8, null));
        } else {
            Bundle extras = data.getExtras();
            if (extras == null) {
                m49179s(LoginClient.Result.Companion.m49148d(LoginClient.Result.INSTANCE, pendingRequest, "Unexpected null from returned authorization data.", null, null, 8, null));
                return true;
            }
            String strM49180t = m49180t(extras);
            Object obj = extras.get("error_code");
            String string = obj == null ? null : obj.toString();
            String strM49181u = m49181u(extras);
            String string2 = extras.getString("e2e");
            if (!C57569k0.m179918X(string2)) {
                m49164h(string2);
            }
            if (strM49180t == null && string == null && strM49181u == null && pendingRequest != null) {
                m49177D(pendingRequest, extras);
            } else {
                m49183z(pendingRequest, strM49180t, strM49181u, string);
            }
        }
        return true;
    }

    /* renamed from: s */
    public final void m49179s(LoginClient.Result outcome) {
        if (outcome != null) {
            m49162d().m49100g(outcome);
        } else {
            m49162d().m49092F();
        }
    }

    /* renamed from: t */
    public String m49180t(Bundle extras) {
        String string = extras == null ? null : extras.getString("error");
        if (string != null) {
            return string;
        }
        if (extras == null) {
            return null;
        }
        return extras.getString("error_type");
    }

    /* renamed from: u */
    public String m49181u(Bundle extras) {
        String string = extras == null ? null : extras.getString("error_message");
        if (string != null) {
            return string;
        }
        if (extras == null) {
            return null;
        }
        return extras.getString("error_description");
    }

    @NotNull
    /* renamed from: w, reason: from getter */
    public EnumC18606g getTokenSource() {
        return this.tokenSource;
    }

    /* renamed from: x */
    public void m49182x(LoginClient.Request request, @NotNull Intent data) {
        Object obj;
        Intrinsics.checkNotNullParameter(data, "data");
        Bundle extras = data.getExtras();
        String strM49180t = m49180t(extras);
        String string = null;
        if (extras != null && (obj = extras.get("error_code")) != null) {
            string = obj.toString();
        }
        if (Intrinsics.m123810e(C57561g0.m179868c(), string)) {
            m49179s(LoginClient.Result.INSTANCE.m49151c(request, strM49180t, m49181u(extras), string));
        } else {
            m49179s(LoginClient.Result.INSTANCE.m49149a(request, strM49180t));
        }
    }

    /* renamed from: z */
    public void m49183z(LoginClient.Request request, String error, String errorMessage, String errorCode) {
        if (error != null && Intrinsics.m123810e(error, "logged_out")) {
            CustomTabLoginMethodHandler.f60661o = true;
            m49179s(null);
        } else if (CollectionsKt.m123339k0(C57561g0.m179869d(), error)) {
            m49179s(null);
        } else if (CollectionsKt.m123339k0(C57561g0.m179870e(), error)) {
            m49179s(LoginClient.Result.INSTANCE.m49149a(request, null));
        } else {
            m49179s(LoginClient.Result.INSTANCE.m49151c(request, error, errorMessage, errorCode));
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NativeAppLoginMethodHandler(@NotNull Parcel source) {
        super(source);
        Intrinsics.checkNotNullParameter(source, "source");
        this.tokenSource = EnumC18606g.FACEBOOK_APPLICATION_WEB;
    }
}
