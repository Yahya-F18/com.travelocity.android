package com.expedia.account.signin;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.expedia.account.C9510R;
import com.expedia.account.signin.viewmodel.MFADialogViewModel;
import com.expedia.android.design.component.UDSButton;
import com.expedia.android.design.component.UDSLink;
import com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt;
import com.expedia.bookings.androidcommon.udsCommonActivity.UDSFullScreenDialogActivity;
import com.expedia.bookings.androidcommon.udsCommonActivity.UDSFullScreenDialogDisplayState;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.utils.intent.IntentFactory;
import com.p063eg.android.p064ui.components.TextView;
import com.p063eg.android.p064ui.components.input.UDSFormField;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import zs3.InterfaceC88517g;

/* compiled from: MFADialogActivity.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 (2\u00020\u0001:\u0001(B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0012\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010%H\u0014J\b\u0010&\u001a\u00020#H\u0017J\b\u0010'\u001a\u00020#H\u0014R\u001b\u0010\u0004\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\u0006\u0010\u0007R\u001b\u0010\n\u001a\u00020\u00058FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\t\u001a\u0004\b\u000b\u0010\u0007R\u001b\u0010\r\u001a\u00020\u000e8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\t\u001a\u0004\b\u000f\u0010\u0010R\u001b\u0010\u0012\u001a\u00020\u00138FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\t\u001a\u0004\b\u0014\u0010\u0015R\u001b\u0010\u0017\u001a\u00020\u00188FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\t\u001a\u0004\b\u0019\u0010\u001aR\u001a\u0010\u001c\u001a\u00020\u001dX\u0086.¢\u0006\u000e\n\u0000\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006)"}, m122960d2 = {"Lcom/expedia/account/signin/MFADialogActivity;", "Lcom/expedia/bookings/androidcommon/udsCommonActivity/UDSFullScreenDialogActivity;", "<init>", "()V", "instructionsTextView", "Lcom/eg/android/ui/components/TextView;", "getInstructionsTextView", "()Lcom/eg/android/ui/components/TextView;", "instructionsTextView$delegate", "Lkotlin/properties/ReadOnlyProperty;", "title", "getTitle", "title$delegate", "button", "Lcom/expedia/android/design/component/UDSButton;", "getButton", "()Lcom/expedia/android/design/component/UDSButton;", "button$delegate", "link", "Lcom/expedia/android/design/component/UDSLink;", "getLink", "()Lcom/expedia/android/design/component/UDSLink;", "link$delegate", "formField", "Lcom/eg/android/ui/components/input/UDSFormField;", "getFormField", "()Lcom/eg/android/ui/components/input/UDSFormField;", "formField$delegate", "viewModel", "Lcom/expedia/account/signin/viewmodel/MFADialogViewModel;", "getViewModel", "()Lcom/expedia/account/signin/viewmodel/MFADialogViewModel;", "setViewModel", "(Lcom/expedia/account/signin/viewmodel/MFADialogViewModel;)V", "onCreate", "", "savedInstanceState", "Landroid/os/Bundle;", "onBackPressed", "onDestroy", "Companion", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class MFADialogActivity extends UDSFullScreenDialogActivity {

    @NotNull
    private static final String DATA = "DATA";

    @NotNull
    private static final String MFA_STATE = "MFA_STATE";
    public MFADialogViewModel viewModel;
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(MFADialogActivity.class, "instructionsTextView", "getInstructionsTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(MFADialogActivity.class, "title", "getTitle()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(MFADialogActivity.class, "button", "getButton()Lcom/expedia/android/design/component/UDSButton;", 0)), Reflection.m123848l(new PropertyReference1Impl(MFADialogActivity.class, "link", "getLink()Lcom/expedia/android/design/component/UDSLink;", 0)), Reflection.m123848l(new PropertyReference1Impl(MFADialogActivity.class, "formField", "getFormField()Lcom/eg/android/ui/components/input/UDSFormField;", 0))};

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    public static final int $stable = 8;

    /* renamed from: instructionsTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty instructionsTextView = KotterKnifeKt.bindView(this, C9510R.id.security_code_instructions);

    /* renamed from: title$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty title = KotterKnifeKt.bindView(this, C9510R.id.mfa_title);

    /* renamed from: button$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty button = KotterKnifeKt.bindView(this, C9510R.id.mfa_button);

    /* renamed from: link$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty link = KotterKnifeKt.bindView(this, C9510R.id.mfa_link);

    /* renamed from: formField$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty formField = KotterKnifeKt.bindView(this, C9510R.id.mfa_form_field);

    /* compiled from: MFADialogActivity.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J \u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u0005H\u0016R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0082T¢\u0006\u0002\n\u0000¨\u0006\u000e"}, m122960d2 = {"Lcom/expedia/account/signin/MFADialogActivity$Companion;", "Lcom/expedia/account/signin/MFAActivityIntentMaker;", "<init>", "()V", MFADialogActivity.MFA_STATE, "", MFADialogActivity.DATA, "createIntent", "Landroid/content/Intent;", "intentFactory", "Lcom/expedia/bookings/utils/intent/IntentFactory;", "mfaState", "Lcom/expedia/account/signin/MFAState;", "data", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion implements MFAActivityIntentMaker {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @Override // com.expedia.account.signin.MFAActivityIntentMaker
        @NotNull
        public Intent createIntent(@NotNull IntentFactory intentFactory, @NotNull MFAState mfaState, @NotNull String data) {
            Intrinsics.checkNotNullParameter(intentFactory, "intentFactory");
            Intrinsics.checkNotNullParameter(mfaState, "mfaState");
            Intrinsics.checkNotNullParameter(data, "data");
            Intent intentCreateIntent = intentFactory.createIntent(MFADialogActivity.class);
            intentCreateIntent.putExtra(UDSFullScreenDialogActivity.DISPLAY_STATE, UDSFullScreenDialogDisplayState.LIGHT_NO_TOOLBAR);
            intentCreateIntent.putExtra(MFADialogActivity.DATA, data);
            intentCreateIntent.putExtra(MFADialogActivity.MFA_STATE, mfaState.toString());
            return intentCreateIntent;
        }

        private Companion() {
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$0(MFADialogActivity mFADialogActivity, View view) {
        mFADialogActivity.getViewModel().submit();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onCreate$lambda$1(MFADialogActivity mFADialogActivity, View view) {
        mFADialogActivity.getViewModel().linkClick();
    }

    @NotNull
    public final UDSButton getButton() {
        return (UDSButton) this.button.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final UDSFormField getFormField() {
        return (UDSFormField) this.formField.getValue(this, $$delegatedProperties[4]);
    }

    @NotNull
    public final TextView getInstructionsTextView() {
        return (TextView) this.instructionsTextView.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final UDSLink getLink() {
        return (UDSLink) this.link.getValue(this, $$delegatedProperties[3]);
    }

    @Override // android.app.Activity
    @NotNull
    public final TextView getTitle() {
        return (TextView) this.title.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final MFADialogViewModel getViewModel() {
        MFADialogViewModel mFADialogViewModel = this.viewModel;
        if (mFADialogViewModel != null) {
            return mFADialogViewModel;
        }
        Intrinsics.m123828w("viewModel");
        return null;
    }

    @Override // androidx.view.ComponentActivity, android.app.Activity
    @Deprecated
    @SuppressLint({"MissingSuperCall"})
    public void onBackPressed() {
        getOnBackPressedDispatcher().m4808l();
        getViewModel().onBack();
    }

    @Override // com.expedia.bookings.androidcommon.udsCommonActivity.UDSFullScreenDialogActivity, com.expedia.bookings.androidcommon.p071ui.AbstractAppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.view.ComponentActivity, androidx.core.app.ComponentActivity, android.app.Activity
    public void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(C9510R.layout.acct__mfa_screen);
        ObservableViewExtensionsKt.subscribeText(getViewModel().getInstructionsTextSubject(), getInstructionsTextView());
        ObservableViewExtensionsKt.subscribeText(getViewModel().getTitleTextSubject(), getTitle());
        getViewModel().getButtonTextSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.account.signin.MFADialogActivity.onCreate.1
            @Override // zs3.InterfaceC88517g
            public final void accept(String str) {
                MFADialogActivity.this.getButton().setText(str);
            }
        });
        ObservableViewExtensionsKt.subscribeVisibility(getViewModel().getShowChallengeSubject(), getLink());
        ObservableViewExtensionsKt.subscribeVisibility(getViewModel().getShowChallengeSubject(), getFormField());
        String stringExtra = getIntent().getStringExtra(MFA_STATE);
        String stringExtra2 = getIntent().getStringExtra(DATA);
        getFormField().addTextWatcher(getViewModel().getTextWatcher());
        getButton().setOnClickListener(new View.OnClickListener() { // from class: com.expedia.account.signin.d0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MFADialogActivity.onCreate$lambda$0(this.f46591d, view);
            }
        });
        getViewModel().getButtonEnableSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.account.signin.MFADialogActivity.onCreate.3
            @Override // zs3.InterfaceC88517g
            public final void accept(Boolean bool) {
                MFADialogActivity.this.getButton().setEnabled(bool.booleanValue());
            }
        });
        getViewModel().getMfaExitSubject().subscribe(new InterfaceC88517g() { // from class: com.expedia.account.signin.MFADialogActivity.onCreate.4
            @Override // zs3.InterfaceC88517g
            public final void accept(MFAExit mFAExit) {
                MFADialogActivity.this.setResult(mFAExit.getResultCode(), mFAExit.getData());
                MFADialogActivity.this.finish();
            }
        });
        getLink().setOnClickListener(new View.OnClickListener() { // from class: com.expedia.account.signin.e0
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                MFADialogActivity.onCreate$lambda$1(this.f46593d, view);
            }
        });
        if (stringExtra2 != null) {
            getViewModel().getDataSubject().onNext(stringExtra2);
        }
        if (stringExtra != null) {
            getViewModel().getStateSubject().onNext(stringExtra);
        }
    }

    @Override // androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        getViewModel().clear();
    }

    public final void setViewModel(@NotNull MFADialogViewModel mFADialogViewModel) {
        Intrinsics.checkNotNullParameter(mFADialogViewModel, "<set-?>");
        this.viewModel = mFADialogViewModel;
    }
}
