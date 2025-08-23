package p556qy;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46499t;
import ma.InterfaceC46460a;
import ma.InterfaceC46510y0;
import md0.ContextInput;
import md0.ProductIdentifierInput;
import md0.uh1;
import md0.v33;
import md0.wh1;
import org.jetbrains.annotations.NotNull;
import p587rx.PriceDisplayMessage;
import p588ry.C66789l0;
import p588ry.C66831u0;
import p825zx.ShoppingProductJoinListContainer;
import qa.InterfaceC62145g;
import sy.CheaperDatesContentFragment;
import uy.C76794f;

/* compiled from: LodgingCheaperDatesQuery.kt */
@Metadata(m122959d1 = {"\u0000`\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u0000\n\u0002\b\u001b\b\u0087\b\u0018\u0000 :2\b\u0012\u0004\u0012\u00020\u00020\u0001:\u000f0-2;+:87<=>?@A5B?\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\u0006\u0010\u000b\u001a\u00020\t\u0012\u0006\u0010\f\u001a\u00020\t\u0012\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u000f\u0010\u0011\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0011\u0010\u0012J\u000f\u0010\u0013\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0013\u0010\u0012J\u000f\u0010\u0014\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0014\u0010\u0012J'\u0010\u001c\u001a\u00020\u001b2\u0006\u0010\u0016\u001a\u00020\u00152\u0006\u0010\u0018\u001a\u00020\u00172\u0006\u0010\u001a\u001a\u00020\u0019H\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0015\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00020\u001eH\u0016¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u0010\u0010$\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b$\u0010\u0012J\u0010\u0010%\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b%\u0010&J\u001a\u0010)\u001a\u00020\u00192\b\u0010(\u001a\u0004\u0018\u00010'HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0017\u0010\u0004\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b-\u0010/\u001a\u0004\b0\u00101R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b+\u00104R\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b2\u0010\u0012R\u0017\u0010\u000b\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b7\u00106\u001a\u0004\b5\u0010\u0012R\u0017\u0010\f\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b8\u00106\u001a\u0004\b7\u0010\u0012R\u0017\u0010\u000e\u001a\u00020\r8\u0006¢\u0006\f\n\u0004\b0\u00109\u001a\u0004\b8\u0010&¨\u0006B"}, m122960d2 = {"Lqy/f;", "Lma/y0;", "Lqy/f$g;", "Lmd0/u40;", "context", "Lmd0/jx2;", "productIdentifier", "", "cheapestLeadPrice", "", "maxSegmentLabel", "minSegmentLabel", "pinLabel", "", "pinPosition", "<init>", "(Lmd0/u40;Lmd0/jx2;DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;I)V", "id", "()Ljava/lang/String;", GraphQLAction.JSON_PROPERTY_DOCUMENT, "name", "Lqa/g;", "writer", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", "serializeVariables", "(Lqa/g;Lma/c0;Z)V", "Lma/a;", "adapter", "()Lma/a;", "Lma/t;", "rootField", "()Lma/t;", "toString", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/u40;", "b", "()Lmd0/u40;", "Lmd0/jx2;", "g", "()Lmd0/jx2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "D", "()D", "d", "Ljava/lang/String;", "e", PhoneLaunchActivity.TAG, "I", "h", "k", "j", "i", "n", "m", "l", "o", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: qy.f, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class LodgingCheaperDatesQuery implements InterfaceC46510y0<Data> {

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: i */
    public static final int f252708i = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final ContextInput context;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final ProductIdentifierInput productIdentifier;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final double cheapestLeadPrice;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String maxSegmentLabel;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String minSegmentLabel;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String pinLabel;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final int pinPosition;

    /* compiled from: LodgingCheaperDatesQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lqy/f$a;", "", "", "Lqy/f$h;", "displayMessages", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qy.f$a, reason: from toString */
    public static final /* data */ class CheaperDateSummary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List<DisplayMessage> displayMessages;

        public CheaperDateSummary(List<DisplayMessage> list) {
            this.displayMessages = list;
        }

        /* renamed from: a */
        public final List<DisplayMessage> m197183a() {
            return this.displayMessages;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CheaperDateSummary) && Intrinsics.m123810e(this.displayMessages, ((CheaperDateSummary) other).displayMessages);
        }

        public int hashCode() {
            List<DisplayMessage> list = this.displayMessages;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        @NotNull
        public String toString() {
            return "CheaperDateSummary(displayMessages=" + this.displayMessages + ")";
        }
    }

    /* compiled from: LodgingCheaperDatesQuery.kt */
    @Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0014\b\u0087\b\u0018\u00002\u00020\u0001Ba\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u0006\u0010\f\u001a\u00020\u0002\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0006\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00192\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u001e\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b\u001c\u0010!R\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\u001f\u0010$R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b%\u0010\u001d\u001a\u0004\b\"\u0010\u0014R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b%\u0010(R\u0017\u0010\f\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010\u001d\u001a\u0004\b&\u0010\u0014R\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b*\u0010#\u001a\u0004\b)\u0010$R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b\u001e\u0010+\u001a\u0004\b*\u0010,¨\u0006-"}, m122960d2 = {"Lqy/f$b;", "", "", "title", "Lqy/f$c;", "cheaperDatesCarouselContainer", "", "Lqy/f$f;", "contents", "infoIconAnalytics", "Lqy/f$j;", "infoTrigger", "presentedAnalytics", "Lqy/f$n;", "shoppingInvokeFunctionParams", "Lqy/f$o;", "shoppingJoinListContainer", "<init>", "(Ljava/lang/String;Lqy/f$c;Ljava/util/List;Ljava/lang/String;Lqy/f$j;Ljava/lang/String;Ljava/util/List;Lqy/f$o;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "h", "b", "Lqy/f$c;", "()Lqy/f$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "d", "e", "Lqy/f$j;", "()Lqy/f$j;", PhoneLaunchActivity.TAG, "g", "Lqy/f$o;", "()Lqy/f$o;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qy.f$b, reason: from toString */
    public static final /* data */ class CheaperDates {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String title;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final CheaperDatesCarouselContainer cheaperDatesCarouselContainer;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final List<Content> contents;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String infoIconAnalytics;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final InfoTrigger infoTrigger;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        @NotNull
        public final String presentedAnalytics;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        public final List<ShoppingInvokeFunctionParam> shoppingInvokeFunctionParams;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final ShoppingJoinListContainer shoppingJoinListContainer;

        public CheaperDates(String str, CheaperDatesCarouselContainer cheaperDatesCarouselContainer, List<Content> list, String str2, InfoTrigger infoTrigger, @NotNull String presentedAnalytics, List<ShoppingInvokeFunctionParam> list2, ShoppingJoinListContainer shoppingJoinListContainer) {
            Intrinsics.checkNotNullParameter(presentedAnalytics, "presentedAnalytics");
            this.title = str;
            this.cheaperDatesCarouselContainer = cheaperDatesCarouselContainer;
            this.contents = list;
            this.infoIconAnalytics = str2;
            this.infoTrigger = infoTrigger;
            this.presentedAnalytics = presentedAnalytics;
            this.shoppingInvokeFunctionParams = list2;
            this.shoppingJoinListContainer = shoppingJoinListContainer;
        }

        /* renamed from: a, reason: from getter */
        public final CheaperDatesCarouselContainer getCheaperDatesCarouselContainer() {
            return this.cheaperDatesCarouselContainer;
        }

        /* renamed from: b */
        public final List<Content> m197185b() {
            return this.contents;
        }

        /* renamed from: c, reason: from getter */
        public final String getInfoIconAnalytics() {
            return this.infoIconAnalytics;
        }

        /* renamed from: d, reason: from getter */
        public final InfoTrigger getInfoTrigger() {
            return this.infoTrigger;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String getPresentedAnalytics() {
            return this.presentedAnalytics;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CheaperDates)) {
                return false;
            }
            CheaperDates cheaperDates = (CheaperDates) other;
            return Intrinsics.m123810e(this.title, cheaperDates.title) && Intrinsics.m123810e(this.cheaperDatesCarouselContainer, cheaperDates.cheaperDatesCarouselContainer) && Intrinsics.m123810e(this.contents, cheaperDates.contents) && Intrinsics.m123810e(this.infoIconAnalytics, cheaperDates.infoIconAnalytics) && Intrinsics.m123810e(this.infoTrigger, cheaperDates.infoTrigger) && Intrinsics.m123810e(this.presentedAnalytics, cheaperDates.presentedAnalytics) && Intrinsics.m123810e(this.shoppingInvokeFunctionParams, cheaperDates.shoppingInvokeFunctionParams) && Intrinsics.m123810e(this.shoppingJoinListContainer, cheaperDates.shoppingJoinListContainer);
        }

        /* renamed from: f */
        public final List<ShoppingInvokeFunctionParam> m197189f() {
            return this.shoppingInvokeFunctionParams;
        }

        /* renamed from: g, reason: from getter */
        public final ShoppingJoinListContainer getShoppingJoinListContainer() {
            return this.shoppingJoinListContainer;
        }

        /* renamed from: h, reason: from getter */
        public final String getTitle() {
            return this.title;
        }

        public int hashCode() {
            String str = this.title;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            CheaperDatesCarouselContainer cheaperDatesCarouselContainer = this.cheaperDatesCarouselContainer;
            int iHashCode2 = (iHashCode + (cheaperDatesCarouselContainer == null ? 0 : cheaperDatesCarouselContainer.hashCode())) * 31;
            List<Content> list = this.contents;
            int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
            String str2 = this.infoIconAnalytics;
            int iHashCode4 = (iHashCode3 + (str2 == null ? 0 : str2.hashCode())) * 31;
            InfoTrigger infoTrigger = this.infoTrigger;
            int iHashCode5 = (((iHashCode4 + (infoTrigger == null ? 0 : infoTrigger.hashCode())) * 31) + this.presentedAnalytics.hashCode()) * 31;
            List<ShoppingInvokeFunctionParam> list2 = this.shoppingInvokeFunctionParams;
            int iHashCode6 = (iHashCode5 + (list2 == null ? 0 : list2.hashCode())) * 31;
            ShoppingJoinListContainer shoppingJoinListContainer = this.shoppingJoinListContainer;
            return iHashCode6 + (shoppingJoinListContainer != null ? shoppingJoinListContainer.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "CheaperDates(title=" + this.title + ", cheaperDatesCarouselContainer=" + this.cheaperDatesCarouselContainer + ", contents=" + this.contents + ", infoIconAnalytics=" + this.infoIconAnalytics + ", infoTrigger=" + this.infoTrigger + ", presentedAnalytics=" + this.presentedAnalytics + ", shoppingInvokeFunctionParams=" + this.shoppingInvokeFunctionParams + ", shoppingJoinListContainer=" + this.shoppingJoinListContainer + ")";
        }
    }

    /* compiled from: LodgingCheaperDatesQuery.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lqy/f$c;", "", "", "Lqy/f$k;", "items", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qy.f$c, reason: from toString */
    public static final /* data */ class CheaperDatesCarouselContainer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List<Item> items;

        public CheaperDatesCarouselContainer(List<Item> list) {
            this.items = list;
        }

        /* renamed from: a */
        public final List<Item> m197192a() {
            return this.items;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof CheaperDatesCarouselContainer) && Intrinsics.m123810e(this.items, ((CheaperDatesCarouselContainer) other).items);
        }

        public int hashCode() {
            List<Item> list = this.items;
            if (list == null) {
                return 0;
            }
            return list.hashCode();
        }

        @NotNull
        public String toString() {
            return "CheaperDatesCarouselContainer(items=" + this.items + ")";
        }
    }

    /* compiled from: LodgingCheaperDatesQuery.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048F¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\b\u0010\tR\u0014\u0010\n\u001a\u00020\u00048\u0006X\u0086T¢\u0006\u0006\n\u0004\b\n\u0010\t¨\u0006\u000b"}, m122960d2 = {"Lqy/f$d;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "OPERATION_DOCUMENT", "OPERATION_ID", "Ljava/lang/String;", "OPERATION_NAME", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qy.f$d, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final String m197193a() {
            return "query LodgingCheaperDates($context: ContextInput!, $productIdentifier: ProductIdentifierInput!, $cheapestLeadPrice: Float!, $maxSegmentLabel: String!, $minSegmentLabel: String!, $pinLabel: String!, $pinPosition: Int!) { cheaperDates(cheapestLeadPrice: $cheapestLeadPrice, context: $context, maxSegmentLabel: $maxSegmentLabel, minSegmentLabel: $minSegmentLabel, pinLabel: $pinLabel, pinPosition: $pinPosition, productIdentifier: $productIdentifier) { title cheaperDatesCarouselContainer { items { actionId cheaperDateSummary { displayMessages { __typename ...priceDisplayMessage } } id presentedAnalytics selectedAnalytics } } contents { contentId content { __typename ...CheaperDatesContentFragment } } infoIconAnalytics infoTrigger { actionId icon { description id size theme token } } presentedAnalytics shoppingInvokeFunctionParams { __typename ... on ShoppingFunctionParametersContainer { keyValueParams { key value } paramsId } } shoppingJoinListContainer { __typename ...shoppingProductJoinListContainer } } }  fragment clientSideAnalytics on ClientSideAnalytics { linkName referrerId eventType }  fragment icon on Icon { id description size token theme title spotLight }  fragment uiPrimaryButton on UIPrimaryButton { action { analytics { __typename ...clientSideAnalytics } } primary accessibility analytics { __typename ...clientSideAnalytics } icon { __typename ...icon } disabled }  fragment displayPrice on DisplayPrice { disclaimer { content title primaryUIButton { __typename ...uiPrimaryButton } } price { formatted accessibilityLabel } role }  fragment lodgingEnrichedMessageActionTrigger on ShoppingActionTrigger { actionId triggerType }  fragment httpURI on HttpURI { value relativePath }  fragment mark on Mark { __typename description token url { __typename ...httpURI } markSize: size }  fragment badge on Badge { text theme_temp icon_temp { __typename ...icon } mark { __typename ...mark } }  fragment lodgingEnrichedMessage on LodgingEnrichedMessage { accessibilityLabel actions { __typename ...lodgingEnrichedMessageActionTrigger } icon { __typename ...icon } mark { id description } state value badge { __typename ...badge } }  fragment priceDisplayMessage on PriceDisplayMessage { lineItems { __typename ...displayPrice ...lodgingEnrichedMessage } }  fragment CheaperDatesContentFragment on CheaperDatesContent { __typename ... on CheaperDatesDisclaimer { description footer rangeIndicator { accessibility milestones { label { accessibility size text weight } } segments { pins { badge { accessibility text } percentage } style theme } } title { accessibility size text weight } } }  fragment shoppingNavigateToOverlay on ShoppingNavigateToOverlay { actionId analytics { __typename ...clientSideAnalytics } accessibility overlayId }  fragment clickStreamEventFragment on EGClickstreamEvent { actionLocation clickstreamTraceId eventCategory eventName eventType eventVersion }  fragment shoppingNavigateToURI on ShoppingNavigateToURI { accessibility actionId analytics { __typename ...clientSideAnalytics } resource { __typename value ... on HttpURI { value relativePath } } target event { __typename ...clickStreamEventFragment } }  fragment shoppingScrollsToView on ShoppingScrollsToView { __typename actionId analytics { __typename ...clientSideAnalytics } event { __typename ...clickStreamEventFragment } targetRef }  fragment functionParams on ShoppingBasicFunctionParams { key value }  fragment shoppingInvokeFunction on ShoppingInvokeFunction { accessibility analytics { __typename ...clientSideAnalytics } actionId paramsId name functionType functionParams { __typename ...functionParams } }  fragment shoppingOverlay on ShoppingOverlay { __typename ... on EGDSSheet { closeText closeAccessibility closeAnalytics { __typename ...clientSideAnalytics } sheetType sheetTypes { sheetType viewSize __typename } } }  fragment shoppingOverlayContainer on ShoppingOverlayContainer { __typename contentId overlayId overlay { __typename ...shoppingOverlay } }  fragment shoppingProductJoinListContainer on ShoppingJoinListContainer { actions { __typename ... on ShoppingNavigateToOverlay { __typename ...shoppingNavigateToOverlay } ... on ShoppingNavigateToURI { __typename ...shoppingNavigateToURI } ... on ShoppingScrollsToView { __typename ...shoppingScrollsToView } ... on ShoppingInvokeFunction { __typename ...shoppingInvokeFunction } } overlays { __typename ...shoppingOverlayContainer } }";
        }

        public Companion() {
        }
    }

    /* compiled from: LodgingCheaperDatesQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lqy/f$e;", "", "", "__typename", "Lsy/a2;", "cheaperDatesContentFragment", "<init>", "(Ljava/lang/String;Lsy/a2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/a2;", "()Lsy/a2;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qy.f$e, reason: from toString */
    public static final /* data */ class Content1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CheaperDatesContentFragment cheaperDatesContentFragment;

        public Content1(@NotNull String __typename, @NotNull CheaperDatesContentFragment cheaperDatesContentFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(cheaperDatesContentFragment, "cheaperDatesContentFragment");
            this.__typename = __typename;
            this.cheaperDatesContentFragment = cheaperDatesContentFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CheaperDatesContentFragment getCheaperDatesContentFragment() {
            return this.cheaperDatesContentFragment;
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
            if (!(other instanceof Content1)) {
                return false;
            }
            Content1 content1 = (Content1) other;
            return Intrinsics.m123810e(this.__typename, content1.__typename) && Intrinsics.m123810e(this.cheaperDatesContentFragment, content1.cheaperDatesContentFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.cheaperDatesContentFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Content1(__typename=" + this.__typename + ", cheaperDatesContentFragment=" + this.cheaperDatesContentFragment + ")";
        }
    }

    /* compiled from: LodgingCheaperDatesQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lqy/f$f;", "", "", "contentId", "Lqy/f$e;", "content", "<init>", "(Ljava/lang/String;Lqy/f$e;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lqy/f$e;", "()Lqy/f$e;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qy.f$f, reason: from toString */
    public static final /* data */ class Content {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String contentId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Content1 content;

        public Content(@NotNull String contentId, @NotNull Content1 content) {
            Intrinsics.checkNotNullParameter(contentId, "contentId");
            Intrinsics.checkNotNullParameter(content, "content");
            this.contentId = contentId;
            this.content = content;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Content1 getContent() {
            return this.content;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getContentId() {
            return this.contentId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Content)) {
                return false;
            }
            Content content = (Content) other;
            return Intrinsics.m123810e(this.contentId, content.contentId) && Intrinsics.m123810e(this.content, content.content);
        }

        public int hashCode() {
            return (this.contentId.hashCode() * 31) + this.content.hashCode();
        }

        @NotNull
        public String toString() {
            return "Content(contentId=" + this.contentId + ", content=" + this.content + ")";
        }
    }

    /* compiled from: LodgingCheaperDatesQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lqy/f$g;", "Lma/y0$a;", "Lqy/f$b;", "cheaperDates", "<init>", "(Lqy/f$b;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lqy/f$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lqy/f$b;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qy.f$g, reason: from toString */
    public static final /* data */ class Data implements InterfaceC46510y0.a {

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final CheaperDates cheaperDates;

        public Data(CheaperDates cheaperDates) {
            this.cheaperDates = cheaperDates;
        }

        /* renamed from: a, reason: from getter */
        public final CheaperDates getCheaperDates() {
            return this.cheaperDates;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Data) && Intrinsics.m123810e(this.cheaperDates, ((Data) other).cheaperDates);
        }

        public int hashCode() {
            CheaperDates cheaperDates = this.cheaperDates;
            if (cheaperDates == null) {
                return 0;
            }
            return cheaperDates.hashCode();
        }

        @NotNull
        public String toString() {
            return "Data(cheaperDates=" + this.cheaperDates + ")";
        }
    }

    /* compiled from: LodgingCheaperDatesQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lqy/f$h;", "", "", "__typename", "Lrx/ha;", "priceDisplayMessage", "<init>", "(Ljava/lang/String;Lrx/ha;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lrx/ha;", "()Lrx/ha;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qy.f$h, reason: from toString */
    public static final /* data */ class DisplayMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PriceDisplayMessage priceDisplayMessage;

        public DisplayMessage(@NotNull String __typename, @NotNull PriceDisplayMessage priceDisplayMessage) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(priceDisplayMessage, "priceDisplayMessage");
            this.__typename = __typename;
            this.priceDisplayMessage = priceDisplayMessage;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PriceDisplayMessage getPriceDisplayMessage() {
            return this.priceDisplayMessage;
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
            if (!(other instanceof DisplayMessage)) {
                return false;
            }
            DisplayMessage displayMessage = (DisplayMessage) other;
            return Intrinsics.m123810e(this.__typename, displayMessage.__typename) && Intrinsics.m123810e(this.priceDisplayMessage, displayMessage.priceDisplayMessage);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.priceDisplayMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "DisplayMessage(__typename=" + this.__typename + ", priceDisplayMessage=" + this.priceDisplayMessage + ")";
        }
    }

    /* compiled from: LodgingCheaperDatesQuery.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B3\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u001e\u0010\r¨\u0006\u001f"}, m122960d2 = {"Lqy/f$i;", "", "", "description", "id", "Lmd0/uh1;", "size", "Lmd0/wh1;", "theme", "token", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lmd0/uh1;Lmd0/wh1;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/uh1;", "()Lmd0/uh1;", "d", "Lmd0/wh1;", "()Lmd0/wh1;", "e", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qy.f$i, reason: from toString */
    public static final /* data */ class Icon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String description;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final uh1 size;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final wh1 theme;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String token;

        public Icon(@NotNull String description, @NotNull String id4, uh1 uh1Var, wh1 wh1Var, @NotNull String token) {
            Intrinsics.checkNotNullParameter(description, "description");
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(token, "token");
            this.description = description;
            this.id = id4;
            this.size = uh1Var;
            this.theme = wh1Var;
            this.token = token;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getId() {
            return this.id;
        }

        /* renamed from: c, reason: from getter */
        public final uh1 getSize() {
            return this.size;
        }

        /* renamed from: d, reason: from getter */
        public final wh1 getTheme() {
            return this.theme;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String getToken() {
            return this.token;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Icon)) {
                return false;
            }
            Icon icon = (Icon) other;
            return Intrinsics.m123810e(this.description, icon.description) && Intrinsics.m123810e(this.id, icon.id) && this.size == icon.size && this.theme == icon.theme && Intrinsics.m123810e(this.token, icon.token);
        }

        public int hashCode() {
            int iHashCode = ((this.description.hashCode() * 31) + this.id.hashCode()) * 31;
            uh1 uh1Var = this.size;
            int iHashCode2 = (iHashCode + (uh1Var == null ? 0 : uh1Var.hashCode())) * 31;
            wh1 wh1Var = this.theme;
            return ((iHashCode2 + (wh1Var != null ? wh1Var.hashCode() : 0)) * 31) + this.token.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon(description=" + this.description + ", id=" + this.id + ", size=" + this.size + ", theme=" + this.theme + ", token=" + this.token + ")";
        }
    }

    /* compiled from: LodgingCheaperDatesQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lqy/f$j;", "", "", "actionId", "Lqy/f$i;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lqy/f$i;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lqy/f$i;", "()Lqy/f$i;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qy.f$j, reason: from toString */
    public static final /* data */ class InfoTrigger {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String actionId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Icon icon;

        public InfoTrigger(@NotNull String actionId, @NotNull Icon icon) {
            Intrinsics.checkNotNullParameter(actionId, "actionId");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.actionId = actionId;
            this.icon = icon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getActionId() {
            return this.actionId;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InfoTrigger)) {
                return false;
            }
            InfoTrigger infoTrigger = (InfoTrigger) other;
            return Intrinsics.m123810e(this.actionId, infoTrigger.actionId) && Intrinsics.m123810e(this.icon, infoTrigger.icon);
        }

        public int hashCode() {
            return (this.actionId.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "InfoTrigger(actionId=" + this.actionId + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: LodgingCheaperDatesQuery.kt */
    @Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\f\b\u0087\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\b\u001a\u00020\u0002\u0012\u0006\u0010\t\u001a\u00020\u0002¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\rR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u000fR\u0017\u0010\b\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u0015\u001a\u0004\b\u001b\u0010\rR\u0017\u0010\t\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0015\u001a\u0004\b\u001c\u0010\r¨\u0006\u001d"}, m122960d2 = {"Lqy/f$k;", "", "", "actionId", "Lqy/f$a;", "cheaperDateSummary", "", "id", "presentedAnalytics", "selectedAnalytics", "<init>", "(Ljava/lang/String;Lqy/f$a;ILjava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lqy/f$a;", "()Lqy/f$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "I", "d", "e", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qy.f$k, reason: from toString */
    public static final /* data */ class Item {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String actionId;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CheaperDateSummary cheaperDateSummary;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int id;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final String presentedAnalytics;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final String selectedAnalytics;

        public Item(@NotNull String actionId, @NotNull CheaperDateSummary cheaperDateSummary, int i14, @NotNull String presentedAnalytics, @NotNull String selectedAnalytics) {
            Intrinsics.checkNotNullParameter(actionId, "actionId");
            Intrinsics.checkNotNullParameter(cheaperDateSummary, "cheaperDateSummary");
            Intrinsics.checkNotNullParameter(presentedAnalytics, "presentedAnalytics");
            Intrinsics.checkNotNullParameter(selectedAnalytics, "selectedAnalytics");
            this.actionId = actionId;
            this.cheaperDateSummary = cheaperDateSummary;
            this.id = i14;
            this.presentedAnalytics = presentedAnalytics;
            this.selectedAnalytics = selectedAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getActionId() {
            return this.actionId;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final CheaperDateSummary getCheaperDateSummary() {
            return this.cheaperDateSummary;
        }

        /* renamed from: c, reason: from getter */
        public final int getId() {
            return this.id;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String getPresentedAnalytics() {
            return this.presentedAnalytics;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String getSelectedAnalytics() {
            return this.selectedAnalytics;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Item)) {
                return false;
            }
            Item item = (Item) other;
            return Intrinsics.m123810e(this.actionId, item.actionId) && Intrinsics.m123810e(this.cheaperDateSummary, item.cheaperDateSummary) && this.id == item.id && Intrinsics.m123810e(this.presentedAnalytics, item.presentedAnalytics) && Intrinsics.m123810e(this.selectedAnalytics, item.selectedAnalytics);
        }

        public int hashCode() {
            return (((((((this.actionId.hashCode() * 31) + this.cheaperDateSummary.hashCode()) * 31) + Integer.hashCode(this.id)) * 31) + this.presentedAnalytics.hashCode()) * 31) + this.selectedAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "Item(actionId=" + this.actionId + ", cheaperDateSummary=" + this.cheaperDateSummary + ", id=" + this.id + ", presentedAnalytics=" + this.presentedAnalytics + ", selectedAnalytics=" + this.selectedAnalytics + ")";
        }
    }

    /* compiled from: LodgingCheaperDatesQuery.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lqy/f$l;", "", "", Element.JSON_PROPERTY_KEY, "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qy.f$l, reason: from toString */
    public static final /* data */ class KeyValueParam {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String key;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String value;

        public KeyValueParam(@NotNull String key, @NotNull String value) {
            Intrinsics.checkNotNullParameter(key, "key");
            Intrinsics.checkNotNullParameter(value, "value");
            this.key = key;
            this.value = value;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getKey() {
            return this.key;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getValue() {
            return this.value;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof KeyValueParam)) {
                return false;
            }
            KeyValueParam keyValueParam = (KeyValueParam) other;
            return Intrinsics.m123810e(this.key, keyValueParam.key) && Intrinsics.m123810e(this.value, keyValueParam.value);
        }

        public int hashCode() {
            return (this.key.hashCode() * 31) + this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "KeyValueParam(key=" + this.key + ", value=" + this.value + ")";
        }
    }

    /* compiled from: LodgingCheaperDatesQuery.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\n¨\u0006\u0017"}, m122960d2 = {"Lqy/f$m;", "", "", "Lqy/f$l;", "keyValueParams", "", "paramsId", "<init>", "(Ljava/util/List;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Ljava/lang/String;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qy.f$m, reason: from toString */
    public static final /* data */ class OnShoppingFunctionParametersContainer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final List<KeyValueParam> keyValueParams;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String paramsId;

        public OnShoppingFunctionParametersContainer(List<KeyValueParam> list, @NotNull String paramsId) {
            Intrinsics.checkNotNullParameter(paramsId, "paramsId");
            this.keyValueParams = list;
            this.paramsId = paramsId;
        }

        /* renamed from: a */
        public final List<KeyValueParam> m197215a() {
            return this.keyValueParams;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getParamsId() {
            return this.paramsId;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnShoppingFunctionParametersContainer)) {
                return false;
            }
            OnShoppingFunctionParametersContainer onShoppingFunctionParametersContainer = (OnShoppingFunctionParametersContainer) other;
            return Intrinsics.m123810e(this.keyValueParams, onShoppingFunctionParametersContainer.keyValueParams) && Intrinsics.m123810e(this.paramsId, onShoppingFunctionParametersContainer.paramsId);
        }

        public int hashCode() {
            List<KeyValueParam> list = this.keyValueParams;
            return ((list == null ? 0 : list.hashCode()) * 31) + this.paramsId.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnShoppingFunctionParametersContainer(keyValueParams=" + this.keyValueParams + ", paramsId=" + this.paramsId + ")";
        }
    }

    /* compiled from: LodgingCheaperDatesQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lqy/f$n;", "", "", "__typename", "Lqy/f$m;", "onShoppingFunctionParametersContainer", "<init>", "(Ljava/lang/String;Lqy/f$m;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lqy/f$m;", "()Lqy/f$m;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qy.f$n, reason: from toString */
    public static final /* data */ class ShoppingInvokeFunctionParam {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnShoppingFunctionParametersContainer onShoppingFunctionParametersContainer;

        public ShoppingInvokeFunctionParam(@NotNull String __typename, @NotNull OnShoppingFunctionParametersContainer onShoppingFunctionParametersContainer) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onShoppingFunctionParametersContainer, "onShoppingFunctionParametersContainer");
            this.__typename = __typename;
            this.onShoppingFunctionParametersContainer = onShoppingFunctionParametersContainer;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnShoppingFunctionParametersContainer getOnShoppingFunctionParametersContainer() {
            return this.onShoppingFunctionParametersContainer;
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
            if (!(other instanceof ShoppingInvokeFunctionParam)) {
                return false;
            }
            ShoppingInvokeFunctionParam shoppingInvokeFunctionParam = (ShoppingInvokeFunctionParam) other;
            return Intrinsics.m123810e(this.__typename, shoppingInvokeFunctionParam.__typename) && Intrinsics.m123810e(this.onShoppingFunctionParametersContainer, shoppingInvokeFunctionParam.onShoppingFunctionParametersContainer);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onShoppingFunctionParametersContainer.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShoppingInvokeFunctionParam(__typename=" + this.__typename + ", onShoppingFunctionParametersContainer=" + this.onShoppingFunctionParametersContainer + ")";
        }
    }

    /* compiled from: LodgingCheaperDatesQuery.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lqy/f$o;", "", "", "__typename", "Lzx/k0;", "shoppingProductJoinListContainer", "<init>", "(Ljava/lang/String;Lzx/k0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzx/k0;", "()Lzx/k0;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: qy.f$o, reason: from toString */
    public static final /* data */ class ShoppingJoinListContainer {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingProductJoinListContainer shoppingProductJoinListContainer;

        public ShoppingJoinListContainer(@NotNull String __typename, @NotNull ShoppingProductJoinListContainer shoppingProductJoinListContainer) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(shoppingProductJoinListContainer, "shoppingProductJoinListContainer");
            this.__typename = __typename;
            this.shoppingProductJoinListContainer = shoppingProductJoinListContainer;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingProductJoinListContainer getShoppingProductJoinListContainer() {
            return this.shoppingProductJoinListContainer;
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
            if (!(other instanceof ShoppingJoinListContainer)) {
                return false;
            }
            ShoppingJoinListContainer shoppingJoinListContainer = (ShoppingJoinListContainer) other;
            return Intrinsics.m123810e(this.__typename, shoppingJoinListContainer.__typename) && Intrinsics.m123810e(this.shoppingProductJoinListContainer, shoppingJoinListContainer.shoppingProductJoinListContainer);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.shoppingProductJoinListContainer.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShoppingJoinListContainer(__typename=" + this.__typename + ", shoppingProductJoinListContainer=" + this.shoppingProductJoinListContainer + ")";
        }
    }

    public LodgingCheaperDatesQuery(@NotNull ContextInput context, @NotNull ProductIdentifierInput productIdentifier, double d14, @NotNull String maxSegmentLabel, @NotNull String minSegmentLabel, @NotNull String pinLabel, int i14) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(productIdentifier, "productIdentifier");
        Intrinsics.checkNotNullParameter(maxSegmentLabel, "maxSegmentLabel");
        Intrinsics.checkNotNullParameter(minSegmentLabel, "minSegmentLabel");
        Intrinsics.checkNotNullParameter(pinLabel, "pinLabel");
        this.context = context;
        this.productIdentifier = productIdentifier;
        this.cheapestLeadPrice = d14;
        this.maxSegmentLabel = maxSegmentLabel;
        this.minSegmentLabel = minSegmentLabel;
        this.pinLabel = pinLabel;
        this.pinPosition = i14;
    }

    /* renamed from: a, reason: from getter */
    public final double getCheapestLeadPrice() {
        return this.cheapestLeadPrice;
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public InterfaceC46460a<Data> adapter() {
        return C46463b.m146340d(C66789l0.f267541a, false, 1, null);
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final ContextInput getContext() {
        return this.context;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final String getMaxSegmentLabel() {
        return this.maxSegmentLabel;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getMinSegmentLabel() {
        return this.minSegmentLabel;
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: document */
    public String getDocument() {
        return INSTANCE.m197193a();
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getPinLabel() {
        return this.pinLabel;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingCheaperDatesQuery)) {
            return false;
        }
        LodgingCheaperDatesQuery lodgingCheaperDatesQuery = (LodgingCheaperDatesQuery) other;
        return Intrinsics.m123810e(this.context, lodgingCheaperDatesQuery.context) && Intrinsics.m123810e(this.productIdentifier, lodgingCheaperDatesQuery.productIdentifier) && Double.compare(this.cheapestLeadPrice, lodgingCheaperDatesQuery.cheapestLeadPrice) == 0 && Intrinsics.m123810e(this.maxSegmentLabel, lodgingCheaperDatesQuery.maxSegmentLabel) && Intrinsics.m123810e(this.minSegmentLabel, lodgingCheaperDatesQuery.minSegmentLabel) && Intrinsics.m123810e(this.pinLabel, lodgingCheaperDatesQuery.pinLabel) && this.pinPosition == lodgingCheaperDatesQuery.pinPosition;
    }

    /* renamed from: f, reason: from getter */
    public final int getPinPosition() {
        return this.pinPosition;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final ProductIdentifierInput getProductIdentifier() {
        return this.productIdentifier;
    }

    public int hashCode() {
        return (((((((((((this.context.hashCode() * 31) + this.productIdentifier.hashCode()) * 31) + Double.hashCode(this.cheapestLeadPrice)) * 31) + this.maxSegmentLabel.hashCode()) * 31) + this.minSegmentLabel.hashCode()) * 31) + this.pinLabel.hashCode()) * 31) + Integer.hashCode(this.pinPosition);
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    /* renamed from: id */
    public String mo306id() {
        return "e110505ca340d165f5fc1cb23db93b8a8d8b790c755ee40a1e3a45859e4405b2";
    }

    @Override // ma.InterfaceC46502u0
    @NotNull
    public String name() {
        return "LodgingCheaperDates";
    }

    @Override // ma.InterfaceC46478i0
    @NotNull
    public C46499t rootField() {
        return new C46499t.a("data", v33.INSTANCE.m160619a()).m146486e(C76794f.f311559a.m240592a()).m146484c();
    }

    @Override // ma.InterfaceC46478i0
    public void serializeVariables(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        C66831u0.f267653a.m209552a(writer, this, customScalarAdapters, withDefaultValues);
    }

    @NotNull
    public String toString() {
        return "LodgingCheaperDatesQuery(context=" + this.context + ", productIdentifier=" + this.productIdentifier + ", cheapestLeadPrice=" + this.cheapestLeadPrice + ", maxSegmentLabel=" + this.maxSegmentLabel + ", minSegmentLabel=" + this.minSegmentLabel + ", pinLabel=" + this.pinLabel + ", pinPosition=" + this.pinPosition + ")";
    }
}
