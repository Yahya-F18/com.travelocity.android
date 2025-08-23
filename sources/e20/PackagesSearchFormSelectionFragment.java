package e20;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.bookingservicing.changeBooking.flight.utils.UrlParamsAndKeys;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.EGDSBasicPillFragment;
import ke.UiEmptyState;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackagesSearchFormSelectionFragment.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001:\u0006\u001b\u001f!\u0019\u001d&B7\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0012\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b\u0012\u0010\u0013J\u001a\u0010\u0017\u001a\u00020\u00162\b\u0010\u0015\u001a\u0004\u0018\u00010\u0014HÖ\u0003¢\u0006\u0004\b\u0017\u0010\u0018R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b\u001d\u0010#R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b\u0019\u0010*¨\u0006+"}, m122960d2 = {"Le20/j;", "Lma/m0;", "Le20/j$a;", "car", "Le20/j$b;", Constants.PRODUCT_FLIGHT, "Le20/j$f;", "stay", "Le20/j$d;", "noSelectionMessage", "Le20/j$e;", UrlParamsAndKeys.optionsParam, "<init>", "(Le20/j$a;Le20/j$b;Le20/j$f;Le20/j$d;Le20/j$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Le20/j$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Le20/j$a;", "e", "Le20/j$b;", "b", "()Le20/j$b;", PhoneLaunchActivity.TAG, "Le20/j$f;", "()Le20/j$f;", "g", "Le20/j$d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Le20/j$d;", "h", "Le20/j$e;", "()Le20/j$e;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: e20.j, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class PackagesSearchFormSelectionFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Car car;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Flight flight;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Stay stay;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final NoSelectionMessage noSelectionMessage;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final Options options;

    /* compiled from: PackagesSearchFormSelectionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Le20/j$a;", "", "", "__typename", "Lke/b0;", "eGDSBasicPillFragment", "<init>", "(Ljava/lang/String;Lke/b0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/b0;", "()Lke/b0;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e20.j$a, reason: from toString */
    public static final /* data */ class Car {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSBasicPillFragment eGDSBasicPillFragment;

        public Car(@NotNull String __typename, @NotNull EGDSBasicPillFragment eGDSBasicPillFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSBasicPillFragment, "eGDSBasicPillFragment");
            this.__typename = __typename;
            this.eGDSBasicPillFragment = eGDSBasicPillFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSBasicPillFragment getEGDSBasicPillFragment() {
            return this.eGDSBasicPillFragment;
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
            if (!(other instanceof Car)) {
                return false;
            }
            Car car = (Car) other;
            return Intrinsics.m123810e(this.__typename, car.__typename) && Intrinsics.m123810e(this.eGDSBasicPillFragment, car.eGDSBasicPillFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSBasicPillFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Car(__typename=" + this.__typename + ", eGDSBasicPillFragment=" + this.eGDSBasicPillFragment + ")";
        }
    }

    /* compiled from: PackagesSearchFormSelectionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Le20/j$b;", "", "", "__typename", "Lke/b0;", "eGDSBasicPillFragment", "<init>", "(Ljava/lang/String;Lke/b0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/b0;", "()Lke/b0;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e20.j$b, reason: from toString */
    public static final /* data */ class Flight {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSBasicPillFragment eGDSBasicPillFragment;

        public Flight(@NotNull String __typename, @NotNull EGDSBasicPillFragment eGDSBasicPillFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSBasicPillFragment, "eGDSBasicPillFragment");
            this.__typename = __typename;
            this.eGDSBasicPillFragment = eGDSBasicPillFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSBasicPillFragment getEGDSBasicPillFragment() {
            return this.eGDSBasicPillFragment;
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
            if (!(other instanceof Flight)) {
                return false;
            }
            Flight flight = (Flight) other;
            return Intrinsics.m123810e(this.__typename, flight.__typename) && Intrinsics.m123810e(this.eGDSBasicPillFragment, flight.eGDSBasicPillFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSBasicPillFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Flight(__typename=" + this.__typename + ", eGDSBasicPillFragment=" + this.eGDSBasicPillFragment + ")";
        }
    }

    /* compiled from: PackagesSearchFormSelectionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Le20/j$c;", "", "", "__typename", "Le20/r;", "packagesSearchFormSelectionItem", "<init>", "(Ljava/lang/String;Le20/r;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Le20/r;", "()Le20/r;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e20.j$c, reason: from toString */
    public static final /* data */ class Item {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PackagesSearchFormSelectionItem packagesSearchFormSelectionItem;

        public Item(@NotNull String __typename, @NotNull PackagesSearchFormSelectionItem packagesSearchFormSelectionItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(packagesSearchFormSelectionItem, "packagesSearchFormSelectionItem");
            this.__typename = __typename;
            this.packagesSearchFormSelectionItem = packagesSearchFormSelectionItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PackagesSearchFormSelectionItem getPackagesSearchFormSelectionItem() {
            return this.packagesSearchFormSelectionItem;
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
            return Intrinsics.m123810e(this.__typename, item.__typename) && Intrinsics.m123810e(this.packagesSearchFormSelectionItem, item.packagesSearchFormSelectionItem);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.packagesSearchFormSelectionItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "Item(__typename=" + this.__typename + ", packagesSearchFormSelectionItem=" + this.packagesSearchFormSelectionItem + ")";
        }
    }

    /* compiled from: PackagesSearchFormSelectionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Le20/j$d;", "", "", "__typename", "Lke/n3;", "uiEmptyState", "<init>", "(Ljava/lang/String;Lke/n3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/n3;", "()Lke/n3;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e20.j$d, reason: from toString */
    public static final /* data */ class NoSelectionMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UiEmptyState uiEmptyState;

        public NoSelectionMessage(@NotNull String __typename, @NotNull UiEmptyState uiEmptyState) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uiEmptyState, "uiEmptyState");
            this.__typename = __typename;
            this.uiEmptyState = uiEmptyState;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UiEmptyState getUiEmptyState() {
            return this.uiEmptyState;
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
            if (!(other instanceof NoSelectionMessage)) {
                return false;
            }
            NoSelectionMessage noSelectionMessage = (NoSelectionMessage) other;
            return Intrinsics.m123810e(this.__typename, noSelectionMessage.__typename) && Intrinsics.m123810e(this.uiEmptyState, noSelectionMessage.uiEmptyState);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uiEmptyState.hashCode();
        }

        @NotNull
        public String toString() {
            return "NoSelectionMessage(__typename=" + this.__typename + ", uiEmptyState=" + this.uiEmptyState + ")";
        }
    }

    /* compiled from: PackagesSearchFormSelectionFragment.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Le20/j$e;", "", "", "Le20/j$c;", "items", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e20.j$e, reason: from toString */
    public static final /* data */ class Options {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Item> items;

        public Options(@NotNull List<Item> items) {
            Intrinsics.checkNotNullParameter(items, "items");
            this.items = items;
        }

        @NotNull
        /* renamed from: a */
        public final List<Item> m70183a() {
            return this.items;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Options) && Intrinsics.m123810e(this.items, ((Options) other).items);
        }

        public int hashCode() {
            return this.items.hashCode();
        }

        @NotNull
        public String toString() {
            return "Options(items=" + this.items + ")";
        }
    }

    /* compiled from: PackagesSearchFormSelectionFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Le20/j$f;", "", "", "__typename", "Lke/b0;", "eGDSBasicPillFragment", "<init>", "(Ljava/lang/String;Lke/b0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/b0;", "()Lke/b0;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: e20.j$f, reason: from toString */
    public static final /* data */ class Stay {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSBasicPillFragment eGDSBasicPillFragment;

        public Stay(@NotNull String __typename, @NotNull EGDSBasicPillFragment eGDSBasicPillFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSBasicPillFragment, "eGDSBasicPillFragment");
            this.__typename = __typename;
            this.eGDSBasicPillFragment = eGDSBasicPillFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSBasicPillFragment getEGDSBasicPillFragment() {
            return this.eGDSBasicPillFragment;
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
            if (!(other instanceof Stay)) {
                return false;
            }
            Stay stay = (Stay) other;
            return Intrinsics.m123810e(this.__typename, stay.__typename) && Intrinsics.m123810e(this.eGDSBasicPillFragment, stay.eGDSBasicPillFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSBasicPillFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Stay(__typename=" + this.__typename + ", eGDSBasicPillFragment=" + this.eGDSBasicPillFragment + ")";
        }
    }

    public PackagesSearchFormSelectionFragment(Car car, Flight flight, Stay stay, @NotNull NoSelectionMessage noSelectionMessage, Options options) {
        Intrinsics.checkNotNullParameter(noSelectionMessage, "noSelectionMessage");
        this.car = car;
        this.flight = flight;
        this.stay = stay;
        this.noSelectionMessage = noSelectionMessage;
        this.options = options;
    }

    /* renamed from: a, reason: from getter */
    public final Car getCar() {
        return this.car;
    }

    /* renamed from: b, reason: from getter */
    public final Flight getFlight() {
        return this.flight;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final NoSelectionMessage getNoSelectionMessage() {
        return this.noSelectionMessage;
    }

    /* renamed from: d, reason: from getter */
    public final Options getOptions() {
        return this.options;
    }

    /* renamed from: e, reason: from getter */
    public final Stay getStay() {
        return this.stay;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackagesSearchFormSelectionFragment)) {
            return false;
        }
        PackagesSearchFormSelectionFragment packagesSearchFormSelectionFragment = (PackagesSearchFormSelectionFragment) other;
        return Intrinsics.m123810e(this.car, packagesSearchFormSelectionFragment.car) && Intrinsics.m123810e(this.flight, packagesSearchFormSelectionFragment.flight) && Intrinsics.m123810e(this.stay, packagesSearchFormSelectionFragment.stay) && Intrinsics.m123810e(this.noSelectionMessage, packagesSearchFormSelectionFragment.noSelectionMessage) && Intrinsics.m123810e(this.options, packagesSearchFormSelectionFragment.options);
    }

    public int hashCode() {
        Car car = this.car;
        int iHashCode = (car == null ? 0 : car.hashCode()) * 31;
        Flight flight = this.flight;
        int iHashCode2 = (iHashCode + (flight == null ? 0 : flight.hashCode())) * 31;
        Stay stay = this.stay;
        int iHashCode3 = (((iHashCode2 + (stay == null ? 0 : stay.hashCode())) * 31) + this.noSelectionMessage.hashCode()) * 31;
        Options options = this.options;
        return iHashCode3 + (options != null ? options.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "PackagesSearchFormSelectionFragment(car=" + this.car + ", flight=" + this.flight + ", stay=" + this.stay + ", noSelectionMessage=" + this.noSelectionMessage + ", options=" + this.options + ")";
    }
}
