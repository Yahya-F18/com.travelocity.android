package com.facebook.login;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.FragmentActivity;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.EnumC18606g;
import com.facebook.FacebookException;
import com.facebook.internal.WebDialog;
import com.facebook.login.LoginClient;
import com.salesforce.marketingcloud.storage.InterfaceC20301b;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import oi3.C57562h;
import oi3.C57569k0;
import org.jetbrains.annotations.NotNull;

/* compiled from: WebViewLoginMethodHandler.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\t\b\u0017\u0018\u0000 82\u00020\u0001:\u00029:B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0016\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u0017\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0012\u0010\u0013J)\u0010\u0018\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u00142\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001a\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\f2\u0006\u0010\u001c\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0011H\u0016¢\u0006\u0004\b\u001e\u0010\u001fR$\u0010&\u001a\u0004\u0018\u00010 8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\n\u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R$\u0010.\u001a\u0004\u0018\u00010'8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+\"\u0004\b,\u0010-R\u001a\u00101\u001a\u00020'8\u0016X\u0096D¢\u0006\f\n\u0004\b/\u0010)\u001a\u0004\b0\u0010+R\u001a\u00107\u001a\u0002028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106¨\u0006;"}, m122960d2 = {"Lcom/facebook/login/WebViewLoginMethodHandler;", "Lcom/facebook/login/WebLoginMethodHandler;", "Lcom/facebook/login/LoginClient;", "loginClient", "<init>", "(Lcom/facebook/login/LoginClient;)V", "Landroid/os/Parcel;", "source", "(Landroid/os/Parcel;)V", "", "i", "()Z", "", "b", "()V", "Lcom/facebook/login/LoginClient$Request;", ReqResponseLog.KEY_REQUEST, "", "q", "(Lcom/facebook/login/LoginClient$Request;)I", "Landroid/os/Bundle;", "values", "Lcom/facebook/FacebookException;", "error", "B", "(Lcom/facebook/login/LoginClient$Request;Landroid/os/Bundle;Lcom/facebook/FacebookException;)V", "describeContents", "()I", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "Lcom/facebook/internal/WebDialog;", "Lcom/facebook/internal/WebDialog;", "getLoginDialog", "()Lcom/facebook/internal/WebDialog;", "setLoginDialog", "(Lcom/facebook/internal/WebDialog;)V", "loginDialog", "", "j", "Ljava/lang/String;", "getE2e", "()Ljava/lang/String;", "setE2e", "(Ljava/lang/String;)V", "e2e", "k", PhoneLaunchActivity.TAG, "nameForLogging", "Lcom/facebook/g;", "l", "Lcom/facebook/g;", "u", "()Lcom/facebook/g;", "tokenSource", "m", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* loaded from: classes9.dex */
public class WebViewLoginMethodHandler extends WebLoginMethodHandler {

    /* renamed from: i, reason: from kotlin metadata */
    public WebDialog loginDialog;

    /* renamed from: j, reason: from kotlin metadata */
    public String e2e;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public final String nameForLogging;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final EnumC18606g tokenSource;

    @JvmField
    @NotNull
    public static final Parcelable.Creator<WebViewLoginMethodHandler> CREATOR = new C18663b();

