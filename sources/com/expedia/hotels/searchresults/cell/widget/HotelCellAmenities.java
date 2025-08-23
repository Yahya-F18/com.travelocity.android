package com.expedia.hotels.searchresults.cell.widget;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.constraintlayout.helper.widget.Flow;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.expedia.bookings.androidcommon.utils.NamedDrawableFinder;
import com.expedia.bookings.data.hotels.PropertyAmenity;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.hotels.C15181R;
import com.expedia.hotels.searchresults.cell.HotelViewModel;
import com.p063eg.android.p064ui.components.TextView;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: HotelCellAmenities.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\u000e\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u0016J\b\u0010\u0017\u001a\u00020\u0014H\u0002R\u001b\u0010\b\u001a\u00020\t8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\n\u0010\u000bR\u001b\u0010\u000e\u001a\u00020\u000f8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\r\u001a\u0004\b\u0010\u0010\u0011¨\u0006\u0018"}, m122960d2 = {"Lcom/expedia/hotels/searchresults/cell/widget/HotelCellAmenities;", "Landroid/widget/LinearLayout;", "context", "Landroid/content/Context;", "attrs", "Landroid/util/AttributeSet;", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "amenitiesContainer", "Landroidx/constraintlayout/widget/ConstraintLayout;", "getAmenitiesContainer", "()Landroidx/constraintlayout/widget/ConstraintLayout;", "amenitiesContainer$delegate", "Lkotlin/properties/ReadOnlyProperty;", "amenitiesContainerFlow", "Landroidx/constraintlayout/helper/widget/Flow;", "getAmenitiesContainerFlow", "()Landroidx/constraintlayout/helper/widget/Flow;", "amenitiesContainerFlow$delegate", "update", "", "viewModel", "Lcom/expedia/hotels/searchresults/cell/HotelViewModel;", "removeViews", "hotels_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class HotelCellAmenities extends LinearLayout {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(HotelCellAmenities.class, "amenitiesContainer", "getAmenitiesContainer()Landroidx/constraintlayout/widget/ConstraintLayout;", 0)), Reflection.m123848l(new PropertyReference1Impl(HotelCellAmenities.class, "amenitiesContainerFlow", "getAmenitiesContainerFlow()Landroidx/constraintlayout/helper/widget/Flow;", 0))};
    public static final int $stable = 8;

    /* renamed from: amenitiesContainer$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty amenitiesContainer;

    /* renamed from: amenitiesContainerFlow$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty amenitiesContainerFlow;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public HotelCellAmenities(@NotNull Context context, @NotNull AttributeSet attrs) {
        super(context, attrs);
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(attrs, "attrs");
        this.amenitiesContainer = KotterKnifeKt.bindView(this, C15181R.id.amenities_container);
        this.amenitiesContainerFlow = KotterKnifeKt.bindView(this, C15181R.id.amenities_container_flow);
        View.inflate(context, C15181R.layout.hotel_cell_amenities, this);
    }

    private final ConstraintLayout getAmenitiesContainer() {
        return (ConstraintLayout) this.amenitiesContainer.getValue(this, $$delegatedProperties[0]);
    }

    private final Flow getAmenitiesContainerFlow() {
        return (Flow) this.amenitiesContainerFlow.getValue(this, $$delegatedProperties[1]);
    }

    private final void removeViews() {
        if (getAmenitiesContainer().getChildCount() > 1) {
            getAmenitiesContainerFlow().setReferencedIds(new int[0]);
            getAmenitiesContainer().removeViews(1, getAmenitiesContainer().getChildCount() - 1);
        }
    }

    public final void update(@NotNull HotelViewModel viewModel) {
        Intrinsics.checkNotNullParameter(viewModel, "viewModel");
        List<PropertyAmenity> amenities = viewModel.getAmenities();
        List<PropertyAmenity> list = amenities;
        if (list == null || list.isEmpty()) {
            setVisibility(8);
            return;
        }
        removeViews();
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(getContext());
        int[] iArr = new int[amenities.size()];
        int size = amenities.size();
        for (int i14 = 0; i14 < size; i14++) {
            View viewInflate = layoutInflaterFrom.inflate(C15181R.layout.hotel_cell_amenity_item, (ViewGroup) getAmenitiesContainer(), false);
            ImageView imageView = (ImageView) viewInflate.findViewById(C15181R.id.amenityIcon);
            TextView textView = (TextView) viewInflate.findViewById(C15181R.id.amenityName);
            PropertyAmenity propertyAmenity = amenities.get(i14);
            Context context = getContext();
            Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
            imageView.setImageDrawable(new NamedDrawableFinder(context).getIconDrawableFromName(propertyAmenity.getIcon()));
            textView.setText(propertyAmenity.getName());
            viewInflate.setId(View.generateViewId());
            iArr[i14] = viewInflate.getId();
            getAmenitiesContainer().addView(viewInflate);
        }
        getAmenitiesContainerFlow().setReferencedIds(iArr);
        setVisibility(0);
    }
}
