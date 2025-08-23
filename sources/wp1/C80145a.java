package wp1;

import a61.Experience;
import a61.OnekeyTierBenefitsClosed;
import ag1.ViewLessActivitySelected;
import b61.OnekeyTierBenefitsOpened;
import bg1.ViewMoreActivitySelected;
import c61.OnekeyTripElementsClosed;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ClickstreamPayload;
import d61.OnekeyTripElementsPresented;
import e61.OnekeyTripElementsSelected;
import f61.OnekeyViewCashInfoSelected;
import g31.LoungePassesPresented;
import h31.LoungePassesSelected;
import he1.UserAccountRewardsViewed;
import i51.OnekeyCurrencyInfoPresented;
import ke.ClickstreamAnalyticsData;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import l51.OnekeyFaqSelected;
import m51.OnekeyMembersGetmoreSelected;
import n51.Event;
import n51.OnekeyPendingTripElementsInfoClosed;
import o51.OnekeyPendingTripElementsInfoPresented;
import org.jetbrains.annotations.NotNull;
import p479oj.ClickstreamAnalyticsDataFragment;
import p51.OnekeyPendingTripElementsPresented;
import q51.OnekeyPendingTripElementsSelected;
import r51.OnekeyRewardsActivitySelected;
import s51.OnekeyRewardsDetailsClosed;
import t51.OnekeyRewardsDetailsOpened;
import tz2.InterfaceC74589u;
import tz2.InterfaceC74590v;
import u51.OnekeyRewardsPastActivitySelected;
import yz2.EnumC86408b;
import yz2.SystemEvent;
import z51.OnekeyTermsApplySelected;

/* compiled from: ClickstreamAnalyticsManager.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\bÇ\u0002\u0018\u00002\u00020\u0001:\u0003\u0016\r\u0010B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J1\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\r\u0010\u000eJ1\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0010\u0010\u0011JI\u0010\u0016\u001a\u00020\f2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lwp1/a;", "", "<init>", "()V", "Lke/d;", "analytics", "Ltz2/v;", "tracking", "Ltz2/u;", "telemetry", "Lwp1/a$a;", "clientProvidedAttributes", "", "b", "(Lke/d;Ltz2/v;Ltz2/u;Lwp1/a$a;)V", "Loj/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Loj/a;Ltz2/v;Ltz2/u;Lwp1/a$a;)V", "", "payload", "eventName", ClickstreamPayload.JSON_PROPERTY_EVENT_VERSION, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ltz2/v;Ltz2/u;Ljava/lang/String;Ljava/lang/String;Lwp1/a$a;)V", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wp1.a */
/* loaded from: classes18.dex */
public final class C80145a {

    /* renamed from: a */
    @NotNull
    public static final C80145a f331080a = new C80145a();

