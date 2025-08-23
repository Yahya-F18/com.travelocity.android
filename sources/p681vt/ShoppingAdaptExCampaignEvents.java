package p681vt;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShoppingAdaptExCampaignEvents.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u000b\u001eB/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ>\u0010\u000b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u0010\b\u0002\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00042\u0010\b\u0002\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004HÆ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u000eR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u0017\u0010\u001c¨\u0006\u001f"}, m122960d2 = {"Lvt/f;", "Lma/m0;", "", "campaignId", "", "Lvt/f$a;", "adaptExAttemptEvents", "Lvt/f$b;", "adaptExSuccessEvents", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Lvt/f;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", PhoneLaunchActivity.TAG, "b", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: vt.f, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class ShoppingAdaptExCampaignEvents implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String campaignId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<AdaptExAttemptEvent> adaptExAttemptEvents;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<AdaptExSuccessEvent> adaptExSuccessEvents;

    /* compiled from: ShoppingAdaptExCampaignEvents.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lvt/f$a;", "", "", "__typename", "Lvt/j;", "shoppingAdaptExEvent", "<init>", "(Ljava/lang/String;Lvt/j;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lvt/j;", "()Lvt/j;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vt.f$a, reason: from toString */
    public static final /* data */ class AdaptExAttemptEvent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingAdaptExEvent shoppingAdaptExEvent;

        public AdaptExAttemptEvent(@NotNull String __typename, @NotNull ShoppingAdaptExEvent shoppingAdaptExEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingAdaptExEvent, "shoppingAdaptExEvent");
            this.__typename = __typename;
            this.shoppingAdaptExEvent = shoppingAdaptExEvent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingAdaptExEvent getShoppingAdaptExEvent() {
            return this.shoppingAdaptExEvent;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AdaptExAttemptEvent)) {
                return false;
            }
            AdaptExAttemptEvent adaptExAttemptEvent = (AdaptExAttemptEvent) other;
            return Intrinsics.m123810e(this.__typename, adaptExAttemptEvent.__typename) && Intrinsics.m123810e(this.shoppingAdaptExEvent, adaptExAttemptEvent.shoppingAdaptExEvent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingAdaptExEvent.hashCode();
        }

        @NotNull
        public String toString() {
            return "AdaptExAttemptEvent(__typename=" + this.__typename + ", shoppingAdaptExEvent=" + this.shoppingAdaptExEvent + ")";
        }
    }

    /* compiled from: ShoppingAdaptExCampaignEvents.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lvt/f$b;", "", "", "__typename", "Lvt/j;", "shoppingAdaptExEvent", "<init>", "(Ljava/lang/String;Lvt/j;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lvt/j;", "()Lvt/j;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: vt.f$b, reason: from toString */
    public static final /* data */ class AdaptExSuccessEvent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingAdaptExEvent shoppingAdaptExEvent;

        public AdaptExSuccessEvent(@NotNull String __typename, @NotNull ShoppingAdaptExEvent shoppingAdaptExEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingAdaptExEvent, "shoppingAdaptExEvent");
            this.__typename = __typename;
            this.shoppingAdaptExEvent = shoppingAdaptExEvent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingAdaptExEvent getShoppingAdaptExEvent() {
            return this.shoppingAdaptExEvent;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AdaptExSuccessEvent)) {
                return false;
            }
            AdaptExSuccessEvent adaptExSuccessEvent = (AdaptExSuccessEvent) other;
            return Intrinsics.m123810e(this.__typename, adaptExSuccessEvent.__typename) && Intrinsics.m123810e(this.shoppingAdaptExEvent, adaptExSuccessEvent.shoppingAdaptExEvent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingAdaptExEvent.hashCode();
        }

        @NotNull
        public String toString() {
            return "AdaptExSuccessEvent(__typename=" + this.__typename + ", shoppingAdaptExEvent=" + this.shoppingAdaptExEvent + ")";
        }
    }

    public ShoppingAdaptExCampaignEvents(@NotNull String campaignId, List<AdaptExAttemptEvent> list, List<AdaptExSuccessEvent> list2) {
        Intrinsics.checkNotNullParameter(campaignId, "campaignId");
        this.campaignId = campaignId;
        this.adaptExAttemptEvents = list;
        this.adaptExSuccessEvents = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ ShoppingAdaptExCampaignEvents m246000b(ShoppingAdaptExCampaignEvents shoppingAdaptExCampaignEvents, String str, List list, List list2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = shoppingAdaptExCampaignEvents.campaignId;
        }
        if ((i14 & 2) != 0) {
            list = shoppingAdaptExCampaignEvents.adaptExAttemptEvents;
        }
        if ((i14 & 4) != 0) {
            list2 = shoppingAdaptExCampaignEvents.adaptExSuccessEvents;
        }
        return shoppingAdaptExCampaignEvents.m246001a(str, list, list2);
    }

    @NotNull
    /* renamed from: a */
    public final ShoppingAdaptExCampaignEvents m246001a(@NotNull String campaignId, List<AdaptExAttemptEvent> adaptExAttemptEvents, List<AdaptExSuccessEvent> adaptExSuccessEvents) {
        Intrinsics.checkNotNullParameter(campaignId, "campaignId");
        return new ShoppingAdaptExCampaignEvents(campaignId, adaptExAttemptEvents, adaptExSuccessEvents);
    }

    /* renamed from: c */
    public final List<AdaptExAttemptEvent> m246002c() {
        return this.adaptExAttemptEvents;
    }

    /* renamed from: d */
    public final List<AdaptExSuccessEvent> m246003d() {
        return this.adaptExSuccessEvents;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getCampaignId() {
        return this.campaignId;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShoppingAdaptExCampaignEvents)) {
            return false;
        }
        ShoppingAdaptExCampaignEvents shoppingAdaptExCampaignEvents = (ShoppingAdaptExCampaignEvents) other;
        return Intrinsics.m123810e(this.campaignId, shoppingAdaptExCampaignEvents.campaignId) && Intrinsics.m123810e(this.adaptExAttemptEvents, shoppingAdaptExCampaignEvents.adaptExAttemptEvents) && Intrinsics.m123810e(this.adaptExSuccessEvents, shoppingAdaptExCampaignEvents.adaptExSuccessEvents);
    }

    public int hashCode() {
        int iHashCode = this.campaignId.hashCode() * 31;
        List<AdaptExAttemptEvent> list = this.adaptExAttemptEvents;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<AdaptExSuccessEvent> list2 = this.adaptExSuccessEvents;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ShoppingAdaptExCampaignEvents(campaignId=" + this.campaignId + ", adaptExAttemptEvents=" + this.adaptExAttemptEvents + ", adaptExSuccessEvents=" + this.adaptExSuccessEvents + ")";
    }
}
