package p046bu;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import cu.C20658a0;
import cu.C20679v;
import ke.ClientSideImpressionEventAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.CollectionPaginationContextInput;
import md0.ContextInput;
import md0.PageContextInput;
import md0.v33;
import org.jetbrains.annotations.NotNull;
import p189du.CollectionTabbedCarouselMediaTilesBody;
import p249fu.C28014c;
import p295ho.CollectionClickstreamAnalytics;
import qa.InterfaceC62145g;

/* compiled from: DiscoveryPackageCollectionQuery.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u0014\b\u0086\b\u0018\u0000 :2\b\u0012\u0004\u0012\u00020\u00020\u0001:\t92.;7,4:0Bg\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0010\b\u0002\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0007\u0012\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u0007\u0012\u0010\b\u0002\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u0007¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u000f\u0010\u0015\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0015\u0010\u0014J\u000f\u0010\u0016\u001a\u00020\u0003H\u0016¢\u0006\u0004\b\u0016\u0010\u0014J'\u0010\u001d\u001a\u00020\u001c2\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u0015\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u000f\u0010#\u001a\u00020\"H\u0016¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b%\u0010\u0014J\u0010\u0010&\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b&\u0010'J\u001a\u0010*\u001a\u00020\u000f2\b\u0010)\u001a\u0004\u0018\u00010(HÖ\u0003¢\u0006\u0004\b*\u0010+R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00078\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b0\u00106\u001a\u0004\b7\u00108R\u001f\u0010\r\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00078\u0006¢\u0006\f\n\u0004\b9\u00103\u001a\u0004\b,\u00105R\u001f\u0010\u000e\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\f0\u00078\u0006¢\u0006\f\n\u0004\b4\u00103\u001a\u0004\b2\u00105R\u001f\u0010\u0010\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000f0\u00078\u0006¢\u0006\f\n\u0004\b7\u00103\u001a\u0004\b9\u00105¨\u0006<"}, m122960d2 = {"Lbu/c;", "Lma/y0;", "Lbu/c$e;", "", "collectionId", "Lmd0/u40;", "context", "Lma/w0;", "Lmd0/wl2;", "pageContext", "Lmd0/u10;", "paginationContext", "", "collectionGroupsPageSize", "collectionItemsPerGroupPageSize", "", "hideCollectionHeaderSubTitle", "<init>", "(Ljava/lang/String;Lmd0/u40;Lma/w0;Lmd0/u10;Lma/w0;Lma/w0;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd0/u40;", "d", "()Lmd0/u40;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lma/w0;", PhoneLaunchActivity.TAG, "()Lma/w0;", "Lmd0/u10;", "g", "()Lmd0/u10;", "e", "h", "i", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bu.c, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class DiscoveryPackageCollectionQuery implements InterfaceC46510y0<Data> {

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String collectionId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<PageContextInput> pageContext;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final CollectionPaginationContextInput paginationContext;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Integer> collectionGroupsPageSize;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Integer> collectionItemsPerGroupPageSize;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<Boolean> hideCollectionHeaderSubTitle;

    /* compiled from: DiscoveryPackageCollectionQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lbu/c$a;", "", "", "__typename", "Ldu/t0;", "collectionTabbedCarouselMediaTilesBody", "<init>", "(Ljava/lang/String;Ldu/t0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ldu/t0;", "()Ldu/t0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bu.c$a, reason: from toString */
    public static final /* data */ class CollectionBody {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final CollectionTabbedCarouselMediaTilesBody collectionTabbedCarouselMediaTilesBody;

        public CollectionBody(@NotNull String __typename, CollectionTabbedCarouselMediaTilesBody collectionTabbedCarouselMediaTilesBody) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.collectionTabbedCarouselMediaTilesBody = collectionTabbedCarouselMediaTilesBody;
        }

        /* renamed from: a, reason: from getter */
        public final CollectionTabbedCarouselMediaTilesBody getCollectionTabbedCarouselMediaTilesBody() {
            return this.collectionTabbedCarouselMediaTilesBody;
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
            if (!(other instanceof CollectionBody)) {
                return false;
            }
            CollectionBody collectionBody = (CollectionBody) other;
            return Intrinsics.m123810e(this.__typename, collectionBody.__typename) && Intrinsics.m123810e(this.collectionTabbedCarouselMediaTilesBody, collectionBody.collectionTabbedCarouselMediaTilesBody);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            CollectionTabbedCarouselMediaTilesBody collectionTabbedCarouselMediaTilesBody = this.collectionTabbedCarouselMediaTilesBody;
            return iHashCode + (collectionTabbedCarouselMediaTilesBody == null ? 0 : collectionTabbedCarouselMediaTilesBody.hashCode());
        }

        @NotNull
        public String toString() {
            return "CollectionBody(__typename=" + this.__typename + ", collectionTabbedCarouselMediaTilesBody=" + this.collectionTabbedCarouselMediaTilesBody + ")";
        }
    }

    /* compiled from: DiscoveryPackageCollectionQuery.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Lbu/c$b;", "", "", "title", NotificationMessage.NOTIF_KEY_SUB_TITLE, "description", "Lbu/c$i;", "termsAndConditionsDialog", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lbu/c$i;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lbu/c$i;", "()Lbu/c$i;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bu.c$b, reason: from toString */
    public static final /* data */ class CollectionHeader {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String title;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String subtitle;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String description;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final TermsAndConditionsDialog termsAndConditionsDialog;

        public CollectionHeader(@NotNull String title, String str, String str2, TermsAndConditionsDialog termsAndConditionsDialog) {
            Intrinsics.checkNotNullParameter(title, "title");
            this.title = title;
            this.subtitle = str;
            this.description = str2;
            this.termsAndConditionsDialog = termsAndConditionsDialog;
        }

        /* renamed from: a, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* renamed from: b, reason: from getter */
        public final String getSubtitle() {
            return this.subtitle;
        }

        /* renamed from: c, reason: from getter */
        public final TermsAndConditionsDialog getTermsAndConditionsDialog() {
            return this.termsAndConditionsDialog;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CollectionHeader)) {
                return false;
            }
            CollectionHeader collectionHeader = (CollectionHeader) other;
            return Intrinsics.m123810e(this.title, collectionHeader.title) && Intrinsics.m123810e(this.subtitle, collectionHeader.subtitle) && Intrinsics.m123810e(this.description, collectionHeader.description) && Intrinsics.m123810e(this.termsAndConditionsDialog, collectionHeader.termsAndConditionsDialog);
        }

        public int hashCode() {
            int iHashCode = this.title.hashCode() * 31;
            String str = this.subtitle;
            int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
            String str2 = this.description;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            TermsAndConditionsDialog termsAndConditionsDialog = this.termsAndConditionsDialog;
            return iHashCode3 + (termsAndConditionsDialog != null ? termsAndConditionsDialog.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CollectionHeader(title=" + this.title + ", subtitle=" + this.subtitle + ", description=" + this.description + ", termsAndConditionsDialog=" + this.termsAndConditionsDialog + ")";
        }
    }

    /* compiled from: DiscoveryPackageCollectionQuery.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0011\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u0017\u0010\u001cR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u001f\u0010!\u001a\u0004\b\"\u0010#R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b\"\u0010$\u001a\u0004\b\u001d\u0010\u000f¨\u0006%"}, m122960d2 = {"Lbu/c$c;", "", "Lbu/c$b;", "collectionHeader", "Lbu/c$a;", "collectionBody", "Lbu/c$f;", "impressionAnalytics", "Lbu/c$h;", "presentedAnalytics", "", "egRecommendationResponseId", "<init>", "(Lbu/c$b;Lbu/c$a;Lbu/c$f;Lbu/c$h;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lbu/c$b;", "b", "()Lbu/c$b;", "Lbu/c$a;", "()Lbu/c$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lbu/c$f;", "d", "()Lbu/c$f;", "Lbu/c$h;", "e", "()Lbu/c$h;", "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bu.c$c, reason: from toString */
    public static final /* data */ class CollectionPackagesCarousel {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final CollectionHeader collectionHeader;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final CollectionBody collectionBody;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final ImpressionAnalytics impressionAnalytics;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final PresentedAnalytics presentedAnalytics;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final String egRecommendationResponseId;

        public CollectionPackagesCarousel(CollectionHeader collectionHeader, CollectionBody collectionBody, ImpressionAnalytics impressionAnalytics, PresentedAnalytics presentedAnalytics, String str) {
            this.collectionHeader = collectionHeader;
            this.collectionBody = collectionBody;
            this.impressionAnalytics = impressionAnalytics;
            this.presentedAnalytics = presentedAnalytics;
            this.egRecommendationResponseId = str;
        }

        /* renamed from: a, reason: from getter */
        public final CollectionBody getCollectionBody() {
            return this.collectionBody;
        }

        /* renamed from: b, reason: from getter */
        public final CollectionHeader getCollectionHeader() {
            return this.collectionHeader;
        }

        /* renamed from: c, reason: from getter */
        public final String getEgRecommendationResponseId() {
            return this.egRecommendationResponseId;
        }

        /* renamed from: d, reason: from getter */
        public final ImpressionAnalytics getImpressionAnalytics() {
            return this.impressionAnalytics;
        }

        /* renamed from: e, reason: from getter */
        public final PresentedAnalytics getPresentedAnalytics() {
            return this.presentedAnalytics;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CollectionPackagesCarousel)) {
                return false;
            }
            CollectionPackagesCarousel collectionPackagesCarousel = (CollectionPackagesCarousel) other;
            return Intrinsics.m123810e(this.collectionHeader, collectionPackagesCarousel.collectionHeader) && Intrinsics.m123810e(this.collectionBody, collectionPackagesCarousel.collectionBody) && Intrinsics.m123810e(this.impressionAnalytics, collectionPackagesCarousel.impressionAnalytics) && Intrinsics.m123810e(this.presentedAnalytics, collectionPackagesCarousel.presentedAnalytics) && Intrinsics.m123810e(this.egRecommendationResponseId, collectionPackagesCarousel.egRecommendationResponseId);
        }

        public int hashCode() {
            CollectionHeader collectionHeader = this.collectionHeader;
            int iHashCode = (collectionHeader == null ? 0 : collectionHeader.hashCode()) * 31;
            CollectionBody collectionBody = this.collectionBody;
            int iHashCode2 = (iHashCode + (collectionBody == null ? 0 : collectionBody.hashCode())) * 31;
            ImpressionAnalytics impressionAnalytics = this.impressionAnalytics;
            int iHashCode3 = (iHashCode2 + (impressionAnalytics == null ? 0 : impressionAnalytics.hashCode())) * 31;
            PresentedAnalytics presentedAnalytics = this.presentedAnalytics;
            int iHashCode4 = (iHashCode3 + (presentedAnalytics == null ? 0 : presentedAnalytics.hashCode())) * 31;
            String str = this.egRecommendationResponseId;
            return iHashCode4 + (str != null ? str.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CollectionPackagesCarousel(collectionHeader=" + this.collectionHeader + ", collectionBody=" + this.collectionBody + ", impressionAnalytics=" + this.impressionAnalytics + ", presentedAnalytics=" + this.presentedAnalytics + ", egRecommendationResponseId=" + this.egRecommendationResponseId + ")";
        }
    }

    /* compiled from: DiscoveryPackageCollectionQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lbu/c$d;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bu.c$d, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m30016a() {
            return "query DiscoveryPackageCollection($collectionId: String!, $context: ContextInput!, $pageContext: PageContextInput, $paginationContext: CollectionPaginationContextInput!, $collectionGroupsPageSize: Int, $collectionItemsPerGroupPageSize: Int, $hideCollectionHeaderSubTitle: Boolean = false ) { collectionPackagesCarousel(collectionId: $collectionId, context: $context, pageContext: $pageContext, paginationContext: $paginationContext, collectionGroupsPageSize: $collectionGroupsPageSize, collectionItemsPerGroupPageSize: $collectionItemsPerGroupPageSize) { collectionHeader { title subtitle @skip(if: $hideCollectionHeaderSubTitle) description termsAndConditionsDialog { __typename ... on TermsAndConditions { linkText title body } } } collectionBody { __typename ...collectionTabbedCarouselMediaTilesBody } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } presentedAnalytics { __typename ...collectionClickstreamAnalytics } egRecommendationResponseId } }  fragment egdsHeading on EGDSHeading { text headingType }  fragment icon on Icon { id description size token theme title spotLight }  fragment egdsIconText on EGDSIconText { icon { __typename ...icon } text __typename }  fragment egdsPlainText on EGDSPlainText { text accessibility }  fragment egdsParagraph on EGDSParagraph { text style }  fragment egdsStylizedText on EGDSStylizedText { text theme weight size }  fragment httpURI on HttpURI { value relativePath }  fragment geoURI on GeoURI { latitude longitude uncertainty }  fragment mailToURI on MailToURI { emailAddress }  fragment telURI on TelURI { phoneNumber }  fragment uri on URI { __typename value ...httpURI ...geoURI ...mailToURI ...telURI }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment uiLinkAction on UILinkAction { accessibility resource { __typename ...uri } target analytics { __typename ...clientSideAnalytics } }  fragment egdsStandardLink on EGDSStandardLink { text disabled linkTextSize: size iconPosition linkIcon: icon { __typename ...icon } linkAction: action { __typename ...uiLinkAction } }  fragment egdsInlineLink on EGDSInlineLink { text disabled linkTextSize: size linkAction: action { __typename ...uiLinkAction } }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment UIGraphicFragment on UIGraphic { __typename ... on Icon { __typename ...icon } ... on Illustration { description id link: url } ... on Mark { __typename ...mark } }  fragment egdsGraphicText on EGDSGraphicText { text graphic { __typename ...UIGraphicFragment } trailingGraphics { __typename ...UIGraphicFragment } }  fragment egdsSpannableText on EGDSSpannableText { contents { __typename ...egdsHeading ...egdsIconText ...egdsPlainText ...egdsParagraph ...egdsStylizedText ...egdsStandardLink ...egdsInlineLink ...egdsGraphicText } inlineContent { __typename ...egdsGraphicText ...egdsPlainText ...egdsHeading ...egdsStandardLink ...egdsInlineLink ...egdsStylizedText } text }  fragment collectionResultSummary on IncentivesResultsSummary { dealsDate { __typename ...egdsSpannableText } message }  fragment collectionTileContent on IncentivesTileContent { title subTitle description }  fragment clientSideImpressionEventAnalytics on ClientSideImpressionEventAnalytics { event referrerId linkName }  fragment egdsStandardBadge on EGDSStandardBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } impressionAnalytics { __typename ...clientSideImpressionEventAnalytics } }  fragment egdsLoyaltyBadge on EGDSLoyaltyBadge { accessibility egdsElementId text theme size graphic { __typename ... on Icon { __typename ...icon } ... on Mark { __typename ...mark } } }  fragment image on Image { aspectRatio description url thumbnailClickAnalytics { __typename ...clientSideAnalytics } }  fragment clickStreamEventFragment on EGClickstreamEvent { actionLocation clickstreamTraceId eventCategory eventName eventType eventVersion }  fragment collectionClickstreamPayload on CollectionClickstreamPayload { collectionId collectionType productId destinationGeoId trackingId componentPosition componentName componentId categoryId globalResponseId responseId categoryList { categoryId categoryPosition destinationGeoId productLine } productList { productId productLine productUseDates { startDate endDate } pricing { currencyDisplayed priceDiscountPercent priceDisplayedDouble priceStrikethrough priceType } } imageList { imageId imageUrl galleryPosition } imageGallery { galleryName galleryMaxPosition galleryType } saveToTrip { componentName savedInMultipleTrips toggleState } }  fragment collectionClickstreamAnalytics on CollectionClickstreamAnalytics { event { __typename ...clickStreamEventFragment } payload { __typename ...collectionClickstreamPayload } }  fragment IncentivesMediaItemFragment on IncentivesMediaItem { media { __typename ...image } presentedAnalytics { __typename ...collectionClickstreamAnalytics } }  fragment egdsGalleryCarousel on EGDSGalleryCarousel { previousButtonText nextButtonText accessibilityHeadingText media { __typename ...IncentivesMediaItemFragment } }  fragment IncentivesMediaFragment on IncentivesMedia { badges { __typename ...egdsStandardBadge ...egdsLoyaltyBadge } gallery { __typename ...egdsGalleryCarousel } }  fragment egdsSpannableListItem on EGDSSpannableListItem { __typename text { __typename ...egdsSpannableText } }  fragment egdsSpannableList on EGDSSpannableList { __typename items { __typename ...egdsSpannableListItem } listType }  fragment propertyPriceOption on PropertyPriceOption { strikeOut { amount formatted } accessibilityLabel disclaimer { value } priceDisclaimer { content primaryUIButton { accessibility primary } } formattedDisplayPrice displayPrice { formatted } }  fragment money on Money { amount currencyInfo { code symbol } formatted }  fragment uiPrimaryButton on UIPrimaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment displayPrice on DisplayPrice { disclaimer { content title primaryUIButton { __typename ...uiPrimaryButton } } price { formatted accessibilityLabel } role }  fragment lodgingEnrichedMessageActionTrigger on ShoppingActionTrigger { actionId triggerType }  fragment badge on Badge { text theme_temp icon_temp { __typename ...icon } mark { __typename ...mark } }  fragment lodgingEnrichedMessage on LodgingEnrichedMessage { accessibilityLabel actions { __typename ...lodgingEnrichedMessageActionTrigger } icon { __typename ...icon } mark { id description } state value badge { __typename ...badge } }  fragment priceDisplayMessage on PriceDisplayMessage { lineItems { __typename ...displayPrice ...lodgingEnrichedMessage } }  fragment propertyPrice on PropertyPrice { options { __typename ...propertyPriceOption } lead { __typename ...money } roomNightMessage strikeOut { __typename ...money } displayMessages { __typename ...priceDisplayMessage } multiItemPriceToken strikeOutType total { amount } priceMessaging { __typename ...lodgingEnrichedMessage } reassuranceMessage { __typename ...lodgingEnrichedMessage } }  fragment IncentivesMediaTilePriceFragment on IncentivesMediaTilePrice { badge { __typename ...egdsStandardBadge ...egdsLoyaltyBadge } propertyPrice { __typename ...propertyPrice } }  fragment incentivesAnalytics on ClientSideAnalytics { linkName referrerId uisPrimeMessages { messageContent schemaName } }  fragment egdsButton on EGDSButton { __typename accessibility disabled icon { __typename ...icon } primary analytics { __typename ...clientSideAnalytics } }  fragment IncentivesActionLinkFragment on IncentivesActionLink { resource { value } accessibility impressionAnalytics { __typename ...incentivesAnalytics } clickAnalytics { __typename ...incentivesAnalytics } button { __typename ...egdsButton } presentedAnalytics { __typename ...collectionClickstreamAnalytics } selectedAnalytics { __typename ...collectionClickstreamAnalytics } }  fragment collectionMediaOfferTile on IncentivesMediaTile { media { __typename ...IncentivesMediaFragment } content { title subTitle description } details { __typename ...egdsSpannableList } price { __typename ...IncentivesMediaTilePriceFragment } cardLink { __typename ...IncentivesActionLinkFragment } action { __typename ...IncentivesActionLinkFragment } }  fragment collectionTabbedCarouselMediaTile on CollectionTabbedCarouselMediaTile { content { __typename ...collectionTileContent } offers { __typename ...collectionMediaOfferTile } ctaButton { __typename ...IncentivesActionLinkFragment } selectedAnalytics { __typename ...collectionClickstreamAnalytics } previousSelectedAnalytics { __typename ...collectionClickstreamAnalytics } nextSelectedAnalytics { __typename ...collectionClickstreamAnalytics } }  fragment collectionTabbedCarouselMediaTilesBody on CollectionTabbedCarouselMediaTilesBody { summary { __typename ...collectionResultSummary } tiles { __typename ...collectionTabbedCarouselMediaTile } }";
        }

        public Companion() {
        }
    }

    /* compiled from: DiscoveryPackageCollectionQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lbu/c$e;", "Lma/y0$a;", "Lbu/c$c;", "collectionPackagesCarousel", "<init>", "(Lbu/c$c;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lbu/c$c;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lbu/c$c;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bu.c$e, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final CollectionPackagesCarousel collectionPackagesCarousel;

        public Data(@NotNull CollectionPackagesCarousel collectionPackagesCarousel) {
            Intrinsics.checkNotNullParameter(collectionPackagesCarousel, "collectionPackagesCarousel");
            this.collectionPackagesCarousel = collectionPackagesCarousel;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CollectionPackagesCarousel getCollectionPackagesCarousel() {
            return this.collectionPackagesCarousel;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.collectionPackagesCarousel, ((Data) other).collectionPackagesCarousel);
        }

        public int hashCode() {
            return this.collectionPackagesCarousel.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(collectionPackagesCarousel=" + this.collectionPackagesCarousel + ")";
        }
    }

    /* compiled from: DiscoveryPackageCollectionQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lbu/c$f;", "", "", "__typename", "Lke/n;", "clientSideImpressionEventAnalytics", "<init>", "(Ljava/lang/String;Lke/n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/n;", "()Lke/n;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bu.c$f, reason: from toString */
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

    /* compiled from: DiscoveryPackageCollectionQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0012\u001a\u0004\b\u0014\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0012\u001a\u0004\b\u0011\u0010\t¨\u0006\u0015"}, m122960d2 = {"Lbu/c$g;", "", "", "linkText", "title", "body", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bu.c$g, reason: from toString */
    public static final /* data */ class OnTermsAndConditions {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String linkText;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String title;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String body;

        public OnTermsAndConditions(@NotNull String linkText, @NotNull String title, @NotNull String body) {
            Intrinsics.checkNotNullParameter(linkText, "linkText");
            Intrinsics.checkNotNullParameter(title, "title");
            Intrinsics.checkNotNullParameter(body, "body");
            this.linkText = linkText;
            this.title = title;
            this.body = body;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getBody() {
            return this.body;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getLinkText() {
            return this.linkText;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnTermsAndConditions)) {
                return false;
            }
            OnTermsAndConditions onTermsAndConditions = (OnTermsAndConditions) other;
            return Intrinsics.m123810e(this.linkText, onTermsAndConditions.linkText) && Intrinsics.m123810e(this.title, onTermsAndConditions.title) && Intrinsics.m123810e(this.body, onTermsAndConditions.body);
        }

        public int hashCode() {
            return (((this.linkText.hashCode() * 31) + this.title.hashCode()) * 31) + this.body.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnTermsAndConditions(linkText=" + this.linkText + ", title=" + this.title + ", body=" + this.body + ")";
        }
    }

    /* compiled from: DiscoveryPackageCollectionQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lbu/c$h;", "", "", "__typename", "Lho/a;", "collectionClickstreamAnalytics", "<init>", "(Ljava/lang/String;Lho/a;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lho/a;", "()Lho/a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bu.c$h, reason: from toString */
    public static final /* data */ class PresentedAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CollectionClickstreamAnalytics collectionClickstreamAnalytics;

        public PresentedAnalytics(@NotNull String __typename, @NotNull CollectionClickstreamAnalytics collectionClickstreamAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(collectionClickstreamAnalytics, "collectionClickstreamAnalytics");
            this.__typename = __typename;
            this.collectionClickstreamAnalytics = collectionClickstreamAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CollectionClickstreamAnalytics getCollectionClickstreamAnalytics() {
            return this.collectionClickstreamAnalytics;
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
            if (!(other instanceof PresentedAnalytics)) {
                return false;
            }
            PresentedAnalytics presentedAnalytics = (PresentedAnalytics) other;
            return Intrinsics.m123810e(this.__typename, presentedAnalytics.__typename) && Intrinsics.m123810e(this.collectionClickstreamAnalytics, presentedAnalytics.collectionClickstreamAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.collectionClickstreamAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "PresentedAnalytics(__typename=" + this.__typename + ", collectionClickstreamAnalytics=" + this.collectionClickstreamAnalytics + ")";
        }
    }

    /* compiled from: DiscoveryPackageCollectionQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lbu/c$i;", "", "", "__typename", "Lbu/c$g;", "onTermsAndConditions", "<init>", "(Ljava/lang/String;Lbu/c$g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lbu/c$g;", "()Lbu/c$g;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bu.c$i, reason: from toString */
    public static final /* data */ class TermsAndConditionsDialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnTermsAndConditions onTermsAndConditions;

        public TermsAndConditionsDialog(@NotNull String __typename, @NotNull OnTermsAndConditions onTermsAndConditions) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onTermsAndConditions, "onTermsAndConditions");
            this.__typename = __typename;
            this.onTermsAndConditions = onTermsAndConditions;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnTermsAndConditions getOnTermsAndConditions() {
            return this.onTermsAndConditions;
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
            if (!(other instanceof TermsAndConditionsDialog)) {
                return false;
            }
            TermsAndConditionsDialog termsAndConditionsDialog = (TermsAndConditionsDialog) other;
            return Intrinsics.m123810e(this.__typename, termsAndConditionsDialog.__typename) && Intrinsics.m123810e(this.onTermsAndConditions, termsAndConditionsDialog.onTermsAndConditions);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onTermsAndConditions.hashCode();
        }

        @NotNull
        public String toString() {
            return "TermsAndConditionsDialog(__typename=" + this.__typename + ", onTermsAndConditions=" + this.onTermsAndConditions + ")";
        }
    }

    public DiscoveryPackageCollectionQuery(@NotNull String collectionId, @NotNull ContextInput context, @NotNull AbstractC46506w0<PageContextInput> pageContext, @NotNull CollectionPaginationContextInput paginationContext, @NotNull AbstractC46506w0<Integer> collectionGroupsPageSize, @NotNull AbstractC46506w0<Integer> collectionItemsPerGroupPageSize, @NotNull AbstractC46506w0<Boolean> hideCollectionHeaderSubTitle) {
        Intrinsics.checkNotNullParameter(collectionId, "collectionId");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(pageContext, "pageContext");
        Intrinsics.checkNotNullParameter(paginationContext, "paginationContext");
        Intrinsics.checkNotNullParameter(collectionGroupsPageSize, "collectionGroupsPageSize");
        Intrinsics.checkNotNullParameter(collectionItemsPerGroupPageSize, "collectionItemsPerGroupPageSize");
        Intrinsics.checkNotNullParameter(hideCollectionHeaderSubTitle, "hideCollectionHeaderSubTitle");
        this.collectionId = collectionId;
        this.context = context;
        this.pageContext = pageContext;
        this.paginationContext = paginationContext;
        this.collectionGroupsPageSize = collectionGroupsPageSize;
        this.collectionItemsPerGroupPageSize = collectionItemsPerGroupPageSize;
        this.hideCollectionHeaderSubTitle = hideCollectionHeaderSubTitle;
    }

    @NotNull
    /* renamed from: a */
    public final AbstractC46506w0<Integer> m29998a() {
        return this.collectionGroupsPageSize;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C20679v.f71328a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final String getCollectionId() {
        return this.collectionId;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<Integer> m30000c() {
        return this.collectionItemsPerGroupPageSize;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m30016a();
    }

    @NotNull
    /* renamed from: e */
    public final AbstractC46506w0<Boolean> m30002e() {
        return this.hideCollectionHeaderSubTitle;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DiscoveryPackageCollectionQuery)) {
            return false;
        }
        DiscoveryPackageCollectionQuery discoveryPackageCollectionQuery = (DiscoveryPackageCollectionQuery) other;
        return Intrinsics.m123810e(this.collectionId, discoveryPackageCollectionQuery.collectionId) && Intrinsics.m123810e(this.context, discoveryPackageCollectionQuery.context) && Intrinsics.m123810e(this.pageContext, discoveryPackageCollectionQuery.pageContext) && Intrinsics.m123810e(this.paginationContext, discoveryPackageCollectionQuery.paginationContext) && Intrinsics.m123810e(this.collectionGroupsPageSize, discoveryPackageCollectionQuery.collectionGroupsPageSize) && Intrinsics.m123810e(this.collectionItemsPerGroupPageSize, discoveryPackageCollectionQuery.collectionItemsPerGroupPageSize) && Intrinsics.m123810e(this.hideCollectionHeaderSubTitle, discoveryPackageCollectionQuery.hideCollectionHeaderSubTitle);
    }

    @NotNull
    /* renamed from: f */
    public final AbstractC46506w0<PageContextInput> m30003f() {
        return this.pageContext;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final CollectionPaginationContextInput getPaginationContext() {
        return this.paginationContext;
    }

    public int hashCode() {
        return (((((((((((this.collectionId.hashCode() * 31) + this.context.hashCode()) * 31) + this.pageContext.hashCode()) * 31) + this.paginationContext.hashCode()) * 31) + this.collectionGroupsPageSize.hashCode()) * 31) + this.collectionItemsPerGroupPageSize.hashCode()) * 31) + this.hideCollectionHeaderSubTitle.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "9447d44089d31cdf5792d4f180c06f9f1d9ecd6a3d26b938beb68d4eb7422de2";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "DiscoveryPackageCollection";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C28014c.f103845a.m83424a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C20658a0.f71289a.m60562a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "DiscoveryPackageCollectionQuery(collectionId=" + this.collectionId + ", context=" + this.context + ", pageContext=" + this.pageContext + ", paginationContext=" + this.paginationContext + ", collectionGroupsPageSize=" + this.collectionGroupsPageSize + ", collectionItemsPerGroupPageSize=" + this.collectionItemsPerGroupPageSize + ", hideCollectionHeaderSubTitle=" + this.hideCollectionHeaderSubTitle + ")";
    }
}
