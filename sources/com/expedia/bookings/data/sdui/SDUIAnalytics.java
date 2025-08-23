package com.expedia.bookings.data.sdui;

import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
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
import rw3.C66234j0;
import rw3.C66281s2;
import rw3.C66302x2;
import rw3.C66305y1;

/* compiled from: SDUIAnalytics.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0087\b\u0018\u0000 <2\u00020\u0001:\u0002=<BW\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u001c\b\u0002\u0010\n\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\t\u0018\u00010\b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eBi\b\u0010\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u001a\u0010\n\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\t\u0018\u00010\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\r\u0010\u0013J'\u0010\u001c\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00002\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u0010\u0010\u001d\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u001f\u0010\u001eJ\u0010\u0010 \u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b \u0010!J\u0012\u0010\"\u001a\u0004\u0018\u00010\u0002HÆ\u0003¢\u0006\u0004\b\"\u0010\u001eJ$\u0010#\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\t\u0018\u00010\bHÆ\u0003¢\u0006\u0004\b#\u0010$J\u0012\u0010%\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b%\u0010&Jd\u0010'\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0004\u001a\u00020\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00022\u001c\b\u0002\u0010\n\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\t\u0018\u00010\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010)\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b)\u0010\u001eJ\u0010\u0010*\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b*\u0010+J\u001a\u0010.\u001a\u00020-2\b\u0010,\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b.\u0010/R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u00100\u001a\u0004\b1\u0010\u001eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u00100\u001a\u0004\b2\u0010\u001eR\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u00103\u001a\u0004\b4\u0010!R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0007\u00100\u001a\u0004\b5\u0010\u001eR+\u0010\n\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00020\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\n\u00106\u001a\u0004\b7\u0010$R$\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\f\u00108\u001a\u0004\b9\u0010&\"\u0004\b:\u0010;¨\u0006>"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "", "", "link", "refId", "Lcom/expedia/bookings/data/sdui/SDUIEventType;", ProductTemplateFailureEventKeys.EVENT_TYPE, "eVar12", "", "Lkotlin/Pair;", "customUisPrimeMessage", "Lcom/expedia/bookings/data/sdui/SDUIClickstreamAnalytics;", "clickstreamAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUIEventType;Ljava/lang/String;Ljava/util/List;Lcom/expedia/bookings/data/sdui/SDUIClickstreamAnalytics;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILjava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUIEventType;Ljava/lang/String;Ljava/util/List;Lcom/expedia/bookings/data/sdui/SDUIClickstreamAnalytics;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/SDUIAnalytics;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Ljava/lang/String;", "component2", "component3", "()Lcom/expedia/bookings/data/sdui/SDUIEventType;", "component4", "component5", "()Ljava/util/List;", "component6", "()Lcom/expedia/bookings/data/sdui/SDUIClickstreamAnalytics;", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/expedia/bookings/data/sdui/SDUIEventType;Ljava/lang/String;Ljava/util/List;Lcom/expedia/bookings/data/sdui/SDUIClickstreamAnalytics;)Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getLink", "getRefId", "Lcom/expedia/bookings/data/sdui/SDUIEventType;", "getEventType", "getEVar12", "Ljava/util/List;", "getCustomUisPrimeMessage", "Lcom/expedia/bookings/data/sdui/SDUIClickstreamAnalytics;", "getClickstreamAnalytics", "setClickstreamAnalytics", "(Lcom/expedia/bookings/data/sdui/SDUIClickstreamAnalytics;)V", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUIAnalytics {

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);
    private SDUIClickstreamAnalytics clickstreamAnalytics;
    private final List<Pair<String, String>> customUisPrimeMessage;
    private final String eVar12;

    @NotNull
    private final SDUIEventType eventType;

    @NotNull
    private final String link;

    @NotNull
    private final String refId;

    /* compiled from: SDUIAnalytics.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIAnalytics$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/SDUIAnalytics;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUIAnalytics> serializer() {
            return SDUIAnalytics$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    static {
        InterfaceC56343d<Object> interfaceC56343dM207739b = C66234j0.m207739b("com.expedia.bookings.data.sdui.SDUIEventType", SDUIEventType.values());
        C66302x2 c66302x2 = C66302x2.f265857a;
        $childSerializers = new InterfaceC56343d[]{null, null, interfaceC56343dM207739b, null, new C66213f(new C66305y1(c66302x2, c66302x2)), null};
    }

    public /* synthetic */ SDUIAnalytics(int i14, String str, String str2, SDUIEventType sDUIEventType, String str3, List list, SDUIClickstreamAnalytics sDUIClickstreamAnalytics, C66281s2 c66281s2) {
        if (3 != (i14 & 3)) {
            C66206d2.m207664a(i14, 3, SDUIAnalytics$$serializer.INSTANCE.getDescriptor());
        }
        this.link = str;
        this.refId = str2;
        if ((i14 & 4) == 0) {
            this.eventType = SDUIEventType.CLICK;
        } else {
            this.eventType = sDUIEventType;
        }
        if ((i14 & 8) == 0) {
            this.eVar12 = null;
        } else {
            this.eVar12 = str3;
        }
        if ((i14 & 16) == 0) {
            this.customUisPrimeMessage = null;
        } else {
            this.customUisPrimeMessage = list;
        }
        if ((i14 & 32) == 0) {
            this.clickstreamAnalytics = null;
        } else {
            this.clickstreamAnalytics = sDUIClickstreamAnalytics;
        }
    }

    public static /* synthetic */ SDUIAnalytics copy$default(SDUIAnalytics sDUIAnalytics, String str, String str2, SDUIEventType sDUIEventType, String str3, List list, SDUIClickstreamAnalytics sDUIClickstreamAnalytics, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = sDUIAnalytics.link;
        }
        if ((i14 & 2) != 0) {
            str2 = sDUIAnalytics.refId;
        }
        if ((i14 & 4) != 0) {
            sDUIEventType = sDUIAnalytics.eventType;
        }
        if ((i14 & 8) != 0) {
            str3 = sDUIAnalytics.eVar12;
        }
        if ((i14 & 16) != 0) {
            list = sDUIAnalytics.customUisPrimeMessage;
        }
        if ((i14 & 32) != 0) {
            sDUIClickstreamAnalytics = sDUIAnalytics.clickstreamAnalytics;
        }
        List list2 = list;
        SDUIClickstreamAnalytics sDUIClickstreamAnalytics2 = sDUIClickstreamAnalytics;
        return sDUIAnalytics.copy(str, str2, sDUIEventType, str3, list2, sDUIClickstreamAnalytics2);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUIAnalytics self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        InterfaceC56343d<Object>[] interfaceC56343dArr = $childSerializers;
        output.mo196984w(serialDesc, 0, self.link);
        output.mo196984w(serialDesc, 1, self.refId);
        if (output.mo196960F(serialDesc, 2) || self.eventType != SDUIEventType.CLICK) {
            output.mo196976o(serialDesc, 2, interfaceC56343dArr[2], self.eventType);
        }
        if (output.mo196960F(serialDesc, 3) || self.eVar12 != null) {
            output.mo196987z(serialDesc, 3, C66302x2.f265857a, self.eVar12);
        }
        if (output.mo196960F(serialDesc, 4) || self.customUisPrimeMessage != null) {
            output.mo196987z(serialDesc, 4, interfaceC56343dArr[4], self.customUisPrimeMessage);
        }
        if (!output.mo196960F(serialDesc, 5) && self.clickstreamAnalytics == null) {
            return;
        }
        output.mo196987z(serialDesc, 5, SDUIClickstreamAnalytics$$serializer.INSTANCE, self.clickstreamAnalytics);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getLink() {
        return this.link;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getRefId() {
        return this.refId;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final SDUIEventType getEventType() {
        return this.eventType;
    }

    /* renamed from: component4, reason: from getter */
    public final String getEVar12() {
        return this.eVar12;
    }

    public final List<Pair<String, String>> component5() {
        return this.customUisPrimeMessage;
    }

    /* renamed from: component6, reason: from getter */
    public final SDUIClickstreamAnalytics getClickstreamAnalytics() {
        return this.clickstreamAnalytics;
    }

    @NotNull
    public final SDUIAnalytics copy(@NotNull String link, @NotNull String refId, @NotNull SDUIEventType eventType, String eVar12, List<Pair<String, String>> customUisPrimeMessage, SDUIClickstreamAnalytics clickstreamAnalytics) {
        Intrinsics.checkNotNullParameter(link, "link");
        Intrinsics.checkNotNullParameter(refId, "refId");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        return new SDUIAnalytics(link, refId, eventType, eVar12, customUisPrimeMessage, clickstreamAnalytics);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUIAnalytics)) {
            return false;
        }
        SDUIAnalytics sDUIAnalytics = (SDUIAnalytics) other;
        return Intrinsics.m123810e(this.link, sDUIAnalytics.link) && Intrinsics.m123810e(this.refId, sDUIAnalytics.refId) && this.eventType == sDUIAnalytics.eventType && Intrinsics.m123810e(this.eVar12, sDUIAnalytics.eVar12) && Intrinsics.m123810e(this.customUisPrimeMessage, sDUIAnalytics.customUisPrimeMessage) && Intrinsics.m123810e(this.clickstreamAnalytics, sDUIAnalytics.clickstreamAnalytics);
    }

    public final SDUIClickstreamAnalytics getClickstreamAnalytics() {
        return this.clickstreamAnalytics;
    }

    public final List<Pair<String, String>> getCustomUisPrimeMessage() {
        return this.customUisPrimeMessage;
    }

    public final String getEVar12() {
        return this.eVar12;
    }

    @NotNull
    public final SDUIEventType getEventType() {
        return this.eventType;
    }

    @NotNull
    public final String getLink() {
        return this.link;
    }

    @NotNull
    public final String getRefId() {
        return this.refId;
    }

    public int hashCode() {
        int iHashCode = ((((this.link.hashCode() * 31) + this.refId.hashCode()) * 31) + this.eventType.hashCode()) * 31;
        String str = this.eVar12;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<Pair<String, String>> list = this.customUisPrimeMessage;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        SDUIClickstreamAnalytics sDUIClickstreamAnalytics = this.clickstreamAnalytics;
        return iHashCode3 + (sDUIClickstreamAnalytics != null ? sDUIClickstreamAnalytics.hashCode() : 0);
    }

    public final void setClickstreamAnalytics(SDUIClickstreamAnalytics sDUIClickstreamAnalytics) {
        this.clickstreamAnalytics = sDUIClickstreamAnalytics;
    }

    @NotNull
    public String toString() {
        return "SDUIAnalytics(link=" + this.link + ", refId=" + this.refId + ", eventType=" + this.eventType + ", eVar12=" + this.eVar12 + ", customUisPrimeMessage=" + this.customUisPrimeMessage + ", clickstreamAnalytics=" + this.clickstreamAnalytics + ")";
    }

    public SDUIAnalytics(@NotNull String link, @NotNull String refId, @NotNull SDUIEventType eventType, String str, List<Pair<String, String>> list, SDUIClickstreamAnalytics sDUIClickstreamAnalytics) {
        Intrinsics.checkNotNullParameter(link, "link");
        Intrinsics.checkNotNullParameter(refId, "refId");
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        this.link = link;
        this.refId = refId;
        this.eventType = eventType;
        this.eVar12 = str;
        this.customUisPrimeMessage = list;
        this.clickstreamAnalytics = sDUIClickstreamAnalytics;
    }

    public /* synthetic */ SDUIAnalytics(String str, String str2, SDUIEventType sDUIEventType, String str3, List list, SDUIClickstreamAnalytics sDUIClickstreamAnalytics, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, (i14 & 4) != 0 ? SDUIEventType.CLICK : sDUIEventType, (i14 & 8) != 0 ? null : str3, (i14 & 16) != 0 ? null : list, (i14 & 32) != 0 ? null : sDUIClickstreamAnalytics);
    }
}