    /* compiled from: ClickstreamAnalyticsManager.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lwp1/a$a;", "", "Lwp1/a$b;", "event", "Lwp1/a$c;", "experience", "<init>", "(Lwp1/a$b;Lwp1/a$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lwp1/a$b;", "()Lwp1/a$b;", "b", "Lwp1/a$c;", "()Lwp1/a$c;", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wp1.a$a, reason: from toString */
    public static final /* data */ class ClientProvidedAttributes {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final EventAttributes event;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final ExperienceAttributes experience;

        /* JADX WARN: Multi-variable type inference failed */
        public ClientProvidedAttributes() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        /* renamed from: a, reason: from getter */
        public final EventAttributes getEvent() {
            return this.event;
        }

        /* renamed from: b, reason: from getter */
        public final ExperienceAttributes getExperience() {
            return this.experience;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ClientProvidedAttributes)) {
                return false;
            }
            ClientProvidedAttributes clientProvidedAttributes = (ClientProvidedAttributes) other;
            return Intrinsics.m123810e(this.event, clientProvidedAttributes.event) && Intrinsics.m123810e(this.experience, clientProvidedAttributes.experience);
        }

        public int hashCode() {
            EventAttributes eventAttributes = this.event;
            int iHashCode = (eventAttributes == null ? 0 : eventAttributes.hashCode()) * 31;
            ExperienceAttributes experienceAttributes = this.experience;
            return iHashCode + (experienceAttributes != null ? experienceAttributes.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ClientProvidedAttributes(event=" + this.event + ", experience=" + this.experience + ")";
        }

        public ClientProvidedAttributes(EventAttributes eventAttributes, ExperienceAttributes experienceAttributes) {
            this.event = eventAttributes;
            this.experience = experienceAttributes;
        }

        public /* synthetic */ ClientProvidedAttributes(EventAttributes eventAttributes, ExperienceAttributes experienceAttributes, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : eventAttributes, (i14 & 2) != 0 ? null : experienceAttributes);
        }
    }

    /* compiled from: ClickstreamAnalyticsManager.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lwp1/a$b;", "", "", "eventCategory", "actionLocation", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wp1.a$b, reason: from toString */
    public static final /* data */ class EventAttributes {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String eventCategory;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String actionLocation;

        /* JADX WARN: Multi-variable type inference failed */
        public EventAttributes() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        /* renamed from: a, reason: from getter */
        public final String getActionLocation() {
            return this.actionLocation;
        }

        /* renamed from: b, reason: from getter */
        public final String getEventCategory() {
            return this.eventCategory;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EventAttributes)) {
                return false;
            }
            EventAttributes eventAttributes = (EventAttributes) other;
            return Intrinsics.m123810e(this.eventCategory, eventAttributes.eventCategory) && Intrinsics.m123810e(this.actionLocation, eventAttributes.actionLocation);
        }

        public int hashCode() {
            String str = this.eventCategory;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.actionLocation;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "EventAttributes(eventCategory=" + this.eventCategory + ", actionLocation=" + this.actionLocation + ")";
        }

        public EventAttributes(String str, String str2) {
            this.eventCategory = str;
            this.actionLocation = str2;
        }

        public /* synthetic */ EventAttributes(String str, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2);
        }
    }

    /* compiled from: ClickstreamAnalyticsManager.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lwp1/a$c;", "", "", "pageName", "pageNameDetailed", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wp1.a$c, reason: from toString */
    public static final /* data */ class ExperienceAttributes {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String pageName;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String pageNameDetailed;

        /* JADX WARN: Multi-variable type inference failed */
        public ExperienceAttributes() {
            this(null, 0 == true ? 1 : 0, 3, 0 == true ? 1 : 0);
        }

        /* renamed from: a, reason: from getter */
        public final String getPageName() {
            return this.pageName;
        }

        /* renamed from: b, reason: from getter */
        public final String getPageNameDetailed() {
            return this.pageNameDetailed;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ExperienceAttributes)) {
                return false;
            }
            ExperienceAttributes experienceAttributes = (ExperienceAttributes) other;
            return Intrinsics.m123810e(this.pageName, experienceAttributes.pageName) && Intrinsics.m123810e(this.pageNameDetailed, experienceAttributes.pageNameDetailed);
        }

        public int hashCode() {
            String str = this.pageName;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.pageNameDetailed;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ExperienceAttributes(pageName=" + this.pageName + ", pageNameDetailed=" + this.pageNameDetailed + ")";
        }

        public ExperienceAttributes(String str, String str2) {
            this.pageName = str;
            this.pageNameDetailed = str2;
        }

        public /* synthetic */ ExperienceAttributes(String str, String str2, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : str2);
        }
    }

    /* renamed from: d */
    public static /* synthetic */ void m253205d(C80145a c80145a, String str, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u, String str2, String str3, ClientProvidedAttributes clientProvidedAttributes, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            str2 = null;
        }
        if ((i14 & 16) != 0) {
            str3 = null;
        }
        if ((i14 & 32) != 0) {
            clientProvidedAttributes = null;
        }
        c80145a.m253208a(str, interfaceC74590v, interfaceC74589u, str2, str3, clientProvidedAttributes);
    }

    /* renamed from: e */
    public static /* synthetic */ void m253206e(C80145a c80145a, ClickstreamAnalyticsData clickstreamAnalyticsData, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u, ClientProvidedAttributes clientProvidedAttributes, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            clientProvidedAttributes = null;
        }
        c80145a.m253209b(clickstreamAnalyticsData, interfaceC74590v, interfaceC74589u, clientProvidedAttributes);
    }

    /* renamed from: f */
    public static /* synthetic */ void m253207f(C80145a c80145a, ClickstreamAnalyticsDataFragment clickstreamAnalyticsDataFragment, InterfaceC74590v interfaceC74590v, InterfaceC74589u interfaceC74589u, ClientProvidedAttributes clientProvidedAttributes, int i14, Object obj) {
        if ((i14 & 8) != 0) {
            clientProvidedAttributes = null;
        }
        c80145a.m253210c(clickstreamAnalyticsDataFragment, interfaceC74590v, interfaceC74589u, clientProvidedAttributes);
    }

    /* JADX WARN: Failed to restore switch over string. Please report as a decompilation issue */
    /* renamed from: a */
    public final void m253208a(@NotNull String payload, @NotNull InterfaceC74590v tracking, @NotNull InterfaceC74589u telemetry, String eventName, String eventVersion, ClientProvidedAttributes clientProvidedAttributes) {
        String str;
        ExperienceAttributes experience;
        ExperienceAttributes experience2;
        EventAttributes event;
        EventAttributes event2;
        ExperienceAttributes experience3;
        ExperienceAttributes experience4;
        EventAttributes event3;
        EventAttributes event4;
        ExperienceAttributes experience5;
        ExperienceAttributes experience6;
        EventAttributes event5;
        EventAttributes event6;
        Intrinsics.checkNotNullParameter(payload, "payload");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        if (eventName == null) {
            InterfaceC74589u.a.m234666c(telemetry, new SystemEvent("Rewards Hub Clickstream Analytics", EnumC86408b.f356602g), C41076s.m123584f(TuplesKt.m122991a("Event Name Error", "Payload was supplied, but no event name was provided")), null, null, 12, null);
            return;
        }
        String pageNameDetailed = null;
        switch (eventName.hashCode()) {
            case -2001784304:
                if (eventName.equals("onekey_pending_trip_elements_info.closed")) {
                    tracking.track(new OnekeyPendingTripElementsInfoClosed(new Event(null, eventName, eventVersion == null ? "" : eventVersion, null, 9, null)), payload);
                    return;
                }
                break;
            case -1829382985:
                if (eventName.equals("onekey_trip_elements.presented")) {
                    tracking.track(new OnekeyTripElementsPresented(new d61.Event(null, eventName, eventVersion == null ? "" : eventVersion, null, 9, null)), payload);
                    return;
                }
                break;
            case -1719504423:
                if (eventName.equals("onekey_rewards_details.closed")) {
                    tracking.track(new OnekeyRewardsDetailsClosed(new s51.Event(null, eventName, eventVersion == null ? "" : eventVersion, null, 9, null)), payload);
                    return;
                }
                break;
            case -1689138269:
                if (eventName.equals("onekey_view_cash_info.selected")) {
                    tracking.track(new OnekeyViewCashInfoSelected(new f61.Event(null, eventName, eventVersion == null ? "" : eventVersion, null, 9, null)), payload);
                    return;
                }
                break;
            case -1596648519:
                if (eventName.equals("onekey_rewards_activity.selected")) {
                    tracking.track(new OnekeyRewardsActivitySelected(new r51.Event(null, eventName, eventVersion == null ? "" : eventVersion, 1, null)), payload);
                    return;
                }
                break;
            case -1372563242:
                if (eventName.equals("onekey_rewards_details.opened")) {
                    tracking.track(new OnekeyRewardsDetailsOpened(new t51.Event(null, eventName, eventVersion == null ? "" : eventVersion, null, 9, null)), payload);
                    return;
                }
                break;
            case -1339962257:
                if (eventName.equals("onekey_trip_elements.closed")) {
                    tracking.track(new OnekeyTripElementsClosed(new c61.Event(null, eventName, eventVersion == null ? "" : eventVersion, null, 9, null)), payload);
                    return;
                }
                break;
            case -1313017159:
                if (eventName.equals("onekey_faq.selected")) {
                    tracking.track(new OnekeyFaqSelected(new l51.Event(null, eventName, eventVersion == null ? "" : eventVersion, 1, null)), payload);
                    return;
                }
                break;
            case -1262865393:
                if (eventName.equals("onekey_pending_trip_elements.presented")) {
                    tracking.track(new OnekeyPendingTripElementsPresented(new p51.Event(null, eventName, eventVersion == null ? "" : eventVersion, null, 9, null)), payload);
                    return;
                }
                break;
            case -1106158905:
                if (eventName.equals("onekey_tier_benefits.closed")) {
                    a61.Event event7 = new a61.Event(null, (clientProvidedAttributes == null || (event = clientProvidedAttributes.getEvent()) == null) ? null : event.getEventCategory(), eventName, eventVersion == null ? "" : eventVersion, (clientProvidedAttributes == null || (event2 = clientProvidedAttributes.getEvent()) == null) ? null : event2.getActionLocation(), null, 33, null);
                    String pageName = (clientProvidedAttributes == null || (experience2 = clientProvidedAttributes.getExperience()) == null) ? null : experience2.getPageName();
                    str = pageName != null ? pageName : "";
                    if (clientProvidedAttributes != null && (experience = clientProvidedAttributes.getExperience()) != null) {
                        pageNameDetailed = experience.getPageNameDetailed();
                    }
                    tracking.track(new OnekeyTierBenefitsClosed(event7, new Experience(str, pageNameDetailed)), payload);
                    return;
                }
                break;
            case -1079453202:
                if (eventName.equals("onekey_rewards_past_activity.selected")) {
                    tracking.track(new OnekeyRewardsPastActivitySelected(new u51.Event(null, eventName, eventVersion == null ? "" : eventVersion, 1, null)), payload);
                    return;
                }
                break;
            case -966968534:
                if (eventName.equals("onekey_members_getmore.selected")) {
                    tracking.track(new OnekeyMembersGetmoreSelected(new m51.Event(null, eventName, eventVersion == null ? "" : eventVersion, 1, null)), payload);
                    return;
                }
                break;
            case -819315431:
                if (eventName.equals("onekey_terms_apply.selected")) {
                    z51.Event event8 = new z51.Event(null, (clientProvidedAttributes == null || (event3 = clientProvidedAttributes.getEvent()) == null) ? null : event3.getEventCategory(), eventName, eventVersion == null ? "" : eventVersion, (clientProvidedAttributes == null || (event4 = clientProvidedAttributes.getEvent()) == null) ? null : event4.getActionLocation(), null, 33, null);
                    String pageName2 = (clientProvidedAttributes == null || (experience4 = clientProvidedAttributes.getExperience()) == null) ? null : experience4.getPageName();
                    str = pageName2 != null ? pageName2 : "";
                    if (clientProvidedAttributes != null && (experience3 = clientProvidedAttributes.getExperience()) != null) {
                        pageNameDetailed = experience3.getPageNameDetailed();
                    }
                    tracking.track(new OnekeyTermsApplySelected(event8, new z51.Experience(str, pageNameDetailed)), payload);
                    return;
                }
                break;
            case -759217724:
                if (eventName.equals("onekey_tier_benefits.opened")) {
                    b61.Event event9 = new b61.Event(null, (clientProvidedAttributes == null || (event5 = clientProvidedAttributes.getEvent()) == null) ? null : event5.getEventCategory(), eventName, eventVersion == null ? "" : eventVersion, (clientProvidedAttributes == null || (event6 = clientProvidedAttributes.getEvent()) == null) ? null : event6.getActionLocation(), null, 33, null);
                    String pageName3 = (clientProvidedAttributes == null || (experience6 = clientProvidedAttributes.getExperience()) == null) ? null : experience6.getPageName();
                    str = pageName3 != null ? pageName3 : "";
                    if (clientProvidedAttributes != null && (experience5 = clientProvidedAttributes.getExperience()) != null) {
                        pageNameDetailed = experience5.getPageNameDetailed();
                    }
                    tracking.track(new OnekeyTierBenefitsOpened(event9, new b61.Experience(str, pageNameDetailed)), payload);
                    return;
                }
                break;
            case -593925310:
                if (eventName.equals("onekey_currency_info.presented")) {
                    tracking.track(new OnekeyCurrencyInfoPresented(new i51.Event(null, eventName, eventVersion == null ? "" : eventVersion, null, 9, null)), payload);
                    return;
                }
                break;
            case -263834796:
                if (eventName.equals("user_account_rewards.viewed")) {
                    tracking.track(new UserAccountRewardsViewed(new he1.Event(null, eventName, eventVersion == null ? "" : eventVersion, null, 9, null)), payload);
                    return;
                }
                break;
            case -204898682:
                if (eventName.equals("onekey_pending_trip_elements.selected")) {
                    tracking.track(new OnekeyPendingTripElementsSelected(new q51.Event(null, eventName, eventVersion == null ? "" : eventVersion, null, 9, null)), payload);
                    return;
                }
                break;
            case -151166427:
                if (eventName.equals("lounge_passes.selected")) {
                    tracking.track(new LoungePassesSelected(new h31.Event(null, eventName, eventVersion == null ? "" : eventVersion, null, 9, null)), payload);
                    return;
                }
                break;
            case 24870774:
                if (eventName.equals("onekey_pending_trip_elements_info.presented")) {
                    tracking.track(new OnekeyPendingTripElementsInfoPresented(new o51.Event(null, eventName, eventVersion == null ? "" : eventVersion, null, 9, null)), payload);
                    return;
                }
                break;
            case 343230218:
                if (eventName.equals("view_more_activity.selected")) {
                    tracking.track(new ViewMoreActivitySelected(new bg1.Event(null, eventName, eventVersion == null ? "" : eventVersion, null, 9, null)), payload);
                    return;
                }
                break;
            case 402834512:
                if (eventName.equals("lounge_passes.presented")) {
                    tracking.track(new LoungePassesPresented(new g31.Event(null, eventName, eventVersion == null ? "" : eventVersion, null, 9, null)), payload);
                    return;
                }
                break;
            case 885205214:
                if (eventName.equals("onekey_trip_elements.selected")) {
                    tracking.track(new OnekeyTripElementsSelected(new e61.Event(null, eventName, eventVersion == null ? "" : eventVersion, null, 9, null)), payload);
                    return;
                }
                break;
            case 921248846:
                if (eventName.equals("view_less_activity.selected")) {
                    tracking.track(new ViewLessActivitySelected(new ag1.Event(null, eventName, eventVersion == null ? "" : eventVersion, null, 9, null)), payload);
                    return;
                }
                break;
        }
        InterfaceC74589u.a.m234666c(telemetry, new SystemEvent("Rewards Hub Clickstream Analytics", EnumC86408b.f356602g), C41076s.m123584f(TuplesKt.m122991a("Event Name Error", "Event name not handled: " + eventName)), null, null, 12, null);
    }

    /* renamed from: b */
    public final void m253209b(@NotNull ClickstreamAnalyticsData analytics, @NotNull InterfaceC74590v tracking, @NotNull InterfaceC74589u telemetry, ClientProvidedAttributes clientProvidedAttributes) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        m253208a(analytics.getPayload(), tracking, telemetry, analytics.getEventName(), analytics.getEventVersion(), clientProvidedAttributes);
    }

    /* renamed from: c */
    public final void m253210c(@NotNull ClickstreamAnalyticsDataFragment analytics, @NotNull InterfaceC74590v tracking, @NotNull InterfaceC74589u telemetry, ClientProvidedAttributes clientProvidedAttributes) {
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(tracking, "tracking");
        Intrinsics.checkNotNullParameter(telemetry, "telemetry");
        m253208a(analytics.getPayload(), tracking, telemetry, analytics.getEventName(), analytics.getEventVersion(), clientProvidedAttributes);
    }
}
