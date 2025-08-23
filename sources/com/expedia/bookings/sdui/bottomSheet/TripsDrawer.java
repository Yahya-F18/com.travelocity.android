package com.expedia.bookings.sdui.bottomSheet;

import j23.AbstractC36062d;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import x43.InterfaceViewOnClickListenerC81572k;

/* compiled from: TripsDrawer.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0010\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0012\u0010\t\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\u000b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ0\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0012\b\u0002\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u0004HÆ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0019\u001a\u0004\b\u001a\u0010\nR!\u0010\u0006\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u001b\u001a\u0004\b\u001c\u0010\f¨\u0006\u001d"}, m122960d2 = {"Lcom/expedia/bookings/sdui/bottomSheet/TripsDrawer;", "", "Lx43/k;", "header", "", "Lj23/d;", "listItems", "<init>", "(Lx43/k;Ljava/util/List;)V", "component1", "()Lx43/k;", "component2", "()Ljava/util/List;", "copy", "(Lx43/k;Ljava/util/List;)Lcom/expedia/bookings/sdui/bottomSheet/TripsDrawer;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lx43/k;", "getHeader", "Ljava/util/List;", "getListItems", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class TripsDrawer {
    public static final int $stable = 8;
    private final InterfaceViewOnClickListenerC81572k header;

    @NotNull
    private final List<AbstractC36062d<?>> listItems;

    /* JADX WARN: Multi-variable type inference failed */
    public TripsDrawer(InterfaceViewOnClickListenerC81572k interfaceViewOnClickListenerC81572k, @NotNull List<? extends AbstractC36062d<?>> listItems) {
        Intrinsics.checkNotNullParameter(listItems, "listItems");
        this.header = interfaceViewOnClickListenerC81572k;
        this.listItems = listItems;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ TripsDrawer copy$default(TripsDrawer tripsDrawer, InterfaceViewOnClickListenerC81572k interfaceViewOnClickListenerC81572k, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            interfaceViewOnClickListenerC81572k = tripsDrawer.header;
        }
        if ((i14 & 2) != 0) {
            list = tripsDrawer.listItems;
        }
        return tripsDrawer.copy(interfaceViewOnClickListenerC81572k, list);
    }

    /* renamed from: component1, reason: from getter */
    public final InterfaceViewOnClickListenerC81572k getHeader() {
        return this.header;
    }

    @NotNull
    public final List<AbstractC36062d<?>> component2() {
        return this.listItems;
    }

    @NotNull
    public final TripsDrawer copy(InterfaceViewOnClickListenerC81572k header, @NotNull List<? extends AbstractC36062d<?>> listItems) {
        Intrinsics.checkNotNullParameter(listItems, "listItems");
        return new TripsDrawer(header, listItems);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsDrawer)) {
            return false;
        }
        TripsDrawer tripsDrawer = (TripsDrawer) other;
        return Intrinsics.m123810e(this.header, tripsDrawer.header) && Intrinsics.m123810e(this.listItems, tripsDrawer.listItems);
    }

    public final InterfaceViewOnClickListenerC81572k getHeader() {
        return this.header;
    }

    @NotNull
    public final List<AbstractC36062d<?>> getListItems() {
        return this.listItems;
    }

    public int hashCode() {
        InterfaceViewOnClickListenerC81572k interfaceViewOnClickListenerC81572k = this.header;
        return ((interfaceViewOnClickListenerC81572k == null ? 0 : interfaceViewOnClickListenerC81572k.hashCode()) * 31) + this.listItems.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsDrawer(header=" + this.header + ", listItems=" + this.listItems + ")";
    }
}
