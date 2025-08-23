package com.facebook.login;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.view.result.ActivityResult;
import com.expedia.bookings.fragment.AboutSectionWithCustomLayoutFragment;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.facebook.common.C18598R;
import com.facebook.login.LoginClient;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import p224f.AbstractC26144b;
import p224f.InterfaceC26143a;
import p255g.C28658m;

/* compiled from: LoginFragment.kt */
@Metadata(m122959d1 = {"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\f\b\u0016\u0018\u0000 G2\u00020\u0001:\u0001HB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0019\u0010\u0007\u001a\u00020\u00062\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0014¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\f\u0010\u0003J-\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u000e\u001a\u00020\r2\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004H\u0016¢\u0006\u0004\b\u0012\u0010\u0013J\u000f\u0010\u0014\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0003J\u000f\u0010\u0015\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0015\u0010\u0003J)\u0010\u001b\u001a\u00020\u00062\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0018\u001a\u00020\u00162\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019H\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u001e\u0010\bJ\u000f\u0010\u001f\u001a\u00020\u0006H\u0014¢\u0006\u0004\b\u001f\u0010\u0003J\u000f\u0010 \u001a\u00020\u0006H\u0014¢\u0006\u0004\b \u0010\u0003J#\u0010%\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00060#2\u0006\u0010\"\u001a\u00020!H\u0002¢\u0006\u0004\b%\u0010&J\u0017\u0010)\u001a\u00020\u00062\u0006\u0010(\u001a\u00020'H\u0002¢\u0006\u0004\b)\u0010*J\u000f\u0010+\u001a\u00020\u0006H\u0002¢\u0006\u0004\b+\u0010\u0003J\u000f\u0010,\u001a\u00020\u0006H\u0002¢\u0006\u0004\b,\u0010\u0003J\u0017\u0010.\u001a\u00020\u00062\u0006\u0010\"\u001a\u00020-H\u0002¢\u0006\u0004\b.\u0010/R\u0018\u00103\u001a\u0004\u0018\u0001008\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b1\u00102R\u0018\u00107\u001a\u0004\u0018\u0001048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b5\u00106R$\u0010<\u001a\u00020\t2\u0006\u00108\u001a\u00020\t8\u0006@BX\u0086.¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010\u000bR0\u0010A\u001a\b\u0012\u0004\u0012\u00020\u00190=2\f\u00108\u001a\b\u0012\u0004\u0012\u00020\u00190=8\u0006@BX\u0086.¢\u0006\f\n\u0004\b\n\u0010>\u001a\u0004\b?\u0010@R\u0016\u0010C\u001a\u00020\u00118\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b?\u0010BR\u0014\u0010F\u001a\u00020\u00168UX\u0094\u0004¢\u0006\u0006\u001a\u0004\bD\u0010E¨\u0006I"}, m122960d2 = {"Lcom/facebook/login/s;", "Landroidx/fragment/app/Fragment;", "<init>", "()V", "Landroid/os/Bundle;", "savedInstanceState", "", "onCreate", "(Landroid/os/Bundle;)V", "Lcom/facebook/login/LoginClient;", "g", "()Lcom/facebook/login/LoginClient;", "onDestroy", "Landroid/view/LayoutInflater;", "inflater", "Landroid/view/ViewGroup;", "container", "Landroid/view/View;", "onCreateView", "(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;", "onResume", "onPause", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "outState", "onSaveInstanceState", Defaults.ABLY_VERSION_PARAM, "u", "Landroidx/fragment/app/FragmentActivity;", "activity", "Lkotlin/Function1;", "Landroidx/activity/result/ActivityResult;", "o", "(Landroidx/fragment/app/FragmentActivity;)Lkotlin/jvm/functions/Function1;", "Lcom/facebook/login/LoginClient$Result;", "outcome", "t", "(Lcom/facebook/login/LoginClient$Result;)V", "w", "p", "Landroid/app/Activity;", "q", "(Landroid/app/Activity;)V", "", "d", "Ljava/lang/String;", "callingPackage", "Lcom/facebook/login/LoginClient$Request;", "e", "Lcom/facebook/login/LoginClient$Request;", ReqResponseLog.KEY_REQUEST, "<set-?>", PhoneLaunchActivity.TAG, "Lcom/facebook/login/LoginClient;", "n", "loginClient", "Lf/b;", "Lf/b;", "h", "()Lf/b;", "launcher", "Landroid/view/View;", "progressBar", "m", "()I", AboutSectionWithCustomLayoutFragment.RowDescriptorWithCustomLayout.ROW_LAYOUT_RES_ID_NAME, "i", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: com.facebook.login.s */
/* loaded from: classes9.dex */
public class C18687s extends Fragment {

    /* renamed from: d, reason: from kotlin metadata */
    public String callingPackage;

    /* renamed from: e, reason: from kotlin metadata */
    public LoginClient.Request request;

    /* renamed from: f, reason: from kotlin metadata */
    public LoginClient loginClient;

    /* renamed from: g, reason: from kotlin metadata */
    public AbstractC26144b<Intent> launcher;

    /* renamed from: h, reason: from kotlin metadata */
    public View progressBar;

    /* compiled from: LoginFragment.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003H\n"}, m122960d2 = {"<anonymous>", "", "result", "Landroidx/activity/result/ActivityResult;"}, m122961k = 3, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.login.s$b */
    public static final class b extends Lambda implements Function1<ActivityResult, Unit> {

        /* renamed from: e */
        public final /* synthetic */ FragmentActivity f60841e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(FragmentActivity fragmentActivity) {
            super(1);
            this.f60841e = fragmentActivity;
        }

        /* renamed from: a */
        public final void m49250a(@NotNull ActivityResult result) {
            Intrinsics.checkNotNullParameter(result, "result");
            if (result.m4785b() == -1) {
                C18687s.this.m49242n().m49114x(LoginClient.INSTANCE.m49158b(), result.m4785b(), result.m4784a());
            } else {
                this.f60841e.finish();
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(ActivityResult activityResult) {
            m49250a(activityResult);
            return Unit.f159932a;
        }
    }

    /* compiled from: LoginFragment.kt */
    @Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u000f\u0010\u0003\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0003\u0010\u0004J\u000f\u0010\u0005\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u0005\u0010\u0004¨\u0006\u0006"}, m122960d2 = {"com/facebook/login/s$c", "Lcom/facebook/login/LoginClient$a;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()V", "b", "facebook-common_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: com.facebook.login.s$c */
    public static final class c implements LoginClient.InterfaceC18655a {
        public c() {
        }

        @Override // com.facebook.login.LoginClient.InterfaceC18655a
        /* renamed from: a */
        public void mo49153a() {
            C18687s.this.m49249w();
        }

        @Override // com.facebook.login.LoginClient.InterfaceC18655a
        /* renamed from: b */
        public void mo49154b() {
            C18687s.this.m49244p();
        }
    }

    /* renamed from: r */
    public static final void m49237r(C18687s this$0, LoginClient.Result outcome) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(outcome, "outcome");
        this$0.m49246t(outcome);
    }

    /* renamed from: s */
    public static final void m49238s(Function1 tmp0, ActivityResult activityResult) {
        Intrinsics.checkNotNullParameter(tmp0, "$tmp0");
        tmp0.invoke(activityResult);
    }

    @NotNull
    /* renamed from: g */
    public LoginClient m49239g() {
        return new LoginClient(this);
    }

    @NotNull
    /* renamed from: h */
    public final AbstractC26144b<Intent> m49240h() {
        AbstractC26144b<Intent> abstractC26144b = this.launcher;
        if (abstractC26144b != null) {
            return abstractC26144b;
        }
        Intrinsics.m123828w("launcher");
        throw null;
    }

    /* renamed from: m */
    public int m49241m() {
        return C18598R.layout.com_facebook_login_fragment;
    }

    @NotNull
    /* renamed from: n */
    public final LoginClient m49242n() {
        LoginClient loginClient = this.loginClient;
        if (loginClient != null) {
            return loginClient;
        }
        Intrinsics.m123828w("loginClient");
        throw null;
    }

    /* renamed from: o */
    public final Function1<ActivityResult, Unit> m49243o(FragmentActivity activity) {
        return new b(activity);
    }

    @Override // androidx.fragment.app.Fragment
    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        m49242n().m49114x(requestCode, resultCode, data);
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreate(Bundle savedInstanceState) {
        Bundle bundleExtra;
        super.onCreate(savedInstanceState);
        LoginClient loginClientM49239g = savedInstanceState == null ? null : (LoginClient) savedInstanceState.getParcelable("loginClient");
        if (loginClientM49239g != null) {
            loginClientM49239g.m49088B(this);
        } else {
            loginClientM49239g = m49239g();
        }
        this.loginClient = loginClientM49239g;
        m49242n().m49089C(new LoginClient.InterfaceC18658d() { // from class: com.facebook.login.p
            @Override // com.facebook.login.LoginClient.InterfaceC18658d
            /* renamed from: a */
            public final void mo49159a(LoginClient.Result result) {
                C18687s.m49237r(this.f60832a, result);
            }
        });
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        m49245q(activity);
        Intent intent = activity.getIntent();
        if (intent != null && (bundleExtra = intent.getBundleExtra("com.facebook.LoginFragment:Request")) != null) {
            this.request = (LoginClient.Request) bundleExtra.getParcelable(ReqResponseLog.KEY_REQUEST);
        }
        C28658m c28658m = new C28658m();
        final Function1<ActivityResult, Unit> function1M49243o = m49243o(activity);
        AbstractC26144b<Intent> abstractC26144bRegisterForActivityResult = registerForActivityResult(c28658m, new InterfaceC26143a() { // from class: com.facebook.login.q
            @Override // p224f.InterfaceC26143a
            /* renamed from: a */
            public final void mo18211a(Object obj) {
                C18687s.m49238s(function1M49243o, (ActivityResult) obj);
            }
        });
        Intrinsics.checkNotNullExpressionValue(abstractC26144bRegisterForActivityResult, "registerForActivityResult(\n            ActivityResultContracts.StartActivityForResult(),\n            getLoginMethodHandlerCallback(activity))");
        this.launcher = abstractC26144bRegisterForActivityResult;
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(@NotNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View viewInflate = inflater.inflate(m49241m(), container, false);
        View viewFindViewById = viewInflate.findViewById(C18598R.id.com_facebook_login_fragment_progress_bar);
        Intrinsics.checkNotNullExpressionValue(viewFindViewById, "view.findViewById<View>(R.id.com_facebook_login_fragment_progress_bar)");
        this.progressBar = viewFindViewById;
        m49242n().m49115z(new c());
        return viewInflate;
    }

    @Override // androidx.fragment.app.Fragment
    public void onDestroy() {
        m49242n().m49096c();
        super.onDestroy();
    }

    @Override // androidx.fragment.app.Fragment
    public void onPause() {
        super.onPause();
        View view = getView();
        View viewFindViewById = view == null ? null : view.findViewById(C18598R.id.com_facebook_login_fragment_progress_bar);
        if (viewFindViewById != null) {
            viewFindViewById.setVisibility(8);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public void onResume() {
        super.onResume();
        if (this.callingPackage != null) {
            m49242n().m49090D(this.request);
            return;
        }
        Log.e("LoginFragment", "Cannot call LoginFragment with a null calling package. This can occur if the launchMode of the caller is singleInstance.");
        FragmentActivity activity = getActivity();
        if (activity == null) {
            return;
        }
        activity.finish();
    }

    @Override // androidx.fragment.app.Fragment
    public void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        outState.putParcelable("loginClient", m49242n());
    }

    /* renamed from: p */
    public final void m49244p() {
        View view = this.progressBar;
        if (view == null) {
            Intrinsics.m123828w("progressBar");
            throw null;
        }
        view.setVisibility(8);
        m49247u();
    }

    /* renamed from: q */
    public final void m49245q(Activity activity) {
        ComponentName callingActivity = activity.getCallingActivity();
        if (callingActivity == null) {
            return;
        }
        this.callingPackage = callingActivity.getPackageName();
    }

    /* renamed from: t */
    public final void m49246t(LoginClient.Result outcome) {
        this.request = null;
        int i14 = outcome.com.expedia.bookings.universallogin.UniversalLoginWebViewClientViewModel.PARAM_KEY_CODE java.lang.String == LoginClient.Result.EnumC18652a.CANCEL ? 0 : -1;
        Bundle bundle = new Bundle();
        bundle.putParcelable("com.facebook.LoginFragment:Result", outcome);
        Intent intent = new Intent();
        intent.putExtras(bundle);
        FragmentActivity activity = getActivity();
        if (!isAdded() || activity == null) {
            return;
        }
        activity.setResult(i14, intent);
        activity.finish();
    }

    /* renamed from: w */
    public final void m49249w() {
        View view = this.progressBar;
        if (view == null) {
            Intrinsics.m123828w("progressBar");
            throw null;
        }
        view.setVisibility(0);
        m49248v();
    }

    /* renamed from: u */
    public void m49247u() {
    }

    /* renamed from: v */
    public void m49248v() {
    }
}
