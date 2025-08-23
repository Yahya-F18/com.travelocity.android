package com.expedia.p125lx.infosite.textinfo;

import android.content.Context;
import android.content.DialogInterface;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.appcompat.app.DialogInterfaceC1561c;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.ViewExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.ViewOnClickExtensionsKt;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.bookings.widget.UDSAlertDialogBuilder;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.infosite.textinfo.vbp.view.LXVbpBreakdownWidget;
import com.expedia.util.NotNullObservableProperty;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.p063eg.android.p064ui.components.TextView;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function0;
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
import zs3.InterfaceC88517g;

/* compiled from: LXTextInfoIconWidget.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u001b\u0010\r\u001a\u00020\b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\t\u0010\n\u001a\u0004\b\u000b\u0010\fR\u001b\u0010\u0012\u001a\u00020\u000e8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000f\u0010\n\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0018\u001a\u00020\u00138BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00198BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001b\u0010\u001cR+\u0010&\u001a\u00020\u001e2\u0006\u0010\u001f\u001a\u00020\u001e8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%¨\u0006'"}, m122960d2 = {"Lcom/expedia/lx/infosite/textinfo/LXTextInfoIconWidget;", "Landroid/widget/LinearLayout;", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "Lcom/eg/android/ui/components/TextView;", "text$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getText", "()Lcom/eg/android/ui/components/TextView;", TextNodeElement.JSON_PROPERTY_TEXT, "Landroid/widget/ImageView;", "infoIcon$delegate", "getInfoIcon", "()Landroid/widget/ImageView;", "infoIcon", "Lcom/expedia/lx/infosite/textinfo/vbp/view/LXVbpBreakdownWidget;", "vbpBreakdownWidget$delegate", "Lkotlin/Lazy;", "getVbpBreakdownWidget", "()Lcom/expedia/lx/infosite/textinfo/vbp/view/LXVbpBreakdownWidget;", "vbpBreakdownWidget", "Landroidx/appcompat/app/c;", "vbpDialog$delegate", "getVbpDialog", "()Landroidx/appcompat/app/c;", "vbpDialog", "Lcom/expedia/lx/infosite/textinfo/LXTextInfoIconViewModel;", "<set-?>", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "getViewModel", "()Lcom/expedia/lx/infosite/textinfo/LXTextInfoIconViewModel;", "setViewModel", "(Lcom/expedia/lx/infosite/textinfo/LXTextInfoIconViewModel;)V", "viewModel", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class LXTextInfoIconWidget extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(LXTextInfoIconWidget.class, TextNodeElement.JSON_PROPERTY_TEXT, "getText()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXTextInfoIconWidget.class, "infoIcon", "getInfoIcon()Landroid/widget/ImageView;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(LXTextInfoIconWidget.class, "viewModel", "getViewModel()Lcom/expedia/lx/infosite/textinfo/LXTextInfoIconViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: infoIcon$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty infoIcon;

    /* renamed from: text$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty text;

    /* renamed from: vbpBreakdownWidget$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy vbpBreakdownWidget;

    /* renamed from: vbpDialog$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy vbpDialog;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LXTextInfoIconWidget(@NotNull final Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.text = KotterKnifeKt.bindView(this, C16007R.id.text);
        this.infoIcon = KotterKnifeKt.bindView(this, C16007R.id.info_icon);
        this.vbpBreakdownWidget = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.infosite.textinfo.b
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXTextInfoIconWidget.vbpBreakdownWidget_delegate$lambda$0(context, this);
            }
        });
        this.vbpDialog = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.lx.infosite.textinfo.c
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return LXTextInfoIconWidget.vbpDialog_delegate$lambda$2(context, this);
            }
        });
        View.inflate(context, C16007R.layout.text_info_icon_widget, this);
        this.viewModel = new NotNullObservableProperty<LXTextInfoIconViewModel>() { // from class: com.expedia.lx.infosite.textinfo.LXTextInfoIconWidget$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(LXTextInfoIconViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                final LXTextInfoIconViewModel lXTextInfoIconViewModel = newValue;
                this.this$0.getVbpBreakdownWidget().setViewModel(lXTextInfoIconViewModel.getLxVbpBreakdownViewModel());
                C78332b<List<String>> textStream = lXTextInfoIconViewModel.getTextStream();
                final LXTextInfoIconWidget lXTextInfoIconWidget = this.this$0;
                textStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.textinfo.LXTextInfoIconWidget$viewModel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(List<String> list) {
                        TextView text = lXTextInfoIconWidget.getText();
                        Intrinsics.m123812g(list);
                        text.setText(CollectionsKt.m123302E0(list, "\n", null, null, 0, null, null, 62, null));
                        ViewExtensionsKt.setVisibility(lXTextInfoIconWidget, !list.isEmpty());
                    }
                });
                C78332b<String> contentDescStream = lXTextInfoIconViewModel.getContentDescStream();
                final LXTextInfoIconWidget lXTextInfoIconWidget2 = this.this$0;
                contentDescStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.textinfo.LXTextInfoIconWidget$viewModel$2$2
                    @Override // zs3.InterfaceC88517g
                    public final void accept(String str) {
                        TextView text = lXTextInfoIconWidget2.getText();
                        Intrinsics.m123812g(str);
                        ViewExtensionsKt.appendRoleContDesc(text, str, C10001R.string.accessibility_cont_desc_role_button);
                    }
                });
                ObservableViewExtensionsKt.subscribeVisibility(lXTextInfoIconViewModel.getInfoIconVisibilityStream(), this.this$0.getInfoIcon());
                ViewOnClickExtensionsKt.subscribeOnClick(this.this$0, lXTextInfoIconViewModel.getContainerClickObserver());
                C78332b<Unit> showDialogStream = lXTextInfoIconViewModel.getShowDialogStream();
                final LXTextInfoIconWidget lXTextInfoIconWidget3 = this.this$0;
                showDialogStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.textinfo.LXTextInfoIconWidget$viewModel$2$3
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        lXTextInfoIconWidget3.getVbpDialog().show();
                        lXTextInfoIconViewModel.getLxDependencySource().getLxInfositeTracking().trackLinkLXPriceBreakUpOpen();
                    }
                });
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ImageView getInfoIcon() {
        return (ImageView) this.infoIcon.getValue(this, $$delegatedProperties[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView getText() {
        return (TextView) this.text.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LXVbpBreakdownWidget getVbpBreakdownWidget() {
        return (LXVbpBreakdownWidget) this.vbpBreakdownWidget.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final DialogInterfaceC1561c getVbpDialog() {
        return (DialogInterfaceC1561c) this.vbpDialog.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final LXVbpBreakdownWidget vbpBreakdownWidget_delegate$lambda$0(Context context, LXTextInfoIconWidget lXTextInfoIconWidget) {
        View viewInflate = LayoutInflater.from(context).inflate(C16007R.layout.lx_vbp_breakdown_widget, (ViewGroup) lXTextInfoIconWidget, false);
        Intrinsics.m123813h(viewInflate, "null cannot be cast to non-null type com.expedia.lx.infosite.textinfo.vbp.view.LXVbpBreakdownWidget");
        return (LXVbpBreakdownWidget) viewInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DialogInterfaceC1561c vbpDialog_delegate$lambda$2(Context context, final LXTextInfoIconWidget lXTextInfoIconWidget) {
        DialogInterfaceC1561c dialogInterfaceC1561cCreate = new UDSAlertDialogBuilder(context).setPositiveButton(C16007R.string.button_done, new DialogInterface.OnClickListener() { // from class: com.expedia.lx.infosite.textinfo.d
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i14) {
                LXTextInfoIconWidget.vbpDialog_delegate$lambda$2$lambda$1(this.f53226d, dialogInterface, i14);
            }
        }).setCancelable(false).setView((View) lXTextInfoIconWidget.getVbpBreakdownWidget()).create();
        Intrinsics.checkNotNullExpressionValue(dialogInterfaceC1561cCreate, "create(...)");
        return dialogInterfaceC1561cCreate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void vbpDialog_delegate$lambda$2$lambda$1(LXTextInfoIconWidget lXTextInfoIconWidget, DialogInterface dialogInterface, int i14) {
        dialogInterface.dismiss();
        lXTextInfoIconWidget.getViewModel().getLxDependencySource().getLxInfositeTracking().trackLinkLXPriceBreakUpClose();
    }

    @NotNull
    public final LXTextInfoIconViewModel getViewModel() {
        return (LXTextInfoIconViewModel) this.viewModel.getValue(this, $$delegatedProperties[2]);
    }

    public final void setViewModel(@NotNull LXTextInfoIconViewModel lXTextInfoIconViewModel) {
        Intrinsics.checkNotNullParameter(lXTextInfoIconViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[2], lXTextInfoIconViewModel);
    }
}
