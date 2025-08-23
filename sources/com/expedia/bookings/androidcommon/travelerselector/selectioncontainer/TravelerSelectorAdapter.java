package com.expedia.bookings.androidcommon.travelerselector.selectioncontainer;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.androidcommon.config.ProductFlavourFeatureConfig;
import com.expedia.bookings.androidcommon.databinding.LayoutTravelerSelectionContainerViewBinding;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.Room;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.TravelerSelectorInputConfig;
import com.expedia.bookings.androidcommon.travelerselector.eventListeners.RemoveRoomClickListener;
import com.expedia.bookings.androidcommon.travelerselector.eventListeners.TravelerAgeChangedListener;
import com.expedia.bookings.androidcommon.travelerselector.eventListeners.TravelerCountChangeListener;
import com.expedia.bookings.androidcommon.utils.AccessibilityUtil;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringProvider;
import com.expedia.bookings.growth.utils.ShareLogConstants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TravelerSelectorAdapter.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0002\b\f\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001BG\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\u0006\u0010\u0011\u001a\u00020\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u001f\u0010\u0018\u001a\u00020\u00022\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001f\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u001a\u001a\u00020\u00022\u0006\u0010\u001b\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010\u001f\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u001f\u0010 R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010!R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\"R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010#R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010$R\u0014\u0010\r\u001a\u00020\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010%R\u0016\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010&R\u0014\u0010\u0011\u001a\u00020\u00108\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010'¨\u0006("}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/travelerselector/selectioncontainer/TravelerSelectorAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/expedia/bookings/androidcommon/travelerselector/selectioncontainer/TravelerSelectorViewHolder;", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectorInputConfig;", "selectorInputConfig", "", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/Room;", ShareLogConstants.ROOMS, "Lcom/expedia/bookings/androidcommon/travelerselector/eventListeners/RemoveRoomClickListener;", "removeRoomClickListener", "Lcom/expedia/bookings/androidcommon/travelerselector/eventListeners/TravelerCountChangeListener;", "travelerCountChangeListener", "Lcom/expedia/bookings/androidcommon/travelerselector/eventListeners/TravelerAgeChangedListener;", "travelerAgeChangedListener", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "productFlavourFeatureConfig", "Lcom/expedia/bookings/androidcommon/utils/AccessibilityUtil;", "accessibilityUtil", "<init>", "(Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectorInputConfig;Ljava/util/List;Lcom/expedia/bookings/androidcommon/travelerselector/eventListeners/RemoveRoomClickListener;Lcom/expedia/bookings/androidcommon/travelerselector/eventListeners/TravelerCountChangeListener;Lcom/expedia/bookings/androidcommon/travelerselector/eventListeners/TravelerAgeChangedListener;Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;Lcom/expedia/bookings/androidcommon/utils/AccessibilityUtil;)V", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "", "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/expedia/bookings/androidcommon/travelerselector/selectioncontainer/TravelerSelectorViewHolder;", "holder", "position", "", "onBindViewHolder", "(Lcom/expedia/bookings/androidcommon/travelerselector/selectioncontainer/TravelerSelectorViewHolder;I)V", "getItemCount", "()I", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/TravelerSelectorInputConfig;", "Ljava/util/List;", "Lcom/expedia/bookings/androidcommon/travelerselector/eventListeners/RemoveRoomClickListener;", "Lcom/expedia/bookings/androidcommon/travelerselector/eventListeners/TravelerCountChangeListener;", "Lcom/expedia/bookings/androidcommon/travelerselector/eventListeners/TravelerAgeChangedListener;", "Lcom/expedia/bookings/androidcommon/config/ProductFlavourFeatureConfig;", "Lcom/expedia/bookings/androidcommon/utils/AccessibilityUtil;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class TravelerSelectorAdapter extends RecyclerView.AbstractC4670h<TravelerSelectorViewHolder> {
    public static final int $stable = 8;

    @NotNull
    private final AccessibilityUtil accessibilityUtil;
    private final ProductFlavourFeatureConfig productFlavourFeatureConfig;

    @NotNull
    private final RemoveRoomClickListener removeRoomClickListener;

    @NotNull
    private final List<Room> rooms;

    @NotNull
    private final TravelerSelectorInputConfig selectorInputConfig;

    @NotNull
    private final TravelerAgeChangedListener travelerAgeChangedListener;

    @NotNull
    private final TravelerCountChangeListener travelerCountChangeListener;

    public TravelerSelectorAdapter(@NotNull TravelerSelectorInputConfig selectorInputConfig, @NotNull List<Room> rooms, @NotNull RemoveRoomClickListener removeRoomClickListener, @NotNull TravelerCountChangeListener travelerCountChangeListener, @NotNull TravelerAgeChangedListener travelerAgeChangedListener, ProductFlavourFeatureConfig productFlavourFeatureConfig, @NotNull AccessibilityUtil accessibilityUtil) {
        Intrinsics.checkNotNullParameter(selectorInputConfig, "selectorInputConfig");
        Intrinsics.checkNotNullParameter(rooms, "rooms");
        Intrinsics.checkNotNullParameter(removeRoomClickListener, "removeRoomClickListener");
        Intrinsics.checkNotNullParameter(travelerCountChangeListener, "travelerCountChangeListener");
        Intrinsics.checkNotNullParameter(travelerAgeChangedListener, "travelerAgeChangedListener");
        Intrinsics.checkNotNullParameter(accessibilityUtil, "accessibilityUtil");
        this.selectorInputConfig = selectorInputConfig;
        this.rooms = rooms;
        this.removeRoomClickListener = removeRoomClickListener;
        this.travelerCountChangeListener = travelerCountChangeListener;
        this.travelerAgeChangedListener = travelerAgeChangedListener;
        this.productFlavourFeatureConfig = productFlavourFeatureConfig;
        this.accessibilityUtil = accessibilityUtil;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemCount() {
        return this.rooms.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public void onBindViewHolder(@NotNull TravelerSelectorViewHolder holder, int position) {
        boolean z14;
        Intrinsics.checkNotNullParameter(holder, "holder");
        Context context = holder.itemView.getContext();
        Intrinsics.checkNotNullExpressionValue(context, "getContext(...)");
        StringProvider stringProvider = new StringProvider(context);
        boolean z15 = false;
        if (getItemCount() > 1) {
            z14 = false;
            z15 = true;
        } else {
            z14 = false;
        }
        holder.setViewmodel(new TravelerSelectorViewHolderVM(stringProvider, z15, this.removeRoomClickListener, this.rooms.get(position), !(this.productFlavourFeatureConfig != null ? r7.shouldRemoveRoomsTexts() : z14)));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    @NotNull
    public TravelerSelectorViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutTravelerSelectionContainerViewBinding layoutTravelerSelectionContainerViewBindingInflate = LayoutTravelerSelectionContainerViewBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false);
        Intrinsics.checkNotNullExpressionValue(layoutTravelerSelectionContainerViewBindingInflate, "inflate(...)");
        return new TravelerSelectorViewHolder(layoutTravelerSelectionContainerViewBindingInflate, this.selectorInputConfig, this.travelerCountChangeListener, this.travelerAgeChangedListener, this.accessibilityUtil);
    }
}
