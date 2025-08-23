package com.expedia.bookings.androidcommon.travelerselector.ageselector;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.androidcommon.databinding.LayoutTravelerAgeInputBinding;
import com.expedia.bookings.androidcommon.travelerselector.datamodels.AgeInputConfig;
import com.expedia.bookings.androidcommon.travelerselector.eventListeners.TravelerAgeChangedListener;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AgeGridViewAdapter.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010!\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B%\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u001f\u0010\u000f\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u0012\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0016\u001a\u00020\u0006H\u0016¢\u0006\u0004\b\u0016\u0010\u0017R\u0014\u0010\u0004\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0004\u0010\u0018R\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u0019R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/travelerselector/ageselector/AgeGridViewAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/expedia/bookings/androidcommon/travelerselector/ageselector/AgeSelectorViewHolder;", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/AgeInputConfig;", "ageInputConfig", "", "", "travelerAges", "Lcom/expedia/bookings/androidcommon/travelerselector/eventListeners/TravelerAgeChangedListener;", "travelerAgeChangedListener", "<init>", "(Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/AgeInputConfig;Ljava/util/List;Lcom/expedia/bookings/androidcommon/travelerselector/eventListeners/TravelerAgeChangedListener;)V", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/expedia/bookings/androidcommon/travelerselector/ageselector/AgeSelectorViewHolder;", "holder", "position", "", "onBindViewHolder", "(Lcom/expedia/bookings/androidcommon/travelerselector/ageselector/AgeSelectorViewHolder;I)V", "getItemCount", "()I", "Lcom/expedia/bookings/androidcommon/travelerselector/datamodels/AgeInputConfig;", "Ljava/util/List;", "Lcom/expedia/bookings/androidcommon/travelerselector/eventListeners/TravelerAgeChangedListener;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class AgeGridViewAdapter extends RecyclerView.AbstractC4670h<AgeSelectorViewHolder> {
    public static final int $stable = 8;

    @NotNull
    private final AgeInputConfig ageInputConfig;

    @NotNull
    private final TravelerAgeChangedListener travelerAgeChangedListener;

    @NotNull
    private final List<Integer> travelerAges;

    public AgeGridViewAdapter(@NotNull AgeInputConfig ageInputConfig, @NotNull List<Integer> travelerAges, @NotNull TravelerAgeChangedListener travelerAgeChangedListener) {
        Intrinsics.checkNotNullParameter(ageInputConfig, "ageInputConfig");
        Intrinsics.checkNotNullParameter(travelerAges, "travelerAges");
        Intrinsics.checkNotNullParameter(travelerAgeChangedListener, "travelerAgeChangedListener");
        this.ageInputConfig = ageInputConfig;
        this.travelerAges = travelerAges;
        this.travelerAgeChangedListener = travelerAgeChangedListener;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemCount() {
        return this.travelerAges.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public void onBindViewHolder(@NotNull AgeSelectorViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bindData(this.travelerAges, position);
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    @NotNull
    public AgeSelectorViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutTravelerAgeInputBinding layoutTravelerAgeInputBindingInflate = LayoutTravelerAgeInputBinding.inflate(LayoutInflater.from(parent.getContext()));
        Intrinsics.checkNotNullExpressionValue(layoutTravelerAgeInputBindingInflate, "inflate(...)");
        return new AgeSelectorViewHolder(this.ageInputConfig, layoutTravelerAgeInputBindingInflate, this.travelerAgeChangedListener);
    }
}
