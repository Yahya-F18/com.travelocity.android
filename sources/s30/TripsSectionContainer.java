package s30;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.ox1;
import md0.p40;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsSectionContainer.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u001fB[\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0011R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b\u001d\u0010 R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001e\u001a\u0004\b\u001a\u0010 R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010\u001b\u001a\u0004\b#\u0010\u0011R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b!\u0010&R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*¨\u0006+"}, m122960d2 = {"Ls30/ul;", "Lma/m0;", "", "__typename", "", "Ls30/ul$a;", "elements", "subheadings", "subTexts", "heading", "Lmd0/p40;", "theme", "Lmd0/ox1;", "layout", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Lmd0/p40;Lmd0/ox1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "g", "e", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", PhoneLaunchActivity.TAG, "h", "b", "i", "Lmd0/p40;", "()Lmd0/p40;", "j", "Lmd0/ox1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/ox1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.ul, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsSectionContainer implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Element> elements;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<String> subheadings;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final List<String> subTexts;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final String heading;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final p40 theme;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final ox1 layout;

    /* compiled from: TripsSectionContainer.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0015\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u0018\u0010\u001f¨\u0006 "}, m122960d2 = {"Ls30/ul$a;", "", "", "__typename", "Ls30/g5;", "tripsComposableElement", "Ls30/me;", "tripsMediaGallery", "Ls30/fa;", "tripsFlexContainer", "<init>", "(Ljava/lang/String;Ls30/g5;Ls30/me;Ls30/fa;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Ls30/g5;", "()Ls30/g5;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ls30/me;", "()Ls30/me;", "Ls30/fa;", "()Ls30/fa;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.ul$a, reason: from toString */
    public static final /* data */ class Element {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsComposableElement tripsComposableElement;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final TripsMediaGallery tripsMediaGallery;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final TripsFlexContainer tripsFlexContainer;

        public Element(@NotNull String __typename, @NotNull TripsComposableElement tripsComposableElement, TripsMediaGallery tripsMediaGallery, TripsFlexContainer c67322fa) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsComposableElement, "tripsComposableElement");
            this.__typename = __typename;
            this.tripsComposableElement = tripsComposableElement;
            this.tripsMediaGallery = tripsMediaGallery;
            this.tripsFlexContainer = c67322fa;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsComposableElement getTripsComposableElement() {
            return this.tripsComposableElement;
        }

        /* renamed from: b, reason: from getter */
        public final TripsFlexContainer getTripsFlexContainer() {
            return this.tripsFlexContainer;
        }

        /* renamed from: c, reason: from getter */
        public final TripsMediaGallery getTripsMediaGallery() {
            return this.tripsMediaGallery;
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
            if (!(other instanceof Element)) {
                return false;
            }
            Element element = (Element) other;
            return Intrinsics.m123810e(this.__typename, element.__typename) && Intrinsics.m123810e(this.tripsComposableElement, element.tripsComposableElement) && Intrinsics.m123810e(this.tripsMediaGallery, element.tripsMediaGallery) && Intrinsics.m123810e(this.tripsFlexContainer, element.tripsFlexContainer);
        }

        public int hashCode() {
            int iHashCode = ((this.__typename.hashCode() * 31) + this.tripsComposableElement.hashCode()) * 31;
            TripsMediaGallery tripsMediaGallery = this.tripsMediaGallery;
            int iHashCode2 = (iHashCode + (tripsMediaGallery == null ? 0 : tripsMediaGallery.hashCode())) * 31;
            TripsFlexContainer c67322fa = this.tripsFlexContainer;
            return iHashCode2 + (c67322fa != null ? c67322fa.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Element(__typename=" + this.__typename + ", tripsComposableElement=" + this.tripsComposableElement + ", tripsMediaGallery=" + this.tripsMediaGallery + ", tripsFlexContainer=" + this.tripsFlexContainer + ")";
        }
    }

    public TripsSectionContainer(@NotNull String __typename, @NotNull List<Element> elements, List<String> list, List<String> list2, String str, p40 p40Var, ox1 ox1Var) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(elements, "elements");
        this.__typename = __typename;
        this.elements = elements;
        this.subheadings = list;
        this.subTexts = list2;
        this.heading = str;
        this.theme = p40Var;
        this.layout = ox1Var;
    }

    @NotNull
    /* renamed from: a */
    public final List<Element> m212607a() {
        return this.elements;
    }

    /* renamed from: b, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    /* renamed from: c, reason: from getter */
    public final ox1 getLayout() {
        return this.layout;
    }

    /* renamed from: d */
    public final List<String> m212610d() {
        return this.subTexts;
    }

    /* renamed from: e */
    public final List<String> m212611e() {
        return this.subheadings;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsSectionContainer)) {
            return false;
        }
        TripsSectionContainer tripsSectionContainer = (TripsSectionContainer) other;
        return Intrinsics.m123810e(this.__typename, tripsSectionContainer.__typename) && Intrinsics.m123810e(this.elements, tripsSectionContainer.elements) && Intrinsics.m123810e(this.subheadings, tripsSectionContainer.subheadings) && Intrinsics.m123810e(this.subTexts, tripsSectionContainer.subTexts) && Intrinsics.m123810e(this.heading, tripsSectionContainer.heading) && this.theme == tripsSectionContainer.theme && this.layout == tripsSectionContainer.layout;
    }

    /* renamed from: f, reason: from getter */
    public final p40 getTheme() {
        return this.theme;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public int hashCode() {
        int iHashCode = ((this.__typename.hashCode() * 31) + this.elements.hashCode()) * 31;
        List<String> list = this.subheadings;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        List<String> list2 = this.subTexts;
        int iHashCode3 = (iHashCode2 + (list2 == null ? 0 : list2.hashCode())) * 31;
        String str = this.heading;
        int iHashCode4 = (iHashCode3 + (str == null ? 0 : str.hashCode())) * 31;
        p40 p40Var = this.theme;
        int iHashCode5 = (iHashCode4 + (p40Var == null ? 0 : p40Var.hashCode())) * 31;
        ox1 ox1Var = this.layout;
        return iHashCode5 + (ox1Var != null ? ox1Var.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsSectionContainer(__typename=" + this.__typename + ", elements=" + this.elements + ", subheadings=" + this.subheadings + ", subTexts=" + this.subTexts + ", heading=" + this.heading + ", theme=" + this.theme + ", layout=" + this.layout + ")";
    }
}
