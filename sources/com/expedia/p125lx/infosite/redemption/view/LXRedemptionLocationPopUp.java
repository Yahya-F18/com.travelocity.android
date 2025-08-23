package com.expedia.p125lx.infosite.redemption.view;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.p125lx.C16007R;
import com.expedia.p125lx.infosite.data.DistanceIconObject;
import com.expedia.p125lx.infosite.redemption.viewmodel.LXRedemptionLocationPopUpViewModel;
import com.expedia.util.NotNullObservableProperty;
import com.google.android.libraries.places.api.model.PlaceTypes;
import com.p063eg.android.p064ui.components.TextView;
import java.util.Iterator;
import java.util.List;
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
import vt3.C78332b;
import zs3.InterfaceC88517g;

/* compiled from: LXRedemptionLocationPopUp.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0002J\u0018\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u0019H\u0002R\u001b\u0010\b\u001a\u00020\u00018BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000e8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001f"}, m122960d2 = {"Lcom/expedia/lx/infosite/redemption/view/LXRedemptionLocationPopUp;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "addressContainer", "getAddressContainer", "()Landroid/widget/LinearLayout;", "addressContainer$delegate", "Lkotlin/properties/ReadOnlyProperty;", "<set-?>", "Lcom/expedia/lx/infosite/redemption/viewmodel/LXRedemptionLocationPopUpViewModel;", "viewModel", "getViewModel", "()Lcom/expedia/lx/infosite/redemption/viewmodel/LXRedemptionLocationPopUpViewModel;", "setViewModel", "(Lcom/expedia/lx/infosite/redemption/viewmodel/LXRedemptionLocationPopUpViewModel;)V", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "getAddressView", "Landroid/view/View;", PlaceTypes.ADDRESS, "", "showDistanceOnFirstAddress", "", "iconResourceId", "", "distance", "lx_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class LXRedemptionLocationPopUp extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(LXRedemptionLocationPopUp.class, "addressContainer", "getAddressContainer()Landroid/widget/LinearLayout;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(LXRedemptionLocationPopUp.class, "viewModel", "getViewModel()Lcom/expedia/lx/infosite/redemption/viewmodel/LXRedemptionLocationPopUpViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: addressContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty addressContainer;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public LXRedemptionLocationPopUp(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.addressContainer = KotterKnifeKt.bindView(this, C16007R.id.address_container);
        View.inflate(context, C16007R.layout.lx_redemption_location_popup, this);
        this.viewModel = new NotNullObservableProperty<LXRedemptionLocationPopUpViewModel>() { // from class: com.expedia.lx.infosite.redemption.view.LXRedemptionLocationPopUp$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(LXRedemptionLocationPopUpViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                LXRedemptionLocationPopUpViewModel lXRedemptionLocationPopUpViewModel = newValue;
                C78332b<List<String>> addressStream = lXRedemptionLocationPopUpViewModel.getAddressStream();
                final LXRedemptionLocationPopUp lXRedemptionLocationPopUp = this.this$0;
                addressStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.redemption.view.LXRedemptionLocationPopUp$viewModel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(List<String> list) {
                        lXRedemptionLocationPopUp.getAddressContainer().removeAllViews();
                        Iterator<String> it = list.iterator();
                        while (it.hasNext()) {
                            lXRedemptionLocationPopUp.getAddressContainer().addView(lXRedemptionLocationPopUp.getAddressView(it.next()));
                        }
                    }
                });
                C78332b<DistanceIconObject> distanceDataStream = lXRedemptionLocationPopUpViewModel.getDistanceDataStream();
                final LXRedemptionLocationPopUp lXRedemptionLocationPopUp2 = this.this$0;
                distanceDataStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.lx.infosite.redemption.view.LXRedemptionLocationPopUp$viewModel$2$2
                    @Override // zs3.InterfaceC88517g
                    public final void accept(DistanceIconObject distanceIconObject) {
                        lXRedemptionLocationPopUp2.showDistanceOnFirstAddress(distanceIconObject.getIcon(), distanceIconObject.getLabel());
                    }
                });
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final LinearLayout getAddressContainer() {
        return (LinearLayout) this.addressContainer.getValue(this, $$delegatedProperties[0]);
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final View getAddressView(String address) {
        View viewInflate = LayoutInflater.from(getContext()).inflate(C16007R.layout.activity_redemption_address, (ViewGroup) getAddressContainer(), false);
        ((TextView) viewInflate.findViewById(C16007R.id.activity_redemption_address)).setText(address);
        Intrinsics.m123812g(viewInflate);
        return viewInflate;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void showDistanceOnFirstAddress(int iconResourceId, String distance) {
        if (getAddressContainer().getChildCount() > 0) {
            View childAt = getAddressContainer().getChildAt(0);
            View viewFindViewById = childAt.findViewById(C16007R.id.distance_container);
            ImageView imageView = (ImageView) childAt.findViewById(C16007R.id.distance_icon);
            TextView textView = (TextView) childAt.findViewById(C16007R.id.distance_text);
            imageView.setImageResource(iconResourceId);
            textView.setText(distance);
            viewFindViewById.setVisibility(0);
        }
    }

    @NotNull
    public final LXRedemptionLocationPopUpViewModel getViewModel() {
        return (LXRedemptionLocationPopUpViewModel) this.viewModel.getValue(this, $$delegatedProperties[1]);
    }

    public final void setViewModel(@NotNull LXRedemptionLocationPopUpViewModel lXRedemptionLocationPopUpViewModel) {
        Intrinsics.checkNotNullParameter(lXRedemptionLocationPopUpViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[1], lXRedemptionLocationPopUpViewModel);
    }
}
