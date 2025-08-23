package com.expedia.p125lx.error;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import com.expedia.android.design.component.UDSButton;
import com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.ViewOnClickExtensionsKt;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.p125lx.C16007R;
import com.expedia.util.NotNullObservableProperty;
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
import vt3.C78331a;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: LXErrorWidget.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0006\u0010$\u001a\u00020%R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0013\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0015\u0010\r\u001a\u0004\b\u0014\u0010\u0011R\u001b\u0010\u0016\u001a\u00020\u00178BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\r\u001a\u0004\b\u0018\u0010\u0019R+\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001c8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\"\u0010#\u001a\u0004\b\u001e\u0010\u001f\"\u0004\b \u0010!¨\u0006&"}, m122960d2 = {"Lcom/expedia/lx/error/LXErrorWidget;", "Landroid/widget/FrameLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "errorImage", "Landroid/widget/ImageView;", "getErrorImage", "()Landroid/widget/ImageView;", "errorImage$delegate", "Lkotlin/properties/ReadOnlyProperty;", "errorTitle", "Landroid/widget/TextView;", "getErrorTitle", "()Landroid/widget/TextView;", "errorTitle$delegate", "errorSubtitle", "getErrorSubtitle", "errorSubtitle$delegate", "errorButton", "Lcom/expedia/android/design/component/UDSButton;", "getErrorButton", "()Lcom/expedia/android/design/component/UDSButton;", "errorButton$delegate", "<set-?>", "Lcom/expedia/lx/error/LXErrorViewModel;", "viewModel", "getViewModel", "()Lcom/expedia/lx/error/LXErrorViewModel;", "setViewModel", "(Lcom/expedia/lx/error/LXErrorViewModel;)V", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "reset", "", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes2.dex */
public final class LXErrorWidget extends FrameLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(LXErrorWidget.class, "errorImage", "getErrorImage()Landroid/widget/ImageView;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXErrorWidget.class, "errorTitle", "getErrorTitle()Landroid/widget/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXErrorWidget.class, "errorSubtitle", "getErrorSubtitle()Landroid/widget/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXErrorWidget.class, "errorButton", "getErrorButton()Lcom/expedia/android/design/component/UDSButton;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(LXErrorWidget.class, "viewModel", "getViewModel()Lcom/expedia/lx/error/LXErrorViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: errorButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty errorButton;

    /* renamed from: errorImage$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty errorImage;

    /* renamed from: errorSubtitle$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty errorSubtitle;

    /* renamed from: errorTitle$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty errorTitle;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LXErrorWidget(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.errorImage = KotterKnifeKt.bindView(this, C16007R.id.error_image);
        this.errorTitle = KotterKnifeKt.bindView(this, C16007R.id.error_title);
        this.errorSubtitle = KotterKnifeKt.bindView(this, C16007R.id.error_subtitle);
        this.errorButton = KotterKnifeKt.bindView(this, C16007R.id.error_action_button);
        View.inflate(context, C16007R.layout.lx_error_widget, this);
        this.viewModel = new NotNullObservableProperty<LXErrorViewModel>() { // from class: com.expedia.lx.error.LXErrorWidget$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(LXErrorViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                LXErrorViewModel lXErrorViewModel = newValue;
                C78332b<Unit> resetView = lXErrorViewModel.getResetView();
                final LXErrorWidget lXErrorWidget = this.this$0;
                resetView.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.error.LXErrorWidget$viewModel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        lXErrorWidget.reset();
                    }
                });
                C78331a<Integer> imageObservable = lXErrorViewModel.getImageObservable();
                final LXErrorWidget lXErrorWidget2 = this.this$0;
                imageObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.error.LXErrorWidget$viewModel$2$2
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Integer num) {
                        ImageView errorImage = lXErrorWidget2.getErrorImage();
                        Intrinsics.m123812g(num);
                        errorImage.setImageResource(num.intValue());
                        lXErrorWidget2.getErrorImage().setVisibility(0);
                    }
                });
                C78331a<String> buttonOneTextObservable = lXErrorViewModel.getButtonOneTextObservable();
                final LXErrorWidget lXErrorWidget3 = this.this$0;
                buttonOneTextObservable.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.error.LXErrorWidget$viewModel$2$3
                    @Override // zs3.InterfaceC88517g
                    public final void accept(String str) {
                        lXErrorWidget3.getErrorButton().setText(str);
                        lXErrorWidget3.getErrorButton().setVisibility(0);
                    }
                });
                ObservableViewExtensionsKt.subscribeTextAndVisibility(lXErrorViewModel.getTitleObservable(), this.this$0.getErrorTitle());
                ObservableViewExtensionsKt.subscribeTextAndVisibility(lXErrorViewModel.getErrorMessageObservable(), this.this$0.getErrorSubtitle());
                ObservableViewExtensionsKt.subscribeTextAndVisibility(lXErrorViewModel.getSubTitleObservable(), this.this$0.getErrorSubtitle());
                ViewOnClickExtensionsKt.subscribeOnClick(this.this$0.getErrorButton(), lXErrorViewModel.getErrorButtonClickedObservable());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UDSButton getErrorButton() {
        return (UDSButton) this.errorButton.getValue(this, $$delegatedProperties[3]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final ImageView getErrorImage() {
        return (ImageView) this.errorImage.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView getErrorSubtitle() {
        return (TextView) this.errorSubtitle.getValue(this, $$delegatedProperties[2]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView getErrorTitle() {
        return (TextView) this.errorTitle.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final LXErrorViewModel getViewModel() {
        return (LXErrorViewModel) this.viewModel.getValue(this, $$delegatedProperties[4]);
    }

    public final void reset() {
        getErrorImage().setVisibility(8);
        getErrorTitle().setVisibility(8);
        getErrorSubtitle().setVisibility(8);
        getErrorButton().setVisibility(8);
    }

    public final void setViewModel(@NotNull LXErrorViewModel lXErrorViewModel) {
        Intrinsics.checkNotNullParameter(lXErrorViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[4], lXErrorViewModel);
    }
}
