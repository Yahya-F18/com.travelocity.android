package com.expedia.bookings.data.sdui.trips;

import com.salesforce.marketingcloud.storage.p158db.C20314k;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.zl2;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66206d2;
import rw3.C66234j0;
import rw3.C66281s2;

/* compiled from: SDUITripPlan.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 -2\u00020\u0001:\u0002.-B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tB9\b\u0010\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\b\u0010\u000eJ'\u0010\u0017\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0018\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ2\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b \u0010\u0019J\u0010\u0010!\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b!\u0010\"J\u001a\u0010%\u001a\u00020$2\b\u0010#\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b%\u0010&R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010'\u001a\u0004\b(\u0010\u0019R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010)\u001a\u0004\b*\u0010\u001bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010+\u001a\u0004\b,\u0010\u001d¨\u0006/"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripPlan;", "", "", "itemId", "Lmd0/zl2;", "pageLocation", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemAttributes;", C20314k.a.f69536h, "<init>", "(Ljava/lang/String;Lmd0/zl2;Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemAttributes;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Lmd0/zl2;Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemAttributes;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripPlan;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Lmd0/zl2;", "component3", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemAttributes;", "copy", "(Ljava/lang/String;Lmd0/zl2;Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemAttributes;)Lcom/expedia/bookings/data/sdui/trips/SDUITripPlan;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getItemId", "Lmd0/zl2;", "getPageLocation", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemAttributes;", "getAttributes", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUITripPlan {
    private final SDUITripsSaveItemAttributes attributes;

    @NotNull
    private final String itemId;
    private final zl2 pageLocation;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {null, C66234j0.m207739b("com.bex.graphqlmodels.type.PageLocation", zl2.values()), SDUITripsSaveItemAttributes.INSTANCE.serializer()};

    /* compiled from: SDUITripPlan.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripPlan$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripPlan;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUITripPlan> serializer() {
            return SDUITripPlan$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUITripPlan(int i14, String str, zl2 zl2Var, SDUITripsSaveItemAttributes sDUITripsSaveItemAttributes, C66281s2 c66281s2) {
        if (7 != (i14 & 7)) {
            C66206d2.m207664a(i14, 7, SDUITripPlan$$serializer.INSTANCE.getDescriptor());
        }
        this.itemId = str;
        this.pageLocation = zl2Var;
        this.attributes = sDUITripsSaveItemAttributes;
    }

    public static /* synthetic */ SDUITripPlan copy$default(SDUITripPlan sDUITripPlan, String str, zl2 zl2Var, SDUITripsSaveItemAttributes sDUITripsSaveItemAttributes, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sDUITripPlan.itemId;
        }
        if ((i14 & 2) != 0) {
            zl2Var = sDUITripPlan.pageLocation;
        }
        if ((i14 & 4) != 0) {
            sDUITripsSaveItemAttributes = sDUITripPlan.attributes;
        }
        return sDUITripPlan.copy(str, zl2Var, sDUITripsSaveItemAttributes);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUITripPlan self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196984w(serialDesc, 0, self.itemId);
        output.mo196987z(serialDesc, 1, interfaceC56343dArr[1], self.pageLocation);
        output.mo196987z(serialDesc, 2, interfaceC56343dArr[2], self.attributes);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    /* renamed from: component2, reason: from getter */
    public final zl2 getPageLocation() {
        return this.pageLocation;
    }

    /* renamed from: component3, reason: from getter */
    public final SDUITripsSaveItemAttributes getAttributes() {
        return this.attributes;
    }

    @NotNull
    public final SDUITripPlan copy(@NotNull String itemId, zl2 pageLocation, SDUITripsSaveItemAttributes attributes) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        return new SDUITripPlan(itemId, pageLocation, attributes);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUITripPlan)) {
            return false;
        }
        SDUITripPlan sDUITripPlan = (SDUITripPlan) other;
        return Intrinsics.m123810e(this.itemId, sDUITripPlan.itemId) && this.pageLocation == sDUITripPlan.pageLocation && Intrinsics.m123810e(this.attributes, sDUITripPlan.attributes);
    }

    public final SDUITripsSaveItemAttributes getAttributes() {
        return this.attributes;
    }

    @NotNull
    public final String getItemId() {
        return this.itemId;
    }

    public final zl2 getPageLocation() {
        return this.pageLocation;
    }

    public int hashCode() {
        int iHashCode = this.itemId.hashCode() * 31;
        zl2 zl2Var = this.pageLocation;
        int iHashCode2 = (iHashCode + (zl2Var == null ? 0 : zl2Var.hashCode())) * 31;
        SDUITripsSaveItemAttributes sDUITripsSaveItemAttributes = this.attributes;
        return iHashCode2 + (sDUITripsSaveItemAttributes != null ? sDUITripsSaveItemAttributes.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SDUITripPlan(itemId=" + this.itemId + ", pageLocation=" + this.pageLocation + ", attributes=" + this.attributes + ")";
    }

    public SDUITripPlan(@NotNull String itemId, zl2 zl2Var, SDUITripsSaveItemAttributes sDUITripsSaveItemAttributes) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        this.itemId = itemId;
        this.pageLocation = zl2Var;
        this.attributes = sDUITripsSaveItemAttributes;
    }
}
