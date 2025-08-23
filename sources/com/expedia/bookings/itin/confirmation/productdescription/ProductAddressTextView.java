package com.expedia.bookings.itin.confirmation.productdescription;

import android.content.Context;
import android.util.AttributeSet;
import com.expedia.util.NotNullObservableProperty;
import com.p063eg.android.p064ui.components.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductAddressTextView.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R+\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/productdescription/ProductAddressTextView;", "Lcom/eg/android/ui/components/TextView;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "<set-?>", "Lcom/expedia/bookings/itin/confirmation/productdescription/ProductAddressViewModel;", "viewModel", "getViewModel", "()Lcom/expedia/bookings/itin/confirmation/productdescription/ProductAddressViewModel;", "setViewModel", "(Lcom/expedia/bookings/itin/confirmation/productdescription/ProductAddressViewModel;)V", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class ProductAddressTextView extends TextView {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123844h(new MutablePropertyReference1Impl(ProductAddressTextView.class, "viewModel", "getViewModel()Lcom/expedia/bookings/itin/confirmation/productdescription/ProductAddressViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ProductAddressTextView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.viewModel = new NotNullObservableProperty<ProductAddressViewModel>() { // from class: com.expedia.bookings.itin.confirmation.productdescription.ProductAddressTextView$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(ProductAddressViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                this.this$0.setText(newValue.getAddress());
            }
        };
    }

    @NotNull
    public final ProductAddressViewModel getViewModel() {
        return (ProductAddressViewModel) this.viewModel.getValue(this, $$delegatedProperties[0]);
    }

    public final void setViewModel(@NotNull ProductAddressViewModel productAddressViewModel) {
        Intrinsics.checkNotNullParameter(productAddressViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[0], productAddressViewModel);
    }
}
