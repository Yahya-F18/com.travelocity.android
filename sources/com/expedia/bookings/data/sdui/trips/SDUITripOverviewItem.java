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

/* compiled from: SDUITripOverviewItem.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u0000 /2\u00020\u0001:\u00020/B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tBI\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0019J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u0019J\u0018\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJD\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0019J\u0010\u0010!\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&R\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0019\"\u0004\b)\u0010*R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010'\u001a\u0004\b+\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b,\u0010\u0019R\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010-\u001a\u0004\b.\u0010\u001d¨\u00061"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripOverviewItem;", "", "", "tripViewId", "filter", "inviteId", "", "segments", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripOverviewItem;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "component4", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)Lcom/expedia/bookings/data/sdui/trips/SDUITripOverviewItem;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getTripViewId", "setTripViewId", "(Ljava/lang/String;)V", "getFilter", "getInviteId", "Ljava/util/List;", "getSegments", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUITripOverviewItem {
    private final String filter;
    private final String inviteId;
    private final List<String> segments;

    @NotNull
    private String tripViewId;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {null, null, null, new C66213f(C66302x2.f265857a)};

    /* compiled from: SDUITripOverviewItem.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripOverviewItem$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripOverviewItem;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUITripOverviewItem> serializer() {
            return SDUITripOverviewItem$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUITripOverviewItem(int i14, String str, String str2, String str3, List list, C66281s2 c66281s2) {
        if (3 != (i14 & 3)) {
            C66206d2.m207664a(i14, 3, SDUITripOverviewItem$$serializer.INSTANCE.getDescriptor());
        }
        this.tripViewId = str;
        this.filter = str2;
        if ((i14 & 4) == 0) {
            this.inviteId = null;
        } else {
            this.inviteId = str3;
        }
        if ((i14 & 8) == 0) {
            this.segments = null;
        } else {
            this.segments = list;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SDUITripOverviewItem copy$default(SDUITripOverviewItem sDUITripOverviewItem, String str, String str2, String str3, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sDUITripOverviewItem.tripViewId;
        }
        if ((i14 & 2) != 0) {
            str2 = sDUITripOverviewItem.filter;
        }
        if ((i14 & 4) != 0) {
            str3 = sDUITripOverviewItem.inviteId;
        }
        if ((i14 & 8) != 0) {
            list = sDUITripOverviewItem.segments;
        }
        return sDUITripOverviewItem.copy(str, str2, str3, list);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUITripOverviewItem self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196984w(serialDesc, 0, self.tripViewId);
        C66302x2 c66302x2 = C66302x2.f265857a;
        output.mo196987z(serialDesc, 1, c66302x2, self.filter);
        if (output.mo196960F(serialDesc, 2) || self.inviteId != null) {
            output.mo196987z(serialDesc, 2, c66302x2, self.inviteId);
        }
        if (!output.mo196960F(serialDesc, 3) && self.segments == null) {
            return;
        }
        output.mo196987z(serialDesc, 3, interfaceC56343dArr[3], self.segments);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getTripViewId() {
        return this.tripViewId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getFilter() {
        return this.filter;
    }

    /* renamed from: component3, reason: from getter */
    public final String getInviteId() {
        return this.inviteId;
    }

    public final List<String> component4() {
        return this.segments;
    }

    @NotNull
    public final SDUITripOverviewItem copy(@NotNull String tripViewId, String filter, String inviteId, List<String> segments) {
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        return new SDUITripOverviewItem(tripViewId, filter, inviteId, segments);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUITripOverviewItem)) {
            return false;
        }
        SDUITripOverviewItem sDUITripOverviewItem = (SDUITripOverviewItem) other;
        return Intrinsics.m123810e(this.tripViewId, sDUITripOverviewItem.tripViewId) && Intrinsics.m123810e(this.filter, sDUITripOverviewItem.filter) && Intrinsics.m123810e(this.inviteId, sDUITripOverviewItem.inviteId) && Intrinsics.m123810e(this.segments, sDUITripOverviewItem.segments);
    }

    public final String getFilter() {
        return this.filter;
    }

    public final String getInviteId() {
        return this.inviteId;
    }

    public final List<String> getSegments() {
        return this.segments;
    }

    @NotNull
    public final String getTripViewId() {
        return this.tripViewId;
    }

    public int hashCode() {
        int iHashCode = this.tripViewId.hashCode() * 31;
        String str = this.filter;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.inviteId;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.segments;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    public final void setTripViewId(@NotNull String str) {
        Intrinsics.checkNotNullParameter(str, "<set-?>");
        this.tripViewId = str;
    }

    @NotNull
    public String toString() {
        return "SDUITripOverviewItem(tripViewId=" + this.tripViewId + ", filter=" + this.filter + ", inviteId=" + this.inviteId + ", segments=" + this.segments + ")";
    }

    public SDUITripOverviewItem(@NotNull String tripViewId, String str, String str2, List<String> list) {
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        this.tripViewId = tripViewId;
        this.filter = str;
        this.inviteId = str2;
        this.segments = list;
    }

    public /* synthetic */ SDUITripOverviewItem(String str, String str2, String str3, List list, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i14 & 4) != 0 ? null : str3, (i14 & 8) != 0 ? null : list);
    }
}
