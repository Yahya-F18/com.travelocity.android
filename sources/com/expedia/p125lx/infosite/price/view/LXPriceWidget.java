package com.expedia.p125lx.infosite.price.view;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.expedia.android.design.component.UDSMoreInfoTrigger;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.ViewOnClickExtensionsKt;
import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.widget.UDSAlertDialogBuilder;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.infosite.price.viewmodel.LXPriceWidgetViewModelInterface;
import com.expedia.p125lx.infosite.textinfo.LXTextInfoIconWidget;
import com.expedia.util.NotNullObservableProperty;
import com.expedia.util.Optional;
import com.p063eg.android.p064ui.components.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import xs3.C83961b;
import zs3.InterfaceC88517g;

/* compiled from: LXPriceWidget.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010J\r\u0010\u0011\u001a\u00020\n¢\u0006\u0004\b\u0011\u0010\u0012R!\u0010\u0019\u001a\u00020\u00138FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u0012\u0004\b\u0018\u0010\u0012\u001a\u0004\b\u0016\u0010\u0017R!\u0010\u001d\u001a\u00020\u00138FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010\u0015\u0012\u0004\b\u001c\u0010\u0012\u001a\u0004\b\u001b\u0010\u0017R!\u0010!\u001a\u00020\u00138FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\u001e\u0010\u0015\u0012\u0004\b \u0010\u0012\u001a\u0004\b\u001f\u0010\u0017R!\u0010%\u001a\u00020\u00138FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b\"\u0010\u0015\u0012\u0004\b$\u0010\u0012\u001a\u0004\b#\u0010\u0017R!\u0010)\u001a\u00020\u00138FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b&\u0010\u0015\u0012\u0004\b(\u0010\u0012\u001a\u0004\b'\u0010\u0017R!\u0010/\u001a\u00020*8FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b+\u0010\u0015\u0012\u0004\b.\u0010\u0012\u001a\u0004\b,\u0010-R!\u00103\u001a\u00020\u00138FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b0\u0010\u0015\u0012\u0004\b2\u0010\u0012\u001a\u0004\b1\u0010\u0017R!\u00109\u001a\u0002048FX\u0087\u0084\u0002¢\u0006\u0012\n\u0004\b5\u0010\u0015\u0012\u0004\b8\u0010\u0012\u001a\u0004\b6\u00107R(\u0010;\u001a\u00020:8\u0006@\u0006X\u0087\u000e¢\u0006\u0018\n\u0004\b;\u0010<\u0012\u0004\bA\u0010\u0012\u001a\u0004\b=\u0010>\"\u0004\b?\u0010@R+\u0010\t\u001a\u00020\b2\u0006\u0010B\u001a\u00020\b8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010\f¨\u0006H"}, m122960d2 = {"Lcom/expedia/lx/infosite/price/view/LXPriceWidget;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/expedia/lx/infosite/price/viewmodel/LXPriceWidgetViewModelInterface;", "viewModel", "", "setPriceTextSize", "(Lcom/expedia/lx/infosite/price/viewmodel/LXPriceWidgetViewModelInterface;)V", "", GrowthMobileProviderImpl.MESSAGE, "showPriceDisclaimerDialog", "(Landroid/content/Context;Ljava/lang/String;)V", "cleanUp", "()V", "Lcom/eg/android/ui/components/TextView;", "activityTitleTextView$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getActivityTitleTextView", "()Lcom/eg/android/ui/components/TextView;", "getActivityTitleTextView$annotations", "activityTitleTextView", "fromPriceLabelTextView$delegate", "getFromPriceLabelTextView", "getFromPriceLabelTextView$annotations", "fromPriceLabelTextView", "strikeThroughPriceTextView$delegate", "getStrikeThroughPriceTextView", "getStrikeThroughPriceTextView$annotations", "strikeThroughPriceTextView", "priceTextView$delegate", "getPriceTextView", "getPriceTextView$annotations", "priceTextView", "perTicketTypeTextView$delegate", "getPerTicketTypeTextView", "getPerTicketTypeTextView$annotations", "perTicketTypeTextView", "Lcom/expedia/lx/infosite/textinfo/LXTextInfoIconWidget;", "vbpContainer$delegate", "getVbpContainer", "()Lcom/expedia/lx/infosite/textinfo/LXTextInfoIconWidget;", "getVbpContainer$annotations", "vbpContainer", "loyaltyPointsMessageTextView$delegate", "getLoyaltyPointsMessageTextView", "getLoyaltyPointsMessageTextView$annotations", "loyaltyPointsMessageTextView", "Lcom/expedia/android/design/component/UDSMoreInfoTrigger;", "priceDisclaimerIcon$delegate", "getPriceDisclaimerIcon", "()Lcom/expedia/android/design/component/UDSMoreInfoTrigger;", "getPriceDisclaimerIcon$annotations", "priceDisclaimerIcon", "Lxs3/b;", "disposable", "Lxs3/b;", "getDisposable", "()Lxs3/b;", "setDisposable", "(Lxs3/b;)V", "getDisposable$annotations", "<set-?>", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "getViewModel", "()Lcom/expedia/lx/infosite/price/viewmodel/LXPriceWidgetViewModelInterface;", "setViewModel", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class LXPriceWidget extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(LXPriceWidget.class, "activityTitleTextView", "getActivityTitleTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXPriceWidget.class, "fromPriceLabelTextView", "getFromPriceLabelTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXPriceWidget.class, "strikeThroughPriceTextView", "getStrikeThroughPriceTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXPriceWidget.class, "priceTextView", "getPriceTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXPriceWidget.class, "perTicketTypeTextView", "getPerTicketTypeTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXPriceWidget.class, "vbpContainer", "getVbpContainer()Lcom/expedia/lx/infosite/textinfo/LXTextInfoIconWidget;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXPriceWidget.class, "loyaltyPointsMessageTextView", "getLoyaltyPointsMessageTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXPriceWidget.class, "priceDisclaimerIcon", "getPriceDisclaimerIcon()Lcom/expedia/android/design/component/UDSMoreInfoTrigger;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(LXPriceWidget.class, "viewModel", "getViewModel()Lcom/expedia/lx/infosite/price/viewmodel/LXPriceWidgetViewModelInterface;", 0))};
    public static final int $stable = 8;

    /* renamed from: activityTitleTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty activityTitleTextView;

    @NotNull
    private C83961b disposable;

    /* renamed from: fromPriceLabelTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty fromPriceLabelTextView;

    /* renamed from: loyaltyPointsMessageTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty loyaltyPointsMessageTextView;

    /* renamed from: perTicketTypeTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty perTicketTypeTextView;

    /* renamed from: priceDisclaimerIcon$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty priceDisclaimerIcon;

    /* renamed from: priceTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty priceTextView;

    /* renamed from: strikeThroughPriceTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty strikeThroughPriceTextView;

    /* renamed from: vbpContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty vbpContainer;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LXPriceWidget(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.activityTitleTextView = KotterKnifeKt.bindView(this, C16007R.id.activity_title);
        this.fromPriceLabelTextView = KotterKnifeKt.bindView(this, C16007R.id.from_price_label);
        this.strikeThroughPriceTextView = KotterKnifeKt.bindView(this, C16007R.id.strike_through_price);
        this.priceTextView = KotterKnifeKt.bindView(this, C16007R.id.price);
        this.perTicketTypeTextView = KotterKnifeKt.bindView(this, C16007R.id.price_per_ticket_type);
        this.vbpContainer = KotterKnifeKt.bindView(this, C16007R.id.vbp_container);
        this.loyaltyPointsMessageTextView = KotterKnifeKt.bindView(this, C16007R.id.loyalty_points_message);
        this.priceDisclaimerIcon = KotterKnifeKt.bindView(this, C16007R.id.price_disclaimer);
        View.inflate(context, C16007R.layout.lx_price_widget, this);
        this.disposable = new C83961b();
        this.viewModel = new NotNullObservableProperty<LXPriceWidgetViewModelInterface>() { // from class: com.expedia.lx.infosite.price.view.LXPriceWidget$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(LXPriceWidgetViewModelInterface newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                LXPriceWidgetViewModelInterface lXPriceWidgetViewModelInterface = newValue;
                this.this$0.getVbpContainer().setViewModel(lXPriceWidgetViewModelInterface.getVbpContainerViewModel());
                ViewOnClickExtensionsKt.subscribeOnClick(this.this$0.getVbpContainer(), this.this$0.getVbpContainer().getViewModel().getContainerClickObserver());
                ObservableViewExtensionsKt.subscribeTextAndVisibility(lXPriceWidgetViewModelInterface.getActivityTitleStream(), this.this$0.getActivityTitleTextView());
                ObservableViewExtensionsKt.subscribeTextAndVisibility(lXPriceWidgetViewModelInterface.getOriginalPriceStream(), this.this$0.getStrikeThroughPriceTextView());
                ObservableViewExtensionsKt.subscribeTextAndVisibility(lXPriceWidgetViewModelInterface.getPriceStream(), this.this$0.getPriceTextView());
                ObservableViewExtensionsKt.subscribeContentDescription(lXPriceWidgetViewModelInterface.getPriceContDescStream(), this.this$0.getPriceTextView());
                ObservableViewExtensionsKt.subscribeTextAndVisibility(lXPriceWidgetViewModelInterface.getPerTicketTypeStream(), this.this$0.getPerTicketTypeTextView());
                ObservableViewExtensionsKt.subscribeVisibility(lXPriceWidgetViewModelInterface.getVbpVisibility(), this.this$0.getFromPriceLabelTextView());
                ObservableViewExtensionsKt.subscribeVisibility(lXPriceWidgetViewModelInterface.getVbpVisibility(), this.this$0.getVbpContainer());
                ObservableViewExtensionsKt.subscribeTextAndVisibility(lXPriceWidgetViewModelInterface.getLoyaltyPointsStream(), this.this$0.getLoyaltyPointsMessageTextView());
                C78332b<Optional<String>> showPriceDisclaimerStream = lXPriceWidgetViewModelInterface.getShowPriceDisclaimerStream();
                final LXPriceWidget lXPriceWidget = this.this$0;
                showPriceDisclaimerStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.price.view.LXPriceWidget$viewModel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Optional<String> optional) {
                        String value = optional.getValue();
                        if (value == null || StringsKt.m130339n0(value)) {
                            lXPriceWidget.getPriceDisclaimerIcon().setVisibility(8);
                            return;
                        }
                        final UDSMoreInfoTrigger priceDisclaimerIcon = lXPriceWidget.getPriceDisclaimerIcon();
                        final LXPriceWidget lXPriceWidget2 = lXPriceWidget;
                        priceDisclaimerIcon.setVisibility(0);
                        priceDisclaimerIcon.setContentDescription(priceDisclaimerIcon.getResources().getString(C16007R.string.price_disclaimer_accessibility_text));
                        priceDisclaimerIcon.setMoreInfoTriggerClickListener(new View.OnClickListener() { // from class: com.expedia.lx.infosite.price.view.LXPriceWidget$viewModel$2$1$1$1
                            @Override // android.view.View.OnClickListener
                            public final void onClick(View view) throws Resources.NotFoundException {
                                LXPriceWidget lXPriceWidget3 = lXPriceWidget2;
                                Context context2 = view.getContext();
                                Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
                                String string = priceDisclaimerIcon.getResources().getString(C16007R.string.price_disclaimer_text);
                                Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                                lXPriceWidget3.showPriceDisclaimerDialog(context2, string);
                            }
                        });
                    }
                });
                this.this$0.setPriceTextSize(lXPriceWidgetViewModelInterface);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void setPriceTextSize(LXPriceWidgetViewModelInterface viewModel) {
        getStrikeThroughPriceTextView().setTextSize(0, viewModel.strikeThroughPriceTextSize());
        getPriceTextView().setTextAppearance(C10001R.style.Core_Text_600_Bold);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showPriceDisclaimerDialog(Context context, String message) {
        UDSAlertDialogBuilder uDSAlertDialogBuilder = new UDSAlertDialogBuilder(context);
        uDSAlertDialogBuilder.setMessage((CharSequence) message);
        uDSAlertDialogBuilder.setCancelable(true);
        uDSAlertDialogBuilder.setNegativeButton(C10001R.string.close_dialog, new DialogInterface.OnClickListener() { // from class: com.expedia.lx.infosite.price.view.a
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i14) {
                dialogInterface.dismiss();
            }
        });
        uDSAlertDialogBuilder.create();
        uDSAlertDialogBuilder.show();
    }

    public final void cleanUp() {
        this.disposable.m264282e();
    }

    @NotNull
    public final TextView getActivityTitleTextView() {
        return (TextView) this.activityTitleTextView.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final C83961b getDisposable() {
        return this.disposable;
    }

    @NotNull
    public final TextView getFromPriceLabelTextView() {
        return (TextView) this.fromPriceLabelTextView.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final TextView getLoyaltyPointsMessageTextView() {
        return (TextView) this.loyaltyPointsMessageTextView.getValue(this, $$delegatedProperties[6]);
    }

    @NotNull
    public final TextView getPerTicketTypeTextView() {
        return (TextView) this.perTicketTypeTextView.getValue(this, $$delegatedProperties[4]);
    }

    @NotNull
    public final UDSMoreInfoTrigger getPriceDisclaimerIcon() {
        return (UDSMoreInfoTrigger) this.priceDisclaimerIcon.getValue(this, $$delegatedProperties[7]);
    }

    @NotNull
    public final TextView getPriceTextView() {
        return (TextView) this.priceTextView.getValue(this, $$delegatedProperties[3]);
    }

    @NotNull
    public final TextView getStrikeThroughPriceTextView() {
        return (TextView) this.strikeThroughPriceTextView.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final LXTextInfoIconWidget getVbpContainer() {
        return (LXTextInfoIconWidget) this.vbpContainer.getValue(this, $$delegatedProperties[5]);
    }

    @NotNull
    public final LXPriceWidgetViewModelInterface getViewModel() {
        return (LXPriceWidgetViewModelInterface) this.viewModel.getValue(this, $$delegatedProperties[8]);
    }

    public final void setDisposable(@NotNull C83961b c83961b) {
        Intrinsics.checkNotNullParameter(c83961b, "<set-?>");
        this.disposable = c83961b;
    }

    public final void setViewModel(@NotNull LXPriceWidgetViewModelInterface lXPriceWidgetViewModelInterface) {
        Intrinsics.checkNotNullParameter(lXPriceWidgetViewModelInterface, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[8], lXPriceWidgetViewModelInterface);
    }

    public static /* synthetic */ void getActivityTitleTextView$annotations() {
    }

    public static /* synthetic */ void getDisposable$annotations() {
    }

    public static /* synthetic */ void getFromPriceLabelTextView$annotations() {
    }

    public static /* synthetic */ void getLoyaltyPointsMessageTextView$annotations() {
    }

    public static /* synthetic */ void getPerTicketTypeTextView$annotations() {
    }

    public static /* synthetic */ void getPriceDisclaimerIcon$annotations() {
    }

    public static /* synthetic */ void getPriceTextView$annotations() {
    }

    public static /* synthetic */ void getStrikeThroughPriceTextView$annotations() {
    }

    public static /* synthetic */ void getVbpContainer$annotations() {
    }
}
