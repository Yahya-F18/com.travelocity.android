package com.expedia.bookings.itin.common.viewreceipt;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.androidcommon.extensions.ViewOnClickExtensionsKt;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.util.NotNullObservableProperty;
import com.expediagroup.egds.components.core.views.EGDSButton;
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

/* compiled from: ItinViewReceiptWidget.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u001b\u0010\b\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/itin/common/viewreceipt/ItinViewReceiptWidget;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "viewReceiptButton", "Lcom/expediagroup/egds/components/core/views/EGDSButton;", "getViewReceiptButton", "()Lcom/expediagroup/egds/components/core/views/EGDSButton;", "viewReceiptButton$delegate", "Lkotlin/properties/ReadOnlyProperty;", "<set-?>", "Lcom/expedia/bookings/itin/common/viewreceipt/ItinViewReceiptViewModel;", "viewModel", "getViewModel", "()Lcom/expedia/bookings/itin/common/viewreceipt/ItinViewReceiptViewModel;", "setViewModel", "(Lcom/expedia/bookings/itin/common/viewreceipt/ItinViewReceiptViewModel;)V", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class ItinViewReceiptWidget extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(ItinViewReceiptWidget.class, "viewReceiptButton", "getViewReceiptButton()Lcom/expediagroup/egds/components/core/views/EGDSButton;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(ItinViewReceiptWidget.class, "viewModel", "getViewModel()Lcom/expedia/bookings/itin/common/viewreceipt/ItinViewReceiptViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* renamed from: viewReceiptButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty viewReceiptButton;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItinViewReceiptWidget(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.viewReceiptButton = KotterKnifeKt.bindView(this, C9867R.id.view_receipt_button);
        View.inflate(context, C9867R.layout.widget_itin_view_receipt, this);
        this.viewModel = new NotNullObservableProperty<ItinViewReceiptViewModel>() { // from class: com.expedia.bookings.itin.common.viewreceipt.ItinViewReceiptWidget$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(ItinViewReceiptViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                C78332b<Unit> showReceiptSubject = newValue.getShowReceiptSubject();
                final ItinViewReceiptWidget itinViewReceiptWidget = this.this$0;
                showReceiptSubject.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.itin.common.viewreceipt.ItinViewReceiptWidget$viewModel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Unit unit) {
                        itinViewReceiptWidget.getViewReceiptButton().setVisibility(0);
                        itinViewReceiptWidget.getViewReceiptButton().setAlpha(1.0f);
                    }
                });
                ViewOnClickExtensionsKt.subscribeOnClick(this.this$0.getViewReceiptButton(), this.this$0.getViewModel().getViewReceiptClickSubject());
            }
        };
    }

    @NotNull
    public final ItinViewReceiptViewModel getViewModel() {
        return (ItinViewReceiptViewModel) this.viewModel.getValue(this, $$delegatedProperties[1]);
    }

    @NotNull
    public final EGDSButton getViewReceiptButton() {
        return (EGDSButton) this.viewReceiptButton.getValue(this, $$delegatedProperties[0]);
    }

    public final void setViewModel(@NotNull ItinViewReceiptViewModel itinViewReceiptViewModel) {
        Intrinsics.checkNotNullParameter(itinViewReceiptViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[1], itinViewReceiptViewModel);
    }
}
