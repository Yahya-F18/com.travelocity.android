package ke;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClickstreamAnalytics.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001:\u0005\u0015\u0013\u001b\u0017\u0019B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Lke/c;", "Lma/m0;", "Lke/c$a;", "event", "Lke/c$d;", "payload", "<init>", "(Lke/c$a;Lke/c$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lke/c$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lke/c$a;", "e", "Lke/c$d;", "b", "()Lke/c$d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ke.c, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class ClickstreamAnalytics implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final Event event;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Payload payload;

    /* compiled from: ClickstreamAnalytics.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0017\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0018\u0010\u000b¨\u0006\u0019"}, m122960d2 = {"Lke/c$a;", "", "", "clickstreamTraceId", "eventCategory", "eventName", ProductTemplateFailureEventKeys.EVENT_TYPE, ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ke.c$a, reason: from toString */
    public static final /* data */ class Event {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String clickstreamTraceId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String eventCategory;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String eventName;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String eventType;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String eventVersion;

        public Event(String str, @NotNull String eventCategory, @NotNull String eventName, @NotNull String eventType, @NotNull String eventVersion) {
            Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            Intrinsics.checkNotNullParameter(eventVersion, "eventVersion");
            this.clickstreamTraceId = str;
            this.eventCategory = eventCategory;
            this.eventName = eventName;
            this.eventType = eventType;
            this.eventVersion = eventVersion;
        }

        /* renamed from: a, reason: from getter */
        public final String getClickstreamTraceId() {
            return this.clickstreamTraceId;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getEventCategory() {
            return this.eventCategory;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getEventName() {
            return this.eventName;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getEventType() {
            return this.eventType;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String getEventVersion() {
            return this.eventVersion;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Event)) {
                return false;
            }
            Event event = (Event) other;
            return Intrinsics.m123810e(this.clickstreamTraceId, event.clickstreamTraceId) && Intrinsics.m123810e(this.eventCategory, event.eventCategory) && Intrinsics.m123810e(this.eventName, event.eventName) && Intrinsics.m123810e(this.eventType, event.eventType) && Intrinsics.m123810e(this.eventVersion, event.eventVersion);
        }

        public int hashCode() {
            String str = this.clickstreamTraceId;
            return ((((((((str == null ? 0 : str.hashCode()) * 31) + this.eventCategory.hashCode()) * 31) + this.eventName.hashCode()) * 31) + this.eventType.hashCode()) * 31) + this.eventVersion.hashCode();
        }

        @NotNull
        public String toString() {
            return "Event(clickstreamTraceId=" + this.clickstreamTraceId + ", eventCategory=" + this.eventCategory + ", eventName=" + this.eventName + ", eventType=" + this.eventType + ", eventVersion=" + this.eventVersion + ")";
        }
    }

    /* compiled from: ClickstreamAnalytics.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lke/c$b;", "", "", "pageName", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ke.c$b, reason: from toString */
    public static final /* data */ class OnCheckinCheckoutInstructions {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String pageName;

        public OnCheckinCheckoutInstructions(@NotNull String pageName) {
            Intrinsics.checkNotNullParameter(pageName, "pageName");
            this.pageName = pageName;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getPageName() {
            return this.pageName;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnCheckinCheckoutInstructions) && Intrinsics.m123810e(this.pageName, ((OnCheckinCheckoutInstructions) other).pageName);
        }

        public int hashCode() {
            return this.pageName.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnCheckinCheckoutInstructions(pageName=" + this.pageName + ")";
        }
    }

    /* compiled from: ClickstreamAnalytics.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\u000bR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lke/c$c;", "", "", "title", "responseId", "", "Lke/c$e;", "recommendations", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ljava/util/List;", "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ke.c$c, reason: from toString */
    public static final /* data */ class OnTripRecommendationModule {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String title;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String responseId;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Recommendation> recommendations;

        public OnTripRecommendationModule(@NotNull String title, @NotNull String responseId, @NotNull List<Recommendation> recommendations) {
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(responseId, "responseId");
            Intrinsics.checkNotNullParameter(recommendations, "recommendations");
            this.title = title;
            this.responseId = responseId;
            this.recommendations = recommendations;
        }

        @NotNull
        /* renamed from: a */
        public final List<Recommendation> m120522a() {
            return this.recommendations;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getResponseId() {
            return this.responseId;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnTripRecommendationModule)) {
                return false;
            }
            OnTripRecommendationModule onTripRecommendationModule = (OnTripRecommendationModule) other;
            return Intrinsics.m123810e(this.title, onTripRecommendationModule.title) && Intrinsics.m123810e(this.responseId, onTripRecommendationModule.responseId) && Intrinsics.m123810e(this.recommendations, onTripRecommendationModule.recommendations);
        }

        public int hashCode() {
            return (((this.title.hashCode() * 31) + this.responseId.hashCode()) * 31) + this.recommendations.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnTripRecommendationModule(title=" + this.title + ", responseId=" + this.responseId + ", recommendations=" + this.recommendations + ")";
        }
    }

    /* compiled from: ClickstreamAnalytics.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lke/c$d;", "", "", "__typename", "Lke/c$c;", "onTripRecommendationModule", "Lke/c$b;", "onCheckinCheckoutInstructions", "<init>", "(Ljava/lang/String;Lke/c$c;Lke/c$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lke/c$c;", "()Lke/c$c;", "Lke/c$b;", "()Lke/c$b;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ke.c$d, reason: from toString */
    public static final /* data */ class Payload {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnTripRecommendationModule onTripRecommendationModule;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final OnCheckinCheckoutInstructions onCheckinCheckoutInstructions;

        public Payload(@NotNull String __typename, OnTripRecommendationModule onTripRecommendationModule, OnCheckinCheckoutInstructions onCheckinCheckoutInstructions) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onTripRecommendationModule = onTripRecommendationModule;
            this.onCheckinCheckoutInstructions = onCheckinCheckoutInstructions;
        }

        /* renamed from: a, reason: from getter */
        public final OnCheckinCheckoutInstructions getOnCheckinCheckoutInstructions() {
            return this.onCheckinCheckoutInstructions;
        }

        /* renamed from: b, reason: from getter */
        public final OnTripRecommendationModule getOnTripRecommendationModule() {
            return this.onTripRecommendationModule;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Payload)) {
                return false;
            }
            Payload payload = (Payload) other;
            return Intrinsics.m123810e(this.__typename, payload.__typename) && Intrinsics.m123810e(this.onTripRecommendationModule, payload.onTripRecommendationModule) && Intrinsics.m123810e(this.onCheckinCheckoutInstructions, payload.onCheckinCheckoutInstructions);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnTripRecommendationModule onTripRecommendationModule = this.onTripRecommendationModule;
            int iHashCode2 = (iHashCode + (onTripRecommendationModule == null ? 0 : onTripRecommendationModule.hashCode())) * 31;
            OnCheckinCheckoutInstructions onCheckinCheckoutInstructions = this.onCheckinCheckoutInstructions;
            return iHashCode2 + (onCheckinCheckoutInstructions != null ? onCheckinCheckoutInstructions.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Payload(__typename=" + this.__typename + ", onTripRecommendationModule=" + this.onTripRecommendationModule + ", onCheckinCheckoutInstructions=" + this.onCheckinCheckoutInstructions + ")";
        }
    }

    /* compiled from: ClickstreamAnalytics.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0016\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0018\u0010\u000bR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0017\u0010\u000b¨\u0006\u0019"}, m122960d2 = {"Lke/c$e;", "", "", "id", "position", "priceDisplayed", "currencyCode", "name", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ke.c$e, reason: from toString */
    public static final /* data */ class Recommendation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String position;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String priceDisplayed;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String currencyCode;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String name;

        public Recommendation(@NotNull String id4, String str, @NotNull String priceDisplayed, String str2, String str3) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(priceDisplayed, "priceDisplayed");
            this.id = id4;
            this.position = str;
            this.priceDisplayed = priceDisplayed;
            this.currencyCode = str2;
            this.name = str3;
        }

        /* renamed from: a, reason: from getter */
        public final String getCurrencyCode() {
            return this.currencyCode;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: c, reason: from getter */
        public final String getName() {
            return this.name;
        }

        /* renamed from: d, reason: from getter */
        public final String getPosition() {
            return this.position;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String getPriceDisplayed() {
            return this.priceDisplayed;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Recommendation)) {
                return false;
            }
            Recommendation recommendation = (Recommendation) other;
            return Intrinsics.m123810e(this.id, recommendation.id) && Intrinsics.m123810e(this.position, recommendation.position) && Intrinsics.m123810e(this.priceDisplayed, recommendation.priceDisplayed) && Intrinsics.m123810e(this.currencyCode, recommendation.currencyCode) && Intrinsics.m123810e(this.name, recommendation.name);
        }

        public int hashCode() {
            int iHashCode = this.id.hashCode() * 31;
            String str = this.position;
            int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.priceDisplayed.hashCode()) * 31;
            String str2 = this.currencyCode;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.name;
            return iHashCode3 + (str3 != null ? str3.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Recommendation(id=" + this.id + ", position=" + this.position + ", priceDisplayed=" + this.priceDisplayed + ", currencyCode=" + this.currencyCode + ", name=" + this.name + ")";
        }
    }

    public ClickstreamAnalytics(@NotNull Event event, @NotNull Payload payload) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(payload, "payload");
        this.event = event;
        this.payload = payload;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final Event getEvent() {
        return this.event;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Payload getPayload() {
        return this.payload;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ClickstreamAnalytics)) {
            return false;
        }
        ClickstreamAnalytics clickstreamAnalytics = (ClickstreamAnalytics) other;
        return Intrinsics.m123810e(this.event, clickstreamAnalytics.event) && Intrinsics.m123810e(this.payload, clickstreamAnalytics.payload);
    }

    public int hashCode() {
        return (this.event.hashCode() * 31) + this.payload.hashCode();
    }

    @NotNull
    public String toString() {
        return "ClickstreamAnalytics(event=" + this.event + ", payload=" + this.payload + ")";
    }
}
