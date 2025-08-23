package com.expedia.bookings.androidcommon.search.travelerpicker;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AnimationUtils;
import android.widget.TextView;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.UDSErrorSummary;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt;
import com.expedia.util.NotNullObservableProperty;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;
import zs3.InterfaceC88517g;
import zs3.InterfaceC88525o;

/* compiled from: NewTravelerPickerErrorView.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R+\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/search/travelerpicker/NewTravelerPickerErrorView;", "Lcom/expedia/android/design/component/UDSErrorSummary;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "<set-?>", "Lcom/expedia/bookings/androidcommon/search/travelerpicker/TravelerPickerErrorViewModel;", "viewModel", "getViewModel", "()Lcom/expedia/bookings/androidcommon/search/travelerpicker/TravelerPickerErrorViewModel;", "setViewModel", "(Lcom/expedia/bookings/androidcommon/search/travelerpicker/TravelerPickerErrorViewModel;)V", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class NewTravelerPickerErrorView extends UDSErrorSummary {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123844h(new MutablePropertyReference1Impl(NewTravelerPickerErrorView.class, "viewModel", "getViewModel()Lcom/expedia/bookings/androidcommon/search/travelerpicker/TravelerPickerErrorViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public NewTravelerPickerErrorView(@NotNull final Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.viewModel = new NotNullObservableProperty<TravelerPickerErrorViewModel>() { // from class: com.expedia.bookings.androidcommon.search.travelerpicker.NewTravelerPickerErrorView$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(TravelerPickerErrorViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                AbstractC80849q<Pair<String, String>> showErrorSummary = this.this$0.getViewModel().getShowErrorSummary();
                final NewTravelerPickerErrorView newTravelerPickerErrorView = this.this$0;
                final Context context2 = context;
                showErrorSummary.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.search.travelerpicker.NewTravelerPickerErrorView$viewModel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Pair<String, String> it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        if (it.m122970e().length() == 0) {
                            newTravelerPickerErrorView.setVisibility(8);
                        } else if (newTravelerPickerErrorView.getVisibility() == 8) {
                            newTravelerPickerErrorView.startAnimation(AnimationUtils.loadAnimation(context2, C10001R.anim.shake));
                            newTravelerPickerErrorView.setVisibility(0);
                        }
                    }
                });
                AbstractC80849q<R> map = this.this$0.getViewModel().getShowErrorSummary().map(new InterfaceC88525o() { // from class: com.expedia.bookings.androidcommon.search.travelerpicker.NewTravelerPickerErrorView$viewModel$2$2
                    @Override // zs3.InterfaceC88525o
                    public final String apply(Pair<String, String> it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        return it.m122970e();
                    }
                });
                Intrinsics.checkNotNullExpressionValue(map, "map(...)");
                View viewFindViewById = this.this$0.findViewById(C9671R.id.error_summary_heading);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById, "findViewById(...)");
                ObservableViewExtensionsKt.subscribeTextAndVisibility(map, (TextView) viewFindViewById);
                AbstractC80849q<R> map2 = this.this$0.getViewModel().getShowErrorSummary().map(new InterfaceC88525o() { // from class: com.expedia.bookings.androidcommon.search.travelerpicker.NewTravelerPickerErrorView$viewModel$2$3
                    @Override // zs3.InterfaceC88525o
                    public final String apply(Pair<String, String> it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        return it.m122971f();
                    }
                });
                Intrinsics.checkNotNullExpressionValue(map2, "map(...)");
                View viewFindViewById2 = this.this$0.findViewById(C9671R.id.error_summary_body);
                Intrinsics.checkNotNullExpressionValue(viewFindViewById2, "findViewById(...)");
                ObservableViewExtensionsKt.subscribeTextAndVisibility(map2, (TextView) viewFindViewById2);
            }
        };
    }

    @NotNull
    public final TravelerPickerErrorViewModel getViewModel() {
        return (TravelerPickerErrorViewModel) this.viewModel.getValue(this, $$delegatedProperties[0]);
    }

    public final void setViewModel(@NotNull TravelerPickerErrorViewModel travelerPickerErrorViewModel) {
        Intrinsics.checkNotNullParameter(travelerPickerErrorViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[0], travelerPickerErrorViewModel);
    }
}
