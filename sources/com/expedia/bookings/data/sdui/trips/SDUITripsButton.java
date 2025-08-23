package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIIcon;
import com.expedia.bookings.data.sdui.SDUIIcon$$serializer;
import com.expedia.bookings.data.sdui.SDUIViewWidth;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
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

/* compiled from: SDUITripsButton.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b$\b\u0087\b\u0018\u0000 ;2\u00020\u0001:\u0002<;BA\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\r\u0010\u000eBU\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\f\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\r\u0010\u0013J'\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001f\u0010 J\u0012\u0010!\u001a\u0004\u0018\u00010\u0006HÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0012\u0010#\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\nHÆ\u0003¢\u0006\u0004\b%\u0010&J\u0012\u0010'\u001a\u0004\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b'\u0010$JT\u0010(\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\bHÆ\u0001¢\u0006\u0004\b(\u0010)J\u0010\u0010*\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b*\u0010$J\u0010\u0010+\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b+\u0010,J\u001a\u0010.\u001a\u00020\u00042\b\u0010-\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b.\u0010/R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00100\u001a\u0004\b1\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u00102\u001a\u0004\b3\u0010 R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0007\u00104\u001a\u0004\b5\u0010\"R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\t\u00106\u001a\u0004\b7\u0010$R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b\u000b\u00108\u001a\u0004\b9\u0010&R\u0019\u0010\f\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\f\u00106\u001a\u0004\b:\u0010$¨\u0006="}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsButton;", "", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "action", "", "enabled", "Lcom/expedia/bookings/data/sdui/SDUIIcon;", IconElement.JSON_PROPERTY_ICON, "", "primary", "Lcom/expedia/bookings/data/sdui/SDUIViewWidth;", OTUXParamsKeys.OT_UX_WIDTH, ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "<init>", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;ZLcom/expedia/bookings/data/sdui/SDUIIcon;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUIViewWidth;Ljava/lang/String;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILcom/expedia/bookings/data/sdui/trips/SDUITripsAction;ZLcom/expedia/bookings/data/sdui/SDUIIcon;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUIViewWidth;Ljava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsButton;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "component2", "()Z", "component3", "()Lcom/expedia/bookings/data/sdui/SDUIIcon;", "component4", "()Ljava/lang/String;", "component5", "()Lcom/expedia/bookings/data/sdui/SDUIViewWidth;", "component6", "copy", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;ZLcom/expedia/bookings/data/sdui/SDUIIcon;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUIViewWidth;Ljava/lang/String;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsButton;", "toString", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "getAction", "Z", "getEnabled", "Lcom/expedia/bookings/data/sdui/SDUIIcon;", "getIcon", "Ljava/lang/String;", "getPrimary", "Lcom/expedia/bookings/data/sdui/SDUIViewWidth;", "getWidth", "getAccessibilityLabel", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUITripsButton {
    private final String accessibilityLabel;
    private final SDUITripsAction action;
    private final boolean enabled;
    private final SDUIIcon icon;
    private final String primary;

    @NotNull
    private final SDUIViewWidth width;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {SDUITripsAction.INSTANCE.serializer(), null, null, null, C66234j0.m207739b("com.expedia.bookings.data.sdui.SDUIViewWidth", SDUIViewWidth.values()), null};

    /* compiled from: SDUITripsButton.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsButton$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsButton;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUITripsButton> serializer() {
            return SDUITripsButton$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUITripsButton(int i14, SDUITripsAction sDUITripsAction, boolean z14, SDUIIcon sDUIIcon, String str, SDUIViewWidth sDUIViewWidth, String str2, C66281s2 c66281s2) {
        if (31 != (i14 & 31)) {
            C66206d2.m207664a(i14, 31, SDUITripsButton$$serializer.INSTANCE.getDescriptor());
        }
        this.action = sDUITripsAction;
        this.enabled = z14;
        this.icon = sDUIIcon;
        this.primary = str;
        this.width = sDUIViewWidth;
        if ((i14 & 32) == 0) {
            this.accessibilityLabel = null;
        } else {
            this.accessibilityLabel = str2;
        }
    }

    public static /* synthetic */ SDUITripsButton copy$default(SDUITripsButton sDUITripsButton, SDUITripsAction sDUITripsAction, boolean z14, SDUIIcon sDUIIcon, String str, SDUIViewWidth sDUIViewWidth, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            sDUITripsAction = sDUITripsButton.action;
        }
        if ((i14 & 2) != 0) {
            z14 = sDUITripsButton.enabled;
        }
        if ((i14 & 4) != 0) {
            sDUIIcon = sDUITripsButton.icon;
        }
        if ((i14 & 8) != 0) {
            str = sDUITripsButton.primary;
        }
        if ((i14 & 16) != 0) {
            sDUIViewWidth = sDUITripsButton.width;
        }
        if ((i14 & 32) != 0) {
            str2 = sDUITripsButton.accessibilityLabel;
        }
        SDUIViewWidth sDUIViewWidth2 = sDUIViewWidth;
        String str3 = str2;
        return sDUITripsButton.copy(sDUITripsAction, z14, sDUIIcon, str, sDUIViewWidth2, str3);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUITripsButton self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196987z(serialDesc, 0, interfaceC56343dArr[0], self.action);
        output.mo196970i(serialDesc, 1, self.enabled);
        output.mo196987z(serialDesc, 2, SDUIIcon$$serializer.INSTANCE, self.icon);
        C66302x2 c66302x2 = C66302x2.f265857a;
        output.mo196987z(serialDesc, 3, c66302x2, self.primary);
        output.mo196976o(serialDesc, 4, interfaceC56343dArr[4], self.width);
        if (!output.mo196960F(serialDesc, 5) && self.accessibilityLabel == null) {
            return;
        }
        output.mo196987z(serialDesc, 5, c66302x2, self.accessibilityLabel);
    }

    /* renamed from: component1, reason: from getter */
    public final SDUITripsAction getAction() {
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

    /* renamed from: component6, reason: from getter */
    public final String getAccessibilityLabel() {
        return this.accessibilityLabel;
    }

    @NotNull
    public final SDUITripsButton copy(SDUITripsAction action, boolean enabled, SDUIIcon icon, String primary, @NotNull SDUIViewWidth width, String accessibilityLabel) {
        Intrinsics.checkNotNullParameter(width, "width");
        return new SDUITripsButton(action, enabled, icon, primary, width, accessibilityLabel);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUITripsButton)) {
            return false;
        }
        SDUITripsButton sDUITripsButton = (SDUITripsButton) other;
        return Intrinsics.m123810e(this.action, sDUITripsButton.action) && this.enabled == sDUITripsButton.enabled && Intrinsics.m123810e(this.icon, sDUITripsButton.icon) && Intrinsics.m123810e(this.primary, sDUITripsButton.primary) && this.width == sDUITripsButton.width && Intrinsics.m123810e(this.accessibilityLabel, sDUITripsButton.accessibilityLabel);
    }

    public final String getAccessibilityLabel() {
        return this.accessibilityLabel;
    }

    public final SDUITripsAction getAction() {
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
    public final SDUIViewWidth getWidth() {
        return this.width;
    }

    public int hashCode() {
        SDUITripsAction sDUITripsAction = this.action;
        int iHashCode = (((sDUITripsAction == null ? 0 : sDUITripsAction.hashCode()) * 31) + Boolean.hashCode(this.enabled)) * 31;
        SDUIIcon sDUIIcon = this.icon;
        int iHashCode2 = (iHashCode + (sDUIIcon == null ? 0 : sDUIIcon.hashCode())) * 31;
        String str = this.primary;
        int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.width.hashCode()) * 31;
        String str2 = this.accessibilityLabel;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SDUITripsButton(action=" + this.action + ", enabled=" + this.enabled + ", icon=" + this.icon + ", primary=" + this.primary + ", width=" + this.width + ", accessibilityLabel=" + this.accessibilityLabel + ")";
    }

    public SDUITripsButton(SDUITripsAction sDUITripsAction, boolean z14, SDUIIcon sDUIIcon, String str, @NotNull SDUIViewWidth width, String str2) {
        Intrinsics.checkNotNullParameter(width, "width");
        this.action = sDUITripsAction;
        this.enabled = z14;
        this.icon = sDUIIcon;
        this.primary = str;
        this.width = width;
        this.accessibilityLabel = str2;
    }

    public /* synthetic */ SDUITripsButton(SDUITripsAction sDUITripsAction, boolean z14, SDUIIcon sDUIIcon, String str, SDUIViewWidth sDUIViewWidth, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(sDUITripsAction, z14, sDUIIcon, str, sDUIViewWidth, (i14 & 32) != 0 ? null : str2);
    }
}
