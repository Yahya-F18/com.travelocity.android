package f13;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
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
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

/* compiled from: FacebookWrapperImp.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u001d\u0010\f\u001a\u00020\u00062\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u0016¢\u0006\u0004\b\f\u0010\rJ9\u0010\u0015\u001a\u00020\u00062\u0006\u0010\u000f\u001a\u00020\u000e2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00060\u00102\u0012\u0010\u0014\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00060\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J1\u0010\u0019\u001a\u00020\u00062\u0012\u0010\u0017\u001a\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u00060\u00122\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00060\u0010H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ%\u0010 \u001a\u00020\u00062\u0006\u0010\u001c\u001a\u00020\u001b2\f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u001e0\u001dH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010\"\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\"\u0010\u0003J\u000f\u0010$\u001a\u00020#H\u0016¢\u0006\u0004\b$\u0010%J\u0011\u0010&\u001a\u0004\u0018\u00010\u000eH\u0016¢\u0006\u0004\b&\u0010'J)\u0010-\u001a\u00020\u00062\u0006\u0010)\u001a\u00020(2\u0006\u0010*\u001a\u00020(2\b\u0010,\u001a\u0004\u0018\u00010+H\u0016¢\u0006\u0004\b-\u0010.R\u001b\u00103\u001a\u00020/8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b-\u00100\u001a\u0004\b1\u00102¨\u00064"}, m122960d2 = {"Lf13/e;", "Lf13/c;", "<init>", "()V", "Landroid/content/Context;", "applicationContext", "", "b", "(Landroid/content/Context;)V", "Lcom/facebook/j;", "Lcom/facebook/login/y;", "facebookCallback", "g", "(Lcom/facebook/j;)V", "Lcom/facebook/AccessToken;", "token", "Lkotlin/Function0;", "errorCallback", "Lkotlin/Function1;", "Lorg/json/JSONObject;", "successCallback", "h", "(Lcom/facebook/AccessToken;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;)V", "onSuccess", "onError", "i", "(Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)V", "Landroid/app/Activity;", "activity", "", "", "permissions", "d", "(Landroid/app/Activity;Ljava/util/List;)V", "e", "", PhoneLaunchActivity.TAG, "()Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lcom/facebook/AccessToken;", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(IILandroid/content/Intent;)V", "Lcom/facebook/i;", "Lkotlin/Lazy;", "k", "()Lcom/facebook/i;", "facebookCallbackManager", "social_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: f13.e */
/* loaded from: classes3.dex */
public final class C26262e implements InterfaceC26260c {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Lazy facebookCallbackManager = LazyKt__LazyJVMKt.m122956b(a.f95267d);

    /* compiled from: FacebookWrapperImp.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lcom/facebook/i;", "g", "()Lcom/facebook/i;"}, m122961k = 3, m122962mv = {1, 9, 0})
    /* renamed from: f13.e$a */
    public static final class a extends Lambda implements Function0<InterfaceC18617i> {

        /* renamed from: d */
        public static final a f95267d = new a();

        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC18617i invoke() {
            return InterfaceC18617i.a.m48943a();
        }
    }

