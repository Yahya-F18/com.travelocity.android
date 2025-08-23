package lt;

import com.appsflyer.AppsFlyerProperties;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookingservicing.cancelBooking.flight.utils.CancelUrlParams;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: HelpArticleClickStreamAnalytics.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001:\b\u001a\u001e\"' \u0018\u001c$B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001fR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\u0018\u0010&¨\u0006("}, m122960d2 = {"Llt/p1;", "Lma/m0;", "Llt/p1$a;", "article", "Llt/p1$b;", "event", "Llt/p1$c;", "experience", "", "Llt/p1$h;", "workFlowList", "<init>", "(Llt/p1$a;Llt/p1$b;Llt/p1$c;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Llt/p1$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Llt/p1$a;", "e", "Llt/p1$b;", "b", "()Llt/p1$b;", PhoneLaunchActivity.TAG, "Llt/p1$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Llt/p1$c;", "g", "Ljava/util/List;", "()Ljava/util/List;", "h", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lt.p1, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class HelpArticleClickStreamAnalytics implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Article article;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Event event;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Experience experience;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<WorkFlowList> workFlowList;

    /* compiled from: HelpArticleClickStreamAnalytics.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llt/p1$a;", "", "", "__typename", "Llt/p1$f;", "onHelpArticleEventPayload", "<init>", "(Ljava/lang/String;Llt/p1$f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llt/p1$f;", "()Llt/p1$f;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lt.p1$a, reason: from toString */
    public static final /* data */ class Article {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnHelpArticleEventPayload onHelpArticleEventPayload;

        public Article(@NotNull String __typename, @NotNull OnHelpArticleEventPayload onHelpArticleEventPayload) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onHelpArticleEventPayload, "onHelpArticleEventPayload");
            this.__typename = __typename;
            this.onHelpArticleEventPayload = onHelpArticleEventPayload;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnHelpArticleEventPayload getOnHelpArticleEventPayload() {
            return this.onHelpArticleEventPayload;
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
            if (!(other instanceof Article)) {
                return false;
            }
            Article article = (Article) other;
            return Intrinsics.m123810e(this.__typename, article.__typename) && Intrinsics.m123810e(this.onHelpArticleEventPayload, article.onHelpArticleEventPayload);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onHelpArticleEventPayload.hashCode();
        }

        @NotNull
        public String toString() {
            return "Article(__typename=" + this.__typename + ", onHelpArticleEventPayload=" + this.onHelpArticleEventPayload + ")";
        }
    }

    /* compiled from: HelpArticleClickStreamAnalytics.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llt/p1$b;", "", "", "__typename", "Llt/p1$d;", "onEGClickstreamEvent", "<init>", "(Ljava/lang/String;Llt/p1$d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llt/p1$d;", "()Llt/p1$d;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lt.p1$b, reason: from toString */
    public static final /* data */ class Event {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnEGClickstreamEvent onEGClickstreamEvent;

        public Event(@NotNull String __typename, @NotNull OnEGClickstreamEvent onEGClickstreamEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onEGClickstreamEvent, "onEGClickstreamEvent");
            this.__typename = __typename;
            this.onEGClickstreamEvent = onEGClickstreamEvent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnEGClickstreamEvent getOnEGClickstreamEvent() {
            return this.onEGClickstreamEvent;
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
            if (!(other instanceof Event)) {
                return false;
            }
            Event event = (Event) other;
            return Intrinsics.m123810e(this.__typename, event.__typename) && Intrinsics.m123810e(this.onEGClickstreamEvent, event.onEGClickstreamEvent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onEGClickstreamEvent.hashCode();
        }

        @NotNull
        public String toString() {
            return "Event(__typename=" + this.__typename + ", onEGClickstreamEvent=" + this.onEGClickstreamEvent + ")";
        }
    }

    /* compiled from: HelpArticleClickStreamAnalytics.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llt/p1$c;", "", "", "__typename", "Llt/p1$e;", "onExperience", "<init>", "(Ljava/lang/String;Llt/p1$e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llt/p1$e;", "()Llt/p1$e;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lt.p1$c, reason: from toString */
    public static final /* data */ class Experience {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnExperience onExperience;

        public Experience(@NotNull String __typename, @NotNull OnExperience onExperience) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onExperience, "onExperience");
            this.__typename = __typename;
            this.onExperience = onExperience;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnExperience getOnExperience() {
            return this.onExperience;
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
            if (!(other instanceof Experience)) {
                return false;
            }
            Experience experience = (Experience) other;
            return Intrinsics.m123810e(this.__typename, experience.__typename) && Intrinsics.m123810e(this.onExperience, experience.onExperience);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onExperience.hashCode();
        }

        @NotNull
        public String toString() {
            return "Experience(__typename=" + this.__typename + ", onExperience=" + this.onExperience + ")";
        }
    }

    /* compiled from: HelpArticleClickStreamAnalytics.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0017\u0010\fR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0018\u0010\fR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0019\u0010\fR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001a\u0010\f¨\u0006\u001b"}, m122960d2 = {"Llt/p1$d;", "", "", "actionLocation", "clickstreamTraceId", "eventCategory", "eventName", ProductTemplateFailureEventKeys.EVENT_TYPE, ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lt.p1$d, reason: from toString */
    public static final /* data */ class OnEGClickstreamEvent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String actionLocation;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String clickstreamTraceId;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String eventCategory;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String eventName;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String eventType;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final String eventVersion;

        public OnEGClickstreamEvent(String str, String str2, @NotNull String eventCategory, @NotNull String eventName, @NotNull String eventType, @NotNull String eventVersion) {
            Intrinsics.checkNotNullParameter(eventCategory, "eventCategory");
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            Intrinsics.checkNotNullParameter(eventVersion, "eventVersion");
            this.actionLocation = str;
            this.clickstreamTraceId = str2;
            this.eventCategory = eventCategory;
            this.eventName = eventName;
            this.eventType = eventType;
            this.eventVersion = eventVersion;
        }

        /* renamed from: a, reason: from getter */
        public final String getActionLocation() {
            return this.actionLocation;
        }

        /* renamed from: b, reason: from getter */
        public final String getClickstreamTraceId() {
            return this.clickstreamTraceId;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getEventCategory() {
            return this.eventCategory;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getEventName() {
            return this.eventName;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String getEventType() {
            return this.eventType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnEGClickstreamEvent)) {
                return false;
            }
            OnEGClickstreamEvent onEGClickstreamEvent = (OnEGClickstreamEvent) other;
            return Intrinsics.m123810e(this.actionLocation, onEGClickstreamEvent.actionLocation) && Intrinsics.m123810e(this.clickstreamTraceId, onEGClickstreamEvent.clickstreamTraceId) && Intrinsics.m123810e(this.eventCategory, onEGClickstreamEvent.eventCategory) && Intrinsics.m123810e(this.eventName, onEGClickstreamEvent.eventName) && Intrinsics.m123810e(this.eventType, onEGClickstreamEvent.eventType) && Intrinsics.m123810e(this.eventVersion, onEGClickstreamEvent.eventVersion);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final String getEventVersion() {
            return this.eventVersion;
        }

        public int hashCode() {
            String str = this.actionLocation;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.clickstreamTraceId;
            return ((((((((iHashCode + (str2 != null ? str2.hashCode() : 0)) * 31) + this.eventCategory.hashCode()) * 31) + this.eventName.hashCode()) * 31) + this.eventType.hashCode()) * 31) + this.eventVersion.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnEGClickstreamEvent(actionLocation=" + this.actionLocation + ", clickstreamTraceId=" + this.clickstreamTraceId + ", eventCategory=" + this.eventCategory + ", eventName=" + this.eventName + ", eventType=" + this.eventType + ", eventVersion=" + this.eventVersion + ")";
        }
    }

    /* compiled from: HelpArticleClickStreamAnalytics.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0016\u0010\n¨\u0006\u0017"}, m122960d2 = {"Llt/p1$e;", "", "", "appName", Constants.APP_VERSION_COOKIE, "pageName", "pageNameDetailed", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lt.p1$e, reason: from toString */
    public static final /* data */ class OnExperience {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String appName;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String appVersion;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String pageName;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String pageNameDetailed;

        public OnExperience(@NotNull String appName, @NotNull String appVersion, @NotNull String pageName, @NotNull String pageNameDetailed) {
            Intrinsics.checkNotNullParameter(appName, "appName");
            Intrinsics.checkNotNullParameter(appVersion, "appVersion");
            Intrinsics.checkNotNullParameter(pageName, "pageName");
            Intrinsics.checkNotNullParameter(pageNameDetailed, "pageNameDetailed");
            this.appName = appName;
            this.appVersion = appVersion;
            this.pageName = pageName;
            this.pageNameDetailed = pageNameDetailed;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getAppName() {
            return this.appName;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getAppVersion() {
            return this.appVersion;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getPageName() {
            return this.pageName;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getPageNameDetailed() {
            return this.pageNameDetailed;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnExperience)) {
                return false;
            }
            OnExperience onExperience = (OnExperience) other;
            return Intrinsics.m123810e(this.appName, onExperience.appName) && Intrinsics.m123810e(this.appVersion, onExperience.appVersion) && Intrinsics.m123810e(this.pageName, onExperience.pageName) && Intrinsics.m123810e(this.pageNameDetailed, onExperience.pageNameDetailed);
        }

        public int hashCode() {
            return (((((this.appName.hashCode() * 31) + this.appVersion.hashCode()) * 31) + this.pageName.hashCode()) * 31) + this.pageNameDetailed.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnExperience(appName=" + this.appName + ", appVersion=" + this.appVersion + ", pageName=" + this.pageName + ", pageNameDetailed=" + this.pageNameDetailed + ")";
        }
    }

    /* compiled from: HelpArticleClickStreamAnalytics.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0015\u001a\u0004\b\u0016\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0015\u001a\u0004\b\u0017\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0015\u001a\u0004\b\u0018\u0010\fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0019\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0015\u001a\u0004\b\u001a\u0010\f¨\u0006\u001b"}, m122960d2 = {"Llt/p1$f;", "", "", "articleGroup", "articleLink", "articleLinkType", "articleName", "documentId", "searchTerm", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", PhoneLaunchActivity.TAG, "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lt.p1$f, reason: from toString */
    public static final /* data */ class OnHelpArticleEventPayload {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String articleGroup;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String articleLink;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String articleLinkType;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String articleName;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String documentId;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final String searchTerm;

        public OnHelpArticleEventPayload(String str, String str2, String str3, String str4, String str5, String str6) {
            this.articleGroup = str;
            this.articleLink = str2;
            this.articleLinkType = str3;
            this.articleName = str4;
            this.documentId = str5;
            this.searchTerm = str6;
        }

        /* renamed from: a, reason: from getter */
        public final String getArticleGroup() {
            return this.articleGroup;
        }

        /* renamed from: b, reason: from getter */
        public final String getArticleLink() {
            return this.articleLink;
        }

        /* renamed from: c, reason: from getter */
        public final String getArticleLinkType() {
            return this.articleLinkType;
        }

        /* renamed from: d, reason: from getter */
        public final String getArticleName() {
            return this.articleName;
        }

        /* renamed from: e, reason: from getter */
        public final String getDocumentId() {
            return this.documentId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnHelpArticleEventPayload)) {
                return false;
            }
            OnHelpArticleEventPayload onHelpArticleEventPayload = (OnHelpArticleEventPayload) other;
            return Intrinsics.m123810e(this.articleGroup, onHelpArticleEventPayload.articleGroup) && Intrinsics.m123810e(this.articleLink, onHelpArticleEventPayload.articleLink) && Intrinsics.m123810e(this.articleLinkType, onHelpArticleEventPayload.articleLinkType) && Intrinsics.m123810e(this.articleName, onHelpArticleEventPayload.articleName) && Intrinsics.m123810e(this.documentId, onHelpArticleEventPayload.documentId) && Intrinsics.m123810e(this.searchTerm, onHelpArticleEventPayload.searchTerm);
        }

        /* renamed from: f, reason: from getter */
        public final String getSearchTerm() {
            return this.searchTerm;
        }

        public int hashCode() {
            String str = this.articleGroup;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.articleLink;
            int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
            String str3 = this.articleLinkType;
            int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.articleName;
            int iHashCode4 = (iHashCode3 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.documentId;
            int iHashCode5 = (iHashCode4 + (str5 == null ? 0 : str5.hashCode())) * 31;
            String str6 = this.searchTerm;
            return iHashCode5 + (str6 != null ? str6.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnHelpArticleEventPayload(articleGroup=" + this.articleGroup + ", articleLink=" + this.articleLink + ", articleLinkType=" + this.articleLinkType + ", articleName=" + this.articleName + ", documentId=" + this.documentId + ", searchTerm=" + this.searchTerm + ")";
        }
    }

    /* compiled from: HelpArticleClickStreamAnalytics.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\u0007\u001a\u00020\u0002¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\u000bR\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0017\u0010\u000bR\u0017\u0010\u0007\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0014\u001a\u0004\b\u0018\u0010\u000b¨\u0006\u0019"}, m122960d2 = {"Llt/p1$g;", "", "", "automationStatus", AppsFlyerProperties.CHANNEL, CancelUrlParams.intent, "orderLineId", "product", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lt.p1$g, reason: from toString */
    public static final /* data */ class OnWorkFlowItem {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String automationStatus;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String channel;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String intent;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String orderLineId;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String product;

        public OnWorkFlowItem(@NotNull String automationStatus, @NotNull String channel, @NotNull String intent, @NotNull String orderLineId, @NotNull String product) {
            Intrinsics.checkNotNullParameter(automationStatus, "automationStatus");
            Intrinsics.checkNotNullParameter(channel, "channel");
            Intrinsics.checkNotNullParameter(intent, "intent");
            Intrinsics.checkNotNullParameter(orderLineId, "orderLineId");
            Intrinsics.checkNotNullParameter(product, "product");
            this.automationStatus = automationStatus;
            this.channel = channel;
            this.intent = intent;
            this.orderLineId = orderLineId;
            this.product = product;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getAutomationStatus() {
            return this.automationStatus;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getChannel() {
            return this.channel;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getIntent() {
            return this.intent;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getOrderLineId() {
            return this.orderLineId;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String getProduct() {
            return this.product;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnWorkFlowItem)) {
                return false;
            }
            OnWorkFlowItem onWorkFlowItem = (OnWorkFlowItem) other;
            return Intrinsics.m123810e(this.automationStatus, onWorkFlowItem.automationStatus) && Intrinsics.m123810e(this.channel, onWorkFlowItem.channel) && Intrinsics.m123810e(this.intent, onWorkFlowItem.intent) && Intrinsics.m123810e(this.orderLineId, onWorkFlowItem.orderLineId) && Intrinsics.m123810e(this.product, onWorkFlowItem.product);
        }

        public int hashCode() {
            return (((((((this.automationStatus.hashCode() * 31) + this.channel.hashCode()) * 31) + this.intent.hashCode()) * 31) + this.orderLineId.hashCode()) * 31) + this.product.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnWorkFlowItem(automationStatus=" + this.automationStatus + ", channel=" + this.channel + ", intent=" + this.intent + ", orderLineId=" + this.orderLineId + ", product=" + this.product + ")";
        }
    }

    /* compiled from: HelpArticleClickStreamAnalytics.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llt/p1$h;", "", "", "__typename", "Llt/p1$g;", "onWorkFlowItem", "<init>", "(Ljava/lang/String;Llt/p1$g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llt/p1$g;", "()Llt/p1$g;", "help-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lt.p1$h, reason: from toString */
    public static final /* data */ class WorkFlowList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnWorkFlowItem onWorkFlowItem;

        public WorkFlowList(@NotNull String __typename, @NotNull OnWorkFlowItem onWorkFlowItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onWorkFlowItem, "onWorkFlowItem");
            this.__typename = __typename;
            this.onWorkFlowItem = onWorkFlowItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnWorkFlowItem getOnWorkFlowItem() {
            return this.onWorkFlowItem;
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
            if (!(other instanceof WorkFlowList)) {
                return false;
            }
            WorkFlowList workFlowList = (WorkFlowList) other;
            return Intrinsics.m123810e(this.__typename, workFlowList.__typename) && Intrinsics.m123810e(this.onWorkFlowItem, workFlowList.onWorkFlowItem);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onWorkFlowItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "WorkFlowList(__typename=" + this.__typename + ", onWorkFlowItem=" + this.onWorkFlowItem + ")";
        }
    }

    public HelpArticleClickStreamAnalytics(Article article, @NotNull Event event, @NotNull Experience experience, @NotNull List<WorkFlowList> workFlowList) {
        Intrinsics.checkNotNullParameter(event, "event");
        Intrinsics.checkNotNullParameter(experience, "experience");
        Intrinsics.checkNotNullParameter(workFlowList, "workFlowList");
        this.article = article;
        this.event = event;
        this.experience = experience;
        this.workFlowList = workFlowList;
    }

    /* renamed from: a, reason: from getter */
    public final Article getArticle() {
        return this.article;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Event getEvent() {
        return this.event;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Experience getExperience() {
        return this.experience;
    }

    @NotNull
    /* renamed from: d */
    public final List<WorkFlowList> m142816d() {
        return this.workFlowList;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof HelpArticleClickStreamAnalytics)) {
            return false;
        }
        HelpArticleClickStreamAnalytics helpArticleClickStreamAnalytics = (HelpArticleClickStreamAnalytics) other;
        return Intrinsics.m123810e(this.article, helpArticleClickStreamAnalytics.article) && Intrinsics.m123810e(this.event, helpArticleClickStreamAnalytics.event) && Intrinsics.m123810e(this.experience, helpArticleClickStreamAnalytics.experience) && Intrinsics.m123810e(this.workFlowList, helpArticleClickStreamAnalytics.workFlowList);
    }

    public int hashCode() {
        Article article = this.article;
        return ((((((article == null ? 0 : article.hashCode()) * 31) + this.event.hashCode()) * 31) + this.experience.hashCode()) * 31) + this.workFlowList.hashCode();
    }

    @NotNull
    public String toString() {
        return "HelpArticleClickStreamAnalytics(article=" + this.article + ", event=" + this.event + ", experience=" + this.experience + ", workFlowList=" + this.workFlowList + ")";
    }
}
