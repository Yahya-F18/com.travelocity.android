package p378kc;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: AffiliatesInitiateAddOrRemoveItemByCollectionsResponse.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001e\b\u0087\b\u0018\u00002\u00020\u0001:\b#&)!%'+.Ba\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\u000e\u001a\u00020\r\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0002\u0012\u0006\u0010\u0012\u001a\u00020\u0011\u0012\u0006\u0010\u0014\u001a\u00020\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\"\u001a\u0004\b&\u0010$R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b'\u0010(\u001a\u0004\b)\u0010*R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b!\u0010-R \u0010\f\u001a\u00020\u000b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b.\u0010/\u0012\u0004\b1\u00102\u001a\u0004\b%\u00100R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b'\u00105R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00028\u0006¢\u0006\f\n\u0004\b6\u0010\"\u001a\u0004\b+\u0010$R\u0017\u0010\u0012\u001a\u00020\u00118\u0006¢\u0006\f\n\u0004\b7\u00108\u001a\u0004\b.\u00109R\u0017\u0010\u0014\u001a\u00020\u00138\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b3\u0010\u0018¨\u0006<"}, m122960d2 = {"Lkc/vg;", "Lma/m0;", "", "Lkc/vg$a;", "additionalOptions", "Lkc/vg$b;", "collectionCards", "Lkc/vg$c;", "createCollectionButton", "Lkc/vg$d;", "createCollectionForm", "Lkc/vg$e;", "currentPicksCard", "Lkc/vg$f;", "dismissButton", "Lkc/vg$g;", "impressionAnalytics", "Lkc/vg$h;", "saveButton", "", "title", "<init>", "(Ljava/util/List;Ljava/util/List;Lkc/vg$c;Lkc/vg$d;Lkc/vg$e;Lkc/vg$f;Ljava/util/List;Lkc/vg$h;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", "b", PhoneLaunchActivity.TAG, "Lkc/vg$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lkc/vg$c;", "g", "Lkc/vg$d;", "()Lkc/vg$d;", "h", "Lkc/vg$e;", "()Lkc/vg$e;", "getCurrentPicksCard$annotations", "()V", "i", "Lkc/vg$f;", "()Lkc/vg$f;", "j", "k", "Lkc/vg$h;", "()Lkc/vg$h;", "l", "Ljava/lang/String;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.vg, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class AffiliatesInitiateAddOrRemoveItemByCollectionsResponse implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<AdditionalOption> additionalOptions;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<CollectionCard> collectionCards;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final CreateCollectionButton createCollectionButton;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final CreateCollectionForm createCollectionForm;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final CurrentPicksCard currentPicksCard;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final DismissButton dismissButton;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ImpressionAnalytic> impressionAnalytics;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final SaveButton saveButton;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final String title;

    /* compiled from: AffiliatesInitiateAddOrRemoveItemByCollectionsResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/vg$a;", "", "", "__typename", "Lkc/xi;", "affiliatesMessagingCard", "<init>", "(Ljava/lang/String;Lkc/xi;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/xi;", "()Lkc/xi;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.vg$a, reason: from toString */
    public static final /* data */ class AdditionalOption {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesMessagingCard affiliatesMessagingCard;

        public AdditionalOption(@NotNull String __typename, @NotNull AffiliatesMessagingCard affiliatesMessagingCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesMessagingCard, "affiliatesMessagingCard");
            this.__typename = __typename;
            this.affiliatesMessagingCard = affiliatesMessagingCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesMessagingCard getAffiliatesMessagingCard() {
            return this.affiliatesMessagingCard;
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
            if (!(other instanceof AdditionalOption)) {
                return false;
            }
            AdditionalOption additionalOption = (AdditionalOption) other;
            return Intrinsics.m123810e(this.__typename, additionalOption.__typename) && Intrinsics.m123810e(this.affiliatesMessagingCard, additionalOption.affiliatesMessagingCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesMessagingCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "AdditionalOption(__typename=" + this.__typename + ", affiliatesMessagingCard=" + this.affiliatesMessagingCard + ")";
        }
    }

    /* compiled from: AffiliatesInitiateAddOrRemoveItemByCollectionsResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/vg$b;", "", "", "__typename", "Lkc/dt;", "affiliatesToggleCard", "<init>", "(Ljava/lang/String;Lkc/dt;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/dt;", "()Lkc/dt;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.vg$b, reason: from toString */
    public static final /* data */ class CollectionCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesToggleCard affiliatesToggleCard;

        public CollectionCard(@NotNull String __typename, @NotNull AffiliatesToggleCard affiliatesToggleCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesToggleCard, "affiliatesToggleCard");
            this.__typename = __typename;
            this.affiliatesToggleCard = affiliatesToggleCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesToggleCard getAffiliatesToggleCard() {
            return this.affiliatesToggleCard;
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
            if (!(other instanceof CollectionCard)) {
                return false;
            }
            CollectionCard collectionCard = (CollectionCard) other;
            return Intrinsics.m123810e(this.__typename, collectionCard.__typename) && Intrinsics.m123810e(this.affiliatesToggleCard, collectionCard.affiliatesToggleCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesToggleCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "CollectionCard(__typename=" + this.__typename + ", affiliatesToggleCard=" + this.affiliatesToggleCard + ")";
        }
    }

    /* compiled from: AffiliatesInitiateAddOrRemoveItemByCollectionsResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/vg$c;", "", "", "__typename", "Lkc/f;", "affiliateButton", "<init>", "(Ljava/lang/String;Lkc/f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/f;", "()Lkc/f;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.vg$c, reason: from toString */
    public static final /* data */ class CreateCollectionButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliateButton affiliateButton;

        public CreateCollectionButton(@NotNull String __typename, @NotNull AffiliateButton affiliateButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliateButton, "affiliateButton");
            this.__typename = __typename;
            this.affiliateButton = affiliateButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliateButton getAffiliateButton() {
            return this.affiliateButton;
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
            if (!(other instanceof CreateCollectionButton)) {
                return false;
            }
            CreateCollectionButton createCollectionButton = (CreateCollectionButton) other;
            return Intrinsics.m123810e(this.__typename, createCollectionButton.__typename) && Intrinsics.m123810e(this.affiliateButton, createCollectionButton.affiliateButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliateButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "CreateCollectionButton(__typename=" + this.__typename + ", affiliateButton=" + this.affiliateButton + ")";
        }
    }

    /* compiled from: AffiliatesInitiateAddOrRemoveItemByCollectionsResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/vg$d;", "", "", "__typename", "Lkc/ox;", "createCollectionForm", "<init>", "(Ljava/lang/String;Lkc/ox;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/ox;", "()Lkc/ox;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.vg$d, reason: from toString */
    public static final /* data */ class CreateCollectionForm {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final p378kc.CreateCollectionForm createCollectionForm;

        public CreateCollectionForm(@NotNull String __typename, @NotNull p378kc.CreateCollectionForm createCollectionForm) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(createCollectionForm, "createCollectionForm");
            this.__typename = __typename;
            this.createCollectionForm = createCollectionForm;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final p378kc.CreateCollectionForm getCreateCollectionForm() {
            return this.createCollectionForm;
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
            if (!(other instanceof CreateCollectionForm)) {
                return false;
            }
            CreateCollectionForm createCollectionForm = (CreateCollectionForm) other;
            return Intrinsics.m123810e(this.__typename, createCollectionForm.__typename) && Intrinsics.m123810e(this.createCollectionForm, createCollectionForm.createCollectionForm);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.createCollectionForm.hashCode();
        }

        @NotNull
        public String toString() {
            return "CreateCollectionForm(__typename=" + this.__typename + ", createCollectionForm=" + this.createCollectionForm + ")";
        }
    }

    /* compiled from: AffiliatesInitiateAddOrRemoveItemByCollectionsResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/vg$e;", "", "", "__typename", "Lkc/dt;", "affiliatesToggleCard", "<init>", "(Ljava/lang/String;Lkc/dt;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/dt;", "()Lkc/dt;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.vg$e, reason: from toString */
    public static final /* data */ class CurrentPicksCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesToggleCard affiliatesToggleCard;

        public CurrentPicksCard(@NotNull String __typename, @NotNull AffiliatesToggleCard affiliatesToggleCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesToggleCard, "affiliatesToggleCard");
            this.__typename = __typename;
            this.affiliatesToggleCard = affiliatesToggleCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesToggleCard getAffiliatesToggleCard() {
            return this.affiliatesToggleCard;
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
            if (!(other instanceof CurrentPicksCard)) {
                return false;
            }
            CurrentPicksCard currentPicksCard = (CurrentPicksCard) other;
            return Intrinsics.m123810e(this.__typename, currentPicksCard.__typename) && Intrinsics.m123810e(this.affiliatesToggleCard, currentPicksCard.affiliatesToggleCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesToggleCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "CurrentPicksCard(__typename=" + this.__typename + ", affiliatesToggleCard=" + this.affiliatesToggleCard + ")";
        }
    }

    /* compiled from: AffiliatesInitiateAddOrRemoveItemByCollectionsResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/vg$f;", "", "", "__typename", "Lkc/f;", "affiliateButton", "<init>", "(Ljava/lang/String;Lkc/f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/f;", "()Lkc/f;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.vg$f, reason: from toString */
    public static final /* data */ class DismissButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliateButton affiliateButton;

        public DismissButton(@NotNull String __typename, @NotNull AffiliateButton affiliateButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliateButton, "affiliateButton");
            this.__typename = __typename;
            this.affiliateButton = affiliateButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliateButton getAffiliateButton() {
            return this.affiliateButton;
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
            if (!(other instanceof DismissButton)) {
                return false;
            }
            DismissButton dismissButton = (DismissButton) other;
            return Intrinsics.m123810e(this.__typename, dismissButton.__typename) && Intrinsics.m123810e(this.affiliateButton, dismissButton.affiliateButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliateButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "DismissButton(__typename=" + this.__typename + ", affiliateButton=" + this.affiliateButton + ")";
        }
    }

    /* compiled from: AffiliatesInitiateAddOrRemoveItemByCollectionsResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/vg$g;", "", "", "__typename", "Lkc/ke;", "affiliatesImpressionAnalyticEvent", "<init>", "(Ljava/lang/String;Lkc/ke;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/ke;", "()Lkc/ke;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.vg$g, reason: from toString */
    public static final /* data */ class ImpressionAnalytic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent;

        public ImpressionAnalytic(@NotNull String __typename, @NotNull AffiliatesImpressionAnalyticEvent affiliatesImpressionAnalyticEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliatesImpressionAnalyticEvent, "affiliatesImpressionAnalyticEvent");
            this.__typename = __typename;
            this.affiliatesImpressionAnalyticEvent = affiliatesImpressionAnalyticEvent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliatesImpressionAnalyticEvent getAffiliatesImpressionAnalyticEvent() {
            return this.affiliatesImpressionAnalyticEvent;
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
            if (!(other instanceof ImpressionAnalytic)) {
                return false;
            }
            ImpressionAnalytic impressionAnalytic = (ImpressionAnalytic) other;
            return Intrinsics.m123810e(this.__typename, impressionAnalytic.__typename) && Intrinsics.m123810e(this.affiliatesImpressionAnalyticEvent, impressionAnalytic.affiliatesImpressionAnalyticEvent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliatesImpressionAnalyticEvent.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImpressionAnalytic(__typename=" + this.__typename + ", affiliatesImpressionAnalyticEvent=" + this.affiliatesImpressionAnalyticEvent + ")";
        }
    }

    /* compiled from: AffiliatesInitiateAddOrRemoveItemByCollectionsResponse.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lkc/vg$h;", "", "", "__typename", "Lkc/f;", "affiliateButton", "<init>", "(Ljava/lang/String;Lkc/f;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lkc/f;", "()Lkc/f;", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kc.vg$h, reason: from toString */
    public static final /* data */ class SaveButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final AffiliateButton affiliateButton;

        public SaveButton(@NotNull String __typename, @NotNull AffiliateButton affiliateButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(affiliateButton, "affiliateButton");
            this.__typename = __typename;
            this.affiliateButton = affiliateButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final AffiliateButton getAffiliateButton() {
            return this.affiliateButton;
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
            if (!(other instanceof SaveButton)) {
                return false;
            }
            SaveButton saveButton = (SaveButton) other;
            return Intrinsics.m123810e(this.__typename, saveButton.__typename) && Intrinsics.m123810e(this.affiliateButton, saveButton.affiliateButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.affiliateButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "SaveButton(__typename=" + this.__typename + ", affiliateButton=" + this.affiliateButton + ")";
        }
    }

    public AffiliatesInitiateAddOrRemoveItemByCollectionsResponse(@NotNull List<AdditionalOption> additionalOptions, @NotNull List<CollectionCard> collectionCards, @NotNull CreateCollectionButton createCollectionButton, @NotNull CreateCollectionForm createCollectionForm, @NotNull CurrentPicksCard currentPicksCard, @NotNull DismissButton dismissButton, @NotNull List<ImpressionAnalytic> impressionAnalytics, @NotNull SaveButton saveButton, @NotNull String title) {
        Intrinsics.checkNotNullParameter(additionalOptions, "additionalOptions");
        Intrinsics.checkNotNullParameter(collectionCards, "collectionCards");
        Intrinsics.checkNotNullParameter(createCollectionButton, "createCollectionButton");
        Intrinsics.checkNotNullParameter(createCollectionForm, "createCollectionForm");
        Intrinsics.checkNotNullParameter(currentPicksCard, "currentPicksCard");
        Intrinsics.checkNotNullParameter(dismissButton, "dismissButton");
        Intrinsics.checkNotNullParameter(impressionAnalytics, "impressionAnalytics");
        Intrinsics.checkNotNullParameter(saveButton, "saveButton");
        Intrinsics.checkNotNullParameter(title, "title");
        this.additionalOptions = additionalOptions;
        this.collectionCards = collectionCards;
        this.createCollectionButton = createCollectionButton;
        this.createCollectionForm = createCollectionForm;
        this.currentPicksCard = currentPicksCard;
        this.dismissButton = dismissButton;
        this.impressionAnalytics = impressionAnalytics;
        this.saveButton = saveButton;
        this.title = title;
    }

    @NotNull
    /* renamed from: a */
    public final List<AdditionalOption> m119637a() {
        return this.additionalOptions;
    }

    @NotNull
    /* renamed from: b */
    public final List<CollectionCard> m119638b() {
        return this.collectionCards;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final CreateCollectionButton getCreateCollectionButton() {
        return this.createCollectionButton;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final CreateCollectionForm getCreateCollectionForm() {
        return this.createCollectionForm;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final CurrentPicksCard getCurrentPicksCard() {
        return this.currentPicksCard;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AffiliatesInitiateAddOrRemoveItemByCollectionsResponse)) {
            return false;
        }
        AffiliatesInitiateAddOrRemoveItemByCollectionsResponse affiliatesInitiateAddOrRemoveItemByCollectionsResponse = (AffiliatesInitiateAddOrRemoveItemByCollectionsResponse) other;
        return Intrinsics.m123810e(this.additionalOptions, affiliatesInitiateAddOrRemoveItemByCollectionsResponse.additionalOptions) && Intrinsics.m123810e(this.collectionCards, affiliatesInitiateAddOrRemoveItemByCollectionsResponse.collectionCards) && Intrinsics.m123810e(this.createCollectionButton, affiliatesInitiateAddOrRemoveItemByCollectionsResponse.createCollectionButton) && Intrinsics.m123810e(this.createCollectionForm, affiliatesInitiateAddOrRemoveItemByCollectionsResponse.createCollectionForm) && Intrinsics.m123810e(this.currentPicksCard, affiliatesInitiateAddOrRemoveItemByCollectionsResponse.currentPicksCard) && Intrinsics.m123810e(this.dismissButton, affiliatesInitiateAddOrRemoveItemByCollectionsResponse.dismissButton) && Intrinsics.m123810e(this.impressionAnalytics, affiliatesInitiateAddOrRemoveItemByCollectionsResponse.impressionAnalytics) && Intrinsics.m123810e(this.saveButton, affiliatesInitiateAddOrRemoveItemByCollectionsResponse.saveButton) && Intrinsics.m123810e(this.title, affiliatesInitiateAddOrRemoveItemByCollectionsResponse.title);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final DismissButton getDismissButton() {
        return this.dismissButton;
    }

    @NotNull
    /* renamed from: g */
    public final List<ImpressionAnalytic> m119643g() {
        return this.impressionAnalytics;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final SaveButton getSaveButton() {
        return this.saveButton;
    }

    public int hashCode() {
        return (((((((((((((((this.additionalOptions.hashCode() * 31) + this.collectionCards.hashCode()) * 31) + this.createCollectionButton.hashCode()) * 31) + this.createCollectionForm.hashCode()) * 31) + this.currentPicksCard.hashCode()) * 31) + this.dismissButton.hashCode()) * 31) + this.impressionAnalytics.hashCode()) * 31) + this.saveButton.hashCode()) * 31) + this.title.hashCode();
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public String toString() {
        return "AffiliatesInitiateAddOrRemoveItemByCollectionsResponse(additionalOptions=" + this.additionalOptions + ", collectionCards=" + this.collectionCards + ", createCollectionButton=" + this.createCollectionButton + ", createCollectionForm=" + this.createCollectionForm + ", currentPicksCard=" + this.currentPicksCard + ", dismissButton=" + this.dismissButton + ", impressionAnalytics=" + this.impressionAnalytics + ", saveButton=" + this.saveButton + ", title=" + this.title + ")";
    }
}
