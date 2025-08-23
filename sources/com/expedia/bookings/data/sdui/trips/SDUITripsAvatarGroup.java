package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.utils.Constants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LayoutFlexItemElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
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
import rw3.C66213f;
import rw3.C66281s2;
import rw3.C66302x2;

/* compiled from: SDUITripsAvatarGroup.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0014\n\u0002\u0010\u0000\n\u0002\b\u0012\b\u0087\b\u0018\u0000 A2\u00020\u00012\u00020\u0002:\u0002BABG\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\u0010\u0010\u0011B[\b\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\u000e\u0010\r\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u000b\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014¢\u0006\u0004\b\u0010\u0010\u0016J'\u0010\u001f\u001a\u00020\u001c2\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0019\u001a\u00020\u00182\u0006\u0010\u001b\u001a\u00020\u001aH\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\tHÆ\u0003¢\u0006\u0004\b&\u0010'J\u0016\u0010(\u001a\b\u0012\u0004\u0012\u00020\f0\u000bHÆ\u0003¢\u0006\u0004\b(\u0010)J\u0012\u0010*\u001a\u0004\u0018\u00010\u000eHÆ\u0003¢\u0006\u0004\b*\u0010+JX\u0010,\u001a\u00020\u00002\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\u000e\b\u0002\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÆ\u0001¢\u0006\u0004\b,\u0010-J\u0010\u0010.\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b.\u0010!J\u0010\u0010/\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b/\u00100J\u001a\u00103\u001a\u00020\u00072\b\u00102\u001a\u0004\u0018\u000101HÖ\u0003¢\u0006\u0004\b3\u00104R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u0004\u00105\u001a\u0004\b6\u0010!R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u00107\u001a\u0004\b8\u0010#R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u00109\u001a\u0004\b:\u0010%R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\n\u0010;\u001a\u0004\b<\u0010'R\u001d\u0010\r\u001a\b\u0012\u0004\u0012\u00020\f0\u000b8\u0006¢\u0006\f\n\u0004\b\r\u0010=\u001a\u0004\b>\u0010)R\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u000e8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u000f\u0010?\u001a\u0004\b@\u0010+¨\u0006C"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsAvatarGroup;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsComposableElement;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsFlexContainerItem;", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "action", "", "showBorder", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAvatarSizeType;", "avatarType", "", "Lcom/expedia/bookings/data/sdui/trips/SDUIAvatar;", "avatars", "", LayoutFlexItemElement.JSON_PROPERTY_GROW, "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;ZLcom/expedia/bookings/data/sdui/trips/SDUITripsAvatarSizeType;Ljava/util/List;Ljava/lang/Double;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;ZLcom/expedia/bookings/data/sdui/trips/SDUITripsAvatarSizeType;Ljava/util/List;Ljava/lang/Double;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsAvatarGroup;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "component3", "()Z", "component4", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsAvatarSizeType;", "component5", "()Ljava/util/List;", "component6", "()Ljava/lang/Double;", "copy", "(Ljava/lang/String;Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;ZLcom/expedia/bookings/data/sdui/trips/SDUITripsAvatarSizeType;Ljava/util/List;Ljava/lang/Double;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsAvatarGroup;", "toString", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAccessibility", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAction;", "getAction", "Z", "getShowBorder", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAvatarSizeType;", "getAvatarType", "Ljava/util/List;", "getAvatars", "Ljava/lang/Double;", "getGrow", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUITripsAvatarGroup implements SDUITripsComposableElement, SDUITripsFlexContainerItem {
    private final String accessibility;
    private final SDUITripsAction action;

    @NotNull
    private final SDUITripsAvatarSizeType avatarType;

    @NotNull
    private final List<SDUIAvatar> avatars;
    private final Double grow;
    private final boolean showBorder;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {null, SDUITripsAction.INSTANCE.serializer(), null, SDUITripsAvatarSizeType.INSTANCE.serializer(), new C66213f(SDUIAvatar$$serializer.INSTANCE), null};

    /* compiled from: SDUITripsAvatarGroup.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsAvatarGroup$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsAvatarGroup;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUITripsAvatarGroup> serializer() {
            return SDUITripsAvatarGroup$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUITripsAvatarGroup(int i14, String str, SDUITripsAction sDUITripsAction, boolean z14, SDUITripsAvatarSizeType sDUITripsAvatarSizeType, List list, Double d14, C66281s2 c66281s2) {
        if (15 != (i14 & 15)) {
            C66206d2.m207664a(i14, 15, SDUITripsAvatarGroup$$serializer.INSTANCE.getDescriptor());
        }
        this.accessibility = str;
        this.action = sDUITripsAction;
        this.showBorder = z14;
        this.avatarType = sDUITripsAvatarSizeType;
        if ((i14 & 16) == 0) {
            this.avatars = C41063f.m123527n();
        } else {
            this.avatars = list;
        }
        if ((i14 & 32) == 0) {
            this.grow = null;
        } else {
            this.grow = d14;
        }
    }

    public static /* synthetic */ SDUITripsAvatarGroup copy$default(SDUITripsAvatarGroup sDUITripsAvatarGroup, String str, SDUITripsAction sDUITripsAction, boolean z14, SDUITripsAvatarSizeType sDUITripsAvatarSizeType, List list, Double d14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sDUITripsAvatarGroup.accessibility;
        }
        if ((i14 & 2) != 0) {
            sDUITripsAction = sDUITripsAvatarGroup.action;
        }
        if ((i14 & 4) != 0) {
            z14 = sDUITripsAvatarGroup.showBorder;
        }
        if ((i14 & 8) != 0) {
            sDUITripsAvatarSizeType = sDUITripsAvatarGroup.avatarType;
        }
        if ((i14 & 16) != 0) {
            list = sDUITripsAvatarGroup.avatars;
        }
        if ((i14 & 32) != 0) {
            d14 = sDUITripsAvatarGroup.grow;
        }
        List list2 = list;
        Double d15 = d14;
        return sDUITripsAvatarGroup.copy(str, sDUITripsAction, z14, sDUITripsAvatarSizeType, list2, d15);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUITripsAvatarGroup self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196987z(serialDesc, 0, C66302x2.f265857a, self.accessibility);
        output.mo196987z(serialDesc, 1, interfaceC56343dArr[1], self.action);
        output.mo196970i(serialDesc, 2, self.showBorder);
        output.mo196976o(serialDesc, 3, interfaceC56343dArr[3], self.avatarType);
        if (output.mo196960F(serialDesc, 4) || !Intrinsics.m123810e(self.avatars, C41063f.m123527n())) {
            output.mo196976o(serialDesc, 4, interfaceC56343dArr[4], self.avatars);
        }
        if (!output.mo196960F(serialDesc, 5) && self.getGrow() == null) {
            return;
        }
        output.mo196987z(serialDesc, 5, C66199c0.f265698a, self.getGrow());
    }

    /* renamed from: component1, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    /* renamed from: component2, reason: from getter */
    public final SDUITripsAction getAction() {
        return this.action;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getShowBorder() {
        return this.showBorder;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final SDUITripsAvatarSizeType getAvatarType() {
        return this.avatarType;
    }

    @NotNull
    public final List<SDUIAvatar> component5() {
        return this.avatars;
    }

    /* renamed from: component6, reason: from getter */
    public final Double getGrow() {
        return this.grow;
    }

    @NotNull
    public final SDUITripsAvatarGroup copy(String accessibility, SDUITripsAction action, boolean showBorder, @NotNull SDUITripsAvatarSizeType avatarType, @NotNull List<SDUIAvatar> avatars, Double grow) {
        Intrinsics.checkNotNullParameter(avatarType, "avatarType");
        Intrinsics.checkNotNullParameter(avatars, "avatars");
        return new SDUITripsAvatarGroup(accessibility, action, showBorder, avatarType, avatars, grow);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUITripsAvatarGroup)) {
            return false;
        }
        SDUITripsAvatarGroup sDUITripsAvatarGroup = (SDUITripsAvatarGroup) other;
        return Intrinsics.m123810e(this.accessibility, sDUITripsAvatarGroup.accessibility) && Intrinsics.m123810e(this.action, sDUITripsAvatarGroup.action) && this.showBorder == sDUITripsAvatarGroup.showBorder && this.avatarType == sDUITripsAvatarGroup.avatarType && Intrinsics.m123810e(this.avatars, sDUITripsAvatarGroup.avatars) && Intrinsics.m123810e(this.grow, sDUITripsAvatarGroup.grow);
    }

    public final String getAccessibility() {
        return this.accessibility;
    }

    public final SDUITripsAction getAction() {
        return this.action;
    }

    @NotNull
    public final SDUITripsAvatarSizeType getAvatarType() {
        return this.avatarType;
    }

    @NotNull
    public final List<SDUIAvatar> getAvatars() {
        return this.avatars;
    }

    @Override // com.expedia.bookings.data.sdui.trips.SDUITripsFlexContainerItem
    public Double getGrow() {
        return this.grow;
    }

    public final boolean getShowBorder() {
        return this.showBorder;
    }

    public int hashCode() {
        String str = this.accessibility;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        SDUITripsAction sDUITripsAction = this.action;
        int iHashCode2 = (((((((iHashCode + (sDUITripsAction == null ? 0 : sDUITripsAction.hashCode())) * 31) + Boolean.hashCode(this.showBorder)) * 31) + this.avatarType.hashCode()) * 31) + this.avatars.hashCode()) * 31;
        Double d14 = this.grow;
        return iHashCode2 + (d14 != null ? d14.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SDUITripsAvatarGroup(accessibility=" + this.accessibility + ", action=" + this.action + ", showBorder=" + this.showBorder + ", avatarType=" + this.avatarType + ", avatars=" + this.avatars + ", grow=" + this.grow + ")";
    }

    public SDUITripsAvatarGroup(String str, SDUITripsAction sDUITripsAction, boolean z14, @NotNull SDUITripsAvatarSizeType avatarType, @NotNull List<SDUIAvatar> avatars, Double d14) {
        Intrinsics.checkNotNullParameter(avatarType, "avatarType");
        Intrinsics.checkNotNullParameter(avatars, "avatars");
        this.accessibility = str;
        this.action = sDUITripsAction;
        this.showBorder = z14;
        this.avatarType = avatarType;
        this.avatars = avatars;
        this.grow = d14;
    }

    public /* synthetic */ SDUITripsAvatarGroup(String str, SDUITripsAction sDUITripsAction, boolean z14, SDUITripsAvatarSizeType sDUITripsAvatarSizeType, List list, Double d14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, sDUITripsAction, z14, sDUITripsAvatarSizeType, (i14 & 16) != 0 ? C41063f.m123527n() : list, (i14 & 32) != 0 ? null : d14);
    }
}
