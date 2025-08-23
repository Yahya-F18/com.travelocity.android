package p415lq;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsCategorizedListSectionFragment.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0010\b\u0087\b\u0018\u00002\u00020\u0001:\u0001\u001aB[\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0005\u0012\u0006\u0010\u000b\u001a\u00020\u0002¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000fR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0019\u001a\u0004\b\u001c\u0010\u000fR\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u0018\u0010\u001fR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b \u0010\u0019\u001a\u0004\b\u001b\u0010\u000fR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b\"\u0010\u001fR\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u00058\u0006¢\u0006\f\n\u0004\b#\u0010\u001e\u001a\u0004\b\u001d\u0010\u001fR\u0017\u0010\u000b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u0019\u001a\u0004\b \u0010\u000f¨\u0006%"}, m122960d2 = {"Llq/c4;", "Lma/m0;", "", "accessibilityMessage", "flightsCategorizedListSectionA11yMessage", "", "footnote", "heading", "additionalInfo", "Llq/c4$a;", "items", "__typename", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, PhoneLaunchActivity.TAG, "Ljava/util/List;", "()Ljava/util/List;", "g", "h", "b", "i", "j", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq.c4, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class FlightsCategorizedListSectionFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String accessibilityMessage;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String flightsCategorizedListSectionA11yMessage;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<String> footnote;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String heading;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final List<String> additionalInfo;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Item> items;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* compiled from: FlightsCategorizedListSectionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Llq/c4$a;", "", "", "__typename", "Llq/x3;", "flightsCategorizedListItemFragment", "<init>", "(Ljava/lang/String;Llq/x3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Llq/x3;", "()Llq/x3;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: lq.c4$a, reason: from toString */
    public static final /* data */ class Item {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final FlightsCategorizedListItemFragment flightsCategorizedListItemFragment;

        public Item(@NotNull String __typename, @NotNull FlightsCategorizedListItemFragment flightsCategorizedListItemFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(flightsCategorizedListItemFragment, "flightsCategorizedListItemFragment");
            this.__typename = __typename;
            this.flightsCategorizedListItemFragment = flightsCategorizedListItemFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final FlightsCategorizedListItemFragment getFlightsCategorizedListItemFragment() {
            return this.flightsCategorizedListItemFragment;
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
            return Intrinsics.m123810e(this.__typename, item.__typename) && Intrinsics.m123810e(this.flightsCategorizedListItemFragment, item.flightsCategorizedListItemFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.flightsCategorizedListItemFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Item(__typename=" + this.__typename + ", flightsCategorizedListItemFragment=" + this.flightsCategorizedListItemFragment + ")";
        }
    }

    public FlightsCategorizedListSectionFragment(String str, String str2, List<String> list, String str3, List<String> list2, @NotNull List<Item> items, @NotNull String __typename) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.accessibilityMessage = str;
        this.flightsCategorizedListSectionA11yMessage = str2;
        this.footnote = list;
        this.heading = str3;
        this.additionalInfo = list2;
        this.items = items;
        this.__typename = __typename;
    }

    /* renamed from: a, reason: from getter */
    public final String getAccessibilityMessage() {
        return this.accessibilityMessage;
    }

    /* renamed from: b */
    public final List<String> m140381b() {
        return this.additionalInfo;
    }

    /* renamed from: c, reason: from getter */
    public final String getFlightsCategorizedListSectionA11yMessage() {
        return this.flightsCategorizedListSectionA11yMessage;
    }

    /* renamed from: d */
    public final List<String> m140383d() {
        return this.footnote;
    }

    /* renamed from: e, reason: from getter */
    public final String getHeading() {
        return this.heading;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsCategorizedListSectionFragment)) {
            return false;
        }
        FlightsCategorizedListSectionFragment flightsCategorizedListSectionFragment = (FlightsCategorizedListSectionFragment) other;
        return Intrinsics.m123810e(this.accessibilityMessage, flightsCategorizedListSectionFragment.accessibilityMessage) && Intrinsics.m123810e(this.flightsCategorizedListSectionA11yMessage, flightsCategorizedListSectionFragment.flightsCategorizedListSectionA11yMessage) && Intrinsics.m123810e(this.footnote, flightsCategorizedListSectionFragment.footnote) && Intrinsics.m123810e(this.heading, flightsCategorizedListSectionFragment.heading) && Intrinsics.m123810e(this.additionalInfo, flightsCategorizedListSectionFragment.additionalInfo) && Intrinsics.m123810e(this.items, flightsCategorizedListSectionFragment.items) && Intrinsics.m123810e(this.__typename, flightsCategorizedListSectionFragment.__typename);
    }

    @NotNull
    /* renamed from: f */
    public final List<Item> m140385f() {
        return this.items;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public int hashCode() {
        String str = this.accessibilityMessage;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.flightsCategorizedListSectionA11yMessage;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        List<String> list = this.footnote;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        String str3 = this.heading;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        List<String> list2 = this.additionalInfo;
        return ((((iHashCode4 + (list2 != null ? list2.hashCode() : 0)) * 31) + this.items.hashCode()) * 31) + this.__typename.hashCode();
    }

    @NotNull
    public String toString() {
        return "FlightsCategorizedListSectionFragment(accessibilityMessage=" + this.accessibilityMessage + ", flightsCategorizedListSectionA11yMessage=" + this.flightsCategorizedListSectionA11yMessage + ", footnote=" + this.footnote + ", heading=" + this.heading + ", additionalInfo=" + this.additionalInfo + ", items=" + this.items + ", __typename=" + this.__typename + ")";
    }
}
