package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIPageLocation;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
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

/* compiled from: SDUITripsSaveItem.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b(\b\u0087\b\u0018\u0000 A2\u00020\u0001:\u0002BABE\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\n\u001a\u00020\b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\u000f\u0010\u0010B_\b\u0010\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\n\u001a\u0004\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u000f\u0010\u0015J'\u0010\u001e\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\bHÆ\u0003¢\u0006\u0004\b'\u0010&J\u0010\u0010(\u001a\u00020\u000bHÆ\u0003¢\u0006\u0004\b(\u0010)J\u0012\u0010*\u001a\u0004\u0018\u00010\rHÆ\u0003¢\u0006\u0004\b*\u0010+JZ\u0010,\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\rHÆ\u0001¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b.\u0010$J\u0010\u0010/\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b/\u00100J\u001a\u00102\u001a\u00020\u00042\b\u00101\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b2\u00103R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00104\u001a\u0004\b5\u0010 R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00106\u001a\u0004\b7\u0010\"R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00108\u001a\u0004\b9\u0010$R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u0010:\u001a\u0004\b;\u0010&R\u0017\u0010\n\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\n\u0010:\u001a\u0004\b<\u0010&R\u0017\u0010\f\u001a\u00020\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010=\u001a\u0004\b>\u0010)R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b\u000e\u0010?\u001a\u0004\b@\u0010+¨\u0006C"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItem;", "", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemAttributes;", C20314k.a.f69536h, "", "initialChecked", "", "itemId", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemProperties;", "remove", "save", "Lcom/expedia/bookings/data/sdui/SDUIPageLocation;", "source", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsCoachMark;", "coachMark", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemAttributes;ZLjava/lang/String;Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemProperties;Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemProperties;Lcom/expedia/bookings/data/sdui/SDUIPageLocation;Lcom/expedia/bookings/data/sdui/trips/SDUITripsCoachMark;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemAttributes;ZLjava/lang/String;Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemProperties;Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemProperties;Lcom/expedia/bookings/data/sdui/SDUIPageLocation;Lcom/expedia/bookings/data/sdui/trips/SDUITripsCoachMark;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItem;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemAttributes;", "component2", "()Z", "component3", "()Ljava/lang/String;", "component4", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemProperties;", "component5", "component6", "()Lcom/expedia/bookings/data/sdui/SDUIPageLocation;", "component7", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsCoachMark;", "copy", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemAttributes;ZLjava/lang/String;Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemProperties;Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemProperties;Lcom/expedia/bookings/data/sdui/SDUIPageLocation;Lcom/expedia/bookings/data/sdui/trips/SDUITripsCoachMark;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItem;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemAttributes;", "getAttributes", "Z", "getInitialChecked", "Ljava/lang/String;", "getItemId", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItemProperties;", "getRemove", "getSave", "Lcom/expedia/bookings/data/sdui/SDUIPageLocation;", "getSource", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsCoachMark;", "getCoachMark", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUITripsSaveItem {
    private final SDUITripsSaveItemAttributes attributes;
    private final SDUITripsCoachMark coachMark;
    private final boolean initialChecked;

    @NotNull
    private final String itemId;

    @NotNull
    private final SDUITripsSaveItemProperties remove;

    @NotNull
    private final SDUITripsSaveItemProperties save;

    @NotNull
    private final SDUIPageLocation source;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {SDUITripsSaveItemAttributes.INSTANCE.serializer(), null, null, null, null, C66234j0.m207739b("com.expedia.bookings.data.sdui.SDUIPageLocation", SDUIPageLocation.values()), null};

    /* compiled from: SDUITripsSaveItem.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItem$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsSaveItem;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUITripsSaveItem> serializer() {
            return SDUITripsSaveItem$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUITripsSaveItem(int i14, SDUITripsSaveItemAttributes sDUITripsSaveItemAttributes, boolean z14, String str, SDUITripsSaveItemProperties sDUITripsSaveItemProperties, SDUITripsSaveItemProperties sDUITripsSaveItemProperties2, SDUIPageLocation sDUIPageLocation, SDUITripsCoachMark sDUITripsCoachMark, C66281s2 c66281s2) {
        if (63 != (i14 & 63)) {
            C66206d2.m207664a(i14, 63, SDUITripsSaveItem$$serializer.INSTANCE.getDescriptor());
        }
        this.attributes = sDUITripsSaveItemAttributes;
        this.initialChecked = z14;
        this.itemId = str;
        this.remove = sDUITripsSaveItemProperties;
        this.save = sDUITripsSaveItemProperties2;
        this.source = sDUIPageLocation;
        if ((i14 & 64) == 0) {
            this.coachMark = null;
        } else {
            this.coachMark = sDUITripsCoachMark;
        }
    }

    public static /* synthetic */ SDUITripsSaveItem copy$default(SDUITripsSaveItem sDUITripsSaveItem, SDUITripsSaveItemAttributes sDUITripsSaveItemAttributes, boolean z14, String str, SDUITripsSaveItemProperties sDUITripsSaveItemProperties, SDUITripsSaveItemProperties sDUITripsSaveItemProperties2, SDUIPageLocation sDUIPageLocation, SDUITripsCoachMark sDUITripsCoachMark, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            sDUITripsSaveItemAttributes = sDUITripsSaveItem.attributes;
        }
        if ((i14 & 2) != 0) {
            z14 = sDUITripsSaveItem.initialChecked;
        }
        if ((i14 & 4) != 0) {
            str = sDUITripsSaveItem.itemId;
        }
        if ((i14 & 8) != 0) {
            sDUITripsSaveItemProperties = sDUITripsSaveItem.remove;
        }
        if ((i14 & 16) != 0) {
            sDUITripsSaveItemProperties2 = sDUITripsSaveItem.save;
        }
        if ((i14 & 32) != 0) {
            sDUIPageLocation = sDUITripsSaveItem.source;
        }
        if ((i14 & 64) != 0) {
            sDUITripsCoachMark = sDUITripsSaveItem.coachMark;
        }
        SDUIPageLocation sDUIPageLocation2 = sDUIPageLocation;
        SDUITripsCoachMark sDUITripsCoachMark2 = sDUITripsCoachMark;
        SDUITripsSaveItemProperties sDUITripsSaveItemProperties3 = sDUITripsSaveItemProperties2;
        String str2 = str;
        return sDUITripsSaveItem.copy(sDUITripsSaveItemAttributes, z14, str2, sDUITripsSaveItemProperties, sDUITripsSaveItemProperties3, sDUIPageLocation2, sDUITripsCoachMark2);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUITripsSaveItem self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196987z(serialDesc, 0, interfaceC56343dArr[0], self.attributes);
        output.mo196970i(serialDesc, 1, self.initialChecked);
        output.mo196984w(serialDesc, 2, self.itemId);
        SDUITripsSaveItemProperties$$serializer sDUITripsSaveItemProperties$$serializer = SDUITripsSaveItemProperties$$serializer.INSTANCE;
        output.mo196976o(serialDesc, 3, sDUITripsSaveItemProperties$$serializer, self.remove);
        output.mo196976o(serialDesc, 4, sDUITripsSaveItemProperties$$serializer, self.save);
        output.mo196976o(serialDesc, 5, interfaceC56343dArr[5], self.source);
        if (!output.mo196960F(serialDesc, 6) && self.coachMark == null) {
            return;
        }
        output.mo196987z(serialDesc, 6, SDUITripsCoachMark$$serializer.INSTANCE, self.coachMark);
    }

    /* renamed from: component1, reason: from getter */
    public final SDUITripsSaveItemAttributes getAttributes() {
        return this.attributes;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getInitialChecked() {
        return this.initialChecked;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getItemId() {
        return this.itemId;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final SDUITripsSaveItemProperties getRemove() {
        return this.remove;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final SDUITripsSaveItemProperties getSave() {
        return this.save;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final SDUIPageLocation getSource() {
        return this.source;
    }

    /* renamed from: component7, reason: from getter */
    public final SDUITripsCoachMark getCoachMark() {
        return this.coachMark;
    }

    @NotNull
    public final SDUITripsSaveItem copy(SDUITripsSaveItemAttributes attributes, boolean initialChecked, @NotNull String itemId, @NotNull SDUITripsSaveItemProperties remove, @NotNull SDUITripsSaveItemProperties save, @NotNull SDUIPageLocation source, SDUITripsCoachMark coachMark) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(remove, "remove");
        Intrinsics.checkNotNullParameter(save, "save");
        Intrinsics.checkNotNullParameter(source, "source");
        return new SDUITripsSaveItem(attributes, initialChecked, itemId, remove, save, source, coachMark);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUITripsSaveItem)) {
            return false;
        }
        SDUITripsSaveItem sDUITripsSaveItem = (SDUITripsSaveItem) other;
        return Intrinsics.m123810e(this.attributes, sDUITripsSaveItem.attributes) && this.initialChecked == sDUITripsSaveItem.initialChecked && Intrinsics.m123810e(this.itemId, sDUITripsSaveItem.itemId) && Intrinsics.m123810e(this.remove, sDUITripsSaveItem.remove) && Intrinsics.m123810e(this.save, sDUITripsSaveItem.save) && this.source == sDUITripsSaveItem.source && Intrinsics.m123810e(this.coachMark, sDUITripsSaveItem.coachMark);
    }

    public final SDUITripsSaveItemAttributes getAttributes() {
        return this.attributes;
    }

    public final SDUITripsCoachMark getCoachMark() {
        return this.coachMark;
    }

    public final boolean getInitialChecked() {
        return this.initialChecked;
    }

    @NotNull
    public final String getItemId() {
        return this.itemId;
    }

    @NotNull
    public final SDUITripsSaveItemProperties getRemove() {
        return this.remove;
    }

    @NotNull
    public final SDUITripsSaveItemProperties getSave() {
        return this.save;
    }

    @NotNull
    public final SDUIPageLocation getSource() {
        return this.source;
    }

    public int hashCode() {
        SDUITripsSaveItemAttributes sDUITripsSaveItemAttributes = this.attributes;
        int iHashCode = (((((((((((sDUITripsSaveItemAttributes == null ? 0 : sDUITripsSaveItemAttributes.hashCode()) * 31) + Boolean.hashCode(this.initialChecked)) * 31) + this.itemId.hashCode()) * 31) + this.remove.hashCode()) * 31) + this.save.hashCode()) * 31) + this.source.hashCode()) * 31;
        SDUITripsCoachMark sDUITripsCoachMark = this.coachMark;
        return iHashCode + (sDUITripsCoachMark != null ? sDUITripsCoachMark.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SDUITripsSaveItem(attributes=" + this.attributes + ", initialChecked=" + this.initialChecked + ", itemId=" + this.itemId + ", remove=" + this.remove + ", save=" + this.save + ", source=" + this.source + ", coachMark=" + this.coachMark + ")";
    }

    public SDUITripsSaveItem(SDUITripsSaveItemAttributes sDUITripsSaveItemAttributes, boolean z14, @NotNull String itemId, @NotNull SDUITripsSaveItemProperties remove, @NotNull SDUITripsSaveItemProperties save, @NotNull SDUIPageLocation source, SDUITripsCoachMark sDUITripsCoachMark) {
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        Intrinsics.checkNotNullParameter(remove, "remove");
        Intrinsics.checkNotNullParameter(save, "save");
        Intrinsics.checkNotNullParameter(source, "source");
        this.attributes = sDUITripsSaveItemAttributes;
        this.initialChecked = z14;
        this.itemId = itemId;
        this.remove = remove;
        this.save = save;
        this.source = source;
        this.coachMark = sDUITripsCoachMark;
    }

    public /* synthetic */ SDUITripsSaveItem(SDUITripsSaveItemAttributes sDUITripsSaveItemAttributes, boolean z14, String str, SDUITripsSaveItemProperties sDUITripsSaveItemProperties, SDUITripsSaveItemProperties sDUITripsSaveItemProperties2, SDUIPageLocation sDUIPageLocation, SDUITripsCoachMark sDUITripsCoachMark, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(sDUITripsSaveItemAttributes, z14, str, sDUITripsSaveItemProperties, sDUITripsSaveItemProperties2, sDUIPageLocation, (i14 & 64) != 0 ? null : sDUITripsCoachMark);
    }
}
