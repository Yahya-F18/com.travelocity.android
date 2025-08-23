package com.expedia.bookings.data.sdui;

import com.expedia.bookings.data.sdui.trips.SDUITripsAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.yd1;
import nw3.InterfaceC56343d;
import nw3.InterfaceC56355p;
import org.jetbrains.annotations.NotNull;
import pw3.InterfaceC61517f;
import qw3.InterfaceC63334d;
import rw3.C66206d2;
import rw3.C66234j0;
import rw3.C66281s2;

/* compiled from: SDUIFloatingActionButton.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u0000 32\u00020\u0001:\u000243B)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\n\u0010\u000bBC\b\u0010\u0012\u0006\u0010\r\u001a\u00020\f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u0010J'\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0006HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\bHÆ\u0003¢\u0006\u0004\b \u0010!J:\u0010\"\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\bHÆ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b$\u0010\u001fJ\u0010\u0010%\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010+\u001a\u0004\b,\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010-\u001a\u0004\b.\u0010\u001dR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u0010/\u001a\u0004\b0\u0010\u001fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\t\u00101\u001a\u0004\b2\u0010!¨\u00065"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIFloatingActionButton;", "", "Lcom/expedia/bookings/data/sdui/SDUIIcon;", IconElement.JSON_PROPERTY_ICON, "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "action", "", "primary", "Lmd0/yd1;", "floatingButtonType", "<init>", "(Lcom/expedia/bookings/data/sdui/SDUIIcon;Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;Ljava/lang/String;Lmd0/yd1;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILcom/expedia/bookings/data/sdui/SDUIIcon;Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;Ljava/lang/String;Lmd0/yd1;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/SDUIFloatingActionButton;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Lcom/expedia/bookings/data/sdui/SDUIIcon;", "component2", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "component3", "()Ljava/lang/String;", "component4", "()Lmd0/yd1;", "copy", "(Lcom/expedia/bookings/data/sdui/SDUIIcon;Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;Ljava/lang/String;Lmd0/yd1;)Lcom/expedia/bookings/data/sdui/SDUIFloatingActionButton;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/data/sdui/SDUIIcon;", "getIcon", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "getAction", "Ljava/lang/String;", "getPrimary", "Lmd0/yd1;", "getFloatingButtonType", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUIFloatingActionButton {

    @NotNull
    private final SDUITripsAction action;

    @NotNull
    private final yd1 floatingButtonType;
    private final SDUIIcon icon;

    @NotNull
    private final String primary;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {null, SDUITripsAction.INSTANCE.serializer(), null, C66234j0.m207739b("com.bex.graphqlmodels.type.FloatingButtonType", yd1.values())};

    /* compiled from: SDUIFloatingActionButton.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIFloatingActionButton$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/SDUIFloatingActionButton;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUIFloatingActionButton> serializer() {
            return SDUIFloatingActionButton$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUIFloatingActionButton(int i14, SDUIIcon sDUIIcon, SDUITripsAction sDUITripsAction, String str, yd1 yd1Var, C66281s2 c66281s2) {
        if (15 != (i14 & 15)) {
            C66206d2.m207664a(i14, 15, SDUIFloatingActionButton$$serializer.INSTANCE.getDescriptor());
        }
        this.icon = sDUIIcon;
        this.action = sDUITripsAction;
        this.primary = str;
        this.floatingButtonType = yd1Var;
    }

    public static /* synthetic */ SDUIFloatingActionButton copy$default(SDUIFloatingActionButton sDUIFloatingActionButton, SDUIIcon sDUIIcon, SDUITripsAction sDUITripsAction, String str, yd1 yd1Var, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            sDUIIcon = sDUIFloatingActionButton.icon;
        }
        if ((i14 & 2) != 0) {
            sDUITripsAction = sDUIFloatingActionButton.action;
        }
        if ((i14 & 4) != 0) {
            str = sDUIFloatingActionButton.primary;
        }
        if ((i14 & 8) != 0) {
            yd1Var = sDUIFloatingActionButton.floatingButtonType;
        }
        return sDUIFloatingActionButton.copy(sDUIIcon, sDUITripsAction, str, yd1Var);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUIFloatingActionButton self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196987z(serialDesc, 0, SDUIIcon$$serializer.INSTANCE, self.icon);
        output.mo196976o(serialDesc, 1, interfaceC56343dArr[1], self.action);
        output.mo196984w(serialDesc, 2, self.primary);
        output.mo196976o(serialDesc, 3, interfaceC56343dArr[3], self.floatingButtonType);
    }

    /* renamed from: component1, reason: from getter */
    public final SDUIIcon getIcon() {
        return this.icon;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final SDUITripsAction getAction() {
        return this.action;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final yd1 getFloatingButtonType() {
        return this.floatingButtonType;
    }

    @NotNull
    public final SDUIFloatingActionButton copy(SDUIIcon icon, @NotNull SDUITripsAction action, @NotNull String primary, @NotNull yd1 floatingButtonType) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(floatingButtonType, "floatingButtonType");
        return new SDUIFloatingActionButton(icon, action, primary, floatingButtonType);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUIFloatingActionButton)) {
            return false;
        }
        SDUIFloatingActionButton sDUIFloatingActionButton = (SDUIFloatingActionButton) other;
        return Intrinsics.m123810e(this.icon, sDUIFloatingActionButton.icon) && Intrinsics.m123810e(this.action, sDUIFloatingActionButton.action) && Intrinsics.m123810e(this.primary, sDUIFloatingActionButton.primary) && this.floatingButtonType == sDUIFloatingActionButton.floatingButtonType;
    }

    @NotNull
    public final SDUITripsAction getAction() {
        return this.action;
    }

    @NotNull
    public final yd1 getFloatingButtonType() {
        return this.floatingButtonType;
    }

    public final SDUIIcon getIcon() {
        return this.icon;
    }

    @NotNull
    public final String getPrimary() {
        return this.primary;
    }

    public int hashCode() {
        SDUIIcon sDUIIcon = this.icon;
        return ((((((sDUIIcon == null ? 0 : sDUIIcon.hashCode()) * 31) + this.action.hashCode()) * 31) + this.primary.hashCode()) * 31) + this.floatingButtonType.hashCode();
    }

    @NotNull
    public String toString() {
        return "SDUIFloatingActionButton(icon=" + this.icon + ", action=" + this.action + ", primary=" + this.primary + ", floatingButtonType=" + this.floatingButtonType + ")";
    }

    public SDUIFloatingActionButton(SDUIIcon sDUIIcon, @NotNull SDUITripsAction action, @NotNull String primary, @NotNull yd1 floatingButtonType) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(primary, "primary");
        Intrinsics.checkNotNullParameter(floatingButtonType, "floatingButtonType");
        this.icon = sDUIIcon;
        this.action = action;
        this.primary = primary;
        this.floatingButtonType = floatingButtonType;
    }
}
