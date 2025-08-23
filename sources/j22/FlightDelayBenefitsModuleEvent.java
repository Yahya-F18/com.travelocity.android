package j22;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightDelayBenefitsEvent.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0081\b\u0018\u00002\u00020\u0001B9\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0017\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0019\u0010\u000bR\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lj22/j0;", "", "", "flightRegistrationId", "orderId", "eventName", "", GrowthMobileProviderImpl.MESSAGE, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getFlightRegistrationId", "b", "getOrderId", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getEventName", "d", "Ljava/util/List;", "getMessage", "()Ljava/util/List;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: j22.j0, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightDelayBenefitsModuleEvent {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final String flightRegistrationId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String orderId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String eventName;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<String> message;

    public FlightDelayBenefitsModuleEvent(String str, String str2, @NotNull String eventName, List<String> list) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        this.flightRegistrationId = str;
        this.orderId = str2;
        this.eventName = eventName;
        this.message = list;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightDelayBenefitsModuleEvent)) {
            return false;
        }
        FlightDelayBenefitsModuleEvent flightDelayBenefitsModuleEvent = (FlightDelayBenefitsModuleEvent) other;
        return Intrinsics.m123810e(this.flightRegistrationId, flightDelayBenefitsModuleEvent.flightRegistrationId) && Intrinsics.m123810e(this.orderId, flightDelayBenefitsModuleEvent.orderId) && Intrinsics.m123810e(this.eventName, flightDelayBenefitsModuleEvent.eventName) && Intrinsics.m123810e(this.message, flightDelayBenefitsModuleEvent.message);
    }

    public int hashCode() {
        String str = this.flightRegistrationId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.orderId;
        int iHashCode2 = (((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.eventName.hashCode()) * 31;
        List<String> list = this.message;
        return iHashCode2 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightDelayBenefitsModuleEvent(flightRegistrationId=" + this.flightRegistrationId + ", orderId=" + this.orderId + ", eventName=" + this.eventName + ", message=" + this.message + ")";
    }
}
