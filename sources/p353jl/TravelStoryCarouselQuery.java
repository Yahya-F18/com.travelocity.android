package p353jl;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import java.util.List;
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
import md0.qc2;
import md0.v33;
import nl.C55391f;
import org.jetbrains.annotations.NotNull;
import p383kl.C40689c0;
import p383kl.C40742x;
import p410ll.EGDSStandardLink;
import p410ll.VideoFragment;
import qa.InterfaceC62145g;

/* compiled from: TravelStoryCarouselQuery.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u0010\b\u0087\b\u0018\u0000 ,2\b\u0012\u0004\u0012\u00020\u00020\u0001:\b-.&/01),B!\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0010\b\u0002\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\u000b\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\r\u001a\u00020\nH\u0016¢\u0006\u0004\b\r\u0010\fJ\u000f\u0010\u000e\u001a\u00020\nH\u0016¢\u0006\u0004\b\u000e\u0010\fJ'\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u0015\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018H\u0016¢\u0006\u0004\b\u0019\u0010\u001aJ\u000f\u0010\u001c\u001a\u00020\u001bH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001e\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u001e\u0010\fJ\u0010\u0010 \u001a\u00020\u001fHÖ\u0001¢\u0006\u0004\b \u0010!J\u001a\u0010$\u001a\u00020\u00132\b\u0010#\u001a\u0004\u0018\u00010\"HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b&\u0010(R\u001f\u0010\u0007\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+¨\u00062"}, m122960d2 = {"Ljl/f;", "Lma/y0;", "Ljl/f$d;", "Lmd0/u40;", "context", "Lma/w0;", "Lmd0/qc2;", "moduleName", "<init>", "(Lmd0/u40;Lma/w0;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "()Lmd0/u40;", "b", "Lma/w0;", "()Lma/w0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "e", "g", PhoneLaunchActivity.TAG, "h", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jl.f, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class TravelStoryCarouselQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f142204d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<qc2> moduleName;

    /* compiled from: TravelStoryCarouselQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljl/f$a;", "", "", "__typename", "Lll/r4;", "videoFragment", "<init>", "(Ljava/lang/String;Lll/r4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lll/r4;", "()Lll/r4;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jl.f$a, reason: from toString */
    public static final /* data */ class Carousel {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final VideoFragment videoFragment;

        public Carousel(@NotNull String __typename, @NotNull VideoFragment videoFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(videoFragment, "videoFragment");
            this.__typename = __typename;
            this.videoFragment = videoFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final VideoFragment getVideoFragment() {
            return this.videoFragment;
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
            return Intrinsics.m123810e(this.__typename, carousel.__typename) && Intrinsics.m123810e(this.videoFragment, carousel.videoFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.videoFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Carousel(__typename=" + this.__typename + ", videoFragment=" + this.videoFragment + ")";
        }
    }

    /* compiled from: TravelStoryCarouselQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljl/f$b;", "", "", "__typename", "Lke/l;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/l;", "()Lke/l;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jl.f$b, reason: from toString */
    public static final /* data */ class ClientSideAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ke.ClientSideAnalytics clientSideAnalytics;

        public ClientSideAnalytics(@NotNull String __typename, @NotNull ke.ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.__typename = __typename;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ke.ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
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
            if (!(other instanceof ClientSideAnalytics)) {
                return false;
            }
            ClientSideAnalytics clientSideAnalytics = (ClientSideAnalytics) other;
            return Intrinsics.m123810e(this.__typename, clientSideAnalytics.__typename) && Intrinsics.m123810e(this.clientSideAnalytics, clientSideAnalytics.clientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClientSideAnalytics(__typename=" + this.__typename + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: TravelStoryCarouselQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Ljl/f$c;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jl.f$c, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m110740a() {
            return "query TravelStoryCarousel($context: ContextInput!, $moduleName: ModuleNames) { travelStoryCarousel(context: $context, moduleName: $moduleName) { title subtitle carousel { __typename ...videoFragment } watchAllItem { watchAllTitle videoContentSection { __typename ...videoFragment } } watchMoreVideosLink { __typename ...EGDSStandardLink } clientSideAnalytics { __typename ...clientSideAnalytics } } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment UriFragment on HttpURI { value relativePath }  fragment UILinkActionFragmentTravelStory on UILinkAction { resource { __typename ...UriFragment } }  fragment uiActionFragmentTravelStory on TravelStoryUIAction { deeplink { __typename ...UILinkActionFragmentTravelStory } }  fragment videoFragment on TravelStoryVideoContentSection { caption place regionId videoTypeBadge { text theme } videoTypeIcon { id } creator { avatar { border image { __typename ...image } size } title subtitle } disclaimer video { description playPauseAnalytics { __typename ...clientSideAnalytics } thumbnail { value } thumbnailClickAnalytics { __typename ...clientSideAnalytics } url { value } } viewCount viewCountIcon { id size } carouselToFullPageLink { __typename ...uiActionFragmentTravelStory } }  fragment EGDSStandardLink on EGDSStandardLink { text size icon { token } iconPosition action { accessibility analytics { __typename ...clientSideAnalytics } resource { value } } }";
        }

        public Companion() {
        }
    }

    /* compiled from: TravelStoryCarouselQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ljl/f$d;", "Lma/y0$a;", "Ljl/f$e;", "travelStoryCarousel", "<init>", "(Ljl/f$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljl/f$e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljl/f$e;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jl.f$d, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final TravelStoryCarousel travelStoryCarousel;

        public Data(TravelStoryCarousel travelStoryCarousel) {
            this.travelStoryCarousel = travelStoryCarousel;
        }

        /* renamed from: a, reason: from getter */
        public final TravelStoryCarousel getTravelStoryCarousel() {
            return this.travelStoryCarousel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.travelStoryCarousel, ((Data) other).travelStoryCarousel);
        }

        public int hashCode() {
            TravelStoryCarousel travelStoryCarousel = this.travelStoryCarousel;
            if (travelStoryCarousel == null) {
                return 0;
            }
            return travelStoryCarousel.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(travelStoryCarousel=" + this.travelStoryCarousel + ")";
        }
    }

    /* compiled from: TravelStoryCarouselQuery.kt */
    @Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001BC\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u0011R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\u0011R\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0019\u0010\u001fR\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b\u001b\u0010 \u001a\u0004\b!\u0010\"R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b!\u0010#\u001a\u0004\b$\u0010%R\u0017\u0010\r\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b$\u0010&\u001a\u0004\b\u001c\u0010'¨\u0006("}, m122960d2 = {"Ljl/f$e;", "", "", "title", NotificationMessage.NOTIF_KEY_SUB_TITLE, "", "Ljl/f$a;", "carousel", "Ljl/f$g;", "watchAllItem", "Ljl/f$h;", "watchMoreVideosLink", "Ljl/f$b;", "clientSideAnalytics", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljl/f$g;Ljl/f$h;Ljl/f$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "Ljl/f$g;", "e", "()Ljl/f$g;", "Ljl/f$h;", PhoneLaunchActivity.TAG, "()Ljl/f$h;", "Ljl/f$b;", "()Ljl/f$b;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jl.f$e, reason: from toString */
    public static final /* data */ class TravelStoryCarousel {

        /* renamed from: g */
        public static final int f142212g = 8;

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String title;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String subtitle;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Carousel> carousel;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final WatchAllItem watchAllItem;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final WatchMoreVideosLink watchMoreVideosLink;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideAnalytics clientSideAnalytics;

        public TravelStoryCarousel(String str, String str2, @NotNull List<Carousel> carousel, @NotNull WatchAllItem watchAllItem, WatchMoreVideosLink watchMoreVideosLink, @NotNull ClientSideAnalytics clientSideAnalytics) {
            Intrinsics.checkNotNullParameter(carousel, "carousel");
            Intrinsics.checkNotNullParameter(watchAllItem, "watchAllItem");
            Intrinsics.checkNotNullParameter(clientSideAnalytics, "clientSideAnalytics");
            this.title = str;
            this.subtitle = str2;
            this.carousel = carousel;
            this.watchAllItem = watchAllItem;
            this.watchMoreVideosLink = watchMoreVideosLink;
            this.clientSideAnalytics = clientSideAnalytics;
        }

        @NotNull
        /* renamed from: a */
        public final List<Carousel> m110742a() {
            return this.carousel;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final ClientSideAnalytics getClientSideAnalytics() {
            return this.clientSideAnalytics;
        }

        /* renamed from: c, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        /* renamed from: d, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final WatchAllItem getWatchAllItem() {
            return this.watchAllItem;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof TravelStoryCarousel)) {
                return false;
            }
            TravelStoryCarousel travelStoryCarousel = (TravelStoryCarousel) other;
            return Intrinsics.m123810e(this.title, travelStoryCarousel.title) && Intrinsics.m123810e(this.subtitle, travelStoryCarousel.subtitle) && Intrinsics.m123810e(this.carousel, travelStoryCarousel.carousel) && Intrinsics.m123810e(this.watchAllItem, travelStoryCarousel.watchAllItem) && Intrinsics.m123810e(this.watchMoreVideosLink, travelStoryCarousel.watchMoreVideosLink) && Intrinsics.m123810e(this.clientSideAnalytics, travelStoryCarousel.clientSideAnalytics);
        }

        /* renamed from: f, reason: from getter */
        public final WatchMoreVideosLink getWatchMoreVideosLink() {
            return this.watchMoreVideosLink;
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.subtitle;
            int iHashCode2 = (((((iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31) + this.carousel.hashCode()) * 31) + this.watchAllItem.hashCode()) * 31;
            WatchMoreVideosLink watchMoreVideosLink = this.watchMoreVideosLink;
            return ((iHashCode2 + (watchMoreVideosLink != null ? watchMoreVideosLink.hashCode() : 0)) * 31) + this.clientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "TravelStoryCarousel(title=" + this.title + ", subtitle=" + this.subtitle + ", carousel=" + this.carousel + ", watchAllItem=" + this.watchAllItem + ", watchMoreVideosLink=" + this.watchMoreVideosLink + ", clientSideAnalytics=" + this.clientSideAnalytics + ")";
        }
    }

    /* compiled from: TravelStoryCarouselQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljl/f$f;", "", "", "__typename", "Lll/r4;", "videoFragment", "<init>", "(Ljava/lang/String;Lll/r4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lll/r4;", "()Lll/r4;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jl.f$f, reason: from toString */
    public static final /* data */ class VideoContentSection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final VideoFragment videoFragment;

        public VideoContentSection(@NotNull String __typename, @NotNull VideoFragment videoFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(videoFragment, "videoFragment");
            this.__typename = __typename;
            this.videoFragment = videoFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final VideoFragment getVideoFragment() {
            return this.videoFragment;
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
            if (!(other instanceof VideoContentSection)) {
                return false;
            }
            VideoContentSection videoContentSection = (VideoContentSection) other;
            return Intrinsics.m123810e(this.__typename, videoContentSection.__typename) && Intrinsics.m123810e(this.videoFragment, videoContentSection.videoFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.videoFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "VideoContentSection(__typename=" + this.__typename + ", videoFragment=" + this.videoFragment + ")";
        }
    }

    /* compiled from: TravelStoryCarouselQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljl/f$g;", "", "", "watchAllTitle", "Ljl/f$f;", "videoContentSection", "<init>", "(Ljava/lang/String;Ljl/f$f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljl/f$f;", "()Ljl/f$f;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jl.f$g, reason: from toString */
    public static final /* data */ class WatchAllItem {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String watchAllTitle;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final VideoContentSection videoContentSection;

        public WatchAllItem(@NotNull String watchAllTitle, @NotNull VideoContentSection videoContentSection) {
            Intrinsics.checkNotNullParameter(watchAllTitle, "watchAllTitle");
            Intrinsics.checkNotNullParameter(videoContentSection, "videoContentSection");
            this.watchAllTitle = watchAllTitle;
            this.videoContentSection = videoContentSection;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final VideoContentSection getVideoContentSection() {
            return this.videoContentSection;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getWatchAllTitle() {
            return this.watchAllTitle;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WatchAllItem)) {
                return false;
            }
            WatchAllItem watchAllItem = (WatchAllItem) other;
            return Intrinsics.m123810e(this.watchAllTitle, watchAllItem.watchAllTitle) && Intrinsics.m123810e(this.videoContentSection, watchAllItem.videoContentSection);
        }

        public int hashCode() {
            return (this.watchAllTitle.hashCode() * 31) + this.videoContentSection.hashCode();
        }

        @NotNull
        public String toString() {
            return "WatchAllItem(watchAllTitle=" + this.watchAllTitle + ", videoContentSection=" + this.videoContentSection + ")";
        }
    }

    /* compiled from: TravelStoryCarouselQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljl/f$h;", "", "", "__typename", "Lll/u0;", "eGDSStandardLink", "<init>", "(Ljava/lang/String;Lll/u0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lll/u0;", "()Lll/u0;", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jl.f$h, reason: from toString */
    public static final /* data */ class WatchMoreVideosLink {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSStandardLink eGDSStandardLink;

        public WatchMoreVideosLink(@NotNull String __typename, @NotNull EGDSStandardLink eGDSStandardLink) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSStandardLink, "eGDSStandardLink");
            this.__typename = __typename;
            this.eGDSStandardLink = eGDSStandardLink;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSStandardLink getEGDSStandardLink() {
            return this.eGDSStandardLink;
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
            if (!(other instanceof WatchMoreVideosLink)) {
                return false;
            }
            WatchMoreVideosLink watchMoreVideosLink = (WatchMoreVideosLink) other;
            return Intrinsics.m123810e(this.__typename, watchMoreVideosLink.__typename) && Intrinsics.m123810e(this.eGDSStandardLink, watchMoreVideosLink.eGDSStandardLink);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSStandardLink.hashCode();
        }

        @NotNull
        public String toString() {
            return "WatchMoreVideosLink(__typename=" + this.__typename + ", eGDSStandardLink=" + this.eGDSStandardLink + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public TravelStoryCarouselQuery(@NotNull ContextInput context, @NotNull AbstractC46506w0<? extends qc2> moduleName) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        this.context = context;
        this.moduleName = moduleName;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C40742x.f158474a, false, 1, null);
    }

    @NotNull
    /* renamed from: b */
    public final AbstractC46506w0<qc2> m110735b() {
        return this.moduleName;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m110740a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TravelStoryCarouselQuery)) {
            return false;
        }
        TravelStoryCarouselQuery travelStoryCarouselQuery = (TravelStoryCarouselQuery) other;
        return Intrinsics.m123810e(this.context, travelStoryCarouselQuery.context) && Intrinsics.m123810e(this.moduleName, travelStoryCarouselQuery.moduleName);
    }

    public int hashCode() {
        return (this.context.hashCode() * 31) + this.moduleName.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "379128ea30109c72f6df7f8a2e3b56cdd1bee5f8dc3d8935e9790e6ce1c216a0";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "TravelStoryCarousel";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C55391f.f219306a.m172511a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C40689c0.f158333a.m122240a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "TravelStoryCarouselQuery(context=" + this.context + ", moduleName=" + this.moduleName + ")";
    }

    public /* synthetic */ TravelStoryCarouselQuery(ContextInput contextInput, AbstractC46506w0 abstractC46506w0, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(contextInput, (i14 & 2) != 0 ? AbstractC46506w0.a.f186573b : abstractC46506w0);
    }
}
