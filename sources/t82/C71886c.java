package t82;

import android.content.Context;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import aw3.C5629u0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5625s0;
import b82.SocialAuthStateInputs;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.AccessToken;
import com.facebook.C18593b0;
import com.facebook.C18749v;
import com.facebook.FacebookException;
import com.facebook.GraphRequest;
import com.facebook.InterfaceC18617i;
import com.facebook.InterfaceC18628j;
import com.facebook.login.C18692x;
import com.facebook.login.LoginResult;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import md0.nl1;
import md0.ol1;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* compiled from: FacebookAuthProvider.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u0000 ,2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001!B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u0018\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0005H\u0096@¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\f\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0096@¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\u0011\u0010\u0004J\u0017\u0010\u0013\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0017\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0017\u0010\u0016J\u0017\u0010\u001a\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0019\u001a\u00020\u0018H\u0002¢\u0006\u0004\b\u001e\u0010\u001fR\u001a\u0010#\u001a\b\u0012\u0004\u0012\u00020\u00020 8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R&\u0010+\u001a\b\u0012\u0004\u0012\u00020%0$8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b&\u0010'\u0012\u0004\b*\u0010\u0004\u001a\u0004\b(\u0010)¨\u0006-"}, m122960d2 = {"Lt82/c;", "Lt82/l;", "Lt82/d;", "<init>", "()V", "Landroid/content/Context;", "applicationContext", "", "i", "(Landroid/content/Context;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "m", "(Landroidx/appcompat/app/AppCompatActivity;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Law3/s0;", PhoneLaunchActivity.TAG, "()Law3/s0;", "l", "newState", "o", "(Lt82/d;)V", "n", "(Landroidx/appcompat/app/AppCompatActivity;)V", "k", "Lcom/facebook/AccessToken;", "token", "g", "(Lcom/facebook/AccessToken;)V", "Lorg/json/JSONObject;", "jsonObject", "j", "(Lorg/json/JSONObject;Lcom/facebook/AccessToken;)V", "Law3/e0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Law3/e0;", "facebookAuthState", "Lcom/facebook/j;", "Lcom/facebook/login/y;", "b", "Lcom/facebook/j;", "getFacebookCallback", "()Lcom/facebook/j;", "getFacebookCallback$annotations", "facebookCallback", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: t82.c */
/* loaded from: classes19.dex */
public final class C71886c extends AbstractC71895l<FacebookAuthState> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f288214d = 8;

    /* renamed from: e */
    @NotNull
    public static final InterfaceC18617i f288215e = InterfaceC18617i.a.m48943a();

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC5597e0<FacebookAuthState> facebookAuthState = C5629u0.m25784a(new FacebookAuthState("facebook_identifier", null, null, null, 14, null));

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC18628j<LoginResult> facebookCallback = new b();

    /* compiled from: FacebookAuthProvider.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\n\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR\u0014\u0010\n\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\u000bR\u0014\u0010\f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\f\u0010\u000bR\u0014\u0010\r\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\r\u0010\u000bR\u0014\u0010\u000e\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000e\u0010\u000bR\u0014\u0010\u000f\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0010\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0010\u0010\u000bR\u0014\u0010\u0011\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0011\u0010\u000bR\u0014\u0010\u0012\u001a\u00020\t8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0012\u0010\u000b¨\u0006\u0013"}, m122960d2 = {"Lt82/c$a;", "", "<init>", "()V", "Lcom/facebook/i;", "callbackManager", "Lcom/facebook/i;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lcom/facebook/i;", "", "FB_PERMISSIONS_EMAIL", "Ljava/lang/String;", "FB_PERMISSIONS_PROFILE", "FB_IDENTIFIER", "ACCESS_TOKEN", "FB_ACCOUNT_EMAIL", "FB_ACCOUNT_FIRST_NAME", "FB_ACCOUNT_LAST_NAME", "FB_EVENT", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t82.c$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final InterfaceC18617i m224369a() {
            return C71886c.f288215e;
        }

        public Companion() {
        }
    }

    /* compiled from: FacebookAuthProvider.kt */
    @Metadata(m122959d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u000f\u0010\u0007\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"t82/c$b", "Lcom/facebook/j;", "Lcom/facebook/login/y;", "result", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/facebook/login/y;)V", "onCancel", "()V", "Lcom/facebook/FacebookException;", "error", "onError", "(Lcom/facebook/FacebookException;)V", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t82.c$b */
    public static final class b implements InterfaceC18628j<LoginResult> {
        public b() {
        }

        @Override // com.facebook.InterfaceC18628j
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(LoginResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            if (result.getAccessToken().m48641q()) {
                return;
            }
            C71886c.this.m224361g(result.getAccessToken());
        }

        @Override // com.facebook.InterfaceC18628j
        public void onCancel() {
            C71886c c71886c = C71886c.this;
            c71886c.m224368o(FacebookAuthState.m224371b((FacebookAuthState) c71886c.facebookAuthState.getValue(), null, null, null, new SocialError(EnumC71894k.f288267g, null, null, false, 14, null), 3, null));
        }

        @Override // com.facebook.InterfaceC18628j
        public void onError(FacebookException error) {
            Intrinsics.checkNotNullParameter(error, "error");
            C71886c c71886c = C71886c.this;
            c71886c.m224368o(FacebookAuthState.m224371b((FacebookAuthState) c71886c.facebookAuthState.getValue(), null, null, null, new SocialError(EnumC71894k.f288268h, error, null, false, 12, null), 3, null));
        }
    }

    /* compiled from: FacebookAuthProvider.kt */
    @Metadata(m122959d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"t82/c$c", "Lcom/facebook/AccessToken$a;", "Lcom/facebook/AccessToken;", "accessToken", "", "OnTokenRefreshed", "(Lcom/facebook/AccessToken;)V", "Lcom/facebook/FacebookException;", "exception", "OnTokenRefreshFailed", "(Lcom/facebook/FacebookException;)V", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: t82.c$c */
    public static final class c implements AccessToken.InterfaceC18548a {

        /* renamed from: b */
        public final /* synthetic */ AppCompatActivity f288220b;

        public c(AppCompatActivity appCompatActivity) {
            this.f288220b = appCompatActivity;
        }

        @Override // com.facebook.AccessToken.InterfaceC18548a
        public void OnTokenRefreshFailed(FacebookException exception) {
            C71886c.this.m224367n(this.f288220b);
        }

        @Override // com.facebook.AccessToken.InterfaceC18548a
        public void OnTokenRefreshed(AccessToken accessToken) {
            if (accessToken == null || accessToken.m48641q()) {
                C71886c.this.m224367n(this.f288220b);
                return;
            }
            FacebookAuthState facebookAuthState = (FacebookAuthState) C71886c.this.facebookAuthState.getValue();
            C71886c c71886c = C71886c.this;
            FacebookAuthState facebookAuthState2 = (FacebookAuthState) c71886c.facebookAuthState.getValue();
            SocialAuthStateInputs facebookAuth = facebookAuthState.getFacebookAuth();
            c71886c.m224368o(FacebookAuthState.m224371b(facebookAuthState2, null, null, facebookAuth != null ? SocialAuthStateInputs.m27401b(facebookAuth, null, null, null, null, null, null, null, null, null, null, accessToken.getToken(), nl1.f196440g, 1023, null) : null, null, 3, null));
        }
    }

    /* renamed from: h */
    public static final void m224359h(C71886c c71886c, AccessToken accessToken, JSONObject jSONObject, C18593b0 c18593b0) {
        if (jSONObject == null) {
            c71886c.m224368o(FacebookAuthState.m224371b(c71886c.facebookAuthState.getValue(), null, null, null, new SocialError(EnumC71894k.f288265e, null, null, false, 14, null), 3, null));
        } else {
            c71886c.m224363j(jSONObject, accessToken);
        }
    }

    @NotNull
    /* renamed from: f */
    public InterfaceC5625s0<FacebookAuthState> m224360f() {
        return this.facebookAuthState;
    }

    /* renamed from: g */
    public final void m224361g(final AccessToken token) {
        GraphRequest graphRequestM48787y = GraphRequest.INSTANCE.m48787y(token, new GraphRequest.InterfaceC18581d() { // from class: t82.b
            @Override // com.facebook.GraphRequest.InterfaceC18581d
            /* renamed from: a */
            public final void mo37331a(JSONObject jSONObject, C18593b0 c18593b0) {
                C71886c.m224359h(this.f288211a, token, jSONObject, c18593b0);
            }
        });
        Bundle bundle = new Bundle();
        bundle.putString("fields", "email,first_name,last_name");
        graphRequestM48787y.m48720H(bundle);
        graphRequestM48787y.m48726l();
    }

    /* renamed from: i */
    public Object m224362i(@NotNull Context context, @NotNull Continuation<? super Unit> continuation) {
        C18749v.m49420M(context);
        m224368o(new FacebookAuthState("facebook_identifier", null, null, null, 14, null));
        C18692x.INSTANCE.m49291c().m49283q(f288215e, this.facebookCallback);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public final void m224363j(JSONObject jsonObject, AccessToken token) {
        AccessToken accessToken = this.facebookAuthState.getValue().getAccessToken();
        String userId = accessToken != null ? accessToken.getUserId() : null;
        if (userId == null) {
            userId = "";
        }
        String strOptString = jsonObject.optString("email");
        String strOptString2 = jsonObject.optString("last_name");
        String strOptString3 = jsonObject.optString("first_name");
        if (strOptString == null || strOptString.length() == 0 || StringsKt.m130339n0(strOptString)) {
            m224368o(FacebookAuthState.m224371b(this.facebookAuthState.getValue(), null, null, null, new SocialError(EnumC71894k.f288264d, null, C41077t.m123595o(TuplesKt.m122991a("ACCESS_TOKEN", userId)), false, 10, null), 3, null));
            return;
        }
        FacebookAuthState value = this.facebookAuthState.getValue();
        ol1 ol1Var = ol1.f197118h;
        nl1 nl1Var = nl1.f196440g;
        String token2 = token.getToken();
        String strM224407a = C71896m.m224407a();
        Intrinsics.m123812g(strOptString3);
        Intrinsics.m123812g(strOptString2);
        m224368o(FacebookAuthState.m224371b(value, null, token, new SocialAuthStateInputs(strM224407a, null, null, null, null, null, null, strOptString3, strOptString2, ol1Var, token2, nl1Var, WebSocketProtocol.PAYLOAD_SHORT, null), null, 1, null));
    }

    /* renamed from: k */
    public final void m224364k(AppCompatActivity activity) {
        AccessToken.INSTANCE.m48653h(new c(activity));
    }

    /* renamed from: l */
    public void m224365l() {
        this.facebookAuthState.setValue(new FacebookAuthState("facebook_identifier", null, null, null, 14, null));
    }

    /* renamed from: m */
    public Object m224366m(@NotNull AppCompatActivity appCompatActivity, @NotNull Continuation<? super Unit> continuation) {
        m224364k(appCompatActivity);
        m224368o(new FacebookAuthState("facebook_identifier", null, null, null, 14, null));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public final void m224367n(AppCompatActivity activity) {
        C18692x.INSTANCE.m49291c().m49279l(activity, C41063f.m123530q("email", "public_profile"));
    }

    /* renamed from: o */
    public void m224368o(@NotNull FacebookAuthState newState) {
        Intrinsics.checkNotNullParameter(newState, "newState");
        InterfaceC5597e0<FacebookAuthState> interfaceC5597e0 = this.facebookAuthState;
        interfaceC5597e0.setValue(FacebookAuthState.m224371b(interfaceC5597e0.getValue(), newState.getIdentifier(), null, newState.getFacebookAuth(), newState.getError(), 2, null));
    }
}
