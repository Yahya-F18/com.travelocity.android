package com.expedia.bookings.data.sdui;

import com.expedia.bookings.utils.Constants;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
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

/* compiled from: SDUITripsEGDSBadge.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0011\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u0000 72\u00020\u0001:\u000287B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fBM\b\u0010\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u000b\u0010\u0011J'\u0010\u001a\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00002\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0001¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001cJ\u0012\u0010\u001d\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001cJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\"\u0010#JL\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\tHÆ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b&\u0010\u001cJ\u0010\u0010'\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010,\u001a\u00020+2\b\u0010*\u001a\u0004\u0018\u00010)HÖ\u0003¢\u0006\u0004\b,\u0010-R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010.\u001a\u0004\b/\u0010\u001cR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010.\u001a\u0004\b0\u0010\u001cR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u00101\u001a\u0004\b2\u0010\u001fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u00103\u001a\u0004\b4\u0010!R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u00105\u001a\u0004\b6\u0010#¨\u00069"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUITripsEGDSBadge;", "Lcom/expedia/bookings/data/sdui/SDUITripsEmblem;", "", Constants.HOTEL_FILTER_ACCESSIBILITY, TextNodeElement.JSON_PROPERTY_TEXT, "Lcom/expedia/bookings/data/sdui/SDUITripsEGDSBadgeTheme;", "theme", "Lcom/expedia/bookings/data/sdui/SDUIIcon;", IconElement.JSON_PROPERTY_ICON, "Lcom/expedia/bookings/data/sdui/SDUITripsEGDSBadgeSize;", "size", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUITripsEGDSBadgeTheme;Lcom/expedia/bookings/data/sdui/SDUIIcon;Lcom/expedia/bookings/data/sdui/SDUITripsEGDSBadgeSize;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUITripsEGDSBadgeTheme;Lcom/expedia/bookings/data/sdui/SDUIIcon;Lcom/expedia/bookings/data/sdui/SDUITripsEGDSBadgeSize;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/SDUITripsEGDSBadge;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lcom/expedia/bookings/data/sdui/SDUITripsEGDSBadgeTheme;", "component4", "()Lcom/expedia/bookings/data/sdui/SDUIIcon;", "component5", "()Lcom/expedia/bookings/data/sdui/SDUITripsEGDSBadgeSize;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUITripsEGDSBadgeTheme;Lcom/expedia/bookings/data/sdui/SDUIIcon;Lcom/expedia/bookings/data/sdui/SDUITripsEGDSBadgeSize;)Lcom/expedia/bookings/data/sdui/SDUITripsEGDSBadge;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAccessibility", "getText", "Lcom/expedia/bookings/data/sdui/SDUITripsEGDSBadgeTheme;", "getTheme", "Lcom/expedia/bookings/data/sdui/SDUIIcon;", "getIcon", "Lcom/expedia/bookings/data/sdui/SDUITripsEGDSBadgeSize;", "getSize", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUITripsEGDSBadge implements SDUITripsEmblem {
    private final String accessibility;
    private final SDUIIcon icon;
    private final SDUITripsEGDSBadgeSize size;
    private final String text;
    private final SDUITripsEGDSBadgeTheme theme;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {null, null, SDUITripsEGDSBadgeTheme.INSTANCE.serializer(), null, SDUITripsEGDSBadgeSize.INSTANCE.serializer()};

    /* compiled from: SDUITripsEGDSBadge.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUITripsEGDSBadge$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/SDUITripsEGDSBadge;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUITripsEGDSBadge> serializer() {
            return SDUITripsEGDSBadge$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUITripsEGDSBadge(int i14, String str, String str2, SDUITripsEGDSBadgeTheme sDUITripsEGDSBadgeTheme, SDUIIcon sDUIIcon, SDUITripsEGDSBadgeSize sDUITripsEGDSBadgeSize, C66281s2 c66281s2) {
        if (31 != (i14 & 31)) {
            C66206d2.m207664a(i14, 31, SDUITripsEGDSBadge$$serializer.INSTANCE.getDescriptor());
        }
        this.accessibility = str;
        this.text = str2;
        this.theme = sDUITripsEGDSBadgeTheme;
        this.icon = sDUIIcon;
        this.size = sDUITripsEGDSBadgeSize;
    }

    public static /* synthetic */ SDUITripsEGDSBadge copy$default(SDUITripsEGDSBadge sDUITripsEGDSBadge, String str, String str2, SDUITripsEGDSBadgeTheme sDUITripsEGDSBadgeTheme, SDUIIcon sDUIIcon, SDUITripsEGDSBadgeSize sDUITripsEGDSBadgeSize, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sDUITripsEGDSBadge.accessibility;
        }
        if ((i14 & 2) != 0) {
            str2 = sDUITripsEGDSBadge.text;
        }
        if ((i14 & 4) != 0) {
            sDUITripsEGDSBadgeTheme = sDUITripsEGDSBadge.theme;
        }
        if ((i14 & 8) != 0) {
            sDUIIcon = sDUITripsEGDSBadge.icon;
        }
        if ((i14 & 16) != 0) {
            sDUITripsEGDSBadgeSize = sDUITripsEGDSBadge.size;
        }
        SDUITripsEGDSBadgeSize sDUITripsEGDSBadgeSize2 = sDUITripsEGDSBadgeSize;
        SDUITripsEGDSBadgeTheme sDUITripsEGDSBadgeTheme2 = sDUITripsEGDSBadgeTheme;
        return sDUITripsEGDSBadge.copy(str, str2, sDUITripsEGDSBadgeTheme2, sDUIIcon, sDUITripsEGDSBadgeSize2);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUITripsEGDSBadge self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        C66302x2 c66302x2 = C66302x2.f265857a;
        output.mo196987z(serialDesc, 0, c66302x2, self.accessibility);
        output.mo196987z(serialDesc, 1, c66302x2, self.text);
        output.mo196987z(serialDesc, 2, interfaceC56343dArr[2], self.theme);
        output.mo196987z(serialDesc, 3, SDUIIcon$$serializer.INSTANCE, self.icon);
        output.mo196987z(serialDesc, 4, interfaceC56343dArr[4], self.size);
    }

    /* renamed from: component1, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    /* renamed from: component2, reason: from getter */
    public final String getText() {
        return this.text;
    }

    /* renamed from: component3, reason: from getter */
    public final SDUITripsEGDSBadgeTheme getTheme() {
        return this.theme;
    }

    /* renamed from: component4, reason: from getter */
    public final SDUIIcon getIcon() {
        return this.icon;
    }

    /* renamed from: component5, reason: from getter */
    public final SDUITripsEGDSBadgeSize getSize() {
        return this.size;
    }

    @NotNull
    public final SDUITripsEGDSBadge copy(String accessibility, String text, SDUITripsEGDSBadgeTheme theme, SDUIIcon icon, SDUITripsEGDSBadgeSize size) {
        return new SDUITripsEGDSBadge(accessibility, text, theme, icon, size);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUITripsEGDSBadge)) {
            return false;
        }
        SDUITripsEGDSBadge sDUITripsEGDSBadge = (SDUITripsEGDSBadge) other;
        return Intrinsics.m123810e(this.accessibility, sDUITripsEGDSBadge.accessibility) && Intrinsics.m123810e(this.text, sDUITripsEGDSBadge.text) && this.theme == sDUITripsEGDSBadge.theme && Intrinsics.m123810e(this.icon, sDUITripsEGDSBadge.icon) && this.size == sDUITripsEGDSBadge.size;
    }

    public final String getAccessibility() {
        return this.accessibility;
    }

    public final SDUIIcon getIcon() {
        return this.icon;
    }

    public final SDUITripsEGDSBadgeSize getSize() {
        return this.size;
    }

    public final String getText() {
        return this.text;
    }

    public final SDUITripsEGDSBadgeTheme getTheme() {
        return this.theme;
    }

    public int hashCode() {
        String str = this.accessibility;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.text;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        SDUITripsEGDSBadgeTheme sDUITripsEGDSBadgeTheme = this.theme;
        int iHashCode3 = (iHashCode2 + (sDUITripsEGDSBadgeTheme == null ? 0 : sDUITripsEGDSBadgeTheme.hashCode())) * 31;
        SDUIIcon sDUIIcon = this.icon;
        int iHashCode4 = (iHashCode3 + (sDUIIcon == null ? 0 : sDUIIcon.hashCode())) * 31;
        SDUITripsEGDSBadgeSize sDUITripsEGDSBadgeSize = this.size;
        return iHashCode4 + (sDUITripsEGDSBadgeSize != null ? sDUITripsEGDSBadgeSize.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SDUITripsEGDSBadge(accessibility=" + this.accessibility + ", text=" + this.text + ", theme=" + this.theme + ", icon=" + this.icon + ", size=" + this.size + ")";
    }

    public SDUITripsEGDSBadge(String str, String str2, SDUITripsEGDSBadgeTheme sDUITripsEGDSBadgeTheme, SDUIIcon sDUIIcon, SDUITripsEGDSBadgeSize sDUITripsEGDSBadgeSize) {
        this.accessibility = str;
        this.text = str2;
        this.theme = sDUITripsEGDSBadgeTheme;
        this.icon = sDUIIcon;
        this.size = sDUITripsEGDSBadgeSize;
    }
}
