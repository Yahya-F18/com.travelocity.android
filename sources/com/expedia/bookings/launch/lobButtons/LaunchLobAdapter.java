package com.expedia.bookings.launch.lobButtons;

import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.RecyclerView.AbstractC4667e0;
import com.expedia.bookings.data.LobInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LaunchLobAdapter.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\b'\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\b\u0012\u0004\u0012\u00028\u00000\u0003B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0015\u0010\f\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\b¢\u0006\u0004\b\f\u0010\rR\u001a\u0010\u0005\u001a\u00020\u00048\u0004X\u0084\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u000e\u001a\u0004\b\u000f\u0010\u0010R\"\u0010\u0012\u001a\u00020\u00118\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015\"\u0004\b\u0016\u0010\u0017R(\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\u00188\u0004@\u0004X\u0084\u000e¢\u0006\u0012\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lcom/expedia/bookings/launch/lobButtons/LaunchLobAdapter;", "Landroidx/recyclerview/widget/RecyclerView$e0;", "VH", "Landroidx/recyclerview/widget/RecyclerView$h;", "Lcom/expedia/bookings/launch/lobButtons/LaunchLobWidgetViewModel;", "launchLobWidgetViewModel", "<init>", "(Lcom/expedia/bookings/launch/lobButtons/LaunchLobWidgetViewModel;)V", "", "getItemCount", "()I", "position", "getSpanSize", "(I)I", "Lcom/expedia/bookings/launch/lobButtons/LaunchLobWidgetViewModel;", "getLaunchLobWidgetViewModel", "()Lcom/expedia/bookings/launch/lobButtons/LaunchLobWidgetViewModel;", "", "enableLobs", "Z", "getEnableLobs", "()Z", "setEnableLobs", "(Z)V", "", "Lcom/expedia/bookings/data/LobInfo;", "lobInfos", "Ljava/util/List;", "getLobInfos", "()Ljava/util/List;", "setLobInfos", "(Ljava/util/List;)V", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public abstract class LaunchLobAdapter<VH extends RecyclerView.AbstractC4667e0> extends RecyclerView.AbstractC4670h<VH> {
    public static final int $stable = 8;
    private boolean enableLobs;

    @NotNull
    private final LaunchLobWidgetViewModel launchLobWidgetViewModel;

    @NotNull
    private List<? extends LobInfo> lobInfos;

    public LaunchLobAdapter(@NotNull LaunchLobWidgetViewModel launchLobWidgetViewModel) {
        Intrinsics.checkNotNullParameter(launchLobWidgetViewModel, "launchLobWidgetViewModel");
        this.launchLobWidgetViewModel = launchLobWidgetViewModel;
        this.enableLobs = launchLobWidgetViewModel.isOnline();
        this.lobInfos = launchLobWidgetViewModel.getLobInfoList();
    }

    public final boolean getEnableLobs() {
        return this.enableLobs;
    }

    @Override // androidx.recyclerview.widget.RecyclerView.AbstractC4670h
    public int getItemCount() {
        return this.lobInfos.size();
    }

    @NotNull
    public final LaunchLobWidgetViewModel getLaunchLobWidgetViewModel() {
        return this.launchLobWidgetViewModel;
    }

    @NotNull
    public final List<LobInfo> getLobInfos() {
        return this.lobInfos;
    }

    public final int getSpanSize(int position) {
        int itemCount = getItemCount();
        return (itemCount > 0 && position == itemCount - 1 && position % 2 == 0) ? 2 : 1;
    }

    public final void setEnableLobs(boolean z14) {
        this.enableLobs = z14;
    }

    public final void setLobInfos(@NotNull List<? extends LobInfo> list) {
        Intrinsics.checkNotNullParameter(list, "<set-?>");
        this.lobInfos = list;
    }
}
