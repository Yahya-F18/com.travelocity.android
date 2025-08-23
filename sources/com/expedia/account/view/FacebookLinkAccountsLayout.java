package com.expedia.account.view;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.KeyEvent;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.expedia.account.C9510R;
import com.expedia.account.data.C9515Db;
import com.expedia.account.data.PartialUser;
import com.expedia.account.input.rules.ExpediaEmailInputRule;
import com.expedia.account.input.rules.ExpediaPasswordSignInInputRule;
import com.expedia.account.singlepage.SinglePageInputTextPresenter;
import com.expedia.account.util.CombiningFakeObservable;
import com.expedia.account.util.Events;
import com.expedia.account.util.Utils;
import com.expedia.account.view.FacebookLinkAccountsLayout;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.bookings.androidcommon.utils.stringFetcher.HtmlCompat;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vt3.C78331a;

/* compiled from: FacebookLinkAccountsLayout.kt */
@Metadata(m122959d1 = {"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0007\u0018\u00002\u00020\u0001:\u0001NB\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0014¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\f\u001a\u00020\bH\u0014¢\u0006\u0004\b\f\u0010\nJ\u000f\u0010\r\u001a\u00020\bH\u0014¢\u0006\u0004\b\r\u0010\nJ\r\u0010\u000e\u001a\u00020\b¢\u0006\u0004\b\u000e\u0010\nJ\r\u0010\u000f\u001a\u00020\b¢\u0006\u0004\b\u000f\u0010\nJ\r\u0010\u0010\u001a\u00020\b¢\u0006\u0004\b\u0010\u0010\nJ\u0015\u0010\u0013\u001a\u00020\b2\u0006\u0010\u0012\u001a\u00020\u0011¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u001a\u001a\u00020\b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0019\u001a\u00020\u0018¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001e\u001a\u00020\b2\u0006\u0010\u001d\u001a\u00020\u001c¢\u0006\u0004\b\u001e\u0010\u001fR\u001b\u0010%\u001a\u00020 8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001b\u0010*\u001a\u00020&8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\"\u001a\u0004\b(\u0010)R\u001b\u0010/\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b,\u0010\"\u001a\u0004\b-\u0010.R!\u00103\u001a\u00020+8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b0\u0010\"\u0012\u0004\b2\u0010\n\u001a\u0004\b1\u0010.R\u001b\u00108\u001a\u0002048BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b5\u0010\"\u001a\u0004\b6\u00107R\u001b\u0010=\u001a\u0002098BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b:\u0010\"\u001a\u0004\b;\u0010<R$\u0010?\u001a\u0004\u0018\u00010>8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b?\u0010@\u001a\u0004\bA\u0010B\"\u0004\bC\u0010DR\u0014\u0010F\u001a\u00020E8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bF\u0010GR\"\u0010J\u001a\u0010\u0012\f\u0012\n I*\u0004\u0018\u00010\u001c0\u001c0H8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\bJ\u0010KR\u0018\u0010L\u001a\u0004\u0018\u00010\u00118\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\bL\u0010M¨\u0006O"}, m122960d2 = {"Lcom/expedia/account/view/FacebookLinkAccountsLayout;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "storeDataInNewUser", "()V", "onFinishInflate", "onAttachedToWindow", "onDetachedFromWindow", "setupForAccountNotLinked", "setupForAccountExisting", "clearAll", "Landroid/view/View$OnClickListener;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "setNavigationOnClickListener", "(Landroid/view/View$OnClickListener;)V", "", "backgroundColor", "titleColor", "Landroid/graphics/drawable/Drawable;", "navigationIcon", "stylizeToolbar", "(IILandroid/graphics/drawable/Drawable;)V", "", "enable", "setEnable", "(Z)V", "Lcom/expedia/android/design/component/UDSToolbar;", "toolbar$delegate", "Lkotlin/Lazy;", "getToolbar", "()Lcom/expedia/android/design/component/UDSToolbar;", "toolbar", "Landroid/widget/TextView;", "message$delegate", "getMessage", "()Landroid/widget/TextView;", GrowthMobileProviderImpl.MESSAGE, "Lcom/expedia/account/singlepage/SinglePageInputTextPresenter;", "email$delegate", "getEmail", "()Lcom/expedia/account/singlepage/SinglePageInputTextPresenter;", "email", "password$delegate", "getPassword", "getPassword$annotations", "password", "Landroid/view/View;", "forgotPassword$delegate", "getForgotPassword", "()Landroid/view/View;", "forgotPassword", "Landroid/widget/Button;", "linkAccountsButton$delegate", "getLinkAccountsButton", "()Landroid/widget/Button;", "linkAccountsButton", "", "brand", "Ljava/lang/String;", "getBrand", "()Ljava/lang/String;", "setBrand", "(Ljava/lang/String;)V", "Lcom/expedia/account/util/CombiningFakeObservable;", "validationObservable", "Lcom/expedia/account/util/CombiningFakeObservable;", "Lvt3/a;", "kotlin.jvm.PlatformType", "allTextValidSubject", "Lvt3/a;", "toolbarNavigationOnClickListener", "Landroid/view/View$OnClickListener;", "SetupType", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class FacebookLinkAccountsLayout extends LinearLayout {
    public static final int $stable = 8;

    @NotNull
    private final C78331a<Boolean> allTextValidSubject;
    private String brand;

    /* renamed from: email$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy email;

    /* renamed from: forgotPassword$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy forgotPassword;

    /* renamed from: linkAccountsButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy linkAccountsButton;

    /* renamed from: message$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy message;

    /* renamed from: password$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy password;

    /* renamed from: toolbar$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy toolbar;
    private View.OnClickListener toolbarNavigationOnClickListener;

    @NotNull
    private final CombiningFakeObservable validationObservable;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: FacebookLinkAccountsLayout.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0005\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005¨\u0006\u0006"}, m122960d2 = {"Lcom/expedia/account/view/FacebookLinkAccountsLayout$SetupType;", "", "<init>", "(Ljava/lang/String;I)V", "ACCOUNT_NOT_LINKED", "ACCOUNT_EXISTING", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class SetupType {
        private static final /* synthetic */ EnumEntries $ENTRIES;
        private static final /* synthetic */ SetupType[] $VALUES;
        public static final SetupType ACCOUNT_NOT_LINKED = new SetupType("ACCOUNT_NOT_LINKED", 0);
        public static final SetupType ACCOUNT_EXISTING = new SetupType("ACCOUNT_EXISTING", 1);

        private static final /* synthetic */ SetupType[] $values() {
            return new SetupType[]{ACCOUNT_NOT_LINKED, ACCOUNT_EXISTING};
        }

        static {
            SetupType[] setupTypeArr$values = $values();
            $VALUES = setupTypeArr$values;
            $ENTRIES = EnumEntriesKt.m123683a(setupTypeArr$values);
        }

        private SetupType(String str, int i14) {
        }

        @NotNull
        public static EnumEntries<SetupType> getEntries() {
            return $ENTRIES;
        }

        public static SetupType valueOf(String str) {
            return (SetupType) Enum.valueOf(SetupType.class, str);
        }

        public static SetupType[] values() {
            return (SetupType[]) $VALUES.clone();
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FacebookLinkAccountsLayout(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.toolbar = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: h53.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FacebookLinkAccountsLayout.toolbar_delegate$lambda$0(this.f117741d);
            }
        });
        this.message = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: h53.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FacebookLinkAccountsLayout.message_delegate$lambda$1(this.f117742d);
            }
        });
        this.email = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: h53.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FacebookLinkAccountsLayout.email_delegate$lambda$2(this.f117743d);
            }
        });
        this.password = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: h53.d
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FacebookLinkAccountsLayout.password_delegate$lambda$3(this.f117744d);
            }
        });
        this.forgotPassword = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: h53.e
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FacebookLinkAccountsLayout.forgotPassword_delegate$lambda$4(this.f117745d);
            }
        });
        this.linkAccountsButton = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: h53.f
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return FacebookLinkAccountsLayout.linkAccountsButton_delegate$lambda$5(this.f117746d);
            }
        });
        CombiningFakeObservable combiningFakeObservable = new CombiningFakeObservable();
        this.validationObservable = combiningFakeObservable;
        C78331a<Boolean> c78331aM246046c = C78331a.m246046c();
        Intrinsics.checkNotNullExpressionValue(c78331aM246046c, "create(...)");
        this.allTextValidSubject = c78331aM246046c;
        View.inflate(context, C9510R.layout.acct__widget_facebook_link_accounts, this);
        setOrientation(1);
        combiningFakeObservable.addSource(getEmail().getStatusObservable());
        combiningFakeObservable.addSource(getPassword().getStatusObservable());
        getPassword().isPasswordVisibilityToggleEnabled(true);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SinglePageInputTextPresenter email_delegate$lambda$2(FacebookLinkAccountsLayout facebookLinkAccountsLayout) {
        return (SinglePageInputTextPresenter) facebookLinkAccountsLayout.findViewById(C9510R.id.facebook_email_address);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final View forgotPassword_delegate$lambda$4(FacebookLinkAccountsLayout facebookLinkAccountsLayout) {
        return facebookLinkAccountsLayout.findViewById(C9510R.id.facebook_forgot_password);
    }

    private final SinglePageInputTextPresenter getEmail() {
        Object value = this.email.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SinglePageInputTextPresenter) value;
    }

    private final View getForgotPassword() {
        Object value = this.forgotPassword.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (View) value;
    }

    private final Button getLinkAccountsButton() {
        Object value = this.linkAccountsButton.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (Button) value;
    }

    private final TextView getMessage() {
        Object value = this.message.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final UDSToolbar getToolbar() {
        Object value = this.toolbar.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (UDSToolbar) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Button linkAccountsButton_delegate$lambda$5(FacebookLinkAccountsLayout facebookLinkAccountsLayout) {
        return (Button) facebookLinkAccountsLayout.findViewById(C9510R.id.facebook_link_accounts_button);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView message_delegate$lambda$1(FacebookLinkAccountsLayout facebookLinkAccountsLayout) {
        return (TextView) facebookLinkAccountsLayout.findViewById(C9510R.id.facebook_header_message);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final boolean onFinishInflate$lambda$6(FacebookLinkAccountsLayout facebookLinkAccountsLayout, TextView textView, int i14, KeyEvent keyEvent) {
        if (i14 != 5 && i14 != 6) {
            return false;
        }
        facebookLinkAccountsLayout.getPassword().doneCheck();
        return false;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onFinishInflate$lambda$7(View view) {
        Events.post(new Events.ForgotPasswordButtonClicked());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onFinishInflate$lambda$8(FacebookLinkAccountsLayout facebookLinkAccountsLayout, View view) {
        if (Intrinsics.m123810e(facebookLinkAccountsLayout.allTextValidSubject.m246049e(), Boolean.TRUE)) {
            facebookLinkAccountsLayout.storeDataInNewUser();
            Events.post(new Events.LinkFromFacebookFired());
        } else {
            facebookLinkAccountsLayout.getEmail().forceCheckWithFocus(false);
            facebookLinkAccountsLayout.getPassword().forceCheckWithFocus(false);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SinglePageInputTextPresenter password_delegate$lambda$3(FacebookLinkAccountsLayout facebookLinkAccountsLayout) {
        return (SinglePageInputTextPresenter) facebookLinkAccountsLayout.findViewById(C9510R.id.facebook_password);
    }

    private final void storeDataInNewUser() {
        C9515Db.getNewUser().email = getEmail().getText();
        C9515Db.getNewUser().password = getPassword().getText();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UDSToolbar toolbar_delegate$lambda$0(FacebookLinkAccountsLayout facebookLinkAccountsLayout) {
        return (UDSToolbar) facebookLinkAccountsLayout.findViewById(C9510R.id.facebook_toolbar);
    }

    public final void clearAll() {
        getEmail().setText("");
        getPassword().setText("");
    }

    public final String getBrand() {
        return this.brand;
    }

    @NotNull
    public final SinglePageInputTextPresenter getPassword() {
        Object value = this.password.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SinglePageInputTextPresenter) value;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        this.validationObservable.subscribe(this.allTextValidSubject);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.validationObservable.unsubscribe(this.allTextValidSubject);
        super.onDetachedFromWindow();
    }

    @Override // android.view.View
    public void onFinishInflate() {
        super.onFinishInflate();
        getEmail().setValidator(new ExpediaEmailInputRule());
        getPassword().setValidator(new ExpediaPasswordSignInInputRule());
        getPassword().setOnEditorActionListener(new TextView.OnEditorActionListener() { // from class: h53.g
            @Override // android.widget.TextView.OnEditorActionListener
            public final boolean onEditorAction(TextView textView, int i14, KeyEvent keyEvent) {
                return FacebookLinkAccountsLayout.onFinishInflate$lambda$6(this.f117747a, textView, i14, keyEvent);
            }
        });
        getForgotPassword().setOnClickListener(new View.OnClickListener() { // from class: h53.h
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FacebookLinkAccountsLayout.onFinishInflate$lambda$7(view);
            }
        });
        getLinkAccountsButton().setOnClickListener(new View.OnClickListener() { // from class: h53.i
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FacebookLinkAccountsLayout.onFinishInflate$lambda$8(this.f117748d, view);
            }
        });
    }

    public final void setBrand(String str) {
        this.brand = str;
    }

    public final void setEnable(boolean enable) {
        getEmail().setEnabled(enable);
        getPassword().setEnabled(enable);
        getPassword().isPasswordVisibilityToggleEnabled(enable);
        getForgotPassword().setEnabled(enable);
        getLinkAccountsButton().setEnabled(enable);
        getToolbar().setNavigationOnClickListener(enable ? this.toolbarNavigationOnClickListener : null);
    }

    public final void setNavigationOnClickListener(@NotNull View.OnClickListener listener) {
        Intrinsics.checkNotNullParameter(listener, "listener");
        this.toolbarNavigationOnClickListener = listener;
        getToolbar().setNavigationOnClickListener(listener);
    }

    public final void setupForAccountExisting() {
        PartialUser newUser = C9515Db.getNewUser();
        getMessage().setText(HtmlCompat.INSTANCE.fromHtml(Utils.obtainBrandedPhrase(getContext(), C9510R.string.acct__fb_weve_found_your_account, this.brand).m113662l("email_address", newUser.email).m113657b().toString()));
        getEmail().setText(newUser.email);
        getEmail().setEnabled(false);
        getEmail().setVisibility(0);
        getPassword().setVisibility(0);
        getPassword().requestFocus(true);
    }

    public final void setupForAccountNotLinked() {
        getMessage().setText(Utils.obtainBrandedPhrase(getContext(), C9510R.string.acct__fb_enter_your_brand_credentials, this.brand).m113657b());
        PartialUser newUser = C9515Db.getNewUser();
        newUser.email = "";
        getEmail().setText(newUser.email);
        getEmail().setEnabled(true);
        getEmail().setVisibility(0);
        getEmail().requestFocus(true);
        getPassword().setVisibility(0);
    }

    public final void stylizeToolbar(int backgroundColor, int titleColor, @NotNull Drawable navigationIcon) {
        Intrinsics.checkNotNullParameter(navigationIcon, "navigationIcon");
        getToolbar().setBackgroundColor(backgroundColor);
        getToolbar().setTitleTextColor(titleColor);
        getToolbar().setNavigationIcon(navigationIcon);
    }

    public static /* synthetic */ void getPassword$annotations() {
    }
}