    /* compiled from: WebViewLoginMethodHandler.kt */
    @Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0010\b\u0086\u0004\u0018\u00002\u00020\u0001B!\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0019\u0010\f\u001a\u00060\u0000R\u00020\u000b2\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\f\u0010\rJ\u0019\u0010\u0010\u001a\u00060\u0000R\u00020\u000b2\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0019\u0010\u0013\u001a\u00060\u0000R\u00020\u000b2\u0006\u0010\u0012\u001a\u00020\u0004¢\u0006\u0004\b\u0013\u0010\rJ\u0019\u0010\u0016\u001a\u00060\u0000R\u00020\u000b2\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\u0019\u0010\u001a\u001a\u00060\u0000R\u00020\u000b2\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0019\u0010\u001d\u001a\u00060\u0000R\u00020\u000b2\u0006\u0010\u001c\u001a\u00020\u000e¢\u0006\u0004\b\u001d\u0010\u0011J\u0019\u0010\u001f\u001a\u00060\u0000R\u00020\u000b2\u0006\u0010\u001e\u001a\u00020\u000e¢\u0006\u0004\b\u001f\u0010\u0011J\u000f\u0010!\u001a\u00020 H\u0016¢\u0006\u0004\b!\u0010\"R\u0016\u0010%\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b#\u0010$R\u0016\u0010\u0015\u001a\u00020\u00148\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u0010'R\u0016\u0010\u0019\u001a\u00020\u00188\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b(\u0010)R\u0016\u0010\u001c\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010*R\u0016\u0010,\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010*R\"\u0010\n\u001a\u00020\u00048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\f\u0010$\u001a\u0004\b(\u0010-\"\u0004\b.\u0010/R\"\u0010\u0012\u001a\u00020\u00048\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b.\u0010$\u001a\u0004\b&\u0010-\"\u0004\b+\u0010/¨\u00060"}, m122960d2 = {"Lcom/facebook/login/WebViewLoginMethodHandler$a;", "Lcom/facebook/internal/WebDialog$a;", "Landroid/content/Context;", "context", "", "applicationId", "Landroid/os/Bundle;", "parameters", "<init>", "(Lcom/facebook/login/WebViewLoginMethodHandler;Landroid/content/Context;Ljava/lang/String;Landroid/os/Bundle;)V", "e2e", "Lcom/facebook/login/WebViewLoginMethodHandler;", "m", "(Ljava/lang/String;)Lcom/facebook/login/WebViewLoginMethodHandler$a;", "", "isChromeOS", "p", "(Z)Lcom/facebook/login/WebViewLoginMethodHandler$a;", "authType", "k", "Lcom/facebook/login/n;", "loginBehavior", "q", "(Lcom/facebook/login/n;)Lcom/facebook/login/WebViewLoginMethodHandler$a;", "Lcom/facebook/login/z;", "targetApp", "r", "(Lcom/facebook/login/z;)Lcom/facebook/login/WebViewLoginMethodHandler$a;", "isFamilyLogin", "o", "shouldSkip", "s", "Lcom/facebook/internal/WebDialog;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/facebook/internal/WebDialog;", "h", "Ljava/lang/String;", "redirect_uri", "i", "Lcom/facebook/login/n;", "j", "Lcom/facebook/login/z;", "Z", "l", "shouldSkipDedupe", "()Ljava/lang/String;", "n", "(Ljava/lang/String;)V", "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.login.WebViewLoginMethodHandler$a */
    public final class C18662a extends WebDialog.C18621a {

        /* renamed from: h, reason: from kotlin metadata */
        @NotNull
        public String redirect_uri;

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public EnumC18683n loginBehavior;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public EnumC18694z targetApp;

        /* renamed from: k, reason: from kotlin metadata */
        public boolean isFamilyLogin;

        /* renamed from: l, reason: from kotlin metadata */
        public boolean shouldSkipDedupe;

        /* renamed from: m, reason: from kotlin metadata */
        public String e2e;

        /* renamed from: n, reason: from kotlin metadata */
        public String authType;

        /* renamed from: o */
        public final /* synthetic */ WebViewLoginMethodHandler f60772o;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C18662a(@NotNull WebViewLoginMethodHandler this$0, @NotNull Context context, @NotNull String applicationId, Bundle parameters) {
            super(context, applicationId, "oauth", parameters);
            Intrinsics.checkNotNullParameter(this$0, "this$0");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(applicationId, "applicationId");
            Intrinsics.checkNotNullParameter(parameters, "parameters");
            this.f60772o = this$0;
            this.redirect_uri = "fbconnect://success";
            this.loginBehavior = EnumC18683n.NATIVE_WITH_FALLBACK;
            this.targetApp = EnumC18694z.FACEBOOK;
        }

        @Override // com.facebook.internal.WebDialog.C18621a
        @NotNull
        /* renamed from: a */
        public WebDialog mo48975a() {
            Bundle bundleM48980f = getParameters();
            if (bundleM48980f == null) {
                throw new NullPointerException("null cannot be cast to non-null type android.os.Bundle");
            }
            bundleM48980f.putString("redirect_uri", this.redirect_uri);
            bundleM48980f.putString("client_id", getApplicationId());
            bundleM48980f.putString("e2e", m49191j());
            bundleM48980f.putString("response_type", this.targetApp == EnumC18694z.INSTAGRAM ? "token,signed_request,graph_domain,granted_scopes" : "token,signed_request,graph_domain");
            bundleM48980f.putString("return_scopes", InterfaceC20301b.a.f69438p);
            bundleM48980f.putString("auth_type", m49190i());
            bundleM48980f.putString("login_behavior", this.loginBehavior.name());
            if (this.isFamilyLogin) {
                bundleM48980f.putString("fx_app", this.targetApp.getTargetApp());
            }
            if (this.shouldSkipDedupe) {
                bundleM48980f.putString("skip_dedupe", InterfaceC20301b.a.f69438p);
            }
            WebDialog.Companion c18622b = WebDialog.INSTANCE;
            Context contextM48978d = getContext();
            if (contextM48978d != null) {
                return c18622b.m48986d(contextM48978d, "oauth", bundleM48980f, getTheme(), this.targetApp, getCom.google.android.gms.common.internal.ServiceSpecificExtraArgs.CastExtraArgs.LISTENER java.lang.String());
            }
            throw new NullPointerException("null cannot be cast to non-null type android.content.Context");
        }

        @NotNull
        /* renamed from: i */
        public final String m49190i() {
            String str = this.authType;
            if (str != null) {
                return str;
            }
            Intrinsics.m123828w("authType");
            throw null;
        }

        @NotNull
        /* renamed from: j */
        public final String m49191j() {
            String str = this.e2e;
            if (str != null) {
                return str;
            }
            Intrinsics.m123828w("e2e");
            throw null;
        }

        @NotNull
        /* renamed from: k */
        public final C18662a m49192k(@NotNull String authType) {
            Intrinsics.checkNotNullParameter(authType, "authType");
            m49193l(authType);
            return this;
        }

        /* renamed from: l */
        public final void m49193l(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.authType = str;
        }

        @NotNull
        /* renamed from: m */
        public final C18662a m49194m(@NotNull String e2e) {
            Intrinsics.checkNotNullParameter(e2e, "e2e");
            m49195n(e2e);
            return this;
        }

        /* renamed from: n */
        public final void m49195n(@NotNull String str) {
            Intrinsics.checkNotNullParameter(str, "<set-?>");
            this.e2e = str;
        }

        @NotNull
        /* renamed from: o */
        public final C18662a m49196o(boolean isFamilyLogin) {
            this.isFamilyLogin = isFamilyLogin;
            return this;
        }

        @NotNull
        /* renamed from: p */
        public final C18662a m49197p(boolean isChromeOS) {
            this.redirect_uri = isChromeOS ? "fbconnect://chrome_os_success" : "fbconnect://success";
            return this;
        }

        @NotNull
        /* renamed from: q */
        public final C18662a m49198q(@NotNull EnumC18683n loginBehavior) {
            Intrinsics.checkNotNullParameter(loginBehavior, "loginBehavior");
            this.loginBehavior = loginBehavior;
            return this;
        }

        @NotNull
        /* renamed from: r */
        public final C18662a m49199r(@NotNull EnumC18694z targetApp) {
            Intrinsics.checkNotNullParameter(targetApp, "targetApp");
            this.targetApp = targetApp;
            return this;
        }

        @NotNull
        /* renamed from: s */
        public final C18662a m49200s(boolean shouldSkip) {
            this.shouldSkipDedupe = shouldSkip;
            return this;
        }
    }

    /* compiled from: WebViewLoginMethodHandler.kt */
    @Metadata(m122959d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"com/facebook/login/WebViewLoginMethodHandler$b", "Landroid/os/Parcelable$Creator;", "Lcom/facebook/login/WebViewLoginMethodHandler;", "Landroid/os/Parcel;", "source", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/os/Parcel;)Lcom/facebook/login/WebViewLoginMethodHandler;", "", "size", "", "b", "(I)[Lcom/facebook/login/WebViewLoginMethodHandler;", "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.login.WebViewLoginMethodHandler$b */
    public static final class C18663b implements Parcelable.Creator<WebViewLoginMethodHandler> {
        @Override // android.os.Parcelable.Creator
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public WebViewLoginMethodHandler createFromParcel(@NotNull Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new WebViewLoginMethodHandler(source);
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public WebViewLoginMethodHandler[] newArray(int size) {
            return new WebViewLoginMethodHandler[size];
        }
    }

    /* compiled from: WebViewLoginMethodHandler.kt */
    @Metadata(m122959d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J#\u0010\u0007\u001a\u00020\u00062\b\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"com/facebook/login/WebViewLoginMethodHandler$d", "Lcom/facebook/internal/WebDialog$d;", "Landroid/os/Bundle;", "values", "Lcom/facebook/FacebookException;", "error", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/os/Bundle;Lcom/facebook/FacebookException;)V", "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.login.WebViewLoginMethodHandler$d */
    public static final class C18665d implements WebDialog.InterfaceC18624d {

        /* renamed from: b */
        public final /* synthetic */ LoginClient.Request f60774b;

        public C18665d(LoginClient.Request request) {
            this.f60774b = request;
        }

        @Override // com.facebook.internal.WebDialog.InterfaceC18624d
        /* renamed from: a */
        public void mo48988a(Bundle values, FacebookException error) {
            WebViewLoginMethodHandler.this.m49189B(this.f60774b, values, error);
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebViewLoginMethodHandler(@NotNull LoginClient loginClient) {
        super(loginClient);
        Intrinsics.checkNotNullParameter(loginClient, "loginClient");
        this.nameForLogging = "web_view";
        this.tokenSource = EnumC18606g.WEB_VIEW;
    }

    /* renamed from: B */
    public final void m49189B(@NotNull LoginClient.Request request, Bundle values, FacebookException error) {
        Intrinsics.checkNotNullParameter(request, "request");
        super.m49187x(request, values, error);
    }

    @Override // com.facebook.login.LoginMethodHandler
    /* renamed from: b */
    public void mo49076b() {
        WebDialog webDialog = this.loginDialog;
        if (webDialog != null) {
            if (webDialog != null) {
                webDialog.cancel();
            }
            this.loginDialog = null;
        }
    }

    @Override // android.os.Parcelable
    public int describeContents() {
        return 0;
    }

    @Override // com.facebook.login.LoginMethodHandler
    @NotNull
    /* renamed from: f, reason: from getter */
    public String getNameForLogging() {
        return this.nameForLogging;
    }

    @Override // com.facebook.login.LoginMethodHandler
    /* renamed from: i */
    public boolean mo49165i() {
        return true;
    }

    @Override // com.facebook.login.LoginMethodHandler
    /* renamed from: q */
    public int mo49014q(@NotNull LoginClient.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        Bundle bundleM49185s = m49185s(request);
        C18665d c18665d = new C18665d(request);
        String strM49157a = LoginClient.INSTANCE.m49157a();
        this.e2e = strM49157a;
        m49160a("e2e", strM49157a);
        FragmentActivity fragmentActivityM49102i = m49162d().m49102i();
        if (fragmentActivityM49102i == null) {
            return 0;
        }
        boolean zM179913R = C57569k0.m179913R(fragmentActivityM49102i);
        C18662a c18662a = new C18662a(this, fragmentActivityM49102i, request.getApplicationId(), bundleM49185s);
        String str = this.e2e;
        if (str == null) {
            throw new NullPointerException("null cannot be cast to non-null type kotlin.String");
        }
        this.loginDialog = c18662a.m49194m(str).m49197p(zM179913R).m49192k(request.getAuthType()).m49198q(request.getLoginBehavior()).m49199r(request.getLoginTargetApp()).m49196o(request.getIsFamilyLogin()).m49200s(request.getShouldSkipAccountDeduplication()).m48982h(c18665d).mo48975a();
        C57562h c57562h = new C57562h();
        c57562h.setRetainInstance(true);
        c57562h.m179884n(this.loginDialog);
        c57562h.show(fragmentActivityM49102i.getSupportFragmentManager(), "FacebookDialogFragment");
        return 1;
    }

    @Override // com.facebook.login.WebLoginMethodHandler
    @NotNull
    /* renamed from: u, reason: from getter */
    public EnumC18606g getTokenSource() {
        return this.tokenSource;
    }

    @Override // com.facebook.login.LoginMethodHandler, android.os.Parcelable
    public void writeToParcel(@NotNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        super.writeToParcel(dest, flags);
        dest.writeString(this.e2e);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public WebViewLoginMethodHandler(@NotNull Parcel source) {
        super(source);
        Intrinsics.checkNotNullParameter(source, "source");
        this.nameForLogging = "web_view";
        this.tokenSource = EnumC18606g.WEB_VIEW;
        this.e2e = source.readString();
    }
}
