package com.expedia.bookings.itin.confirmation.productdescription;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import com.expedia.android.trips.C9867R;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.util.NotNullObservableProperty;
import com.p063eg.android.p064ui.components.TextView;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadOnlyProperty;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItineraryNumberTextView.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u001b\u0010\b\u001a\u00020\t8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR+\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\u000f8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0011\u0010\u0012\"\u0004\b\u0013\u0010\u0014¨\u0006\u0017"}, m122960d2 = {"Lcom/expedia/bookings/itin/confirmation/productdescription/ItineraryNumberTextView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "itinNumberText", "Lcom/eg/android/ui/components/TextView;", "getItinNumberText", "()Lcom/eg/android/ui/components/TextView;", "itinNumberText$delegate", "Lkotlin/properties/ReadOnlyProperty;", "<set-?>", "Lcom/expedia/bookings/itin/confirmation/productdescription/ItineraryNumberTextViewModel;", "viewModel", "getViewModel", "()Lcom/expedia/bookings/itin/confirmation/productdescription/ItineraryNumberTextViewModel;", "setViewModel", "(Lcom/expedia/bookings/itin/confirmation/productdescription/ItineraryNumberTextViewModel;)V", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class ItineraryNumberTextView extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(ItineraryNumberTextView.class, "itinNumberText", "getItinNumberText()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(ItineraryNumberTextView.class, "viewModel", "getViewModel()Lcom/expedia/bookings/itin/confirmation/productdescription/ItineraryNumberTextViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: itinNumberText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty itinNumberText;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ItineraryNumberTextView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.itinNumberText = KotterKnifeKt.bindView(this, C9867R.id.itin_number_text);
        this.viewModel = new NotNullObservableProperty<ItineraryNumberTextViewModel>() { // from class: com.expedia.bookings.itin.confirmation.productdescription.ItineraryNumberTextView$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(ItineraryNumberTextViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                ItineraryNumberTextViewModel itineraryNumberTextViewModel = newValue;
                final ItineraryNumberTextView itineraryNumberTextView = this.this$0;
                itineraryNumberTextViewModel.setSetText(new Function1<String, Unit>() { // from class: com.expedia.bookings.itin.confirmation.productdescription.ItineraryNumberTextView$viewModel$2$1
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(String str) {
                        invoke2(str);
                        return Unit.f159932a;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(String it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        itineraryNumberTextView.getItinNumberText().setVisibility(0);
                        itineraryNumberTextView.getItinNumberText().setText(it);
                    }
                });
                final ItineraryNumberTextView itineraryNumberTextView2 = this.this$0;
                itineraryNumberTextViewModel.setSetContentDesc(new Function1<String, Unit>() { // from class: com.expedia.bookings.itin.confirmation.productdescription.ItineraryNumberTextView$viewModel$2$2
                    @Override // kotlin.jvm.functions.Function1
                    public /* bridge */ /* synthetic */ Unit invoke(String str) {
                        invoke2(str);
                        return Unit.f159932a;
                    }

                    /* renamed from: invoke, reason: avoid collision after fix types in other method */
                    public final void invoke2(String it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        itineraryNumberTextView2.getItinNumberText().setContentDescription(it);
                    }
                });
            }
        };
    }

    @NotNull
    public final TextView getItinNumberText() {
        return (TextView) this.itinNumberText.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final ItineraryNumberTextViewModel getViewModel() {
        return (ItineraryNumberTextViewModel) this.viewModel.getValue(this, $$delegatedProperties[1]);
    }

    public final void setViewModel(@NotNull ItineraryNumberTextViewModel itineraryNumberTextViewModel) {
        Intrinsics.checkNotNullParameter(itineraryNumberTextViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[1], itineraryNumberTextViewModel);
    }
}
