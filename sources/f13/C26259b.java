package f13;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import c13.InterfaceC7375a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.AccessToken;
import com.facebook.FacebookException;
import com.facebook.InterfaceC18628j;
import com.facebook.login.LoginResult;
import d13.C21100a;
import d13.C21102b;
import d13.C21104c;
import d13.C21106d;
import e13.InterfaceC23842a;
import java.util.List;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* compiled from: FacebookSocialProvider.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00112\u00020\u0001:\u0001\tB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u000f\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\bH\u0016¢\u0006\u0004\b\u0011\u0010\fJ!\u0010\u0016\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J'\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u00122\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0019\u0010\u001aJ\u0017\u0010\u001b\u001a\u00020\b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u001b\u0010\u0010J\u0017\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001cH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\bH\u0002¢\u0006\u0004\b \u0010\fJ\u0017\u0010#\u001a\u00020\b2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b#\u0010$J\u0017\u0010%\u001a\u00020\b2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b%\u0010$J\u001f\u0010(\u001a\u00020\b2\u0006\u0010'\u001a\u00020&2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b(\u0010)R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010*R\u0016\u0010-\u001a\u00020+8\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u000f\u0010,R\u0016\u0010\u0007\u001a\u00020\u00068\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0016\u0010.¨\u0006/"}, m122960d2 = {"Lf13/b;", "Le13/a;", "Lf13/c;", "fbWrapper", "<init>", "(Lf13/c;)V", "Lc13/a;", "handler", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lc13/a;)V", "signOut", "()V", "Landroidx/appcompat/app/AppCompatActivity;", "activity", "b", "(Landroidx/appcompat/app/AppCompatActivity;)V", "d", "", "resultCode", "Landroid/content/Intent;", "data", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ILandroid/content/Intent;)V", "requestCode", "m", "(IILandroid/content/Intent;)V", "l", "Lcom/facebook/FacebookException;", "exception", "o", "(Lcom/facebook/FacebookException;)V", "n", "Lcom/facebook/AccessToken;", "token", "p", "(Lcom/facebook/AccessToken;)V", "k", "Lorg/json/JSONObject;", "jsonObject", "q", "(Lorg/json/JSONObject;Lcom/facebook/AccessToken;)V", "Lf13/c;", "Landroid/content/Context;", "Landroid/content/Context;", "context", "Lc13/a;", "social_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: f13.b */
/* loaded from: classes3.dex */
public final class C26259b implements InterfaceC23842a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC26260c fbWrapper;

    /* renamed from: b, reason: from kotlin metadata */
    public Context context;

    /* renamed from: c, reason: from kotlin metadata */
    public InterfaceC7375a handler;

    /* compiled from: FacebookSocialProvider.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: f13.b$b */
    public static final class b extends Lambda implements Function0<Unit> {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            InterfaceC7375a interfaceC7375a = C26259b.this.handler;
            if (interfaceC7375a == null) {
                Intrinsics.m123828w("handler");
                interfaceC7375a = null;
            }
            interfaceC7375a.mo31045a(new C21104c());
        }
    }

    /* compiled from: FacebookSocialProvider.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lorg/json/JSONObject;", "jsonObject", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lorg/json/JSONObject;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: f13.b$c */
    public static final class c extends Lambda implements Function1<JSONObject, Unit> {

        /* renamed from: e */
        public final /* synthetic */ AccessToken f95260e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(AccessToken accessToken) {
            super(1);
            this.f95260e = accessToken;
        }

        /* renamed from: a */
        public final void m77959a(@NotNull JSONObject jsonObject) {
            Intrinsics.checkNotNullParameter(jsonObject, "jsonObject");
            C26259b.this.m77958q(jsonObject, this.f95260e);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(JSONObject jSONObject) {
            m77959a(jSONObject);
            return Unit.f159932a;
        }
    }

    /* compiled from: FacebookSocialProvider.kt */
    @Metadata(m122959d1 = {"\u0000\u001d\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001J\u000f\u0010\u0004\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\b\u0010\tJ\u0017\u0010\u000b\u001a\u00020\u00032\u0006\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"f13/b$d", "Lcom/facebook/j;", "Lcom/facebook/login/y;", "", "onCancel", "()V", "Lcom/facebook/FacebookException;", "error", "onError", "(Lcom/facebook/FacebookException;)V", "result", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/facebook/login/y;)V", "social_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: f13.b$d */
    public static final class d implements InterfaceC18628j<LoginResult> {
        public d() {
        }

        @Override // com.facebook.InterfaceC18628j
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void onSuccess(@NotNull LoginResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            C26259b.this.m77957p(result.getAccessToken());
        }

        @Override // com.facebook.InterfaceC18628j
        public void onCancel() {
            C26259b.this.m77955n();
        }

        @Override // com.facebook.InterfaceC18628j
        public void onError(@NotNull FacebookException error) {
            Intrinsics.checkNotNullParameter(error, "error");
            C26259b.this.m77956o(error);
        }
    }

    /* compiled from: FacebookSocialProvider.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Lcom/facebook/AccessToken;", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lcom/facebook/AccessToken;)V"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: f13.b$e */
    public static final class e extends Lambda implements Function1<AccessToken, Unit> {
        public e() {
            super(1);
        }

        /* renamed from: a */
        public final void m77961a(@NotNull AccessToken it) {
            Intrinsics.checkNotNullParameter(it, "it");
            C26259b.this.m77952k(it);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(AccessToken accessToken) {
            m77961a(accessToken);
            return Unit.f159932a;
        }
    }

    /* compiled from: FacebookSocialProvider.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0000\n\u0002\u0010\u0002\n\u0000\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0002\b\u0002"}, m122960d2 = {"<anonymous>", "", "invoke"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: f13.b$f */
    public static final class f extends Lambda implements Function0<Unit> {
        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public /* bridge */ /* synthetic */ Unit invoke() {
            invoke2();
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2() {
            InterfaceC7375a interfaceC7375a = C26259b.this.handler;
            if (interfaceC7375a == null) {
                Intrinsics.m123828w("handler");
                interfaceC7375a = null;
            }
            interfaceC7375a.mo31045a(new C21100a());
        }
    }

    public C26259b(@NotNull InterfaceC26260c fbWrapper) {
        Intrinsics.checkNotNullParameter(fbWrapper, "fbWrapper");
        this.fbWrapper = fbWrapper;
    }

    @Override // e13.InterfaceC23842a
    /* renamed from: a */
    public void mo70110a(@NotNull InterfaceC7375a handler) {
        Intrinsics.checkNotNullParameter(handler, "handler");
        this.handler = handler;
        if (this.fbWrapper.mo77967f()) {
            AccessToken accessTokenMo77964c = this.fbWrapper.mo77964c();
            if (accessTokenMo77964c != null) {
                m77957p(accessTokenMo77964c);
                return;
            }
            return;
        }
        List<String> listM123530q = C41063f.m123530q("email", "email");
        InterfaceC26260c interfaceC26260c = this.fbWrapper;
        Context context = this.context;
        if (context == null) {
            Intrinsics.m123828w("context");
            context = null;
        }
        interfaceC26260c.mo77965d((Activity) context, listM123530q);
    }

    @Override // e13.InterfaceC23842a
    /* renamed from: b */
    public void mo70111b(@NotNull AppCompatActivity activity) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        m77953l(activity);
    }

    /* renamed from: k */
    public final void m77952k(AccessToken token) {
        this.fbWrapper.mo77969h(token, new b(), new c(token));
    }

    /* renamed from: l */
    public final void m77953l(AppCompatActivity activity) {
        this.context = activity;
        d dVar = new d();
        this.fbWrapper.mo77963b(activity);
        this.fbWrapper.mo77968g(dVar);
    }

    /* renamed from: m */
    public final void m77954m(int requestCode, int resultCode, Intent data) {
        this.fbWrapper.mo77962a(requestCode, resultCode, data);
    }

    /* renamed from: n */
    public final void m77955n() {
        InterfaceC7375a interfaceC7375a = this.handler;
        if (interfaceC7375a != null) {
            if (interfaceC7375a == null) {
                Intrinsics.m123828w("handler");
                interfaceC7375a = null;
            }
            interfaceC7375a.mo31047c();
        }
    }

    /* renamed from: o */
    public final void m77956o(FacebookException exception) {
        InterfaceC7375a interfaceC7375a = this.handler;
        if (interfaceC7375a == null) {
            Intrinsics.m123828w("handler");
            interfaceC7375a = null;
        }
        interfaceC7375a.mo31045a(new C21106d(exception));
    }

    /* renamed from: p */
    public final void m77957p(AccessToken token) {
        if (!token.m48632f().contains("email")) {
            if (token.m48641q()) {
                this.fbWrapper.mo77970i(new e(), new f());
                return;
            } else {
                m77952k(token);
                return;
            }
        }
        InterfaceC7375a interfaceC7375a = this.handler;
        if (interfaceC7375a == null) {
            Intrinsics.m123828w("handler");
            interfaceC7375a = null;
        }
        interfaceC7375a.mo31045a(new C21102b(C41077t.m123595o(TuplesKt.m122991a("ACCESS_TOKEN", token.getToken()), TuplesKt.m122991a("FB_USER_ID", token.getUserId()))));
    }

    /* renamed from: q */
    public final void m77958q(JSONObject jsonObject, AccessToken token) {
        String token2 = token.getToken();
        String strOptString = jsonObject.optString("email");
        String strOptString2 = jsonObject.optString("last_name");
        String strOptString3 = jsonObject.optString("first_name");
        InterfaceC7375a interfaceC7375a = null;
        if (strOptString != null && strOptString.length() != 0) {
            Intrinsics.m123812g(strOptString);
            if (!StringsKt.m130339n0(strOptString)) {
                InterfaceC7375a interfaceC7375a2 = this.handler;
                if (interfaceC7375a2 == null) {
                    Intrinsics.m123828w("handler");
                } else {
                    interfaceC7375a = interfaceC7375a2;
                }
                Intrinsics.m123812g(strOptString3);
                Intrinsics.m123812g(strOptString2);
                interfaceC7375a.onSuccess(new FacebookAccount(strOptString, strOptString3, strOptString2, token2));
                return;
            }
        }
        InterfaceC7375a interfaceC7375a3 = this.handler;
        if (interfaceC7375a3 == null) {
            Intrinsics.m123828w("handler");
        } else {
            interfaceC7375a = interfaceC7375a3;
        }
        interfaceC7375a.mo31045a(new C21102b(C41077t.m123595o(TuplesKt.m122991a("ACCESS_TOKEN", token.getUserId()))));
    }

    @Override // e13.InterfaceC23842a
    public void signOut() {
        this.fbWrapper.mo77966e();
    }

    @Override // e13.InterfaceC23842a
    /* renamed from: d */
    public void mo70113d() {
    }

    @Override // e13.InterfaceC23842a
    /* renamed from: c */
    public void mo70112c(int resultCode, Intent data) {
    }
}
