package com.expedia.bookings.data.sdui;

import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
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

/* compiled from: SDUIImpressionUISPrimeAnalytics.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u0000 *2\u00020\u0001:\u0002+*B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bB9\b\u0010\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\u0007\u0010\rJ'\u0010\u0016\u001a\u00020\u00132\u0006\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u001b\u0010\u001aJ.\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\u001e\u0010\u001aJ\u0010\u0010\u001f\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\"2\b\u0010!\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010%\u001a\u0004\b&\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010'\u001a\u0004\b(\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010'\u001a\u0004\b)\u0010\u001a¨\u0006,"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIImpressionUISPrimeAnalytics;", "", "Lcom/expedia/bookings/data/sdui/SDUIEventType;", ProductTemplateFailureEventKeys.EVENT_TYPE, "", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "<init>", "(Lcom/expedia/bookings/data/sdui/SDUIEventType;Ljava/lang/String;Ljava/lang/String;)V", "", "seen0", "Lrw3/s2;", "serializationConstructorMarker", "(ILcom/expedia/bookings/data/sdui/SDUIEventType;Ljava/lang/String;Ljava/lang/String;Lrw3/s2;)V", "self", "Lqw3/d;", "output", "Lpw3/f;", "serialDesc", "", "write$Self$ExpediaBookings_release", "(Lcom/expedia/bookings/data/sdui/SDUIImpressionUISPrimeAnalytics;Lqw3/d;Lpw3/f;)V", "write$Self", "component1", "()Lcom/expedia/bookings/data/sdui/SDUIEventType;", "component2", "()Ljava/lang/String;", "component3", "copy", "(Lcom/expedia/bookings/data/sdui/SDUIEventType;Ljava/lang/String;Ljava/lang/String;)Lcom/expedia/bookings/data/sdui/SDUIImpressionUISPrimeAnalytics;", "toString", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/data/sdui/SDUIEventType;", "getEventType", "Ljava/lang/String;", "getLinkName", "getReferrerId", "Companion", "$serializer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@InterfaceC56355p
/* loaded from: classes4.dex */
public final /* data */ class SDUIImpressionUISPrimeAnalytics {

    @NotNull
    private final SDUIEventType eventType;

    @NotNull
    private final String linkName;

    @NotNull
    private final String referrerId;

    /* renamed from: Companion, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    @JvmField
    @NotNull
    private static final InterfaceC56343d<Object>[] $childSerializers = {C66234j0.m207739b("com.expedia.bookings.data.sdui.SDUIEventType", SDUIEventType.values()), null, null};

    /* compiled from: SDUIImpressionUISPrimeAnalytics.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0013\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/data/sdui/SDUIImpressionUISPrimeAnalytics$Companion;", "", "<init>", "()V", "Lnw3/d;", "Lcom/expedia/bookings/data/sdui/SDUIImpressionUISPrimeAnalytics;", "serializer", "()Lnw3/d;", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final InterfaceC56343d<SDUIImpressionUISPrimeAnalytics> serializer() {
            return SDUIImpressionUISPrimeAnalytics$$serializer.INSTANCE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }
    }

    public /* synthetic */ SDUIImpressionUISPrimeAnalytics(int i14, SDUIEventType sDUIEventType, String str, String str2, C66281s2 c66281s2) {
        if (7 != (i14 & 7)) {
            C66206d2.m207664a(i14, 7, SDUIImpressionUISPrimeAnalytics$$serializer.INSTANCE.getDescriptor());
        }
        this.eventType = sDUIEventType;
        this.linkName = str;
        this.referrerId = str2;
    }

    public static /* synthetic */ SDUIImpressionUISPrimeAnalytics copy$default(SDUIImpressionUISPrimeAnalytics sDUIImpressionUISPrimeAnalytics, SDUIEventType sDUIEventType, String str, String str2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            sDUIEventType = sDUIImpressionUISPrimeAnalytics.eventType;
        }
        if ((i14 & 2) != 0) {
            str = sDUIImpressionUISPrimeAnalytics.linkName;
        }
        if ((i14 & 4) != 0) {
            str2 = sDUIImpressionUISPrimeAnalytics.referrerId;
        }
        return sDUIImpressionUISPrimeAnalytics.copy(sDUIEventType, str, str2);
    }

    @JvmStatic
    public static final /* synthetic */ void write$Self$ExpediaBookings_release(SDUIImpressionUISPrimeAnalytics self, InterfaceC63334d output, InterfaceC61517f serialDesc) {
        output.mo196976o(serialDesc, 0, $childSerializers[0], self.eventType);
        output.mo196984w(serialDesc, 1, self.linkName);
        output.mo196984w(serialDesc, 2, self.referrerId);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final SDUIEventType getEventType() {
        return this.eventType;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getLinkName() {
        return this.linkName;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final String getReferrerId() {
        return this.referrerId;
    }

    @NotNull
    public final SDUIImpressionUISPrimeAnalytics copy(@NotNull SDUIEventType eventType, @NotNull String linkName, @NotNull String referrerId) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(linkName, "linkName");
        Intrinsics.checkNotNullParameter(referrerId, "referrerId");
        return new SDUIImpressionUISPrimeAnalytics(eventType, linkName, referrerId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SDUIImpressionUISPrimeAnalytics)) {
            return false;
        }
        SDUIImpressionUISPrimeAnalytics sDUIImpressionUISPrimeAnalytics = (SDUIImpressionUISPrimeAnalytics) other;
        return this.eventType == sDUIImpressionUISPrimeAnalytics.eventType && Intrinsics.m123810e(this.linkName, sDUIImpressionUISPrimeAnalytics.linkName) && Intrinsics.m123810e(this.referrerId, sDUIImpressionUISPrimeAnalytics.referrerId);
    }

    @NotNull
    public final SDUIEventType getEventType() {
        return this.eventType;
    }

    @NotNull
    public final String getLinkName() {
        return this.linkName;
    }

    @NotNull
    public final String getReferrerId() {
        return this.referrerId;
    }

    public int hashCode() {
        return (((this.eventType.hashCode() * 31) + this.linkName.hashCode()) * 31) + this.referrerId.hashCode();
    }

    @NotNull
    public String toString() {
        return "SDUIImpressionUISPrimeAnalytics(eventType=" + this.eventType + ", linkName=" + this.linkName + ", referrerId=" + this.referrerId + ")";
    }

    public SDUIImpressionUISPrimeAnalytics(@NotNull SDUIEventType eventType, @NotNull String linkName, @NotNull String referrerId) {
        Intrinsics.checkNotNullParameter(eventType, "eventType");
        Intrinsics.checkNotNullParameter(linkName, "linkName");
        Intrinsics.checkNotNullParameter(referrerId, "referrerId");
        this.eventType = eventType;
        this.linkName = linkName;
        this.referrerId = referrerId;
    }
}
