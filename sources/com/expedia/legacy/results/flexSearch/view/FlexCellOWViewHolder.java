package com.expedia.legacy.results.flexSearch.view;

import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.utils.KotterKnifeKt;
import com.expedia.flights.C14424R;
import com.expedia.legacy.data.FlexibleSearchResponse;
import com.expedia.legacy.results.flexSearch.p121vm.FlightFlexCellOWViewHolderManager;
import com.p063eg.android.p064ui.components.TextView;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.properties.ReadOnlyProperty;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlexCellOWViewHolder.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\t\u001a\u00020\b2\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0013\u001a\u00020\u000b8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b\u0011\u0010\r\u001a\u0004\b\u0012\u0010\u000fR\"\u0010\u0014\u001a\u00020\u00068\u0006@\u0006X\u0086.¢\u0006\u0012\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017\"\u0004\b\u0018\u0010\n¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/legacy/results/flexSearch/view/FlexCellOWViewHolder;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "Landroid/view/View;", "itemView", "<init>", "(Landroid/view/View;)V", "Lcom/expedia/legacy/results/flexSearch/vm/FlightFlexCellOWViewHolderManager;", "vm", "", "bind", "(Lcom/expedia/legacy/results/flexSearch/vm/FlightFlexCellOWViewHolderManager;)V", "Lcom/eg/android/ui/components/TextView;", "labelText$delegate", "Lkotlin/properties/ReadOnlyProperty;", "getLabelText", "()Lcom/eg/android/ui/components/TextView;", "labelText", "valueText$delegate", "getValueText", "valueText", "manager", "Lcom/expedia/legacy/results/flexSearch/vm/FlightFlexCellOWViewHolderManager;", "getManager", "()Lcom/expedia/legacy/results/flexSearch/vm/FlightFlexCellOWViewHolderManager;", "setManager", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlexCellOWViewHolder extends RecyclerView.AbstractC4667e0 {
    static final /* synthetic */ KProperty<Object>[] $$delegatedProperties = {Reflection.m123848l(new PropertyReference1Impl(FlexCellOWViewHolder.class, "labelText", "getLabelText()Lcom/eg/android/ui/components/TextView;", 0)), Reflection.m123848l(new PropertyReference1Impl(FlexCellOWViewHolder.class, "valueText", "getValueText()Lcom/eg/android/ui/components/TextView;", 0))};
    public static final int $stable = 8;

    /* renamed from: labelText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty labelText;
    public FlightFlexCellOWViewHolderManager manager;

    /* renamed from: valueText$delegate, reason: from kotlin metadata */
    @NotNull
    private final ReadOnlyProperty valueText;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FlexCellOWViewHolder(@NotNull View itemView) {
        super(itemView);
        Intrinsics.checkNotNullParameter(itemView, "itemView");
        this.labelText = KotterKnifeKt.bindView(this, C14424R.id.flight_flex_date_text);
        this.valueText = KotterKnifeKt.bindView(this, C14424R.id.flight_flex_value_text);
    }

    private final TextView getLabelText() {
        return (TextView) this.labelText.getValue(this, $$delegatedProperties[0]);
    }

    private final TextView getValueText() {
        return (TextView) this.valueText.getValue(this, $$delegatedProperties[1]);
    }

    public final void bind(@NotNull FlightFlexCellOWViewHolderManager vm4) {
        Intrinsics.checkNotNullParameter(vm4, "vm");
        setManager(vm4);
        FlexibleSearchResponse.FlexCellResult flexSearchResult = getManager().getFlexSearchResult();
        getLabelText().setText(flexSearchResult.getLabelText());
        getValueText().setText(flexSearchResult.getValueText());
        this.itemView.setContentDescription(getManager().getContentDesc());
        getLabelText().setTextColor(this.itemView.getContext().getColor(getManager().getLabelColor()));
        getLabelText().setTextAppearance(getManager().getLabelFont());
        getValueText().setTextColor(this.itemView.getContext().getColor(getManager().getValueColor()));
        getValueText().setTextAppearance(getManager().getValueFont());
    }

    @NotNull
    public final FlightFlexCellOWViewHolderManager getManager() {
        FlightFlexCellOWViewHolderManager flightFlexCellOWViewHolderManager = this.manager;
        if (flightFlexCellOWViewHolderManager != null) {
            return flightFlexCellOWViewHolderManager;
        }
        Intrinsics.m123828w("manager");
        return null;
    }

    public final void setManager(@NotNull FlightFlexCellOWViewHolderManager flightFlexCellOWViewHolderManager) {
        Intrinsics.checkNotNullParameter(flightFlexCellOWViewHolderManager, "<set-?>");
        this.manager = flightFlexCellOWViewHolderManager;
    }
}
