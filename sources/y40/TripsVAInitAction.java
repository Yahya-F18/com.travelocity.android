package y40;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import k50.TripsUIClickstreamAnalytics;
import ke.UisPrimeClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsVAInitAction.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001:\u0005&\u001c\u001e\u0018\u001bB;\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\u000fR \u0010\u0006\u001a\u00020\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001a\u0010\u001d\u0012\u0004\b \u0010!\u001a\u0004\b\u001e\u0010\u001fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u001b\u0010$R\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u0019\u001a\u0004\b&\u0010\u000fR\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b\u0018\u0010)¨\u0006*"}, m122960d2 = {"Ly40/k0;", "Lma/m0;", "", TextNodeElement.JSON_PROPERTY_TEXT, "applicationName", "Ly40/k0$a;", "analytics", "Ly40/k0$c;", "clientOverrides", "accessibilityVA", "Ly40/k0$b;", "clickstreamAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ly40/k0$a;Ly40/k0$c;Ljava/lang/String;Ly40/k0$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ly40/k0$a;", "b", "()Ly40/k0$a;", "getAnalytics$annotations", "()V", "g", "Ly40/k0$c;", "()Ly40/k0$c;", "h", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "i", "Ly40/k0$b;", "()Ly40/k0$b;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: y40.k0, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsVAInitAction implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String text;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String applicationName;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Analytics analytics;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final ClientOverrides clientOverrides;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final String accessibilityVA;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final ClickstreamAnalytics clickstreamAnalytics;

    /* compiled from: TripsVAInitAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ly40/k0$a;", "", "", "__typename", "Lke/m4;", "uisPrimeClientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/m4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/m4;", "()Lke/m4;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: y40.k0$a, reason: from toString */
    public static final /* data */ class Analytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics;

        public Analytics(@NotNull String __typename, @NotNull UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uisPrimeClientSideAnalytics, "uisPrimeClientSideAnalytics");
            this.__typename = __typename;
            this.uisPrimeClientSideAnalytics = uisPrimeClientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UisPrimeClientSideAnalytics getUisPrimeClientSideAnalytics() {
            return this.uisPrimeClientSideAnalytics;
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
            if (!(other instanceof Analytics)) {
                return false;
            }
            Analytics analytics = (Analytics) other;
            return Intrinsics.m123810e(this.__typename, analytics.__typename) && Intrinsics.m123810e(this.uisPrimeClientSideAnalytics, analytics.uisPrimeClientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uisPrimeClientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Analytics(__typename=" + this.__typename + ", uisPrimeClientSideAnalytics=" + this.uisPrimeClientSideAnalytics + ")";
        }
    }

    /* compiled from: TripsVAInitAction.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ly40/k0$b;", "", "", "__typename", "Lk50/c;", "tripsUIClickstreamAnalytics", "<init>", "(Ljava/lang/String;Lk50/c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lk50/c;", "()Lk50/c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: y40.k0$b, reason: from toString */
    public static final /* data */ class ClickstreamAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics;

        public ClickstreamAnalytics(@NotNull String __typename, @NotNull TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIClickstreamAnalytics, "tripsUIClickstreamAnalytics");
            this.__typename = __typename;
            this.tripsUIClickstreamAnalytics = tripsUIClickstreamAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIClickstreamAnalytics getTripsUIClickstreamAnalytics() {
            return this.tripsUIClickstreamAnalytics;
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
            if (!(other instanceof ClickstreamAnalytics)) {
                return false;
            }
            ClickstreamAnalytics clickstreamAnalytics = (ClickstreamAnalytics) other;
            return Intrinsics.m123810e(this.__typename, clickstreamAnalytics.__typename) && Intrinsics.m123810e(this.tripsUIClickstreamAnalytics, clickstreamAnalytics.tripsUIClickstreamAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIClickstreamAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClickstreamAnalytics(__typename=" + this.__typename + ", tripsUIClickstreamAnalytics=" + this.tripsUIClickstreamAnalytics + ")";
        }
    }

    /* compiled from: TripsVAInitAction.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0013\b\u0087\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0015\u001a\u00020\u00062\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u0010R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u0017\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001a\u0010\u001fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b \u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b \u0010#R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0019\u0010\"\u001a\u0004\b!\u0010#¨\u0006$"}, m122960d2 = {"Ly40/k0$c;", "", "", "__typename", "Ly40/k0$d;", "conversationProperties", "", "enableAutoOpenChatWidget", "enableProactiveConversation", "", "Ly40/k0$e;", "intentArguments", "subscribedEvents", "<init>", "(Ljava/lang/String;Ly40/k0$d;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PhoneLaunchActivity.TAG, "b", "Ly40/k0$d;", "()Ly40/k0$d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/Boolean;", "()Ljava/lang/Boolean;", "d", "e", "Ljava/util/List;", "()Ljava/util/List;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: y40.k0$c, reason: from toString */
    public static final /* data */ class ClientOverrides {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final ConversationProperties conversationProperties;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Boolean enableAutoOpenChatWidget;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final Boolean enableProactiveConversation;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final List<IntentArgument> intentArguments;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final List<String> subscribedEvents;

        public ClientOverrides(@NotNull String __typename, ConversationProperties conversationProperties, Boolean bool, Boolean bool2, List<IntentArgument> list, List<String> list2) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.conversationProperties = conversationProperties;
            this.enableAutoOpenChatWidget = bool;
            this.enableProactiveConversation = bool2;
            this.intentArguments = list;
            this.subscribedEvents = list2;
        }

        /* renamed from: a, reason: from getter */
        public final ConversationProperties getConversationProperties() {
            return this.conversationProperties;
        }

        /* renamed from: b, reason: from getter */
        public final Boolean getEnableAutoOpenChatWidget() {
            return this.enableAutoOpenChatWidget;
        }

        /* renamed from: c, reason: from getter */
        public final Boolean getEnableProactiveConversation() {
            return this.enableProactiveConversation;
        }

        /* renamed from: d */
        public final List<IntentArgument> m266887d() {
            return this.intentArguments;
        }

        /* renamed from: e */
        public final List<String> m266888e() {
            return this.subscribedEvents;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ClientOverrides)) {
                return false;
            }
            ClientOverrides clientOverrides = (ClientOverrides) other;
            return Intrinsics.m123810e(this.__typename, clientOverrides.__typename) && Intrinsics.m123810e(this.conversationProperties, clientOverrides.conversationProperties) && Intrinsics.m123810e(this.enableAutoOpenChatWidget, clientOverrides.enableAutoOpenChatWidget) && Intrinsics.m123810e(this.enableProactiveConversation, clientOverrides.enableProactiveConversation) && Intrinsics.m123810e(this.intentArguments, clientOverrides.intentArguments) && Intrinsics.m123810e(this.subscribedEvents, clientOverrides.subscribedEvents);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            ConversationProperties conversationProperties = this.conversationProperties;
            int iHashCode2 = (iHashCode + (conversationProperties == null ? 0 : conversationProperties.hashCode())) * 31;
            Boolean bool = this.enableAutoOpenChatWidget;
            int iHashCode3 = (iHashCode2 + (bool == null ? 0 : bool.hashCode())) * 31;
            Boolean bool2 = this.enableProactiveConversation;
            int iHashCode4 = (iHashCode3 + (bool2 == null ? 0 : bool2.hashCode())) * 31;
            List<IntentArgument> list = this.intentArguments;
            int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
            List<String> list2 = this.subscribedEvents;
            return iHashCode5 + (list2 != null ? list2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ClientOverrides(__typename=" + this.__typename + ", conversationProperties=" + this.conversationProperties + ", enableAutoOpenChatWidget=" + this.enableAutoOpenChatWidget + ", enableProactiveConversation=" + this.enableProactiveConversation + ", intentArguments=" + this.intentArguments + ", subscribedEvents=" + this.subscribedEvents + ")";
        }
    }

    /* compiled from: TripsVAInitAction.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, m122960d2 = {"Ly40/k0$d;", "", "", "__typename", "launchPoint", "skipWelcome", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: y40.k0$d, reason: from toString */
    public static final /* data */ class ConversationProperties {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String launchPoint;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String skipWelcome;

        public ConversationProperties(@NotNull String __typename, String str, String str2) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.launchPoint = str;
            this.skipWelcome = str2;
        }

        /* renamed from: a, reason: from getter */
        public final String getLaunchPoint() {
            return this.launchPoint;
        }

        /* renamed from: b, reason: from getter */
        public final String getSkipWelcome() {
            return this.skipWelcome;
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
            if (!(other instanceof ConversationProperties)) {
                return false;
            }
            ConversationProperties conversationProperties = (ConversationProperties) other;
            return Intrinsics.m123810e(this.__typename, conversationProperties.__typename) && Intrinsics.m123810e(this.launchPoint, conversationProperties.launchPoint) && Intrinsics.m123810e(this.skipWelcome, conversationProperties.skipWelcome);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            String str = this.launchPoint;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.skipWelcome;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ConversationProperties(__typename=" + this.__typename + ", launchPoint=" + this.launchPoint + ", skipWelcome=" + this.skipWelcome + ")";
        }
    }

    /* compiled from: TripsVAInitAction.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0014\u0010\t¨\u0006\u0015"}, m122960d2 = {"Ly40/k0$e;", "", "", "__typename", "id", "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: y40.k0$e, reason: from toString */
    public static final /* data */ class IntentArgument {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String value;

        public IntentArgument(@NotNull String __typename, @NotNull String id4, @NotNull String value) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(value, "value");
            this.__typename = __typename;
            this.id = id4;
            this.value = value;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getId() {
            return this.id;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getValue() {
            return this.value;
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
            if (!(other instanceof IntentArgument)) {
                return false;
            }
            IntentArgument intentArgument = (IntentArgument) other;
            return Intrinsics.m123810e(this.__typename, intentArgument.__typename) && Intrinsics.m123810e(this.id, intentArgument.id) && Intrinsics.m123810e(this.value, intentArgument.value);
        }

        public int hashCode() {
            return (((this.__typename.hashCode() * 31) + this.id.hashCode()) * 31) + this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "IntentArgument(__typename=" + this.__typename + ", id=" + this.id + ", value=" + this.value + ")";
        }
    }

    public TripsVAInitAction(@NotNull String text, String str, @NotNull Analytics analytics, ClientOverrides clientOverrides, @NotNull String accessibilityVA, @NotNull ClickstreamAnalytics clickstreamAnalytics) {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(analytics, "analytics");
        Intrinsics.checkNotNullParameter(accessibilityVA, "accessibilityVA");
        Intrinsics.checkNotNullParameter(clickstreamAnalytics, "clickstreamAnalytics");
        this.text = text;
        this.applicationName = str;
        this.analytics = analytics;
        this.clientOverrides = clientOverrides;
        this.accessibilityVA = accessibilityVA;
        this.clickstreamAnalytics = clickstreamAnalytics;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAccessibilityVA() {
        return this.accessibilityVA;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final Analytics getAnalytics() {
        return this.analytics;
    }

    /* renamed from: c, reason: from getter */
    public final String getApplicationName() {
        return this.applicationName;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final ClickstreamAnalytics getClickstreamAnalytics() {
        return this.clickstreamAnalytics;
    }

    /* renamed from: e, reason: from getter */
    public final ClientOverrides getClientOverrides() {
        return this.clientOverrides;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsVAInitAction)) {
            return false;
        }
        TripsVAInitAction tripsVAInitAction = (TripsVAInitAction) other;
        return Intrinsics.m123810e(this.text, tripsVAInitAction.text) && Intrinsics.m123810e(this.applicationName, tripsVAInitAction.applicationName) && Intrinsics.m123810e(this.analytics, tripsVAInitAction.analytics) && Intrinsics.m123810e(this.clientOverrides, tripsVAInitAction.clientOverrides) && Intrinsics.m123810e(this.accessibilityVA, tripsVAInitAction.accessibilityVA) && Intrinsics.m123810e(this.clickstreamAnalytics, tripsVAInitAction.clickstreamAnalytics);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getText() {
        return this.text;
    }

    public int hashCode() {
        int iHashCode = this.text.hashCode() * 31;
        String str = this.applicationName;
        int iHashCode2 = (((iHashCode + (str == null ? 0 : str.hashCode())) * 31) + this.analytics.hashCode()) * 31;
        ClientOverrides clientOverrides = this.clientOverrides;
        return ((((iHashCode2 + (clientOverrides != null ? clientOverrides.hashCode() : 0)) * 31) + this.accessibilityVA.hashCode()) * 31) + this.clickstreamAnalytics.hashCode();
    }

    @NotNull
    public String toString() {
        return "TripsVAInitAction(text=" + this.text + ", applicationName=" + this.applicationName + ", analytics=" + this.analytics + ", clientOverrides=" + this.clientOverrides + ", accessibilityVA=" + this.accessibilityVA + ", clickstreamAnalytics=" + this.clickstreamAnalytics + ")";
    }
}
