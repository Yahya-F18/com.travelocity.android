package jo;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import ge.EgdsSpannableList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: DiscoveryDetailsList.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0086\b\u0018\u00002\u00020\u0001:\u0010'./01\u001c\u001d23$\"*,\u001f\u001a4BA\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u0011R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b\u001a\u0010&R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b\u001d\u0010)R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-¨\u00065"}, m122960d2 = {"Ljo/s3;", "Lma/m0;", "", "__typename", "Ljo/s3$h;", "onEGDSBulletedList", "Ljo/s3$l;", "onEGDSTextIconList", "Ljo/s3$o;", "onEGDSUnorderedList", "Ljo/s3$p;", "onEnrichedDetailsList", "Ljo/s3$j;", "onEGDSSpannableList", "<init>", "(Ljava/lang/String;Ljo/s3$h;Ljo/s3$l;Ljo/s3$o;Ljo/s3$p;Ljo/s3$j;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", PhoneLaunchActivity.TAG, "e", "Ljo/s3$h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljo/s3$h;", "Ljo/s3$l;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljo/s3$l;", "g", "Ljo/s3$o;", "()Ljo/s3$o;", "h", "Ljo/s3$p;", "()Ljo/s3$p;", "i", "Ljo/s3$j;", "b", "()Ljo/s3$j;", "l", "o", "p", "j", "n", "m", "k", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jo.s3, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class DiscoveryDetailsList implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final OnEGDSBulletedList onEGDSBulletedList;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final OnEGDSTextIconList onEGDSTextIconList;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final OnEGDSUnorderedList onEGDSUnorderedList;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final OnEnrichedDetailsList onEnrichedDetailsList;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final OnEGDSSpannableList onEGDSSpannableList;

    /* compiled from: DiscoveryDetailsList.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljo/s3$a;", "", "", "__typename", "Ljo/o1;", "discoveryAdditionalDescription", "<init>", "(Ljava/lang/String;Ljo/o1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljo/o1;", "()Ljo/o1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo.s3$a, reason: from toString */
    public static final /* data */ class AdditionalDescription {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DiscoveryAdditionalDescription discoveryAdditionalDescription;

        public AdditionalDescription(@NotNull String __typename, @NotNull DiscoveryAdditionalDescription discoveryAdditionalDescription) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(discoveryAdditionalDescription, "discoveryAdditionalDescription");
            this.__typename = __typename;
            this.discoveryAdditionalDescription = discoveryAdditionalDescription;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DiscoveryAdditionalDescription getDiscoveryAdditionalDescription() {
            return this.discoveryAdditionalDescription;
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
            if (!(other instanceof AdditionalDescription)) {
                return false;
            }
            AdditionalDescription additionalDescription = (AdditionalDescription) other;
            return Intrinsics.m123810e(this.__typename, additionalDescription.__typename) && Intrinsics.m123810e(this.discoveryAdditionalDescription, additionalDescription.discoveryAdditionalDescription);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.discoveryAdditionalDescription.hashCode();
        }

        @NotNull
        public String toString() {
            return "AdditionalDescription(__typename=" + this.__typename + ", discoveryAdditionalDescription=" + this.discoveryAdditionalDescription + ")";
        }
    }

    /* compiled from: DiscoveryDetailsList.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljo/s3$b;", "", "", "__typename", "Ljo/c5;", "discoveryIcon", "<init>", "(Ljava/lang/String;Ljo/c5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljo/c5;", "()Ljo/c5;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo.s3$b, reason: from toString */
    public static final /* data */ class Icon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DiscoveryIcon discoveryIcon;

        public Icon(@NotNull String __typename, @NotNull DiscoveryIcon discoveryIcon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(discoveryIcon, "discoveryIcon");
            this.__typename = __typename;
            this.discoveryIcon = discoveryIcon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DiscoveryIcon getDiscoveryIcon() {
            return this.discoveryIcon;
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
            if (!(other instanceof Icon)) {
                return false;
            }
            Icon icon = (Icon) other;
            return Intrinsics.m123810e(this.__typename, icon.__typename) && Intrinsics.m123810e(this.discoveryIcon, icon.discoveryIcon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.discoveryIcon.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon(__typename=" + this.__typename + ", discoveryIcon=" + this.discoveryIcon + ")";
        }
    }

    /* compiled from: DiscoveryDetailsList.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljo/s3$c;", "", "", "__typename", "Ljo/s3$i;", "onEGDSNestedLevelOneIconListItem", "<init>", "(Ljava/lang/String;Ljo/s3$i;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljo/s3$i;", "()Ljo/s3$i;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo.s3$c, reason: from toString */
    public static final /* data */ class Item {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnEGDSNestedLevelOneIconListItem onEGDSNestedLevelOneIconListItem;

        public Item(@NotNull String __typename, OnEGDSNestedLevelOneIconListItem onEGDSNestedLevelOneIconListItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onEGDSNestedLevelOneIconListItem = onEGDSNestedLevelOneIconListItem;
        }

        /* renamed from: a, reason: from getter */
        public final OnEGDSNestedLevelOneIconListItem getOnEGDSNestedLevelOneIconListItem() {
            return this.onEGDSNestedLevelOneIconListItem;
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
            return Intrinsics.m123810e(this.__typename, item.__typename) && Intrinsics.m123810e(this.onEGDSNestedLevelOneIconListItem, item.onEGDSNestedLevelOneIconListItem);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnEGDSNestedLevelOneIconListItem onEGDSNestedLevelOneIconListItem = this.onEGDSNestedLevelOneIconListItem;
            return iHashCode + (onEGDSNestedLevelOneIconListItem == null ? 0 : onEGDSNestedLevelOneIconListItem.hashCode());
        }

        @NotNull
        public String toString() {
            return "Item(__typename=" + this.__typename + ", onEGDSNestedLevelOneIconListItem=" + this.onEGDSNestedLevelOneIconListItem + ")";
        }
    }

    /* compiled from: DiscoveryDetailsList.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljo/s3$d;", "", "", "__typename", "Ljo/s3$k;", "onEGDSTextIconList", "<init>", "(Ljava/lang/String;Ljo/s3$k;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljo/s3$k;", "()Ljo/s3$k;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo.s3$d, reason: from toString */
    public static final /* data */ class List {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnEGDSTextIconList1 onEGDSTextIconList;

        public List(@NotNull String __typename, OnEGDSTextIconList1 onEGDSTextIconList1) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onEGDSTextIconList = onEGDSTextIconList1;
        }

        /* renamed from: a, reason: from getter */
        public final OnEGDSTextIconList1 getOnEGDSTextIconList() {
            return this.onEGDSTextIconList;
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
            if (!(other instanceof List)) {
                return false;
            }
            List list = (List) other;
            return Intrinsics.m123810e(this.__typename, list.__typename) && Intrinsics.m123810e(this.onEGDSTextIconList, list.onEGDSTextIconList);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnEGDSTextIconList1 onEGDSTextIconList1 = this.onEGDSTextIconList;
            return iHashCode + (onEGDSTextIconList1 == null ? 0 : onEGDSTextIconList1.hashCode());
        }

        @NotNull
        public String toString() {
            return "List(__typename=" + this.__typename + ", onEGDSTextIconList=" + this.onEGDSTextIconList + ")";
        }
    }

    /* compiled from: DiscoveryDetailsList.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0013\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Ljo/s3$e;", "", "", "__typename", "Ljo/s3$n;", "onEGDSTextStandardListItem", "Ljo/s3$m;", "onEGDSTextIconListItem", "<init>", "(Ljava/lang/String;Ljo/s3$n;Ljo/s3$m;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ljo/s3$n;", "()Ljo/s3$n;", "Ljo/s3$m;", "()Ljo/s3$m;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo.s3$e, reason: from toString */
    public static final /* data */ class ListItem1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnEGDSTextStandardListItem onEGDSTextStandardListItem;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final OnEGDSTextIconListItem onEGDSTextIconListItem;

        public ListItem1(@NotNull String __typename, OnEGDSTextStandardListItem onEGDSTextStandardListItem, OnEGDSTextIconListItem onEGDSTextIconListItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onEGDSTextStandardListItem = onEGDSTextStandardListItem;
            this.onEGDSTextIconListItem = onEGDSTextIconListItem;
        }

        /* renamed from: a, reason: from getter */
        public final OnEGDSTextIconListItem getOnEGDSTextIconListItem() {
            return this.onEGDSTextIconListItem;
        }

        /* renamed from: b, reason: from getter */
        public final OnEGDSTextStandardListItem getOnEGDSTextStandardListItem() {
            return this.onEGDSTextStandardListItem;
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
            if (!(other instanceof ListItem1)) {
                return false;
            }
            ListItem1 listItem1 = (ListItem1) other;
            return Intrinsics.m123810e(this.__typename, listItem1.__typename) && Intrinsics.m123810e(this.onEGDSTextStandardListItem, listItem1.onEGDSTextStandardListItem) && Intrinsics.m123810e(this.onEGDSTextIconListItem, listItem1.onEGDSTextIconListItem);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnEGDSTextStandardListItem onEGDSTextStandardListItem = this.onEGDSTextStandardListItem;
            int iHashCode2 = (iHashCode + (onEGDSTextStandardListItem == null ? 0 : onEGDSTextStandardListItem.hashCode())) * 31;
            OnEGDSTextIconListItem onEGDSTextIconListItem = this.onEGDSTextIconListItem;
            return iHashCode2 + (onEGDSTextIconListItem != null ? onEGDSTextIconListItem.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ListItem1(__typename=" + this.__typename + ", onEGDSTextStandardListItem=" + this.onEGDSTextStandardListItem + ", onEGDSTextIconListItem=" + this.onEGDSTextIconListItem + ")";
        }
    }

    /* compiled from: DiscoveryDetailsList.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Ljo/s3$f;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo.s3$f, reason: from toString */
    public static final /* data */ class ListItem {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public ListItem(@NotNull String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof ListItem) && Intrinsics.m123810e(this.text, ((ListItem) other).text);
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "ListItem(text=" + this.text + ")";
        }
    }

    /* compiled from: DiscoveryDetailsList.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Ljo/s3$g;", "", "", "Ljo/s3$c;", "items", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo.s3$g, reason: from toString */
    public static final /* data */ class NestedLevelOneList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final java.util.List<Item> items;

        public NestedLevelOneList(@NotNull java.util.List<Item> items) {
            Intrinsics.checkNotNullParameter(items, "items");
            this.items = items;
        }

        @NotNull
        /* renamed from: a */
        public final java.util.List<Item> m112385a() {
            return this.items;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof NestedLevelOneList) && Intrinsics.m123810e(this.items, ((NestedLevelOneList) other).items);
        }

        public int hashCode() {
            return this.items.hashCode();
        }

        @NotNull
        public String toString() {
            return "NestedLevelOneList(items=" + this.items + ")";
        }
    }

    /* compiled from: DiscoveryDetailsList.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Ljo/s3$h;", "", "", "Ljo/s3$f;", "listItems", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo.s3$h, reason: from toString */
    public static final /* data */ class OnEGDSBulletedList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final java.util.List<ListItem> listItems;

        public OnEGDSBulletedList(@NotNull java.util.List<ListItem> listItems) {
            Intrinsics.checkNotNullParameter(listItems, "listItems");
            this.listItems = listItems;
        }

        @NotNull
        /* renamed from: a */
        public final java.util.List<ListItem> m112386a() {
            return this.listItems;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnEGDSBulletedList) && Intrinsics.m123810e(this.listItems, ((OnEGDSBulletedList) other).listItems);
        }

        public int hashCode() {
            return this.listItems.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnEGDSBulletedList(listItems=" + this.listItems + ")";
        }
    }

    /* compiled from: DiscoveryDetailsList.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Ljo/s3$i;", "", "Ljo/s3$b;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljo/s3$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljo/s3$b;", "()Ljo/s3$b;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo.s3$i, reason: from toString */
    public static final /* data */ class OnEGDSNestedLevelOneIconListItem {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Icon icon;

        public OnEGDSNestedLevelOneIconListItem(@NotNull Icon icon) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.icon = icon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnEGDSNestedLevelOneIconListItem) && Intrinsics.m123810e(this.icon, ((OnEGDSNestedLevelOneIconListItem) other).icon);
        }

        public int hashCode() {
            return this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnEGDSNestedLevelOneIconListItem(icon=" + this.icon + ")";
        }
    }

    /* compiled from: DiscoveryDetailsList.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljo/s3$j;", "", "", "__typename", "Lge/h7;", "egdsSpannableList", "<init>", "(Ljava/lang/String;Lge/h7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/h7;", "()Lge/h7;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo.s3$j, reason: from toString */
    public static final /* data */ class OnEGDSSpannableList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsSpannableList egdsSpannableList;

        public OnEGDSSpannableList(@NotNull String __typename, @NotNull EgdsSpannableList egdsSpannableList) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsSpannableList, "egdsSpannableList");
            this.__typename = __typename;
            this.egdsSpannableList = egdsSpannableList;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsSpannableList getEgdsSpannableList() {
            return this.egdsSpannableList;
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
            if (!(other instanceof OnEGDSSpannableList)) {
                return false;
            }
            OnEGDSSpannableList onEGDSSpannableList = (OnEGDSSpannableList) other;
            return Intrinsics.m123810e(this.__typename, onEGDSSpannableList.__typename) && Intrinsics.m123810e(this.egdsSpannableList, onEGDSSpannableList.egdsSpannableList);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsSpannableList.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnEGDSSpannableList(__typename=" + this.__typename + ", egdsSpannableList=" + this.egdsSpannableList + ")";
        }
    }

    /* compiled from: DiscoveryDetailsList.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljo/s3$k;", "", "", "__typename", "Ljo/k4;", "discoveryEGDSTextIconList", "<init>", "(Ljava/lang/String;Ljo/k4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljo/k4;", "()Ljo/k4;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo.s3$k, reason: from toString */
    public static final /* data */ class OnEGDSTextIconList1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DiscoveryEGDSTextIconList discoveryEGDSTextIconList;

        public OnEGDSTextIconList1(@NotNull String __typename, @NotNull DiscoveryEGDSTextIconList discoveryEGDSTextIconList) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(discoveryEGDSTextIconList, "discoveryEGDSTextIconList");
            this.__typename = __typename;
            this.discoveryEGDSTextIconList = discoveryEGDSTextIconList;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DiscoveryEGDSTextIconList getDiscoveryEGDSTextIconList() {
            return this.discoveryEGDSTextIconList;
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
            if (!(other instanceof OnEGDSTextIconList1)) {
                return false;
            }
            OnEGDSTextIconList1 onEGDSTextIconList1 = (OnEGDSTextIconList1) other;
            return Intrinsics.m123810e(this.__typename, onEGDSTextIconList1.__typename) && Intrinsics.m123810e(this.discoveryEGDSTextIconList, onEGDSTextIconList1.discoveryEGDSTextIconList);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.discoveryEGDSTextIconList.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnEGDSTextIconList1(__typename=" + this.__typename + ", discoveryEGDSTextIconList=" + this.discoveryEGDSTextIconList + ")";
        }
    }

    /* compiled from: DiscoveryDetailsList.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ljo/s3$l;", "", "", "__typename", "Ljo/k4;", "discoveryEGDSTextIconList", "<init>", "(Ljava/lang/String;Ljo/k4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ljo/k4;", "()Ljo/k4;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo.s3$l, reason: from toString */
    public static final /* data */ class OnEGDSTextIconList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final DiscoveryEGDSTextIconList discoveryEGDSTextIconList;

        public OnEGDSTextIconList(@NotNull String __typename, @NotNull DiscoveryEGDSTextIconList discoveryEGDSTextIconList) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(discoveryEGDSTextIconList, "discoveryEGDSTextIconList");
            this.__typename = __typename;
            this.discoveryEGDSTextIconList = discoveryEGDSTextIconList;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final DiscoveryEGDSTextIconList getDiscoveryEGDSTextIconList() {
            return this.discoveryEGDSTextIconList;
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
            if (!(other instanceof OnEGDSTextIconList)) {
                return false;
            }
            OnEGDSTextIconList onEGDSTextIconList = (OnEGDSTextIconList) other;
            return Intrinsics.m123810e(this.__typename, onEGDSTextIconList.__typename) && Intrinsics.m123810e(this.discoveryEGDSTextIconList, onEGDSTextIconList.discoveryEGDSTextIconList);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.discoveryEGDSTextIconList.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnEGDSTextIconList(__typename=" + this.__typename + ", discoveryEGDSTextIconList=" + this.discoveryEGDSTextIconList + ")";
        }
    }

    /* compiled from: DiscoveryDetailsList.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0013\u001a\u0004\b\u0015\u0010\nR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Ljo/s3$m;", "", "", "__typename", TextNodeElement.JSON_PROPERTY_TEXT, "Ljo/s3$g;", "nestedLevelOneList", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljo/s3$g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ljo/s3$g;", "()Ljo/s3$g;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo.s3$m, reason: from toString */
    public static final /* data */ class OnEGDSTextIconListItem {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final NestedLevelOneList nestedLevelOneList;

        public OnEGDSTextIconListItem(@NotNull String __typename, @NotNull String text, NestedLevelOneList nestedLevelOneList) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(text, "text");
            this.__typename = __typename;
            this.text = text;
            this.nestedLevelOneList = nestedLevelOneList;
        }

        /* renamed from: a, reason: from getter */
        public final NestedLevelOneList getNestedLevelOneList() {
            return this.nestedLevelOneList;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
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
            if (!(other instanceof OnEGDSTextIconListItem)) {
                return false;
            }
            OnEGDSTextIconListItem onEGDSTextIconListItem = (OnEGDSTextIconListItem) other;
            return Intrinsics.m123810e(this.__typename, onEGDSTextIconListItem.__typename) && Intrinsics.m123810e(this.text, onEGDSTextIconListItem.text) && Intrinsics.m123810e(this.nestedLevelOneList, onEGDSTextIconListItem.nestedLevelOneList);
        }

        public int hashCode() {
            int iHashCode = ((this.__typename.hashCode() * 31) + this.text.hashCode()) * 31;
            NestedLevelOneList nestedLevelOneList = this.nestedLevelOneList;
            return iHashCode + (nestedLevelOneList == null ? 0 : nestedLevelOneList.hashCode());
        }

        @NotNull
        public String toString() {
            return "OnEGDSTextIconListItem(__typename=" + this.__typename + ", text=" + this.text + ", nestedLevelOneList=" + this.nestedLevelOneList + ")";
        }
    }

    /* compiled from: DiscoveryDetailsList.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Ljo/s3$n;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo.s3$n, reason: from toString */
    public static final /* data */ class OnEGDSTextStandardListItem {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public OnEGDSTextStandardListItem(@NotNull String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnEGDSTextStandardListItem) && Intrinsics.m123810e(this.text, ((OnEGDSTextStandardListItem) other).text);
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnEGDSTextStandardListItem(text=" + this.text + ")";
        }
    }

    /* compiled from: DiscoveryDetailsList.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Ljo/s3$o;", "", "", "Ljo/s3$e;", "listItems", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo.s3$o, reason: from toString */
    public static final /* data */ class OnEGDSUnorderedList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final java.util.List<ListItem1> listItems;

        public OnEGDSUnorderedList(@NotNull java.util.List<ListItem1> listItems) {
            Intrinsics.checkNotNullParameter(listItems, "listItems");
            this.listItems = listItems;
        }

        @NotNull
        /* renamed from: a */
        public final java.util.List<ListItem1> m112398a() {
            return this.listItems;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof OnEGDSUnorderedList) && Intrinsics.m123810e(this.listItems, ((OnEGDSUnorderedList) other).listItems);
        }

        public int hashCode() {
            return this.listItems.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnEGDSUnorderedList(listItems=" + this.listItems + ")";
        }
    }

    /* compiled from: DiscoveryDetailsList.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Ljo/s3$p;", "", "Ljo/s3$a;", "additionalDescription", "Ljo/s3$d;", "list", "<init>", "(Ljo/s3$a;Ljo/s3$d;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljo/s3$a;", "()Ljo/s3$a;", "b", "Ljo/s3$d;", "()Ljo/s3$d;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: jo.s3$p, reason: from toString */
    public static final /* data */ class OnEnrichedDetailsList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final AdditionalDescription additionalDescription;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List list;

        public OnEnrichedDetailsList(AdditionalDescription additionalDescription, List list) {
            this.additionalDescription = additionalDescription;
            this.list = list;
        }

        /* renamed from: a, reason: from getter */
        public final AdditionalDescription getAdditionalDescription() {
            return this.additionalDescription;
        }

        /* renamed from: b, reason: from getter */
        public final List getList() {
            return this.list;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnEnrichedDetailsList)) {
                return false;
            }
            OnEnrichedDetailsList onEnrichedDetailsList = (OnEnrichedDetailsList) other;
            return Intrinsics.m123810e(this.additionalDescription, onEnrichedDetailsList.additionalDescription) && Intrinsics.m123810e(this.list, onEnrichedDetailsList.list);
        }

        public int hashCode() {
            AdditionalDescription additionalDescription = this.additionalDescription;
            int iHashCode = (additionalDescription == null ? 0 : additionalDescription.hashCode()) * 31;
            List list = this.list;
            return iHashCode + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnEnrichedDetailsList(additionalDescription=" + this.additionalDescription + ", list=" + this.list + ")";
        }
    }

    public DiscoveryDetailsList(@NotNull String __typename, OnEGDSBulletedList onEGDSBulletedList, OnEGDSTextIconList onEGDSTextIconList, OnEGDSUnorderedList onEGDSUnorderedList, OnEnrichedDetailsList onEnrichedDetailsList, OnEGDSSpannableList onEGDSSpannableList) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.onEGDSBulletedList = onEGDSBulletedList;
        this.onEGDSTextIconList = onEGDSTextIconList;
        this.onEGDSUnorderedList = onEGDSUnorderedList;
        this.onEnrichedDetailsList = onEnrichedDetailsList;
        this.onEGDSSpannableList = onEGDSSpannableList;
    }

    /* renamed from: a, reason: from getter */
    public final OnEGDSBulletedList getOnEGDSBulletedList() {
        return this.onEGDSBulletedList;
    }

    /* renamed from: b, reason: from getter */
    public final OnEGDSSpannableList getOnEGDSSpannableList() {
        return this.onEGDSSpannableList;
    }

    /* renamed from: c, reason: from getter */
    public final OnEGDSTextIconList getOnEGDSTextIconList() {
        return this.onEGDSTextIconList;
    }

    /* renamed from: d, reason: from getter */
    public final OnEGDSUnorderedList getOnEGDSUnorderedList() {
        return this.onEGDSUnorderedList;
    }

    /* renamed from: e, reason: from getter */
    public final OnEnrichedDetailsList getOnEnrichedDetailsList() {
        return this.onEnrichedDetailsList;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DiscoveryDetailsList)) {
            return false;
        }
        DiscoveryDetailsList discoveryDetailsList = (DiscoveryDetailsList) other;
        return Intrinsics.m123810e(this.__typename, discoveryDetailsList.__typename) && Intrinsics.m123810e(this.onEGDSBulletedList, discoveryDetailsList.onEGDSBulletedList) && Intrinsics.m123810e(this.onEGDSTextIconList, discoveryDetailsList.onEGDSTextIconList) && Intrinsics.m123810e(this.onEGDSUnorderedList, discoveryDetailsList.onEGDSUnorderedList) && Intrinsics.m123810e(this.onEnrichedDetailsList, discoveryDetailsList.onEnrichedDetailsList) && Intrinsics.m123810e(this.onEGDSSpannableList, discoveryDetailsList.onEGDSSpannableList);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        OnEGDSBulletedList onEGDSBulletedList = this.onEGDSBulletedList;
        int iHashCode2 = (iHashCode + (onEGDSBulletedList == null ? 0 : onEGDSBulletedList.hashCode())) * 31;
        OnEGDSTextIconList onEGDSTextIconList = this.onEGDSTextIconList;
        int iHashCode3 = (iHashCode2 + (onEGDSTextIconList == null ? 0 : onEGDSTextIconList.hashCode())) * 31;
        OnEGDSUnorderedList onEGDSUnorderedList = this.onEGDSUnorderedList;
        int iHashCode4 = (iHashCode3 + (onEGDSUnorderedList == null ? 0 : onEGDSUnorderedList.hashCode())) * 31;
        OnEnrichedDetailsList onEnrichedDetailsList = this.onEnrichedDetailsList;
        int iHashCode5 = (iHashCode4 + (onEnrichedDetailsList == null ? 0 : onEnrichedDetailsList.hashCode())) * 31;
        OnEGDSSpannableList onEGDSSpannableList = this.onEGDSSpannableList;
        return iHashCode5 + (onEGDSSpannableList != null ? onEGDSSpannableList.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DiscoveryDetailsList(__typename=" + this.__typename + ", onEGDSBulletedList=" + this.onEGDSBulletedList + ", onEGDSTextIconList=" + this.onEGDSTextIconList + ", onEGDSUnorderedList=" + this.onEGDSUnorderedList + ", onEnrichedDetailsList=" + this.onEnrichedDetailsList + ", onEGDSSpannableList=" + this.onEGDSSpannableList + ")";
    }
}
