package com.expedia.account;

import android.annotation.SuppressLint;
import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.net.ConnectivityManager;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.FrameLayout;
import androidx.core.app.C3747q;
import androidx.fragment.app.FragmentActivity;
import androidx.fragment.app.FragmentManager;
import androidx.viewpager.widget.AbstractC4845a;
import com.expedia.account.constants.AccountLibConstants;
import com.expedia.account.handler.CreateAccountHandler;
import com.expedia.account.handler.MFAErrorHandler;
import com.expedia.account.handler.SignInHandler;
import com.expedia.account.handler.SignInTrackingHandler;
import com.expedia.account.recaptcha.Recaptcha;
import com.expedia.account.signin.CreateAccountLayout;
import com.expedia.account.signin.MFADialogActivity;
import com.expedia.account.signin.SignInLayout;
import com.expedia.account.signin.viewmodel.MFADialogViewModel;
import com.expedia.account.tracking.SignInTracking;
import com.expedia.account.util.AndroidSimpleDialogBuilder;
import com.expedia.account.util.AndroidStringSource;
import com.expedia.account.util.Events;
import com.expedia.account.util.FacebookHelper;
import com.expedia.account.util.Utils;
import com.expedia.account.view.FacebookLinkAccountsLayout;
import com.expedia.android.design.component.UDSTabs;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.bookings.androidcommon.app.AppState;
import com.expedia.bookings.androidcommon.app.ObserveAppState;
import com.expedia.bookings.androidcommon.connectivity.AndroidNetworkConnectivity;
import com.expedia.bookings.androidcommon.connectivity.SystemServiceProvider;
import com.expedia.bookings.androidcommon.permissions.PermissionsCheckProvider;
import com.expedia.bookings.androidcommon.signin.AccountTab;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.bookings.platformfeatures.systemevent.SystemEventLogger;
import com.expedia.bookings.utils.intent.IntentFactory;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import com.google.android.gms.auth.api.signin.GoogleSignIn;
import com.google.android.gms.auth.api.signin.GoogleSignInClient;
import com.google.android.gms.auth.api.signin.GoogleSignInOptions;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.google.android.gms.safetynet.SafetyNet;
import com.google.android.gms.safetynet.SafetyNetApi;
import com.google.android.gms.safetynet.SafetyNetClient;
import com.google.android.gms.tasks.Task;
import com.google.android.material.tabs.TabLayout;
import com.google.gson.C19427e;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import ir3.InterfaceC35457h;
import java.util.Map;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;
import ws3.AbstractC80849q;

