package com.expedia.bookings.androidcommon.travelerselector.selectioncontainer;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.LinearLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.android.design.component.UDSButton;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.androidcommon.extensions.ObservableViewExtensionsKt;
import com.expedia.bookings.androidcommon.extensions.ViewExtensionsKt;
import com.expedia.bookings.androidcommon.travelerselector.errorview.TravelerSelectorErrorView;
import com.expedia.bookings.androidcommon.travelerselector.infantseatselector.InfantSeatSelectionView;
import com.expedia.bookings.androidcommon.utils.AccessibilityUtil;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.util.NotNullObservableProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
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

/* compiled from: TravelerSelectorView.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\b\u0007\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0010\u0010\u0011R\u001b\u0010\u0013\u001a\u00020\u00148BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0017\u0010\r\u001a\u0004\b\u0015\u0010\u0016R\u001b\u0010\u0018\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\r\u001a\u0004\b\u0019\u0010\u0011R\u001b\u0010\u001b\u001a\u00020\u001c8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u001f\u0010\r\u001a\u0004\b\u001d\u0010\u001eR$\u0010 \u001a\u00020!8\u0006@\u0006X\u0087\u000e¢\u0006\u0014\n\u0000\u0012\u0004\b\"\u0010#\u001a\u0004\b$\u0010%\"\u0004\b&\u0010'R+\u0010*\u001a\u00020)2\u0006\u0010(\u001a\u00020)8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b/\u00100\u001a\u0004\b+\u0010,\"\u0004\b-\u0010.¨\u00061"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/travelerselector/selectioncontainer/TravelerSelectorView;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "travelerSelectionsRV", "Landroidx/recyclerview/widget/RecyclerView;", "getTravelerSelectionsRV", "()Landroidx/recyclerview/widget/RecyclerView;", "travelerSelectionsRV$delegate", "Lkotlin/properties/ReadOnlyProperty;", "addRoomButton", "Lcom/expedia/android/design/component/UDSButton;", "getAddRoomButton", "()Lcom/expedia/android/design/component/UDSButton;", "addRoomButton$delegate", "infantSeatSelectionView", "Lcom/expedia/bookings/androidcommon/travelerselector/infantseatselector/InfantSeatSelectionView;", "getInfantSeatSelectionView", "()Lcom/expedia/bookings/androidcommon/travelerselector/infantseatselector/InfantSeatSelectionView;", "infantSeatSelectionView$delegate", "doneButton", "getDoneButton", "doneButton$delegate", "errorView", "Lcom/expedia/bookings/androidcommon/travelerselector/errorview/TravelerSelectorErrorView;", "getErrorView", "()Lcom/expedia/bookings/androidcommon/travelerselector/errorview/TravelerSelectorErrorView;", "errorView$delegate", "accessibilityUtil", "Lcom/expedia/bookings/androidcommon/utils/AccessibilityUtil;", "getAccessibilityUtil$annotations", "()V", "getAccessibilityUtil", "()Lcom/expedia/bookings/androidcommon/utils/AccessibilityUtil;", "setAccessibilityUtil", "(Lcom/expedia/bookings/androidcommon/utils/AccessibilityUtil;)V", "<set-?>", "Lcom/expedia/bookings/androidcommon/travelerselector/selectioncontainer/TravelerSelectorViewModel;", "viewmodel", "getViewmodel", "()Lcom/expedia/bookings/androidcommon/travelerselector/selectioncontainer/TravelerSelectorViewModel;", "setViewmodel", "(Lcom/expedia/bookings/androidcommon/travelerselector/selectioncontainer/TravelerSelectorViewModel;)V", "viewmodel$delegate", "Lkotlin/properties/ReadWriteProperty;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class TravelerSelectorView extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(TravelerSelectorView.class, "travelerSelectionsRV", "getTravelerSelectionsRV()Landroidx/recyclerview/widget/RecyclerView;", 0)), Reflection.m123848l(new PropertyReference1Impl(TravelerSelectorView.class, "addRoomButton", "getAddRoomButton()Lcom/expedia/android/design/component/UDSButton;", 0)), Reflection.m123848l(new PropertyReference1Impl(TravelerSelectorView.class, "infantSeatSelectionView", "getInfantSeatSelectionView()Lcom/expedia/bookings/androidcommon/travelerselector/infantseatselector/InfantSeatSelectionView;", 0)), Reflection.m123848l(new PropertyReference1Impl(TravelerSelectorView.class, "doneButton", "getDoneButton()Lcom/expedia/android/design/component/UDSButton;", 0)), Reflection.m123848l(new PropertyReference1Impl(TravelerSelectorView.class, "errorView", "getErrorView()Lcom/expedia/bookings/androidcommon/travelerselector/errorview/TravelerSelectorErrorView;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(TravelerSelectorView.class, "viewmodel", "getViewmodel()Lcom/expedia/bookings/androidcommon/travelerselector/selectioncontainer/TravelerSelectorViewModel;", 0))};
    public static final int $stable = 8;

    @NotNull
    private AccessibilityUtil accessibilityUtil;

    /* renamed from: addRoomButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty addRoomButton;

    /* renamed from: doneButton$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty doneButton;

    /* renamed from: errorView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty errorView;

    /* renamed from: infantSeatSelectionView$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty infantSeatSelectionView;

    /* renamed from: travelerSelectionsRV$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty travelerSelectionsRV;

    /* renamed from: viewmodel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewmodel;

    public /* synthetic */ TravelerSelectorView(Context context, AttributeSet attributeSet, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(context, (i14 & 2) != 0 ? null : attributeSet);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UDSButton getAddRoomButton() {
        return (UDSButton) this.addRoomButton.getValue(this, $$delegatedProperties[1]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final UDSButton getDoneButton() {
        return (UDSButton) this.doneButton.getValue(this, $$delegatedProperties[3]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final TravelerSelectorErrorView getErrorView() {
        return (TravelerSelectorErrorView) this.errorView.getValue(this, $$delegatedProperties[4]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final InfantSeatSelectionView getInfantSeatSelectionView() {
        return (InfantSeatSelectionView) this.infantSeatSelectionView.getValue(this, $$delegatedProperties[2]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final RecyclerView getTravelerSelectionsRV() {
        return (RecyclerView) this.travelerSelectionsRV.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final AccessibilityUtil getAccessibilityUtil() {
        return this.accessibilityUtil;
    }

    @NotNull
    public final TravelerSelectorViewModel getViewmodel() {
        return (TravelerSelectorViewModel) this.viewmodel.getValue(this, $$delegatedProperties[5]);
    }

    public final void setAccessibilityUtil(@NotNull AccessibilityUtil accessibilityUtil) {
        Intrinsics.checkNotNullParameter(accessibilityUtil, "<set-?>");
        this.accessibilityUtil = accessibilityUtil;
    }

    public final void setViewmodel(@NotNull TravelerSelectorViewModel travelerSelectorViewModel) {
        Intrinsics.checkNotNullParameter(travelerSelectorViewModel, "<set-?>");
        this.viewmodel.setValue(this, $$delegatedProperties[5], travelerSelectorViewModel);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public TravelerSelectorView(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.travelerSelectionsRV = KotterKnifeKt.bindView(this, C10001R.id.rv_traveler_selections);
        this.addRoomButton = KotterKnifeKt.bindView(this, C10001R.id.btn_add_room);
        this.infantSeatSelectionView = KotterKnifeKt.bindView(this, C10001R.id.view_infant_seat_selection);
        this.doneButton = KotterKnifeKt.bindView(this, C10001R.id.done_button);
        this.errorView = KotterKnifeKt.bindView(this, C10001R.id.error_picker_view);
        this.accessibilityUtil = AccessibilityUtil.INSTANCE;
        this.viewmodel = new NotNullObservableProperty<TravelerSelectorViewModel>() { // from class: com.expedia.bookings.androidcommon.travelerselector.selectioncontainer.TravelerSelectorView$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(TravelerSelectorViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                final TravelerSelectorViewModel travelerSelectorViewModel = newValue;
                ViewExtensionsKt.setVisibility(this.this$0.getAddRoomButton(), travelerSelectorViewModel.getShowAddRoom());
                this.this$0.getAddRoomButton().setOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.androidcommon.travelerselector.selectioncontainer.TravelerSelectorView$viewmodel$2$1
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        travelerSelectorViewModel.onAddRoomClick();
                    }
                });
                final TravelerSelectorAdapter travelerSelectorAdapter = new TravelerSelectorAdapter(travelerSelectorViewModel.getSelectorInputConfig(), travelerSelectorViewModel.getRooms(), travelerSelectorViewModel, travelerSelectorViewModel, travelerSelectorViewModel, travelerSelectorViewModel.getProductFlavourFeatureConfig(), this.this$0.getAccessibilityUtil());
                this.this$0.getTravelerSelectionsRV().setAdapter(travelerSelectorAdapter);
                C78332b<Integer> onRoomItemAdded = travelerSelectorViewModel.getOnRoomItemAdded();
                final TravelerSelectorView travelerSelectorView = this.this$0;
                onRoomItemAdded.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.travelerselector.selectioncontainer.TravelerSelectorView$viewmodel$2$2
                    @Override // zs3.InterfaceC88517g
                    public final void accept(final Integer num) {
                        travelerSelectorAdapter.notifyDataSetChanged();
                        RecyclerView travelerSelectionsRV = travelerSelectorView.getTravelerSelectionsRV();
                        final TravelerSelectorView travelerSelectorView2 = travelerSelectorView;
                        travelerSelectionsRV.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: com.expedia.bookings.androidcommon.travelerselector.selectioncontainer.TravelerSelectorView$viewmodel$2$2$accept$$inlined$doOnNextLayout$1
                            @Override // android.view.View.OnLayoutChangeListener
                            public void onLayoutChange(@NotNull View view, int left, int top, int right, int bottom, int oldLeft, int oldTop, int oldRight, int oldBottom) {
                                view.removeOnLayoutChangeListener(this);
                                RecyclerView travelerSelectionsRV2 = travelerSelectorView2.getTravelerSelectionsRV();
                                Intrinsics.m123812g(num);
                                RecyclerView.AbstractC4667e0 abstractC4667e0FindViewHolderForAdapterPosition = travelerSelectionsRV2.findViewHolderForAdapterPosition(num.intValue());
                                if (abstractC4667e0FindViewHolderForAdapterPosition instanceof TravelerSelectorViewHolder) {
                                    ((TravelerSelectorViewHolder) abstractC4667e0FindViewHolderForAdapterPosition).requestAccessibilityFocus();
                                }
                            }
                        });
                    }
                });
                C78332b<Integer> onRoomItemRemoved = travelerSelectorViewModel.getOnRoomItemRemoved();
                final TravelerSelectorView travelerSelectorView2 = this.this$0;
                onRoomItemRemoved.subscribe(new InterfaceC88517g() { // from class: com.expedia.bookings.androidcommon.travelerselector.selectioncontainer.TravelerSelectorView$viewmodel$2$3
                    @Override // zs3.InterfaceC88517g
                    public final void accept(Integer num) {
                        travelerSelectorAdapter.notifyDataSetChanged();
                        if (ViewExtensionsKt.isVisible(travelerSelectorView2.getAddRoomButton())) {
                            travelerSelectorView2.getAccessibilityUtil().setFocusForView(travelerSelectorView2.getAddRoomButton());
                        }
                    }
                });
                ObservableViewExtensionsKt.subscribeVisibility(travelerSelectorViewModel.getInfantSeatOptionsVisibilitySubject(), this.this$0.getInfantSeatSelectionView());
                this.this$0.getInfantSeatSelectionView().setViewmodel(travelerSelectorViewModel.getInfantSeatSelectionViewModel());
                ObservableViewExtensionsKt.subscribeVisibility(travelerSelectorViewModel.getAddRoomButtonVisibilitySubject(), this.this$0.getAddRoomButton());
                this.this$0.getDoneButton().setOnClickListener(new View.OnClickListener() { // from class: com.expedia.bookings.androidcommon.travelerselector.selectioncontainer.TravelerSelectorView$viewmodel$2$4
                    @Override // android.view.View.OnClickListener
                    public final void onClick(View view) {
                        travelerSelectorViewModel.onDoneButtonClick();
                    }
                });
                this.this$0.getErrorView().setViewModel(travelerSelectorViewModel.getErrorViewModel());
            }
        };
        View.inflate(context, C10001R.layout.layout_traveler_selector_view, this);
    }

    public static /* synthetic */ void getAccessibilityUtil$annotations() {
    }
}
