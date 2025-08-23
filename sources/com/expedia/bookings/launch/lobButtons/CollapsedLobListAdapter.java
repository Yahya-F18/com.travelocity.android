package com.expedia.bookings.launch.lobButtons;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import com.expedia.bookings.C9869R;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CollapsedLobListAdapter.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0004¢\u0006\u0004\b\u0005\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\u00022\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0016J\u0018\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u00022\u0006\u0010\u000f\u001a\u00020\u000bH\u0016¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/launch/lobButtons/CollapsedLobListAdapter;", "Lcom/expedia/bookings/launch/lobButtons/LaunchLobAdapter;", "Lcom/expedia/bookings/launch/lobButtons/CollapsedLobButtonViewHolder;", "launchLobWidgetViewModel", "Lcom/expedia/bookings/launch/lobButtons/LaunchLobWidgetViewModel;", "<init>", "(Lcom/expedia/bookings/launch/lobButtons/LaunchLobWidgetViewModel;)V", "onCreateViewHolder", LocalState.JSON_PROPERTY_PARENT, "Landroid/view/ViewGroup;", "viewType", "", "onBindViewHolder", "", "holder", "position", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CollapsedLobListAdapter extends LaunchLobAdapter<CollapsedLobButtonViewHolder> {
    public static final int $stable = 0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CollapsedLobListAdapter(@NotNull LaunchLobWidgetViewModel launchLobWidgetViewModel) {
        super(launchLobWidgetViewModel);
        Intrinsics.checkNotNullParameter(launchLobWidgetViewModel, "launchLobWidgetViewModel");
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public void onBindViewHolder(@NotNull CollapsedLobButtonViewHolder holder, int position) {
        Intrinsics.checkNotNullParameter(holder, "holder");
        holder.bind(new CollapsedLobButtonViewModel(getLobInfos().get(position), getEnableLobs(), getLaunchLobWidgetViewModel().getPackageTitleProvider()));
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    @NotNull
    public CollapsedLobButtonViewHolder onCreateViewHolder(@NotNull ViewGroup parent, int viewType) {
        Intrinsics.checkNotNullParameter(parent, "parent");
        View viewInflate = LayoutInflater.from(parent.getContext()).inflate(C9869R.layout.cell_collapsed_lob_button, parent, false);
        Intrinsics.m123812g(viewInflate);
        return new CollapsedLobButtonViewHolder(viewInflate, getLaunchLobWidgetViewModel());
    }
}
