package com.expedia.bookings.data.sdui.trips;

import com.expedia.bookings.data.sdui.SDUIAnalytics;
import com.expedia.bookings.data.sdui.SDUIAnalytics$$serializer;
import com.expedia.bookings.data.sdui.SDUIImpressionEventTracking;
import com.expedia.bookings.data.sdui.SDUIImpressionEventTracking$$serializer;
import java.util.List;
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
import rw3.C66213f;
import rw3.C66281s2;
import rw3.C66302x2;

/* compiled from: SDUITripsCoachMark.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u0000 92\u00020\u0001:\u0002:9B?\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\f\u0010\rBS\b\u0010\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\f\u0010\u0012J'\u0010\u001b\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u0017\u001a\u00020\u0016H\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0018\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\u0005HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\"\u0010#J\u0012\u0010$\u001a\u0004\u0018\u00010\u0003HÆ\u0003¢\u0006\u0004\b$\u0010%JR\u0010&\u001a\u00020\u00002\u0010\b\u0002\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00022\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003HÆ\u0001¢\u0006\u0004\b&\u0010'J\u0010\u0010(\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b(\u0010%J\u0010\u0010)\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b)\u0010*J\u001a\u0010-\u001a\u00020,2\b\u0010+\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b-\u0010.R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010/\u001a\u0004\b0\u0010\u001dR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u00101\u001a\u0004\b2\u0010\u001fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u00103\u001a\u0004\b4\u0010!R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u00105\u001a\u0004\b6\u0010#R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u000b\u00107\u001a\u0004\b8\u0010%¨\u0006;"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsCoachMark;", "", "", "", "body", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsButton;", "button", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "dismissEventAnalytics", "Lcom/expedia/bookings/data/sdui/SDUIImpressionEventTracking;", "impressionAnalytics", "title", "<init>", "(Ljava/util/List;Lcom/expedia/bookings/data/sdui/trips/SDUITripsButton;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Lcom/expedia/bookings/data/sdui/SDUIImpressionEventTracking;Ljava/lang/String;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/util/List;Lcom/expedia/bookings/data/sdui/trips/SDUITripsButton;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Lcom/expedia/bookings/data/sdui/SDUIImpressionEventTracking;Ljava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripsCoachMark;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/util/List;", "component2", "()Lcom/expedia/bookings/data/sdui/trips/SDUITripsButton;", "component3", "()Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "component4", "()Lcom/expedia/bookings/data/sdui/SDUIImpressionEventTracking;", "component5", "()Ljava/lang/String;", "copy", "(Ljava/util/List;Lcom/expedia/bookings/data/sdui/trips/SDUITripsButton;Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Lcom/expedia/bookings/data/sdui/SDUIImpressionEventTracking;Ljava/lang/String;)Lcom/expedia/bookings/data/sdui/trips/SDUITripsCoachMark;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getBody", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsButton;", "getButton", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "getDismissEventAnalytics", "Lcom/expedia/bookings/data/sdui/SDUIImpressionEventTracking;", "getImpressionAnalytics", "Ljava/lang/String;", "getTitle", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUITripsCoachMark {
    private final List<String> body;
    private final SDUITripsButton button;
    private final SDUIAnalytics dismissEventAnalytics;
    private final SDUIImpressionEventTracking impressionAnalytics;
    private final String title;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {new C66213f(C66302x2.f265857a), null, null, null, null};

    /* compiled from: SDUITripsCoachMark.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/trips/SDUITripsCoachMark$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripsCoachMark;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUITripsCoachMark> serializer() {
            return SDUITripsCoachMark$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUITripsCoachMark(int i14, List list, SDUITripsButton sDUITripsButton, SDUIAnalytics sDUIAnalytics, SDUIImpressionEventTracking sDUIImpressionEventTracking, String str, C66281s2 c66281s2) {
        if (31 != (i14 & 31)) {
            C66206d2.m207664a(i14, 31, SDUITripsCoachMark$$serializer.INSTANCE.getDescriptor());
        }
        this.body = list;
        this.button = sDUITripsButton;
        this.dismissEventAnalytics = sDUIAnalytics;
        this.impressionAnalytics = sDUIImpressionEventTracking;
        this.title = str;
    }

    public static /* synthetic */ SDUITripsCoachMark copy$default(SDUITripsCoachMark sDUITripsCoachMark, List list, SDUITripsButton sDUITripsButton, SDUIAnalytics sDUIAnalytics, SDUIImpressionEventTracking sDUIImpressionEventTracking, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = sDUITripsCoachMark.body;
        }
        if ((i14 & 2) != 0) {
            sDUITripsButton = sDUITripsCoachMark.button;
        }
        if ((i14 & 4) != 0) {
            sDUIAnalytics = sDUITripsCoachMark.dismissEventAnalytics;
        }
        if ((i14 & 8) != 0) {
            sDUIImpressionEventTracking = sDUITripsCoachMark.impressionAnalytics;
        }
        if ((i14 & 16) != 0) {
            str = sDUITripsCoachMark.title;
        }
        String str2 = str;
        SDUIAnalytics sDUIAnalytics2 = sDUIAnalytics;
        return sDUITripsCoachMark.copy(list, sDUITripsButton, sDUIAnalytics2, sDUIImpressionEventTracking, str2);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUITripsCoachMark self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        output.mo196987z(serialDesc, 0, $childSerializers[0], self.body);
        output.mo196987z(serialDesc, 1, SDUITripsButton$$serializer.INSTANCE, self.button);
        output.mo196987z(serialDesc, 2, SDUIAnalytics$$serializer.INSTANCE, self.dismissEventAnalytics);
        output.mo196987z(serialDesc, 3, SDUIImpressionEventTracking$$serializer.INSTANCE, self.impressionAnalytics);
        output.mo196987z(serialDesc, 4, C66302x2.f265857a, self.title);
    }

    public final List<String> component1() {
        return this.body;
    }

    /* renamed from: component2, reason: from getter */
    public final SDUITripsButton getButton() {
        return this.button;
    }

    /* renamed from: component3, reason: from getter */
    public final SDUIAnalytics getDismissEventAnalytics() {
        return this.dismissEventAnalytics;
    }

    /* renamed from: component4, reason: from getter */
    public final SDUIImpressionEventTracking getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    /* renamed from: component5, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final SDUITripsCoachMark copy(List<String> body, SDUITripsButton button, SDUIAnalytics dismissEventAnalytics, SDUIImpressionEventTracking impressionAnalytics, String title) {
        return new SDUITripsCoachMark(body, button, dismissEventAnalytics, impressionAnalytics, title);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUITripsCoachMark)) {
            return false;
        }
        SDUITripsCoachMark sDUITripsCoachMark = (SDUITripsCoachMark) other;
        return Intrinsics.m123810e(this.body, sDUITripsCoachMark.body) && Intrinsics.m123810e(this.button, sDUITripsCoachMark.button) && Intrinsics.m123810e(this.dismissEventAnalytics, sDUITripsCoachMark.dismissEventAnalytics) && Intrinsics.m123810e(this.impressionAnalytics, sDUITripsCoachMark.impressionAnalytics) && Intrinsics.m123810e(this.title, sDUITripsCoachMark.title);
    }

    public final List<String> getBody() {
        return this.body;
    }

    public final SDUITripsButton getButton() {
        return this.button;
    }

    public final SDUIAnalytics getDismissEventAnalytics() {
        return this.dismissEventAnalytics;
    }

    public final SDUIImpressionEventTracking getImpressionAnalytics() {
        return this.impressionAnalytics;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        List<String> list = this.body;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        SDUITripsButton sDUITripsButton = this.button;
        int iHashCode2 = (iHashCode + (sDUITripsButton == null ? 0 : sDUITripsButton.hashCode())) * 31;
        SDUIAnalytics sDUIAnalytics = this.dismissEventAnalytics;
        int iHashCode3 = (iHashCode2 + (sDUIAnalytics == null ? 0 : sDUIAnalytics.hashCode())) * 31;
        SDUIImpressionEventTracking sDUIImpressionEventTracking = this.impressionAnalytics;
        int iHashCode4 = (iHashCode3 + (sDUIImpressionEventTracking == null ? 0 : sDUIImpressionEventTracking.hashCode())) * 31;
        String str = this.title;
        return iHashCode4 + (str != null ? str.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SDUITripsCoachMark(body=" + this.body + ", button=" + this.button + ", dismissEventAnalytics=" + this.dismissEventAnalytics + ", impressionAnalytics=" + this.impressionAnalytics + ", title=" + this.title + ")";
    }

    public SDUITripsCoachMark(List<String> list, SDUITripsButton sDUITripsButton, SDUIAnalytics sDUIAnalytics, SDUIImpressionEventTracking sDUIImpressionEventTracking, String str) {
        this.body = list;
        this.button = sDUITripsButton;
        this.dismissEventAnalytics = sDUIAnalytics;
        this.impressionAnalytics = sDUIImpressionEventTracking;
        this.title = str;
    }
}
