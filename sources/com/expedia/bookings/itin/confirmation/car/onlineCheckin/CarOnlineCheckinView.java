package com.expedia.bookings.itin.confirmation.car.onlineCheckin;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.util.NotNullObservableProperty;
import com.expediagroup.egds.components.core.views.EGDSLink;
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

/* compiled from: CarOnlineCheckinView.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u001b\u0010\b\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/car/onlineCheckin/CarOnlineCheckinView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attributeSet", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "link", "Lcom/expediagroup/egds/components/core/views/EGDSLink;", "getLink", "()Lcom/expediagroup/egds/components/core/views/EGDSLink;", "link$delegate", "Lkotlin/properties/ReadOnlyProperty;", "<set-?>", "Lcom/expedia/bookings/itin/confirmation/car/onlineCheckin/CarOnlineCheckinViewModel;", "viewModel", "getViewModel", "()Lcom/expedia/bookings/itin/confirmation/car/onlineCheckin/CarOnlineCheckinViewModel;", "setViewModel", "(Lcom/expedia/bookings/itin/confirmation/car/onlineCheckin/CarOnlineCheckinViewModel;)V", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class CarOnlineCheckinView extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(CarOnlineCheckinView.class, "link", "getLink()Lcom/expediagroup/egds/components/core/views/EGDSLink;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(CarOnlineCheckinView.class, "viewModel", "getViewModel()Lcom/expedia/bookings/itin/confirmation/car/onlineCheckin/CarOnlineCheckinViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: link$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty link;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CarOnlineCheckinView(@NotNull final Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.link = KotterKnifeKt.bindView(this, C9867R.id.go_to_car_itin_link);
        this.viewModel = new NotNullObservableProperty<CarOnlineCheckinViewModel>() { // from class: com.expedia.bookings.itin.confirmation.car.onlineCheckin.CarOnlineCheckinView$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(CarOnlineCheckinViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                final CarOnlineCheckinViewModel carOnlineCheckinViewModel = newValue;
                carOnlineCheckinViewModel.trackImpression();
                EGDSLink link = this.this$0.getLink();
                final Context context2 = context;
                link.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.itin.confirmation.car.onlineCheckin.CarOnlineCheckinView$viewModel$2$1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        carOnlineCheckinViewModel.goToCarDetails(context2);
                    }
                });
            }
        };
    }

    @NotNull
    public final EGDSLink getLink() {
        return (EGDSLink) this.link.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final CarOnlineCheckinViewModel getViewModel() {
        return (CarOnlineCheckinViewModel) this.viewModel.getValue(this, $$delegatedProperties[1]);
    }

    public final void setViewModel(@NotNull CarOnlineCheckinViewModel carOnlineCheckinViewModel) {
        Intrinsics.checkNotNullParameter(carOnlineCheckinViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[1], carOnlineCheckinViewModel);
    }
}
