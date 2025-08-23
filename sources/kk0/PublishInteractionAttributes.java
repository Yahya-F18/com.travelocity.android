package kk0;

import com.expedia.bookings.apollographql.type.InteractionEventName;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PublishInteractionAttributes.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u001c\u0010\rR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001b\u0010\rR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0015\u0010\rR\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u0016\u001a\u0004\b\u001d\u0010\r¨\u0006\u001e"}, m122960d2 = {"Lkk0/c;", "", "", "sessionId", "Lcom/expedia/bookings/apollographql/type/InteractionEventName;", "eventName", "pageLocation", "orderId", "errorToken", "tripId", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/type/InteractionEventName;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "e", "b", "Lcom/expedia/bookings/apollographql/type/InteractionEventName;", "()Lcom/expedia/bookings/apollographql/type/InteractionEventName;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", PhoneLaunchActivity.TAG, "checkout_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kk0.c, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class PublishInteractionAttributes {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String sessionId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final InteractionEventName eventName;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final String pageLocation;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String orderId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String errorToken;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String tripId;

    public PublishInteractionAttributes(@NotNull String sessionId, @NotNull InteractionEventName eventName, @NotNull String pageLocation, String str, String str2, String str3) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Intrinsics.checkNotNullParameter(pageLocation, "pageLocation");
        this.sessionId = sessionId;
        this.eventName = eventName;
        this.pageLocation = pageLocation;
        this.orderId = str;
        this.errorToken = str2;
        this.tripId = str3;
    }

    /* renamed from: a, reason: from getter */
    public final String getErrorToken() {
        return this.errorToken;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final InteractionEventName getEventName() {
        return this.eventName;
    }

    /* renamed from: c, reason: from getter */
    public final String getOrderId() {
        return this.orderId;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getPageLocation() {
        return this.pageLocation;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getSessionId() {
        return this.sessionId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PublishInteractionAttributes)) {
            return false;
        }
        PublishInteractionAttributes publishInteractionAttributes = (PublishInteractionAttributes) other;
        return Intrinsics.m123810e(this.sessionId, publishInteractionAttributes.sessionId) && this.eventName == publishInteractionAttributes.eventName && Intrinsics.m123810e(this.pageLocation, publishInteractionAttributes.pageLocation) && Intrinsics.m123810e(this.orderId, publishInteractionAttributes.orderId) && Intrinsics.m123810e(this.errorToken, publishInteractionAttributes.errorToken) && Intrinsics.m123810e(this.tripId, publishInteractionAttributes.tripId);
    }

    /* renamed from: f, reason: from getter */
    public final String getTripId() {
        return this.tripId;
    }

    public int hashCode() {
        int iHashCode = ((((this.sessionId.hashCode() * 31) + this.eventName.hashCode()) * 31) + this.pageLocation.hashCode()) * 31;
        String str = this.orderId;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.errorToken;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.tripId;
        return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PublishInteractionAttributes(sessionId=" + this.sessionId + ", eventName=" + this.eventName + ", pageLocation=" + this.pageLocation + ", orderId=" + this.orderId + ", errorToken=" + this.errorToken + ", tripId=" + this.tripId + ")";
    }

    public /* synthetic */ PublishInteractionAttributes(String str, InteractionEventName interactionEventName, String str2, String str3, String str4, String str5, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, interactionEventName, str2, (i14 & 8) != 0 ? null : str3, (i14 & 16) != 0 ? null : str4, (i14 & 32) != 0 ? null : str5);
    }
}
