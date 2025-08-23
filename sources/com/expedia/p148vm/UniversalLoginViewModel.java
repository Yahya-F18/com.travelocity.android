package com.expedia.p148vm;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import androidx.view.AbstractC4086d1;
import androidx.view.InterfaceC4106k0;
import aw3.InterfaceC5597e0;
import aw3.InterfaceC5604i;
import aw3.InterfaceC5625s0;
import b03.InterfaceC5835a;
import b23.AbstractC5920q0;
import b23.C5924s0;
import com.expedia.universalloginv2.navigation.NavigationActions;
import g03.InterfaceC28686a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;
import t03.InterfaceC71307i;
import t82.WebViewResult;

/* compiled from: UniversalLoginViewModel.kt */
@Metadata(m122959d1 = {"\u0000\u0090\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u00002\u00020\u00012\b\u0012\u0004\u0012\u00020\u00030\u0002B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006H&¢\u0006\u0004\b\t\u0010\nJ\u0087\u0001\u0010\u0015\u001a\u000e\u0012\u0004\u0012\u00020\u0014\u0012\u0004\u0012\u00020\b0\r2\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\b0\u000b2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\r2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\b0\r2\u0012\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\b0\r2\u0012\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0010\u0012\u0004\u0012\u00020\b0\r2\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00100\u000bH&¢\u0006\u0004\b\u0015\u0010\u0016J\u0017\u0010\u0019\u001a\u00020\b2\u0006\u0010\u0018\u001a\u00020\u0017H&¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001b\u001a\u00020\bH&¢\u0006\u0004\b\u001b\u0010\u0005J)\u0010!\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001e\u001a\u00020\u001c2\b\u0010 \u001a\u0004\u0018\u00010\u001fH&¢\u0006\u0004\b!\u0010\"J!\u0010#\u001a\u00020\b2\u0006\u0010\u001e\u001a\u00020\u001c2\b\u0010 \u001a\u0004\u0018\u00010\u001fH&¢\u0006\u0004\b#\u0010$J\u000f\u0010%\u001a\u00020\bH&¢\u0006\u0004\b%\u0010\u0005J\u000f\u0010&\u001a\u00020\u0010H&¢\u0006\u0004\b&\u0010'J\u0017\u0010)\u001a\u00020\b2\u0006\u0010(\u001a\u00020\u0003H&¢\u0006\u0004\b)\u0010*J\u000f\u0010,\u001a\u00020+H&¢\u0006\u0004\b,\u0010-R\u0014\u00101\u001a\u00020.8&X¦\u0004¢\u0006\u0006\u001a\u0004\b/\u00100R\u001a\u00105\u001a\b\u0012\u0004\u0012\u00020\u0010028&X¦\u0004¢\u0006\u0006\u001a\u0004\b3\u00104R\u001c\u0010:\u001a\n\u0012\u0006\u0012\u0004\u0018\u000107068&X¦\u0004¢\u0006\u0006\u001a\u0004\b8\u00109R\u001a\u0010?\u001a\b\u0012\u0004\u0012\u00020<0;8&X¦\u0004¢\u0006\u0006\u001a\u0004\b=\u0010>R\u001c\u0010B\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010@068&X¦\u0004¢\u0006\u0006\u001a\u0004\bA\u00109R\u001e\u0010F\u001a\u0004\u0018\u00010\u00068&@&X¦\u000e¢\u0006\f\u001a\u0004\bC\u0010D\"\u0004\bE\u0010\n¨\u0006G"}, m122960d2 = {"Lcom/expedia/vm/UniversalLoginViewModel;", "Landroidx/lifecycle/d1;", "Landroidx/lifecycle/k0;", "Lg03/a;", "<init>", "()V", "", "pageLocation", "", "setPageLocation", "(Ljava/lang/String;)V", "Lkotlin/Function0;", "onFinishListener", "Lkotlin/Function1;", "launchWebView", "openDeeplink", "", "launchCoordinator", "terminateOnboarding", "getShouldShowUniversalLoginV2", "Landroidx/appcompat/app/AppCompatActivity;", "onCreate", "(Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function0;)Lkotlin/jvm/functions/Function1;", "Lb23/q0;", "action", "universalLoginActionHandler", "(Lb23/q0;)V", "onDestroy", "", "requestCode", "resultCode", "Landroid/content/Intent;", "data", "onActivityResult", "(IILandroid/content/Intent;)V", "onWebViewActivityResult", "(ILandroid/content/Intent;)V", "arkoseCaptchaShown", "isPageLocationOnboardingV2", "()Z", "authState", "authenticateUser", "(Lg03/a;)V", "Lt03/i;", "getULInfoConfig", "()Lt03/i;", "Lb03/a;", "getUniversalLogin", "()Lb03/a;", "universalLogin", "Law3/i;", "getShowFailureDialogue", "()Law3/i;", "showFailureDialogue", "Law3/s0;", "Lb23/s0;", "getVerifyWithArkoseCaptcha", "()Law3/s0;", "verifyWithArkoseCaptcha", "Law3/e0;", "Lcom/expedia/universalloginv2/navigation/NavigationActions;", "getUlActionsFlow", "()Law3/e0;", "ulActionsFlow", "Lt82/o;", "getWebViewResultState", "webViewResultState", "getRedirectUrl", "()Ljava/lang/String;", "setRedirectUrl", "redirectUrl", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public abstract class UniversalLoginViewModel extends AbstractC4086d1 implements InterfaceC4106k0<InterfaceC28686a> {
    public static final int $stable = 0;

    public abstract void arkoseCaptchaShown();

    public abstract void authenticateUser(@NotNull InterfaceC28686a authState);

    public abstract String getRedirectUrl();

    @NotNull
    public abstract InterfaceC5604i<Boolean> getShowFailureDialogue();

    @NotNull
    public abstract InterfaceC71307i getULInfoConfig();

    @NotNull
    public abstract InterfaceC5597e0<NavigationActions> getUlActionsFlow();

    @NotNull
    public abstract InterfaceC5835a getUniversalLogin();

    @NotNull
    public abstract InterfaceC5625s0<C5924s0> getVerifyWithArkoseCaptcha();

    @NotNull
    public abstract InterfaceC5625s0<WebViewResult> getWebViewResultState();

    public abstract boolean isPageLocationOnboardingV2();

    public abstract void onActivityResult(int requestCode, int resultCode, Intent data);

    @Override // androidx.view.InterfaceC4106k0
    public abstract /* synthetic */ void onChanged(InterfaceC28686a interfaceC28686a);

    @NotNull
    public abstract Function1<AppCompatActivity, Unit> onCreate(@NotNull Function0<Unit> onFinishListener, @NotNull Function1<? super String, Unit> launchWebView, @NotNull Function1<? super String, Unit> openDeeplink, @NotNull Function1<? super Boolean, Unit> launchCoordinator, @NotNull Function1<? super Boolean, Unit> terminateOnboarding, @NotNull Function0<Boolean> getShouldShowUniversalLoginV2);

    public abstract void onDestroy();

    public abstract void onWebViewActivityResult(int resultCode, Intent data);

    public abstract void setPageLocation(@NotNull String pageLocation);

    public abstract void setRedirectUrl(String str);

    public abstract void universalLoginActionHandler(@NotNull AbstractC5920q0 action);
}
