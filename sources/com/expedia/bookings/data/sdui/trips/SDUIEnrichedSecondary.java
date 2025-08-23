package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.utils.Constants;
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

/* compiled from: SDUIEnrichedSecondary.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0002)(B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bB5\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0018\u0010\u0019\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ.\u0010\u001b\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001d\u0010\u0018J\u0010\u0010\u001e\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0018R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010&\u001a\u0004\b'\u0010\u001a¨\u0006*"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUIEnrichedSecondary;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "", "Lcom/expedia/bookings/data/sdui/trips/SDUISlimCardSubText;", "tripsText", "<init>", "(Ljava/lang/String;Ljava/util/List;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/util/List;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUIEnrichedSecondary;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Ljava/util/List;", "copy", "(Ljava/lang/String;Ljava/util/List;)Lcom/expedia/bookings/data/sdui/trips/SDUIEnrichedSecondary;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAccessibility", "Ljava/util/List;", "getTripsText", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUIEnrichedSecondary {
    private final String accessibility;
    private final List<SDUISlimCardSubText> tripsText;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {null, new C66213f(SDUISlimCardSubText$$serializer.INSTANCE)};

    /* compiled from: SDUIEnrichedSecondary.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUIEnrichedSecondary$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUIEnrichedSecondary;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUIEnrichedSecondary> serializer() {
            return SDUIEnrichedSecondary$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUIEnrichedSecondary(int i14, String str, List list, C66281s2 c66281s2) {
        if (3 != (i14 & 3)) {
            C66206d2.m207664a(i14, 3, SDUIEnrichedSecondary$$serializer.INSTANCE.getDescriptor());
        }
        this.accessibility = str;
        this.tripsText = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SDUIEnrichedSecondary copy$default(SDUIEnrichedSecondary sDUIEnrichedSecondary, String str, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sDUIEnrichedSecondary.accessibility;
        }
        if ((i14 & 2) != 0) {
            list = sDUIEnrichedSecondary.tripsText;
        }
        return sDUIEnrichedSecondary.copy(str, list);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUIEnrichedSecondary self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196987z(serialDesc, 0, C66302x2.f265857a, self.accessibility);
        output.mo196987z(serialDesc, 1, interfaceC56343dArr[1], self.tripsText);
    }

    /* renamed from: component1, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    public final List<SDUISlimCardSubText> component2() {
        return this.tripsText;
    }

    @NotNull
    public final SDUIEnrichedSecondary copy(String accessibility, List<SDUISlimCardSubText> tripsText) {
        return new SDUIEnrichedSecondary(accessibility, tripsText);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUIEnrichedSecondary)) {
            return false;
        }
        SDUIEnrichedSecondary sDUIEnrichedSecondary = (SDUIEnrichedSecondary) other;
        return Intrinsics.m123810e(this.accessibility, sDUIEnrichedSecondary.accessibility) && Intrinsics.m123810e(this.tripsText, sDUIEnrichedSecondary.tripsText);
    }

    public final String getAccessibility() {
        return this.accessibility;
    }

    public final List<SDUISlimCardSubText> getTripsText() {
        return this.tripsText;
    }

    public int hashCode() {
        String str = this.accessibility;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        List<SDUISlimCardSubText> list = this.tripsText;
        return iHashCode + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SDUIEnrichedSecondary(accessibility=" + this.accessibility + ", tripsText=" + this.tripsText + ")";
    }

    public SDUIEnrichedSecondary(String str, List<SDUISlimCardSubText> list) {
        this.accessibility = str;
        this.tripsText = list;
    }
}
