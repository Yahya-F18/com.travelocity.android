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

/* compiled from: SDUITripsBadge.kt */
@Metadata(m122959d1 = {"\u0000N\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000f\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u0000 12\u00020\u0001:\u000221B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nBC\b\u0010\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r¢\u0006\u0004\b\t\u0010\u000fJ'\u0010\u0018\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0012\u0010\u0019\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0012\u0010\u001b\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ@\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\"\u0010\u001aJ\u0010\u0010#\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b#\u0010$J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010%HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010*\u001a\u0004\b+\u0010\u001aR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010*\u001a\u0004\b,\u0010\u001aR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010-\u001a\u0004\b.\u0010\u001dR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010/\u001a\u0004\b0\u0010\u001f¨\u00063"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUITripsBadge;", "Lcom/expedia/bookings/data/sdui/SDUITripsEmblem;", "", Constants.HOTEL_FILTER_ACCESSIBILITY, TextNodeElement.JSON_PROPERTY_TEXT, "Lcom/expedia/bookings/data/sdui/SDUITripsBadgeTheme;", "theme", "Lcom/expedia/bookings/data/sdui/SDUIIcon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUITripsBadgeTheme;Lcom/expedia/bookings/data/sdui/SDUIIcon;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUITripsBadgeTheme;Lcom/expedia/bookings/data/sdui/SDUIIcon;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/SDUITripsBadge;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lcom/expedia/bookings/data/sdui/SDUITripsBadgeTheme;", "component4", "()Lcom/expedia/bookings/data/sdui/SDUIIcon;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUITripsBadgeTheme;Lcom/expedia/bookings/data/sdui/SDUIIcon;)Lcom/expedia/bookings/data/sdui/SDUITripsBadge;", "toString", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getAccessibility", "getText", "Lcom/expedia/bookings/data/sdui/SDUITripsBadgeTheme;", "getTheme", "Lcom/expedia/bookings/data/sdui/SDUIIcon;", "getIcon", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUITripsBadge implements SDUITripsEmblem {
    private final String accessibility;
    private final SDUIIcon icon;
    private final String text;
    private final SDUITripsBadgeTheme theme;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {null, null, SDUITripsBadgeTheme.INSTANCE.serializer(), null};

    /* compiled from: SDUITripsBadge.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUITripsBadge$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/SDUITripsBadge;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUITripsBadge> serializer() {
            return SDUITripsBadge$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUITripsBadge(int i14, String str, String str2, SDUITripsBadgeTheme sDUITripsBadgeTheme, SDUIIcon sDUIIcon, C66281s2 c66281s2) {
        if (15 != (i14 & 15)) {
            C66206d2.m207664a(i14, 15, SDUITripsBadge$$serializer.INSTANCE.getDescriptor());
        }
        this.accessibility = str;
        this.text = str2;
        this.theme = sDUITripsBadgeTheme;
        this.icon = sDUIIcon;
    }

    public static /* synthetic */ SDUITripsBadge copy$default(SDUITripsBadge sDUITripsBadge, String str, String str2, SDUITripsBadgeTheme sDUITripsBadgeTheme, SDUIIcon sDUIIcon, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sDUITripsBadge.accessibility;
        }
        if ((i14 & 2) != 0) {
            str2 = sDUITripsBadge.text;
        }
        if ((i14 & 4) != 0) {
            sDUITripsBadgeTheme = sDUITripsBadge.theme;
        }
        if ((i14 & 8) != 0) {
            sDUIIcon = sDUITripsBadge.icon;
        }
        return sDUITripsBadge.copy(str, str2, sDUITripsBadgeTheme, sDUIIcon);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUITripsBadge self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        C66302x2 c66302x2 = C66302x2.f265857a;
        output.mo196987z(serialDesc, 0, c66302x2, self.accessibility);
        output.mo196987z(serialDesc, 1, c66302x2, self.text);
        output.mo196987z(serialDesc, 2, interfaceC56343dArr[2], self.theme);
        output.mo196987z(serialDesc, 3, SDUIIcon$$serializer.INSTANCE, self.icon);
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
    public final SDUITripsBadgeTheme getTheme() {
        return this.theme;
    }

    /* renamed from: component4, reason: from getter */
    public final SDUIIcon getIcon() {
        return this.icon;
    }

    @NotNull
    public final SDUITripsBadge copy(String accessibility, String text, SDUITripsBadgeTheme theme, SDUIIcon icon) {
        return new SDUITripsBadge(accessibility, text, theme, icon);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUITripsBadge)) {
            return false;
        }
        SDUITripsBadge sDUITripsBadge = (SDUITripsBadge) other;
        return Intrinsics.m123810e(this.accessibility, sDUITripsBadge.accessibility) && Intrinsics.m123810e(this.text, sDUITripsBadge.text) && this.theme == sDUITripsBadge.theme && Intrinsics.m123810e(this.icon, sDUITripsBadge.icon);
    }

    public final String getAccessibility() {
        return this.accessibility;
    }

    public final SDUIIcon getIcon() {
        return this.icon;
    }

    public final String getText() {
        return this.text;
    }

    public final SDUITripsBadgeTheme getTheme() {
        return this.theme;
    }

    public int hashCode() {
        String str = this.accessibility;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.text;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        SDUITripsBadgeTheme sDUITripsBadgeTheme = this.theme;
        int iHashCode3 = (iHashCode2 + (sDUITripsBadgeTheme == null ? 0 : sDUITripsBadgeTheme.hashCode())) * 31;
        SDUIIcon sDUIIcon = this.icon;
        return iHashCode3 + (sDUIIcon != null ? sDUIIcon.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SDUITripsBadge(accessibility=" + this.accessibility + ", text=" + this.text + ", theme=" + this.theme + ", icon=" + this.icon + ")";
    }

    public SDUITripsBadge(String str, String str2, SDUITripsBadgeTheme sDUITripsBadgeTheme, SDUIIcon sDUIIcon) {
        this.accessibility = str;
        this.text = str2;
        this.theme = sDUITripsBadgeTheme;
        this.icon = sDUIIcon;
    }
}
