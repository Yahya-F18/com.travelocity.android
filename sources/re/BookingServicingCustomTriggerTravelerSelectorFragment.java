package re;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: BookingServicingCustomTriggerTravelerSelectorFragment.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0087\b\u0018\u00002\u00020\u0001:\u0002\u0017\u001aB%\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\fR\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lre/b4;", "Lma/m0;", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "", "Lre/b4$a;", "selector", "Lre/b4$b;", "trigger", "<init>", "(Ljava/lang/String;Ljava/util/List;Lre/b4$b;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Ljava/util/List;", "b", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "Lre/b4$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lre/b4$b;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.b4, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class BookingServicingCustomTriggerTravelerSelectorFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String accessibility;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Selector> selector;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Trigger trigger;

    /* compiled from: BookingServicingCustomTriggerTravelerSelectorFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/b4$a;", "", "", "__typename", "Lre/fx;", "graphqlPair", "<init>", "(Ljava/lang/String;Lre/fx;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/fx;", "()Lre/fx;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.b4$a, reason: from toString */
    public static final /* data */ class Selector {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final GraphqlPair graphqlPair;

        public Selector(@NotNull String __typename, @NotNull GraphqlPair graphqlPair) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(graphqlPair, "graphqlPair");
            this.__typename = __typename;
            this.graphqlPair = graphqlPair;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final GraphqlPair getGraphqlPair() {
            return this.graphqlPair;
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
            if (!(other instanceof Selector)) {
                return false;
            }
            Selector selector = (Selector) other;
            return Intrinsics.m123810e(this.__typename, selector.__typename) && Intrinsics.m123810e(this.graphqlPair, selector.graphqlPair);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.graphqlPair.hashCode();
        }

        @NotNull
        public String toString() {
            return "Selector(__typename=" + this.__typename + ", graphqlPair=" + this.graphqlPair + ")";
        }
    }

    /* compiled from: BookingServicingCustomTriggerTravelerSelectorFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lre/b4$b;", "", "", "__typename", "Lre/z3;", "bookingServicingCustomTriggerFragment", "<init>", "(Ljava/lang/String;Lre/z3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lre/z3;", "()Lre/z3;", "booking-servicing_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: re.b4$b, reason: from toString */
    public static final /* data */ class Trigger {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final BookingServicingCustomTriggerFragment bookingServicingCustomTriggerFragment;

        public Trigger(@NotNull String __typename, @NotNull BookingServicingCustomTriggerFragment bookingServicingCustomTriggerFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(bookingServicingCustomTriggerFragment, "bookingServicingCustomTriggerFragment");
            this.__typename = __typename;
            this.bookingServicingCustomTriggerFragment = bookingServicingCustomTriggerFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final BookingServicingCustomTriggerFragment getBookingServicingCustomTriggerFragment() {
            return this.bookingServicingCustomTriggerFragment;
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
            if (!(other instanceof Trigger)) {
                return false;
            }
            Trigger trigger = (Trigger) other;
            return Intrinsics.m123810e(this.__typename, trigger.__typename) && Intrinsics.m123810e(this.bookingServicingCustomTriggerFragment, trigger.bookingServicingCustomTriggerFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.bookingServicingCustomTriggerFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Trigger(__typename=" + this.__typename + ", bookingServicingCustomTriggerFragment=" + this.bookingServicingCustomTriggerFragment + ")";
        }
    }

    public BookingServicingCustomTriggerTravelerSelectorFragment(@NotNull String accessibility, @NotNull List<Selector> selector, @NotNull Trigger trigger) {
        Intrinsics.checkNotNullParameter(accessibility, "accessibility");
        Intrinsics.checkNotNullParameter(selector, "selector");
        Intrinsics.checkNotNullParameter(trigger, "trigger");
        this.accessibility = accessibility;
        this.selector = selector;
        this.trigger = trigger;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getAccessibility() {
        return this.accessibility;
    }

    @NotNull
    /* renamed from: b */
    public final List<Selector> m199435b() {
        return this.selector;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Trigger getTrigger() {
        return this.trigger;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BookingServicingCustomTriggerTravelerSelectorFragment)) {
            return false;
        }
        BookingServicingCustomTriggerTravelerSelectorFragment bookingServicingCustomTriggerTravelerSelectorFragment = (BookingServicingCustomTriggerTravelerSelectorFragment) other;
        return Intrinsics.m123810e(this.accessibility, bookingServicingCustomTriggerTravelerSelectorFragment.accessibility) && Intrinsics.m123810e(this.selector, bookingServicingCustomTriggerTravelerSelectorFragment.selector) && Intrinsics.m123810e(this.trigger, bookingServicingCustomTriggerTravelerSelectorFragment.trigger);
    }

    public int hashCode() {
        return (((this.accessibility.hashCode() * 31) + this.selector.hashCode()) * 31) + this.trigger.hashCode();
    }

    @NotNull
    public String toString() {
        return "BookingServicingCustomTriggerTravelerSelectorFragment(accessibility=" + this.accessibility + ", selector=" + this.selector + ", trigger=" + this.trigger + ")";
    }
}
