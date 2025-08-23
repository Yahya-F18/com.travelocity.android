package com.facebook.login;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.C18749v;
import com.facebook.CustomTabMainActivity;
import com.facebook.EnumC18606g;
import com.facebook.FacebookException;
import com.facebook.FacebookOperationCanceledException;
import com.facebook.FacebookRequestError;
import com.facebook.FacebookServiceException;
import com.facebook.login.LoginClient;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.C41405k;
import oi3.C57554d;
import oi3.C57556e;
import oi3.C57569k0;
import oi3.C57585v;
import org.jetbrains.annotations.NotNull;
import org.json.JSONException;
import org.json.JSONObject;

/* compiled from: CustomTabLoginMethodHandler.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000 \u001c2\u00020\u0001:\u0001>B\u0011\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005B\u0011\b\u0010\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\u0004\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u0011\u0010\f\u001a\u0004\u0018\u00010\tH\u0014¢\u0006\u0004\b\f\u0010\u000bJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J)\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0012\u001a\u00020\u000f2\u0006\u0010\u0013\u001a\u00020\u000f2\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0017\u0010\u0018J\u0017\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u000f\u0010\u001e\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010\"\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u00062\u0006\u0010!\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\"\u0010#J!\u0010%\u001a\u00020\u001b2\b\u0010$\u001a\u0004\u0018\u00010\t2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\u00162\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*R\u0018\u0010-\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b+\u0010,R\u0018\u0010.\u001a\u0004\u0018\u00010\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0017\u0010,R\u0016\u00100\u001a\u00020\t8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b/\u0010,R\u001a\u00103\u001a\u00020\t8\u0016X\u0096D¢\u0006\f\n\u0004\b1\u0010,\u001a\u0004\b2\u0010\u000bR\u001a\u00109\u001a\u0002048\u0016X\u0096\u0004¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u00108R\u0014\u0010;\u001a\u00020\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b:\u0010\u000bR\u0016\u0010=\u001a\u0004\u0018\u00010\t8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b<\u0010\u000b¨\u0006?"}, m122960d2 = {"Lcom/facebook/login/CustomTabLoginMethodHandler;", "Lcom/facebook/login/WebLoginMethodHandler;", "Lcom/facebook/login/LoginClient;", "loginClient", "<init>", "(Lcom/facebook/login/LoginClient;)V", "Landroid/os/Parcel;", "source", "(Landroid/os/Parcel;)V", "", "g", "()Ljava/lang/String;", "t", "Lcom/facebook/login/LoginClient$Request;", ReqResponseLog.KEY_REQUEST, "", "q", "(Lcom/facebook/login/LoginClient$Request;)I", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "", "j", "(IILandroid/content/Intent;)Z", "Lorg/json/JSONObject;", "param", "", "n", "(Lorg/json/JSONObject;)V", "describeContents", "()I", "dest", "flags", "writeToParcel", "(Landroid/os/Parcel;I)V", "url", "E", "(Ljava/lang/String;Lcom/facebook/login/LoginClient$Request;)V", "Landroid/os/Bundle;", "values", "G", "(Landroid/os/Bundle;)Z", "i", "Ljava/lang/String;", "currentPackage", "expectedChallenge", "k", "validRedirectURI", "l", PhoneLaunchActivity.TAG, "nameForLogging", "Lcom/facebook/g;", "m", "Lcom/facebook/g;", "u", "()Lcom/facebook/g;", "tokenSource", "D", "developerDefinedRedirectURI", "C", "chromePackage", "b", "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* loaded from: classes9.dex */
public final class CustomTabLoginMethodHandler extends WebLoginMethodHandler {

    /* renamed from: o */
    @JvmField
    public static boolean f60661o;

    /* renamed from: i, reason: from kotlin metadata */
    public String currentPackage;

    /* renamed from: j, reason: from kotlin metadata */
    public String expectedChallenge;

    /* renamed from: k, reason: from kotlin metadata */
    @NotNull
    public String validRedirectURI;

    /* renamed from: l, reason: from kotlin metadata */
    @NotNull
    public final String nameForLogging;

    /* renamed from: m, reason: from kotlin metadata */
    @NotNull
    public final EnumC18606g tokenSource;

    @JvmField
    @NotNull
    public static final Parcelable.Creator<CustomTabLoginMethodHandler> CREATOR = new C18634a();

