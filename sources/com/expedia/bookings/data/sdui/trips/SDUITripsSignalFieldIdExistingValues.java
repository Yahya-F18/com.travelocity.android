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

/* compiled from: SDUITripsEmitSignal.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0002+*B7\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bBK\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0016\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u0018J\u0018\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u0018JD\u0010\u001b\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0010\b\u0002\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b$\u0010%R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010&\u001a\u0004\b'\u0010\u0018R\u001f\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b(\u0010\u0018R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010&\u001a\u0004\b)\u0010\u0018¨\u0006,"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignalFieldIdExistingValues;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignalValue;", "", "", "ids", "prefixes", "values", "<init>", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/util/List;Ljava/util/List;Ljava/util/List;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignalFieldIdExistingValues;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/util/List;", "component2", "component3", "copy", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignalFieldIdExistingValues;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getIds", "getPrefixes", "getValues", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUITripsSignalFieldIdExistingValues extends SDUITripsSignalValue {

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @NotNull
    private final List<String> ids;
    private final List<String> prefixes;
    private final List<String> values;

    /* compiled from: SDUITripsEmitSignal.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignalFieldIdExistingValues$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSignalFieldIdExistingValues;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUITripsSignalFieldIdExistingValues> serializer() {
            return SDUITripsSignalFieldIdExistingValues$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        C66302x2 c66302x2 = C66302x2.f265857a;
        $childSerializers = new InterfaceC56343d[]{new C66213f(c66302x2), new C66213f(c66302x2), new C66213f(c66302x2)};
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ SDUITripsSignalFieldIdExistingValues(int i14, List list, List list2, List list3, C66281s2 c66281s2) {
        super(i14, c66281s2);
        if (3 != (i14 & 3)) {
            C66206d2.m207664a(i14, 3, SDUITripsSignalFieldIdExistingValues$$serializer.INSTANCE.getDescriptor());
        }
        this.ids = list;
        this.prefixes = list2;
        if ((i14 & 4) == 0) {
            this.values = null;
        } else {
            this.values = list3;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SDUITripsSignalFieldIdExistingValues copy$default(SDUITripsSignalFieldIdExistingValues sDUITripsSignalFieldIdExistingValues, List list, List list2, List list3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = sDUITripsSignalFieldIdExistingValues.ids;
        }
        if ((i14 & 2) != 0) {
            list2 = sDUITripsSignalFieldIdExistingValues.prefixes;
        }
        if ((i14 & 4) != 0) {
            list3 = sDUITripsSignalFieldIdExistingValues.values;
        }
        return sDUITripsSignalFieldIdExistingValues.copy(list, list2, list3);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUITripsSignalFieldIdExistingValues self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        SDUITripsSignalValue.write$Self(self, output, serialDesc);
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196976o(serialDesc, 0, interfaceC56343dArr[0], self.ids);
        output.mo196987z(serialDesc, 1, interfaceC56343dArr[1], self.prefixes);
        if (!output.mo196960F(serialDesc, 2) && self.values == null) {
            return;
        }
        output.mo196987z(serialDesc, 2, interfaceC56343dArr[2], self.values);
    }

    @NotNull
    public final List<String> component1() {
        return this.ids;
    }

    public final List<String> component2() {
        return this.prefixes;
    }

    public final List<String> component3() {
        return this.values;
    }

    @NotNull
    public final SDUITripsSignalFieldIdExistingValues copy(@NotNull List<String> ids, List<String> prefixes, List<String> values) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        return new SDUITripsSignalFieldIdExistingValues(ids, prefixes, values);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUITripsSignalFieldIdExistingValues)) {
            return false;
        }
        SDUITripsSignalFieldIdExistingValues sDUITripsSignalFieldIdExistingValues = (SDUITripsSignalFieldIdExistingValues) other;
        return Intrinsics.m123810e(this.ids, sDUITripsSignalFieldIdExistingValues.ids) && Intrinsics.m123810e(this.prefixes, sDUITripsSignalFieldIdExistingValues.prefixes) && Intrinsics.m123810e(this.values, sDUITripsSignalFieldIdExistingValues.values);
    }

    @NotNull
    public final List<String> getIds() {
        return this.ids;
    }

    public final List<String> getPrefixes() {
        return this.prefixes;
    }

    public final List<String> getValues() {
        return this.values;
    }

    public int hashCode() {
        int iHashCode = this.ids.hashCode() * 31;
        List<String> list = this.prefixes;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.values;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SDUITripsSignalFieldIdExistingValues(ids=" + this.ids + ", prefixes=" + this.prefixes + ", values=" + this.values + ")";
    }

    public /* synthetic */ SDUITripsSignalFieldIdExistingValues(List list, List list2, List list3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, list2, (i14 & 4) != 0 ? null : list3);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public SDUITripsSignalFieldIdExistingValues(@NotNull List<String> ids, List<String> list, List<String> list2) {
        super(null);
        Intrinsics.checkNotNullParameter(ids, "ids");
        this.ids = ids;
        this.prefixes = list;
        this.values = list2;
    }
}
