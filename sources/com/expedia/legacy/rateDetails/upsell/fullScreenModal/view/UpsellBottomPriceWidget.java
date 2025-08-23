package com.expedia.legacy.rateDetails.upsell.fullScreenModal.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.TextView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.flights.C14424R;
import com.expedia.legacy.rateDetails.upsell.fullScreenModal.viewModel.UpsellBottomPriceWidgetManager;
import com.expedia.util.NotNullObservableProperty;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: UpsellBottomPriceWidget.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/legacy/rateDetails/upsell/fullScreenModal/view/UpsellBottomPriceWidget;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "totalPrice", "Landroid/widget/TextView;", "getTotalPrice", "()Landroid/widget/TextView;", "totalPrice$delegate", "Lkotlin/Lazy;", "<set-?>", "Lcom/expedia/legacy/rateDetails/upsell/fullScreenModal/viewModel/UpsellBottomPriceWidgetManager;", "upsellBottomPriceWidgetManager", "getUpsellBottomPriceWidgetManager", "()Lcom/expedia/legacy/rateDetails/upsell/fullScreenModal/viewModel/UpsellBottomPriceWidgetManager;", "setUpsellBottomPriceWidgetManager", "(Lcom/expedia/legacy/rateDetails/upsell/fullScreenModal/viewModel/UpsellBottomPriceWidgetManager;)V", "upsellBottomPriceWidgetManager$delegate", "Lkotlin/properties/ReadWriteProperty;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class UpsellBottomPriceWidget extends ConstraintLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123844h(new MutablePropertyReference1Impl(UpsellBottomPriceWidget.class, "upsellBottomPriceWidgetManager", "getUpsellBottomPriceWidgetManager()Lcom/expedia/legacy/rateDetails/upsell/fullScreenModal/viewModel/UpsellBottomPriceWidgetManager;", 0))};
    public static final int $stable = 8;

    /* renamed from: totalPrice$delegate, reason: from kotlin metadata */
    @NotNull
    private final Lazy totalPrice;

    /* renamed from: upsellBottomPriceWidgetManager$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty upsellBottomPriceWidgetManager;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public UpsellBottomPriceWidget(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.totalPrice = LazyKt__LazyJVMKt.m122956b(new Function0() { // from class: com.expedia.legacy.rateDetails.upsell.fullScreenModal.view.a
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return UpsellBottomPriceWidget.totalPrice_delegate$lambda$0(this.f53116d);
            }
        });
        this.upsellBottomPriceWidgetManager = new NotNullObservableProperty<UpsellBottomPriceWidgetManager>() { // from class: com.expedia.legacy.rateDetails.upsell.fullScreenModal.view.UpsellBottomPriceWidget$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(UpsellBottomPriceWidgetManager newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                C78332b<String> viewPriceSubject = newValue.getViewPriceSubject();
                final UpsellBottomPriceWidget upsellBottomPriceWidget = this.this$0;
                viewPriceSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.legacy.rateDetails.upsell.fullScreenModal.view.UpsellBottomPriceWidget$upsellBottomPriceWidgetManager$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(String str) {
                        upsellBottomPriceWidget.getTotalPrice().setText(str);
                    }
                });
            }
        };
        View.inflate(context, C14424R.layout.upsell_bottom_price_widget, this);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TextView getTotalPrice() {
        Object value = this.totalPrice.getValue();
        Intrinsics.checkNotNullExpressionValue(value, "getValue(...)");
        return (TextView) value;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final TextView totalPrice_delegate$lambda$0(UpsellBottomPriceWidget upsellBottomPriceWidget) {
        return (TextView) upsellBottomPriceWidget.findViewById(C14424R.id.total_price);
    }

    @NotNull
    public final UpsellBottomPriceWidgetManager getUpsellBottomPriceWidgetManager() {
        return (UpsellBottomPriceWidgetManager) this.upsellBottomPriceWidgetManager.getValue(this, $$delegatedProperties[0]);
    }

    public final void setUpsellBottomPriceWidgetManager(@NotNull UpsellBottomPriceWidgetManager upsellBottomPriceWidgetManager) {
        Intrinsics.checkNotNullParameter(upsellBottomPriceWidgetManager, "<set-?>");
        this.upsellBottomPriceWidgetManager.setValue(this, $$delegatedProperties[0], upsellBottomPriceWidgetManager);
    }
}
