package p681vt;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.launch.template.TemplateOrderingUseCase;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShoppingAdaptExEvent.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B-\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0018\u001a\u0004\b\u001b\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0018\u001a\u0004\b\u0013\u0010\u000b¨\u0006\u001d"}, m122960d2 = {"Lvt/j;", "Lma/m0;", "", "banditDisplayed", "", "eventTarget", ProductTemplateFailureEventKeys.EVENT_TYPE, TemplateOrderingUseCase.CONFIG_PAYLOAD_ID, "<init>", "(Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/Boolean;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/Boolean;", "e", "Ljava/lang/String;", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vt.j, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class ShoppingAdaptExEvent implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Boolean banditDisplayed;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String eventTarget;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String eventType;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final String payloadId;

    public ShoppingAdaptExEvent(Boolean bool, String str, String str2, @NotNull String payloadId) {
        Intrinsics.checkNotNullParameter(payloadId, "payloadId");
        this.banditDisplayed = bool;
        this.eventTarget = str;
        this.eventType = str2;
        this.payloadId = payloadId;
    }

    /* renamed from: a, reason: from getter */
    public final Boolean getBanditDisplayed() {
        return this.banditDisplayed;
    }

    /* renamed from: b, reason: from getter */
    public final String getEventTarget() {
        return this.eventTarget;
    }

    /* renamed from: c, reason: from getter */
    public final String getEventType() {
        return this.eventType;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getPayloadId() {
        return this.payloadId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShoppingAdaptExEvent)) {
            return false;
        }
        ShoppingAdaptExEvent shoppingAdaptExEvent = (ShoppingAdaptExEvent) other;
        return Intrinsics.m123810e(this.banditDisplayed, shoppingAdaptExEvent.banditDisplayed) && Intrinsics.m123810e(this.eventTarget, shoppingAdaptExEvent.eventTarget) && Intrinsics.m123810e(this.eventType, shoppingAdaptExEvent.eventType) && Intrinsics.m123810e(this.payloadId, shoppingAdaptExEvent.payloadId);
    }

    public int hashCode() {
        Boolean bool = this.banditDisplayed;
        int iHashCode = (bool == null ? 0 : bool.hashCode()) * 31;
        String str = this.eventTarget;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.eventType;
        return ((iHashCode2 + (str2 != null ? str2.hashCode() : 0)) * 31) + this.payloadId.hashCode();
    }

    @NotNull
    public String toString() {
        return "ShoppingAdaptExEvent(banditDisplayed=" + this.banditDisplayed + ", eventTarget=" + this.eventTarget + ", eventType=" + this.eventType + ", payloadId=" + this.payloadId + ")";
    }
}
