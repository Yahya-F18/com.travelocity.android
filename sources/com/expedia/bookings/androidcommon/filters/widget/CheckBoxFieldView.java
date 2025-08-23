package com.expedia.bookings.androidcommon.filters.widget;

import android.content.Context;
import android.util.AttributeSet;
import com.expedia.android.design.component.UDSCheckboxListener;
import com.expedia.android.design.component.UDSCheckboxView;
import com.expedia.bookings.androidcommon.filters.viewmodel.CheckBoxFieldViewModel;
import com.expedia.util.NotNullObservableProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: CheckBoxFieldView.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007R+\u0010\n\u001a\u00020\t2\u0006\u0010\b\u001a\u00020\t8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000b\u0010\f\"\u0004\b\r\u0010\u000e¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/filters/widget/CheckBoxFieldView;", "Lcom/expedia/android/design/component/UDSCheckboxView;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "<set-?>", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/CheckBoxFieldViewModel;", "viewModel", "getViewModel", "()Lcom/expedia/bookings/androidcommon/filters/viewmodel/CheckBoxFieldViewModel;", "setViewModel", "(Lcom/expedia/bookings/androidcommon/filters/viewmodel/CheckBoxFieldViewModel;)V", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class CheckBoxFieldView extends UDSCheckboxView {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123844h(new MutablePropertyReference1Impl(CheckBoxFieldView.class, "viewModel", "getViewModel()Lcom/expedia/bookings/androidcommon/filters/viewmodel/CheckBoxFieldViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CheckBoxFieldView(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.viewModel = new NotNullObservableProperty<CheckBoxFieldViewModel>() { // from class: com.expedia.bookings.androidcommon.filters.widget.CheckBoxFieldView$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(CheckBoxFieldViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                final CheckBoxFieldViewModel checkBoxFieldViewModel = newValue;
                this.this$0.setDisplayValue(checkBoxFieldViewModel.getLabel());
                this.this$0.setPriceLabelValue(checkBoxFieldViewModel.getRightLabel());
                if (checkBoxFieldViewModel.getDescription() != null) {
                    this.this$0.setDescription(checkBoxFieldViewModel.getDescription());
                }
                this.this$0.setCheckBoxListener(new UDSCheckboxListener() { // from class: com.expedia.bookings.androidcommon.filters.widget.CheckBoxFieldView$viewModel$2$2
                    @Override // com.expedia.android.design.component.UDSCheckboxListener
                    public void onSelect() {
                        checkBoxFieldViewModel.getSelectedState().onNext(Boolean.TRUE);
                    }

                    @Override // com.expedia.android.design.component.UDSCheckboxListener
                    public void onUnselect() {
                        checkBoxFieldViewModel.getSelectedState().onNext(Boolean.FALSE);
                    }
                });
            }
        };
    }

    @NotNull
    public final CheckBoxFieldViewModel getViewModel() {
        return (CheckBoxFieldViewModel) this.viewModel.getValue(this, $$delegatedProperties[0]);
    }

    public final void setViewModel(@NotNull CheckBoxFieldViewModel checkBoxFieldViewModel) {
        Intrinsics.checkNotNullParameter(checkBoxFieldViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[0], checkBoxFieldViewModel);
    }
}
