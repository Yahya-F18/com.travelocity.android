package com.expedia.search.p141vo;

import com.expedia.bookings.androidcommon.template.block.Block;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: StartSearchState.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000f\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0006HÆ\u0003J-\u0010\u0012\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0013\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0016HÖ\u0001J\t\u0010\u0017\u001a\u00020\u0018HÖ\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\r¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/search/vo/StartSearchState;", "", "items", "", "Lcom/expedia/bookings/androidcommon/template/block/Block;", "pullRefreshing", "", "pullRefreshEnabled", "<init>", "(Ljava/util/List;ZZ)V", "getItems", "()Ljava/util/List;", "getPullRefreshing", "()Z", "getPullRefreshEnabled", "component1", "component2", "component3", "copy", "equals", "other", "hashCode", "", "toString", "", "search_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class StartSearchState {
    public static final int $stable = 8;

    @NotNull
    private final List<Block> items;
    private final boolean pullRefreshEnabled;
    private final boolean pullRefreshing;

    /* JADX WARN: Multi-variable type inference failed */
    public StartSearchState(@NotNull List<? extends Block> items, boolean z14, boolean z15) {
        Intrinsics.checkNotNullParameter(items, "items");
        this.items = items;
        this.pullRefreshing = z14;
        this.pullRefreshEnabled = z15;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ StartSearchState copy$default(StartSearchState startSearchState, List list, boolean z14, boolean z15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = startSearchState.items;
        }
        if ((i14 & 2) != 0) {
            z14 = startSearchState.pullRefreshing;
        }
        if ((i14 & 4) != 0) {
            z15 = startSearchState.pullRefreshEnabled;
        }
        return startSearchState.copy(list, z14, z15);
    }

    @NotNull
    public final List<Block> component1() {
        return this.items;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getPullRefreshing() {
        return this.pullRefreshing;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getPullRefreshEnabled() {
        return this.pullRefreshEnabled;
    }

    @NotNull
    public final StartSearchState copy(@NotNull List<? extends Block> items, boolean pullRefreshing, boolean pullRefreshEnabled) {
        Intrinsics.checkNotNullParameter(items, "items");
        return new StartSearchState(items, pullRefreshing, pullRefreshEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof StartSearchState)) {
            return false;
        }
        StartSearchState startSearchState = (StartSearchState) other;
        return Intrinsics.m123810e(this.items, startSearchState.items) && this.pullRefreshing == startSearchState.pullRefreshing && this.pullRefreshEnabled == startSearchState.pullRefreshEnabled;
    }

    @NotNull
    public final List<Block> getItems() {
        return this.items;
    }

    public final boolean getPullRefreshEnabled() {
        return this.pullRefreshEnabled;
    }

    public final boolean getPullRefreshing() {
        return this.pullRefreshing;
    }

    public int hashCode() {
        return (((this.items.hashCode() * 31) + Boolean.hashCode(this.pullRefreshing)) * 31) + Boolean.hashCode(this.pullRefreshEnabled);
    }

    @NotNull
    public String toString() {
        return "StartSearchState(items=" + this.items + ", pullRefreshing=" + this.pullRefreshing + ", pullRefreshEnabled=" + this.pullRefreshEnabled + ")";
    }

    public /* synthetic */ StartSearchState(List list, boolean z14, boolean z15, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i14 & 2) != 0 ? false : z14, (i14 & 4) != 0 ? false : z15);
    }
}
