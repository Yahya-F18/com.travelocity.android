package com.expedia.bookings.data.sdui.trips;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66206d2;
import rw3.C66213f;
import rw3.C66281s2;
import rw3.C66302x2;

/* compiled from: SDUITripItem.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u0000 32\u00020\u0001:\u000243B?\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bBS\b\u0010\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u0010J'\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001bJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001bJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0018\u0010 \u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b \u0010!JN\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u0010\b\u0002\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b$\u0010\u001bJ\u0010\u0010%\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010+\u001a\u0004\b,\u0010\u001bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010+\u001a\u0004\b-\u0010\u001bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010+\u001a\u0004\b.\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010/\u001a\u0004\b0\u0010\u001fR\u001f\u0010\t\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u00101\u001a\u0004\b2\u0010!¨\u00065"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripItem;", "", "", "itemId", "viewId", "filter", "Lcom/expedia/bookings/data/sdui/trips/SDUITripEntity;", "tripEntity", "", "segments", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/trips/SDUITripEntity;Ljava/util/List;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/trips/SDUITripEntity;Ljava/util/List;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripItem;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripEntity;", "component5", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/trips/SDUITripEntity;Ljava/util/List;)Lcom/expedia/bookings/data/sdui/trips/SDUITripItem;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getItemId", "getViewId", "getFilter", "Lcom/expedia/bookings/data/sdui/trips/SDUITripEntity;", "getTripEntity", "Ljava/util/List;", "getSegments", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUITripItem {
    private final String filter;

    @NotNull
    private final String itemId;
    private final List<String> segments;
    private final SDUITripEntity tripEntity;

    @NotNull
    private final String viewId;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {null, null, null, SDUITripEntity.INSTANCE.serializer(), new C66213f(C66302x2.f265857a)};

    /* compiled from: SDUITripItem.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripItem$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripItem;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUITripItem> serializer() {
            return SDUITripItem$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUITripItem(int i14, String str, String str2, String str3, SDUITripEntity sDUITripEntity, List list, C66281s2 c66281s2) {
        if (7 != (i14 & 7)) {
            C66206d2.m207664a(i14, 7, SDUITripItem$$serializer.INSTANCE.getDescriptor());
        }
        this.itemId = str;
        this.viewId = str2;
        this.filter = str3;
        if ((i14 & 8) == 0) {
            this.tripEntity = null;
        } else {
            this.tripEntity = sDUITripEntity;
        }
        if ((i14 & 16) == 0) {
            this.segments = null;
        } else {
            this.segments = list;
        }
    }

    public static /* synthetic */ SDUITripItem copy$default(SDUITripItem sDUITripItem, String str, String str2, String str3, SDUITripEntity sDUITripEntity, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sDUITripItem.itemId;
        }
        if ((i14 & 2) != 0) {
            str2 = sDUITripItem.viewId;
        }
        if ((i14 & 4) != 0) {
            str3 = sDUITripItem.filter;
        }
        if ((i14 & 8) != 0) {
            sDUITripEntity = sDUITripItem.tripEntity;
        }
        if ((i14 & 16) != 0) {
            list = sDUITripItem.segments;
        }
        List list2 = list;
        String str4 = str3;
        return sDUITripItem.copy(str, str2, str4, sDUITripEntity, list2);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUITripItem self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196984w(serialDesc, 0, self.itemId);
        output.mo196984w(serialDesc, 1, self.viewId);
        output.mo196987z(serialDesc, 2, C66302x2.f265857a, self.filter);
        if (output.mo196960F(serialDesc, 3) || self.tripEntity != null) {
            output.mo196987z(serialDesc, 3, interfaceC56343dArr[3], self.tripEntity);
        }
        if (!output.mo196960F(serialDesc, 4) && self.segments == null) {
            return;
        }
        output.mo196987z(serialDesc, 4, interfaceC56343dArr[4], self.segments);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getViewId() {
        return this.viewId;
    }

    /* renamed from: component3, reason: from getter */
    public final String getFilter() {
        return this.filter;
    }

    /* renamed from: component4, reason: from getter */
    public final SDUITripEntity getTripEntity() {
        return this.tripEntity;
    }

    public final List<String> component5() {
        return this.segments;
    }

    @NotNull
    public final SDUITripItem copy(@NotNull String itemId, @NotNull String viewId, String filter, SDUITripEntity tripEntity, List<String> segments) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        return new SDUITripItem(itemId, viewId, filter, tripEntity, segments);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUITripItem)) {
            return false;
        }
        SDUITripItem sDUITripItem = (SDUITripItem) other;
        return Intrinsics.m123810e(this.itemId, sDUITripItem.itemId) && Intrinsics.m123810e(this.viewId, sDUITripItem.viewId) && Intrinsics.m123810e(this.filter, sDUITripItem.filter) && this.tripEntity == sDUITripItem.tripEntity && Intrinsics.m123810e(this.segments, sDUITripItem.segments);
    }

    public final String getFilter() {
        return this.filter;
    }

    @NotNull
    public final String getItemId() {
        return this.itemId;
    }

    public final List<String> getSegments() {
        return this.segments;
    }

    public final SDUITripEntity getTripEntity() {
        return this.tripEntity;
    }

    @NotNull
    public final String getViewId() {
        return this.viewId;
    }

    public int hashCode() {
        int iHashCode = ((this.itemId.hashCode() * 31) + this.viewId.hashCode()) * 31;
        String str = this.filter;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        SDUITripEntity sDUITripEntity = this.tripEntity;
        int iHashCode3 = (iHashCode2 + (sDUITripEntity == null ? 0 : sDUITripEntity.hashCode())) * 31;
        List<String> list = this.segments;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SDUITripItem(itemId=" + this.itemId + ", viewId=" + this.viewId + ", filter=" + this.filter + ", tripEntity=" + this.tripEntity + ", segments=" + this.segments + ")";
    }

    public SDUITripItem(@NotNull String itemId, @NotNull String viewId, String str, SDUITripEntity sDUITripEntity, List<String> list) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(viewId, "viewId");
        this.itemId = itemId;
        this.viewId = viewId;
        this.filter = str;
        this.tripEntity = sDUITripEntity;
        this.segments = list;
    }

    public /* synthetic */ SDUITripItem(String str, String str2, String str3, SDUITripEntity sDUITripEntity, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, (i14 & 8) != 0 ? null : sDUITripEntity, (i14 & 16) != 0 ? null : list);
    }
}
