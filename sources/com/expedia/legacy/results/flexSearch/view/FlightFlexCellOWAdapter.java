package com.expedia.legacy.results.flexSearch.view;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import androidx.recyclerview.widget.RecyclerView;
import com.expedia.bookings.androidcommon.utils.stringFetcher.StringSource;
import com.expedia.flights.C14424R;
import com.expedia.legacy.data.FlexibleSearchResponse;
import com.expedia.legacy.results.flexSearch.p121vm.FlightFlexCellOWViewHolderManager;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.l41;
import org.jetbrains.annotations.NotNull;
import vt3.C78332b;

/* compiled from: FlightFlexCellOWAdapter.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u0002\n\u0002\b\b\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B+\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bJ\u0017\u0010\u000e\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000e\u0010\u000fJ\u001f\u0010\u0013\u001a\u00020\u00022\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0012\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u001f\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u0017\u001a\u00020\u00022\u0006\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\u0019\u0010\u001aR\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u001bR\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\u00068\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0007\u0010\u001cR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lcom/expedia/legacy/results/flexSearch/view/FlightFlexCellOWAdapter;", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/expedia/legacy/results/flexSearch/view/FlexCellOWViewHolder;", "", "Lcom/expedia/legacy/data/FlexibleSearchResponse$FlexCellResult;", "flexSearchResults", "Lvt3/b;", "selectedFlexCell", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "stringSource", "<init>", "(Ljava/util/List;Lvt3/b;Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;)V", "", "position", "getItemViewType", "(I)I", "Landroid/view/ViewGroup;", LocalState.JSON_PROPERTY_PARENT, "viewType", "onCreateViewHolder", "(Landroid/view/ViewGroup;I)Lcom/expedia/legacy/results/flexSearch/view/FlexCellOWViewHolder;", "getItemCount", "()I", "holder", "", "onBindViewHolder", "(Lcom/expedia/legacy/results/flexSearch/view/FlexCellOWViewHolder;I)V", "Ljava/util/List;", "Lvt3/b;", "Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "getStringSource", "()Lcom/expedia/bookings/androidcommon/utils/stringFetcher/StringSource;", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class FlightFlexCellOWAdapter extends RecyclerView.AbstractC4670h<FlexCellOWViewHolder> {
    public static final int $stable = 8;

    @NotNull
    private final List<FlexibleSearchResponse.FlexCellResult> flexSearchResults;

    @NotNull
    private final C78332b<FlexibleSearchResponse.FlexCellResult> selectedFlexCell;

    @NotNull
    private final StringSource stringSource;

    public FlightFlexCellOWAdapter(@NotNull List<FlexibleSearchResponse.FlexCellResult> flexSearchResults, @NotNull C78332b<FlexibleSearchResponse.FlexCellResult> selectedFlexCell, @NotNull StringSource stringSource) {
        Intrinsics.checkNotNullParameter(flexSearchResults, "flexSearchResults");
        Intrinsics.checkNotNullParameter(selectedFlexCell, "selectedFlexCell");
        Intrinsics.checkNotNullParameter(stringSource, "stringSource");
        this.flexSearchResults = flexSearchResults;
        this.selectedFlexCell = selectedFlexCell;
        this.stringSource = stringSource;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void onBindViewHolder$lambda$0(FlightFlexCellOWAdapter flightFlexCellOWAdapter, int i14, View view) {
        flightFlexCellOWAdapter.selectedFlexCell.onNext(flightFlexCellOWAdapter.flexSearchResults.get(i14));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemCount() {
        return this.flexSearchResults.size();
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemViewType(int position) {
        l41 theme = this.flexSearchResults.get(position).getTheme();
        return theme != null ? theme.ordinal() : l41.f194798g.ordinal();
    }

    @NotNull
    public final StringSource getStringSource() {
        return this.stringSource;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public void onBindViewHolder(@NotNull FlexCellOWViewHolder holder, final int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(new FlightFlexCellOWViewHolderManager(this.stringSource, this.flexSearchResults.get(position)));
        if (holder.itemView.isSelected()) {
            return;
        }
        holder.itemView.setOnClickListener(new View.OnClickListener() { // from class: com.expedia.legacy.results.flexSearch.view.a
            @Override // android.view.View.OnClickListener
            public final void onClick(View view) {
                FlightFlexCellOWAdapter.onBindViewHolder$lambda$0(this.f53117d, position, view);
            }
        });
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    @NotNull
    public FlexCellOWViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        View viewInflate;
        Intrinsics.checkNotNullParameter(parent, "parent");
        LayoutInflater layoutInflaterFrom = LayoutInflater.from(parent.getContext());
        if (viewType == l41.f194802k.ordinal() || viewType == l41.f194803l.ordinal() || viewType == l41.f194804m.ordinal() || viewType == l41.f194805n.ordinal()) {
            viewInflate = layoutInflaterFrom.inflate(C14424R.layout.flight_flex_cell_selected, parent, false);
            viewInflate.setSelected(true);
        } else {
            viewInflate = layoutInflaterFrom.inflate(C14424R.layout.flight_flex_cell_default, parent, false);
        }
        return new FlexCellOWViewHolder(viewInflate);
    }
}
