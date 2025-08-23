package com.expedia.hotels.infosite.paylater.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import androidx.view.C1525t;
import androidx.view.ComponentActivity;
import com.expedia.android.design.component.UDSToolbar;
import com.expedia.bookings.androidcommon.extensions.ViewExtensionsKt;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.infosite.paylater.viewmodel.PayLaterInfoViewModel;
import com.p063eg.android.p064ui.components.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: PayLaterInfoWidget.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0018\u0002\n\u0002\b.\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010_\u001a\u00020`2\u0006\u0010a\u001a\u00020bR!\u0010\b\u001a\u00020\t8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u000e\u0010\u000f\u0012\u0004\b\n\u0010\u000b\u001a\u0004\b\f\u0010\rR!\u0010\u0010\u001a\u00020\u00118FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u000f\u0012\u0004\b\u0012\u0010\u000b\u001a\u0004\b\u0013\u0010\u0014R!\u0010\u0016\u001a\u00020\u00178FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u001b\u0010\u000f\u0012\u0004\b\u0018\u0010\u000b\u001a\u0004\b\u0019\u0010\u001aR!\u0010\u001c\u001a\u00020\u00178FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u001f\u0010\u000f\u0012\u0004\b\u001d\u0010\u000b\u001a\u0004\b\u001e\u0010\u001aR!\u0010 \u001a\u00020\u00178FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b#\u0010\u000f\u0012\u0004\b!\u0010\u000b\u001a\u0004\b\"\u0010\u001aR!\u0010$\u001a\u00020\u00178FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b'\u0010\u000f\u0012\u0004\b%\u0010\u000b\u001a\u0004\b&\u0010\u001aR!\u0010(\u001a\u00020\u00178FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b+\u0010\u000f\u0012\u0004\b)\u0010\u000b\u001a\u0004\b*\u0010\u001aR!\u0010,\u001a\u00020\u00178FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b/\u0010\u000f\u0012\u0004\b-\u0010\u000b\u001a\u0004\b.\u0010\u001aR!\u00100\u001a\u0002018FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b5\u0010\u000f\u0012\u0004\b2\u0010\u000b\u001a\u0004\b3\u00104R!\u00106\u001a\u0002018FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b9\u0010\u000f\u0012\u0004\b7\u0010\u000b\u001a\u0004\b8\u00104R!\u0010:\u001a\u0002018FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b=\u0010\u000f\u0012\u0004\b;\u0010\u000b\u001a\u0004\b<\u00104R!\u0010>\u001a\u0002018FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\bA\u0010\u000f\u0012\u0004\b?\u0010\u000b\u001a\u0004\b@\u00104R!\u0010B\u001a\u0002018FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\bE\u0010\u000f\u0012\u0004\bC\u0010\u000b\u001a\u0004\bD\u00104R!\u0010F\u001a\u00020\u00178FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\bI\u0010\u000f\u0012\u0004\bG\u0010\u000b\u001a\u0004\bH\u0010\u001aR\u001b\u0010J\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bL\u0010\u000f\u001a\u0004\bK\u00104R\u001b\u0010M\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bO\u0010\u000f\u001a\u0004\bN\u00104R\u001b\u0010P\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bR\u0010\u000f\u001a\u0004\bQ\u0010\u001aR\u001b\u0010S\u001a\u0002018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bU\u0010\u000f\u001a\u0004\bT\u00104R\u001b\u0010V\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bX\u0010\u000f\u001a\u0004\bW\u0010\u001aR\u001b\u0010Y\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b[\u0010\u000f\u001a\u0004\bZ\u0010\u001aR\u001b\u0010\\\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b^\u0010\u000f\u001a\u0004\b]\u0010\u001a¨\u0006c"}, m122960d2 = {"Lcom/expedia/hotels/infosite/paylater/view/PayLaterInfoWidget;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "toolbar", "Lcom/expedia/android/design/component/UDSToolbar;", "getToolbar$annotations", "()V", "getToolbar", "()Lcom/expedia/android/design/component/UDSToolbar;", "toolbar$delegate", "Lkotlin/properties/ReadOnlyProperty;", "container", "Landroid/view/ViewGroup;", "getContainer$annotations", "getContainer", "()Landroid/view/ViewGroup;", "container$delegate", "payNowRateText", "Lcom/eg/android/ui/components/TextView;", "getPayNowRateText$annotations", "getPayNowRateText", "()Lcom/eg/android/ui/components/TextView;", "payNowRateText$delegate", "payNowCurrencyText", "getPayNowCurrencyText$annotations", "getPayNowCurrencyText", "payNowCurrencyText$delegate", "payLaterCurrencyText", "getPayLaterCurrencyText$annotations", "getPayLaterCurrencyText", "payLaterCurrencyText$delegate", "noChargeText", "getNoChargeText$annotations", "getNoChargeText", "noChargeText$delegate", "depositTermsFirstText", "getDepositTermsFirstText$annotations", "getDepositTermsFirstText", "depositTermsFirstText$delegate", "depositTermsSecondText", "getDepositTermsSecondText$annotations", "getDepositTermsSecondText", "depositTermsSecondText$delegate", "depositExceedInfoView", "Landroid/widget/LinearLayout;", "getDepositExceedInfoView$annotations", "getDepositExceedInfoView", "()Landroid/widget/LinearLayout;", "depositExceedInfoView$delegate", "payLaterPaymentInfo", "getPayLaterPaymentInfo$annotations", "getPayLaterPaymentInfo", "payLaterPaymentInfo$delegate", "etpPreAuthorizationsLegalMessageView", "getEtpPreAuthorizationsLegalMessageView$annotations", "getEtpPreAuthorizationsLegalMessageView", "etpPreAuthorizationsLegalMessageView$delegate", "depositPolicyFirstView", "getDepositPolicyFirstView$annotations", "getDepositPolicyFirstView", "depositPolicyFirstView$delegate", "depositPolicySecondView", "getDepositPolicySecondView$annotations", "getDepositPolicySecondView", "depositPolicySecondView$delegate", "payLaterTitle", "getPayLaterTitle$annotations", "getPayLaterTitle", "payLaterTitle$delegate", "noCreditCardInfoContainer", "getNoCreditCardInfoContainer", "noCreditCardInfoContainer$delegate", "payLaterContainer", "getPayLaterContainer", "payLaterContainer$delegate", "earnText", "getEarnText", "earnText$delegate", "earnTextLayout", "getEarnTextLayout", "earnTextLayout$delegate", "payNowCancellationTextView", "getPayNowCancellationTextView", "payNowCancellationTextView$delegate", "payLaterCancellationTextView", "getPayLaterCancellationTextView", "payLaterCancellationTextView$delegate", "etpPaymentOptionsTextView", "getEtpPaymentOptionsTextView", "etpPaymentOptionsTextView$delegate", "bindViewModel", "", "viewModel", "Lcom/expedia/hotels/infosite/paylater/viewmodel/PayLaterInfoViewModel;", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class PayLaterInfoWidget extends FrameLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(PayLaterInfoWidget.class, "toolbar", "getToolbar()Lcom/expedia/android/design/component/UDSToolbar;", 0)), Reflection.m123848l(new PropertyReference1Impl(PayLaterInfoWidget.class, "container", "getContainer()Landroid/view/ViewGroup;", 0)), Reflection.m123848l(new PropertyReference1Impl(PayLaterInfoWidget.class, "payNowRateText", "getPayNowRateText()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(PayLaterInfoWidget.class, "payNowCurrencyText", "getPayNowCurrencyText()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(PayLaterInfoWidget.class, "payLaterCurrencyText", "getPayLaterCurrencyText()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(PayLaterInfoWidget.class, "noChargeText", "getNoChargeText()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(PayLaterInfoWidget.class, "depositTermsFirstText", "getDepositTermsFirstText()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(PayLaterInfoWidget.class, "depositTermsSecondText", "getDepositTermsSecondText()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(PayLaterInfoWidget.class, "depositExceedInfoView", "getDepositExceedInfoView()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(PayLaterInfoWidget.class, "payLaterPaymentInfo", "getPayLaterPaymentInfo()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(PayLaterInfoWidget.class, "etpPreAuthorizationsLegalMessageView", "getEtpPreAuthorizationsLegalMessageView()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(PayLaterInfoWidget.class, "depositPolicyFirstView", "getDepositPolicyFirstView()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(PayLaterInfoWidget.class, "depositPolicySecondView", "getDepositPolicySecondView()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(PayLaterInfoWidget.class, "payLaterTitle", "getPayLaterTitle()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(PayLaterInfoWidget.class, "noCreditCardInfoContainer", "getNoCreditCardInfoContainer()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(PayLaterInfoWidget.class, "payLaterContainer", "getPayLaterContainer()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(PayLaterInfoWidget.class, "earnText", "getEarnText()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(PayLaterInfoWidget.class, "earnTextLayout", "getEarnTextLayout()Landroid/widget/LinearLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(PayLaterInfoWidget.class, "payNowCancellationTextView", "getPayNowCancellationTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(PayLaterInfoWidget.class, "payLaterCancellationTextView", "getPayLaterCancellationTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(PayLaterInfoWidget.class, "etpPaymentOptionsTextView", "getEtpPaymentOptionsTextView()Lcom/eg/android/ui/components/TextView;", 0))};
    public static final int $stable = 8;

    /* renamed from: container$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty container;

    /* renamed from: depositExceedInfoView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty depositExceedInfoView;

    /* renamed from: depositPolicyFirstView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty depositPolicyFirstView;

    /* renamed from: depositPolicySecondView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty depositPolicySecondView;

    /* renamed from: depositTermsFirstText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty depositTermsFirstText;

    /* renamed from: depositTermsSecondText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty depositTermsSecondText;

    /* renamed from: earnText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty earnText;

    /* renamed from: earnTextLayout$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty earnTextLayout;

    /* renamed from: etpPaymentOptionsTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty etpPaymentOptionsTextView;

    /* renamed from: etpPreAuthorizationsLegalMessageView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty etpPreAuthorizationsLegalMessageView;

    /* renamed from: noChargeText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty noChargeText;

    /* renamed from: noCreditCardInfoContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty noCreditCardInfoContainer;

    /* renamed from: payLaterCancellationTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty payLaterCancellationTextView;

    /* renamed from: payLaterContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty payLaterContainer;

    /* renamed from: payLaterCurrencyText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty payLaterCurrencyText;

    /* renamed from: payLaterPaymentInfo$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty payLaterPaymentInfo;

    /* renamed from: payLaterTitle$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty payLaterTitle;

    /* renamed from: payNowCancellationTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty payNowCancellationTextView;

    /* renamed from: payNowCurrencyText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty payNowCurrencyText;

    /* renamed from: payNowRateText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty payNowRateText;

    /* renamed from: toolbar$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty toolbar;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public PayLaterInfoWidget(@NotNull final Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.toolbar = KotterKnifeKt.bindView(this, C15181R.id.toolbar);
        this.container = KotterKnifeKt.bindView(this, C15181R.id.container);
        this.payNowRateText = KotterKnifeKt.bindView(this, C15181R.id.etp_pay_now_charges_text);
        this.payNowCurrencyText = KotterKnifeKt.bindView(this, C15181R.id.etp_pay_now_currency_text);
        this.payLaterCurrencyText = KotterKnifeKt.bindView(this, C15181R.id.etp_pay_later_currency_text);
        this.noChargeText = KotterKnifeKt.bindView(this, C15181R.id.no_charges_text);
        this.depositTermsFirstText = KotterKnifeKt.bindView(this, C15181R.id.deposit_terms_first_text);
        this.depositTermsSecondText = KotterKnifeKt.bindView(this, C15181R.id.deposit_terms_second_text);
        this.depositExceedInfoView = KotterKnifeKt.bindView(this, C15181R.id.deposit_exceed_info_view);
        this.payLaterPaymentInfo = KotterKnifeKt.bindView(this, C15181R.id.pay_later_payment_info_view);
        this.etpPreAuthorizationsLegalMessageView = KotterKnifeKt.bindView(this, C15181R.id.etp_preauthorizations_legal_messaging);
        this.depositPolicyFirstView = KotterKnifeKt.bindView(this, C15181R.id.deposit_terms_first_view);
        this.depositPolicySecondView = KotterKnifeKt.bindView(this, C15181R.id.deposit_terms_second_view);
        this.payLaterTitle = KotterKnifeKt.bindView(this, C15181R.id.pay_later_option_title);
        this.noCreditCardInfoContainer = KotterKnifeKt.bindView(this, C15181R.id.no_credit_card_info);
        this.payLaterContainer = KotterKnifeKt.bindView(this, C15181R.id.pay_later_options);
        this.earnText = KotterKnifeKt.bindView(this, C15181R.id.etp_earn_text);
        this.earnTextLayout = KotterKnifeKt.bindView(this, C15181R.id.earn_text_layout);
        this.payNowCancellationTextView = KotterKnifeKt.bindView(this, C15181R.id.etp_pay_now_cancellation_text_view);
        this.payLaterCancellationTextView = KotterKnifeKt.bindView(this, C15181R.id.etp_pay_later_cancellation_text_view);
        this.etpPaymentOptionsTextView = KotterKnifeKt.bindView(this, C15181R.id.etp_payment_options_text_view);
        View.inflate(getContext(), C15181R.layout.widget_pay_later_info, this);
        getToolbar().setNavigationOnClickListener(new View.OnClickListener() { // from class: com.expedia.hotels.infosite.paylater.view.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                PayLaterInfoWidget._init_$lambda$0(context, view);
            }
        });
        addView(C10637Ui.setUpStatusBar(context, getToolbar(), null));
        getEarnText().setText(getResources().getString(C15181R.string.etp_pay_now_earn_text));
        getEarnTextLayout().setVisibility(getEarnText().getText().equals("") ? 8 : 0);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void _init_$lambda$0(Context context, View view) {
        C1525t onBackPressedDispatcher;
        ComponentActivity componentActivity = context instanceof ComponentActivity ? (ComponentActivity) context : null;
        if (componentActivity == null || (onBackPressedDispatcher = componentActivity.getOnBackPressedDispatcher()) == null) {
            return;
        }
        onBackPressedDispatcher.m4808l();
    }

    private final TextView getEarnText() {
        return (TextView) this.earnText.getValue(this, $$delegatedProperties[16]);
    }

    private final LinearLayout getEarnTextLayout() {
        return (LinearLayout) this.earnTextLayout.getValue(this, $$delegatedProperties[17]);
    }

    private final TextView getEtpPaymentOptionsTextView() {
        return (TextView) this.etpPaymentOptionsTextView.getValue(this, $$delegatedProperties[20]);
    }

    private final LinearLayout getNoCreditCardInfoContainer() {
        return (LinearLayout) this.noCreditCardInfoContainer.getValue(this, $$delegatedProperties[14]);
    }

    private final TextView getPayLaterCancellationTextView() {
        return (TextView) this.payLaterCancellationTextView.getValue(this, $$delegatedProperties[19]);
    }

    private final LinearLayout getPayLaterContainer() {
        return (LinearLayout) this.payLaterContainer.getValue(this, $$delegatedProperties[15]);
    }

    private final TextView getPayNowCancellationTextView() {
        return (TextView) this.payNowCancellationTextView.getValue(this, $$delegatedProperties[18]);
    }

    public final void bindViewModel(@NotNull PayLaterInfoViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        getToolbar().setToolbarTitle(viewModel.getTitle());
        getPayLaterTitle().setText(viewModel.getPayLaterTitle());
        ViewExtensionsKt.setVisibility(getDepositPolicyFirstView(), viewModel.showDepositInfo());
        ViewExtensionsKt.setVisibility(getDepositExceedInfoView(), viewModel.showDepositInfo());
        ViewExtensionsKt.setVisibility(getDepositPolicySecondView(), viewModel.showDepositInfo());
        ViewExtensionsKt.setVisibility(getPayLaterPaymentInfo(), viewModel.showPayLaterInfo());
        ViewExtensionsKt.setVisibility(getEtpPreAuthorizationsLegalMessageView(), viewModel.showETPPreAuthorizationsLegalMessage());
        ViewExtensionsKt.setVisibility(getNoCreditCardInfoContainer(), viewModel.showNoCreditCardRequired());
        ViewExtensionsKt.setInverseVisibility(getPayLaterContainer(), viewModel.showNoCreditCardRequired());
        getDepositTermsFirstText().setText(viewModel.getDepositTermsFirstText());
        getDepositTermsSecondText().setText(viewModel.getDepositTermsSecondText());
        getPayNowRateText().setText(viewModel.getPayNowRateText());
        getPayNowCurrencyText().setText(viewModel.getPayNowCurrencyText());
        getPayLaterCurrencyText().setText(viewModel.getPayLaterCurrencyText());
        getPayNowCancellationTextView().setText(viewModel.getPayNowCancellationText());
        getPayLaterCancellationTextView().setText(viewModel.getPayLaterCancellationText());
        getEtpPaymentOptionsTextView().setText(viewModel.getEtpPaymentOptionsTextView());
        getNoChargeText().setText(viewModel.getNoChargeText());
    }

    @NotNull
    public final ViewGroup getContainer() {
        return (ViewGroup) this.container.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final LinearLayout getDepositExceedInfoView() {
        return (LinearLayout) this.depositExceedInfoView.getValue(this, $$delegatedProperties[8]);
    }

    @NotNull
    public final LinearLayout getDepositPolicyFirstView() {
        return (LinearLayout) this.depositPolicyFirstView.getValue(this, $$delegatedProperties[11]);
    }

    @NotNull
    public final LinearLayout getDepositPolicySecondView() {
        return (LinearLayout) this.depositPolicySecondView.getValue(this, $$delegatedProperties[12]);
    }

    @NotNull
    public final TextView getDepositTermsFirstText() {
        return (TextView) this.depositTermsFirstText.getValue(this, $$delegatedProperties[6]);
    }

    @NotNull
    public final TextView getDepositTermsSecondText() {
        return (TextView) this.depositTermsSecondText.getValue(this, $$delegatedProperties[7]);
    }

    @NotNull
    public final LinearLayout getEtpPreAuthorizationsLegalMessageView() {
        return (LinearLayout) this.etpPreAuthorizationsLegalMessageView.getValue(this, $$delegatedProperties[10]);
    }

    @NotNull
    public final TextView getNoChargeText() {
        return (TextView) this.noChargeText.getValue(this, $$delegatedProperties[5]);
    }

    @NotNull
    public final TextView getPayLaterCurrencyText() {
        return (TextView) this.payLaterCurrencyText.getValue(this, $$delegatedProperties[4]);
    }

    @NotNull
    public final LinearLayout getPayLaterPaymentInfo() {
        return (LinearLayout) this.payLaterPaymentInfo.getValue(this, $$delegatedProperties[9]);
    }

    @NotNull
    public final TextView getPayLaterTitle() {
        return (TextView) this.payLaterTitle.getValue(this, $$delegatedProperties[13]);
    }

    @NotNull
    public final TextView getPayNowCurrencyText() {
        return (TextView) this.payNowCurrencyText.getValue(this, $$delegatedProperties[3]);
    }

    @NotNull
    public final TextView getPayNowRateText() {
        return (TextView) this.payNowRateText.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final UDSToolbar getToolbar() {
        return (UDSToolbar) this.toolbar.getValue(this, $$delegatedProperties[0]);
    }

    public static /* synthetic */ void getContainer$annotations() {
    }

    public static /* synthetic */ void getDepositExceedInfoView$annotations() {
    }

    public static /* synthetic */ void getDepositPolicyFirstView$annotations() {
    }

    public static /* synthetic */ void getDepositPolicySecondView$annotations() {
    }

    public static /* synthetic */ void getDepositTermsFirstText$annotations() {
    }

    public static /* synthetic */ void getDepositTermsSecondText$annotations() {
    }

    public static /* synthetic */ void getEtpPreAuthorizationsLegalMessageView$annotations() {
    }

    public static /* synthetic */ void getNoChargeText$annotations() {
    }

    public static /* synthetic */ void getPayLaterCurrencyText$annotations() {
    }

    public static /* synthetic */ void getPayLaterPaymentInfo$annotations() {
    }

    public static /* synthetic */ void getPayLaterTitle$annotations() {
    }

    public static /* synthetic */ void getPayNowCurrencyText$annotations() {
    }

    public static /* synthetic */ void getPayNowRateText$annotations() {
    }

    public static /* synthetic */ void getToolbar$annotations() {
    }
}
