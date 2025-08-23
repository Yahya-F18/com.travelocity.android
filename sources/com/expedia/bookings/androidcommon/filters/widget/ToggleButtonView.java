package com.expedia.bookings.androidcommon.filters.widget;

import android.content.Context;
import com.expedia.android.design.component.UDSButtonToggle;
import com.expedia.android.design.component.UDSCheckboxListener;
import com.expedia.bookings.androidcommon.filters.viewmodel.ToggleButtonViewModel;
import com.expedia.util.NotNullObservableProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p005a3.C0149a;

/* compiled from: ToggleButtonView.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005R+\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u00078F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\r\u0010\u000e\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f¨\u0006\u000f"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/filters/widget/ToggleButtonView;", "Lcom/expedia/android/design/component/UDSButtonToggle;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "<set-?>", "Lcom/expedia/bookings/androidcommon/filters/viewmodel/ToggleButtonViewModel;", "viewModel", "getViewModel", "()Lcom/expedia/bookings/androidcommon/filters/viewmodel/ToggleButtonViewModel;", "setViewModel", "(Lcom/expedia/bookings/androidcommon/filters/viewmodel/ToggleButtonViewModel;)V", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class ToggleButtonView extends UDSButtonToggle {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123844h(new MutablePropertyReference1Impl(ToggleButtonView.class, "viewModel", "getViewModel()Lcom/expedia/bookings/androidcommon/filters/viewmodel/ToggleButtonViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ToggleButtonView(@NotNull final Context context) {
        super(context, null);
        Intrinsics.checkNotNullParameter(context, "context");
        this.viewModel = new NotNullObservableProperty<ToggleButtonViewModel>() { // from class: com.expedia.bookings.androidcommon.filters.widget.ToggleButtonView$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(ToggleButtonViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                final ToggleButtonViewModel toggleButtonViewModel = newValue;
                if (toggleButtonViewModel.getIsStacked()) {
                    this.this$0.setRowIcon(toggleButtonViewModel.getIconId() != null ? C0149a.getDrawable(context, toggleButtonViewModel.getIconId().intValue()) : null);
                    this.this$0.setRowLabelText(toggleButtonViewModel.getLabel());
                } else {
                    this.this$0.setStackedLabelText(toggleButtonViewModel.getLabel());
                    this.this$0.setStackedSubLabelText(toggleButtonViewModel.getSubLabel());
                    this.this$0.setStackedIcon(toggleButtonViewModel.getIconId() != null ? C0149a.getDrawable(context, toggleButtonViewModel.getIconId().intValue()) : null);
                }
                this.this$0.setButtonStateListener(new UDSCheckboxListener() { // from class: com.expedia.bookings.androidcommon.filters.widget.ToggleButtonView$viewModel$2$1
                    @Override // com.expedia.android.design.component.UDSCheckboxListener
                    public void onSelect() {
                        toggleButtonViewModel.getSelectedState().onNext(Boolean.TRUE);
                    }

                    @Override // com.expedia.android.design.component.UDSCheckboxListener
                    public void onUnselect() {
                        toggleButtonViewModel.getSelectedState().onNext(Boolean.FALSE);
                    }
                });
                this.this$0.setEnabled(toggleButtonViewModel.getEnabled());
            }
        };
    }

    @NotNull
    public final ToggleButtonViewModel getViewModel() {
        return (ToggleButtonViewModel) this.viewModel.getValue(this, $$delegatedProperties[0]);
    }

    public final void setViewModel(@NotNull ToggleButtonViewModel toggleButtonViewModel) {
        Intrinsics.checkNotNullParameter(toggleButtonViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[0], toggleButtonViewModel);
    }
}
