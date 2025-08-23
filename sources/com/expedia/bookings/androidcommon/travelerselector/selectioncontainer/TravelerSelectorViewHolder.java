package com.expedia.bookings.androidcommon.travelerselector.selectioncontainer;

import android.content.Context;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.android.design.component.UDSButton;
import com.expedia.bookings.androidcommon.databinding.LayoutTravelerSelectionContainerViewBinding;
import com.expedia.bookings.androidcommon.extensions.ViewExtensionsKt;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.StepInputConfig;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.TravelerSelectorInputConfig;
import com.expedia.bookings.androidcommon.travelerselector.eventListeners.TravelerAgeChangedListener;
import com.expedia.bookings.androidcommon.travelerselector.eventListeners.TravelerCountChangeListener;
import com.expedia.bookings.androidcommon.travelerselector.stepinputageselector.TravelerAgePickerStepInputView;
import com.expedia.bookings.androidcommon.travelerselector.stepinputageselector.TravelerAgePickerStepInputViewModel;
import com.expedia.bookings.androidcommon.utils.AccessibilityUtil;
import com.expedia.bookings.util.NotNullObservableProperty;
import com.p063eg.android.p064ui.components.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.properties.ReadWriteProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelerSelectorViewHolder.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\t\b\u0007\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\r\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0011R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\u0012R+\u0010\u001b\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00138F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/travelerselector/selectioncontainer/TravelerSelectorViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "Lcom/expedia/bookings/androidcommon/databinding/LayoutTravelerSelectionContainerViewBinding;", "binding", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectorInputConfig;", "selectorInputConfig", "Lcom/expedia/bookings/androidcommon/travelerselector/eventListeners/TravelerCountChangeListener;", "travelerCountChangeListener", "Lcom/expedia/bookings/androidcommon/travelerselector/eventListeners/TravelerAgeChangedListener;", "travelerAgeChangedListener", "Lcom/expedia/bookings/androidcommon/utils/AccessibilityUtil;", "accessibilityUtil", "<init>", "(Lcom/expedia/bookings/androidcommon/databinding/LayoutTravelerSelectionContainerViewBinding;Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectorInputConfig;Lcom/expedia/bookings/androidcommon/travelerselector/eventListeners/TravelerCountChangeListener;Lcom/expedia/bookings/androidcommon/travelerselector/eventListeners/TravelerAgeChangedListener;Lcom/expedia/bookings/androidcommon/utils/AccessibilityUtil;)V", "", "requestAccessibilityFocus", "()V", "Lcom/expedia/bookings/androidcommon/databinding/LayoutTravelerSelectionContainerViewBinding;", "Lcom/expedia/bookings/androidcommon/utils/AccessibilityUtil;", "Lcom/expedia/bookings/androidcommon/travelerselector/selectioncontainer/TravelerSelectorViewHolderVM;", "<set-?>", "viewmodel$delegate", "Lkotlin/properties/ReadWriteProperty;", "getViewmodel", "()Lcom/expedia/bookings/androidcommon/travelerselector/selectioncontainer/TravelerSelectorViewHolderVM;", "setViewmodel", "(Lcom/expedia/bookings/androidcommon/travelerselector/selectioncontainer/TravelerSelectorViewHolderVM;)V", "viewmodel", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TravelerSelectorViewHolder extends RecyclerView.AbstractC4667e0 {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123844h(new MutablePropertyReference1Impl(TravelerSelectorViewHolder.class, "viewmodel", "getViewmodel()Lcom/expedia/bookings/androidcommon/travelerselector/selectioncontainer/TravelerSelectorViewHolderVM;", 0))};
    public static final int $stable = 8;

    @NotNull
    private final AccessibilityUtil accessibilityUtil;

    @NotNull
    private final LayoutTravelerSelectionContainerViewBinding binding;

    /* renamed from: viewmodel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewmodel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public TravelerSelectorViewHolder(@NotNull LayoutTravelerSelectionContainerViewBinding binding, @NotNull TravelerSelectorInputConfig selectorInputConfig, @NotNull TravelerCountChangeListener travelerCountChangeListener, @NotNull TravelerAgeChangedListener travelerAgeChangedListener, @NotNull AccessibilityUtil accessibilityUtil) {
        super(binding.getRoot());
        Intrinsics.checkNotNullParameter(binding, "binding");
        Intrinsics.checkNotNullParameter(selectorInputConfig, "selectorInputConfig");
        Intrinsics.checkNotNullParameter(travelerCountChangeListener, "travelerCountChangeListener");
        Intrinsics.checkNotNullParameter(travelerAgeChangedListener, "travelerAgeChangedListener");
        Intrinsics.checkNotNullParameter(accessibilityUtil, "accessibilityUtil");
        this.binding = binding;
        this.accessibilityUtil = accessibilityUtil;
        TextView tvTitle = binding.tvTitle;
        Intrinsics.checkNotNullExpressionValue(tvTitle, "tvTitle");
        ViewExtensionsKt.setVisibility(tvTitle, selectorInputConfig.getValidations().getMaxRooms() > 1);
        for (StepInputConfig stepInputConfig : selectorInputConfig.getStepConfigList()) {
            Context context = this.itemView.getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            TravelerAgePickerStepInputView travelerAgePickerStepInputView = new TravelerAgePickerStepInputView(context, null, 2, 0 == true ? 1 : 0);
            travelerAgePickerStepInputView.setViewmodel(new TravelerAgePickerStepInputViewModel(stepInputConfig, travelerCountChangeListener, travelerAgeChangedListener));
            this.binding.llTravelerView.addView(travelerAgePickerStepInputView);
        }
        this.viewmodel = new NotNullObservableProperty<TravelerSelectorViewHolderVM>() { // from class: com.expedia.bookings.androidcommon.travelerselector.selectioncontainer.TravelerSelectorViewHolder$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.bookings.util.NotNullObservableProperty
            public void afterChange(TravelerSelectorViewHolderVM newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                final TravelerSelectorViewHolderVM travelerSelectorViewHolderVM = newValue;
                this.this$0.binding.tvTitle.setText(travelerSelectorViewHolderVM.getRoomTitle(this.this$0.getBindingAdapterPosition()));
                this.this$0.binding.btnRemoveRoom.setContentDescription(travelerSelectorViewHolderVM.getRemoveRoomButtonContentDescription(this.this$0.getBindingAdapterPosition()));
                UDSButton btnRemoveRoom = this.this$0.binding.btnRemoveRoom;
                Intrinsics.checkNotNullExpressionValue(btnRemoveRoom, "btnRemoveRoom");
                ViewExtensionsKt.setVisibility(btnRemoveRoom, travelerSelectorViewHolderVM.getShowRemoveRoomButton());
                TextView tvTitle2 = this.this$0.binding.tvTitle;
                Intrinsics.checkNotNullExpressionValue(tvTitle2, "tvTitle");
                ViewExtensionsKt.setVisibility(tvTitle2, travelerSelectorViewHolderVM.getShowRoomsTitle());
                UDSButton uDSButton = this.this$0.binding.btnRemoveRoom;
                final TravelerSelectorViewHolder travelerSelectorViewHolder = this.this$0;
                uDSButton.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.androidcommon.travelerselector.selectioncontainer.TravelerSelectorViewHolder$viewmodel$2$1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        travelerSelectorViewHolderVM.getRemoveRoomClickListener().onRemoveRoomClick(travelerSelectorViewHolder.getBindingAdapterPosition());
                    }
                });
                int childCount = this.this$0.binding.llTravelerView.getChildCount();
                for (int i14 = 0; i14 < childCount; i14++) {
                    View childAt = this.this$0.binding.llTravelerView.getChildAt(i14);
                    if (childAt instanceof TravelerAgePickerStepInputView) {
                        ((TravelerAgePickerStepInputView) childAt).getViewmodel().setStepData(travelerSelectorViewHolderVM.getStepInfo(i14));
                    }
                }
            }
        };
    }

    @NotNull
    public final TravelerSelectorViewHolderVM getViewmodel() {
        return (TravelerSelectorViewHolderVM) this.viewmodel.getValue(this, $$delegatedProperties[0]);
    }

    public final void requestAccessibilityFocus() {
        final LinearLayout root = this.binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root, "getRoot(...)");
        if (!root.isAttachedToWindow()) {
            root.addOnAttachStateChangeListener(new View.OnAttachStateChangeListener() { // from class: com.expedia.bookings.androidcommon.travelerselector.selectioncontainer.TravelerSelectorViewHolder$requestAccessibilityFocus$$inlined$doOnAttach$1
                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewAttachedToWindow(@NotNull View view) {
                    root.removeOnAttachStateChangeListener(this);
                    AccessibilityUtil accessibilityUtil = this.accessibilityUtil;
                    LinearLayout root2 = this.binding.getRoot();
                    Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
                    accessibilityUtil.setFocusForView(root2);
                }

                @Override // android.view.View.OnAttachStateChangeListener
                public void onViewDetachedFromWindow(@NotNull View view) {
                }
            });
            return;
        }
        AccessibilityUtil accessibilityUtil = this.accessibilityUtil;
        LinearLayout root2 = this.binding.getRoot();
        Intrinsics.checkNotNullExpressionValue(root2, "getRoot(...)");
        accessibilityUtil.setFocusForView(root2);
    }

    public final void setViewmodel(@NotNull TravelerSelectorViewHolderVM travelerSelectorViewHolderVM) {
        Intrinsics.checkNotNullParameter(travelerSelectorViewHolderVM, "<set-?>");
        this.viewmodel.setValue(this, $$delegatedProperties[0], travelerSelectorViewHolderVM);
    }
}
