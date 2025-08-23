package d50;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import e50.C24033d;
import e50.C24036g;
import f50.TripsUIBabyQuipCarouselButton;
import f50.TripsUIBabyQuipCarouselItem;
import f50.TripsUICarousel;
import h50.C31363a;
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
import md0.BabyQuipCarouselRequestInput;
import md0.ContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: SharedUIAndroid_BabyQuipCarouselQuery.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0087\b\u0018\u0000 +2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0007,%+(-./B\u0017\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\n\u001a\u00020\tH\u0016¢\u0006\u0004\b\n\u0010\u000bJ\u000f\u0010\f\u001a\u00020\tH\u0016¢\u0006\u0004\b\f\u0010\u000bJ\u000f\u0010\r\u001a\u00020\tH\u0016¢\u0006\u0004\b\r\u0010\u000bJ'\u0010\u0015\u001a\u00020\u00142\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0015\u0010\u0016J\u0015\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u000f\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001b\u0010\u001cJ\u0010\u0010\u001d\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u000bJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010#\u001a\u00020\u00122\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b#\u0010$R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b%\u0010'R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*¨\u00060"}, m122960d2 = {"Ld50/a;", "Lma/y0;", "Ld50/a$e;", "Lmd0/wm;", "babyQuipCarouselRequest", "Lmd0/u40;", "context", "<init>", "(Lmd0/wm;Lmd0/u40;)V", "", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/wm;", "()Lmd0/wm;", "b", "Lmd0/u40;", "()Lmd0/u40;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "e", "g", PhoneLaunchActivity.TAG, "d", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: d50.a, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class SharedUIAndroid_BabyQuipCarouselQuery implements InterfaceC46510y0<Data> {

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: d */
    public static final int f73293d = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final BabyQuipCarouselRequestInput babyQuipCarouselRequest;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* compiled from: SharedUIAndroid_BabyQuipCarouselQuery.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001c\u001a\u0004\b\u0015\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001e\u001a\u0004\b\u0018\u0010\u001f¨\u0006 "}, m122960d2 = {"Ld50/a$a;", "", "", "primary", "", "secondaries", "Ld50/a$c;", "categoriesCarousel", "Ld50/a$f;", "exploreButton", "<init>", "(Ljava/lang/String;Ljava/util/List;Ld50/a$c;Ld50/a$f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ljava/util/List;", "d", "()Ljava/util/List;", "Ld50/a$c;", "()Ld50/a$c;", "Ld50/a$f;", "()Ld50/a$f;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: d50.a$a, reason: from toString */
    public static final /* data */ class BabyQuipCarousel {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String primary;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<String> secondaries;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final CategoriesCarousel categoriesCarousel;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final ExploreButton exploreButton;

        public BabyQuipCarousel(@NotNull String primary, @NotNull List<String> secondaries, @NotNull CategoriesCarousel categoriesCarousel, ExploreButton exploreButton) {
            Intrinsics.checkNotNullParameter(primary, "primary");
            Intrinsics.checkNotNullParameter(secondaries, "secondaries");
            Intrinsics.checkNotNullParameter(categoriesCarousel, "categoriesCarousel");
            this.primary = primary;
            this.secondaries = secondaries;
            this.categoriesCarousel = categoriesCarousel;
            this.exploreButton = exploreButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CategoriesCarousel getCategoriesCarousel() {
            return this.categoriesCarousel;
        }

        /* renamed from: b, reason: from getter */
        public final ExploreButton getExploreButton() {
            return this.exploreButton;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getPrimary() {
            return this.primary;
        }

        @NotNull
        /* renamed from: d */
        public final List<String> m62447d() {
            return this.secondaries;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BabyQuipCarousel)) {
                return false;
            }
            BabyQuipCarousel babyQuipCarousel = (BabyQuipCarousel) other;
            return Intrinsics.m123810e(this.primary, babyQuipCarousel.primary) && Intrinsics.m123810e(this.secondaries, babyQuipCarousel.secondaries) && Intrinsics.m123810e(this.categoriesCarousel, babyQuipCarousel.categoriesCarousel) && Intrinsics.m123810e(this.exploreButton, babyQuipCarousel.exploreButton);
        }

        public int hashCode() {
            int iHashCode = ((((this.primary.hashCode() * 31) + this.secondaries.hashCode()) * 31) + this.categoriesCarousel.hashCode()) * 31;
            ExploreButton exploreButton = this.exploreButton;
            return iHashCode + (exploreButton == null ? 0 : exploreButton.hashCode());
        }

        @NotNull
        public String toString() {
            return "BabyQuipCarousel(primary=" + this.primary + ", secondaries=" + this.secondaries + ", categoriesCarousel=" + this.categoriesCarousel + ", exploreButton=" + this.exploreButton + ")";
        }
    }

    /* compiled from: SharedUIAndroid_BabyQuipCarouselQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ld50/a$b;", "", "", "__typename", "Lf50/l;", "tripsUICarousel", "<init>", "(Ljava/lang/String;Lf50/l;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lf50/l;", "()Lf50/l;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: d50.a$b, reason: from toString */
    public static final /* data */ class Carousel {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUICarousel tripsUICarousel;

        public Carousel(@NotNull String __typename, @NotNull TripsUICarousel tripsUICarousel) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUICarousel, "tripsUICarousel");
            this.__typename = __typename;
            this.tripsUICarousel = tripsUICarousel;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUICarousel getTripsUICarousel() {
            return this.tripsUICarousel;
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
            return Intrinsics.m123810e(this.__typename, carousel.__typename) && Intrinsics.m123810e(this.tripsUICarousel, carousel.tripsUICarousel);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUICarousel.hashCode();
        }

        @NotNull
        public String toString() {
            return "Carousel(__typename=" + this.__typename + ", tripsUICarousel=" + this.tripsUICarousel + ")";
        }
    }

    /* compiled from: SharedUIAndroid_BabyQuipCarouselQuery.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Ld50/a$c;", "", "Ld50/a$b;", "carousel", "", "Ld50/a$g;", "items", "<init>", "(Ld50/a$b;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ld50/a$b;", "()Ld50/a$b;", "b", "Ljava/util/List;", "()Ljava/util/List;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: d50.a$c, reason: from toString */
    public static final /* data */ class CategoriesCarousel {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Carousel carousel;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Item> items;

        public CategoriesCarousel(@NotNull Carousel carousel, @NotNull List<Item> items) {
            Intrinsics.checkNotNullParameter(carousel, "carousel");
            Intrinsics.checkNotNullParameter(items, "items");
            this.carousel = carousel;
            this.items = items;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Carousel getCarousel() {
            return this.carousel;
        }

        @NotNull
        /* renamed from: b */
        public final List<Item> m62451b() {
            return this.items;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CategoriesCarousel)) {
                return false;
            }
            CategoriesCarousel categoriesCarousel = (CategoriesCarousel) other;
            return Intrinsics.m123810e(this.carousel, categoriesCarousel.carousel) && Intrinsics.m123810e(this.items, categoriesCarousel.items);
        }

        public int hashCode() {
            return (this.carousel.hashCode() * 31) + this.items.hashCode();
        }

        @NotNull
        public String toString() {
            return "CategoriesCarousel(carousel=" + this.carousel + ", items=" + this.items + ")";
        }
    }

    /* compiled from: SharedUIAndroid_BabyQuipCarouselQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Ld50/a$d;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: d50.a$d, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m62452a() {
            return "query SharedUIAndroid_BabyQuipCarouselQuery($babyQuipCarouselRequest: BabyQuipCarouselRequestInput!, $context: ContextInput!) { babyQuipCarousel(babyQuipCarouselRequest: $babyQuipCarouselRequest, context: $context) { primary secondaries categoriesCarousel { carousel { __typename ...tripsUICarousel } items { __typename ...tripsUIBabyQuipCarouselItem } } exploreButton { __typename ...tripsUIBabyQuipCarouselButton } } }  fragment egClickStreamEvent on EGClickstreamEvent { eventCategory eventName eventType eventVersion actionLocation }  fragment tripsUIEGClickstreamEvent on TripsUIEGClickstreamEvent { actionLocation actionReason eventCategory eventName eventType eventVersion }  fragment tripsUIClickstreamAnalytics on TripsUIClickstreamAnalytics { deprecatedEvent: event { __typename ...egClickStreamEvent } clickstreamEvent { __typename ...tripsUIEGClickstreamEvent } payload }  fragment tripsUICarousel on TripsUICarousel { analytics { __typename ...tripsUIClickstreamAnalytics } nextButton { accessibility analytics { __typename ...tripsUIClickstreamAnalytics } } prevButton { accessibility analytics { __typename ...tripsUIClickstreamAnalytics } } accessibilityHeader }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment tripsUISheetToolbar on TripsUISheetToolbar { title closeText closeAccessibility closeAnalytics { __typename ...clientSideAnalytics } closeClickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment icon on Icon { id description size token theme title spotLight }  fragment uisPrimeClientSideAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment tripsUIButton on TripsUIButton { accessibility disabled icon { __typename ...icon } primary clickAnalytics: analytics { __typename ...uisPrimeClientSideAnalytics } clickstreamAnalytics { __typename ...tripsUIClickstreamAnalytics } }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment tripsUiLinkAction on TripsUILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUILinkActionButton on TripsUILinkActionButton { button { __typename ...tripsUIButton } linkAction { __typename ...tripsUiLinkAction } }  fragment tripsUIThirdPartyConsentSheet on TripsUIThirdPartyConsentSheet { toolbar { __typename ...tripsUISheetToolbar } image { url description } primary secondaries redirectInstructions { __typename ...egdsPlainText } footerText footer { __typename ...egdsPlainText } consentButton { __typename ...tripsUILinkActionButton } analytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUIBabyQuipCarouselItem on TripsUIBabyQuipCarouselItem { primary secondaries consentSheet { __typename ...tripsUIThirdPartyConsentSheet } image { url description } analytics { __typename ...tripsUIClickstreamAnalytics } accessibility }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment tripsUIMessagingCard on TripsUIMessagingCard { primary secondaries icon { __typename ...UIGraphicFragment } }  fragment tripsUIMessagingLinkActionCard on TripsUIMessagingLinkActionCard { __typename ...tripsUIMessagingCard trailingIcon { __typename ...icon } link { __typename ...tripsUiLinkAction } backgroundTheme analytics { __typename ...tripsUIClickstreamAnalytics } }  fragment tripsUIBabyQuipCarouselButton on TripsUIBabyQuipCarouselButton { consentSheet { __typename ...tripsUIThirdPartyConsentSheet } action { __typename ... on TripsUIMessagingLinkActionCard { __typename ...tripsUIMessagingLinkActionCard } ... on TripsUILinkActionButton { __typename ...tripsUILinkActionButton } } }";
        }

        public Companion() {
        }
    }

    /* compiled from: SharedUIAndroid_BabyQuipCarouselQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ld50/a$e;", "Lma/y0$a;", "Ld50/a$a;", "babyQuipCarousel", "<init>", "(Ld50/a$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ld50/a$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ld50/a$a;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: d50.a$e, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final BabyQuipCarousel babyQuipCarousel;

        public Data(BabyQuipCarousel babyQuipCarousel) {
            this.babyQuipCarousel = babyQuipCarousel;
        }

        /* renamed from: a, reason: from getter */
        public final BabyQuipCarousel getBabyQuipCarousel() {
            return this.babyQuipCarousel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.babyQuipCarousel, ((Data) other).babyQuipCarousel);
        }

        public int hashCode() {
            BabyQuipCarousel babyQuipCarousel = this.babyQuipCarousel;
            if (babyQuipCarousel == null) {
                return 0;
            }
            return babyQuipCarousel.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(babyQuipCarousel=" + this.babyQuipCarousel + ")";
        }
    }

    /* compiled from: SharedUIAndroid_BabyQuipCarouselQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ld50/a$f;", "", "", "__typename", "Lf50/a;", "tripsUIBabyQuipCarouselButton", "<init>", "(Ljava/lang/String;Lf50/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lf50/a;", "()Lf50/a;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: d50.a$f, reason: from toString */
    public static final /* data */ class ExploreButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIBabyQuipCarouselButton tripsUIBabyQuipCarouselButton;

        public ExploreButton(@NotNull String __typename, @NotNull TripsUIBabyQuipCarouselButton tripsUIBabyQuipCarouselButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIBabyQuipCarouselButton, "tripsUIBabyQuipCarouselButton");
            this.__typename = __typename;
            this.tripsUIBabyQuipCarouselButton = tripsUIBabyQuipCarouselButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIBabyQuipCarouselButton getTripsUIBabyQuipCarouselButton() {
            return this.tripsUIBabyQuipCarouselButton;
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
            if (!(other instanceof ExploreButton)) {
                return false;
            }
            ExploreButton exploreButton = (ExploreButton) other;
            return Intrinsics.m123810e(this.__typename, exploreButton.__typename) && Intrinsics.m123810e(this.tripsUIBabyQuipCarouselButton, exploreButton.tripsUIBabyQuipCarouselButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIBabyQuipCarouselButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "ExploreButton(__typename=" + this.__typename + ", tripsUIBabyQuipCarouselButton=" + this.tripsUIBabyQuipCarouselButton + ")";
        }
    }

    /* compiled from: SharedUIAndroid_BabyQuipCarouselQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ld50/a$g;", "", "", "__typename", "Lf50/g;", "tripsUIBabyQuipCarouselItem", "<init>", "(Ljava/lang/String;Lf50/g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lf50/g;", "()Lf50/g;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: d50.a$g, reason: from toString */
    public static final /* data */ class Item {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIBabyQuipCarouselItem tripsUIBabyQuipCarouselItem;

        public Item(@NotNull String __typename, @NotNull TripsUIBabyQuipCarouselItem tripsUIBabyQuipCarouselItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIBabyQuipCarouselItem, "tripsUIBabyQuipCarouselItem");
            this.__typename = __typename;
            this.tripsUIBabyQuipCarouselItem = tripsUIBabyQuipCarouselItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIBabyQuipCarouselItem getTripsUIBabyQuipCarouselItem() {
            return this.tripsUIBabyQuipCarouselItem;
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
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return Intrinsics.m123810e(this.__typename, item.__typename) && Intrinsics.m123810e(this.tripsUIBabyQuipCarouselItem, item.tripsUIBabyQuipCarouselItem);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIBabyQuipCarouselItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "Item(__typename=" + this.__typename + ", tripsUIBabyQuipCarouselItem=" + this.tripsUIBabyQuipCarouselItem + ")";
        }
    }

    public SharedUIAndroid_BabyQuipCarouselQuery(@NotNull BabyQuipCarouselRequestInput babyQuipCarouselRequest, @NotNull ContextInput context) {
        Intrinsics.checkNotNullParameter(babyQuipCarouselRequest, "babyQuipCarouselRequest");
        Intrinsics.checkNotNullParameter(context, "context");
        this.babyQuipCarouselRequest = babyQuipCarouselRequest;
        this.context = context;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final BabyQuipCarouselRequestInput getBabyQuipCarouselRequest() {
        return this.babyQuipCarouselRequest;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C24033d.f84753a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m62452a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SharedUIAndroid_BabyQuipCarouselQuery)) {
            return false;
        }
        SharedUIAndroid_BabyQuipCarouselQuery sharedUIAndroid_BabyQuipCarouselQuery = (SharedUIAndroid_BabyQuipCarouselQuery) other;
        return Intrinsics.m123810e(this.babyQuipCarouselRequest, sharedUIAndroid_BabyQuipCarouselQuery.babyQuipCarouselRequest) && Intrinsics.m123810e(this.context, sharedUIAndroid_BabyQuipCarouselQuery.context);
    }

    public int hashCode() {
        return (this.babyQuipCarouselRequest.hashCode() * 31) + this.context.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "e4fb628fb01286badf7444cfb7cb6ffa94e395361b1e95758ffec6b8b4d3aa38";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "SharedUIAndroid_BabyQuipCarouselQuery";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C31363a.f117500a.m93462a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C24036g.f84762a.m70793a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "SharedUIAndroid_BabyQuipCarouselQuery(babyQuipCarouselRequest=" + this.babyQuipCarouselRequest + ", context=" + this.context + ")";
    }
}
