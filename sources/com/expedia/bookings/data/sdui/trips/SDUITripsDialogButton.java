package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIButtonType;
import com.expedia.bookings.data.sdui.SDUIIcon;
import com.expedia.bookings.data.sdui.SDUIIcon$$serializer;
import com.expedia.bookings.data.sdui.SDUIViewWidth;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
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
import rw3.C66302x2;

/* compiled from: SDUITripsDialogButton.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b&\b\u0087\b\u0018\u0000 >2\u00020\u0001:\u0002?>B=\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fBU\b\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u000e\u0010\u0014J'\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00162\u0006\u0010\u0019\u001a\u00020\u0018H\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b(\u0010)JR\u0010*\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\fHÆ\u0001¢\u0006\u0004\b*\u0010+J\u0010\u0010,\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b,\u0010%J\u0010\u0010-\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b-\u0010.J\u001a\u00100\u001a\u00020\u00042\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b0\u00101R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00102\u001a\u0004\b3\u0010\u001fR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00104\u001a\u0004\b5\u0010!R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00106\u001a\u0004\b7\u0010#R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u00108\u001a\u0004\b9\u0010%R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u0010:\u001a\u0004\b;\u0010'R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\r\u0010<\u001a\u0004\b=\u0010)¨\u0006@"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsDialogButton;", "", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsDialogButtonAction;", "action", "", "enabled", "Lcom/expedia/bookings/data/sdui/SDUIIcon;", IconElement.JSON_PROPERTY_ICON, "", "primary", "Lcom/expedia/bookings/data/sdui/SDUIViewWidth;", OTUXParamsKeys.OT_UX_WIDTH, "Lcom/expedia/bookings/data/sdui/SDUIButtonType;", "type", "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsDialogButtonAction;ZLcom/expedia/bookings/data/sdui/SDUIIcon;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUIViewWidth;Lcom/expedia/bookings/data/sdui/SDUIButtonType;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILcom/expedia/bookings/data/sdui/trips/SDUITripsDialogButtonAction;ZLcom/expedia/bookings/data/sdui/SDUIIcon;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUIViewWidth;Lcom/expedia/bookings/data/sdui/SDUIButtonType;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsDialogButton;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsDialogButtonAction;", "component2", "()Z", "component3", "()Lcom/expedia/bookings/data/sdui/SDUIIcon;", "component4", "()Ljava/lang/String;", "component5", "()Lcom/expedia/bookings/data/sdui/SDUIViewWidth;", "component6", "()Lcom/expedia/bookings/data/sdui/SDUIButtonType;", "copy", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsDialogButtonAction;ZLcom/expedia/bookings/data/sdui/SDUIIcon;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUIViewWidth;Lcom/expedia/bookings/data/sdui/SDUIButtonType;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsDialogButton;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsDialogButtonAction;", "getAction", "Z", "getEnabled", "Lcom/expedia/bookings/data/sdui/SDUIIcon;", "getIcon", "Ljava/lang/String;", "getPrimary", "Lcom/expedia/bookings/data/sdui/SDUIViewWidth;", "getWidth", "Lcom/expedia/bookings/data/sdui/SDUIButtonType;", "getType", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUITripsDialogButton {
    private final SDUITripsDialogButtonAction action;
    private final boolean enabled;
    private final SDUIIcon icon;
    private final String primary;

    @NotNull
    private final SDUIButtonType type;

    @NotNull
    private final SDUIViewWidth width;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {SDUITripsDialogButtonAction.INSTANCE.serializer(), null, null, null, C66234j0.m207739b("com.expedia.bookings.data.sdui.SDUIViewWidth", SDUIViewWidth.values()), C66234j0.m207739b("com.expedia.bookings.data.sdui.SDUIButtonType", SDUIButtonType.values())};

    /* compiled from: SDUITripsDialogButton.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsDialogButton$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsDialogButton;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUITripsDialogButton> serializer() {
            return SDUITripsDialogButton$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUITripsDialogButton(int i14, SDUITripsDialogButtonAction sDUITripsDialogButtonAction, boolean z14, SDUIIcon sDUIIcon, String str, SDUIViewWidth sDUIViewWidth, SDUIButtonType sDUIButtonType, C66281s2 c66281s2) {
        if (63 != (i14 & 63)) {
            C66206d2.m207664a(i14, 63, SDUITripsDialogButton$$serializer.INSTANCE.getDescriptor());
        }
        this.action = sDUITripsDialogButtonAction;
        this.enabled = z14;
        this.icon = sDUIIcon;
        this.primary = str;
        this.width = sDUIViewWidth;
        this.type = sDUIButtonType;
    }

    public static /* synthetic */ SDUITripsDialogButton copy$default(SDUITripsDialogButton sDUITripsDialogButton, SDUITripsDialogButtonAction sDUITripsDialogButtonAction, boolean z14, SDUIIcon sDUIIcon, String str, SDUIViewWidth sDUIViewWidth, SDUIButtonType sDUIButtonType, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            sDUITripsDialogButtonAction = sDUITripsDialogButton.action;
        }
        if ((i14 & 2) != 0) {
            z14 = sDUITripsDialogButton.enabled;
        }
        if ((i14 & 4) != 0) {
            sDUIIcon = sDUITripsDialogButton.icon;
        }
        if ((i14 & 8) != 0) {
            str = sDUITripsDialogButton.primary;
        }
        if ((i14 & 16) != 0) {
            sDUIViewWidth = sDUITripsDialogButton.width;
        }
        if ((i14 & 32) != 0) {
            sDUIButtonType = sDUITripsDialogButton.type;
        }
        SDUIViewWidth sDUIViewWidth2 = sDUIViewWidth;
        SDUIButtonType sDUIButtonType2 = sDUIButtonType;
        return sDUITripsDialogButton.copy(sDUITripsDialogButtonAction, z14, sDUIIcon, str, sDUIViewWidth2, sDUIButtonType2);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUITripsDialogButton self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196987z(serialDesc, 0, interfaceC56343dArr[0], self.action);
        output.mo196970i(serialDesc, 1, self.enabled);
        output.mo196987z(serialDesc, 2, SDUIIcon$$serializer.INSTANCE, self.icon);
        output.mo196987z(serialDesc, 3, C66302x2.f265857a, self.primary);
        output.mo196976o(serialDesc, 4, interfaceC56343dArr[4], self.width);
        output.mo196976o(serialDesc, 5, interfaceC56343dArr[5], self.type);
    }

    /* renamed from: component1, reason: from getter */
    public final SDUITripsDialogButtonAction getAction() {
        return this.action;
    }

    /* renamed from: component2, reason: from getter */
    public final boolean getEnabled() {
        return this.enabled;
    }

    /* renamed from: component3, reason: from getter */
    public final SDUIIcon getIcon() {
        return this.icon;
    }

    /* renamed from: component4, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final SDUIViewWidth getWidth() {
        return this.width;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final SDUIButtonType getType() {
        return this.type;
    }

    @NotNull
    public final SDUITripsDialogButton copy(SDUITripsDialogButtonAction action, boolean enabled, SDUIIcon icon, String primary, @NotNull SDUIViewWidth width, @NotNull SDUIButtonType type) {
        Intrinsics.checkNotNullParameter(width, "width");
        Intrinsics.checkNotNullParameter(type, "type");
        return new SDUITripsDialogButton(action, enabled, icon, primary, width, type);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUITripsDialogButton)) {
            return false;
        }
        SDUITripsDialogButton sDUITripsDialogButton = (SDUITripsDialogButton) other;
        return Intrinsics.m123810e(this.action, sDUITripsDialogButton.action) && this.enabled == sDUITripsDialogButton.enabled && Intrinsics.m123810e(this.icon, sDUITripsDialogButton.icon) && Intrinsics.m123810e(this.primary, sDUITripsDialogButton.primary) && this.width == sDUITripsDialogButton.width && this.type == sDUITripsDialogButton.type;
    }

    public final SDUITripsDialogButtonAction getAction() {
        return this.action;
    }

    public final boolean getEnabled() {
        return this.enabled;
    }

    public final SDUIIcon getIcon() {
        return this.icon;
    }

    public final String getPrimary() {
        return this.primary;
    }

    @NotNull
    public final SDUIButtonType getType() {
        return this.type;
    }

    @NotNull
    public final SDUIViewWidth getWidth() {
        return this.width;
    }

    public int hashCode() {
        SDUITripsDialogButtonAction sDUITripsDialogButtonAction = this.action;
        int iHashCode = (((sDUITripsDialogButtonAction == null ? 0 : sDUITripsDialogButtonAction.hashCode()) * 31) + Boolean.hashCode(this.enabled)) * 31;
        SDUIIcon sDUIIcon = this.icon;
        int iHashCode2 = (iHashCode + (sDUIIcon == null ? 0 : sDUIIcon.hashCode())) * 31;
        String str = this.primary;
        return ((((iHashCode2 + (str != null ? str.hashCode() : 0)) * 31) + this.width.hashCode()) * 31) + this.type.hashCode();
    }

    @NotNull
    public String toString() {
        return "SDUITripsDialogButton(action=" + this.action + ", enabled=" + this.enabled + ", icon=" + this.icon + ", primary=" + this.primary + ", width=" + this.width + ", type=" + this.type + ")";
    }

    public SDUITripsDialogButton(SDUITripsDialogButtonAction sDUITripsDialogButtonAction, boolean z14, SDUIIcon sDUIIcon, String str, @NotNull SDUIViewWidth width, @NotNull SDUIButtonType type) {
        Intrinsics.checkNotNullParameter(width, "width");
        Intrinsics.checkNotNullParameter(type, "type");
        this.action = sDUITripsDialogButtonAction;
        this.enabled = z14;
        this.icon = sDUIIcon;
        this.primary = str;
        this.width = width;
        this.type = type;
    }
}
