package p701wd;

import ae.C0674a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.CoordinatesInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p736xd.C82461a;
import p736xd.C82463c;
import p773yd.TripItemContextualCardsResponse;
import qa.InterfaceC62145g;

/* compiled from: TripItemContextualCardsQuery.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0087\b\u0018\u0000 12\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0003+-(B;\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u0007\u0012\u0010\b\u0002\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u0007¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0010\u0010\u000eJ'\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u0015\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u000f\u0010\u001e\u001a\u00020\u001dH\u0016¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b \u0010\u000eJ\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010&\u001a\u00020\u00152\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b&\u0010'R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010\u000eR\u001f\u0010\b\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00050\u00078\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u00100R\u001f\u0010\n\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00078\u0006¢\u0006\f\n\u0004\b/\u0010.\u001a\u0004\b+\u00100¨\u00062"}, m122960d2 = {"Lwd/a;", "Lma/y0;", "Lwd/a$b;", "Lmd0/u40;", "context", "", "tripItemId", "Lma/w0;", "tripViewId", "Lmd0/m50;", "travelerLocation", "<init>", "(Lmd0/u40;Ljava/lang/String;Lma/w0;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lma/w0;", "d", "()Lma/w0;", "e", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wd.a, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class TripItemContextualCardsQuery implements InterfaceC46510y0<Data> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: f */
    public static final int f326114f = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String tripItemId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<String> tripViewId;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<CoordinatesInput> travelerLocation;

    /* compiled from: TripItemContextualCardsQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lwd/a$a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wd.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m249584a() {
            return "query TripItemContextualCards($context: ContextInput!, $tripItemId: String!, $tripViewId: String, $travelerLocation: CoordinatesInput) { tripItemContextualCards(context: $context, tripItemId: $tripItemId, tripViewId: $tripViewId, travelerLocation: $travelerLocation) { __typename ...tripItemContextualCardsResponse } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment tripCarousel on TripCarousel { header accessibilityHeader peek analytics { __typename ...clientSideAnalytics } nextButton { accessibility } prevButton { accessibility } }  fragment iconFragment on Icon { description id token size theme spotLight title withBackground }  fragment illustration on Illustration { url id description egdsElementId }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment egClickStreamEvent on EGClickstreamEvent { eventCategory eventName eventType eventVersion actionLocation }  fragment tripsUIEGClickstreamEvent on TripsUIEGClickstreamEvent { actionLocation actionReason eventCategory eventName eventType eventVersion }  fragment tripsUIClickstreamAnalytics on TripsUIClickstreamAnalytics { deprecatedEvent: event { __typename ...egClickStreamEvent } clickstreamEvent { __typename ...tripsUIEGClickstreamEvent } payload }  fragment tripsMessagingCard on TripsMessagingCard { heading message accessibility graphic { __typename ... on Icon { __typename ...iconFragment } ... on Illustration { __typename ...illustration } } analytics { __typename ...uisPrimeClientSideAnalytics } background trailingGraphic { __typename ... on Icon { __typename ...iconFragment } } impressionAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment tripsUILinkActionWithUisPrimeAnalytics on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...uisPrimeClientSideAnalytics } }  fragment tripsUITextLinkAction on TripsUITextLinkAction { __typename text action { __typename resource { value } ...tripsUILinkActionWithUisPrimeAnalytics } }  fragment tripsVAInitAction on TripsVAInitAction { text applicationName analytics { __typename ...uisPrimeClientSideAnalytics } clientOverrides { __typename conversationProperties { __typename launchPoint skipWelcome } enableAutoOpenChatWidget enableProactiveConversation intentArguments { __typename id value } subscribedEvents } accessibilityVA: accessibility clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUISheetToolbar on TripsUISheetToolbar { title closeText closeAccessibility closeAnalytics { __typename ...clientSideAnalytics } closeClickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment icon on Icon { id description size token theme title spotLight }  fragment tripsUIButton on TripsUIButton { accessibility disabled icon { __typename ...icon } primary clickAnalytics: analytics { __typename ...uisPrimeClientSideAnalytics } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUiLinkAction on TripsUILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUILinkActionButton on TripsUILinkActionButton { button { __typename ...tripsUIButton } linkAction { __typename ...tripsUiLinkAction } }  fragment tripsUIThirdPartyConsentSheet on TripsUIThirdPartyConsentSheet { toolbar { __typename ...tripsUISheetToolbar } image { url description } primary secondaries redirectInstructions { __typename ...egdsPlainText } footerText footer { __typename ...egdsPlainText } consentButton { __typename ...tripsUILinkActionButton } analytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsBabyQuipConsentSheetAction on TripsBabyQuipConsentSheetAction { __typename text consentSheet { __typename ...tripsUIThirdPartyConsentSheet } analytics { __typename ...tripsUIClickstreamAnalytics } accessibility }  fragment tripsUILinkAction on TripsUILinkAction { accessibility analytics { __typename ...tripsUIClickstreamAnalytics } resource { __typename ...uri } target }  fragment tripsUITextNavigationAction on TripsUITextNavigationAction { __typename text action { __typename ...tripsUILinkAction } }  fragment tripsContextualMessagingCard on TripsContextualMessagingCard { card { __typename ...tripsMessagingCard } actions { __typename ... on TripsUITextLinkAction { __typename ...tripsUITextLinkAction } ... on TripsVAInitAction { __typename ...tripsVAInitAction } ... on TripsBabyQuipConsentSheetAction { __typename ...tripsBabyQuipConsentSheetAction } ... on TripsUITextNavigationAction { __typename ...tripsUITextNavigationAction } } }  fragment tripContextualCardCarousel on TripContextualCardCarousel { carousel { __typename ...tripCarousel } content { __typename ...tripsContextualMessagingCard } }  fragment tripItemContextualCardsResponse on TripItemContextualCardsResponse { __typename image { __typename ...image } cardsCarousel { __typename ...tripContextualCardCarousel } }";
        }

        public Companion() {
        }
    }

    /* compiled from: TripItemContextualCardsQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lwd/a$b;", "Lma/y0$a;", "Lwd/a$c;", "tripItemContextualCards", "<init>", "(Lwd/a$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lwd/a$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lwd/a$c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wd.a$b, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripItemContextualCards tripItemContextualCards;

        public Data(@NotNull TripItemContextualCards tripItemContextualCards) {
            Intrinsics.checkNotNullParameter(tripItemContextualCards, "tripItemContextualCards");
            this.tripItemContextualCards = tripItemContextualCards;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripItemContextualCards getTripItemContextualCards() {
            return this.tripItemContextualCards;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.tripItemContextualCards, ((Data) other).tripItemContextualCards);
        }

        public int hashCode() {
            return this.tripItemContextualCards.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(tripItemContextualCards=" + this.tripItemContextualCards + ")";
        }
    }

    /* compiled from: TripItemContextualCardsQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lwd/a$c;", "", "", "__typename", "Lyd/e;", "tripItemContextualCardsResponse", "<init>", "(Ljava/lang/String;Lyd/e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lyd/e;", "()Lyd/e;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wd.a$c, reason: from toString */
    public static final /* data */ class TripItemContextualCards {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripItemContextualCardsResponse tripItemContextualCardsResponse;

        public TripItemContextualCards(@NotNull String __typename, @NotNull TripItemContextualCardsResponse tripItemContextualCardsResponse) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripItemContextualCardsResponse, "tripItemContextualCardsResponse");
            this.__typename = __typename;
            this.tripItemContextualCardsResponse = tripItemContextualCardsResponse;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripItemContextualCardsResponse getTripItemContextualCardsResponse() {
            return this.tripItemContextualCardsResponse;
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
            if (!(other instanceof TripItemContextualCards)) {
                return false;
            }
            TripItemContextualCards tripItemContextualCards = (TripItemContextualCards) other;
            return Intrinsics.m123810e(this.__typename, tripItemContextualCards.__typename) && Intrinsics.m123810e(this.tripItemContextualCardsResponse, tripItemContextualCards.tripItemContextualCardsResponse);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripItemContextualCardsResponse.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripItemContextualCards(__typename=" + this.__typename + ", tripItemContextualCardsResponse=" + this.tripItemContextualCardsResponse + ")";
        }
    }

    public TripItemContextualCardsQuery(@NotNull ContextInput context, @NotNull String tripItemId, @NotNull AbstractC46506w0<String> tripViewId, @NotNull AbstractC46506w0<CoordinatesInput> travelerLocation) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(tripItemId, "tripItemId");
        Intrinsics.checkNotNullParameter(tripViewId, "tripViewId");
        Intrinsics.checkNotNullParameter(travelerLocation, "travelerLocation");
        this.context = context;
        this.tripItemId = tripItemId;
        this.tripViewId = tripViewId;
        this.travelerLocation = travelerLocation;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C82461a.f340400a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<CoordinatesInput> m249581b() {
        return this.travelerLocation;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getTripItemId() {
        return this.tripItemId;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<String> m249583d() {
        return this.tripViewId;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m249584a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripItemContextualCardsQuery)) {
            return false;
        }
        TripItemContextualCardsQuery tripItemContextualCardsQuery = (TripItemContextualCardsQuery) other;
        return Intrinsics.m123810e(this.context, tripItemContextualCardsQuery.context) && Intrinsics.m123810e(this.tripItemId, tripItemContextualCardsQuery.tripItemId) && Intrinsics.m123810e(this.tripViewId, tripItemContextualCardsQuery.tripViewId) && Intrinsics.m123810e(this.travelerLocation, tripItemContextualCardsQuery.travelerLocation);
    }

    public int hashCode() {
        return (((((this.context.hashCode() * 31) + this.tripItemId.hashCode()) * 31) + this.tripViewId.hashCode()) * 31) + this.travelerLocation.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "e48f02edcb85db60763235854b18d90c4b704688f2eaa6413937f066a7683c73";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "TripItemContextualCards";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C0674a.f3230a.m2109a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C82463c.f340406a.m260488a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "TripItemContextualCardsQuery(context=" + this.context + ", tripItemId=" + this.tripItemId + ", tripViewId=" + this.tripViewId + ", travelerLocation=" + this.travelerLocation + ")";
    }

    public /* synthetic */ TripItemContextualCardsQuery(ContextInput contextInput, String str, AbstractC46506w0 abstractC46506w0, AbstractC46506w0 abstractC46506w02, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(contextInput, str, (i14 & 4) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0, (i14 & 8) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w02);
    }
}
