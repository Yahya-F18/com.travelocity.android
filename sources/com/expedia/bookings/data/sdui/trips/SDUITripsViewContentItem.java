package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIIcon;
import com.expedia.bookings.data.sdui.SDUIIcon$$serializer;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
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
import rw3.C66281s2;
import rw3.C66302x2;

/* compiled from: SDUITripsViewContentItem.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u0000 02\u00020\u0001:\u000210B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\t\u0010\nBC\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010\u001f\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001eJ@\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\"\u0010\u001eJ\u0010\u0010#\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010)\u001a\u0004\b*\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010+\u001a\u0004\b,\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010-\u001a\u0004\b.\u0010\u001eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010-\u001a\u0004\b/\u0010\u001e¨\u00062"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewContentItem;", "", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "action", "Lcom/expedia/bookings/data/sdui/SDUIIcon;", IconElement.JSON_PROPERTY_ICON, "", "primary", "accessibilityData", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;Lcom/expedia/bookings/data/sdui/SDUIIcon;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILcom/expedia/bookings/data/sdui/trips/SDUITripsAction;Lcom/expedia/bookings/data/sdui/SDUIIcon;Ljava/lang/String;Ljava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewContentItem;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "component2", "()Lcom/expedia/bookings/data/sdui/SDUIIcon;", "component3", "()Ljava/lang/String;", "component4", "copy", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;Lcom/expedia/bookings/data/sdui/SDUIIcon;Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewContentItem;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "getAction", "Lcom/expedia/bookings/data/sdui/SDUIIcon;", "getIcon", "Ljava/lang/String;", "getPrimary", "getAccessibilityData", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUITripsViewContentItem {
    private final String accessibilityData;
    private final SDUITripsAction action;
    private final SDUIIcon icon;
    private final String primary;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {SDUITripsAction.INSTANCE.serializer(), null, null, null};

    /* compiled from: SDUITripsViewContentItem.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewContentItem$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsViewContentItem;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUITripsViewContentItem> serializer() {
            return SDUITripsViewContentItem$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUITripsViewContentItem(int i14, SDUITripsAction sDUITripsAction, SDUIIcon sDUIIcon, String str, String str2, C66281s2 c66281s2) {
        if (15 != (i14 & 15)) {
            C66206d2.m207664a(i14, 15, SDUITripsViewContentItem$$serializer.INSTANCE.getDescriptor());
        }
        this.action = sDUITripsAction;
        this.icon = sDUIIcon;
        this.primary = str;
        this.accessibilityData = str2;
    }

    public static /* synthetic */ SDUITripsViewContentItem copy$default(SDUITripsViewContentItem sDUITripsViewContentItem, SDUITripsAction sDUITripsAction, SDUIIcon sDUIIcon, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            sDUITripsAction = sDUITripsViewContentItem.action;
        }
        if ((i14 & 2) != 0) {
            sDUIIcon = sDUITripsViewContentItem.icon;
        }
        if ((i14 & 4) != 0) {
            str = sDUITripsViewContentItem.primary;
        }
        if ((i14 & 8) != 0) {
            str2 = sDUITripsViewContentItem.accessibilityData;
        }
        return sDUITripsViewContentItem.copy(sDUITripsAction, sDUIIcon, str, str2);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUITripsViewContentItem self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        output.mo196987z(serialDesc, 0, $childSerializers[0], self.action);
        output.mo196987z(serialDesc, 1, SDUIIcon$$serializer.INSTANCE, self.icon);
        C66302x2 c66302x2 = C66302x2.f265857a;
        output.mo196987z(serialDesc, 2, c66302x2, self.primary);
        output.mo196987z(serialDesc, 3, c66302x2, self.accessibilityData);
    }

    /* renamed from: component1, reason: from getter */
    public final SDUITripsAction getAction() {
        return this.action;
    }

    /* renamed from: component2, reason: from getter */
    public final SDUIIcon getIcon() {
        return this.icon;
    }

    /* renamed from: component3, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    /* renamed from: component4, reason: from getter */
    public final String getAccessibilityData() {
        return this.accessibilityData;
    }

    @NotNull
    public final SDUITripsViewContentItem copy(SDUITripsAction action, SDUIIcon icon, String primary, String accessibilityData) {
        return new SDUITripsViewContentItem(action, icon, primary, accessibilityData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUITripsViewContentItem)) {
            return false;
        }
        SDUITripsViewContentItem sDUITripsViewContentItem = (SDUITripsViewContentItem) other;
        return Intrinsics.m123810e(this.action, sDUITripsViewContentItem.action) && Intrinsics.m123810e(this.icon, sDUITripsViewContentItem.icon) && Intrinsics.m123810e(this.primary, sDUITripsViewContentItem.primary) && Intrinsics.m123810e(this.accessibilityData, sDUITripsViewContentItem.accessibilityData);
    }

    public final String getAccessibilityData() {
        return this.accessibilityData;
    }

    public final SDUITripsAction getAction() {
        return this.action;
    }

    public final SDUIIcon getIcon() {
        return this.icon;
    }

    public final String getPrimary() {
        return this.primary;
    }

    public int hashCode() {
        SDUITripsAction sDUITripsAction = this.action;
        int iHashCode = (sDUITripsAction == null ? 0 : sDUITripsAction.hashCode()) * 31;
        SDUIIcon sDUIIcon = this.icon;
        int iHashCode2 = (iHashCode + (sDUIIcon == null ? 0 : sDUIIcon.hashCode())) * 31;
        String str = this.primary;
        int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.accessibilityData;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SDUITripsViewContentItem(action=" + this.action + ", icon=" + this.icon + ", primary=" + this.primary + ", accessibilityData=" + this.accessibilityData + ")";
    }

    public SDUITripsViewContentItem(SDUITripsAction sDUITripsAction, SDUIIcon sDUIIcon, String str, String str2) {
        this.action = sDUITripsAction;
        this.icon = sDUIIcon;
        this.primary = str;
        this.accessibilityData = str2;
    }
}
