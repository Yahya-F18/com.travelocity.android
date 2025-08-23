package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIButtonType;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexItemElement;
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
import rw3.C66199c0;
import rw3.C66206d2;
import rw3.C66234j0;
import rw3.C66281s2;

/* compiled from: SDUIButton.kt */
@Metadata(m122959d1 = {"\u0000X\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u0000 12\u00020\u00012\u00020\u0002:\u000221B#\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nB9\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0003HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ0\u0010\u001f\u001a\u00020\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u0010+\u001a\u0004\b,\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010-\u001a\u0004\b.\u0010\u001cR\u001c\u0010\b\u001a\u0004\u0018\u00010\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\b\u0010/\u001a\u0004\b0\u0010\u001e¨\u00063"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUIButton;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsComposableElement;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsFlexContainerItem;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsButton;", "button", "Lcom/expedia/bookings/data/sdui/SDUIButtonType;", "buttonType", "", LayoutFlexItemElement.JSON_PROPERTY_GROW, "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsButton;Lcom/expedia/bookings/data/sdui/SDUIButtonType;Ljava/lang/Double;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILcom/expedia/bookings/data/sdui/trips/SDUITripsButton;Lcom/expedia/bookings/data/sdui/SDUIButtonType;Ljava/lang/Double;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUIButton;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsButton;", "component2", "()Lcom/expedia/bookings/data/sdui/SDUIButtonType;", "component3", "()Ljava/lang/Double;", "copy", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsButton;Lcom/expedia/bookings/data/sdui/SDUIButtonType;Ljava/lang/Double;)Lcom/expedia/bookings/data/sdui/trips/SDUIButton;", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsButton;", "getButton", "Lcom/expedia/bookings/data/sdui/SDUIButtonType;", "getButtonType", "Ljava/lang/Double;", "getGrow", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUIButton implements SDUITripsComposableElement, SDUITripsFlexContainerItem {

    @NotNull
    private final SDUITripsButton button;

    @NotNull
    private final SDUIButtonType buttonType;
    private final Double grow;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {null, C66234j0.m207739b("com.expedia.bookings.data.sdui.SDUIButtonType", SDUIButtonType.values()), null};

    /* compiled from: SDUIButton.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUIButton$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUIButton;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUIButton> serializer() {
            return SDUIButton$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUIButton(int i14, SDUITripsButton sDUITripsButton, SDUIButtonType sDUIButtonType, Double d14, C66281s2 c66281s2) {
        if (3 != (i14 & 3)) {
            C66206d2.m207664a(i14, 3, SDUIButton$$serializer.INSTANCE.getDescriptor());
        }
        this.button = sDUITripsButton;
        this.buttonType = sDUIButtonType;
        if ((i14 & 4) == 0) {
            this.grow = null;
        } else {
            this.grow = d14;
        }
    }

    public static /* synthetic */ SDUIButton copy$default(SDUIButton sDUIButton, SDUITripsButton sDUITripsButton, SDUIButtonType sDUIButtonType, Double d14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            sDUITripsButton = sDUIButton.button;
        }
        if ((i14 & 2) != 0) {
            sDUIButtonType = sDUIButton.buttonType;
        }
        if ((i14 & 4) != 0) {
            d14 = sDUIButton.grow;
        }
        return sDUIButton.copy(sDUITripsButton, sDUIButtonType, d14);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUIButton self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196976o(serialDesc, 0, SDUITripsButton$$serializer.INSTANCE, self.button);
        output.mo196976o(serialDesc, 1, interfaceC56343dArr[1], self.buttonType);
        if (!output.mo196960F(serialDesc, 2) && self.getGrow() == null) {
            return;
        }
        output.mo196987z(serialDesc, 2, C66199c0.f265698a, self.getGrow());
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final SDUITripsButton getButton() {
        return this.button;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final SDUIButtonType getButtonType() {
        return this.buttonType;
    }

    /* renamed from: component3, reason: from getter */
    public final Double getGrow() {
        return this.grow;
    }

    @NotNull
    public final SDUIButton copy(@NotNull SDUITripsButton button, @NotNull SDUIButtonType buttonType, Double grow) {
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        return new SDUIButton(button, buttonType, grow);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUIButton)) {
            return false;
        }
        SDUIButton sDUIButton = (SDUIButton) other;
        return Intrinsics.m123810e(this.button, sDUIButton.button) && this.buttonType == sDUIButton.buttonType && Intrinsics.m123810e(this.grow, sDUIButton.grow);
    }

    @NotNull
    public final SDUITripsButton getButton() {
        return this.button;
    }

    @NotNull
    public final SDUIButtonType getButtonType() {
        return this.buttonType;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsFlexContainerItem
    public Double getGrow() {
        return this.grow;
    }

    public int hashCode() {
        int iHashCode = ((this.button.hashCode() * 31) + this.buttonType.hashCode()) * 31;
        Double d14 = this.grow;
        return iHashCode + (d14 == null ? 0 : d14.hashCode());
    }

    @NotNull
    public String toString() {
        return "SDUIButton(button=" + this.button + ", buttonType=" + this.buttonType + ", grow=" + this.grow + ")";
    }

    public SDUIButton(@NotNull SDUITripsButton button, @NotNull SDUIButtonType buttonType, Double d14) {
        Intrinsics.checkNotNullParameter(button, "button");
        Intrinsics.checkNotNullParameter(buttonType, "buttonType");
        this.button = button;
        this.buttonType = buttonType;
        this.grow = d14;
    }

    public /* synthetic */ SDUIButton(SDUITripsButton sDUITripsButton, SDUIButtonType sDUIButtonType, Double d14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(sDUITripsButton, sDUIButtonType, (i14 & 4) != 0 ? null : d14);
    }
}
