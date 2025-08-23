package com.expedia.bookings.itin.common.pricing.bundle;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt;
import com.expedia.bookings.androidcommon.utils.C10637Ui;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.util.NotNullObservableProperty;
import kotlin.Deprecated;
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
import zs3.InterfaceC88517g;

/* compiled from: ItinPricingBundleView.kt */
@Deprecated
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u001b\u0010\b\u001a\u00020\u00018FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000e8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u0016"}, m122960d2 = {"Lcom/expedia/bookings/itin/common/pricing/bundle/ItinPricingBundleView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "bundleContainerView", "getBundleContainerView", "()Landroid/widget/LinearLayout;", "bundleContainerView$delegate", "Lkotlin/properties/ReadOnlyProperty;", "<set-?>", "Lcom/expedia/bookings/itin/common/pricing/bundle/ItinPricingBundleDescriptionViewModel;", "viewModel", "getViewModel", "()Lcom/expedia/bookings/itin/common/pricing/bundle/ItinPricingBundleDescriptionViewModel;", "setViewModel", "(Lcom/expedia/bookings/itin/common/pricing/bundle/ItinPricingBundleDescriptionViewModel;)V", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class ItinPricingBundleView extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(ItinPricingBundleView.class, "bundleContainerView", "getBundleContainerView()Landroid/widget/LinearLayout;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(ItinPricingBundleView.class, "viewModel", "getViewModel()Lcom/expedia/bookings/itin/common/pricing/bundle/ItinPricingBundleDescriptionViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: bundleContainerView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty bundleContainerView;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    public ItinPricingBundleView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.bundleContainerView = KotterKnifeKt.bindView(this, C9867R.id.itin_price_bundle_container_view);
        this.viewModel = new NotNullObservableProperty<ItinPricingBundleDescriptionViewModel>() { // from class: com.expedia.bookings.itin.common.pricing.bundle.ItinPricingBundleView$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(ItinPricingBundleDescriptionViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                ItinPricingBundleDescriptionViewModel itinPricingBundleDescriptionViewModel = newValue;
                ObservableViewExtensionsKt.subscribeVisibility(itinPricingBundleDescriptionViewModel.getBundleContainerViewVisibilitySubject(), this.this$0);
                C78332b<Unit> bundleContainerResetSubject = itinPricingBundleDescriptionViewModel.getBundleContainerResetSubject();
                final ItinPricingBundleView itinPricingBundleView = this.this$0;
                bundleContainerResetSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.common.pricing.bundle.ItinPricingBundleView$viewModel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        itinPricingBundleView.getBundleContainerView().removeAllViews();
                    }
                });
                C78332b<String> bundleProductDescriptionSubject = itinPricingBundleDescriptionViewModel.getBundleProductDescriptionSubject();
                final ItinPricingBundleView itinPricingBundleView2 = this.this$0;
                bundleProductDescriptionSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.common.pricing.bundle.ItinPricingBundleView$viewModel$2$2
                    @Override // zs3.InterfaceC88517g
                    public final void accept(String str) {
                        View viewInflate = C10637Ui.inflate(C9867R.layout.itin_price_bundle_item_view, itinPricingBundleView2, false);
                        Intrinsics.checkNotNullExpressionValue(viewInflate, "inflate(...)");
                        BundlePriceDescriptionItemView bundlePriceDescriptionItemView = (BundlePriceDescriptionItemView) viewInflate;
                        bundlePriceDescriptionItemView.setText(str);
                        itinPricingBundleView2.getBundleContainerView().addView(bundlePriceDescriptionItemView);
                    }
                });
            }
        };
        View.inflate(context, C9867R.layout.itin_price_bundle_view, this);
    }

    @NotNull
    public final LinearLayout getBundleContainerView() {
        return (LinearLayout) this.bundleContainerView.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final ItinPricingBundleDescriptionViewModel getViewModel() {
        return (ItinPricingBundleDescriptionViewModel) this.viewModel.getValue(this, $$delegatedProperties[1]);
    }

    public final void setViewModel(@NotNull ItinPricingBundleDescriptionViewModel itinPricingBundleDescriptionViewModel) {
        Intrinsics.checkNotNullParameter(itinPricingBundleDescriptionViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[1], itinPricingBundleDescriptionViewModel);
    }
}
