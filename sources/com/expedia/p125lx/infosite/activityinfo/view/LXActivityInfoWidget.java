package com.expedia.p125lx.infosite.activityinfo.view;

import android.content.Context;
import android.content.DialogInterface;
import android.content.res.Resources;
import android.text.Layout;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewStub;
import android.view.ViewTreeObserver;
import android.widget.LinearLayout;
import androidx.appcompat.app.DialogInterfaceC1561c;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.UDSLink;
import com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.ViewOnClickExtensionsKt;
import com.expedia.bookings.androidcommon.utils.AccessibilityUtil;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.widget.UDSAlertDialogBuilder;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.infosite.activityinfo.ActivityContent;
import com.expedia.p125lx.infosite.activityinfo.Content;
import com.expedia.p125lx.infosite.activityinfo.viewmodel.LXActivityInfoWidgetViewModel;
import com.expedia.util.NotNullObservableProperty;
import com.expediagroup.egds.tokens.C18515R;
import com.p063eg.android.p064ui.components.TextView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: LXActivityInfoWidget.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\bH\u0002¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\u0010\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0012\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0012\u0010\u0013J\u0017\u0010\u0014\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\nH\u0014¢\u0006\u0004\b\u0016\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u001b\u0010\u001f\u001a\u00020\u001a8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u001b\u0010\"\u001a\u00020\u001a8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\u001eR\u001b\u0010'\u001a\u00020#8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b$\u0010\u001c\u001a\u0004\b%\u0010&R\u001b\u0010,\u001a\u00020(8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b)\u0010\u001c\u001a\u0004\b*\u0010+R\"\u0010.\u001a\u00020-8\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R+\u0010<\u001a\u0002042\u0006\u00105\u001a\u0002048F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;¨\u0006="}, m122960d2 = {"Lcom/expedia/lx/infosite/activityinfo/view/LXActivityInfoWidget;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attributeSet", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/expedia/lx/infosite/activityinfo/ActivityContent;", "info", "", "showDescriptiveInfoView", "(Lcom/expedia/lx/infosite/activityinfo/ActivityContent;)V", "", "title", "description", "showDescriptiveInfoDialog", "(Ljava/lang/String;Ljava/lang/String;)V", "showEnlistedInfoView", "()V", "prepareEnlistedInfoDialog", "(Ljava/lang/String;)V", "onDetachedFromWindow", "Landroid/util/AttributeSet;", "getAttributeSet", "()Landroid/util/AttributeSet;", "Lcom/eg/android/ui/components/TextView;", "infoTitleText$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getInfoTitleText", "()Lcom/eg/android/ui/components/TextView;", "infoTitleText", "infoDescriptionText$delegate", "getInfoDescriptionText", "infoDescriptionText", "Landroid/view/ViewStub;", "enlistedInfoWidgetViewStub$delegate", "getEnlistedInfoWidgetViewStub", "()Landroid/view/ViewStub;", "enlistedInfoWidgetViewStub", "Lcom/expedia/android/design/component/UDSLink;", "seeMoreText$delegate", "getSeeMoreText", "()Lcom/expedia/android/design/component/UDSLink;", "seeMoreText", "Landroidx/appcompat/app/c;", "enlistedInfoDialog", "Landroidx/appcompat/app/c;", "getEnlistedInfoDialog", "()Landroidx/appcompat/app/c;", "setEnlistedInfoDialog", "(Landroidx/appcompat/app/c;)V", "Lcom/expedia/lx/infosite/activityinfo/viewmodel/LXActivityInfoWidgetViewModel;", "<set-?>", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "getViewModel", "()Lcom/expedia/lx/infosite/activityinfo/viewmodel/LXActivityInfoWidgetViewModel;", "setViewModel", "(Lcom/expedia/lx/infosite/activityinfo/viewmodel/LXActivityInfoWidgetViewModel;)V", "viewModel", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class LXActivityInfoWidget extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(LXActivityInfoWidget.class, "infoTitleText", "getInfoTitleText()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXActivityInfoWidget.class, "infoDescriptionText", "getInfoDescriptionText()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXActivityInfoWidget.class, "enlistedInfoWidgetViewStub", "getEnlistedInfoWidgetViewStub()Landroid/view/ViewStub;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXActivityInfoWidget.class, "seeMoreText", "getSeeMoreText()Lcom/expedia/android/design/component/UDSLink;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(LXActivityInfoWidget.class, "viewModel", "getViewModel()Lcom/expedia/lx/infosite/activityinfo/viewmodel/LXActivityInfoWidgetViewModel;", 0))};
    public static final int $stable = 8;

    @NotNull
    private final AttributeSet attributeSet;
    public DialogInterfaceC1561c enlistedInfoDialog;

    /* renamed from: enlistedInfoWidgetViewStub$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty enlistedInfoWidgetViewStub;

    /* renamed from: infoDescriptionText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty infoDescriptionText;

    /* renamed from: infoTitleText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty infoTitleText;

    /* renamed from: seeMoreText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty seeMoreText;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LXActivityInfoWidget(@NotNull Context context, @NotNull AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attributeSet, "attributeSet");
        this.attributeSet = attributeSet;
        this.infoTitleText = KotterKnifeKt.bindView(this, C16007R.id.info_title_text);
        this.infoDescriptionText = KotterKnifeKt.bindView(this, C16007R.id.info_description_text);
        this.enlistedInfoWidgetViewStub = KotterKnifeKt.bindView(this, C16007R.id.enlisted_info_widget_view_stub);
        this.seeMoreText = KotterKnifeKt.bindView(this, C16007R.id.see_more_text);
        View.inflate(context, C16007R.layout.lx_activity_info_widget, this);
        this.viewModel = new NotNullObservableProperty<LXActivityInfoWidgetViewModel>() { // from class: com.expedia.lx.infosite.activityinfo.view.LXActivityInfoWidget$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(LXActivityInfoWidgetViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                LXActivityInfoWidgetViewModel lXActivityInfoWidgetViewModel = newValue;
                ObservableViewExtensionsKt.subscribeTextAndVisibility(lXActivityInfoWidgetViewModel.getInfoTitleStream(), this.this$0.getInfoTitleText());
                ObservableViewExtensionsKt.subscribeTextAndVisibility(lXActivityInfoWidgetViewModel.getInfoDescriptionStream(), this.this$0.getInfoDescriptionText());
                ObservableViewExtensionsKt.subscribeTextAndVisibility(lXActivityInfoWidgetViewModel.getSeeMoreTextStream(), this.this$0.getSeeMoreText());
                ObservableViewExtensionsKt.subscribeContentDescription(lXActivityInfoWidgetViewModel.getSeeMoreContDescStream(), this.this$0.getSeeMoreText());
                C78332b<ActivityContent> showDescriptiveInfoStream = lXActivityInfoWidgetViewModel.getShowDescriptiveInfoStream();
                final LXActivityInfoWidget lXActivityInfoWidget = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe = showDescriptiveInfoStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.activityinfo.view.LXActivityInfoWidget$viewModel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(ActivityContent activityContent) {
                        LXActivityInfoWidget lXActivityInfoWidget2 = lXActivityInfoWidget;
                        Intrinsics.m123812g(activityContent);
                        lXActivityInfoWidget2.showDescriptiveInfoView(activityContent);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, lXActivityInfoWidgetViewModel.getCompositeDisposable());
                C78332b<Unit> showEnlistedInfoStream = lXActivityInfoWidgetViewModel.getShowEnlistedInfoStream();
                final LXActivityInfoWidget lXActivityInfoWidget2 = this.this$0;
                InterfaceC83962c interfaceC83962cSubscribe2 = showEnlistedInfoStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.activityinfo.view.LXActivityInfoWidget$viewModel$2$2
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        lXActivityInfoWidget2.showEnlistedInfoView();
                    }
                });
                Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
                DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, lXActivityInfoWidgetViewModel.getCompositeDisposable());
                ViewOnClickExtensionsKt.subscribeOnClick(this.this$0.getSeeMoreText(), lXActivityInfoWidgetViewModel.getSeeMoreClickStream());
                this.this$0.getSeeMoreText().setImportantForAccessibility(lXActivityInfoWidgetViewModel.isMoreButtonImportantForAccessibility() ? 1 : 2);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void prepareEnlistedInfoDialog(String title) throws Resources.NotFoundException {
        int dimensionPixelSize = getResources().getDimensionPixelSize(C18515R.dimen.sizing__6x);
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        LXEnlistedInfoWidget lXEnlistedInfoWidget = new LXEnlistedInfoWidget(context, null);
        lXEnlistedInfoWidget.setPadding(dimensionPixelSize, dimensionPixelSize, dimensionPixelSize, dimensionPixelSize);
        lXEnlistedInfoWidget.setViewModel(getViewModel().getEnlistedInfoDialogViewModel());
        Context context2 = getContext();
        Intrinsics.checkNotNullExpressionValue(context2, "getContext(...)");
        UDSAlertDialogBuilder uDSAlertDialogBuilder = new UDSAlertDialogBuilder(context2);
        uDSAlertDialogBuilder.setTitle((CharSequence) title);
        uDSAlertDialogBuilder.setView((View) lXEnlistedInfoWidget);
        uDSAlertDialogBuilder.setNegativeButton(C9671R.string.toolbar_nav_icon_close_cont_desc, new DialogInterface.OnClickListener() { // from class: com.expedia.lx.infosite.activityinfo.view.c
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i14) {
                dialogInterface.dismiss();
            }
        });
        uDSAlertDialogBuilder.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.expedia.lx.infosite.activityinfo.view.d
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                LXActivityInfoWidget.prepareEnlistedInfoDialog$lambda$4(this.f53188d, dialogInterface);
            }
        });
        setEnlistedInfoDialog(uDSAlertDialogBuilder.create());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void prepareEnlistedInfoDialog$lambda$4(LXActivityInfoWidget lXActivityInfoWidget, DialogInterface dialogInterface) {
        lXActivityInfoWidget.getViewModel().trackLXLinkActivityInfoPopUpDone();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showDescriptiveInfoDialog(String title, String description) {
        Context context = getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        UDSAlertDialogBuilder uDSAlertDialogBuilder = new UDSAlertDialogBuilder(context);
        uDSAlertDialogBuilder.setTitle((CharSequence) title);
        View viewInflate = View.inflate(getContext(), C16007R.layout.lx_alert_dialog_message, null);
        ((TextView) viewInflate.findViewById(C16007R.id.description)).setText(getViewModel().getHtmlContent(description));
        uDSAlertDialogBuilder.setView(viewInflate);
        uDSAlertDialogBuilder.setNegativeButton(C9671R.string.toolbar_nav_icon_close_cont_desc, new DialogInterface.OnClickListener() { // from class: com.expedia.lx.infosite.activityinfo.view.a
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i14) {
                dialogInterface.dismiss();
            }
        });
        uDSAlertDialogBuilder.setOnDismissListener(new DialogInterface.OnDismissListener() { // from class: com.expedia.lx.infosite.activityinfo.view.b
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                LXActivityInfoWidget.showDescriptiveInfoDialog$lambda$2(this.f53187d, dialogInterface);
            }
        });
        AccessibilityUtil accessibilityUtil = AccessibilityUtil.INSTANCE;
        DialogInterfaceC1561c dialogInterfaceC1561cShow = uDSAlertDialogBuilder.show();
        Intrinsics.checkNotNullExpressionValue(dialogInterfaceC1561cShow, "show(...)");
        accessibilityUtil.setFocusOnDialogTitle(dialogInterfaceC1561cShow, 1000L);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void showDescriptiveInfoDialog$lambda$2(LXActivityInfoWidget lXActivityInfoWidget, DialogInterface dialogInterface) {
        lXActivityInfoWidget.getViewModel().trackLXLinkActivityInfoPopUpDone();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showDescriptiveInfoView(final ActivityContent info) {
        getInfoDescriptionText().getViewTreeObserver().addOnGlobalLayoutListener(new ViewTreeObserver.OnGlobalLayoutListener() { // from class: com.expedia.lx.infosite.activityinfo.view.LXActivityInfoWidget.showDescriptiveInfoView.1
            @Override // android.view.ViewTreeObserver.OnGlobalLayoutListener
            public void onGlobalLayout() {
                LXActivityInfoWidget.this.getInfoDescriptionText().getViewTreeObserver().removeOnGlobalLayoutListener(this);
                Layout layout = LXActivityInfoWidget.this.getInfoDescriptionText().getLayout();
                if (layout != null) {
                    if (layout.getLineCount() > info.getMaxLines()) {
                        LXActivityInfoWidget.this.getViewModel().getSeeMoreTextStream().onNext(info.getSeeMoreText());
                        LXActivityInfoWidget.this.getInfoDescriptionText().setMaxLines(info.getMaxLines());
                    } else {
                        LXActivityInfoWidget.this.getViewModel().getSeeMoreTextStream().onNext("");
                        LXActivityInfoWidget.this.getInfoDescriptionText().setMaxLines(layout.getLineCount());
                    }
                    LXActivityInfoWidget.this.getInfoDescriptionText().setContentDescription(LXActivityInfoWidget.this.getInfoDescriptionText().getText().subSequence(layout.getLineStart(0), layout.getLineEnd(LXActivityInfoWidget.this.getInfoDescriptionText().getMaxLines())).toString());
                }
            }
        });
        Content content = info.getContent();
        Intrinsics.m123813h(content, "null cannot be cast to non-null type com.expedia.lx.infosite.activityinfo.Content.DescriptiveInfo");
        final String description = ((Content.DescriptiveInfo) content).getDescription();
        InterfaceC83962c interfaceC83962cSubscribe = getViewModel().getSeeMoreClickStream().subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.activityinfo.view.LXActivityInfoWidget.showDescriptiveInfoView.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                LXActivityInfoWidget.this.showDescriptiveInfoDialog(info.getTitle(), description);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, getViewModel().getCompositeDisposable());
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showEnlistedInfoView() {
        View viewInflate = getEnlistedInfoWidgetViewStub().inflate();
        Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type com.expedia.lx.infosite.activityinfo.view.LXEnlistedInfoWidget");
        ((LXEnlistedInfoWidget) viewInflate).setViewModel(getViewModel().getEnlistedInfoWidgetViewModel());
        InterfaceC83962c interfaceC83962cSubscribe = getViewModel().getPrepareEnlistedInfoDialogStream().subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.activityinfo.view.LXActivityInfoWidget.showEnlistedInfoView.1
            @Override // zs3.InterfaceC88517g
            public final void accept(String str) throws Resources.NotFoundException {
                LXActivityInfoWidget lXActivityInfoWidget = LXActivityInfoWidget.this;
                Intrinsics.m123812g(str);
                lXActivityInfoWidget.prepareEnlistedInfoDialog(str);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe, getViewModel().getCompositeDisposable());
        InterfaceC83962c interfaceC83962cSubscribe2 = getViewModel().getSeeMoreClickStream().subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.activityinfo.view.LXActivityInfoWidget.showEnlistedInfoView.2
            @Override // zs3.InterfaceC88517g
            public final void accept(Unit unit) {
                LXActivityInfoWidget.this.getEnlistedInfoDialog().show();
                AccessibilityUtil.INSTANCE.setFocusOnDialogTitle(LXActivityInfoWidget.this.getEnlistedInfoDialog(), 1000L);
            }
        });
        Intrinsics.checkNotNullExpressionValue(interfaceC83962cSubscribe2, "subscribe(...)");
        DisposableExtensionsKt.addTo(interfaceC83962cSubscribe2, getViewModel().getCompositeDisposable());
    }

    @NotNull
    public final AttributeSet getAttributeSet() {
        return this.attributeSet;
    }

    @NotNull
    public final DialogInterfaceC1561c getEnlistedInfoDialog() {
        DialogInterfaceC1561c dialogInterfaceC1561c = this.enlistedInfoDialog;
        if (dialogInterfaceC1561c != null) {
            return dialogInterfaceC1561c;
        }
        Intrinsics.m123828w("enlistedInfoDialog");
        return null;
    }

    @NotNull
    public final ViewStub getEnlistedInfoWidgetViewStub() {
        return (ViewStub) this.enlistedInfoWidgetViewStub.getValue(this, $$delegatedProperties[2]);
    }

    @NotNull
    public final TextView getInfoDescriptionText() {
        return (TextView) this.infoDescriptionText.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final TextView getInfoTitleText() {
        return (TextView) this.infoTitleText.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final UDSLink getSeeMoreText() {
        return (UDSLink) this.seeMoreText.getValue(this, $$delegatedProperties[3]);
    }

    @NotNull
    public final LXActivityInfoWidgetViewModel getViewModel() {
        return (LXActivityInfoWidgetViewModel) this.viewModel.getValue(this, $$delegatedProperties[4]);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewModel().getCompositeDisposable().dispose();
    }

    public final void setEnlistedInfoDialog(@NotNull DialogInterfaceC1561c dialogInterfaceC1561c) {
        Intrinsics.checkNotNullParameter(dialogInterfaceC1561c, "<set-?>");
        this.enlistedInfoDialog = dialogInterfaceC1561c;
    }

    public final void setViewModel(@NotNull LXActivityInfoWidgetViewModel lXActivityInfoWidgetViewModel) {
        Intrinsics.checkNotNullParameter(lXActivityInfoWidgetViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[4], lXActivityInfoWidgetViewModel);
    }
}
