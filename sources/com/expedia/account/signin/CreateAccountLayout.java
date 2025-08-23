package com.expedia.account.signin;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.Spannable;
import android.text.method.LinkMovementMethod;
import android.text.style.ClickableSpan;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.ScrollView;
import android.widget.TextView;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.p019ui.platform.ComposeView;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.widget.ConstraintLayout;
import cd3.AbstractC7990d;
import cd3.EnumC7989c;
import com.expedia.account.C9510R;
import com.expedia.account.Config;
import com.expedia.account.FooterLayoutUrlCallBacks;
import com.expedia.account.data.C9515Db;
import com.expedia.account.data.PartialUser;
import com.expedia.account.signin.CreateAccountLayout;
import com.expedia.account.signin.viewmodel.CreateAccountLayoutViewModel;
import com.expedia.account.singlepage.SinglePageEmailNamePasswordLayout;
import com.expedia.account.util.Events;
import com.expedia.android.design.component.UDSButton;
import com.expedia.android.design.extensions.ViewExtensionsKt;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.extensions.ObservableOld;
import com.expedia.bookings.util.NotNullObservableProperty;
import com.expedia.bookings.utils.Constants;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.views.EGDSLink;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import io.ably.lib.transport.Defaults;
import java.util.Map;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import md3.AbstractC52073a;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;
import p607t1.C71330i;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import vt3.C78331a;
import xs3.C83961b;
import za3.C87005e;
import zs3.InterfaceC88517g;

