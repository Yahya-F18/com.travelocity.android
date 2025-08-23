package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.s05;
import org.jetbrains.annotations.NotNull;

/* compiled from: VacAnalyticsFragment.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001:\u0004\u001c\u0018#'B7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b\u0018\u0010 R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u0006)"}, m122960d2 = {"Lre/pf0;", "Lma/m0;", "", "__typename", "Lre/pf0$b;", "onVirtualAgentControlInteractionAnalyticEvent", "Lre/pf0$d;", "onVirtualAgentControlPageViewAnalyticEvent", "Lre/pf0$a;", "onVirtualAgentControlImpressionAnalyticEvent", "Lre/pf0$c;", "onVirtualAgentControlOutcomeAnalyticEvent", "<init>", "(Ljava/lang/String;Lre/pf0$b;Lre/pf0$d;Lre/pf0$a;Lre/pf0$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Lre/pf0$b;", "b", "()Lre/pf0$b;", PhoneLaunchActivity.TAG, "Lre/pf0$d;", "()Lre/pf0$d;", "g", "Lre/pf0$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lre/pf0$a;", "h", "Lre/pf0$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lre/pf0$c;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.pf0, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class VacAnalyticsFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final OnVirtualAgentControlInteractionAnalyticEvent onVirtualAgentControlInteractionAnalyticEvent;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final OnVirtualAgentControlPageViewAnalyticEvent onVirtualAgentControlPageViewAnalyticEvent;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final OnVirtualAgentControlImpressionAnalyticEvent onVirtualAgentControlImpressionAnalyticEvent;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final OnVirtualAgentControlOutcomeAnalyticEvent onVirtualAgentControlOutcomeAnalyticEvent;

    /* compiled from: VacAnalyticsFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, m122960d2 = {"Lre/pf0$a;", "", "", "eventName", ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, "payload", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.pf0$a, reason: from toString */
    public static final /* data */ class OnVirtualAgentControlImpressionAnalyticEvent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String eventName;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String eventVersion;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String payload;

        public OnVirtualAgentControlImpressionAnalyticEvent(@NotNull String eventName, @NotNull String eventVersion, @NotNull String payload) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            Intrinsics.checkNotNullParameter(eventVersion, "eventVersion");
            Intrinsics.checkNotNullParameter(payload, "payload");
            this.eventName = eventName;
            this.eventVersion = eventVersion;
            this.payload = payload;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getEventName() {
            return this.eventName;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getEventVersion() {
            return this.eventVersion;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getPayload() {
            return this.payload;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnVirtualAgentControlImpressionAnalyticEvent)) {
                return false;
            }
            OnVirtualAgentControlImpressionAnalyticEvent onVirtualAgentControlImpressionAnalyticEvent = (OnVirtualAgentControlImpressionAnalyticEvent) other;
            return Intrinsics.m123810e(this.eventName, onVirtualAgentControlImpressionAnalyticEvent.eventName) && Intrinsics.m123810e(this.eventVersion, onVirtualAgentControlImpressionAnalyticEvent.eventVersion) && Intrinsics.m123810e(this.payload, onVirtualAgentControlImpressionAnalyticEvent.payload);
        }

        public int hashCode() {
            return (((this.eventName.hashCode() * 31) + this.eventVersion.hashCode()) * 31) + this.payload.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnVirtualAgentControlImpressionAnalyticEvent(eventName=" + this.eventName + ", eventVersion=" + this.eventVersion + ", payload=" + this.payload + ")";
        }
    }

    /* compiled from: VacAnalyticsFragment.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lre/pf0$b;", "", "", "eventName", ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, "payload", "Lmd0/s05;", "subType", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lmd0/s05;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lmd0/s05;", "()Lmd0/s05;", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.pf0$b, reason: from toString */
    public static final /* data */ class OnVirtualAgentControlInteractionAnalyticEvent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String eventName;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String eventVersion;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String payload;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final s05 subType;

        public OnVirtualAgentControlInteractionAnalyticEvent(@NotNull String eventName, @NotNull String eventVersion, @NotNull String payload, s05 s05Var) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            Intrinsics.checkNotNullParameter(eventVersion, "eventVersion");
            Intrinsics.checkNotNullParameter(payload, "payload");
            this.eventName = eventName;
            this.eventVersion = eventVersion;
            this.payload = payload;
            this.subType = s05Var;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getEventName() {
            return this.eventName;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getEventVersion() {
            return this.eventVersion;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getPayload() {
            return this.payload;
        }

        /* renamed from: d, reason: from getter */
        public final s05 getSubType() {
            return this.subType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnVirtualAgentControlInteractionAnalyticEvent)) {
                return false;
            }
            OnVirtualAgentControlInteractionAnalyticEvent onVirtualAgentControlInteractionAnalyticEvent = (OnVirtualAgentControlInteractionAnalyticEvent) other;
            return Intrinsics.m123810e(this.eventName, onVirtualAgentControlInteractionAnalyticEvent.eventName) && Intrinsics.m123810e(this.eventVersion, onVirtualAgentControlInteractionAnalyticEvent.eventVersion) && Intrinsics.m123810e(this.payload, onVirtualAgentControlInteractionAnalyticEvent.payload) && this.subType == onVirtualAgentControlInteractionAnalyticEvent.subType;
        }

        public int hashCode() {
            int iHashCode = ((((this.eventName.hashCode() * 31) + this.eventVersion.hashCode()) * 31) + this.payload.hashCode()) * 31;
            s05 s05Var = this.subType;
            return iHashCode + (s05Var == null ? 0 : s05Var.hashCode());
        }

        @NotNull
        public String toString() {
            return "OnVirtualAgentControlInteractionAnalyticEvent(eventName=" + this.eventName + ", eventVersion=" + this.eventVersion + ", payload=" + this.payload + ", subType=" + this.subType + ")";
        }
    }

    /* compiled from: VacAnalyticsFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, m122960d2 = {"Lre/pf0$c;", "", "", "eventName", ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, "payload", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.pf0$c, reason: from toString */
    public static final /* data */ class OnVirtualAgentControlOutcomeAnalyticEvent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String eventName;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String eventVersion;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String payload;

        public OnVirtualAgentControlOutcomeAnalyticEvent(@NotNull String eventName, @NotNull String eventVersion, @NotNull String payload) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            Intrinsics.checkNotNullParameter(eventVersion, "eventVersion");
            Intrinsics.checkNotNullParameter(payload, "payload");
            this.eventName = eventName;
            this.eventVersion = eventVersion;
            this.payload = payload;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getEventName() {
            return this.eventName;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getEventVersion() {
            return this.eventVersion;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getPayload() {
            return this.payload;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnVirtualAgentControlOutcomeAnalyticEvent)) {
                return false;
            }
            OnVirtualAgentControlOutcomeAnalyticEvent onVirtualAgentControlOutcomeAnalyticEvent = (OnVirtualAgentControlOutcomeAnalyticEvent) other;
            return Intrinsics.m123810e(this.eventName, onVirtualAgentControlOutcomeAnalyticEvent.eventName) && Intrinsics.m123810e(this.eventVersion, onVirtualAgentControlOutcomeAnalyticEvent.eventVersion) && Intrinsics.m123810e(this.payload, onVirtualAgentControlOutcomeAnalyticEvent.payload);
        }

        public int hashCode() {
            return (((this.eventName.hashCode() * 31) + this.eventVersion.hashCode()) * 31) + this.payload.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnVirtualAgentControlOutcomeAnalyticEvent(eventName=" + this.eventName + ", eventVersion=" + this.eventVersion + ", payload=" + this.payload + ")";
        }
    }

    /* compiled from: VacAnalyticsFragment.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, m122960d2 = {"Lre/pf0$d;", "", "", "eventName", ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, "payload", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.pf0$d, reason: from toString */
    public static final /* data */ class OnVirtualAgentControlPageViewAnalyticEvent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String eventName;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String eventVersion;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String payload;

        public OnVirtualAgentControlPageViewAnalyticEvent(@NotNull String eventName, @NotNull String eventVersion, @NotNull String payload) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            Intrinsics.checkNotNullParameter(eventVersion, "eventVersion");
            Intrinsics.checkNotNullParameter(payload, "payload");
            this.eventName = eventName;
            this.eventVersion = eventVersion;
            this.payload = payload;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getEventName() {
            return this.eventName;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getEventVersion() {
            return this.eventVersion;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getPayload() {
            return this.payload;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnVirtualAgentControlPageViewAnalyticEvent)) {
                return false;
            }
            OnVirtualAgentControlPageViewAnalyticEvent onVirtualAgentControlPageViewAnalyticEvent = (OnVirtualAgentControlPageViewAnalyticEvent) other;
            return Intrinsics.m123810e(this.eventName, onVirtualAgentControlPageViewAnalyticEvent.eventName) && Intrinsics.m123810e(this.eventVersion, onVirtualAgentControlPageViewAnalyticEvent.eventVersion) && Intrinsics.m123810e(this.payload, onVirtualAgentControlPageViewAnalyticEvent.payload);
        }

        public int hashCode() {
            return (((this.eventName.hashCode() * 31) + this.eventVersion.hashCode()) * 31) + this.payload.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnVirtualAgentControlPageViewAnalyticEvent(eventName=" + this.eventName + ", eventVersion=" + this.eventVersion + ", payload=" + this.payload + ")";
        }
    }

    public VacAnalyticsFragment(@NotNull String __typename, OnVirtualAgentControlInteractionAnalyticEvent onVirtualAgentControlInteractionAnalyticEvent, OnVirtualAgentControlPageViewAnalyticEvent onVirtualAgentControlPageViewAnalyticEvent, OnVirtualAgentControlImpressionAnalyticEvent onVirtualAgentControlImpressionAnalyticEvent, OnVirtualAgentControlOutcomeAnalyticEvent onVirtualAgentControlOutcomeAnalyticEvent) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.onVirtualAgentControlInteractionAnalyticEvent = onVirtualAgentControlInteractionAnalyticEvent;
        this.onVirtualAgentControlPageViewAnalyticEvent = onVirtualAgentControlPageViewAnalyticEvent;
        this.onVirtualAgentControlImpressionAnalyticEvent = onVirtualAgentControlImpressionAnalyticEvent;
        this.onVirtualAgentControlOutcomeAnalyticEvent = onVirtualAgentControlOutcomeAnalyticEvent;
    }

    /* renamed from: a, reason: from getter */
    public final OnVirtualAgentControlImpressionAnalyticEvent getOnVirtualAgentControlImpressionAnalyticEvent() {
        return this.onVirtualAgentControlImpressionAnalyticEvent;
    }

    /* renamed from: b, reason: from getter */
    public final OnVirtualAgentControlInteractionAnalyticEvent getOnVirtualAgentControlInteractionAnalyticEvent() {
        return this.onVirtualAgentControlInteractionAnalyticEvent;
    }

    /* renamed from: c, reason: from getter */
    public final OnVirtualAgentControlOutcomeAnalyticEvent getOnVirtualAgentControlOutcomeAnalyticEvent() {
        return this.onVirtualAgentControlOutcomeAnalyticEvent;
    }

    /* renamed from: d, reason: from getter */
    public final OnVirtualAgentControlPageViewAnalyticEvent getOnVirtualAgentControlPageViewAnalyticEvent() {
        return this.onVirtualAgentControlPageViewAnalyticEvent;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof VacAnalyticsFragment)) {
            return false;
        }
        VacAnalyticsFragment vacAnalyticsFragment = (VacAnalyticsFragment) other;
        return Intrinsics.m123810e(this.__typename, vacAnalyticsFragment.__typename) && Intrinsics.m123810e(this.onVirtualAgentControlInteractionAnalyticEvent, vacAnalyticsFragment.onVirtualAgentControlInteractionAnalyticEvent) && Intrinsics.m123810e(this.onVirtualAgentControlPageViewAnalyticEvent, vacAnalyticsFragment.onVirtualAgentControlPageViewAnalyticEvent) && Intrinsics.m123810e(this.onVirtualAgentControlImpressionAnalyticEvent, vacAnalyticsFragment.onVirtualAgentControlImpressionAnalyticEvent) && Intrinsics.m123810e(this.onVirtualAgentControlOutcomeAnalyticEvent, vacAnalyticsFragment.onVirtualAgentControlOutcomeAnalyticEvent);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        OnVirtualAgentControlInteractionAnalyticEvent onVirtualAgentControlInteractionAnalyticEvent = this.onVirtualAgentControlInteractionAnalyticEvent;
        int iHashCode2 = (iHashCode + (onVirtualAgentControlInteractionAnalyticEvent == null ? 0 : onVirtualAgentControlInteractionAnalyticEvent.hashCode())) * 31;
        OnVirtualAgentControlPageViewAnalyticEvent onVirtualAgentControlPageViewAnalyticEvent = this.onVirtualAgentControlPageViewAnalyticEvent;
        int iHashCode3 = (iHashCode2 + (onVirtualAgentControlPageViewAnalyticEvent == null ? 0 : onVirtualAgentControlPageViewAnalyticEvent.hashCode())) * 31;
        OnVirtualAgentControlImpressionAnalyticEvent onVirtualAgentControlImpressionAnalyticEvent = this.onVirtualAgentControlImpressionAnalyticEvent;
        int iHashCode4 = (iHashCode3 + (onVirtualAgentControlImpressionAnalyticEvent == null ? 0 : onVirtualAgentControlImpressionAnalyticEvent.hashCode())) * 31;
        OnVirtualAgentControlOutcomeAnalyticEvent onVirtualAgentControlOutcomeAnalyticEvent = this.onVirtualAgentControlOutcomeAnalyticEvent;
        return iHashCode4 + (onVirtualAgentControlOutcomeAnalyticEvent != null ? onVirtualAgentControlOutcomeAnalyticEvent.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "VacAnalyticsFragment(__typename=" + this.__typename + ", onVirtualAgentControlInteractionAnalyticEvent=" + this.onVirtualAgentControlInteractionAnalyticEvent + ", onVirtualAgentControlPageViewAnalyticEvent=" + this.onVirtualAgentControlPageViewAnalyticEvent + ", onVirtualAgentControlImpressionAnalyticEvent=" + this.onVirtualAgentControlImpressionAnalyticEvent + ", onVirtualAgentControlOutcomeAnalyticEvent=" + this.onVirtualAgentControlOutcomeAnalyticEvent + ")";
    }
}
