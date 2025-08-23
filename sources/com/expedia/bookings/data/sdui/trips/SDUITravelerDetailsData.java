package com.expedia.bookings.data.sdui.trips;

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
import rw3.C66234j0;
import rw3.C66281s2;
import rw3.C66296w0;

/* compiled from: SDUIFlightSearchCriteriaData.kt */
@Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u0000 (2\u00020\u0001:\u0002)(B\u0019\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007B/\b\u0010\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u0006\u0010\u000bJ'\u0010\u0014\u001a\u00020\u00112\u0006\u0010\f\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000fH\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J&\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u001a\u0010\"\u001a\u00020!2\b\u0010 \u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\"\u0010#R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010$\u001a\u0004\b%\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010&\u001a\u0004\b'\u0010\u0018¨\u0006*"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITravelerDetailsData;", "", "", "age", "Lcom/expedia/bookings/data/sdui/trips/SDUITravelerDetailsTypeEnum;", "type", "<init>", "(Ljava/lang/Integer;Lcom/expedia/bookings/data/sdui/trips/SDUITravelerDetailsTypeEnum;)V", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/Integer;Lcom/expedia/bookings/data/sdui/trips/SDUITravelerDetailsTypeEnum;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUITravelerDetailsData;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/Integer;", "component2", "()Lcom/expedia/bookings/data/sdui/trips/SDUITravelerDetailsTypeEnum;", "copy", "(Ljava/lang/Integer;Lcom/expedia/bookings/data/sdui/trips/SDUITravelerDetailsTypeEnum;)Lcom/expedia/bookings/data/sdui/trips/SDUITravelerDetailsData;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/Integer;", "getAge", "Lcom/expedia/bookings/data/sdui/trips/SDUITravelerDetailsTypeEnum;", "getType", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUITravelerDetailsData {
    private final Integer age;

    @NotNull
    private final SDUITravelerDetailsTypeEnum type;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {null, C66234j0.m207739b("com.expedia.bookings.data.sdui.trips.SDUITravelerDetailsTypeEnum", SDUITravelerDetailsTypeEnum.values())};

    /* compiled from: SDUIFlightSearchCriteriaData.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITravelerDetailsData$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITravelerDetailsData;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUITravelerDetailsData> serializer() {
            return SDUITravelerDetailsData$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUITravelerDetailsData(int i14, Integer num, SDUITravelerDetailsTypeEnum sDUITravelerDetailsTypeEnum, C66281s2 c66281s2) {
        if (3 != (i14 & 3)) {
            C66206d2.m207664a(i14, 3, SDUITravelerDetailsData$$serializer.INSTANCE.getDescriptor());
        }
        this.age = num;
        this.type = sDUITravelerDetailsTypeEnum;
    }

    public static /* synthetic */ SDUITravelerDetailsData copy$default(SDUITravelerDetailsData sDUITravelerDetailsData, Integer num, SDUITravelerDetailsTypeEnum sDUITravelerDetailsTypeEnum, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            num = sDUITravelerDetailsData.age;
        }
        if ((i14 & 2) != 0) {
            sDUITravelerDetailsTypeEnum = sDUITravelerDetailsData.type;
        }
        return sDUITravelerDetailsData.copy(num, sDUITravelerDetailsTypeEnum);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUITravelerDetailsData self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196987z(serialDesc, 0, C66296w0.f265848a, self.age);
        output.mo196976o(serialDesc, 1, interfaceC56343dArr[1], self.type);
    }

    /* renamed from: component1, reason: from getter */
    public final Integer getAge() {
        return this.age;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final SDUITravelerDetailsTypeEnum getType() {
        return this.type;
    }

    @NotNull
    public final SDUITravelerDetailsData copy(Integer age, @NotNull SDUITravelerDetailsTypeEnum type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return new SDUITravelerDetailsData(age, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUITravelerDetailsData)) {
            return false;
        }
        SDUITravelerDetailsData sDUITravelerDetailsData = (SDUITravelerDetailsData) other;
        return Intrinsics.m123810e(this.age, sDUITravelerDetailsData.age) && this.type == sDUITravelerDetailsData.type;
    }

    public final Integer getAge() {
        return this.age;
    }

    @NotNull
    public final SDUITravelerDetailsTypeEnum getType() {
        return this.type;
    }

    public int hashCode() {
        Integer num = this.age;
        return ((num == null ? 0 : num.hashCode()) * 31) + this.type.hashCode();
    }

    @NotNull
    public String toString() {
        return "SDUITravelerDetailsData(age=" + this.age + ", type=" + this.type + ")";
    }

    public SDUITravelerDetailsData(Integer num, @NotNull SDUITravelerDetailsTypeEnum type) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.age = num;
        this.type = type;
    }
}