/* compiled from: CreateAccountLayout.kt */
@Metadata(m122959d1 = {"\u0000º\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\r\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010%\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010$\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\nJ\u0017\u0010\u000e\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\fH\u0002¢\u0006\u0004\b\u000e\u0010\u000fJ\u0017\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0011\u001a\u00020\u0010H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0015\u001a\u00020\u0014H\u0002¢\u0006\u0004\b\u0017\u0010\u0018J\u000f\u0010\u0019\u001a\u00020\bH\u0002¢\u0006\u0004\b\u0019\u0010\nJ\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\b0\u001aH\u0007¢\u0006\u0004\b\u001b\u0010\u001cJ\u0017\u0010 \u001a\u00020\b2\u0006\u0010\u0015\u001a\u00020\u001dH\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010!\u001a\u00020\bH\u0014¢\u0006\u0004\b!\u0010\nJ5\u0010'\u001a\u00020\b2\u0006\u0010\"\u001a\u00020\u00162\u0006\u0010#\u001a\u00020\u00162\u0006\u0010$\u001a\u00020\u00142\u0006\u0010%\u001a\u00020\u00142\u0006\u0010&\u001a\u00020\u0016¢\u0006\u0004\b'\u0010(J\r\u0010)\u001a\u00020\b¢\u0006\u0004\b)\u0010\nJ\r\u0010*\u001a\u00020\b¢\u0006\u0004\b*\u0010\nJ\r\u0010+\u001a\u00020\b¢\u0006\u0004\b+\u0010\nJ\r\u0010,\u001a\u00020\b¢\u0006\u0004\b,\u0010\nJ\u0015\u0010.\u001a\u00020\b2\u0006\u0010-\u001a\u00020\u0016¢\u0006\u0004\b.\u0010/J\r\u00100\u001a\u00020\b¢\u0006\u0004\b0\u0010\nJ\u0015\u00103\u001a\u00020\b2\u0006\u00102\u001a\u000201¢\u0006\u0004\b3\u00104J\r\u00105\u001a\u00020\b¢\u0006\u0004\b5\u0010\nJ)\u0010:\u001a\u00020\b2\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d062\u0006\u00109\u001a\u000208¢\u0006\u0004\b:\u0010;R\u001b\u0010A\u001a\u00020<8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b?\u0010@R!\u0010F\u001a\u00020\f8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\bB\u0010>\u0012\u0004\bE\u0010\n\u001a\u0004\bC\u0010DR!\u0010K\u001a\u00020\u00108FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\bG\u0010>\u0012\u0004\bJ\u0010\n\u001a\u0004\bH\u0010IR\u001b\u0010P\u001a\u00020L8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bM\u0010>\u001a\u0004\bN\u0010OR\u001b\u0010U\u001a\u00020Q8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bR\u0010>\u001a\u0004\bS\u0010TR\u001b\u0010X\u001a\u00020Q8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bV\u0010>\u001a\u0004\bW\u0010TR!\u0010^\u001a\u00020Y8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\bZ\u0010>\u0012\u0004\b]\u0010\n\u001a\u0004\b[\u0010\\R!\u0010d\u001a\u00020_8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b`\u0010>\u0012\u0004\bc\u0010\n\u001a\u0004\ba\u0010bR!\u0010h\u001a\u00020_8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\be\u0010>\u0012\u0004\bg\u0010\n\u001a\u0004\bf\u0010bR!\u0010l\u001a\u00020_8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\bi\u0010>\u0012\u0004\bk\u0010\n\u001a\u0004\bj\u0010bR.\u0010n\u001a\u000e\u0012\u0004\u0012\u00020\u001d\u0012\u0004\u0012\u00020\u001d0m8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\bn\u0010o\u001a\u0004\bp\u0010q\"\u0004\br\u0010sR!\u0010y\u001a\u00020t8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\bu\u0010>\u0012\u0004\bx\u0010\n\u001a\u0004\bv\u0010wR!\u0010\u007f\u001a\u00020z8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b{\u0010>\u0012\u0004\b~\u0010\n\u001a\u0004\b|\u0010}R(\u0010\u0080\u0001\u001a\u00020\u00168\u0006@\u0006X\u0086\u000e¢\u0006\u0017\n\u0006\b\u0080\u0001\u0010\u0081\u0001\u001a\u0006\b\u0080\u0001\u0010\u0082\u0001\"\u0005\b\u0083\u0001\u0010/R'\u00109\u001a\u0002088\u0006@\u0006X\u0086.¢\u0006\u0017\n\u0005\b9\u0010\u0084\u0001\u001a\u0006\b\u0085\u0001\u0010\u0086\u0001\"\u0006\b\u0087\u0001\u0010\u0088\u0001R-\u00102\u001a\u0002018\u0006@\u0006X\u0087.¢\u0006\u001d\n\u0005\b2\u0010\u0089\u0001\u0012\u0005\b\u008d\u0001\u0010\n\u001a\u0006\b\u008a\u0001\u0010\u008b\u0001\"\u0005\b\u008c\u0001\u00104R1\u0010\u008f\u0001\u001a\u00030\u008e\u00018\u0006@\u0006X\u0087\u000e¢\u0006\u001f\n\u0006\b\u008f\u0001\u0010\u0090\u0001\u0012\u0005\b\u0095\u0001\u0010\n\u001a\u0006\b\u0091\u0001\u0010\u0092\u0001\"\u0006\b\u0093\u0001\u0010\u0094\u0001R5\u0010\u009e\u0001\u001a\u00030\u0096\u00012\b\u0010\u0097\u0001\u001a\u00030\u0096\u00018F@FX\u0086\u008e\u0002¢\u0006\u0018\n\u0006\b\u0098\u0001\u0010\u0099\u0001\u001a\u0006\b\u009a\u0001\u0010\u009b\u0001\"\u0006\b\u009c\u0001\u0010\u009d\u0001R\u0018\u0010 \u0001\u001a\u00030\u009f\u00018\u0002X\u0082\u0004¢\u0006\b\n\u0006\b \u0001\u0010¡\u0001¨\u0006¢\u0001"}, m122960d2 = {"Lcom/expedia/account/signin/CreateAccountLayout;", "Landroid/widget/ScrollView;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "onFooterLayoutClickListeners", "()V", "showEGDSCenteredSheet", "Landroid/widget/LinearLayout;", "checkboxContainer", "refreshCheckboxContentDesc", "(Landroid/widget/LinearLayout;)V", "Landroid/widget/CheckBox;", Defaults.ABLY_VERSION_PARAM, "refreshCheckboxColor", "(Landroid/widget/CheckBox;)V", "", TextNodeElement.JSON_PROPERTY_TEXT, "", "containsLinks", "(Ljava/lang/CharSequence;)Z", "storeDataInNewUser", "Lkotlin/Function0;", "centeredSheet", "(Landroidx/compose/runtime/a;I)Lkotlin/jvm/functions/Function2;", "", "ExampleSheetContent$AccountLib_release", "(Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "ExampleSheetContent", "onDetachedFromWindow", "showSpamOptIn", "enableSpamByDefault", "marketingText", "newTermsText", "isLoyaltyOptional", "configurePOS", "(ZZLjava/lang/CharSequence;Ljava/lang/CharSequence;Z)V", "focusEmailAddress", "focusFirstName", "focusLastName", "focusPassword", "enable", "setEnable", "(Z)V", "showLastNameBeforeFirstName", "Lcom/expedia/account/Config;", "config", "setupConfig", "(Lcom/expedia/account/Config;)V", "setUpViews", "", OTUXParamsKeys.OT_UX_LINKS, "Lcom/expedia/account/FooterLayoutUrlCallBacks;", "callBacks", "setFooterLayoutActionUrls", "(Ljava/util/Map;Lcom/expedia/account/FooterLayoutUrlCallBacks;)V", "Lcom/expedia/account/singlepage/SinglePageEmailNamePasswordLayout;", "emailNamePasswordLayout$delegate", "Lkotlin/Lazy;", "getEmailNamePasswordLayout", "()Lcom/expedia/account/singlepage/SinglePageEmailNamePasswordLayout;", "emailNamePasswordLayout", "spamCheckboxLayout$delegate", "getSpamCheckboxLayout", "()Landroid/widget/LinearLayout;", "getSpamCheckboxLayout$annotations", "spamCheckboxLayout", "spamCheckbox$delegate", "getSpamCheckbox", "()Landroid/widget/CheckBox;", "getSpamCheckbox$annotations", "spamCheckbox", "Lcom/expedia/account/signin/CreateAccountConsentView;", "createAccountConsentView$delegate", "getCreateAccountConsentView", "()Lcom/expedia/account/signin/CreateAccountConsentView;", "createAccountConsentView", "Landroid/widget/TextView;", "spamOptInText$delegate", "getSpamOptInText", "()Landroid/widget/TextView;", "spamOptInText", "termsTextView$delegate", "getTermsTextView", "termsTextView", "Lcom/expedia/android/design/component/UDSButton;", "createAccountButton$delegate", "getCreateAccountButton", "()Lcom/expedia/android/design/component/UDSButton;", "getCreateAccountButton$annotations", "createAccountButton", "Lcom/expediagroup/egds/components/core/views/EGDSLink;", "contactUsEGDSLInk$delegate", "getContactUsEGDSLInk", "()Lcom/expediagroup/egds/components/core/views/EGDSLink;", "getContactUsEGDSLInk$annotations", "contactUsEGDSLInk", "expediaIncEGDSLink$delegate", "getExpediaIncEGDSLink", "getExpediaIncEGDSLink$annotations", "expediaIncEGDSLink", "deleteData$delegate", "getDeleteData", "getDeleteData$annotations", "deleteData", "", "footerLinks", "Ljava/util/Map;", "getFooterLinks", "()Ljava/util/Map;", "setFooterLinks", "(Ljava/util/Map;)V", "Landroid/widget/FrameLayout;", "centeredSheetComposeViewContainer$delegate", "getCenteredSheetComposeViewContainer", "()Landroid/widget/FrameLayout;", "getCenteredSheetComposeViewContainer$annotations", "centeredSheetComposeViewContainer", "Landroidx/constraintlayout/widget/ConstraintLayout;", "parentFooterLayout$delegate", "getParentFooterLayout", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "getParentFooterLayout$annotations", "parentFooterLayout", "isEGDSCenteredSheetVisible", "Z", "()Z", "setEGDSCenteredSheetVisible", "Lcom/expedia/account/FooterLayoutUrlCallBacks;", "getCallBacks", "()Lcom/expedia/account/FooterLayoutUrlCallBacks;", "setCallBacks", "(Lcom/expedia/account/FooterLayoutUrlCallBacks;)V", "Lcom/expedia/account/Config;", "getConfig", "()Lcom/expedia/account/Config;", "setConfig", "getConfig$annotations", "Landroidx/compose/ui/platform/ComposeView;", "composeView", "Landroidx/compose/ui/platform/ComposeView;", "getComposeView", "()Landroidx/compose/ui/platform/ComposeView;", "setComposeView", "(Landroidx/compose/ui/platform/ComposeView;)V", "getComposeView$annotations", "Lcom/expedia/account/signin/viewmodel/CreateAccountLayoutViewModel;", "<set-?>", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "getViewModel", "()Lcom/expedia/account/signin/viewmodel/CreateAccountLayoutViewModel;", "setViewModel", "(Lcom/expedia/account/signin/viewmodel/CreateAccountLayoutViewModel;)V", "viewModel", "Lxs3/b;", "compositeDisposable", "Lxs3/b;", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class CreateAccountLayout extends ScrollView {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123844h(new MutablePropertyReference1Impl(CreateAccountLayout.class, "viewModel", "getViewModel()Lcom/expedia/account/signin/viewmodel/CreateAccountLayoutViewModel;", 0))};
    public static final int $stable = 8;
    public FooterLayoutUrlCallBacks callBacks;

    /* renamed from: centeredSheetComposeViewContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy centeredSheetComposeViewContainer;

    @NotNull
    private ComposeView composeView;

    @NotNull
    private final C83961b compositeDisposable;
    public Config config;

    /* renamed from: contactUsEGDSLInk$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy contactUsEGDSLInk;

    /* renamed from: createAccountButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy createAccountButton;

    /* renamed from: createAccountConsentView$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy createAccountConsentView;

    /* renamed from: deleteData$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy deleteData;

    /* renamed from: emailNamePasswordLayout$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy emailNamePasswordLayout;

    /* renamed from: expediaIncEGDSLink$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy expediaIncEGDSLink;
    public Map<String, String> footerLinks;
    private boolean isEGDSCenteredSheetVisible;

    /* renamed from: parentFooterLayout$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy parentFooterLayout;

    /* renamed from: spamCheckbox$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy spamCheckbox;

    /* renamed from: spamCheckboxLayout$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy spamCheckboxLayout;

    /* renamed from: spamOptInText$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy spamOptInText;

    /* renamed from: termsTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy termsTextView;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* compiled from: CreateAccountLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.account.signin.CreateAccountLayout$centeredSheet$1 */
    public static final class C95501 implements Function2<InterfaceC3048a, Integer, Unit> {
        public C95501() {
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(CreateAccountLayout createAccountLayout) {
            createAccountLayout.setEGDSCenteredSheetVisible(false);
            createAccountLayout.showEGDSCenteredSheet();
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2110692055, i14, -1, "com.expedia.account.signin.CreateAccountLayout.centeredSheet.<anonymous> (CreateAccountLayout.kt:185)");
            }
            EnumC7989c enumC7989c = EnumC7989c.f41016f;
            String string = CreateAccountLayout.this.getContext().getResources().getString(C10001R.string.brand_info_text);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            String string2 = CreateAccountLayout.this.getResources().getString(C10001R.string.close_dialog);
            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
            interfaceC3048a.mo12271u(-1047449687);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(CreateAccountLayout.this);
            final CreateAccountLayout createAccountLayout = CreateAccountLayout.this;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.account.signin.c0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return CreateAccountLayout.C95501.invoke$lambda$1$lambda$0(createAccountLayout);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            final CreateAccountLayout createAccountLayout2 = CreateAccountLayout.this;
            C87005e.m273033a(new AbstractC7990d.e(string, (Function0) objMo12199O, string2, null, null, null, true, C76975c.m241308e(1625558270, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.account.signin.CreateAccountLayout.centeredSheet.1.2
                @Override // kotlin.jvm.functions.Function2
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a2, Integer num) {
                    invoke(interfaceC3048a2, num.intValue());
                    return Unit.f159932a;
                }

                public final void invoke(InterfaceC3048a interfaceC3048a2, int i15) {
                    if ((i15 & 3) == 2 && interfaceC3048a2.mo12229d()) {
                        interfaceC3048a2.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(1625558270, i15, -1, "com.expedia.account.signin.CreateAccountLayout.centeredSheet.<anonymous>.<anonymous> (CreateAccountLayout.kt:195)");
                    }
                    createAccountLayout2.ExampleSheetContent$AccountLib_release(C71330i.m223057b(C10001R.string.acct__trader_info_dialog_description, interfaceC3048a2, 0), interfaceC3048a2, 0);
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }
            }, interfaceC3048a, 54), 56, null), C3519q2.m15206a(Modifier.INSTANCE, "test"), false, enumC7989c, null, interfaceC3048a, AbstractC7990d.e.f41035o | 3120, 20);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateAccountLayout(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.emailNamePasswordLayout = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.account.signin.j
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CreateAccountLayout.emailNamePasswordLayout_delegate$lambda$0(this.f46601d);
            }
        });
        this.spamCheckboxLayout = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.account.signin.y
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CreateAccountLayout.spamCheckboxLayout_delegate$lambda$1(this.f46642d);
            }
        });
        this.spamCheckbox = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.account.signin.z
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CreateAccountLayout.spamCheckbox_delegate$lambda$2(this.f46644d);
            }
        });
        this.createAccountConsentView = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.account.signin.a0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CreateAccountLayout.createAccountConsentView_delegate$lambda$3(this.f46583d);
            }
        });
        this.spamOptInText = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.account.signin.b0
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CreateAccountLayout.spamOptInText_delegate$lambda$4(this.f46586d);
            }
        });
        this.termsTextView = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.account.signin.k
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CreateAccountLayout.termsTextView_delegate$lambda$5(this.f46603d);
            }
        });
        this.createAccountButton = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.account.signin.l
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CreateAccountLayout.createAccountButton_delegate$lambda$6(this.f46605d);
            }
        });
        this.contactUsEGDSLInk = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.account.signin.m
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CreateAccountLayout.contactUsEGDSLInk_delegate$lambda$7(this.f46607d);
            }
        });
        this.expediaIncEGDSLink = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.account.signin.n
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CreateAccountLayout.expediaIncEGDSLink_delegate$lambda$8(this.f46609d);
            }
        });
        this.deleteData = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.account.signin.o
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CreateAccountLayout.deleteData_delegate$lambda$9(this.f46611d);
            }
        });
        this.centeredSheetComposeViewContainer = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.account.signin.t
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CreateAccountLayout.centeredSheetComposeViewContainer_delegate$lambda$10(this.f46623d);
            }
        });
        this.parentFooterLayout = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.account.signin.u
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return CreateAccountLayout.parentFooterLayout_delegate$lambda$11(this.f46625d);
            }
        });
        this.isEGDSCenteredSheetVisible = true;
        this.composeView = new ComposeView(context, null, 0, 6, null);
        this.viewModel = new NotNullObservableProperty<CreateAccountLayoutViewModel>() { // from class: com.expedia.account.signin.CreateAccountLayout$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.bookings.util.NotNullObservableProperty
            public void afterChange(CreateAccountLayoutViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                CreateAccountLayoutViewModel createAccountLayoutViewModel = newValue;
                if (!createAccountLayoutViewModel.shouldShowConsentBoxes()) {
                    C83961b c83961b = this.this$0.compositeDisposable;
                    C78331a<Boolean> allTextValidSubject = this.this$0.getEmailNamePasswordLayout().getAllTextValidSubject();
                    final CreateAccountLayout createAccountLayout = this.this$0;
                    c83961b.mo25118a(allTextValidSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.account.signin.CreateAccountLayout$viewModel$2$2
                        @Override // zs3.InterfaceC88517g
                        public final void accept(Boolean bool) {
                            createAccountLayout.getCreateAccountButton().setEnabled(bool.booleanValue());
                        }
                    }));
                    return;
                }
                ViewExtensionsKt.setVisibility(this.this$0.getTermsTextView(), false);
                ViewExtensionsKt.setVisibility(this.this$0.getCreateAccountConsentView(), true);
                this.this$0.getCreateAccountConsentView().setViewModel(createAccountLayoutViewModel.getCreateAccountConsentViewModel());
                C83961b c83961b2 = this.this$0.compositeDisposable;
                ObservableOld observableOld = ObservableOld.INSTANCE;
                C78331a<Boolean> allTextValidSubject2 = this.this$0.getEmailNamePasswordLayout().getAllTextValidSubject();
                C78331a<Boolean> c78331aIsAgreedToAllSubject = createAccountLayoutViewModel.getCreateAccountConsentViewModel().isAgreedToAllSubject();
                final CreateAccountLayout createAccountLayout2 = this.this$0;
                c83961b2.mo25118a(observableOld.combineLatest(allTextValidSubject2, c78331aIsAgreedToAllSubject, new Function2<Boolean, Boolean, Unit>() { // from class: com.expedia.account.signin.CreateAccountLayout$viewModel$2$1
                    @Override // kotlin.jvm.functions.Function2
                    public /* bridge */ /* synthetic */ Unit invoke(Boolean bool, Boolean bool2) {
                        invoke2(bool, bool2);
                        return Unit.f159932a;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(Boolean bool, Boolean bool2) {
                        createAccountLayout2.getCreateAccountButton().setEnabled(bool.booleanValue() && bool2.booleanValue());
                    }
                }).subscribe());
            }
        };
        this.compositeDisposable = new C83961b();
        View.inflate(context, C9510R.layout.acct__widget_create_account_view, this);
        refreshCheckboxColor(getSpamCheckbox());
        getCreateAccountButton().setOnClickListener(new View.OnClickListener() { // from class: com.expedia.account.signin.v
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CreateAccountLayout._init_$lambda$13(this.f46627d, view);
            }
        });
        getSpamCheckbox().setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.expedia.account.signin.w
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z14) {
                CreateAccountLayout._init_$lambda$14(this.f46639a, compoundButton, z14);
            }
        });
        getSpamCheckboxLayout().setOnClickListener(new View.OnClickListener() { // from class: com.expedia.account.signin.x
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CreateAccountLayout._init_$lambda$15(this.f46640d, view);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ExampleSheetContent$lambda$23(CreateAccountLayout createAccountLayout, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        createAccountLayout.ExampleSheetContent$AccountLib_release(str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$13(CreateAccountLayout createAccountLayout, View view) {
        createAccountLayout.getConfig().getAnalyticsListener().createButtonClicked();
        if (!Intrinsics.m123810e(createAccountLayout.getEmailNamePasswordLayout().getAllTextValidSubject().m246049e(), Boolean.TRUE)) {
            createAccountLayout.getEmailNamePasswordLayout().forceCheckAllFields();
        } else {
            createAccountLayout.storeDataInNewUser();
            Events.post(new Events.CreateAccountButtonClicked());
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$14(CreateAccountLayout createAccountLayout, CompoundButton compoundButton, boolean z14) {
        createAccountLayout.refreshCheckboxColor(createAccountLayout.getSpamCheckbox());
        PartialUser newUser = C9515Db.getNewUser();
        if (createAccountLayout.getConfig().shouldShowSpamOptIn() && !createAccountLayout.getConfig().isAutoEnrollSpamOptIn()) {
            newUser.expediaEmailOptIn = z14;
        }
        if (createAccountLayout.getConfig().isEnrollInLoyalty()) {
            newUser.enrollInLoyalty = true;
        } else if (createAccountLayout.getConfig().getIsLoyaltyOptional()) {
            newUser.enrollInLoyalty = z14;
        }
        Events.post(new Events.UserChangedSpamOptin(z14));
        createAccountLayout.refreshCheckboxContentDesc(createAccountLayout.getSpamCheckboxLayout());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$15(CreateAccountLayout createAccountLayout, View view) {
        createAccountLayout.getSpamCheckbox().performClick();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final FrameLayout centeredSheetComposeViewContainer_delegate$lambda$10(CreateAccountLayout createAccountLayout) {
        return (FrameLayout) createAccountLayout.findViewById(C9510R.id.composable_container);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EGDSLink contactUsEGDSLInk_delegate$lambda$7(CreateAccountLayout createAccountLayout) {
        return (EGDSLink) createAccountLayout.findViewById(C9510R.id.contact_us_text);
    }

    private final boolean containsLinks(CharSequence text) {
        return (text instanceof Spannable) && ((ClickableSpan[]) ((Spannable) text).getSpans(0, text.length(), ClickableSpan.class)).length > 0;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final UDSButton createAccountButton_delegate$lambda$6(CreateAccountLayout createAccountLayout) {
        return (UDSButton) createAccountLayout.findViewById(C9510R.id.create_account_button);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CreateAccountConsentView createAccountConsentView_delegate$lambda$3(CreateAccountLayout createAccountLayout) {
        return (CreateAccountConsentView) createAccountLayout.findViewById(C9510R.id.create_account_consent_view);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EGDSLink deleteData_delegate$lambda$9(CreateAccountLayout createAccountLayout) {
        return (EGDSLink) createAccountLayout.findViewById(C9510R.id.delete_data_text);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final SinglePageEmailNamePasswordLayout emailNamePasswordLayout_delegate$lambda$0(CreateAccountLayout createAccountLayout) {
        return (SinglePageEmailNamePasswordLayout) createAccountLayout.findViewById(C9510R.id.create_account_email_name_password_layout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final EGDSLink expediaIncEGDSLink_delegate$lambda$8(CreateAccountLayout createAccountLayout) {
        return (EGDSLink) createAccountLayout.findViewById(C9510R.id.trader_info_text);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final CreateAccountConsentView getCreateAccountConsentView() {
        Object value = this.createAccountConsentView.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (CreateAccountConsentView) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final SinglePageEmailNamePasswordLayout getEmailNamePasswordLayout() {
        Object value = this.emailNamePasswordLayout.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (SinglePageEmailNamePasswordLayout) value;
    }

    private final TextView getSpamOptInText() {
        Object value = this.spamOptInText.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView getTermsTextView() {
        Object value = this.termsTextView.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    private final void onFooterLayoutClickListeners() {
        getContactUsEGDSLInk().setOnClickListener(new View.OnClickListener() { // from class: com.expedia.account.signin.p
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Resources.NotFoundException {
                CreateAccountLayout.onFooterLayoutClickListeners$lambda$17(this.f46613d, view);
            }
        });
        getDeleteData().setOnClickListener(new View.OnClickListener() { // from class: com.expedia.account.signin.q
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) throws Resources.NotFoundException {
                CreateAccountLayout.onFooterLayoutClickListeners$lambda$19(this.f46615d, view);
            }
        });
        getExpediaIncEGDSLink().setOnClickListener(new View.OnClickListener() { // from class: com.expedia.account.signin.r
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f46617d.showEGDSCenteredSheet();
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onFooterLayoutClickListeners$lambda$17(CreateAccountLayout createAccountLayout, View view) throws Resources.NotFoundException {
        String str = createAccountLayout.getFooterLinks().get(Constants.ACCT_CONTACT_US_URL);
        if (str != null) {
            FooterLayoutUrlCallBacks callBacks = createAccountLayout.getCallBacks();
            String string = createAccountLayout.getResources().getString(C9510R.string.acct__Contact_us_text);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            callBacks.onSelection(str, string);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onFooterLayoutClickListeners$lambda$19(CreateAccountLayout createAccountLayout, View view) throws Resources.NotFoundException {
        String str = createAccountLayout.getFooterLinks().get(Constants.ACCT_DELETE_DATA_URL);
        if (str != null) {
            FooterLayoutUrlCallBacks callBacks = createAccountLayout.getCallBacks();
            String string = createAccountLayout.getResources().getString(C9510R.string.acct__Delete_data_text);
            Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
            callBacks.onSelection(str, string);
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final ConstraintLayout parentFooterLayout_delegate$lambda$11(CreateAccountLayout createAccountLayout) {
        return (ConstraintLayout) createAccountLayout.findViewById(C9510R.id.parent_footer_layout);
    }

    private final void refreshCheckboxColor(CheckBox v14) {
        int color = v14.isChecked() ? C0149a.getColor(getContext(), C9510R.color.acct__single_page_checkbox_checked_color) : C0149a.getColor(getContext(), C9510R.color.acct__single_page_text_color);
        Drawable drawable = C0149a.getDrawable(getContext(), C9510R.drawable.acct__btn_check);
        Intrinsics.m123812g(drawable);
        drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
        v14.setButtonDrawable(drawable);
    }

    private final void refreshCheckboxContentDesc(LinearLayout checkboxContainer) {
        String str;
        String string = getSpamOptInText().getText().toString();
        if (getSpamCheckbox().isChecked()) {
            str = string + " " + getContext().getString(C9510R.string.acct__cont_desc_role_checkbox_checked);
        } else {
            str = string + " " + getContext().getString(C9510R.string.acct__cont_desc_role_checkbox_unchecked);
        }
        checkboxContainer.setContentDescription(str);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showEGDSCenteredSheet() {
        if (!this.isEGDSCenteredSheetVisible) {
            getCenteredSheetComposeViewContainer().removeAllViewsInLayout();
            this.isEGDSCenteredSheetVisible = true;
            return;
        }
        getCenteredSheetComposeViewContainer().setVisibility(0);
        FrameLayout centeredSheetComposeViewContainer = getCenteredSheetComposeViewContainer();
        getContext();
        ComposeView composeView = this.composeView;
        composeView.setContent(C76975c.m241306c(224342622, true, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.account.signin.CreateAccountLayout$showEGDSCenteredSheet$1$1$1
            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                invoke(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }

            public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(224342622, i14, -1, "com.expedia.account.signin.CreateAccountLayout.showEGDSCenteredSheet.<anonymous>.<anonymous>.<anonymous> (CreateAccountLayout.kt:172)");
                }
                this.this$0.centeredSheet(interfaceC3048a, 0).invoke(interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }
        }));
        centeredSheetComposeViewContainer.addView(composeView);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LinearLayout spamCheckboxLayout_delegate$lambda$1(CreateAccountLayout createAccountLayout) {
        return (LinearLayout) createAccountLayout.findViewById(C9510R.id.agree_to_spam_layout);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final CheckBox spamCheckbox_delegate$lambda$2(CreateAccountLayout createAccountLayout) {
        return (CheckBox) createAccountLayout.findViewById(C9510R.id.agree_to_spam_checkbox);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView spamOptInText_delegate$lambda$4(CreateAccountLayout createAccountLayout) {
        return (TextView) createAccountLayout.findViewById(C9510R.id.agree_to_spam_text);
    }

    private final void storeDataInNewUser() {
        if (getConfig().isEnrollInLoyalty() || (!getConfig().getIsLoyaltyOptional() && getConfig().getShouldShowRewards())) {
            C9515Db.getNewUser().enrollInLoyalty = true;
        }
        if (getConfig().isAutoEnrollSpamOptIn()) {
            C9515Db.getNewUser().expediaEmailOptIn = true;
        }
        getEmailNamePasswordLayout().storeDataInNewUser();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView termsTextView_delegate$lambda$5(CreateAccountLayout createAccountLayout) {
        return (TextView) createAccountLayout.findViewById(C9510R.id.create_account_terms_text);
    }

    public final void ExampleSheetContent$AccountLib_release(@NotNull final String text, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(text, "text");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1601873175);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(text) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1601873175, i15, -1, "com.expedia.account.signin.CreateAccountLayout.ExampleSheetContent (CreateAccountLayout.kt:201)");
            }
            C18465v0.m46468a(text, new AbstractC52073a.d(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, (i15 & 14) | (AbstractC52073a.d.f208128f << 3), 60);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.account.signin.s
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return CreateAccountLayout.ExampleSheetContent$lambda$23(this.f46619d, text, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    @NotNull
    public final Function2<InterfaceC3048a, Integer, Unit> centeredSheet(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1804052948);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1804052948, i14, -1, "com.expedia.account.signin.CreateAccountLayout.centeredSheet (CreateAccountLayout.kt:184)");
        }
        InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(2110692055, true, new C95501(), interfaceC3048a, 54);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC76973aM241308e;
    }

    public final void configurePOS(boolean showSpamOptIn, boolean enableSpamByDefault, @NotNull CharSequence marketingText, @NotNull CharSequence newTermsText, boolean isLoyaltyOptional) {
        Intrinsics.checkNotNullParameter(marketingText, "marketingText");
        Intrinsics.checkNotNullParameter(newTermsText, "newTermsText");
        if (showSpamOptIn || isLoyaltyOptional) {
            getSpamCheckboxLayout().setVisibility(0);
            getSpamOptInText().setText(marketingText);
            getSpamOptInText().setMovementMethod(containsLinks(marketingText) ? LinkMovementMethod.getInstance() : null);
            getSpamCheckbox().setChecked(enableSpamByDefault);
            refreshCheckboxColor(getSpamCheckbox());
        }
        if (newTermsText.length() > 0) {
            getTermsTextView().setVisibility(0);
            getTermsTextView().setText(newTermsText);
            getTermsTextView().setMovementMethod(containsLinks(newTermsText) ? LinkMovementMethod.getInstance() : null);
        }
    }

    public final void focusEmailAddress() {
        getEmailNamePasswordLayout().focusEmailAddress();
    }

    public final void focusFirstName() {
        getEmailNamePasswordLayout().focusFirstName();
    }

    public final void focusLastName() {
        getEmailNamePasswordLayout().focusLastName();
    }

    public final void focusPassword() {
        getEmailNamePasswordLayout().focusPassword();
    }

    @NotNull
    public final FooterLayoutUrlCallBacks getCallBacks() {
        FooterLayoutUrlCallBacks footerLayoutUrlCallBacks = this.callBacks;
        if (footerLayoutUrlCallBacks != null) {
            return footerLayoutUrlCallBacks;
        }
        Intrinsics.m123828w("callBacks");
        return null;
    }

    @NotNull
    public final FrameLayout getCenteredSheetComposeViewContainer() {
        Object value = this.centeredSheetComposeViewContainer.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (FrameLayout) value;
    }

    @NotNull
    public final ComposeView getComposeView() {
        return this.composeView;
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
    public final EGDSLink getContactUsEGDSLInk() {
        Object value = this.contactUsEGDSLInk.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (EGDSLink) value;
    }

    @NotNull
    public final UDSButton getCreateAccountButton() {
        Object value = this.createAccountButton.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (UDSButton) value;
    }

    @NotNull
    public final EGDSLink getDeleteData() {
        Object value = this.deleteData.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (EGDSLink) value;
    }

    @NotNull
    public final EGDSLink getExpediaIncEGDSLink() {
        Object value = this.expediaIncEGDSLink.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (EGDSLink) value;
    }

    @NotNull
    public final Map<String, String> getFooterLinks() {
        Map<String, String> map = this.footerLinks;
        if (map != null) {
            return map;
        }
        Intrinsics.m123828w("footerLinks");
        return null;
    }

    @NotNull
    public final ConstraintLayout getParentFooterLayout() {
        Object value = this.parentFooterLayout.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (ConstraintLayout) value;
    }

    @NotNull
    public final CheckBox getSpamCheckbox() {
        Object value = this.spamCheckbox.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (CheckBox) value;
    }

    @NotNull
    public final LinearLayout getSpamCheckboxLayout() {
        Object value = this.spamCheckboxLayout.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (LinearLayout) value;
    }

    @NotNull
    public final CreateAccountLayoutViewModel getViewModel() {
        return (CreateAccountLayoutViewModel) this.viewModel.getValue(this, $$delegatedProperties[0]);
    }

    /* renamed from: isEGDSCenteredSheetVisible, reason: from getter */
    public final boolean getIsEGDSCenteredSheetVisible() {
        return this.isEGDSCenteredSheetVisible;
    }

    @Override // android.widget.ScrollView, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        this.compositeDisposable.m264282e();
        super.onDetachedFromWindow();
    }

    public final void setCallBacks(@NotNull FooterLayoutUrlCallBacks footerLayoutUrlCallBacks) {
        Intrinsics.checkNotNullParameter(footerLayoutUrlCallBacks, "<set-?>");
        this.callBacks = footerLayoutUrlCallBacks;
    }

    public final void setComposeView(@NotNull ComposeView composeView) {
        Intrinsics.checkNotNullParameter(composeView, "<set-?>");
        this.composeView = composeView;
    }

    public final void setConfig(@NotNull Config config) {
        Intrinsics.checkNotNullParameter(config, "<set-?>");
        this.config = config;
    }

    public final void setEGDSCenteredSheetVisible(boolean z14) {
        this.isEGDSCenteredSheetVisible = z14;
    }

    public final void setEnable(boolean enable) {
        getEmailNamePasswordLayout().setEnable(enable);
        getSpamCheckbox().setEnabled(enable);
        getCreateAccountButton().setEnabled(enable);
    }

    public final void setFooterLayoutActionUrls(@NotNull Map<String, String> links, @NotNull FooterLayoutUrlCallBacks callBacks) {
        Intrinsics.checkNotNullParameter(links, "links");
        Intrinsics.checkNotNullParameter(callBacks, "callBacks");
        setFooterLinks(links);
        setCallBacks(callBacks);
        onFooterLayoutClickListeners();
    }

    public final void setFooterLinks(@NotNull Map<String, String> map) {
        Intrinsics.checkNotNullParameter(map, "<set-?>");
        this.footerLinks = map;
    }

    public final void setUpViews() {
        getParentFooterLayout().setVisibility(getConfig().getIsFooterLayoutEnabled() ? 0 : 8);
    }

    public final void setViewModel(@NotNull CreateAccountLayoutViewModel createAccountLayoutViewModel) {
        Intrinsics.checkNotNullParameter(createAccountLayoutViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[0], createAccountLayoutViewModel);
    }

    public final void setupConfig(@NotNull Config config) {
        Intrinsics.checkNotNullParameter(config, "config");
        setConfig(config);
        setUpViews();
    }

    public final void showLastNameBeforeFirstName() {
        getEmailNamePasswordLayout().showLastNameBeforeFirstName();
    }

    public static /* synthetic */ void getCenteredSheetComposeViewContainer$annotations() {
    }

    public static /* synthetic */ void getComposeView$annotations() {
    }

    public static /* synthetic */ void getConfig$annotations() {
    }

    public static /* synthetic */ void getContactUsEGDSLInk$annotations() {
    }

    public static /* synthetic */ void getCreateAccountButton$annotations() {
    }

    public static /* synthetic */ void getDeleteData$annotations() {
    }

    public static /* synthetic */ void getExpediaIncEGDSLink$annotations() {
    }

    public static /* synthetic */ void getParentFooterLayout$annotations() {
    }

    public static /* synthetic */ void getSpamCheckbox$annotations() {
    }

    public static /* synthetic */ void getSpamCheckboxLayout$annotations() {
    }
}
