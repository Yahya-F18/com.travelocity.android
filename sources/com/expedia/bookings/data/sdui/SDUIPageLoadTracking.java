package com.expedia.bookings.data.sdui;

import com.p063eg.clickstream.serde.Key;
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

/* compiled from: SDUIPageLoadTracking.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u0000 12\u00020\u0001:\u000221B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\n\u0010\u000bBG\b\u0010\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u000e¢\u0006\u0004\b\n\u0010\u0010J'\u0010\u0019\u001a\u00020\u00162\u0006\u0010\u0011\u001a\u00020\u00002\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001c\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0016\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0012\u0010 \u001a\u0004\u0018\u00010\u0004HÆ\u0003¢\u0006\u0004\b \u0010\u001dJ@\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b#\u0010\u001dJ\u0010\u0010$\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020'2\b\u0010&\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010*\u001a\u0004\b+\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010,\u001a\u0004\b-\u0010\u001dR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u0010.\u001a\u0004\b/\u0010\u001fR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\t\u0010,\u001a\u0004\b0\u0010\u001d¨\u00063"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIPageLoadTracking;", "", "", "timeStamp", "", "pageName", "", "Lcom/expedia/bookings/data/sdui/SDUIAnalyticsValues;", "analyticsValues", Key.EVENTS, "<init>", "(JLjava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(IJLjava/lang/String;Ljava/util/List;Ljava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/SDUIPageLoadTracking;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()J", "component2", "()Ljava/lang/String;", "component3", "()Ljava/util/List;", "component4", "copy", "(JLjava/lang/String;Ljava/util/List;Ljava/lang/String;)Lcom/expedia/bookings/data/sdui/SDUIPageLoadTracking;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "J", "getTimeStamp", "Ljava/lang/String;", "getPageName", "Ljava/util/List;", "getAnalyticsValues", "getEvents", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUIPageLoadTracking {

    @NotNull
    private final List<SDUIAnalyticsValues> analyticsValues;
    private final String events;

    @NotNull
    private final String pageName;
    private final long timeStamp;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {null, null, new C66213f(SDUIAnalyticsValues.INSTANCE.serializer()), null};

    /* compiled from: SDUIPageLoadTracking.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIPageLoadTracking$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/SDUIPageLoadTracking;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUIPageLoadTracking> serializer() {
            return SDUIPageLoadTracking$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUIPageLoadTracking(int i14, long j14, String str, List list, String str2, C66281s2 c66281s2) {
        if (15 != (i14 & 15)) {
            C66206d2.m207664a(i14, 15, SDUIPageLoadTracking$$serializer.INSTANCE.getDescriptor());
        }
        this.timeStamp = j14;
        this.pageName = str;
        this.analyticsValues = list;
        this.events = str2;
    }

    public static /* synthetic */ SDUIPageLoadTracking copy$default(SDUIPageLoadTracking sDUIPageLoadTracking, long j14, String str, List list, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            j14 = sDUIPageLoadTracking.timeStamp;
        }
        long j15 = j14;
        if ((i14 & 2) != 0) {
            str = sDUIPageLoadTracking.pageName;
        }
        String str3 = str;
        if ((i14 & 4) != 0) {
            list = sDUIPageLoadTracking.analyticsValues;
        }
        List list2 = list;
        if ((i14 & 8) != 0) {
            str2 = sDUIPageLoadTracking.events;
        }
        return sDUIPageLoadTracking.copy(j15, str3, list2, str2);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUIPageLoadTracking self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196978q(serialDesc, 0, self.timeStamp);
        output.mo196984w(serialDesc, 1, self.pageName);
        output.mo196976o(serialDesc, 2, interfaceC56343dArr[2], self.analyticsValues);
        output.mo196987z(serialDesc, 3, C66302x2.f265857a, self.events);
    }

    /* renamed from: component1, reason: from getter */
    public final long getTimeStamp() {
        return this.timeStamp;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getPageName() {
        return this.pageName;
    }

    @NotNull
    public final List<SDUIAnalyticsValues> component3() {
        return this.analyticsValues;
    }

    /* renamed from: component4, reason: from getter */
    public final String getEvents() {
        return this.events;
    }

    @NotNull
    public final SDUIPageLoadTracking copy(long timeStamp, @NotNull String pageName, @NotNull List<? extends SDUIAnalyticsValues> analyticsValues, String events) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(analyticsValues, "analyticsValues");
        return new SDUIPageLoadTracking(timeStamp, pageName, analyticsValues, events);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUIPageLoadTracking)) {
            return false;
        }
        SDUIPageLoadTracking sDUIPageLoadTracking = (SDUIPageLoadTracking) other;
        return this.timeStamp == sDUIPageLoadTracking.timeStamp && Intrinsics.m123810e(this.pageName, sDUIPageLoadTracking.pageName) && Intrinsics.m123810e(this.analyticsValues, sDUIPageLoadTracking.analyticsValues) && Intrinsics.m123810e(this.events, sDUIPageLoadTracking.events);
    }

    @NotNull
    public final List<SDUIAnalyticsValues> getAnalyticsValues() {
        return this.analyticsValues;
    }

    public final String getEvents() {
        return this.events;
    }

    @NotNull
    public final String getPageName() {
        return this.pageName;
    }

    public final long getTimeStamp() {
        return this.timeStamp;
    }

    public int hashCode() {
        int iHashCode = ((((Long.hashCode(this.timeStamp) * 31) + this.pageName.hashCode()) * 31) + this.analyticsValues.hashCode()) * 31;
        String str = this.events;
        return iHashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        return "SDUIPageLoadTracking(timeStamp=" + this.timeStamp + ", pageName=" + this.pageName + ", analyticsValues=" + this.analyticsValues + ", events=" + this.events + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public SDUIPageLoadTracking(long j14, @NotNull String pageName, @NotNull List<? extends SDUIAnalyticsValues> analyticsValues, String str) {
        Intrinsics.checkNotNullParameter(pageName, "pageName");
        Intrinsics.checkNotNullParameter(analyticsValues, "analyticsValues");
        this.timeStamp = j14;
        this.pageName = pageName;
        this.analyticsValues = analyticsValues;
        this.events = str;
    }
}