/* compiled from: AccountView.kt */
@Metadata(m122959d1 = {"\u0000ü\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0017\u0018\u00002\u00020\u00012\u00020\u00022\u00020\u0003:\u0006\u0083\u0001\u0084\u0001\u0085\u0001B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007¢\u0006\u0004\b\b\u0010\tJ\b\u0010M\u001a\u00020NH\u0014J\u0018\u0010O\u001a\u00020N2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0007H\u0003J\u0016\u0010P\u001a\u000206*\u00020Q2\b\b\u0001\u0010R\u001a\u00020SH\u0002J\u0016\u0010T\u001a\u00020S*\u00020Q2\b\b\u0001\u0010R\u001a\u00020SH\u0002J\u0016\u0010U\u001a\u00020V*\u00020Q2\b\b\u0001\u0010R\u001a\u00020SH\u0002J\u0012\u0010W\u001a\u00020X2\b\b\u0001\u0010R\u001a\u00020SH\u0002J\u000e\u0010Y\u001a\u00020N2\u0006\u0010=\u001a\u00020>J\u000e\u0010Z\u001a\u00020N2\u0006\u0010[\u001a\u00020\\J\b\u0010]\u001a\u00020NH\u0016J\b\u0010^\u001a\u00020_H\u0016J\u0010\u0010`\u001a\u00020N2\u0006\u0010a\u001a\u00020bH\u0017J\u0010\u0010c\u001a\u00020d2\u0006\u0010e\u001a\u00020fH\u0002J\u0010\u0010`\u001a\u00020N2\u0006\u0010a\u001a\u00020gH\u0017J\u0010\u0010h\u001a\u00020N2\u0006\u0010a\u001a\u00020iH\u0017J\u0010\u0010`\u001a\u00020N2\u0006\u0010a\u001a\u00020jH\u0017J\u0010\u0010`\u001a\u00020N2\u0006\u0010a\u001a\u00020kH\u0017J\b\u0010l\u001a\u00020EH\u0016J\u0010\u0010`\u001a\u00020N2\u0006\u0010a\u001a\u00020mH\u0017J\b\u0010n\u001a\u00020NH\u0014J\b\u0010o\u001a\u00020NH\u0014J\u000e\u0010p\u001a\u00020N2\u0006\u0010q\u001a\u00020JJ\"\u0010r\u001a\u00020N2\u0006\u0010s\u001a\u00020S2\u0006\u0010t\u001a\u00020S2\b\u0010u\u001a\u0004\u0018\u00010vH\u0016J\b\u0010w\u001a\u00020NH\u0016J\b\u0010x\u001a\u00020NH\u0016J\b\u0010y\u001a\u00020NH\u0016J\b\u0010z\u001a\u00020NH\u0016J\b\u0010{\u001a\u00020NH\u0016J\b\u0010|\u001a\u00020NH\u0016J\b\u0010}\u001a\u00020NH\u0016J%\u0010~\u001a\u00020N2\u0013\u0010\u007f\u001a\u000f\u0012\u0004\u0012\u000206\u0012\u0004\u0012\u0002060\u0080\u00012\b\u0010\u0081\u0001\u001a\u00030\u0082\u0001R\u001b\u0010\n\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000e\u0010\u000f\u001a\u0004\b\f\u0010\rR\u001b\u0010\u0010\u001a\u00020\u00118BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u000f\u001a\u0004\b\u0012\u0010\u0013R!\u0010\u0015\u001a\u00020\u00168FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\u000f\u0012\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR!\u0010\u001c\u001a\u00020\u001d8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b!\u0010\u000f\u0012\u0004\b\u001e\u0010\u0018\u001a\u0004\b\u001f\u0010 R!\u0010\"\u001a\u00020#8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b'\u0010\u000f\u0012\u0004\b$\u0010\u0018\u001a\u0004\b%\u0010&R\u001b\u0010(\u001a\u00020)8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\u000f\u001a\u0004\b*\u0010+R\u001b\u0010-\u001a\u00020\u00018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b0\u0010\u000f\u001a\u0004\b.\u0010/R\u0012\u00101\u001a\u000602R\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u0012\u00103\u001a\u000604R\u00020\u0000X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u00105\u001a\u000206X\u0082.¢\u0006\u0002\n\u0000R\u001a\u00107\u001a\u000208X\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b9\u0010:\"\u0004\b;\u0010<R$\u0010=\u001a\u00020>8\u0006@\u0006X\u0087.¢\u0006\u0014\n\u0000\u0012\u0004\b?\u0010\u0018\u001a\u0004\b@\u0010A\"\u0004\bB\u0010CR\u001b\u0010D\u001a\u00020E8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bH\u0010\u000f\u001a\u0004\bF\u0010GR\u0010\u0010I\u001a\u0004\u0018\u00010JX\u0082\u000e¢\u0006\u0002\n\u0000R\u000e\u0010K\u001a\u00020LX\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0086\u0001"}, m122960d2 = {"Lcom/expedia/account/AccountView;", "Landroid/widget/FrameLayout;", "Lcom/expedia/account/ViewWithLoadingIndicator;", "Lcom/expedia/account/CreateAccountErrorRecoveryActions;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "toolBar", "Lcom/expedia/android/design/component/UDSToolbar;", "getToolBar", "()Lcom/expedia/android/design/component/UDSToolbar;", "toolBar$delegate", "Lkotlin/Lazy;", "tabs", "Lcom/expedia/android/design/component/UDSTabs;", "getTabs", "()Lcom/expedia/android/design/component/UDSTabs;", "tabs$delegate", "viewPager", "Lcom/expedia/account/SwipeDisabledViewPager;", "getViewPager$annotations", "()V", "getViewPager", "()Lcom/expedia/account/SwipeDisabledViewPager;", "viewPager$delegate", "signInLayout", "Lcom/expedia/account/signin/SignInLayout;", "getSignInLayout$annotations", "getSignInLayout", "()Lcom/expedia/account/signin/SignInLayout;", "signInLayout$delegate", "createAccountLayout", "Lcom/expedia/account/signin/CreateAccountLayout;", "getCreateAccountLayout$annotations", "getCreateAccountLayout", "()Lcom/expedia/account/signin/CreateAccountLayout;", "createAccountLayout$delegate", "facebookLinkAccountsLayout", "Lcom/expedia/account/view/FacebookLinkAccountsLayout;", "getFacebookLinkAccountsLayout", "()Lcom/expedia/account/view/FacebookLinkAccountsLayout;", "facebookLinkAccountsLayout$delegate", "loadingView", "getLoadingView", "()Landroid/widget/FrameLayout;", "loadingView$delegate", "pagerAdapter", "Lcom/expedia/account/AccountView$SignInPagerAdapter;", "tabSelectedListener", "Lcom/expedia/account/AccountView$SignInTabListener;", "brand", "", "viewModel", "Lcom/expedia/account/AccountViewViewModel;", "getViewModel", "()Lcom/expedia/account/AccountViewViewModel;", "setViewModel", "(Lcom/expedia/account/AccountViewViewModel;)V", "config", "Lcom/expedia/account/Config;", "getConfig$annotations", "getConfig", "()Lcom/expedia/account/Config;", "setConfig", "(Lcom/expedia/account/Config;)V", "facebookHelper", "Lcom/expedia/account/util/FacebookHelper;", "getFacebookHelper", "()Lcom/expedia/account/util/FacebookHelper;", "facebookHelper$delegate", "toolbarNavigationListener", "Landroid/view/View$OnClickListener;", "safetyNetClient", "Lcom/google/android/gms/safetynet/SafetyNetClient;", "onFinishInflate", "", "stylize", "requireString", "Landroid/content/res/TypedArray;", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "", "requireColor", "requireDrawable", "Landroid/graphics/drawable/Drawable;", "generateMissingAttributeException", "", "setupConfig", "showFacebookLinkAccountsView", "type", "Lcom/expedia/account/view/FacebookLinkAccountsLayout$SetupType;", "cancelFacebookLinkAccountsView", "isOnSignInPage", "", "otto", "e", "Lcom/expedia/account/util/Events$AccountSignInButtonClicked;", "createHandler", "Lcom/expedia/account/handler/SignInHandler;", "userInfo", "Lcom/expedia/account/AccountView$UserInfo;", "Lcom/expedia/account/util/Events$CreateAccountButtonClicked;", "onSignInWithGoogleButtonClicked", "Lcom/expedia/account/util/Events$SignInWithGoogleButtonClicked;", "Lcom/expedia/account/util/Events$SignInWithFacebookButtonClicked;", "Lcom/expedia/account/util/Events$LinkFromFacebookFired;", "createFacebookHelper", "Lcom/expedia/account/util/Events$ForgotPasswordButtonClicked;", "onAttachedToWindow", "onDetachedFromWindow", "setNavigationOnClickListener", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "onActivityResult", "requestCode", "resultCode", "data", "Landroid/content/Intent;", "showLoading", "cancelLoading", "showSignInPage", "focusEmailAddressField", "focusPasswordField", "focusFirstNameField", "focusLastNameField", "setFooterPosUrls", OTUXParamsKeys.OT_UX_LINKS, "", "callBacks", "Lcom/expedia/account/FooterLayoutUrlCallBacks;", "SignInPagerAdapter", "SignInTabListener", "UserInfo", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public class AccountView extends FrameLayout implements ViewWithLoadingIndicator, CreateAccountErrorRecoveryActions {
    public static final int $stable = 8;
    private String brand;
    public Config config;

    /* renamed from: createAccountLayout$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy createAccountLayout;

    /* renamed from: facebookHelper$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy facebookHelper;

    /* renamed from: facebookLinkAccountsLayout$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy facebookLinkAccountsLayout;

    /* renamed from: loadingView$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy loadingView;

    @NotNull
    private final SignInPagerAdapter pagerAdapter;

    @NotNull
    private final SafetyNetClient safetyNetClient;

    /* renamed from: signInLayout$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy signInLayout;

    @NotNull
    private final SignInTabListener tabSelectedListener;

    /* renamed from: tabs$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy tabs;

    /* renamed from: toolBar$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy toolBar;
    private View.OnClickListener toolbarNavigationListener;
    public AccountViewViewModel viewModel;

    /* renamed from: viewPager$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy viewPager;

    /* compiled from: AccountView.kt */
    @Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\r\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0017\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u000f\u0010\u0018\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0018\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/account/AccountView$SignInPagerAdapter;", "Landroidx/viewpager/widget/a;", "<init>", "(Lcom/expedia/account/AccountView;)V", "", "position", "Lcom/expedia/bookings/androidcommon/signin/AccountTab;", "getAccountTabForPosition", "(I)Lcom/expedia/bookings/androidcommon/signin/AccountTab;", "Landroid/view/View;", "view", "", "targetObject", "", "isViewFromObject", "(Landroid/view/View;Ljava/lang/Object;)Z", "Landroid/view/ViewGroup;", "container", "Landroid/widget/FrameLayout;", "instantiateItem", "(Landroid/view/ViewGroup;I)Landroid/widget/FrameLayout;", "", "getPageTitle", "(I)Ljava/lang/CharSequence;", "getCount", "()I", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public final class SignInPagerAdapter extends AbstractC4845a {

        /* compiled from: AccountView.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        public /* synthetic */ class WhenMappings {
            public static final /* synthetic */ int[] $EnumSwitchMapping$0;

            static {
                int[] iArr = new int[AccountTab.values().length];
                try {
                    iArr[AccountTab.SIGN_IN.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[AccountTab.CREATE_ACCOUNT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                $EnumSwitchMapping$0 = iArr;
            }
        }

        public SignInPagerAdapter() {
        }

        private final AccountTab getAccountTabForPosition(int position) {
            return AccountTab.values()[position];
        }

        @Override // androidx.viewpager.widget.AbstractC4845a
        public int getCount() {
            return AccountTab.values().length;
        }

        @Override // androidx.viewpager.widget.AbstractC4845a
        @NotNull
        public CharSequence getPageTitle(int position) {
            int i14 = WhenMappings.$EnumSwitchMapping$0[getAccountTabForPosition(position).ordinal()];
            if (i14 == 1) {
                String string = AccountView.this.getContext().getString(C9510R.string.acct__Sign_In);
                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                return string;
            }
            if (i14 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            String string2 = AccountView.this.getContext().getString(C9510R.string.acct__create_account_tab_text);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            return string2;
        }

        @Override // androidx.viewpager.widget.AbstractC4845a
        public boolean isViewFromObject(@NotNull View view, @NotNull Object targetObject) {
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(targetObject, "targetObject");
            return Intrinsics.m123810e(targetObject, view);
        }

        @Override // androidx.viewpager.widget.AbstractC4845a
        @NotNull
        public FrameLayout instantiateItem(@NotNull ViewGroup container, int position) {
            Intrinsics.checkNotNullParameter(container, "container");
            int i14 = WhenMappings.$EnumSwitchMapping$0[getAccountTabForPosition(position).ordinal()];
            if (i14 == 1) {
                container.addView(AccountView.this.getSignInLayout());
                return AccountView.this.getSignInLayout();
            }
            if (i14 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            container.addView(AccountView.this.getCreateAccountLayout());
            return AccountView.this.getCreateAccountLayout();
        }
    }

    /* compiled from: AccountView.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0086\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\t\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\t\u0010\bJ\u0017\u0010\n\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\n\u0010\b¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/account/AccountView$SignInTabListener;", "Lcom/google/android/material/tabs/TabLayout$d;", "<init>", "(Lcom/expedia/account/AccountView;)V", "Lcom/google/android/material/tabs/TabLayout$f;", "tab", "", "onTabReselected", "(Lcom/google/android/material/tabs/TabLayout$f;)V", "onTabUnselected", "onTabSelected", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public final class SignInTabListener implements TabLayout.InterfaceC19043d {
        public SignInTabListener() {
        }

        @Override // com.google.android.material.tabs.TabLayout.InterfaceC19042c
        public void onTabReselected(@NotNull TabLayout.C19045f tab) {
            Intrinsics.checkNotNullParameter(tab, "tab");
        }

        @Override // com.google.android.material.tabs.TabLayout.InterfaceC19042c
        public void onTabSelected(@NotNull TabLayout.C19045f tab) {
            Intrinsics.checkNotNullParameter(tab, "tab");
            int iM51697g = tab.m51697g();
            if (iM51697g == AccountTab.SIGN_IN.ordinal()) {
                AccountView.this.getConfig().getAnalyticsListener().signInTabClicked();
            } else if (iM51697g == AccountTab.CREATE_ACCOUNT.ordinal()) {
                AccountView.this.getConfig().getAnalyticsListener().createAccountTabClicked();
            }
        }

        @Override // com.google.android.material.tabs.TabLayout.InterfaceC19042c
        public void onTabUnselected(@NotNull TabLayout.C19045f tab) {
            Intrinsics.checkNotNullParameter(tab, "tab");
        }
    }

    /* compiled from: AccountView.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0005\u0010\u0006J\t\u0010\n\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000b\u001a\u00020\u0003HÆ\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\r\u001a\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0010\u001a\u00020\u0011HÖ\u0001J\t\u0010\u0012\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/account/AccountView$UserInfo;", "", "email", "", "password", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "getEmail", "()Ljava/lang/String;", "getPassword", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class UserInfo {

        @NotNull
        private final String email;

        @NotNull
        private final String password;

        public UserInfo(@NotNull String email, @NotNull String password) {
            Intrinsics.checkNotNullParameter(email, "email");
            Intrinsics.checkNotNullParameter(password, "password");
            this.email = email;
            this.password = password;
        }

        public static /* synthetic */ UserInfo copy$default(UserInfo userInfo, String str, String str2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = userInfo.email;
            }
            if ((i14 & 2) != 0) {
                str2 = userInfo.password;
            }
            return userInfo.copy(str, str2);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getEmail() {
            return this.email;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final String getPassword() {
            return this.password;
        }

        @NotNull
        public final UserInfo copy(@NotNull String email, @NotNull String password) {
            Intrinsics.checkNotNullParameter(email, "email");
            Intrinsics.checkNotNullParameter(password, "password");
            return new UserInfo(email, password);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UserInfo)) {
                return false;
            }
            UserInfo userInfo = (UserInfo) other;
            return Intrinsics.m123810e(this.email, userInfo.email) && Intrinsics.m123810e(this.password, userInfo.password);
        }

        @NotNull
        public final String getEmail() {
            return this.email;
        }

        @NotNull
        public final String getPassword() {
            return this.password;
        }

        public int hashCode() {
            return (this.email.hashCode() * 31) + this.password.hashCode();
        }

        @NotNull
        public String toString() {
            return "UserInfo(email=" + this.email + ", password=" + this.password + ")";
        }
    }

    /* compiled from: AccountView.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[FacebookLinkAccountsLayout.SetupType.values().length];
            try {
                iArr[FacebookLinkAccountsLayout.SetupType.ACCOUNT_NOT_LINKED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[FacebookLinkAccountsLayout.SetupType.ACCOUNT_EXISTING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public AccountView(@NotNull Context context, @NotNull AttributeSet attrs) throws Throwable {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.toolBar = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.account.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AccountView.toolBar_delegate$lambda$0(this.f46548d);
            }
        });
        this.tabs = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.account.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AccountView.tabs_delegate$lambda$1(this.f46549d);
            }
        });
        this.viewPager = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.account.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AccountView.viewPager_delegate$lambda$2(this.f46550d);
            }
        });
        this.signInLayout = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.account.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AccountView.signInLayout_delegate$lambda$3(this.f46552d);
            }
        });
        this.createAccountLayout = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.account.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AccountView.createAccountLayout_delegate$lambda$4(this.f46553d);
            }
        });
        this.facebookLinkAccountsLayout = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.account.g
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AccountView.facebookLinkAccountsLayout_delegate$lambda$5(this.f46554d);
            }
        });
        this.loadingView = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.account.h
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return AccountView.loadingView_delegate$lambda$6(this.f46555d);
            }
        });
        SignInPagerAdapter signInPagerAdapter = new SignInPagerAdapter();
        this.pagerAdapter = signInPagerAdapter;
        SignInTabListener signInTabListener = new SignInTabListener();
        this.tabSelectedListener = signInTabListener;
        this.facebookHelper = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.account.i
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return this.f46577d.createFacebookHelper();
            }
        });
        SafetyNetClient client = SafetyNet.getClient(context);
        Intrinsics.checkNotNullExpressionValue(client, "getClient(...)");
        this.safetyNetClient = client;
        View.inflate(context, C9510R.layout.acct__widget_account_view, this);
        getViewPager().setAdapter(signInPagerAdapter);
        UDSTabs.setupWithViewPager$default(getTabs(), getViewPager(), false, 2, null);
        getTabs().addOnTabSelectedListener(signInTabListener);
        stylize(context, attrs);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CreateAccountLayout createAccountLayout_delegate$lambda$4(AccountView accountView) {
        return (CreateAccountLayout) accountView.findViewById(C9510R.id.account_create_view);
    }

    private final SignInHandler createHandler(UserInfo userInfo) {
        Object systemService = getContext().getSystemService("connectivity");
        Intrinsics.m123813h(systemService, "null cannot be cast to non-null type android.net.ConnectivityManager");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        SystemServiceProvider systemServiceProvider = new SystemServiceProvider(context);
        final C78331a c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        ObserveAppState observeAppState = new ObserveAppState() { // from class: com.expedia.account.AccountView$createHandler$observeAppState$1
            @Override // com.expedia.bookings.androidcommon.app.ObserveAppState, kotlin.jvm.functions.Function0
            public AbstractC80849q<AppState> invoke() {
                return c78331aM246046c;
            }
        };
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        C3747q c3747qM16418c = C3747q.m16418c(getContext());
        Intrinsics.checkNotNullExpressionValue(c3747qM16418c, "from(...)");
        PermissionsCheckProvider permissionsCheckProvider = new PermissionsCheckProvider(context2, observeAppState, c3747qM16418c);
        Context context3 = getContext();
        Intrinsics.checkNotNullExpressionValue(context3, "getContext(...)");
        AndroidSimpleDialogBuilder androidSimpleDialogBuilder = new AndroidSimpleDialogBuilder(context3);
        AndroidNetworkConnectivity androidNetworkConnectivity = new AndroidNetworkConnectivity((ConnectivityManager) systemService, systemServiceProvider, permissionsCheckProvider);
        String email = userInfo.getEmail();
        String password = userInfo.getPassword();
        Context context4 = getContext();
        Intrinsics.m123813h(context4, "null cannot be cast to non-null type android.app.Activity");
        IntentFactory intentFactory = getViewModel().getIntentFactory();
        C19427e gson = getViewModel().getGson();
        MFADialogActivity.Companion companion = MFADialogActivity.INSTANCE;
        SystemEventLogger systemEventLogger = getViewModel().getSystemEventLogger();
        SignInTrackingHandler trackingHandler = getViewModel().getTrackingHandler();
        StringSource stringSource = getViewModel().getStringSource();
        Context context5 = getContext();
        Intrinsics.m123813h(context5, "null cannot be cast to non-null type androidx.fragment.app.FragmentActivity");
        FragmentManager supportFragmentManager = ((FragmentActivity) context5).getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        MFAErrorHandler mFAErrorHandler = new MFAErrorHandler((Activity) context4, intentFactory, gson, companion, androidSimpleDialogBuilder, systemEventLogger, trackingHandler, stringSource, supportFragmentManager, getViewModel().getBrandNameSource(), getViewModel().getUdsDialogBuilder(), getViewModel().getUdsDialogHelperImpl(), getViewModel().getUriProvider());
        C19427e gson2 = getViewModel().getGson();
        SystemEventLogger systemEventLogger2 = getViewModel().getSystemEventLogger();
        SignInTracking signInTracking = getViewModel().getSignInTracking();
        AccountService service = getConfig().getService();
        Intrinsics.checkNotNullExpressionValue(service, "getService(...)");
        AccountSignInListener accountSignInListener = getConfig().getAccountSignInListener();
        Intrinsics.checkNotNullExpressionValue(accountSignInListener, "getAccountSignInListener(...)");
        AnalyticsListener analyticsListener = getConfig().getAnalyticsListener();
        Intrinsics.checkNotNullExpressionValue(analyticsListener, "getAnalyticsListener(...)");
        return new SignInHandler(androidSimpleDialogBuilder, androidNetworkConnectivity, email, password, this, mFAErrorHandler, gson2, systemEventLogger2, signInTracking, service, accountSignInListener, analyticsListener);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FacebookLinkAccountsLayout facebookLinkAccountsLayout_delegate$lambda$5(AccountView accountView) {
        return (FacebookLinkAccountsLayout) accountView.findViewById(C9510R.id.account_facebook_link_accounts_view);
    }

    private final Throwable generateMissingAttributeException(int index) throws Resources.NotFoundException {
        return new RuntimeException(getResources().getResourceName(C9510R.styleable.acct__AccountView[index]) + " is not defined");
    }

    private final FacebookHelper getFacebookHelper() {
        return (FacebookHelper) this.facebookHelper.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final FacebookLinkAccountsLayout getFacebookLinkAccountsLayout() {
        Object value = this.facebookLinkAccountsLayout.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (FacebookLinkAccountsLayout) value;
    }

    private final FrameLayout getLoadingView() {
        Object value = this.loadingView.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (FrameLayout) value;
    }

    private final UDSTabs getTabs() {
        Object value = this.tabs.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (UDSTabs) value;
    }

    private final UDSToolbar getToolBar() {
        Object value = this.toolBar.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (UDSToolbar) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FrameLayout loadingView_delegate$lambda$6(AccountView accountView) {
        return (FrameLayout) accountView.findViewById(C9510R.id.account_loading_view);
    }

    private final int requireColor(TypedArray typedArray, int i14) throws Throwable {
        if (typedArray.hasValue(i14)) {
            return typedArray.getColor(i14, -1);
        }
        throw generateMissingAttributeException(i14);
    }

    private final Drawable requireDrawable(TypedArray typedArray, int i14) throws Throwable {
        Drawable drawable = typedArray.getDrawable(i14);
        if (drawable != null) {
            return drawable;
        }
        throw generateMissingAttributeException(i14);
    }

    private final String requireString(TypedArray typedArray, int i14) throws Throwable {
        String string = typedArray.getString(i14);
        if (string != null) {
            return string;
        }
        throw generateMissingAttributeException(i14);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SignInLayout signInLayout_delegate$lambda$3(AccountView accountView) {
        return (SignInLayout) accountView.findViewById(C9510R.id.account_signin_view);
    }

    @SuppressLint({"CustomViewStyleable"})
    private final void stylize(Context context, AttributeSet attrs) throws Throwable {
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attrs, C9510R.styleable.acct__AccountView);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        this.brand = requireString(typedArrayObtainStyledAttributes, C9510R.styleable.acct__AccountView_acct__brand_string);
        int iRequireColor = requireColor(typedArrayObtainStyledAttributes, C9510R.styleable.acct__AccountView_acct__header_color);
        PorterDuffColorFilter porterDuffColorFilter = new PorterDuffColorFilter(requireColor(typedArrayObtainStyledAttributes, C9510R.styleable.acct__AccountView_acct__header_icon_color), PorterDuff.Mode.SRC_IN);
        Drawable drawableRequireDrawable = requireDrawable(typedArrayObtainStyledAttributes, C9510R.styleable.acct__AccountView_acct__cancel_drawable);
        drawableRequireDrawable.setColorFilter(porterDuffColorFilter);
        getToolBar().setBackgroundColor(iRequireColor);
        getToolBar().setNavIcon(drawableRequireDrawable);
        getToolBar().setElevation(0.0f);
        Drawable drawableRequireDrawable2 = requireDrawable(typedArrayObtainStyledAttributes, C9510R.styleable.acct__AccountView_acct__back_drawable);
        drawableRequireDrawable2.setColorFilter(porterDuffColorFilter);
        getFacebookLinkAccountsLayout().stylizeToolbar(iRequireColor, requireColor(typedArrayObtainStyledAttributes, C9510R.styleable.acct__AccountView_acct__header_title_color), drawableRequireDrawable2);
        FacebookLinkAccountsLayout facebookLinkAccountsLayout = getFacebookLinkAccountsLayout();
        String str = this.brand;
        if (str == null) {
            Intrinsics.m123828w("brand");
            str = null;
        }
        facebookLinkAccountsLayout.setBrand(str);
        typedArrayObtainStyledAttributes.recycle();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UDSTabs tabs_delegate$lambda$1(AccountView accountView) {
        return (UDSTabs) accountView.findViewById(C9510R.id.account_tabs);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UDSToolbar toolBar_delegate$lambda$0(AccountView accountView) {
        return (UDSToolbar) accountView.findViewById(C9510R.id.account_toolbar);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SwipeDisabledViewPager viewPager_delegate$lambda$2(AccountView accountView) {
        return (SwipeDisabledViewPager) accountView.findViewById(C9510R.id.account_viewpager);
    }

    public void cancelFacebookLinkAccountsView() {
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), C9510R.anim.acct__slide_out_right);
        animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.expedia.account.AccountView.cancelFacebookLinkAccountsView.1
            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                AccountView.this.getFacebookLinkAccountsLayout().setVisibility(4);
                AccountView.this.getFacebookLinkAccountsLayout().clearAll();
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
            }
        });
        getFacebookLinkAccountsLayout().startAnimation(animationLoadAnimation);
    }

    @Override // com.expedia.account.ViewWithLoadingIndicator
    public void cancelLoading() {
        getTabs().setTabsEnabled(true);
        getLoadingView().setVisibility(8);
        getSignInLayout().setEnable(true);
        getCreateAccountLayout().setEnable(true);
        getFacebookLinkAccountsLayout().setEnable(true);
        getToolBar().setNavigationOnClickListener(this.toolbarNavigationListener);
    }

    @NotNull
    public FacebookHelper createFacebookHelper() {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        Config config = getConfig();
        String str = this.brand;
        if (str == null) {
            Intrinsics.m123828w("brand");
            str = null;
        }
        return new FacebookHelper(context, config, str, this);
    }

    @Override // com.expedia.account.CreateAccountErrorRecoveryActions
    public void focusEmailAddressField() {
        getCreateAccountLayout().focusEmailAddress();
    }

    @Override // com.expedia.account.CreateAccountErrorRecoveryActions
    public void focusFirstNameField() {
        getCreateAccountLayout().focusFirstName();
    }

    @Override // com.expedia.account.CreateAccountErrorRecoveryActions
    public void focusLastNameField() {
        getCreateAccountLayout().focusLastName();
    }

    @Override // com.expedia.account.CreateAccountErrorRecoveryActions
    public void focusPasswordField() {
        getCreateAccountLayout().focusPassword();
    }

    @NotNull
    public final Config getConfig() {
        Config config = this.config;
        if (config != null) {
            return config;
        }
        Intrinsics.m123828w("config");
        return null;
    }

    @NotNull
    public final CreateAccountLayout getCreateAccountLayout() {
        Object value = this.createAccountLayout.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (CreateAccountLayout) value;
    }

    @NotNull
    public final SignInLayout getSignInLayout() {
        Object value = this.signInLayout.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SignInLayout) value;
    }

    @NotNull
    public final AccountViewViewModel getViewModel() {
        AccountViewViewModel accountViewViewModel = this.viewModel;
        if (accountViewViewModel != null) {
            return accountViewViewModel;
        }
        Intrinsics.m123828w("viewModel");
        return null;
    }

    @NotNull
    public final SwipeDisabledViewPager getViewPager() {
        Object value = this.viewPager.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SwipeDisabledViewPager) value;
    }

    public boolean isOnSignInPage() {
        return getFacebookLinkAccountsLayout().getVisibility() != 0;
    }

    public void onActivityResult(int requestCode, int resultCode, Intent data) {
        getFacebookHelper().onActivityResult(requestCode, resultCode, data);
        if (requestCode != 231 || data == null) {
            return;
        }
        String stringExtra = data.getStringExtra(MFADialogViewModel.PASSWORD);
        if (stringExtra == null) {
            stringExtra = "";
        }
        String stringExtra2 = data.getStringExtra(MFADialogViewModel.EMAIL);
        if (stringExtra2 == null) {
            stringExtra2 = "";
        }
        String stringExtra3 = data.getStringExtra(MFADialogViewModel.CSRFTOKEN);
        if (stringExtra3 == null) {
            stringExtra3 = "";
        }
        String stringExtra4 = data.getStringExtra(MFADialogViewModel.MFA_CODE);
        if (stringExtra4 == null) {
            stringExtra4 = "";
        }
        String stringExtra5 = data.getStringExtra(MFADialogViewModel.RTOKEN);
        createHandler(new UserInfo(stringExtra2, stringExtra)).verify(stringExtra3, stringExtra4, stringExtra5 != null ? stringExtra5 : "");
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() throws IllegalAccessException, IllegalArgumentException {
        super.onAttachedToWindow();
        Events.register(this);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        Events.unregister(this);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        getFacebookLinkAccountsLayout().setNavigationOnClickListener(new View.OnClickListener() { // from class: com.expedia.account.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f46547d.cancelFacebookLinkAccountsView();
            }
        });
    }

    @InterfaceC35457h
    public void onSignInWithGoogleButtonClicked(@NotNull Events.SignInWithGoogleButtonClicked e14) {
        Intrinsics.checkNotNullParameter(e14, "e");
        GoogleSignInOptions googleSignInOptionsBuild = new GoogleSignInOptions.Builder(GoogleSignInOptions.DEFAULT_SIGN_IN).requestIdToken(getConfig().googleClientID).requestEmail().build();
        Intrinsics.checkNotNullExpressionValue(googleSignInOptionsBuild, "build(...)");
        GoogleSignInClient client = GoogleSignIn.getClient(getContext(), googleSignInOptionsBuild);
        Intrinsics.checkNotNullExpressionValue(client, "getClient(...)");
        Intent signInIntent = client.getSignInIntent();
        Intrinsics.checkNotNullExpressionValue(signInIntent, "getSignInIntent(...)");
        Context context = getContext();
        Intrinsics.m123813h(context, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) context).startActivityForResult(signInIntent, AccountLibConstants.GOOGLE_SIGN_IN_REQUEST_CODE);
    }

    @InterfaceC35457h
    public void otto(@NotNull Events.AccountSignInButtonClicked e14) {
        Intrinsics.checkNotNullParameter(e14, "e");
        String email = e14.email;
        Intrinsics.checkNotNullExpressionValue(email, "email");
        String password = e14.password;
        Intrinsics.checkNotNullExpressionValue(password, "password");
        SignInHandler signInHandlerCreateHandler = createHandler(new UserInfo(email, password));
        if (!getConfig().enableRecaptcha) {
            signInHandlerCreateHandler.doSignIn(null);
            Log.m40560i("RECAPTCHA", "Not Enabled -> From Sign In Button Click");
            return;
        }
        Recaptcha recaptcha = Recaptcha.INSTANCE;
        Context context = getContext();
        Intrinsics.m123813h(context, "null cannot be cast to non-null type android.app.Activity");
        SystemEventLogger systemEventLogger = getViewModel().getSystemEventLogger();
        Task<SafetyNetApi.RecaptchaTokenResponse> taskVerifyWithRecaptcha = this.safetyNetClient.verifyWithRecaptcha(getConfig().recaptchaAPIKey);
        Intrinsics.checkNotNullExpressionValue(taskVerifyWithRecaptcha, "verifyWithRecaptcha(...)");
        recaptcha.recaptchaCheck((Activity) context, signInHandlerCreateHandler, systemEventLogger, taskVerifyWithRecaptcha);
    }

    public final void setConfig(@NotNull Config config) {
        Intrinsics.checkNotNullParameter(config, "<set-?>");
        this.config = config;
    }

    public final void setFooterPosUrls(@NotNull Map<String, String> links, @NotNull FooterLayoutUrlCallBacks callBacks) {
        Intrinsics.checkNotNullParameter(links, "links");
        Intrinsics.checkNotNullParameter(callBacks, "callBacks");
        getCreateAccountLayout().setFooterLayoutActionUrls(links, callBacks);
    }

    public final void setNavigationOnClickListener(@NotNull View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.toolbarNavigationListener = listener;
        getToolBar().setNavigationOnClickListener(this.toolbarNavigationListener);
    }

    public final void setViewModel(@NotNull AccountViewViewModel accountViewViewModel) {
        Intrinsics.checkNotNullParameter(accountViewViewModel, "<set-?>");
        this.viewModel = accountViewViewModel;
    }

    public final void setupConfig(@NotNull Config config) {
        Intrinsics.checkNotNullParameter(config, "config");
        setConfig(config);
        getSignInLayout().setupConfig(config);
        getCreateAccountLayout().setupConfig(config);
        CreateAccountLayout createAccountLayout = getCreateAccountLayout();
        boolean z14 = config.showSpamOptIn;
        boolean z15 = config.enableSpamByDefault;
        CharSequence marketingText = config.getMarketingText();
        Intrinsics.checkNotNullExpressionValue(marketingText, "getMarketingText(...)");
        CharSequence termsText = config.getTermsText();
        Intrinsics.checkNotNullExpressionValue(termsText, "getTermsText(...)");
        createAccountLayout.configurePOS(z14, z15, marketingText, termsText, config.isLoyaltyOptional);
        getViewPager().setCurrentItem(config.getInitialTab().ordinal());
        if (config.getShouldShowLastNameFirst()) {
            getCreateAccountLayout().showLastNameBeforeFirstName();
        }
        getCreateAccountLayout().setViewModel(getViewModel().getCreateAccountLayoutViewModel());
    }

    public final void showFacebookLinkAccountsView(@NotNull FacebookLinkAccountsLayout.SetupType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        int i14 = WhenMappings.$EnumSwitchMapping$0[type.ordinal()];
        if (i14 == 1) {
            getFacebookLinkAccountsLayout().setupForAccountNotLinked();
        } else {
            if (i14 != 2) {
                throw new NoWhenBranchMatchedException();
            }
            getFacebookLinkAccountsLayout().setupForAccountExisting();
        }
        getFacebookLinkAccountsLayout().setVisibility(0);
        getFacebookLinkAccountsLayout().startAnimation(AnimationUtils.loadAnimation(getContext(), C9510R.anim.acct__slide_in_right));
    }

    @Override // com.expedia.account.ViewWithLoadingIndicator
    public void showLoading() {
        getTabs().setTabsEnabled(false);
        getLoadingView().setVisibility(0);
        getSignInLayout().setEnable(false);
        getCreateAccountLayout().setEnable(false);
        getFacebookLinkAccountsLayout().setEnable(false);
        getToolBar().setNavigationOnClickListener(null);
    }

    @Override // com.expedia.account.CreateAccountErrorRecoveryActions
    public void showSignInPage() throws Resources.NotFoundException {
        getViewPager().setCurrentItem(AccountTab.SIGN_IN.ordinal());
    }

    @InterfaceC35457h
    public void otto(@NotNull Events.CreateAccountButtonClicked e14) {
        String str;
        Intrinsics.checkNotNullParameter(e14, "e");
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        AndroidSimpleDialogBuilder androidSimpleDialogBuilder = new AndroidSimpleDialogBuilder(context);
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        AndroidStringSource androidStringSource = new AndroidStringSource(context2);
        Config config = getConfig();
        String str2 = this.brand;
        if (str2 == null) {
            Intrinsics.m123828w("brand");
            str = null;
        } else {
            str = str2;
        }
        CreateAccountHandler createAccountHandler = new CreateAccountHandler(androidSimpleDialogBuilder, androidStringSource, config, str, this, this);
        if (getConfig().enableRecaptcha) {
            Recaptcha recaptcha = Recaptcha.INSTANCE;
            Context context3 = getContext();
            Intrinsics.m123813h(context3, "null cannot be cast to non-null type android.app.Activity");
            SystemEventLogger systemEventLogger = getViewModel().getSystemEventLogger();
            Task<SafetyNetApi.RecaptchaTokenResponse> taskVerifyWithRecaptcha = this.safetyNetClient.verifyWithRecaptcha(getConfig().recaptchaAPIKey);
            Intrinsics.checkNotNullExpressionValue(taskVerifyWithRecaptcha, "verifyWithRecaptcha(...)");
            recaptcha.recaptchaCheck((Activity) context3, createAccountHandler, systemEventLogger, taskVerifyWithRecaptcha);
            return;
        }
        createAccountHandler.doCreateAccount(null);
        Log.m40560i("RECAPTCHA", "Not Enabled -> From TOS Button Click");
    }

    @InterfaceC35457h
    public void otto(@NotNull Events.SignInWithFacebookButtonClicked e14) {
        Intrinsics.checkNotNullParameter(e14, "e");
        Utils.hideKeyboard(this);
        FacebookHelper facebookHelper = getFacebookHelper();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        facebookHelper.doFacebookLogin(context);
    }

    public static /* synthetic */ void getConfig$annotations() {
    }

    public static /* synthetic */ void getCreateAccountLayout$annotations() {
    }

    public static /* synthetic */ void getSignInLayout$annotations() {
    }

    public static /* synthetic */ void getViewPager$annotations() {
    }

    @InterfaceC35457h
    public void otto(@NotNull Events.LinkFromFacebookFired e14) {
        Intrinsics.checkNotNullParameter(e14, "e");
        showLoading();
        FacebookHelper facebookHelper = getFacebookHelper();
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        facebookHelper.onLinkClicked(context);
        Utils.hideKeyboard(this);
    }

    @InterfaceC35457h
    public void otto(@NotNull Events.ForgotPasswordButtonClicked e14) {
        Intrinsics.checkNotNullParameter(e14, "e");
        AccountSignInListener accountSignInListener = getConfig().getAccountSignInListener();
        if (accountSignInListener != null) {
            accountSignInListener.onForgotPassword();
        }
    }
}
