package com.expedia.account.signin;

import android.content.Context;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.text.SpannableStringBuilder;
import android.text.method.LinkMovementMethod;
import android.util.AttributeSet;
import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.LinearLayout;
import com.expedia.account.C9510R;
import com.expedia.account.signin.viewmodel.CreateAccountConsentViewModel;
import com.expedia.bookings.util.NotNullObservableProperty;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.p063eg.android.p064ui.components.TextView;
import java.util.LinkedHashMap;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.C41077t;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;
import p423m3.C46023c1;

/* compiled from: CreateAccountConsentView.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010.\u001a\u00020/H\u0002J\b\u00100\u001a\u00020/H\u0002J\u0010\u00101\u001a\u00020/2\u0006\u00102\u001a\u00020!H\u0002J\b\u00103\u001a\u00020/H\u0002R+\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000eR\u001b\u0010\u0011\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u0014R\u001b\u0010\u0017\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0019\u0010\u0016\u001a\u0004\b\u0018\u0010\u0014R\u001b\u0010\u001a\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001b\u0010\u0014R\u001b\u0010\u001d\u001a\u00020\u00128FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\u0016\u001a\u0004\b\u001e\u0010\u0014R\u001b\u0010 \u001a\u00020!8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u0016\u001a\u0004\b\"\u0010#R\u001b\u0010%\u001a\u00020!8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b'\u0010\u0016\u001a\u0004\b&\u0010#R\u001b\u0010(\u001a\u00020!8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b*\u0010\u0016\u001a\u0004\b)\u0010#R\u001b\u0010+\u001a\u00020!8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b-\u0010\u0016\u001a\u0004\b,\u0010#¨\u00064"}, m122960d2 = {"Lcom/expedia/account/signin/CreateAccountConsentView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "<set-?>", "Lcom/expedia/account/signin/viewmodel/CreateAccountConsentViewModel;", "viewModel", "getViewModel", "()Lcom/expedia/account/signin/viewmodel/CreateAccountConsentViewModel;", "setViewModel", "(Lcom/expedia/account/signin/viewmodel/CreateAccountConsentViewModel;)V", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "agreeToAllText", "Lcom/eg/android/ui/components/TextView;", "getAgreeToAllText", "()Lcom/eg/android/ui/components/TextView;", "agreeToAllText$delegate", "Lkotlin/properties/ReadOnlyProperty;", "termsOfUseText", "getTermsOfUseText", "termsOfUseText$delegate", "personalInformationCollectionText", "getPersonalInformationCollectionText", "personalInformationCollectionText$delegate", "informationProvisionText", "getInformationProvisionText", "informationProvisionText$delegate", "agreeToAllCheckbox", "Landroid/widget/CheckBox;", "getAgreeToAllCheckbox", "()Landroid/widget/CheckBox;", "agreeToAllCheckbox$delegate", "termsOfUseCheckbox", "getTermsOfUseCheckbox", "termsOfUseCheckbox$delegate", "informationCollectionCheckbox", "getInformationCollectionCheckbox", "informationCollectionCheckbox$delegate", "informationProvisionCheckbox", "getInformationProvisionCheckbox", "informationProvisionCheckbox$delegate", "setTexts", "", "setClickActions", "refreshCheckboxState", "checkbox", "setAgreeToAllCheckedState", "AccountLib_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class CreateAccountConsentView extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123844h(new MutablePropertyReference1Impl(CreateAccountConsentView.class, "viewModel", "getViewModel()Lcom/expedia/account/signin/viewmodel/CreateAccountConsentViewModel;", 0)), Reflection.m123848l(new PropertyReference1Impl(CreateAccountConsentView.class, "agreeToAllText", "getAgreeToAllText()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(CreateAccountConsentView.class, "termsOfUseText", "getTermsOfUseText()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(CreateAccountConsentView.class, "personalInformationCollectionText", "getPersonalInformationCollectionText()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(CreateAccountConsentView.class, "informationProvisionText", "getInformationProvisionText()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(CreateAccountConsentView.class, "agreeToAllCheckbox", "getAgreeToAllCheckbox()Landroid/widget/CheckBox;", 0)), Reflection.m123848l(new PropertyReference1Impl(CreateAccountConsentView.class, "termsOfUseCheckbox", "getTermsOfUseCheckbox()Landroid/widget/CheckBox;", 0)), Reflection.m123848l(new PropertyReference1Impl(CreateAccountConsentView.class, "informationCollectionCheckbox", "getInformationCollectionCheckbox()Landroid/widget/CheckBox;", 0)), Reflection.m123848l(new PropertyReference1Impl(CreateAccountConsentView.class, "informationProvisionCheckbox", "getInformationProvisionCheckbox()Landroid/widget/CheckBox;", 0))};
    public static final int $stable = 8;

    /* renamed from: agreeToAllCheckbox$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty agreeToAllCheckbox;

    /* renamed from: agreeToAllText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty agreeToAllText;

    /* renamed from: informationCollectionCheckbox$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty informationCollectionCheckbox;

    /* renamed from: informationProvisionCheckbox$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty informationProvisionCheckbox;

    /* renamed from: informationProvisionText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty informationProvisionText;

    /* renamed from: personalInformationCollectionText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty personalInformationCollectionText;

    /* renamed from: termsOfUseCheckbox$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty termsOfUseCheckbox;

    /* renamed from: termsOfUseText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty termsOfUseText;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CreateAccountConsentView(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.viewModel = new NotNullObservableProperty<CreateAccountConsentViewModel>() { // from class: com.expedia.account.signin.CreateAccountConsentView$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.bookings.util.NotNullObservableProperty
            public void afterChange(CreateAccountConsentViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                this.this$0.setTexts();
                this.this$0.setClickActions();
            }
        };
        this.agreeToAllText = KotterKnifeKt.bindView(this, C9510R.id.agree_to_all_text);
        this.termsOfUseText = KotterKnifeKt.bindView(this, C9510R.id.terms_of_use_text);
        this.personalInformationCollectionText = KotterKnifeKt.bindView(this, C9510R.id.personal_information_collection_text);
        this.informationProvisionText = KotterKnifeKt.bindView(this, C9510R.id.information_provision_text);
        this.agreeToAllCheckbox = KotterKnifeKt.bindView(this, C9510R.id.agree_to_all_checkbox);
        this.termsOfUseCheckbox = KotterKnifeKt.bindView(this, C9510R.id.terms_of_use_checkbox);
        this.informationCollectionCheckbox = KotterKnifeKt.bindView(this, C9510R.id.information_collection_checkbox);
        this.informationProvisionCheckbox = KotterKnifeKt.bindView(this, C9510R.id.information_provision_checkbox);
        View.inflate(context, C9510R.layout.acct__create_account_consent_view, this);
        getTermsOfUseText().setMovementMethod(LinkMovementMethod.getInstance());
        getPersonalInformationCollectionText().setMovementMethod(LinkMovementMethod.getInstance());
        getInformationProvisionText().setMovementMethod(LinkMovementMethod.getInstance());
    }

    private final void refreshCheckboxState(CheckBox checkbox) {
        int color = checkbox.isChecked() ? C0149a.getColor(getContext(), C9510R.color.acct__single_page_checkbox_checked_color) : C0149a.getColor(getContext(), C9510R.color.acct__single_page_text_color);
        Drawable drawable = C0149a.getDrawable(getContext(), C9510R.drawable.acct__btn_check);
        Intrinsics.m123812g(drawable);
        drawable.setColorFilter(new PorterDuffColorFilter(color, PorterDuff.Mode.SRC_IN));
        checkbox.setButtonDrawable(drawable);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setAgreeToAllCheckedState() {
        getViewModel().setAgreeToAllCheckedState(getTermsOfUseCheckbox().isChecked(), getInformationCollectionCheckbox().isChecked(), getInformationProvisionCheckbox().isChecked());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setClickActions() {
        getViewModel().setAgreeToAllCompletion(new Function1() { // from class: com.expedia.account.signin.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return CreateAccountConsentView.setClickActions$lambda$2(this.f46582d, ((Boolean) obj).booleanValue());
            }
        });
        getAgreeToAllCheckbox().setOnClickListener(new View.OnClickListener() { // from class: com.expedia.account.signin.b
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                CreateAccountConsentView.setClickActions$lambda$3(this.f46585d, view);
            }
        });
        getTermsOfUseCheckbox().setOnClickListener(new View.OnClickListener() { // from class: com.expedia.account.signin.c
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f46588d.setAgreeToAllCheckedState();
            }
        });
        getInformationCollectionCheckbox().setOnClickListener(new View.OnClickListener() { // from class: com.expedia.account.signin.d
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f46590d.setAgreeToAllCheckedState();
            }
        });
        getInformationProvisionCheckbox().setOnClickListener(new View.OnClickListener() { // from class: com.expedia.account.signin.e
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                this.f46592d.setAgreeToAllCheckedState();
            }
        });
        getAgreeToAllCheckbox().setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.expedia.account.signin.f
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z14) {
                CreateAccountConsentView.setClickActions$lambda$7(this.f46594a, compoundButton, z14);
            }
        });
        getTermsOfUseCheckbox().setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.expedia.account.signin.g
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z14) {
                CreateAccountConsentView.setClickActions$lambda$8(this.f46596a, compoundButton, z14);
            }
        });
        getInformationCollectionCheckbox().setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.expedia.account.signin.h
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z14) {
                CreateAccountConsentView.setClickActions$lambda$9(this.f46598a, compoundButton, z14);
            }
        });
        getInformationProvisionCheckbox().setOnCheckedChangeListener(new CompoundButton.OnCheckedChangeListener() { // from class: com.expedia.account.signin.i
            @Override // android.widget.CompoundButton.OnCheckedChangeListener
            public final void onCheckedChanged(CompoundButton compoundButton, boolean z14) {
                CreateAccountConsentView.setClickActions$lambda$10(this.f46599a, compoundButton, z14);
            }
        });
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setClickActions$lambda$10(CreateAccountConsentView createAccountConsentView, CompoundButton compoundButton, boolean z14) {
        createAccountConsentView.refreshCheckboxState(createAccountConsentView.getInformationProvisionCheckbox());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit setClickActions$lambda$2(CreateAccountConsentView createAccountConsentView, boolean z14) {
        createAccountConsentView.getAgreeToAllCheckbox().setChecked(z14);
        createAccountConsentView.getViewModel().isAgreedToAllSubject().onNext(Boolean.valueOf(z14));
        return Unit.f159932a;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setClickActions$lambda$3(CreateAccountConsentView createAccountConsentView, View view) {
        boolean zIsChecked = createAccountConsentView.getAgreeToAllCheckbox().isChecked();
        createAccountConsentView.getTermsOfUseCheckbox().setChecked(zIsChecked);
        createAccountConsentView.getInformationCollectionCheckbox().setChecked(zIsChecked);
        createAccountConsentView.getInformationProvisionCheckbox().setChecked(zIsChecked);
        createAccountConsentView.getViewModel().isAgreedToAllSubject().onNext(Boolean.valueOf(zIsChecked));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setClickActions$lambda$7(CreateAccountConsentView createAccountConsentView, CompoundButton compoundButton, boolean z14) {
        createAccountConsentView.refreshCheckboxState(createAccountConsentView.getAgreeToAllCheckbox());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setClickActions$lambda$8(CreateAccountConsentView createAccountConsentView, CompoundButton compoundButton, boolean z14) {
        createAccountConsentView.refreshCheckboxState(createAccountConsentView.getTermsOfUseCheckbox());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void setClickActions$lambda$9(CreateAccountConsentView createAccountConsentView, CompoundButton compoundButton, boolean z14) {
        createAccountConsentView.refreshCheckboxState(createAccountConsentView.getInformationCollectionCheckbox());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setTexts() {
        getAgreeToAllCheckbox().setContentDescription(getAgreeToAllText().getText().toString());
        String termsAndConditionsURL = getViewModel().getTermsAndConditionsURL();
        String loyaltyTermsAndConditionsURL = getViewModel().getLoyaltyTermsAndConditionsURL();
        if (termsAndConditionsURL != null && loyaltyTermsAndConditionsURL != null) {
            getTermsOfUseText().setText(CreateAccountConsentViewModel.getClickableSpan$default(getViewModel(), C9510R.string.acct__create_account_terms_of_use_consent_TEMPLATE, C41077t.m123593m(TuplesKt.m122991a("terms_of_use", termsAndConditionsURL), TuplesKt.m122991a("reward_terms", loyaltyTermsAndConditionsURL), TuplesKt.m122991a("brand_rewards_program", getViewModel().getBrandRewardsProgram())), false, 4, null));
            getTermsOfUseCheckbox().setContentDescription(getTermsOfUseText().getText().toString());
        }
        String privacyPolicyURL = getViewModel().getPrivacyPolicyURL();
        if (privacyPolicyURL != null) {
            LinkedHashMap linkedHashMapM123593m = C41077t.m123593m(TuplesKt.m122991a("url", privacyPolicyURL));
            SpannableStringBuilder clickableSpan$default = CreateAccountConsentViewModel.getClickableSpan$default(getViewModel(), C9510R.string.f46546x83a7f310, linkedHashMapM123593m, false, 4, null);
            SpannableStringBuilder clickableSpan$default2 = CreateAccountConsentViewModel.getClickableSpan$default(getViewModel(), C9510R.string.f46545x7aa13817, linkedHashMapM123593m, false, 4, null);
            getPersonalInformationCollectionText().setText(clickableSpan$default);
            getInformationProvisionText().setText(clickableSpan$default2);
            getInformationCollectionCheckbox().setContentDescription(getPersonalInformationCollectionText().getText().toString());
            getInformationProvisionCheckbox().setContentDescription(getInformationProvisionText().getText().toString());
        }
        C46023c1.m145010i(getTermsOfUseText());
        C46023c1.m145010i(getPersonalInformationCollectionText());
        C46023c1.m145010i(getInformationProvisionText());
    }

    @NotNull
    public final CheckBox getAgreeToAllCheckbox() {
        return (CheckBox) this.agreeToAllCheckbox.getValue(this, $$delegatedProperties[5]);
    }

    @NotNull
    public final TextView getAgreeToAllText() {
        return (TextView) this.agreeToAllText.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final CheckBox getInformationCollectionCheckbox() {
        return (CheckBox) this.informationCollectionCheckbox.getValue(this, $$delegatedProperties[7]);
    }

    @NotNull
    public final CheckBox getInformationProvisionCheckbox() {
        return (CheckBox) this.informationProvisionCheckbox.getValue(this, $$delegatedProperties[8]);
    }

    @NotNull
    public final TextView getInformationProvisionText() {
        return (TextView) this.informationProvisionText.getValue(this, $$delegatedProperties[4]);
    }

    @NotNull
    public final TextView getPersonalInformationCollectionText() {
        return (TextView) this.personalInformationCollectionText.getValue(this, $$delegatedProperties[3]);
    }

    @NotNull
    public final CheckBox getTermsOfUseCheckbox() {
        return (CheckBox) this.termsOfUseCheckbox.getValue(this, $$delegatedProperties[6]);
    }

    @NotNull
    public final TextView getTermsOfUseText() {
        return (TextView) this.termsOfUseText.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final CreateAccountConsentViewModel getViewModel() {
        return (CreateAccountConsentViewModel) this.viewModel.getValue(this, $$delegatedProperties[0]);
    }

    public final void setViewModel(@NotNull CreateAccountConsentViewModel createAccountConsentViewModel) {
        Intrinsics.checkNotNullParameter(createAccountConsentViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[0], createAccountConsentViewModel);
    }
}
