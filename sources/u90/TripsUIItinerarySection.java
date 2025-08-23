package u90;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsUIItinerarySection.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u0017B9\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0002¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\fR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001a\u001a\u0004\b\u001d\u0010\fR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u0015\u0010\u0018¨\u0006\u001f"}, m122960d2 = {"Lu90/x5;", "Lma/m0;", "", "", "content", "heading", "headingAccessibilityText", "Lu90/x5$a;", "sectionItems", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", "Ljava/lang/String;", "b", PhoneLaunchActivity.TAG, PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "g", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: u90.x5, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsUIItinerarySection implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<String> content;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String heading;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String headingAccessibilityText;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final List<SectionItem> sectionItems;

    /* compiled from: TripsUIItinerarySection.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lu90/x5$a;", "", "", "__typename", "Lu90/a6;", "tripsUIItinerarySectionItem", "<init>", "(Ljava/lang/String;Lu90/a6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lu90/a6;", "()Lu90/a6;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: u90.x5$a, reason: from toString */
    public static final /* data */ class SectionItem {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsUIItinerarySectionItem tripsUIItinerarySectionItem;

        public SectionItem(@NotNull String __typename, @NotNull TripsUIItinerarySectionItem tripsUIItinerarySectionItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsUIItinerarySectionItem, "tripsUIItinerarySectionItem");
            this.__typename = __typename;
            this.tripsUIItinerarySectionItem = tripsUIItinerarySectionItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsUIItinerarySectionItem getTripsUIItinerarySectionItem() {
            return this.tripsUIItinerarySectionItem;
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
            if (!(other instanceof SectionItem)) {
                return false;
            }
            SectionItem sectionItem = (SectionItem) other;
            return Intrinsics.m123810e(this.__typename, sectionItem.__typename) && Intrinsics.m123810e(this.tripsUIItinerarySectionItem, sectionItem.tripsUIItinerarySectionItem);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsUIItinerarySectionItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "SectionItem(__typename=" + this.__typename + ", tripsUIItinerarySectionItem=" + this.tripsUIItinerarySectionItem + ")";
        }
    }

    public TripsUIItinerarySection(List<String> list, @NotNull String heading, String str, List<SectionItem> list2) {
        Intrinsics.checkNotNullParameter(heading, "heading");
        this.content = list;
        this.heading = heading;
        this.headingAccessibilityText = str;
        this.sectionItems = list2;
    }

    /* renamed from: a */
    public final List<String> m236028a() {
        return this.content;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    /* renamed from: c, reason: from getter */
    public final String getHeadingAccessibilityText() {
        return this.headingAccessibilityText;
    }

    /* renamed from: d */
    public final List<SectionItem> m236031d() {
        return this.sectionItems;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsUIItinerarySection)) {
            return false;
        }
        TripsUIItinerarySection tripsUIItinerarySection = (TripsUIItinerarySection) other;
        return Intrinsics.m123810e(this.content, tripsUIItinerarySection.content) && Intrinsics.m123810e(this.heading, tripsUIItinerarySection.heading) && Intrinsics.m123810e(this.headingAccessibilityText, tripsUIItinerarySection.headingAccessibilityText) && Intrinsics.m123810e(this.sectionItems, tripsUIItinerarySection.sectionItems);
    }

    public int hashCode() {
        List<String> list = this.content;
        int iHashCode = (((list == null ? 0 : list.hashCode()) * 31) + this.heading.hashCode()) * 31;
        String str = this.headingAccessibilityText;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<SectionItem> list2 = this.sectionItems;
        return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "TripsUIItinerarySection(content=" + this.content + ", heading=" + this.heading + ", headingAccessibilityText=" + this.headingAccessibilityText + ", sectionItems=" + this.sectionItems + ")";
    }
}
