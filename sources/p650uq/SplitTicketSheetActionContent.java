package p650uq;

import as.EGDSTextListItemFragment;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.salesforce.marketingcloud.storage.p158db.C20312i;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.qq0;
import org.jetbrains.annotations.NotNull;

/* compiled from: SplitTicketSheetActionContent.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001:\u0004\u0015\u001b\u0013\u0019B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001a¨\u0006\u001c"}, m122960d2 = {"Luq/l1;", "Lma/m0;", "Luq/l1$a;", "heading", "Luq/l1$c;", C20312i.f69494e, "<init>", "(Luq/l1$a;Luq/l1$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Luq/l1$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Luq/l1$a;", "e", "Luq/l1$c;", "b", "()Luq/l1$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uq.l1, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class SplitTicketSheetActionContent implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Heading heading;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Messages messages;

    /* compiled from: SplitTicketSheetActionContent.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Luq/l1$a;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uq.l1$a, reason: from toString */
    public static final /* data */ class Heading {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public Heading(@NotNull String text) {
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
            return (other instanceof Heading) && Intrinsics.m123810e(this.text, ((Heading) other).text);
        }

        public int hashCode() {
            return this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "Heading(text=" + this.text + ")";
        }
    }

    /* compiled from: SplitTicketSheetActionContent.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Luq/l1$b;", "", "", "__typename", "Las/x;", "eGDSTextListItemFragment", "<init>", "(Ljava/lang/String;Las/x;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Las/x;", "()Las/x;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uq.l1$b, reason: from toString */
    public static final /* data */ class ListItem {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSTextListItemFragment eGDSTextListItemFragment;

        public ListItem(@NotNull String __typename, @NotNull EGDSTextListItemFragment eGDSTextListItemFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSTextListItemFragment, "eGDSTextListItemFragment");
            this.__typename = __typename;
            this.eGDSTextListItemFragment = eGDSTextListItemFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSTextListItemFragment getEGDSTextListItemFragment() {
            return this.eGDSTextListItemFragment;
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
            if (!(other instanceof ListItem)) {
                return false;
            }
            ListItem listItem = (ListItem) other;
            return Intrinsics.m123810e(this.__typename, listItem.__typename) && Intrinsics.m123810e(this.eGDSTextListItemFragment, listItem.eGDSTextListItemFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSTextListItemFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "ListItem(__typename=" + this.__typename + ", eGDSTextListItemFragment=" + this.eGDSTextListItemFragment + ")";
        }
    }

    /* compiled from: SplitTicketSheetActionContent.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Luq/l1$c;", "", "", "__typename", "Luq/l1$d;", "onEGDSBulletedList", "<init>", "(Ljava/lang/String;Luq/l1$d;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Luq/l1$d;", "()Luq/l1$d;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uq.l1$c, reason: from toString */
    public static final /* data */ class Messages {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnEGDSBulletedList onEGDSBulletedList;

        public Messages(@NotNull String __typename, OnEGDSBulletedList onEGDSBulletedList) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onEGDSBulletedList = onEGDSBulletedList;
        }

        /* renamed from: a, reason: from getter */
        public final OnEGDSBulletedList getOnEGDSBulletedList() {
            return this.onEGDSBulletedList;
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
            if (!(other instanceof Messages)) {
                return false;
            }
            Messages messages = (Messages) other;
            return Intrinsics.m123810e(this.__typename, messages.__typename) && Intrinsics.m123810e(this.onEGDSBulletedList, messages.onEGDSBulletedList);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnEGDSBulletedList onEGDSBulletedList = this.onEGDSBulletedList;
            return iHashCode + (onEGDSBulletedList == null ? 0 : onEGDSBulletedList.hashCode());
        }

        @NotNull
        public String toString() {
            return "Messages(__typename=" + this.__typename + ", onEGDSBulletedList=" + this.onEGDSBulletedList + ")";
        }
    }

    /* compiled from: SplitTicketSheetActionContent.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\f¨\u0006\u001c"}, m122960d2 = {"Luq/l1$d;", "", "", "Luq/l1$b;", "listItems", "Lmd0/qq0;", "size", "", "__typename", "<init>", "(Ljava/util/List;Lmd0/qq0;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Lmd0/qq0;", "()Lmd0/qq0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uq.l1$d, reason: from toString */
    public static final /* data */ class OnEGDSBulletedList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<ListItem> listItems;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final qq0 size;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        public OnEGDSBulletedList(@NotNull List<ListItem> listItems, qq0 qq0Var, @NotNull String __typename) {
            Intrinsics.checkNotNullParameter(listItems, "listItems");
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.listItems = listItems;
            this.size = qq0Var;
            this.__typename = __typename;
        }

        @NotNull
        /* renamed from: a */
        public final List<ListItem> m238607a() {
            return this.listItems;
        }

        /* renamed from: b, reason: from getter */
        public final qq0 getSize() {
            return this.size;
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
            if (!(other instanceof OnEGDSBulletedList)) {
                return false;
            }
            OnEGDSBulletedList onEGDSBulletedList = (OnEGDSBulletedList) other;
            return Intrinsics.m123810e(this.listItems, onEGDSBulletedList.listItems) && this.size == onEGDSBulletedList.size && Intrinsics.m123810e(this.__typename, onEGDSBulletedList.__typename);
        }

        public int hashCode() {
            int iHashCode = this.listItems.hashCode() * 31;
            qq0 qq0Var = this.size;
            return ((iHashCode + (qq0Var == null ? 0 : qq0Var.hashCode())) * 31) + this.__typename.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnEGDSBulletedList(listItems=" + this.listItems + ", size=" + this.size + ", __typename=" + this.__typename + ")";
        }
    }

    public SplitTicketSheetActionContent(Heading heading, Messages messages) {
        this.heading = heading;
        this.messages = messages;
    }

    /* renamed from: a, reason: from getter */
    public final Heading getHeading() {
        return this.heading;
    }

    /* renamed from: b, reason: from getter */
    public final Messages getMessages() {
        return this.messages;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SplitTicketSheetActionContent)) {
            return false;
        }
        SplitTicketSheetActionContent splitTicketSheetActionContent = (SplitTicketSheetActionContent) other;
        return Intrinsics.m123810e(this.heading, splitTicketSheetActionContent.heading) && Intrinsics.m123810e(this.messages, splitTicketSheetActionContent.messages);
    }

    public int hashCode() {
        Heading heading = this.heading;
        int iHashCode = (heading == null ? 0 : heading.hashCode()) * 31;
        Messages messages = this.messages;
        return iHashCode + (messages != null ? messages.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SplitTicketSheetActionContent(heading=" + this.heading + ", messages=" + this.messages + ")";
    }
}
