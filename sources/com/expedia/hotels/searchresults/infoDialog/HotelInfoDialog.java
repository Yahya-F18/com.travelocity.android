package com.expedia.hotels.searchresults.infoDialog;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.expedia.bookings.androidcommon.C10001R;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.hotels.C15181R;
import com.expedia.util.NotNullObservableProperty;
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

/* compiled from: HotelInfoDialog.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u0016\u0010\u0016\u001a\u00020\u00172\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u0019H\u0007J\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001aH\u0007R\u001b\u0010\b\u001a\u00020\u00018FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\t\u0010\nR+\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\r\u001a\u00020\u000e8F@FX\u0086\u008e\u0002¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/infoDialog/HotelInfoDialog;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "linearLayout", "getLinearLayout", "()Landroid/widget/LinearLayout;", "linearLayout$delegate", "Lkotlin/properties/ReadOnlyProperty;", "<set-?>", "Lcom/expedia/hotels/searchresults/infoDialog/HotelInfoDialogViewModel;", "viewModel", "getViewModel", "()Lcom/expedia/hotels/searchresults/infoDialog/HotelInfoDialogViewModel;", "setViewModel", "(Lcom/expedia/hotels/searchresults/infoDialog/HotelInfoDialogViewModel;)V", "viewModel$delegate", "Lkotlin/properties/ReadWriteProperty;", "initInfoView", "", "featuredAmenities", "", "", "createRow", "Landroid/view/View;", "amenity", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class HotelInfoDialog extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(HotelInfoDialog.class, "linearLayout", "getLinearLayout()Landroid/widget/LinearLayout;", 0)), Reflection.m123844h(new MutablePropertyReference1Impl(HotelInfoDialog.class, "viewModel", "getViewModel()Lcom/expedia/hotels/searchresults/infoDialog/HotelInfoDialogViewModel;", 0))};
    public static final int $stable = 8;

    /* renamed from: linearLayout$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty linearLayout;

    /* renamed from: viewModel$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadWriteProperty viewModel;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotelInfoDialog(@NotNull Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        Intrinsics.checkNotNullParameter(context, "context");
        this.linearLayout = KotterKnifeKt.bindView(this, C15181R.id.hotel_info_dialog_item_container);
        this.viewModel = new NotNullObservableProperty<HotelInfoDialogViewModel>() { // from class: com.expedia.hotels.searchresults.infoDialog.HotelInfoDialog$special$$inlined$notNullAndObservable$1
            @Override // com.expedia.util.NotNullObservableProperty
            public void afterChange(HotelInfoDialogViewModel newValue) {
                Intrinsics.checkNotNullParameter(newValue, "newValue");
                C78332b<List<String>> featuredAmenitiesStream = newValue.getFeaturedAmenitiesStream();
                final HotelInfoDialog hotelInfoDialog = this.this$0;
                featuredAmenitiesStream.subscribe(new InterfaceC88517g() { // from class: com.expedia.hotels.searchresults.infoDialog.HotelInfoDialog$viewModel$2$1
                    @Override // zs3.InterfaceC88517g
                    public final void accept(List<String> list) {
                        HotelInfoDialog hotelInfoDialog2 = hotelInfoDialog;
                        Intrinsics.m123812g(list);
                        hotelInfoDialog2.initInfoView(list);
                    }
                });
            }
        };
        View.inflate(context, C15181R.layout.hotel_info_dialog_container, this);
    }

    @NotNull
    public final View createRow(@NotNull String amenity) {
        Intrinsics.checkNotNullParameter(amenity, "amenity");
        View viewInflate = LayoutInflater.from(getContext()).inflate(C10001R.layout.basic_economy_rules_tv, (ViewGroup) getLinearLayout(), false);
        TextView textView = (TextView) viewInflate.findViewById(C10001R.id.basic_economy_rules_tv);
        textView.setText(amenity);
        textView.setTextColor(getContext().getColor(C15181R.color.packages_hotel_cell_internet_messaging));
        Intrinsics.m123812g(viewInflate);
        return viewInflate;
    }

    @NotNull
    public final LinearLayout getLinearLayout() {
        return (LinearLayout) this.linearLayout.getValue(this, $$delegatedProperties[0]);
    }

    @NotNull
    public final HotelInfoDialogViewModel getViewModel() {
        return (HotelInfoDialogViewModel) this.viewModel.getValue(this, $$delegatedProperties[1]);
    }

    public final void initInfoView(@NotNull List<String> featuredAmenities) {
        Intrinsics.checkNotNullParameter(featuredAmenities, "featuredAmenities");
        getLinearLayout().removeAllViews();
        Iterator<T> it = featuredAmenities.iterator();
        while (it.hasNext()) {
            getLinearLayout().addView(createRow((String) it.next()));
        }
    }

    public final void setViewModel(@NotNull HotelInfoDialogViewModel hotelInfoDialogViewModel) {
        Intrinsics.checkNotNullParameter(hotelInfoDialogViewModel, "<set-?>");
        this.viewModel.setValue(this, $$delegatedProperties[1], hotelInfoDialogViewModel);
    }
}
