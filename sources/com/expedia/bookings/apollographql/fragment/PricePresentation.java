package com.expedia.bookings.apollographql.fragment;

import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PricePresentation.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001:\u0003&'(B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u000b\u0010\fJ\u0016\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004HÆ\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u0012\u0010\u000f\u001a\u0004\u0018\u00010\u0007HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J6\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007HÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001c\u001a\u00020\u001b2\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019HÖ\u0003¢\u0006\u0004\b\u001c\u0010\u001dR \u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0003\u0010\u001e\u0012\u0004\b \u0010!\u001a\u0004\b\u001f\u0010\fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0006\u0010\"\u001a\u0004\b#\u0010\u000eR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010$\u001a\u0004\b%\u0010\u0010¨\u0006)"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/PricePresentation;", "Lma/m0;", "Lcom/expedia/bookings/apollographql/fragment/PricePresentation$Header;", "header", "", "Lcom/expedia/bookings/apollographql/fragment/PricePresentation$Section;", "sections", "Lcom/expedia/bookings/apollographql/fragment/PricePresentation$Footer;", "footer", "<init>", "(Lcom/expedia/bookings/apollographql/fragment/PricePresentation$Header;Ljava/util/List;Lcom/expedia/bookings/apollographql/fragment/PricePresentation$Footer;)V", "component1", "()Lcom/expedia/bookings/apollographql/fragment/PricePresentation$Header;", "component2", "()Ljava/util/List;", "component3", "()Lcom/expedia/bookings/apollographql/fragment/PricePresentation$Footer;", "copy", "(Lcom/expedia/bookings/apollographql/fragment/PricePresentation$Header;Ljava/util/List;Lcom/expedia/bookings/apollographql/fragment/PricePresentation$Footer;)Lcom/expedia/bookings/apollographql/fragment/PricePresentation;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/bookings/apollographql/fragment/PricePresentation$Header;", "getHeader", "getHeader$annotations", "()V", "Ljava/util/List;", "getSections", "Lcom/expedia/bookings/apollographql/fragment/PricePresentation$Footer;", "getFooter", "Header", "Section", "Footer", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class PricePresentation implements InterfaceC46486m0 {
    private final Footer footer;

    @NotNull
    private final Header header;

    @NotNull
    private final List<Section> sections;

    /* compiled from: PricePresentation.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/PricePresentation$Footer;", "", "__typename", "", "pricePresentationFooter", "Lcom/expedia/bookings/apollographql/fragment/PricePresentationFooter;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/PricePresentationFooter;)V", "get__typename", "()Ljava/lang/String;", "getPricePresentationFooter", "()Lcom/expedia/bookings/apollographql/fragment/PricePresentationFooter;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Footer {

        @NotNull
        private final String __typename;

        @NotNull
        private final PricePresentationFooter pricePresentationFooter;

        public Footer(@NotNull String __typename, @NotNull PricePresentationFooter pricePresentationFooter) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(pricePresentationFooter, "pricePresentationFooter");
            this.__typename = __typename;
            this.pricePresentationFooter = pricePresentationFooter;
        }

        public static /* synthetic */ Footer copy$default(Footer footer, String str, PricePresentationFooter pricePresentationFooter, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = footer.__typename;
            }
            if ((i14 & 2) != 0) {
                pricePresentationFooter = footer.pricePresentationFooter;
            }
            return footer.copy(str, pricePresentationFooter);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final PricePresentationFooter getPricePresentationFooter() {
            return this.pricePresentationFooter;
        }

        @NotNull
        public final Footer copy(@NotNull String __typename, @NotNull PricePresentationFooter pricePresentationFooter) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(pricePresentationFooter, "pricePresentationFooter");
            return new Footer(__typename, pricePresentationFooter);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Footer)) {
                return false;
            }
            Footer footer = (Footer) other;
            return Intrinsics.m123810e(this.__typename, footer.__typename) && Intrinsics.m123810e(this.pricePresentationFooter, footer.pricePresentationFooter);
        }

        @NotNull
        public final PricePresentationFooter getPricePresentationFooter() {
            return this.pricePresentationFooter;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.pricePresentationFooter.hashCode();
        }

        @NotNull
        public String toString() {
            return "Footer(__typename=" + this.__typename + ", pricePresentationFooter=" + this.pricePresentationFooter + ")";
        }
    }

    /* compiled from: PricePresentation.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\t\u0010\b\u001a\u00020\u0003HÆ\u0003J\u0013\u0010\t\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003HÆ\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\r\u001a\u00020\u000eHÖ\u0001J\t\u0010\u000f\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007¨\u0006\u0010"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/PricePresentation$Header;", "", "primary", "", "<init>", "(Ljava/lang/String;)V", "getPrimary", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Header {

        @NotNull
        private final String primary;

        public Header(@NotNull String primary) {
            Intrinsics.checkNotNullParameter(primary, "primary");
            this.primary = primary;
        }

        public static /* synthetic */ Header copy$default(Header header, String str, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = header.primary;
            }
            return header.copy(str);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String getPrimary() {
            return this.primary;
        }

        @NotNull
        public final Header copy(@NotNull String primary) {
            Intrinsics.checkNotNullParameter(primary, "primary");
            return new Header(primary);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Header) && Intrinsics.m123810e(this.primary, ((Header) other).primary);
        }

        @NotNull
        public final String getPrimary() {
            return this.primary;
        }

        public int hashCode() {
            return this.primary.hashCode();
        }

        @NotNull
        public String toString() {
            return "Header(primary=" + this.primary + ")";
        }
    }

    /* compiled from: PricePresentation.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0013HÖ\u0001J\t\u0010\u0014\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/apollographql/fragment/PricePresentation$Section;", "", "__typename", "", "pricePresentationSection", "Lcom/expedia/bookings/apollographql/fragment/PricePresentationSection;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/apollographql/fragment/PricePresentationSection;)V", "get__typename", "()Ljava/lang/String;", "getPricePresentationSection", "()Lcom/expedia/bookings/apollographql/fragment/PricePresentationSection;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Section {

        @NotNull
        private final String __typename;

        @NotNull
        private final PricePresentationSection pricePresentationSection;

        public Section(@NotNull String __typename, @NotNull PricePresentationSection pricePresentationSection) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(pricePresentationSection, "pricePresentationSection");
            this.__typename = __typename;
            this.pricePresentationSection = pricePresentationSection;
        }

        public static /* synthetic */ Section copy$default(Section section, String str, PricePresentationSection pricePresentationSection, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = section.__typename;
            }
            if ((i14 & 2) != 0) {
                pricePresentationSection = section.pricePresentationSection;
            }
            return section.copy(str, pricePresentationSection);
        }

        @NotNull
        /* renamed from: component1, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        /* renamed from: component2, reason: from getter */
        public final PricePresentationSection getPricePresentationSection() {
            return this.pricePresentationSection;
        }

        @NotNull
        public final Section copy(@NotNull String __typename, @NotNull PricePresentationSection pricePresentationSection) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(pricePresentationSection, "pricePresentationSection");
            return new Section(__typename, pricePresentationSection);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Section)) {
                return false;
            }
            Section section = (Section) other;
            return Intrinsics.m123810e(this.__typename, section.__typename) && Intrinsics.m123810e(this.pricePresentationSection, section.pricePresentationSection);
        }

        @NotNull
        public final PricePresentationSection getPricePresentationSection() {
            return this.pricePresentationSection;
        }

        @NotNull
        public final String get__typename() {
            return this.__typename;
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.pricePresentationSection.hashCode();
        }

        @NotNull
        public String toString() {
            return "Section(__typename=" + this.__typename + ", pricePresentationSection=" + this.pricePresentationSection + ")";
        }
    }

    public PricePresentation(@NotNull Header header, @NotNull List<Section> sections, Footer footer) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(sections, "sections");
        this.header = header;
        this.sections = sections;
        this.footer = footer;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PricePresentation copy$default(PricePresentation pricePresentation, Header header, List list, Footer footer, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            header = pricePresentation.header;
        }
        if ((i14 & 2) != 0) {
            list = pricePresentation.sections;
        }
        if ((i14 & 4) != 0) {
            footer = pricePresentation.footer;
        }
        return pricePresentation.copy(header, list, footer);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final Header getHeader() {
        return this.header;
    }

    @NotNull
    public final List<Section> component2() {
        return this.sections;
    }

    /* renamed from: component3, reason: from getter */
    public final Footer getFooter() {
        return this.footer;
    }

    @NotNull
    public final PricePresentation copy(@NotNull Header header, @NotNull List<Section> sections, Footer footer) {
        Intrinsics.checkNotNullParameter(header, "header");
        Intrinsics.checkNotNullParameter(sections, "sections");
        return new PricePresentation(header, sections, footer);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PricePresentation)) {
            return false;
        }
        PricePresentation pricePresentation = (PricePresentation) other;
        return Intrinsics.m123810e(this.header, pricePresentation.header) && Intrinsics.m123810e(this.sections, pricePresentation.sections) && Intrinsics.m123810e(this.footer, pricePresentation.footer);
    }

    public final Footer getFooter() {
        return this.footer;
    }

    @NotNull
    public final Header getHeader() {
        return this.header;
    }

    @NotNull
    public final List<Section> getSections() {
        return this.sections;
    }

    public int hashCode() {
        int iHashCode = ((this.header.hashCode() * 31) + this.sections.hashCode()) * 31;
        Footer footer = this.footer;
        return iHashCode + (footer == null ? 0 : footer.hashCode());
    }

    @NotNull
    public String toString() {
        return "PricePresentation(header=" + this.header + ", sections=" + this.sections + ", footer=" + this.footer + ")";
    }

    @Deprecated
    public static /* synthetic */ void getHeader$annotations() {
    }
}
