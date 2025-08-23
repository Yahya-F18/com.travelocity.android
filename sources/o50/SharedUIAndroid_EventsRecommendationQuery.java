package o50;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.EventsRecommendationRequestInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p50.C59487d;
import p50.C59490g;
import q50.ERTripsAlbumCardFragment;
import q50.ERTripsCarouselFragment;
import qa.InterfaceC62145g;
import s50.C67917a;
import t50.TripsUILinkButton;

/* compiled from: SharedUIAndroid_EventsRecommendationQuery.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0087\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0007,-%(./+B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000bJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*¨\u00060"}, m122960d2 = {"Lo50/a;", "Lma/y0;", "Lo50/a$e;", "Lmd0/u40;", "context", "Lmd0/lt0;", "eventsRecommendationRequest", "<init>", "(Lmd0/u40;Lmd0/lt0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lmd0/lt0;", "()Lmd0/lt0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", PhoneLaunchActivity.TAG, "d", "g", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: o50.a, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class SharedUIAndroid_EventsRecommendationQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f225948d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final EventsRecommendationRequestInput eventsRecommendationRequest;

    /* compiled from: SharedUIAndroid_EventsRecommendationQuery.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lo50/a$a;", "", "Lo50/a$b;", "carousel", "", "Lo50/a$d;", "content", "<init>", "(Lo50/a$b;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lo50/a$b;", "()Lo50/a$b;", "b", "Ljava/util/List;", "()Ljava/util/List;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: o50.a$a, reason: from toString */
    public static final /* data */ class AlbumCarousel {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Carousel carousel;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Content> content;

        public AlbumCarousel(@NotNull Carousel carousel, @NotNull List<Content> content) {
            Intrinsics.checkNotNullParameter(carousel, "carousel");
            Intrinsics.checkNotNullParameter(content, "content");
            this.carousel = carousel;
            this.content = content;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Carousel getCarousel() {
            return this.carousel;
        }

        @NotNull
        /* renamed from: b */
        public final List<Content> m177807b() {
            return this.content;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof AlbumCarousel)) {
                return false;
            }
            AlbumCarousel albumCarousel = (AlbumCarousel) other;
            return Intrinsics.m123810e(this.carousel, albumCarousel.carousel) && Intrinsics.m123810e(this.content, albumCarousel.content);
        }

        public int hashCode() {
            return (this.carousel.hashCode() * 31) + this.content.hashCode();
        }

        @NotNull
        public String toString() {
            return "AlbumCarousel(carousel=" + this.carousel + ", content=" + this.content + ")";
        }
    }

    /* compiled from: SharedUIAndroid_EventsRecommendationQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lo50/a$b;", "", "", "__typename", "Lq50/k;", "eRTripsCarouselFragment", "<init>", "(Ljava/lang/String;Lq50/k;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lq50/k;", "()Lq50/k;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: o50.a$b, reason: from toString */
    public static final /* data */ class Carousel {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ERTripsCarouselFragment eRTripsCarouselFragment;

        public Carousel(@NotNull String __typename, @NotNull ERTripsCarouselFragment eRTripsCarouselFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eRTripsCarouselFragment, "eRTripsCarouselFragment");
            this.__typename = __typename;
            this.eRTripsCarouselFragment = eRTripsCarouselFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ERTripsCarouselFragment getERTripsCarouselFragment() {
            return this.eRTripsCarouselFragment;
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
            if (!(other instanceof Carousel)) {
                return false;
            }
            Carousel carousel = (Carousel) other;
            return Intrinsics.m123810e(this.__typename, carousel.__typename) && Intrinsics.m123810e(this.eRTripsCarouselFragment, carousel.eRTripsCarouselFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eRTripsCarouselFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Carousel(__typename=" + this.__typename + ", eRTripsCarouselFragment=" + this.eRTripsCarouselFragment + ")";
        }
    }

    /* compiled from: SharedUIAndroid_EventsRecommendationQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lo50/a$c;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: o50.a$c, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m177810a() {
            return "query SharedUIAndroid_EventsRecommendationQuery($context: ContextInput!, $eventsRecommendationRequest: EventsRecommendationRequestInput!) { eventsRecommendation(eventsRecommendationRequest: $eventsRecommendationRequest, context: $context) { header subHeader body albumCarousel { carousel { __typename ...ERTripsCarouselFragment } content { __typename ...ERTripsAlbumCardFragment } } seeAllEventsCta { __typename ...tripsUILinkButton } } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment ERTripsCarouselFragment on TripCarousel { accessibilityHeader header nextButton { accessibility analytics { __typename ...clientSideAnalytics } } prevButton { accessibility analytics { __typename ...clientSideAnalytics } } analytics { __typename ...clientSideAnalytics } peek }  fragment ERTripsAlbumCardFragment on TripsAlbumCard { primary secondaries action { accessibility analytics { __typename ...clientSideAnalytics } resource { value } target useRelativePath } icons { icons { id token description } label } impressionTracking { __typename ...clientSideAnalytics } image { url description } button { primary } accessibility }  fragment icon on Icon { id description size token theme title spotLight }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment egClickStreamEvent on EGClickstreamEvent { eventCategory eventName eventType eventVersion actionLocation }  fragment tripsUIEGClickstreamEvent on TripsUIEGClickstreamEvent { actionLocation actionReason eventCategory eventName eventType eventVersion }  fragment tripsUIClickstreamAnalytics on TripsUIClickstreamAnalytics { deprecatedEvent: event { __typename ...egClickStreamEvent } clickstreamEvent { __typename ...tripsUIEGClickstreamEvent } payload }  fragment tripsUIButton on TripsUIButton { accessibility disabled icon { __typename ...icon } primary clickAnalytics: analytics { __typename ...uisPrimeClientSideAnalytics } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment tripsUILinkButton on TripsUILinkButton { button { __typename ...tripsUIButton } action { __typename ...uiLinkAction } }";
        }

        public Companion() {
        }
    }

    /* compiled from: SharedUIAndroid_EventsRecommendationQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lo50/a$d;", "", "", "__typename", "Lq50/a;", "eRTripsAlbumCardFragment", "<init>", "(Ljava/lang/String;Lq50/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lq50/a;", "()Lq50/a;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: o50.a$d, reason: from toString */
    public static final /* data */ class Content {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ERTripsAlbumCardFragment eRTripsAlbumCardFragment;

        public Content(@NotNull String __typename, @NotNull ERTripsAlbumCardFragment eRTripsAlbumCardFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eRTripsAlbumCardFragment, "eRTripsAlbumCardFragment");
            this.__typename = __typename;
            this.eRTripsAlbumCardFragment = eRTripsAlbumCardFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ERTripsAlbumCardFragment getERTripsAlbumCardFragment() {
            return this.eRTripsAlbumCardFragment;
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
            if (!(other instanceof Content)) {
                return false;
            }
            Content content = (Content) other;
            return Intrinsics.m123810e(this.__typename, content.__typename) && Intrinsics.m123810e(this.eRTripsAlbumCardFragment, content.eRTripsAlbumCardFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eRTripsAlbumCardFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Content(__typename=" + this.__typename + ", eRTripsAlbumCardFragment=" + this.eRTripsAlbumCardFragment + ")";
        }
    }

    /* compiled from: SharedUIAndroid_EventsRecommendationQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lo50/a$e;", "Lma/y0$a;", "Lo50/a$f;", "eventsRecommendation", "<init>", "(Lo50/a$f;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lo50/a$f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lo50/a$f;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: o50.a$e, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final EventsRecommendation eventsRecommendation;

        public Data(@NotNull EventsRecommendation eventsRecommendation) {
            Intrinsics.checkNotNullParameter(eventsRecommendation, "eventsRecommendation");
            this.eventsRecommendation = eventsRecommendation;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EventsRecommendation getEventsRecommendation() {
            return this.eventsRecommendation;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.eventsRecommendation, ((Data) other).eventsRecommendation);
        }

        public int hashCode() {
            return this.eventsRecommendation.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(eventsRecommendation=" + this.eventsRecommendation + ")";
        }
    }

    /* compiled from: SharedUIAndroid_EventsRecommendationQuery.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B;\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0017\u001a\u0004\b\u001a\u0010\u000eR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001b\u001a\u0004\b\u0019\u0010\u001cR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0016\u0010\u001fR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u001a\u0010 \u001a\u0004\b\u001d\u0010!¨\u0006\""}, m122960d2 = {"Lo50/a$f;", "", "", "header", "subHeader", "", "body", "Lo50/a$a;", "albumCarousel", "Lo50/a$g;", "seeAllEventsCta", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lo50/a$a;Lo50/a$g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "e", "Ljava/util/List;", "()Ljava/util/List;", "d", "Lo50/a$a;", "()Lo50/a$a;", "Lo50/a$g;", "()Lo50/a$g;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: o50.a$f, reason: from toString */
    public static final /* data */ class EventsRecommendation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String header;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String subHeader;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final List<String> body;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final AlbumCarousel albumCarousel;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final SeeAllEventsCta seeAllEventsCta;

        public EventsRecommendation(String str, @NotNull String subHeader, List<String> list, AlbumCarousel albumCarousel, @NotNull SeeAllEventsCta seeAllEventsCta) {
            Intrinsics.checkNotNullParameter(subHeader, "subHeader");
            Intrinsics.checkNotNullParameter(seeAllEventsCta, "seeAllEventsCta");
            this.header = str;
            this.subHeader = subHeader;
            this.body = list;
            this.albumCarousel = albumCarousel;
            this.seeAllEventsCta = seeAllEventsCta;
        }

        /* renamed from: a, reason: from getter */
        public final AlbumCarousel getAlbumCarousel() {
            return this.albumCarousel;
        }

        /* renamed from: b */
        public final List<String> m177815b() {
            return this.body;
        }

        /* renamed from: c, reason: from getter */
        public final String getHeader() {
            return this.header;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final SeeAllEventsCta getSeeAllEventsCta() {
            return this.seeAllEventsCta;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String getSubHeader() {
            return this.subHeader;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EventsRecommendation)) {
                return false;
            }
            EventsRecommendation eventsRecommendation = (EventsRecommendation) other;
            return Intrinsics.m123810e(this.header, eventsRecommendation.header) && Intrinsics.m123810e(this.subHeader, eventsRecommendation.subHeader) && Intrinsics.m123810e(this.body, eventsRecommendation.body) && Intrinsics.m123810e(this.albumCarousel, eventsRecommendation.albumCarousel) && Intrinsics.m123810e(this.seeAllEventsCta, eventsRecommendation.seeAllEventsCta);
        }

        public int hashCode() {
            String str = this.header;
            int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.subHeader.hashCode()) * 31;
            List<String> list = this.body;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            AlbumCarousel albumCarousel = this.albumCarousel;
            return ((iHashCode2 + (albumCarousel != null ? albumCarousel.hashCode() : 0)) * 31) + this.seeAllEventsCta.hashCode();
        }

        @NotNull
        public String toString() {
            return "EventsRecommendation(header=" + this.header + ", subHeader=" + this.subHeader + ", body=" + this.body + ", albumCarousel=" + this.albumCarousel + ", seeAllEventsCta=" + this.seeAllEventsCta + ")";
        }
    }

    /* compiled from: SharedUIAndroid_EventsRecommendationQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lo50/a$g;", "", "", "__typename", "Lt50/j3;", "tripsUILinkButton", "<init>", "(Ljava/lang/String;Lt50/j3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lt50/j3;", "()Lt50/j3;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: o50.a$g, reason: from toString */
    public static final /* data */ class SeeAllEventsCta {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUILinkButton tripsUILinkButton;

        public SeeAllEventsCta(@NotNull String __typename, @NotNull TripsUILinkButton tripsUILinkButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUILinkButton, "tripsUILinkButton");
            this.__typename = __typename;
            this.tripsUILinkButton = tripsUILinkButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUILinkButton getTripsUILinkButton() {
            return this.tripsUILinkButton;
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
            if (!(other instanceof SeeAllEventsCta)) {
                return false;
            }
            SeeAllEventsCta seeAllEventsCta = (SeeAllEventsCta) other;
            return Intrinsics.m123810e(this.__typename, seeAllEventsCta.__typename) && Intrinsics.m123810e(this.tripsUILinkButton, seeAllEventsCta.tripsUILinkButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUILinkButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "SeeAllEventsCta(__typename=" + this.__typename + ", tripsUILinkButton=" + this.tripsUILinkButton + ")";
        }
    }

    public SharedUIAndroid_EventsRecommendationQuery(@NotNull ContextInput context, @NotNull EventsRecommendationRequestInput eventsRecommendationRequest) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(eventsRecommendationRequest, "eventsRecommendationRequest");
        this.context = context;
        this.eventsRecommendationRequest = eventsRecommendationRequest;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C59487d.f236322a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EventsRecommendationRequestInput getEventsRecommendationRequest() {
        return this.eventsRecommendationRequest;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m177810a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SharedUIAndroid_EventsRecommendationQuery)) {
            return false;
        }
        SharedUIAndroid_EventsRecommendationQuery sharedUIAndroid_EventsRecommendationQuery = (SharedUIAndroid_EventsRecommendationQuery) other;
        return Intrinsics.m123810e(this.context, sharedUIAndroid_EventsRecommendationQuery.context) && Intrinsics.m123810e(this.eventsRecommendationRequest, sharedUIAndroid_EventsRecommendationQuery.eventsRecommendationRequest);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.eventsRecommendationRequest.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "ee401877b380c4e8ca81114fd347981cb320f07c6a34f48df9274bddb9b6806f";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "SharedUIAndroid_EventsRecommendationQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C67917a.f271531a.m213202a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C59490g.f236331a.m186041a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "SharedUIAndroid_EventsRecommendationQuery(context=" + this.context + ", eventsRecommendationRequest=" + this.eventsRecommendationRequest + ")";
    }
}