    /* compiled from: FacebookWrapperImp.kt */
    @Metadata(m122959d1 = {"\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u0019\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\t\u001a\u00020\u00042\b\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"f13/e$b", "Lcom/facebook/AccessToken$a;", "Lcom/facebook/AccessToken;", "accessToken", "", "OnTokenRefreshed", "(Lcom/facebook/AccessToken;)V", "Lcom/facebook/FacebookException;", "exception", "OnTokenRefreshFailed", "(Lcom/facebook/FacebookException;)V", "social_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: f13.e$b */
    public static final class b implements AccessToken.InterfaceC18548a {

        /* renamed from: a */
        public final /* synthetic */ Function1<AccessToken, Unit> f95268a;

        /* renamed from: b */
        public final /* synthetic */ Function0<Unit> f95269b;

        /* JADX WARN: Multi-variable type inference failed */
        public b(Function1<? super AccessToken, Unit> function1, Function0<Unit> function0) {
            this.f95268a = function1;
            this.f95269b = function0;
        }

        @Override // com.facebook.AccessToken.InterfaceC18548a
        public void OnTokenRefreshFailed(FacebookException exception) {
            this.f95269b.invoke();
        }

        @Override // com.facebook.AccessToken.InterfaceC18548a
        public void OnTokenRefreshed(AccessToken accessToken) {
            if (accessToken == null || accessToken.m48641q()) {
                return;
            }
            this.f95268a.invoke(accessToken);
        }
    }

    /* renamed from: l */
    public static final void m77972l(Function0 errorCallback, Function1 successCallback, JSONObject jSONObject, C18593b0 c18593b0) {
        Intrinsics.checkNotNullParameter(errorCallback, "$errorCallback");
        Intrinsics.checkNotNullParameter(successCallback, "$successCallback");
        if (jSONObject == null) {
            errorCallback.invoke();
        } else {
            successCallback.invoke(jSONObject);
        }
    }

    @Override // f13.InterfaceC26260c
    /* renamed from: a */
    public void mo77962a(int requestCode, int resultCode, Intent data) {
        m77973k().mo48942a(requestCode, resultCode, data);
    }

    @Override // f13.InterfaceC26260c
    /* renamed from: b */
    public void mo77963b(@NotNull Context applicationContext) {
        Intrinsics.checkNotNullParameter(applicationContext, "applicationContext");
        C18749v.m49420M(applicationContext);
    }

    @Override // f13.InterfaceC26260c
    /* renamed from: c */
    public AccessToken mo77964c() {
        return AccessToken.INSTANCE.m48650e();
    }

    @Override // f13.InterfaceC26260c
    /* renamed from: d */
    public void mo77965d(@NotNull Activity activity, @NotNull List<String> permissions) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(permissions, "permissions");
        C18692x.INSTANCE.m49291c().m49279l(activity, permissions);
    }

    @Override // f13.InterfaceC26260c
    /* renamed from: e */
    public void mo77966e() {
        C18692x.INSTANCE.m49291c().m49280m();
    }

    @Override // f13.InterfaceC26260c
    /* renamed from: f */
    public boolean mo77967f() {
        return AccessToken.INSTANCE.m48652g();
    }

    @Override // f13.InterfaceC26260c
    /* renamed from: g */
    public void mo77968g(@NotNull InterfaceC18628j<LoginResult> facebookCallback) {
        Intrinsics.checkNotNullParameter(facebookCallback, "facebookCallback");
        C18692x.INSTANCE.m49291c().m49283q(m77973k(), facebookCallback);
    }

    @Override // f13.InterfaceC26260c
    /* renamed from: h */
    public void mo77969h(@NotNull AccessToken token, @NotNull final Function0<Unit> errorCallback, @NotNull final Function1<? super JSONObject, Unit> successCallback) {
        Intrinsics.checkNotNullParameter(token, "token");
        Intrinsics.checkNotNullParameter(errorCallback, "errorCallback");
        Intrinsics.checkNotNullParameter(successCallback, "successCallback");
        GraphRequest graphRequestM48787y = GraphRequest.INSTANCE.m48787y(token, new GraphRequest.InterfaceC18581d() { // from class: f13.d
            @Override // com.facebook.GraphRequest.InterfaceC18581d
            /* renamed from: a */
            public final void mo37331a(JSONObject jSONObject, C18593b0 c18593b0) {
                C26262e.m77972l(errorCallback, successCallback, jSONObject, c18593b0);
            }
        });
        Bundle bundle = new Bundle();
        bundle.putString("fields", "email,first_name,last_name");
        graphRequestM48787y.m48720H(bundle);
        graphRequestM48787y.m48726l();
    }

    @Override // f13.InterfaceC26260c
    /* renamed from: i */
    public void mo77970i(@NotNull Function1<? super AccessToken, Unit> onSuccess, @NotNull Function0<Unit> onError) {
        Intrinsics.checkNotNullParameter(onSuccess, "onSuccess");
        Intrinsics.checkNotNullParameter(onError, "onError");
        AccessToken.INSTANCE.m48653h(new b(onSuccess, onError));
    }

    /* renamed from: k */
    public final InterfaceC18617i m77973k() {
        return (InterfaceC18617i) this.facebookCallbackManager.getValue();
    }
}
