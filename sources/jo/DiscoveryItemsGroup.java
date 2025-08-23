package jo;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ge.EgdsCarousel;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: DiscoveryItemsGroup.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001c\b\u0086\b\u0018\u00002\u00020\u0001:\t$&8\u0013(, .\"BQ\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012Jh\u0010\u0013\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÆ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u0010\u0010\u0019\u001a\u00020\u0018HÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u001a\u0010\u001e\u001a\u00020\u001d2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001bHÖ\u0003¢\u0006\u0004\b\u001e\u0010\u001fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b \u0010*R\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\b8\u0006¢\u0006\f\n\u0004\b\"\u0010+\u001a\u0004\b,\u0010-R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b.\u00100R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b&\u00101\u001a\u0004\b$\u00102R\"\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b3\u00104\u0012\u0004\b6\u00107\u001a\u0004\b(\u00105¨\u00069"}, m122960d2 = {"Ljo/y5;", "Lma/m0;", "Ljo/y5$e;", "heading", "Ljo/y5$i;", "secondaryHeading", "Ljo/y5$b;", "container", "", "Ljo/y5$a;", "cards", "Ljo/y5$f;", "impression", "Ljo/y5$c;", "footer", "Ljo/y5$d;", "footerLink", "<init>", "(Ljo/y5$e;Ljo/y5$i;Ljo/y5$b;Ljava/util/List;Ljo/y5$f;Ljo/y5$c;Ljo/y5$d;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljo/y5$e;Ljo/y5$i;Ljo/y5$b;Ljava/util/List;Ljo/y5$f;Ljo/y5$c;Ljo/y5$d;)Ljo/y5;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljo/y5$e;", "g", "()Ljo/y5$e;", "e", "Ljo/y5$i;", "i", "()Ljo/y5$i;", PhoneLaunchActivity.TAG, "Ljo/y5$b;", "()Ljo/y5$b;", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "h", "Ljo/y5$f;", "()Ljo/y5$f;", "Ljo/y5$c;", "()Ljo/y5$c;", "j", "Ljo/y5$d;", "()Ljo/y5$d;", "getFooterLink$annotations", "()V", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jo.y5, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class DiscoveryItemsGroup implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Heading heading;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final SecondaryHeading secondaryHeading;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Container container;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Card> cards;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final Impression impression;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final Footer footer;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final FooterLink footerLink;

    /* compiled from: DiscoveryItemsGroup.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Ljo/y5$a;", "", "", "__typename", "Ljo/b2;", "discoveryCard", "<init>", "(Ljava/lang/String;Ljo/b2;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljo/b2;)Ljo/y5$a;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "b", "Ljo/b2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljo/b2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo.y5$a, reason: from toString */
    public static final /* data */ class Card {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DiscoveryCard discoveryCard;

        public Card(@NotNull String __typename, @NotNull DiscoveryCard discoveryCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(discoveryCard, "discoveryCard");
            this.__typename = __typename;
            this.discoveryCard = discoveryCard;
        }

        /* renamed from: b */
        public static /* synthetic */ Card m112626b(Card card, String str, DiscoveryCard c37353b2, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = card.__typename;
            }
            if ((i14 & 2) != 0) {
                c37353b2 = card.discoveryCard;
            }
            return card.m112627a(str, c37353b2);
        }

        @NotNull
        /* renamed from: a */
        public final Card m112627a(@NotNull String __typename, @NotNull DiscoveryCard discoveryCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(discoveryCard, "discoveryCard");
            return new Card(__typename, discoveryCard);
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final DiscoveryCard getDiscoveryCard() {
            return this.discoveryCard;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Card)) {
                return false;
            }
            Card card = (Card) other;
            return Intrinsics.m123810e(this.__typename, card.__typename) && Intrinsics.m123810e(this.discoveryCard, card.discoveryCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.discoveryCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "Card(__typename=" + this.__typename + ", discoveryCard=" + this.discoveryCard + ")";
        }
    }

    /* compiled from: DiscoveryItemsGroup.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Ljo/y5$b;", "", "", "__typename", "Ljo/y5$h;", "onEGDSCarousel", "Ljo/y5$g;", "onDiscoveryContainer", "<init>", "(Ljava/lang/String;Ljo/y5$h;Ljo/y5$g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ljo/y5$h;", "()Ljo/y5$h;", "Ljo/y5$g;", "()Ljo/y5$g;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo.y5$b, reason: from toString */
    public static final /* data */ class Container {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnEGDSCarousel onEGDSCarousel;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final OnDiscoveryContainer onDiscoveryContainer;

        public Container(@NotNull String __typename, OnEGDSCarousel onEGDSCarousel, OnDiscoveryContainer onDiscoveryContainer) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onEGDSCarousel = onEGDSCarousel;
            this.onDiscoveryContainer = onDiscoveryContainer;
        }

        /* renamed from: a, reason: from getter */
        public final OnDiscoveryContainer getOnDiscoveryContainer() {
            return this.onDiscoveryContainer;
        }

        /* renamed from: b, reason: from getter */
        public final OnEGDSCarousel getOnEGDSCarousel() {
            return this.onEGDSCarousel;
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
            if (!(other instanceof Container)) {
                return false;
            }
            Container container = (Container) other;
            return Intrinsics.m123810e(this.__typename, container.__typename) && Intrinsics.m123810e(this.onEGDSCarousel, container.onEGDSCarousel) && Intrinsics.m123810e(this.onDiscoveryContainer, container.onDiscoveryContainer);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnEGDSCarousel onEGDSCarousel = this.onEGDSCarousel;
            int iHashCode2 = (iHashCode + (onEGDSCarousel == null ? 0 : onEGDSCarousel.hashCode())) * 31;
            OnDiscoveryContainer onDiscoveryContainer = this.onDiscoveryContainer;
            return iHashCode2 + (onDiscoveryContainer != null ? onDiscoveryContainer.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Container(__typename=" + this.__typename + ", onEGDSCarousel=" + this.onEGDSCarousel + ", onDiscoveryContainer=" + this.onDiscoveryContainer + ")";
        }
    }

    /* compiled from: DiscoveryItemsGroup.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljo/y5$c;", "", "", "__typename", "Ljo/p4;", "discoveryFooter", "<init>", "(Ljava/lang/String;Ljo/p4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljo/p4;", "()Ljo/p4;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo.y5$c, reason: from toString */
    public static final /* data */ class Footer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DiscoveryFooter discoveryFooter;

        public Footer(@NotNull String __typename, @NotNull DiscoveryFooter discoveryFooter) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(discoveryFooter, "discoveryFooter");
            this.__typename = __typename;
            this.discoveryFooter = discoveryFooter;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DiscoveryFooter getDiscoveryFooter() {
            return this.discoveryFooter;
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
            if (!(other instanceof Footer)) {
                return false;
            }
            Footer footer = (Footer) other;
            return Intrinsics.m123810e(this.__typename, footer.__typename) && Intrinsics.m123810e(this.discoveryFooter, footer.discoveryFooter);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.discoveryFooter.hashCode();
        }

        @NotNull
        public String toString() {
            return "Footer(__typename=" + this.__typename + ", discoveryFooter=" + this.discoveryFooter + ")";
        }
    }

    /* compiled from: DiscoveryItemsGroup.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljo/y5$d;", "", "", "__typename", "Ljo/o8;", "discoveryStandardLink", "<init>", "(Ljava/lang/String;Ljo/o8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljo/o8;", "()Ljo/o8;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo.y5$d, reason: from toString */
    public static final /* data */ class FooterLink {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DiscoveryStandardLink discoveryStandardLink;

        public FooterLink(@NotNull String __typename, @NotNull DiscoveryStandardLink discoveryStandardLink) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(discoveryStandardLink, "discoveryStandardLink");
            this.__typename = __typename;
            this.discoveryStandardLink = discoveryStandardLink;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DiscoveryStandardLink getDiscoveryStandardLink() {
            return this.discoveryStandardLink;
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
            if (!(other instanceof FooterLink)) {
                return false;
            }
            FooterLink footerLink = (FooterLink) other;
            return Intrinsics.m123810e(this.__typename, footerLink.__typename) && Intrinsics.m123810e(this.discoveryStandardLink, footerLink.discoveryStandardLink);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.discoveryStandardLink.hashCode();
        }

        @NotNull
        public String toString() {
            return "FooterLink(__typename=" + this.__typename + ", discoveryStandardLink=" + this.discoveryStandardLink + ")";
        }
    }

    /* compiled from: DiscoveryItemsGroup.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljo/y5$e;", "", "", "__typename", "Ljo/a5;", "discoveryHeading", "<init>", "(Ljava/lang/String;Ljo/a5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljo/a5;", "()Ljo/a5;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo.y5$e, reason: from toString */
    public static final /* data */ class Heading {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DiscoveryHeading discoveryHeading;

        public Heading(@NotNull String __typename, @NotNull DiscoveryHeading discoveryHeading) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(discoveryHeading, "discoveryHeading");
            this.__typename = __typename;
            this.discoveryHeading = discoveryHeading;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DiscoveryHeading getDiscoveryHeading() {
            return this.discoveryHeading;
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
            if (!(other instanceof Heading)) {
                return false;
            }
            Heading heading = (Heading) other;
            return Intrinsics.m123810e(this.__typename, heading.__typename) && Intrinsics.m123810e(this.discoveryHeading, heading.discoveryHeading);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.discoveryHeading.hashCode();
        }

        @NotNull
        public String toString() {
            return "Heading(__typename=" + this.__typename + ", discoveryHeading=" + this.discoveryHeading + ")";
        }
    }

    /* compiled from: DiscoveryItemsGroup.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljo/y5$f;", "", "", "__typename", "Ljo/c3;", "discoveryClientSideAnalytics", "<init>", "(Ljava/lang/String;Ljo/c3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljo/c3;", "()Ljo/c3;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo.y5$f, reason: from toString */
    public static final /* data */ class Impression {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DiscoveryClientSideAnalytics discoveryClientSideAnalytics;

        public Impression(@NotNull String __typename, @NotNull DiscoveryClientSideAnalytics discoveryClientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(discoveryClientSideAnalytics, "discoveryClientSideAnalytics");
            this.__typename = __typename;
            this.discoveryClientSideAnalytics = discoveryClientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DiscoveryClientSideAnalytics getDiscoveryClientSideAnalytics() {
            return this.discoveryClientSideAnalytics;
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
            if (!(other instanceof Impression)) {
                return false;
            }
            Impression impression = (Impression) other;
            return Intrinsics.m123810e(this.__typename, impression.__typename) && Intrinsics.m123810e(this.discoveryClientSideAnalytics, impression.discoveryClientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.discoveryClientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Impression(__typename=" + this.__typename + ", discoveryClientSideAnalytics=" + this.discoveryClientSideAnalytics + ")";
        }
    }

    /* compiled from: DiscoveryItemsGroup.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljo/y5$g;", "", "", "__typename", "Ljo/j3;", "discoveryContainer", "<init>", "(Ljava/lang/String;Ljo/j3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljo/j3;", "()Ljo/j3;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo.y5$g, reason: from toString */
    public static final /* data */ class OnDiscoveryContainer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DiscoveryContainer discoveryContainer;

        public OnDiscoveryContainer(@NotNull String __typename, @NotNull DiscoveryContainer discoveryContainer) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(discoveryContainer, "discoveryContainer");
            this.__typename = __typename;
            this.discoveryContainer = discoveryContainer;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DiscoveryContainer getDiscoveryContainer() {
            return this.discoveryContainer;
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
            if (!(other instanceof OnDiscoveryContainer)) {
                return false;
            }
            OnDiscoveryContainer onDiscoveryContainer = (OnDiscoveryContainer) other;
            return Intrinsics.m123810e(this.__typename, onDiscoveryContainer.__typename) && Intrinsics.m123810e(this.discoveryContainer, onDiscoveryContainer.discoveryContainer);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.discoveryContainer.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnDiscoveryContainer(__typename=" + this.__typename + ", discoveryContainer=" + this.discoveryContainer + ")";
        }
    }

    /* compiled from: DiscoveryItemsGroup.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljo/y5$h;", "", "", "__typename", "Lge/z1;", "egdsCarousel", "<init>", "(Ljava/lang/String;Lge/z1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/z1;", "()Lge/z1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo.y5$h, reason: from toString */
    public static final /* data */ class OnEGDSCarousel {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsCarousel egdsCarousel;

        public OnEGDSCarousel(@NotNull String __typename, @NotNull EgdsCarousel egdsCarousel) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsCarousel, "egdsCarousel");
            this.__typename = __typename;
            this.egdsCarousel = egdsCarousel;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsCarousel getEgdsCarousel() {
            return this.egdsCarousel;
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
            if (!(other instanceof OnEGDSCarousel)) {
                return false;
            }
            OnEGDSCarousel onEGDSCarousel = (OnEGDSCarousel) other;
            return Intrinsics.m123810e(this.__typename, onEGDSCarousel.__typename) && Intrinsics.m123810e(this.egdsCarousel, onEGDSCarousel.egdsCarousel);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsCarousel.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnEGDSCarousel(__typename=" + this.__typename + ", egdsCarousel=" + this.egdsCarousel + ")";
        }
    }

    /* compiled from: DiscoveryItemsGroup.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljo/y5$i;", "", "", "__typename", "Ljo/a8;", "discoverySecondaryHeading", "<init>", "(Ljava/lang/String;Ljo/a8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljo/a8;", "()Ljo/a8;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo.y5$i, reason: from toString */
    public static final /* data */ class SecondaryHeading {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DiscoverySecondaryHeading discoverySecondaryHeading;

        public SecondaryHeading(@NotNull String __typename, @NotNull DiscoverySecondaryHeading discoverySecondaryHeading) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(discoverySecondaryHeading, "discoverySecondaryHeading");
            this.__typename = __typename;
            this.discoverySecondaryHeading = discoverySecondaryHeading;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DiscoverySecondaryHeading getDiscoverySecondaryHeading() {
            return this.discoverySecondaryHeading;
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
            if (!(other instanceof SecondaryHeading)) {
                return false;
            }
            SecondaryHeading secondaryHeading = (SecondaryHeading) other;
            return Intrinsics.m123810e(this.__typename, secondaryHeading.__typename) && Intrinsics.m123810e(this.discoverySecondaryHeading, secondaryHeading.discoverySecondaryHeading);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.discoverySecondaryHeading.hashCode();
        }

        @NotNull
        public String toString() {
            return "SecondaryHeading(__typename=" + this.__typename + ", discoverySecondaryHeading=" + this.discoverySecondaryHeading + ")";
        }
    }

    public DiscoveryItemsGroup(Heading heading, SecondaryHeading secondaryHeading, Container container, @NotNull List<Card> cards, Impression impression, Footer footer, FooterLink footerLink) {
        Intrinsics.checkNotNullParameter(cards, "cards");
        this.heading = heading;
        this.secondaryHeading = secondaryHeading;
        this.container = container;
        this.cards = cards;
        this.impression = impression;
        this.footer = footer;
        this.footerLink = footerLink;
    }

    /* renamed from: b */
    public static /* synthetic */ DiscoveryItemsGroup m112617b(DiscoveryItemsGroup discoveryItemsGroup, Heading heading, SecondaryHeading secondaryHeading, Container container, List list, Impression impression, Footer footer, FooterLink footerLink, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            heading = discoveryItemsGroup.heading;
        }
        if ((i14 & 2) != 0) {
            secondaryHeading = discoveryItemsGroup.secondaryHeading;
        }
        if ((i14 & 4) != 0) {
            container = discoveryItemsGroup.container;
        }
        if ((i14 & 8) != 0) {
            list = discoveryItemsGroup.cards;
        }
        if ((i14 & 16) != 0) {
            impression = discoveryItemsGroup.impression;
        }
        if ((i14 & 32) != 0) {
            footer = discoveryItemsGroup.footer;
        }
        if ((i14 & 64) != 0) {
            footerLink = discoveryItemsGroup.footerLink;
        }
        Footer footer2 = footer;
        FooterLink footerLink2 = footerLink;
        Impression impression2 = impression;
        Container container2 = container;
        return discoveryItemsGroup.m112618a(heading, secondaryHeading, container2, list, impression2, footer2, footerLink2);
    }

    @NotNull
    /* renamed from: a */
    public final DiscoveryItemsGroup m112618a(Heading heading, SecondaryHeading secondaryHeading, Container container, @NotNull List<Card> cards, Impression impression, Footer footer, FooterLink footerLink) {
        Intrinsics.checkNotNullParameter(cards, "cards");
        return new DiscoveryItemsGroup(heading, secondaryHeading, container, cards, impression, footer, footerLink);
    }

    @NotNull
    /* renamed from: c */
    public final List<Card> m112619c() {
        return this.cards;
    }

    /* renamed from: d, reason: from getter */
    public final Container getContainer() {
        return this.container;
    }

    /* renamed from: e, reason: from getter */
    public final Footer getFooter() {
        return this.footer;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DiscoveryItemsGroup)) {
            return false;
        }
        DiscoveryItemsGroup discoveryItemsGroup = (DiscoveryItemsGroup) other;
        return Intrinsics.m123810e(this.heading, discoveryItemsGroup.heading) && Intrinsics.m123810e(this.secondaryHeading, discoveryItemsGroup.secondaryHeading) && Intrinsics.m123810e(this.container, discoveryItemsGroup.container) && Intrinsics.m123810e(this.cards, discoveryItemsGroup.cards) && Intrinsics.m123810e(this.impression, discoveryItemsGroup.impression) && Intrinsics.m123810e(this.footer, discoveryItemsGroup.footer) && Intrinsics.m123810e(this.footerLink, discoveryItemsGroup.footerLink);
    }

    /* renamed from: f, reason: from getter */
    public final FooterLink getFooterLink() {
        return this.footerLink;
    }

    /* renamed from: g, reason: from getter */
    public final Heading getHeading() {
        return this.heading;
    }

    /* renamed from: h, reason: from getter */
    public final Impression getImpression() {
        return this.impression;
    }

    public int hashCode() {
        Heading heading = this.heading;
        int iHashCode = (heading == null ? 0 : heading.hashCode()) * 31;
        SecondaryHeading secondaryHeading = this.secondaryHeading;
        int iHashCode2 = (iHashCode + (secondaryHeading == null ? 0 : secondaryHeading.hashCode())) * 31;
        Container container = this.container;
        int iHashCode3 = (((iHashCode2 + (container == null ? 0 : container.hashCode())) * 31) + this.cards.hashCode()) * 31;
        Impression impression = this.impression;
        int iHashCode4 = (iHashCode3 + (impression == null ? 0 : impression.hashCode())) * 31;
        Footer footer = this.footer;
        int iHashCode5 = (iHashCode4 + (footer == null ? 0 : footer.hashCode())) * 31;
        FooterLink footerLink = this.footerLink;
        return iHashCode5 + (footerLink != null ? footerLink.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final SecondaryHeading getSecondaryHeading() {
        return this.secondaryHeading;
    }

    @NotNull
    public String toString() {
        return "DiscoveryItemsGroup(heading=" + this.heading + ", secondaryHeading=" + this.secondaryHeading + ", container=" + this.container + ", cards=" + this.cards + ", impression=" + this.impression + ", footer=" + this.footer + ", footerLink=" + this.footerLink + ")";
    }
}
