package p431mf;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.DateInput;
import md0.EnumC49377n4;
import md0.v33;
import nf.C54995b;
import nf.C55001e;
import org.jetbrains.annotations.NotNull;
import p537qf.C62287a;
import p707wk.ActivityOffer;
import qa.InterfaceC62145g;

/* compiled from: AndroidActivityDetailsActivityOffersQuery.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\u000e\b\u0086\b\u0018\u0000 32\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0005/*23,BA\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0010\b\u0002\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u0007\u0012\u0016\b\u0002\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n0\u0007¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u000f\u0010\u0012\u001a\u00020\u0005H\u0016¢\u0006\u0004\b\u0012\u0010\u0010J'\u0010\u001a\u001a\u00020\u00192\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u001a\u0010\u001bJ\u0015\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00020\u001cH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ\u000f\u0010 \u001a\u00020\u001fH\u0016¢\u0006\u0004\b \u0010!J\u0010\u0010\"\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\"\u0010\u0010J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010(\u001a\u00020\u00172\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b(\u0010)R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b,\u0010.\u001a\u0004\b*\u0010\u0010R\u001f\u0010\t\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00078\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b/\u00101R%\u0010\f\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n0\u00078\u0006¢\u0006\f\n\u0004\b2\u00100\u001a\u0004\b2\u00101¨\u00064"}, m122960d2 = {"Lmf/a;", "Lma/y0;", "Lmf/a$c;", "Lmd0/u40;", "context", "", "activityId", "Lma/w0;", "Lmd0/fc0;", "selectedDate", "", "Lmd0/n4;", "viewOptions", "<init>", "(Lmd0/u40;Ljava/lang/String;Lma/w0;Lma/w0;)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "b", "()Lmd0/u40;", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lma/w0;", "()Lma/w0;", "d", "e", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: mf.a, reason: from toString */
/* loaded from: classes13.dex */
public final /* data */ class AndroidActivityDetailsActivityOffersQuery implements InterfaceC46510y0<Data> {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String activityId;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<DateInput> selectedDate;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final AbstractC46506w0<List<EnumC49377n4>> viewOptions;

    /* compiled from: AndroidActivityDetailsActivityOffersQuery.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R&\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u0012\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lmf/a$a;", "", "", "Lmf/a$d;", "offers", "Lmf/a$e;", "uisPayload", "<init>", "(Ljava/util/List;Lmf/a$e;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "getOffers$annotations", "()V", "b", "Lmf/a$e;", "()Lmf/a$e;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mf.a$a, reason: from toString */
    public static final /* data */ class ActivityInfo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Offer> offers;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UisPayload uisPayload;

        public ActivityInfo(@NotNull List<Offer> offers, @NotNull UisPayload uisPayload) {
            Intrinsics.checkNotNullParameter(offers, "offers");
            Intrinsics.checkNotNullParameter(uisPayload, "uisPayload");
            this.offers = offers;
            this.uisPayload = uisPayload;
        }

        @NotNull
        /* renamed from: a */
        public final List<Offer> m163999a() {
            return this.offers;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final UisPayload getUisPayload() {
            return this.uisPayload;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ActivityInfo)) {
                return false;
            }
            ActivityInfo activityInfo = (ActivityInfo) other;
            return Intrinsics.m123810e(this.offers, activityInfo.offers) && Intrinsics.m123810e(this.uisPayload, activityInfo.uisPayload);
        }

        public int hashCode() {
            return (this.offers.hashCode() * 31) + this.uisPayload.hashCode();
        }

        @NotNull
        public String toString() {
            return "ActivityInfo(offers=" + this.offers + ", uisPayload=" + this.uisPayload + ")";
        }
    }

    /* compiled from: AndroidActivityDetailsActivityOffersQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lmf/a$b;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mf.a$b, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m164001a() {
            return "query androidActivityDetailsActivityOffers($context: ContextInput!, $activityId: String!, $selectedDate: DateInput, $viewOptions: [ActivitySearchOptions!]) { activityInfo(context: $context, activityId: $activityId, viewOptions: $viewOptions) { offers(selectedDate: $selectedDate) { __typename ...activityOffer } uisPayload { detailsPayload } } }  fragment icon on Icon { id description size token theme title spotLight }  fragment activityIcon on ActivityIcon { label subtext icon { __typename ...icon } }  fragment httpURI on HttpURI { value relativePath }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment activityBadge on ActivityBadge { text type icon { id description } mark { __typename ...mark } }  fragment money on Money { amount currencyInfo { code symbol } formatted }  fragment activityPrice on ActivityPrice { lead { __typename ...money } strikeOut { __typename ...money } }  fragment activityOfferTicketType on ActivityOfferTicketType { minSelectableCount maxSelectableCount defaultSelectedCount step label promoId restrictionText ticketKey ticketSingular ticketPlural prices { selectedCount perTravelerPrice { __typename ...activityPrice } totalPrice { __typename ...activityPrice } } }  fragment activityOffer on ActivityOffer { id promoId name description activityOfferMessages { nonRefundable { title subTitle } vbpMessage offerLikelyToSellOut: likelyToSellOut { formatted } } features { __typename ...activityIcon } hotelPickupAvailable maxTicketSelectionAllowed availableTime { formatted(format: \"yyyy-MM-dd HH:mm:ss\") } badges { secondary { __typename ...activityBadge } } priceType count ticketTypes { __typename ...activityOfferTicketType } }";
        }

        public Companion() {
        }
    }

    /* compiled from: AndroidActivityDetailsActivityOffersQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lmf/a$c;", "Lma/y0$a;", "Lmf/a$a;", "activityInfo", "<init>", "(Lmf/a$a;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lmf/a$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lmf/a$a;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mf.a$c, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final ActivityInfo activityInfo;

        public Data(@NotNull ActivityInfo activityInfo) {
            Intrinsics.checkNotNullParameter(activityInfo, "activityInfo");
            this.activityInfo = activityInfo;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ActivityInfo getActivityInfo() {
            return this.activityInfo;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.activityInfo, ((Data) other).activityInfo);
        }

        public int hashCode() {
            return this.activityInfo.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(activityInfo=" + this.activityInfo + ")";
        }
    }

    /* compiled from: AndroidActivityDetailsActivityOffersQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lmf/a$d;", "", "", "__typename", "Lwk/f5;", "activityOffer", "<init>", "(Ljava/lang/String;Lwk/f5;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lwk/f5;", "()Lwk/f5;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mf.a$d, reason: from toString */
    public static final /* data */ class Offer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ActivityOffer activityOffer;

        public Offer(@NotNull String __typename, @NotNull ActivityOffer activityOffer) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(activityOffer, "activityOffer");
            this.__typename = __typename;
            this.activityOffer = activityOffer;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ActivityOffer getActivityOffer() {
            return this.activityOffer;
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
            if (!(other instanceof Offer)) {
                return false;
            }
            Offer offer = (Offer) other;
            return Intrinsics.m123810e(this.__typename, offer.__typename) && Intrinsics.m123810e(this.activityOffer, offer.activityOffer);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.activityOffer.hashCode();
        }

        @NotNull
        public String toString() {
            return "Offer(__typename=" + this.__typename + ", activityOffer=" + this.activityOffer + ")";
        }
    }

    /* compiled from: AndroidActivityDetailsActivityOffersQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lmf/a$e;", "", "", "detailsPayload", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: mf.a$e, reason: from toString */
    public static final /* data */ class UisPayload {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String detailsPayload;

        public UisPayload(@NotNull String detailsPayload) {
            Intrinsics.checkNotNullParameter(detailsPayload, "detailsPayload");
            this.detailsPayload = detailsPayload;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getDetailsPayload() {
            return this.detailsPayload;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof UisPayload) && Intrinsics.m123810e(this.detailsPayload, ((UisPayload) other).detailsPayload);
        }

        public int hashCode() {
            return this.detailsPayload.hashCode();
        }

        @NotNull
        public String toString() {
            return "UisPayload(detailsPayload=" + this.detailsPayload + ")";
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public AndroidActivityDetailsActivityOffersQuery(@NotNull ContextInput context, @NotNull String activityId, @NotNull AbstractC46506w0<DateInput> selectedDate, @NotNull AbstractC46506w0<? extends List<? extends EnumC49377n4>> viewOptions) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(activityId, "activityId");
        Intrinsics.checkNotNullParameter(selectedDate, "selectedDate");
        Intrinsics.checkNotNullParameter(viewOptions, "viewOptions");
        this.context = context;
        this.activityId = activityId;
        this.selectedDate = selectedDate;
        this.viewOptions = viewOptions;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getActivityId() {
        return this.activityId;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C54995b.f217565a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: c */
    public final AbstractC46506w0<DateInput> m163997c() {
        return this.selectedDate;
    }

    @NotNull
    /* renamed from: d */
    public final AbstractC46506w0<List<EnumC49377n4>> m163998d() {
        return this.viewOptions;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m164001a();
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AndroidActivityDetailsActivityOffersQuery)) {
            return false;
        }
        AndroidActivityDetailsActivityOffersQuery androidActivityDetailsActivityOffersQuery = (AndroidActivityDetailsActivityOffersQuery) other;
        return Intrinsics.m123810e(this.context, androidActivityDetailsActivityOffersQuery.context) && Intrinsics.m123810e(this.activityId, androidActivityDetailsActivityOffersQuery.activityId) && Intrinsics.m123810e(this.selectedDate, androidActivityDetailsActivityOffersQuery.selectedDate) && Intrinsics.m123810e(this.viewOptions, androidActivityDetailsActivityOffersQuery.viewOptions);
    }

    public int hashCode() {
        return (((((this.context.hashCode() * 31) + this.activityId.hashCode()) * 31) + this.selectedDate.hashCode()) * 31) + this.viewOptions.hashCode();
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "70a0264461fbbaedf7e296dfb07acaca18d8d492be6014604b0d8ef83f4fb772";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "androidActivityDetailsActivityOffers";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C62287a.f248112a.m194066a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C55001e.f217577a.m171179a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "AndroidActivityDetailsActivityOffersQuery(context=" + this.context + ", activityId=" + this.activityId + ", selectedDate=" + this.selectedDate + ", viewOptions=" + this.viewOptions + ")";
    }
}
