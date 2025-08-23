package p214em;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.cc3;
import org.jetbrains.annotations.NotNull;

/* compiled from: ShoppingProductContentItem.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0015\b\u0087\b\u0018\u00002\u00020\u0001:\t\u001a\u001e%\" '\u0018)\u001cB7\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0016\u001a\u00020\u00152\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u000fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001dR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u0018\u0010$R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(¨\u0006*"}, m122960d2 = {"Lem/i1;", "Lma/m0;", "", "__typename", "Lem/i1$e;", "onEGDSPlainText", "Lem/i1$f;", "onShoppingProductContentGraphicsItem", "Lem/i1$h;", "onShoppingProductContentItemTexts", "Lem/i1$g;", "onShoppingProductContentItemMarkup", "<init>", "(Ljava/lang/String;Lem/i1$e;Lem/i1$f;Lem/i1$h;Lem/i1$g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Lem/i1$e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lem/i1$e;", PhoneLaunchActivity.TAG, "Lem/i1$f;", "b", "()Lem/i1$f;", "g", "Lem/i1$h;", "()Lem/i1$h;", "h", "Lem/i1$g;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lem/i1$g;", "i", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: em.i1, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class ShoppingProductContentItem implements InterfaceC46486m0 {

    /* renamed from: i */
    public static final int f90178i = 8;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final OnEGDSPlainText onEGDSPlainText;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final OnShoppingProductContentGraphicsItem onShoppingProductContentGraphicsItem;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final OnShoppingProductContentItemTexts onShoppingProductContentItemTexts;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final OnShoppingProductContentItemMarkup onShoppingProductContentItemMarkup;

    /* compiled from: ShoppingProductContentItem.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\t¨\u0006\u0016"}, m122960d2 = {"Lem/i1$a;", "", "Lmd0/cc3;", "markupType", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Lmd0/cc3;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/cc3;", "()Lmd0/cc3;", "b", "Ljava/lang/String;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: em.i1$a, reason: from toString */
    public static final /* data */ class Content {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final cc3 markupType;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public Content(@NotNull cc3 markupType, @NotNull String text) {
            Intrinsics.checkNotNullParameter(markupType, "markupType");
            Intrinsics.checkNotNullParameter(text, "text");
            this.markupType = markupType;
            this.text = text;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final cc3 getMarkupType() {
            return this.markupType;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Content)) {
                return false;
            }
            Content content = (Content) other;
            return this.markupType == content.markupType && Intrinsics.m123810e(this.text, content.text);
        }

        public int hashCode() {
            return (this.markupType.hashCode() * 31) + this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "Content(markupType=" + this.markupType + ", text=" + this.text + ")";
        }
    }

    /* compiled from: ShoppingProductContentItem.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lem/i1$b;", "", "", "__typename", "Lke/n;", "clientSideImpressionEventAnalytics", "<init>", "(Ljava/lang/String;Lke/n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/n;", "()Lke/n;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: em.i1$b, reason: from toString */
    public static final /* data */ class ImpressionAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics;

        public ImpressionAnalytics(@NotNull String __typename, @NotNull ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideImpressionEventAnalytics, "clientSideImpressionEventAnalytics");
            this.__typename = __typename;
            this.clientSideImpressionEventAnalytics = clientSideImpressionEventAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideImpressionEventAnalytics getClientSideImpressionEventAnalytics() {
            return this.clientSideImpressionEventAnalytics;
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
            if (!(other instanceof ImpressionAnalytics)) {
                return false;
            }
            ImpressionAnalytics impressionAnalytics = (ImpressionAnalytics) other;
            return Intrinsics.m123810e(this.__typename, impressionAnalytics.__typename) && Intrinsics.m123810e(this.clientSideImpressionEventAnalytics, impressionAnalytics.clientSideImpressionEventAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideImpressionEventAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImpressionAnalytics(__typename=" + this.__typename + ", clientSideImpressionEventAnalytics=" + this.clientSideImpressionEventAnalytics + ")";
        }
    }

    /* compiled from: ShoppingProductContentItem.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lem/i1$c;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: em.i1$c, reason: from toString */
    public static final /* data */ class LeadingIcon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Icon icon;

        public LeadingIcon(@NotNull String __typename, @NotNull Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.__typename = __typename;
            this.icon = icon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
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
            if (!(other instanceof LeadingIcon)) {
                return false;
            }
            LeadingIcon leadingIcon = (LeadingIcon) other;
            return Intrinsics.m123810e(this.__typename, leadingIcon.__typename) && Intrinsics.m123810e(this.icon, leadingIcon.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "LeadingIcon(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: ShoppingProductContentItem.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lem/i1$d;", "", "", "__typename", "Lem/e;", "mediaItem", "<init>", "(Ljava/lang/String;Lem/e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lem/e;", "()Lem/e;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: em.i1$d, reason: from toString */
    public static final /* data */ class MediaItem {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final p214em.MediaItem mediaItem;

        public MediaItem(@NotNull String __typename, @NotNull p214em.MediaItem mediaItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(mediaItem, "mediaItem");
            this.__typename = __typename;
            this.mediaItem = mediaItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final p214em.MediaItem getMediaItem() {
            return this.mediaItem;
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
            if (!(other instanceof MediaItem)) {
                return false;
            }
            MediaItem mediaItem = (MediaItem) other;
            return Intrinsics.m123810e(this.__typename, mediaItem.__typename) && Intrinsics.m123810e(this.mediaItem, mediaItem.mediaItem);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.mediaItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "MediaItem(__typename=" + this.__typename + ", mediaItem=" + this.mediaItem + ")";
        }
    }

    /* compiled from: ShoppingProductContentItem.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0014\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0011\u0010\t¨\u0006\u0015"}, m122960d2 = {"Lem/i1$e;", "", "", "__typename", TextNodeElement.JSON_PROPERTY_TEXT, Constants.HOTEL_FILTER_ACCESSIBILITY, "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: em.i1$e, reason: from toString */
    public static final /* data */ class OnEGDSPlainText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String accessibility;

        public OnEGDSPlainText(@NotNull String __typename, @NotNull String text, String str) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(text, "text");
            this.__typename = __typename;
            this.text = text;
            this.accessibility = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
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
            if (!(other instanceof OnEGDSPlainText)) {
                return false;
            }
            OnEGDSPlainText onEGDSPlainText = (OnEGDSPlainText) other;
            return Intrinsics.m123810e(this.__typename, onEGDSPlainText.__typename) && Intrinsics.m123810e(this.text, onEGDSPlainText.text) && Intrinsics.m123810e(this.accessibility, onEGDSPlainText.accessibility);
        }

        public int hashCode() {
            int iHashCode = ((this.__typename.hashCode() * 31) + this.text.hashCode()) * 31;
            String str = this.accessibility;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "OnEGDSPlainText(__typename=" + this.__typename + ", text=" + this.text + ", accessibility=" + this.accessibility + ")";
        }
    }

    /* compiled from: ShoppingProductContentItem.kt */
    @Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001Bq\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0017\u001a\u00020\u0016HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b$\u0010\u001e\u001a\u0004\b$\u0010\u0015R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\"\u0010%\u001a\u0004\b&\u0010'R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b&\u0010(\u001a\u0004\b)\u0010*R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b)\u0010\u001e\u001a\u0004\b+\u0010\u0015R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b+\u0010\u001e\u001a\u0004\b,\u0010\u0015R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b-\u0010\u001e\u001a\u0004\b-\u0010\u0015R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b,\u0010\u001e\u001a\u0004\b \u0010\u0015R\u0019\u0010\u000f\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b.\u0010\u001e\u001a\u0004\b\u001d\u0010\u0015R\u0019\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b\u001f\u0010/\u001a\u0004\b.\u00100¨\u00061"}, m122960d2 = {"Lem/i1$f;", "", "", "__typename", "Lem/i1$b;", "impressionAnalytics", "clickStreamAnalytics", "Lem/i1$c;", "leadingIcon", "Lem/i1$d;", "mediaItem", "state", TextNodeElement.JSON_PROPERTY_TEXT, "subText", "additionalText", "actionId", "Lem/i1$i;", "trailingIcon", "<init>", "(Ljava/lang/String;Lem/i1$b;Ljava/lang/String;Lem/i1$c;Lem/i1$d;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lem/i1$i;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "k", "b", "Lem/i1$b;", "d", "()Lem/i1$b;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lem/i1$c;", "e", "()Lem/i1$c;", "Lem/i1$d;", PhoneLaunchActivity.TAG, "()Lem/i1$d;", "g", "i", "h", "j", "Lem/i1$i;", "()Lem/i1$i;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: em.i1$f, reason: from toString */
    public static final /* data */ class OnShoppingProductContentGraphicsItem {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final ImpressionAnalytics impressionAnalytics;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String clickStreamAnalytics;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final LeadingIcon leadingIcon;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final MediaItem mediaItem;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final String state;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final String subText;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        public final String additionalText;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        public final String actionId;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        public final TrailingIcon trailingIcon;

        public OnShoppingProductContentGraphicsItem(@NotNull String __typename, ImpressionAnalytics impressionAnalytics, String str, LeadingIcon leadingIcon, MediaItem mediaItem, String str2, @NotNull String text, String str3, String str4, String str5, TrailingIcon trailingIcon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(text, "text");
            this.__typename = __typename;
            this.impressionAnalytics = impressionAnalytics;
            this.clickStreamAnalytics = str;
            this.leadingIcon = leadingIcon;
            this.mediaItem = mediaItem;
            this.state = str2;
            this.text = text;
            this.subText = str3;
            this.additionalText = str4;
            this.actionId = str5;
            this.trailingIcon = trailingIcon;
        }

        /* renamed from: a, reason: from getter */
        public final String getActionId() {
            return this.actionId;
        }

        /* renamed from: b, reason: from getter */
        public final String getAdditionalText() {
            return this.additionalText;
        }

        /* renamed from: c, reason: from getter */
        public final String getClickStreamAnalytics() {
            return this.clickStreamAnalytics;
        }

        /* renamed from: d, reason: from getter */
        public final ImpressionAnalytics getImpressionAnalytics() {
            return this.impressionAnalytics;
        }

        /* renamed from: e, reason: from getter */
        public final LeadingIcon getLeadingIcon() {
            return this.leadingIcon;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnShoppingProductContentGraphicsItem)) {
                return false;
            }
            OnShoppingProductContentGraphicsItem onShoppingProductContentGraphicsItem = (OnShoppingProductContentGraphicsItem) other;
            return Intrinsics.m123810e(this.__typename, onShoppingProductContentGraphicsItem.__typename) && Intrinsics.m123810e(this.impressionAnalytics, onShoppingProductContentGraphicsItem.impressionAnalytics) && Intrinsics.m123810e(this.clickStreamAnalytics, onShoppingProductContentGraphicsItem.clickStreamAnalytics) && Intrinsics.m123810e(this.leadingIcon, onShoppingProductContentGraphicsItem.leadingIcon) && Intrinsics.m123810e(this.mediaItem, onShoppingProductContentGraphicsItem.mediaItem) && Intrinsics.m123810e(this.state, onShoppingProductContentGraphicsItem.state) && Intrinsics.m123810e(this.text, onShoppingProductContentGraphicsItem.text) && Intrinsics.m123810e(this.subText, onShoppingProductContentGraphicsItem.subText) && Intrinsics.m123810e(this.additionalText, onShoppingProductContentGraphicsItem.additionalText) && Intrinsics.m123810e(this.actionId, onShoppingProductContentGraphicsItem.actionId) && Intrinsics.m123810e(this.trailingIcon, onShoppingProductContentGraphicsItem.trailingIcon);
        }

        /* renamed from: f, reason: from getter */
        public final MediaItem getMediaItem() {
            return this.mediaItem;
        }

        /* renamed from: g, reason: from getter */
        public final String getState() {
            return this.state;
        }

        /* renamed from: h, reason: from getter */
        public final String getSubText() {
            return this.subText;
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            ImpressionAnalytics impressionAnalytics = this.impressionAnalytics;
            int iHashCode2 = (iHashCode + (impressionAnalytics == null ? 0 : impressionAnalytics.hashCode())) * 31;
            String str = this.clickStreamAnalytics;
            int iHashCode3 = (iHashCode2 + (str == null ? 0 : str.hashCode())) * 31;
            LeadingIcon leadingIcon = this.leadingIcon;
            int iHashCode4 = (iHashCode3 + (leadingIcon == null ? 0 : leadingIcon.hashCode())) * 31;
            MediaItem mediaItem = this.mediaItem;
            int iHashCode5 = (iHashCode4 + (mediaItem == null ? 0 : mediaItem.hashCode())) * 31;
            String str2 = this.state;
            int iHashCode6 = (((iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31) + this.text.hashCode()) * 31;
            String str3 = this.subText;
            int iHashCode7 = (iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31;
            String str4 = this.additionalText;
            int iHashCode8 = (iHashCode7 + (str4 == null ? 0 : str4.hashCode())) * 31;
            String str5 = this.actionId;
            int iHashCode9 = (iHashCode8 + (str5 == null ? 0 : str5.hashCode())) * 31;
            TrailingIcon trailingIcon = this.trailingIcon;
            return iHashCode9 + (trailingIcon != null ? trailingIcon.hashCode() : 0);
        }

        @NotNull
        /* renamed from: i, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* renamed from: j, reason: from getter */
        public final TrailingIcon getTrailingIcon() {
            return this.trailingIcon;
        }

        @NotNull
        /* renamed from: k, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        @NotNull
        public String toString() {
            return "OnShoppingProductContentGraphicsItem(__typename=" + this.__typename + ", impressionAnalytics=" + this.impressionAnalytics + ", clickStreamAnalytics=" + this.clickStreamAnalytics + ", leadingIcon=" + this.leadingIcon + ", mediaItem=" + this.mediaItem + ", state=" + this.state + ", text=" + this.text + ", subText=" + this.subText + ", additionalText=" + this.additionalText + ", actionId=" + this.actionId + ", trailingIcon=" + this.trailingIcon + ")";
        }
    }

    /* compiled from: ShoppingProductContentItem.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lem/i1$g;", "", "", "__typename", "Lem/i1$a;", "content", "<init>", "(Ljava/lang/String;Lem/i1$a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lem/i1$a;", "()Lem/i1$a;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: em.i1$g, reason: from toString */
    public static final /* data */ class OnShoppingProductContentItemMarkup {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Content content;

        public OnShoppingProductContentItemMarkup(@NotNull String __typename, @NotNull Content content) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(content, "content");
            this.__typename = __typename;
            this.content = content;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Content getContent() {
            return this.content;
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
            if (!(other instanceof OnShoppingProductContentItemMarkup)) {
                return false;
            }
            OnShoppingProductContentItemMarkup onShoppingProductContentItemMarkup = (OnShoppingProductContentItemMarkup) other;
            return Intrinsics.m123810e(this.__typename, onShoppingProductContentItemMarkup.__typename) && Intrinsics.m123810e(this.content, onShoppingProductContentItemMarkup.content);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.content.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnShoppingProductContentItemMarkup(__typename=" + this.__typename + ", content=" + this.content + ")";
        }
    }

    /* compiled from: ShoppingProductContentItem.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u001f\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0012\u0010\u0017R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0015\u0010\n¨\u0006\u0018"}, m122960d2 = {"Lem/i1$h;", "", "", "__typename", "", "contents", "type", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ljava/util/List;", "()Ljava/util/List;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: em.i1$h, reason: from toString */
    public static final /* data */ class OnShoppingProductContentItemTexts {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List<String> contents;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String type;

        public OnShoppingProductContentItemTexts(@NotNull String __typename, List<String> list, String str) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.contents = list;
            this.type = str;
        }

        /* renamed from: a */
        public final List<String> m74567a() {
            return this.contents;
        }

        /* renamed from: b, reason: from getter */
        public final String getType() {
            return this.type;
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
            if (!(other instanceof OnShoppingProductContentItemTexts)) {
                return false;
            }
            OnShoppingProductContentItemTexts onShoppingProductContentItemTexts = (OnShoppingProductContentItemTexts) other;
            return Intrinsics.m123810e(this.__typename, onShoppingProductContentItemTexts.__typename) && Intrinsics.m123810e(this.contents, onShoppingProductContentItemTexts.contents) && Intrinsics.m123810e(this.type, onShoppingProductContentItemTexts.type);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            List<String> list = this.contents;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            String str = this.type;
            return iHashCode2 + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnShoppingProductContentItemTexts(__typename=" + this.__typename + ", contents=" + this.contents + ", type=" + this.type + ")";
        }
    }

    /* compiled from: ShoppingProductContentItem.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lem/i1$i;", "", "", "__typename", "Lem/i0;", "shoppingActionableIcon", "<init>", "(Ljava/lang/String;Lem/i0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lem/i0;", "()Lem/i0;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: em.i1$i, reason: from toString */
    public static final /* data */ class TrailingIcon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingActionableIcon shoppingActionableIcon;

        public TrailingIcon(@NotNull String __typename, @NotNull ShoppingActionableIcon shoppingActionableIcon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingActionableIcon, "shoppingActionableIcon");
            this.__typename = __typename;
            this.shoppingActionableIcon = shoppingActionableIcon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingActionableIcon getShoppingActionableIcon() {
            return this.shoppingActionableIcon;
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
            if (!(other instanceof TrailingIcon)) {
                return false;
            }
            TrailingIcon trailingIcon = (TrailingIcon) other;
            return Intrinsics.m123810e(this.__typename, trailingIcon.__typename) && Intrinsics.m123810e(this.shoppingActionableIcon, trailingIcon.shoppingActionableIcon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingActionableIcon.hashCode();
        }

        @NotNull
        public String toString() {
            return "TrailingIcon(__typename=" + this.__typename + ", shoppingActionableIcon=" + this.shoppingActionableIcon + ")";
        }
    }

    public ShoppingProductContentItem(@NotNull String __typename, OnEGDSPlainText onEGDSPlainText, OnShoppingProductContentGraphicsItem onShoppingProductContentGraphicsItem, OnShoppingProductContentItemTexts onShoppingProductContentItemTexts, OnShoppingProductContentItemMarkup onShoppingProductContentItemMarkup) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.onEGDSPlainText = onEGDSPlainText;
        this.onShoppingProductContentGraphicsItem = onShoppingProductContentGraphicsItem;
        this.onShoppingProductContentItemTexts = onShoppingProductContentItemTexts;
        this.onShoppingProductContentItemMarkup = onShoppingProductContentItemMarkup;
    }

    /* renamed from: a, reason: from getter */
    public final OnEGDSPlainText getOnEGDSPlainText() {
        return this.onEGDSPlainText;
    }

    /* renamed from: b, reason: from getter */
    public final OnShoppingProductContentGraphicsItem getOnShoppingProductContentGraphicsItem() {
        return this.onShoppingProductContentGraphicsItem;
    }

    /* renamed from: c, reason: from getter */
    public final OnShoppingProductContentItemMarkup getOnShoppingProductContentItemMarkup() {
        return this.onShoppingProductContentItemMarkup;
    }

    /* renamed from: d, reason: from getter */
    public final OnShoppingProductContentItemTexts getOnShoppingProductContentItemTexts() {
        return this.onShoppingProductContentItemTexts;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ShoppingProductContentItem)) {
            return false;
        }
        ShoppingProductContentItem shoppingProductContentItem = (ShoppingProductContentItem) other;
        return Intrinsics.m123810e(this.__typename, shoppingProductContentItem.__typename) && Intrinsics.m123810e(this.onEGDSPlainText, shoppingProductContentItem.onEGDSPlainText) && Intrinsics.m123810e(this.onShoppingProductContentGraphicsItem, shoppingProductContentItem.onShoppingProductContentGraphicsItem) && Intrinsics.m123810e(this.onShoppingProductContentItemTexts, shoppingProductContentItem.onShoppingProductContentItemTexts) && Intrinsics.m123810e(this.onShoppingProductContentItemMarkup, shoppingProductContentItem.onShoppingProductContentItemMarkup);
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        OnEGDSPlainText onEGDSPlainText = this.onEGDSPlainText;
        int iHashCode2 = (iHashCode + (onEGDSPlainText == null ? 0 : onEGDSPlainText.hashCode())) * 31;
        OnShoppingProductContentGraphicsItem onShoppingProductContentGraphicsItem = this.onShoppingProductContentGraphicsItem;
        int iHashCode3 = (iHashCode2 + (onShoppingProductContentGraphicsItem == null ? 0 : onShoppingProductContentGraphicsItem.hashCode())) * 31;
        OnShoppingProductContentItemTexts onShoppingProductContentItemTexts = this.onShoppingProductContentItemTexts;
        int iHashCode4 = (iHashCode3 + (onShoppingProductContentItemTexts == null ? 0 : onShoppingProductContentItemTexts.hashCode())) * 31;
        OnShoppingProductContentItemMarkup onShoppingProductContentItemMarkup = this.onShoppingProductContentItemMarkup;
        return iHashCode4 + (onShoppingProductContentItemMarkup != null ? onShoppingProductContentItemMarkup.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "ShoppingProductContentItem(__typename=" + this.__typename + ", onEGDSPlainText=" + this.onEGDSPlainText + ", onShoppingProductContentGraphicsItem=" + this.onShoppingProductContentGraphicsItem + ", onShoppingProductContentItemTexts=" + this.onShoppingProductContentItemTexts + ", onShoppingProductContentItemMarkup=" + this.onShoppingProductContentItemMarkup + ")";
    }
}
