package com.expedia.p125lx.infosite.discount;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.egcomponents.badge.BadgeWidget;
import com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.p125lx.C16007R;
import com.expedia.util.NotNullObservableProperty;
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
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;
import xs3.InterfaceC83962c;
import zs3.InterfaceC88517g;

/* compiled from: LXDiscountWidget.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\b\u0010\u001c\u001a\u00020\u001dH\u0014R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0010\u0010\u0011R+\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0013\u001a\u00020\u00148F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\u0019¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/lx/infosite/discount/LXDiscountWidget;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "likelyToSellOutTextView", "Lcom/eg/android/ui/components/TextView;", "getLikelyToSellOutTextView", "()Lcom/eg/android/ui/components/TextView;", "likelyToSellOutTextView$delegate", "Lkotlin/properties/ReadOnlyProperty;", "secondaryBadge", "Lcom/egcomponents/badge/BadgeWidget;", "getSecondaryBadge", "()Lcom/egcomponents/badge/BadgeWidget;", "secondaryBadge$delegate", "<set-?>", "Lcom/expedia/lx/infosite/discount/LXDiscountWidgetViewModel;", "viewModel", "getViewModel", "()Lcom/expedia/lx/infosite/discount/LXDiscountWidgetViewModel;", "setViewModel", "(Lcom/expedia/lx/infosite/discount/LXDiscountWidgetViewModel;)V", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "onDetachedFromWindow", "", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class LXDiscountWidget extends ConstraintLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(LXDiscountWidget.class, "likelyToSellOutTextView", "getLikelyToSellOutTextView()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(LXDiscountWidget.class, "secondaryBadge", "getSecondaryBadge()Lcom/egcomponents/badge/BadgeWidget;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(LXDiscountWidget.class, "viewModel", "getViewModel()Lcom/expedia/lx/infosite/discount/LXDiscountWidgetViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: likelyToSellOutTextView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty likelyToSellOutTextView;

    /* renamed from: secondaryBadge$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty secondaryBadge;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LXDiscountWidget(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.likelyToSellOutTextView = KotterKnifeKt.bindView(this, C16007R.id.likely_sell_out_message);
        this.secondaryBadge = KotterKnifeKt.bindView(this, C16007R.id.discount_badge);
        View.inflate(context, C16007R.layout.lx_discount_widget, this);
        this.viewModel = new NotNullObservableProperty<LXDiscountWidgetViewModel>() { // from class: com.expedia.lx.infosite.discount.LXDiscountWidget$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(LXDiscountWidgetViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                final LXDiscountWidgetViewModel lXDiscountWidgetViewModel = newValue;
                this.this$0.getSecondaryBadge().setViewModel(lXDiscountWidgetViewModel.getDiscountBadgeViewModel());
                AbstractC80849q<Boolean> abstractC80849qDoOnSubscribe = lXDiscountWidgetViewModel.getDiscountSectionVisibility().doOnSubscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.discount.LXDiscountWidget$viewModel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(InterfaceC83962c it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        lXDiscountWidgetViewModel.getCompositeDisposable().mo25118a(it);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(abstractC80849qDoOnSubscribe, "doOnSubscribe(...)");
                ObservableViewExtensionsKt.subscribeVisibility(abstractC80849qDoOnSubscribe, this.this$0);
                AbstractC80849q<String> abstractC80849qDoOnSubscribe2 = lXDiscountWidgetViewModel.getUrgencyMessageStream().doOnSubscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.discount.LXDiscountWidget$viewModel$2$2
                    @Override // zs3.InterfaceC88517g
                    public final void accept(InterfaceC83962c it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        lXDiscountWidgetViewModel.getCompositeDisposable().mo25118a(it);
                    }
                });
                Intrinsics.checkNotNullExpressionValue(abstractC80849qDoOnSubscribe2, "doOnSubscribe(...)");
                ObservableViewExtensionsKt.subscribeTextAndVisibility(abstractC80849qDoOnSubscribe2, this.this$0.getLikelyToSellOutTextView());
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView getLikelyToSellOutTextView() {
        return (TextView) this.likelyToSellOutTextView.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final BadgeWidget getSecondaryBadge() {
        return (BadgeWidget) this.secondaryBadge.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final LXDiscountWidgetViewModel getViewModel() {
        return (LXDiscountWidgetViewModel) this.viewModel.getValue(this, $$delegatedProperties[2]);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        getViewModel().getCompositeDisposable().dispose();
    }

    public final void setViewModel(@NotNull LXDiscountWidgetViewModel lXDiscountWidgetViewModel) {
        Intrinsics.checkNotNullParameter(lXDiscountWidgetViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[2], lXDiscountWidgetViewModel);
    }
}
