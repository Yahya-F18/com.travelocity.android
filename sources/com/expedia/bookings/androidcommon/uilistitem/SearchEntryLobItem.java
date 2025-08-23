package com.expedia.bookings.androidcommon.uilistitem;

import com.expedia.bookings.androidcommon.template.block.BlockViewType;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tz2.InterfaceC74589u;

/* compiled from: SearchEntryLobItem.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B1\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0012\u0010\r\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0010J:\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\b\u001a\u00020\u0006HÆ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\fJ\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00062\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u001a\u0010\u0003\u001a\u00020\u00028\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0003\u0010\u001c\u001a\u0004\b\u001d\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010\u001e\u001a\u0004\b\u001f\u0010\u000eR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010 \u001a\u0004\b\u0007\u0010\u0010R\u0017\u0010\b\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010 \u001a\u0004\b\b\u0010\u0010R\u001a\u0010\"\u001a\u00020!8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%¨\u0006&"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/uilistitem/SearchEntryLobItem;", "Lcom/expedia/bookings/androidcommon/uilistitem/StorefrontItem;", "", "id", "Ltz2/u;", "telemetryProvider", "", "isLastActivitySignalWarm", "isSearchLocationPackagesBFFEnabled", "<init>", "(Ljava/lang/String;Ltz2/u;ZZ)V", "component1", "()Ljava/lang/String;", "component2", "()Ltz2/u;", "component3", "()Z", "component4", "copy", "(Ljava/lang/String;Ltz2/u;ZZ)Lcom/expedia/bookings/androidcommon/uilistitem/SearchEntryLobItem;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "Ltz2/u;", "getTelemetryProvider", "Z", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "blockViewType", "Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "getBlockViewType", "()Lcom/expedia/bookings/androidcommon/template/block/BlockViewType;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class SearchEntryLobItem implements StorefrontItem {
    public static final int $stable = 0;

    @NotNull
    private final BlockViewType blockViewType;

    @NotNull
    private final String id;
    private final boolean isLastActivitySignalWarm;
    private final boolean isSearchLocationPackagesBFFEnabled;
    private final InterfaceC74589u telemetryProvider;

    public SearchEntryLobItem() {
        this(null, null, false, false, 15, null);
    }

    public static /* synthetic */ SearchEntryLobItem copy$default(SearchEntryLobItem searchEntryLobItem, String str, InterfaceC74589u interfaceC74589u, boolean z14, boolean z15, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = searchEntryLobItem.id;
        }
        if ((i14 & 2) != 0) {
            interfaceC74589u = searchEntryLobItem.telemetryProvider;
        }
        if ((i14 & 4) != 0) {
            z14 = searchEntryLobItem.isLastActivitySignalWarm;
        }
        if ((i14 & 8) != 0) {
            z15 = searchEntryLobItem.isSearchLocationPackagesBFFEnabled;
        }
        return searchEntryLobItem.copy(str, interfaceC74589u, z14, z15);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: component2, reason: from getter */
    public final InterfaceC74589u getTelemetryProvider() {
        return this.telemetryProvider;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getIsLastActivitySignalWarm() {
        return this.isLastActivitySignalWarm;
    }

    /* renamed from: component4, reason: from getter */
    public final boolean getIsSearchLocationPackagesBFFEnabled() {
        return this.isSearchLocationPackagesBFFEnabled;
    }

    @NotNull
    public final SearchEntryLobItem copy(@NotNull String id4, InterfaceC74589u telemetryProvider, boolean isLastActivitySignalWarm, boolean isSearchLocationPackagesBFFEnabled) {
        Intrinsics.checkNotNullParameter(id4, "id");
        return new SearchEntryLobItem(id4, telemetryProvider, isLastActivitySignalWarm, isSearchLocationPackagesBFFEnabled);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchEntryLobItem)) {
            return false;
        }
        SearchEntryLobItem searchEntryLobItem = (SearchEntryLobItem) other;
        return Intrinsics.m123810e(this.id, searchEntryLobItem.id) && Intrinsics.m123810e(this.telemetryProvider, searchEntryLobItem.telemetryProvider) && this.isLastActivitySignalWarm == searchEntryLobItem.isLastActivitySignalWarm && this.isSearchLocationPackagesBFFEnabled == searchEntryLobItem.isSearchLocationPackagesBFFEnabled;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public BlockViewType getBlockViewType() {
        return this.blockViewType;
    }

    @Override // com.expedia.bookings.androidcommon.template.block.Block
    @NotNull
    public String getId() {
        return this.id;
    }

    public final InterfaceC74589u getTelemetryProvider() {
        return this.telemetryProvider;
    }

    public int hashCode() {
        int iHashCode = this.id.hashCode() * 31;
        InterfaceC74589u interfaceC74589u = this.telemetryProvider;
        return ((((iHashCode + (interfaceC74589u == null ? 0 : interfaceC74589u.hashCode())) * 31) + Boolean.hashCode(this.isLastActivitySignalWarm)) * 31) + Boolean.hashCode(this.isSearchLocationPackagesBFFEnabled);
    }

    public final boolean isLastActivitySignalWarm() {
        return this.isLastActivitySignalWarm;
    }

    public final boolean isSearchLocationPackagesBFFEnabled() {
        return this.isSearchLocationPackagesBFFEnabled;
    }

    @NotNull
    public String toString() {
        return "SearchEntryLobItem(id=" + this.id + ", telemetryProvider=" + this.telemetryProvider + ", isLastActivitySignalWarm=" + this.isLastActivitySignalWarm + ", isSearchLocationPackagesBFFEnabled=" + this.isSearchLocationPackagesBFFEnabled + ")";
    }

    public SearchEntryLobItem(@NotNull String id4, InterfaceC74589u interfaceC74589u, boolean z14, boolean z15) {
        Intrinsics.checkNotNullParameter(id4, "id");
        this.id = id4;
        this.telemetryProvider = interfaceC74589u;
        this.isLastActivitySignalWarm = z14;
        this.isSearchLocationPackagesBFFEnabled = z15;
        this.blockViewType = BlockViewType.SEARCH_ENTRY_LOB;
    }

    public /* synthetic */ SearchEntryLobItem(String str, InterfaceC74589u interfaceC74589u, boolean z14, boolean z15, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? UIListItemIds.SEARCH_ENTRY_LOB : str, (i14 & 2) != 0 ? null : interfaceC74589u, (i14 & 4) != 0 ? false : z14, (i14 & 8) != 0 ? false : z15);
    }
}