    /* compiled from: CustomTabLoginMethodHandler.kt */
    @Metadata(m122959d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\t2\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"com/facebook/login/CustomTabLoginMethodHandler$a", "Landroid/os/Parcelable$Creator;", "Lcom/facebook/login/CustomTabLoginMethodHandler;", "Landroid/os/Parcel;", "source", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/os/Parcel;)Lcom/facebook/login/CustomTabLoginMethodHandler;", "", "size", "", "b", "(I)[Lcom/facebook/login/CustomTabLoginMethodHandler;", "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.login.CustomTabLoginMethodHandler$a */
    public static final class C18634a implements Parcelable.Creator<CustomTabLoginMethodHandler> {
        @Override // android.os.Parcelable.Creator
        @NotNull
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public CustomTabLoginMethodHandler createFromParcel(@NotNull Parcel source) {
            Intrinsics.checkNotNullParameter(source, "source");
            return new CustomTabLoginMethodHandler(source);
        }

        @Override // android.os.Parcelable.Creator
        @NotNull
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public CustomTabLoginMethodHandler[] newArray(int size) {
            return new CustomTabLoginMethodHandler[size];
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomTabLoginMethodHandler(@NotNull LoginClient loginClient) {
        super(loginClient);
        Intrinsics.checkNotNullParameter(loginClient, "loginClient");
        this.nameForLogging = "custom_tab";
        this.tokenSource = EnumC18606g.CHROME_CUSTOM_TAB;
        this.expectedChallenge = C57569k0.m179950s(20);
        f60661o = false;
        C57556e c57556e = C57556e.f228777a;
        this.validRedirectURI = C57556e.m179856c(m49007D());
    }

    /* renamed from: F */
    public static final void m49005F(CustomTabLoginMethodHandler this$0, LoginClient.Request request, Bundle values) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(request, "$request");
        Intrinsics.checkNotNullParameter(values, "$values");
        try {
            this$0.m49187x(request, this$0.m49166k(request, values), null);
        } catch (FacebookException e14) {
            this$0.m49187x(request, null, e14);
        }
    }

    /* renamed from: C */
    public final String m49006C() {
        String str = this.currentPackage;
        if (str != null) {
            return str;
        }
        String strM179854a = C57556e.m179854a();
        this.currentPackage = strM179854a;
        return strM179854a;
    }

    /* renamed from: D */
    public final String m49007D() {
        return super.getValidRedirectURI();
    }

    /* renamed from: E */
    public final void m49008E(String url, final LoginClient.Request request) throws NumberFormatException {
        int i14;
        if (url != null) {
            if (C41405k.m130413P(url, "fbconnect://cct.", false, 2, null) || C41405k.m130413P(url, super.getValidRedirectURI(), false, 2, null)) {
                Uri uri = Uri.parse(url);
                C57569k0 c57569k0 = C57569k0.f228819a;
                final Bundle bundleM179937j0 = C57569k0.m179937j0(uri.getQuery());
                bundleM179937j0.putAll(C57569k0.m179937j0(uri.getFragment()));
                if (!m49009G(bundleM179937j0)) {
                    super.m49187x(request, null, new FacebookException("Invalid state parameter"));
                    return;
                }
                String string = bundleM179937j0.getString("error");
                if (string == null) {
                    string = bundleM179937j0.getString("error_type");
                }
                String string2 = bundleM179937j0.getString("error_msg");
                if (string2 == null) {
                    string2 = bundleM179937j0.getString("error_message");
                }
                if (string2 == null) {
                    string2 = bundleM179937j0.getString("error_description");
                }
                String string3 = bundleM179937j0.getString("error_code");
                if (string3 == null) {
                    i14 = -1;
                } else {
                    try {
                        i14 = Integer.parseInt(string3);
                    } catch (NumberFormatException unused) {
                    }
                }
                if (C57569k0.m179918X(string) && C57569k0.m179918X(string2) && i14 == -1) {
                    if (bundleM179937j0.containsKey("access_token")) {
                        super.m49187x(request, bundleM179937j0, null);
                        return;
                    } else {
                        C18749v.m49450t().execute(new Runnable() { // from class: com.facebook.login.b
                            @Override // java.lang.Runnable
                            public final void run() {
                                CustomTabLoginMethodHandler.m49005F(this.f60781d, request, bundleM179937j0);
                            }
                        });
                        return;
                    }
                }
                if (string != null && (Intrinsics.m123810e(string, "access_denied") || Intrinsics.m123810e(string, "OAuthAccessDeniedException"))) {
                    super.m49187x(request, null, new FacebookOperationCanceledException());
                } else if (i14 == 4201) {
                    super.m49187x(request, null, new FacebookOperationCanceledException());
                } else {
                    super.m49187x(request, null, new FacebookServiceException(new FacebookRequestError(i14, string, string2), string2));
                }
            }
        }
    }

    /* renamed from: G */
    public final boolean m49009G(Bundle values) {
        try {
            String string = values.getString("state");
            if (string == null) {
                return false;
            }
            return Intrinsics.m123810e(new JSONObject(string).getString("7_challenge"), this.expectedChallenge);
        } catch (JSONException unused) {
            return false;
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
    @NotNull
    /* renamed from: g, reason: from getter */
    public String getValidRedirectURI() {
        return this.validRedirectURI;
    }

    @Override // com.facebook.login.LoginMethodHandler
    /* renamed from: j */
    public boolean mo49012j(int requestCode, int resultCode, Intent data) throws NumberFormatException {
        if (data != null && data.getBooleanExtra(CustomTabMainActivity.NO_ACTIVITY_EXCEPTION, false)) {
            return super.mo49012j(requestCode, resultCode, data);
        }
        if (requestCode != 1) {
            return super.mo49012j(requestCode, resultCode, data);
        }
        LoginClient.Request requestM49108q = m49162d().getPendingRequest();
        if (requestM49108q == null) {
            return false;
        }
        if (resultCode == -1) {
            m49008E(data != null ? data.getStringExtra(CustomTabMainActivity.EXTRA_URL) : null, requestM49108q);
            return true;
        }
        super.m49187x(requestM49108q, null, new FacebookOperationCanceledException());
        return false;
    }

    @Override // com.facebook.login.LoginMethodHandler
    /* renamed from: n */
    public void mo49013n(@NotNull JSONObject param) throws JSONException {
        Intrinsics.checkNotNullParameter(param, "param");
        param.put("7_challenge", this.expectedChallenge);
    }

    @Override // com.facebook.login.LoginMethodHandler
    /* renamed from: q */
    public int mo49014q(@NotNull LoginClient.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        LoginClient loginClientM49162d = m49162d();
        if (getValidRedirectURI().length() == 0) {
            return 0;
        }
        Bundle bundleM49184r = m49184r(m49185s(request), request);
        if (f60661o) {
            bundleM49184r.putString("cct_over_app_switch", "1");
        }
        if (C18749v.hasCustomTabsPrefetching) {
            if (request.m49137t()) {
                C18670c.INSTANCE.m49212c(C57585v.INSTANCE.m180051a("oauth", bundleM49184r));
            } else {
                C18670c.INSTANCE.m49212c(C57554d.INSTANCE.m179810a("oauth", bundleM49184r));
            }
        }
        FragmentActivity fragmentActivityM49102i = loginClientM49162d.m49102i();
        if (fragmentActivityM49102i == null) {
            return 0;
        }
        Intent intent = new Intent(fragmentActivityM49102i, (Class<?>) CustomTabMainActivity.class);
        intent.putExtra(CustomTabMainActivity.EXTRA_ACTION, "oauth");
        intent.putExtra(CustomTabMainActivity.EXTRA_PARAMS, bundleM49184r);
        intent.putExtra(CustomTabMainActivity.EXTRA_CHROME_PACKAGE, m49006C());
        intent.putExtra(CustomTabMainActivity.EXTRA_TARGET_APP, request.getLoginTargetApp().getTargetApp());
        Fragment fragmentM49104k = loginClientM49162d.getFragment();
        if (fragmentM49104k != null) {
            fragmentM49104k.startActivityForResult(intent, 1);
        }
        return 1;
    }

    @Override // com.facebook.login.WebLoginMethodHandler
    /* renamed from: t */
    public String mo49015t() {
        return "chrome_custom_tab";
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
        dest.writeString(this.expectedChallenge);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CustomTabLoginMethodHandler(@NotNull Parcel source) {
        super(source);
        Intrinsics.checkNotNullParameter(source, "source");
        this.nameForLogging = "custom_tab";
        this.tokenSource = EnumC18606g.CHROME_CUSTOM_TAB;
        this.expectedChallenge = source.readString();
        C57556e c57556e = C57556e.f228777a;
        this.validRedirectURI = C57556e.m179856c(m49007D());
    }
}
