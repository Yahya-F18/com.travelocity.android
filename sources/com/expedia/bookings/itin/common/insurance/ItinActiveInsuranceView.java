package com.expedia.bookings.itin.common.insurance;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt;
import com.expedia.bookings.extensions.DisposableExtensionsKt;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.util.NotNullObservableProperty;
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

/* compiled from: ItinActiveInsuranceView.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u001b\u0010\b\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/itin/common/insurance/ItinActiveInsuranceView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "activeInsuranceText", "Landroid/widget/TextView;", "getActiveInsuranceText", "()Landroid/widget/TextView;", "activeInsuranceText$delegate", "Lkotlin/properties/ReadOnlyProperty;", "<set-?>", "Lcom/expedia/bookings/itin/common/insurance/ItinActiveInsuranceViewModel;", "viewModel", "getViewModel", "()Lcom/expedia/bookings/itin/common/insurance/ItinActiveInsuranceViewModel;", "setViewModel", "(Lcom/expedia/bookings/itin/common/insurance/ItinActiveInsuranceViewModel;)V", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class ItinActiveInsuranceView extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(ItinActiveInsuranceView.class, "activeInsuranceText", "getActiveInsuranceText()Landroid/widget/TextView;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(ItinActiveInsuranceView.class, "viewModel", "getViewModel()Lcom/expedia/bookings/itin/common/insurance/ItinActiveInsuranceViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: activeInsuranceText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty activeInsuranceText;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItinActiveInsuranceView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.activeInsuranceText = KotterKnifeKt.bindView(this, C9867R.id.active_insurance_text);
        this.viewModel = new NotNullObservableProperty<ItinActiveInsuranceViewModel>() { // from class: com.expedia.bookings.itin.common.insurance.ItinActiveInsuranceView$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(ItinActiveInsuranceViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                ItinActiveInsuranceViewModel itinActiveInsuranceViewModel = newValue;
                DisposableExtensionsKt.addTo(ObservableViewExtensionsKt.subscribeVisibility(itinActiveInsuranceViewModel.getShowActiveInsuranceViewSubject(), this.this$0), itinActiveInsuranceViewModel.getCompositeDisposable());
                DisposableExtensionsKt.addTo(ObservableViewExtensionsKt.subscribeTextAndVisibility(itinActiveInsuranceViewModel.getActiveInsuranceTextSubject(), this.this$0.getActiveInsuranceText()), itinActiveInsuranceViewModel.getCompositeDisposable());
            }
        };
        View.inflate(context, C9867R.layout.insurance_active_booking_cancelled_widget, this);
    }

    @NotNull
    public final TextView getActiveInsuranceText() {
        return (TextView) this.activeInsuranceText.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final ItinActiveInsuranceViewModel getViewModel() {
        return (ItinActiveInsuranceViewModel) this.viewModel.getValue(this, $$delegatedProperties[1]);
    }

    public final void setViewModel(@NotNull ItinActiveInsuranceViewModel itinActiveInsuranceViewModel) {
        Intrinsics.checkNotNullParameter(itinActiveInsuranceViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[1], itinActiveInsuranceViewModel);
    }
}
