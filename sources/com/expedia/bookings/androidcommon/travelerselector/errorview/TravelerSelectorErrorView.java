package com.expedia.bookings.androidcommon.travelerselector.errorview;

import android.content.Context;
import android.util.AttributeSet;
import com.expedia.android.design.C9671R;
import com.expedia.android.design.component.UDSBanner;
import com.expedia.util.NotNullObservableProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import ws3.AbstractC80849q;
import zs3.InterfaceC88517g;

/* compiled from: TravelerSelectorErrorView.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R+\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/travelerselector/errorview/TravelerSelectorErrorView;", "Lcom/expedia/android/design/component/UDSBanner;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "<set-?>", "Lcom/expedia/bookings/androidcommon/travelerselector/errorview/TravelerSelectorErrorViewModel;", "viewModel", "getViewModel", "()Lcom/expedia/bookings/androidcommon/travelerselector/errorview/TravelerSelectorErrorViewModel;", "setViewModel", "(Lcom/expedia/bookings/androidcommon/travelerselector/errorview/TravelerSelectorErrorViewModel;)V", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TravelerSelectorErrorView extends UDSBanner {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123844h(new MutablePropertyReference1Impl(TravelerSelectorErrorView.class, "viewModel", "getViewModel()Lcom/expedia/bookings/androidcommon/travelerselector/errorview/TravelerSelectorErrorViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TravelerSelectorErrorView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.viewModel = new NotNullObservableProperty<TravelerSelectorErrorViewModel>() { // from class: com.expedia.bookings.androidcommon.travelerselector.errorview.TravelerSelectorErrorView$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(TravelerSelectorErrorViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                AbstractC80849q<String> errorMessage = this.this$0.getViewModel().getErrorMessage();
                final TravelerSelectorErrorView travelerSelectorErrorView = this.this$0;
                errorMessage.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.travelerselector.errorview.TravelerSelectorErrorView$viewModel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(String it) {
                        Intrinsics.checkNotNullParameter(it, "it");
                        if (it.length() == 0) {
                            travelerSelectorErrorView.setVisibility(8);
                        } else {
                            travelerSelectorErrorView.setVisibility(0);
                            travelerSelectorErrorView.setHeading(it);
                        }
                    }
                });
                if (this.this$0.getViewModel().getShouldShowSDUISearchFormNewDesign()) {
                    this.this$0.setBackgroundResource(C9671R.drawable.uds_error_summary_background);
                }
            }
        };
    }

    @NotNull
    public final TravelerSelectorErrorViewModel getViewModel() {
        return (TravelerSelectorErrorViewModel) this.viewModel.getValue(this, $$delegatedProperties[0]);
    }

    public final void setViewModel(@NotNull TravelerSelectorErrorViewModel travelerSelectorErrorViewModel) {
        Intrinsics.checkNotNullParameter(travelerSelectorErrorViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[0], travelerSelectorErrorViewModel);
    }
}
