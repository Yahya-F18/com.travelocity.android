package p497oy;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import ge.EgdsHeading;
import io.ably.lib.transport.Defaults;
import java.util.List;
import ke.Image;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.oq0;
import md0.rq0;
import org.jetbrains.annotations.NotNull;

/* compiled from: LodgingCardProductSummarySection.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b/\b\u0086\b\u0018\u00002\u00020\u0001:\u00168(036&*.J;K>LMFNIOPCQ,B}\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u0006¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001c\u001a\u00020\u001bHÖ\u0001¢\u0006\u0004\b\u001c\u0010\u001dJ\u0010\u0010\u001f\u001a\u00020\u001eHÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u001a\u0010$\u001a\u00020#2\b\u0010\"\u001a\u0004\u0018\u00010!HÖ\u0003¢\u0006\u0004\b$\u0010%R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b*\u0010+\u001a\u0004\b,\u0010-R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b,\u00102\u001a\u0004\b3\u00104R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b(\u00105\u001a\u0004\b6\u00107R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b&\u0010:R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b;\u0010<\u001a\u0004\b*\u0010=R\"\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b>\u0010?\u0012\u0004\bA\u0010B\u001a\u0004\b.\u0010@R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\b>\u0010ER\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\bF\u0010G\u001a\u0004\b8\u0010HR\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00170\u00068\u0006¢\u0006\f\n\u0004\bI\u0010/\u001a\u0004\b;\u00101¨\u0006R"}, m122960d2 = {"Loy/m5;", "Lma/m0;", "Loy/m5$i;", "heading", "Loy/m5$h;", "guestRatingSectionV2", "", "Loy/m5$a;", Constants.HOTEL_FILTER_AMENITIES_KEY, "Loy/m5$b;", "changeActionDialog", "Loy/m5$c;", "changeActionSheet", "Loy/m5$d;", "detailsAction", "Loy/m5$e;", "detailsLink", "Loy/m5$f;", "footerMessages", "Loy/m5$v;", "vendorLogo", "Loy/m5$j;", "highlightMessages", "Loy/m5$t;", "topRatedSentimentV2", "<init>", "(Loy/m5$i;Loy/m5$h;Ljava/util/List;Loy/m5$b;Loy/m5$c;Loy/m5$d;Loy/m5$e;Loy/m5$f;Loy/m5$v;Loy/m5$j;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Loy/m5$i;", "h", "()Loy/m5$i;", "e", "Loy/m5$h;", "g", "()Loy/m5$h;", PhoneLaunchActivity.TAG, "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "Loy/m5$b;", "b", "()Loy/m5$b;", "Loy/m5$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Loy/m5$c;", "i", "Loy/m5$d;", "()Loy/m5$d;", "j", "Loy/m5$e;", "()Loy/m5$e;", "k", "Loy/m5$f;", "()Loy/m5$f;", "getFooterMessages$annotations", "()V", "l", "Loy/m5$v;", "()Loy/m5$v;", "m", "Loy/m5$j;", "()Loy/m5$j;", "n", Defaults.ABLY_VERSION_PARAM, "t", "s", "u", "q", "r", "p", "o", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oy.m5, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class LodgingCardProductSummarySection implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Heading heading;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final GuestRatingSectionV2 guestRatingSectionV2;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Amenity> amenities;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final ChangeActionDialog changeActionDialog;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final ChangeActionSheet changeActionSheet;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final DetailsAction detailsAction;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final DetailsLink detailsLink;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final FooterMessages footerMessages;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final VendorLogo vendorLogo;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final HighlightMessages highlightMessages;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<TopRatedSentimentV2> topRatedSentimentV2;

    /* compiled from: LodgingCardProductSummarySection.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\t¨\u0006\u0016"}, m122960d2 = {"Loy/m5$a;", "", "Loy/m5$k;", IconElement.JSON_PROPERTY_ICON, "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Loy/m5$k;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Loy/m5$k;", "()Loy/m5$k;", "b", "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.m5$a, reason: from toString */
    public static final /* data */ class Amenity {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Icon icon;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public Amenity(@NotNull Icon icon, @NotNull String text) {
            Intrinsics.checkNotNullParameter(icon, "icon");
            Intrinsics.checkNotNullParameter(text, "text");
            this.icon = icon;
            this.text = text;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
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
            if (!(other instanceof Amenity)) {
                return false;
            }
            Amenity amenity = (Amenity) other;
            return Intrinsics.m123810e(this.icon, amenity.icon) && Intrinsics.m123810e(this.text, amenity.text);
        }

        public int hashCode() {
            return (this.icon.hashCode() * 31) + this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "Amenity(icon=" + this.icon + ", text=" + this.text + ")";
        }
    }

    /* compiled from: LodgingCardProductSummarySection.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/m5$b;", "", "", "__typename", "Loy/d1;", "lodgingCardChangeUnitDialogAction", "<init>", "(Ljava/lang/String;Loy/d1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/d1;", "()Loy/d1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.m5$b, reason: from toString */
    public static final /* data */ class ChangeActionDialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingCardChangeUnitDialogAction lodgingCardChangeUnitDialogAction;

        public ChangeActionDialog(@NotNull String __typename, @NotNull LodgingCardChangeUnitDialogAction lodgingCardChangeUnitDialogAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingCardChangeUnitDialogAction, "lodgingCardChangeUnitDialogAction");
            this.__typename = __typename;
            this.lodgingCardChangeUnitDialogAction = lodgingCardChangeUnitDialogAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingCardChangeUnitDialogAction getLodgingCardChangeUnitDialogAction() {
            return this.lodgingCardChangeUnitDialogAction;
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
            if (!(other instanceof ChangeActionDialog)) {
                return false;
            }
            ChangeActionDialog changeActionDialog = (ChangeActionDialog) other;
            return Intrinsics.m123810e(this.__typename, changeActionDialog.__typename) && Intrinsics.m123810e(this.lodgingCardChangeUnitDialogAction, changeActionDialog.lodgingCardChangeUnitDialogAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingCardChangeUnitDialogAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "ChangeActionDialog(__typename=" + this.__typename + ", lodgingCardChangeUnitDialogAction=" + this.lodgingCardChangeUnitDialogAction + ")";
        }
    }

    /* compiled from: LodgingCardProductSummarySection.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/m5$c;", "", "", "__typename", "Loy/j1;", "lodgingCardChangeUnitSheetAction", "<init>", "(Ljava/lang/String;Loy/j1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/j1;", "()Loy/j1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.m5$c, reason: from toString */
    public static final /* data */ class ChangeActionSheet {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingCardChangeUnitSheetAction lodgingCardChangeUnitSheetAction;

        public ChangeActionSheet(@NotNull String __typename, @NotNull LodgingCardChangeUnitSheetAction lodgingCardChangeUnitSheetAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingCardChangeUnitSheetAction, "lodgingCardChangeUnitSheetAction");
            this.__typename = __typename;
            this.lodgingCardChangeUnitSheetAction = lodgingCardChangeUnitSheetAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingCardChangeUnitSheetAction getLodgingCardChangeUnitSheetAction() {
            return this.lodgingCardChangeUnitSheetAction;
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
            if (!(other instanceof ChangeActionSheet)) {
                return false;
            }
            ChangeActionSheet changeActionSheet = (ChangeActionSheet) other;
            return Intrinsics.m123810e(this.__typename, changeActionSheet.__typename) && Intrinsics.m123810e(this.lodgingCardChangeUnitSheetAction, changeActionSheet.lodgingCardChangeUnitSheetAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingCardChangeUnitSheetAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "ChangeActionSheet(__typename=" + this.__typename + ", lodgingCardChangeUnitSheetAction=" + this.lodgingCardChangeUnitSheetAction + ")";
        }
    }

    /* compiled from: LodgingCardProductSummarySection.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/m5$d;", "", "", "__typename", "Loy/q6;", "lodgingCardPropertyDialogAction", "<init>", "(Ljava/lang/String;Loy/q6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/q6;", "()Loy/q6;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.m5$d, reason: from toString */
    public static final /* data */ class DetailsAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingCardPropertyDialogAction lodgingCardPropertyDialogAction;

        public DetailsAction(@NotNull String __typename, @NotNull LodgingCardPropertyDialogAction lodgingCardPropertyDialogAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingCardPropertyDialogAction, "lodgingCardPropertyDialogAction");
            this.__typename = __typename;
            this.lodgingCardPropertyDialogAction = lodgingCardPropertyDialogAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingCardPropertyDialogAction getLodgingCardPropertyDialogAction() {
            return this.lodgingCardPropertyDialogAction;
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
            if (!(other instanceof DetailsAction)) {
                return false;
            }
            DetailsAction detailsAction = (DetailsAction) other;
            return Intrinsics.m123810e(this.__typename, detailsAction.__typename) && Intrinsics.m123810e(this.lodgingCardPropertyDialogAction, detailsAction.lodgingCardPropertyDialogAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingCardPropertyDialogAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "DetailsAction(__typename=" + this.__typename + ", lodgingCardPropertyDialogAction=" + this.lodgingCardPropertyDialogAction + ")";
        }
    }

    /* compiled from: LodgingCardProductSummarySection.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/m5$e;", "", "", "__typename", "Loy/m5$s;", "onShoppingLink", "<init>", "(Ljava/lang/String;Loy/m5$s;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/m5$s;", "()Loy/m5$s;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.m5$e, reason: from toString */
    public static final /* data */ class DetailsLink {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnShoppingLink onShoppingLink;

        public DetailsLink(@NotNull String __typename, @NotNull OnShoppingLink onShoppingLink) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onShoppingLink, "onShoppingLink");
            this.__typename = __typename;
            this.onShoppingLink = onShoppingLink;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnShoppingLink getOnShoppingLink() {
            return this.onShoppingLink;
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
            if (!(other instanceof DetailsLink)) {
                return false;
            }
            DetailsLink detailsLink = (DetailsLink) other;
            return Intrinsics.m123810e(this.__typename, detailsLink.__typename) && Intrinsics.m123810e(this.onShoppingLink, detailsLink.onShoppingLink);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onShoppingLink.hashCode();
        }

        @NotNull
        public String toString() {
            return "DetailsLink(__typename=" + this.__typename + ", onShoppingLink=" + this.onShoppingLink + ")";
        }
    }

    /* compiled from: LodgingCardProductSummarySection.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Loy/m5$f;", "", "", "Loy/m5$m;", "listItems", "<init>", "(Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.m5$f, reason: from toString */
    public static final /* data */ class FooterMessages {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<ListItem> listItems;

        public FooterMessages(@NotNull List<ListItem> listItems) {
            Intrinsics.checkNotNullParameter(listItems, "listItems");
            this.listItems = listItems;
        }

        @NotNull
        /* renamed from: a */
        public final List<ListItem> m183724a() {
            return this.listItems;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FooterMessages) && Intrinsics.m123810e(this.listItems, ((FooterMessages) other).listItems);
        }

        public int hashCode() {
            return this.listItems.hashCode();
        }

        @NotNull
        public String toString() {
            return "FooterMessages(listItems=" + this.listItems + ")";
        }
    }

    /* compiled from: LodgingCardProductSummarySection.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/m5$g;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.m5$g, reason: from toString */
    public static final /* data */ class Graphic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final com.bex.graphqlmodels.egds.fragment.Icon icon;

        public Graphic(@NotNull String __typename, com.bex.graphqlmodels.egds.fragment.Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.icon = icon;
        }

        /* renamed from: a, reason: from getter */
        public final com.bex.graphqlmodels.egds.fragment.Icon getIcon() {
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
            if (!(other instanceof Graphic)) {
                return false;
            }
            Graphic graphic = (Graphic) other;
            return Intrinsics.m123810e(this.__typename, graphic.__typename) && Intrinsics.m123810e(this.icon, graphic.icon);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            com.bex.graphqlmodels.egds.fragment.Icon icon = this.icon;
            return iHashCode + (icon == null ? 0 : icon.hashCode());
        }

        @NotNull
        public String toString() {
            return "Graphic(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: LodgingCardProductSummarySection.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/m5$h;", "", "", "__typename", "Loy/q2;", "lodgingCardGuestRatingSection", "<init>", "(Ljava/lang/String;Loy/q2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/q2;", "()Loy/q2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.m5$h, reason: from toString */
    public static final /* data */ class GuestRatingSectionV2 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingCardGuestRatingSection lodgingCardGuestRatingSection;

        public GuestRatingSectionV2(@NotNull String __typename, @NotNull LodgingCardGuestRatingSection lodgingCardGuestRatingSection) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingCardGuestRatingSection, "lodgingCardGuestRatingSection");
            this.__typename = __typename;
            this.lodgingCardGuestRatingSection = lodgingCardGuestRatingSection;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingCardGuestRatingSection getLodgingCardGuestRatingSection() {
            return this.lodgingCardGuestRatingSection;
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
            if (!(other instanceof GuestRatingSectionV2)) {
                return false;
            }
            GuestRatingSectionV2 guestRatingSectionV2 = (GuestRatingSectionV2) other;
            return Intrinsics.m123810e(this.__typename, guestRatingSectionV2.__typename) && Intrinsics.m123810e(this.lodgingCardGuestRatingSection, guestRatingSectionV2.lodgingCardGuestRatingSection);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingCardGuestRatingSection.hashCode();
        }

        @NotNull
        public String toString() {
            return "GuestRatingSectionV2(__typename=" + this.__typename + ", lodgingCardGuestRatingSection=" + this.lodgingCardGuestRatingSection + ")";
        }
    }

    /* compiled from: LodgingCardProductSummarySection.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/m5$i;", "", "", "__typename", "Lge/g4;", "egdsHeading", "<init>", "(Ljava/lang/String;Lge/g4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/g4;", "()Lge/g4;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.m5$i, reason: from toString */
    public static final /* data */ class Heading {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsHeading egdsHeading;

        public Heading(@NotNull String __typename, @NotNull EgdsHeading egdsHeading) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsHeading, "egdsHeading");
            this.__typename = __typename;
            this.egdsHeading = egdsHeading;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsHeading getEgdsHeading() {
            return this.egdsHeading;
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
            if (!(other instanceof Heading)) {
                return false;
            }
            Heading heading = (Heading) other;
            return Intrinsics.m123810e(this.__typename, heading.__typename) && Intrinsics.m123810e(this.egdsHeading, heading.egdsHeading);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsHeading.hashCode();
        }

        @NotNull
        public String toString() {
            return "Heading(__typename=" + this.__typename + ", egdsHeading=" + this.egdsHeading + ")";
        }
    }

    /* compiled from: LodgingCardProductSummarySection.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/m5$j;", "", "", "__typename", "Loy/m5$p;", "onEGDSSpannableList", "<init>", "(Ljava/lang/String;Loy/m5$p;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/m5$p;", "()Loy/m5$p;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.m5$j, reason: from toString */
    public static final /* data */ class HighlightMessages {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnEGDSSpannableList onEGDSSpannableList;

        public HighlightMessages(@NotNull String __typename, @NotNull OnEGDSSpannableList onEGDSSpannableList) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onEGDSSpannableList, "onEGDSSpannableList");
            this.__typename = __typename;
            this.onEGDSSpannableList = onEGDSSpannableList;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnEGDSSpannableList getOnEGDSSpannableList() {
            return this.onEGDSSpannableList;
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
            if (!(other instanceof HighlightMessages)) {
                return false;
            }
            HighlightMessages highlightMessages = (HighlightMessages) other;
            return Intrinsics.m123810e(this.__typename, highlightMessages.__typename) && Intrinsics.m123810e(this.onEGDSSpannableList, highlightMessages.onEGDSSpannableList);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onEGDSSpannableList.hashCode();
        }

        @NotNull
        public String toString() {
            return "HighlightMessages(__typename=" + this.__typename + ", onEGDSSpannableList=" + this.onEGDSSpannableList + ")";
        }
    }

    /* compiled from: LodgingCardProductSummarySection.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/m5$k;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.m5$k, reason: from toString */
    public static final /* data */ class Icon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final com.bex.graphqlmodels.egds.fragment.Icon icon;

        public Icon(@NotNull String __typename, @NotNull com.bex.graphqlmodels.egds.fragment.Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.__typename = __typename;
            this.icon = icon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final com.bex.graphqlmodels.egds.fragment.Icon getIcon() {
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
            if (!(other instanceof Icon)) {
                return false;
            }
            Icon icon = (Icon) other;
            return Intrinsics.m123810e(this.__typename, icon.__typename) && Intrinsics.m123810e(this.icon, icon.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: LodgingCardProductSummarySection.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/m5$l;", "", "", "__typename", "Loy/i0;", "highlightMessageSpannableListItem", "<init>", "(Ljava/lang/String;Loy/i0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/i0;", "()Loy/i0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.m5$l, reason: from toString */
    public static final /* data */ class Item {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final HighlightMessageSpannableListItem highlightMessageSpannableListItem;

        public Item(@NotNull String __typename, @NotNull HighlightMessageSpannableListItem highlightMessageSpannableListItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(highlightMessageSpannableListItem, "highlightMessageSpannableListItem");
            this.__typename = __typename;
            this.highlightMessageSpannableListItem = highlightMessageSpannableListItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final HighlightMessageSpannableListItem getHighlightMessageSpannableListItem() {
            return this.highlightMessageSpannableListItem;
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
            return Intrinsics.m123810e(this.__typename, item.__typename) && Intrinsics.m123810e(this.highlightMessageSpannableListItem, item.highlightMessageSpannableListItem);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.highlightMessageSpannableListItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "Item(__typename=" + this.__typename + ", highlightMessageSpannableListItem=" + this.highlightMessageSpannableListItem + ")";
        }
    }

    /* compiled from: LodgingCardProductSummarySection.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/m5$m;", "", "", "__typename", "Loy/m5$q;", "onEGDSTextWithMarkListItem", "<init>", "(Ljava/lang/String;Loy/m5$q;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/m5$q;", "()Loy/m5$q;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.m5$m, reason: from toString */
    public static final /* data */ class ListItem {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnEGDSTextWithMarkListItem onEGDSTextWithMarkListItem;

        public ListItem(@NotNull String __typename, OnEGDSTextWithMarkListItem onEGDSTextWithMarkListItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onEGDSTextWithMarkListItem = onEGDSTextWithMarkListItem;
        }

        /* renamed from: a, reason: from getter */
        public final OnEGDSTextWithMarkListItem getOnEGDSTextWithMarkListItem() {
            return this.onEGDSTextWithMarkListItem;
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
            return Intrinsics.m123810e(this.__typename, listItem.__typename) && Intrinsics.m123810e(this.onEGDSTextWithMarkListItem, listItem.onEGDSTextWithMarkListItem);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnEGDSTextWithMarkListItem onEGDSTextWithMarkListItem = this.onEGDSTextWithMarkListItem;
            return iHashCode + (onEGDSTextWithMarkListItem == null ? 0 : onEGDSTextWithMarkListItem.hashCode());
        }

        @NotNull
        public String toString() {
            return "ListItem(__typename=" + this.__typename + ", onEGDSTextWithMarkListItem=" + this.onEGDSTextWithMarkListItem + ")";
        }
    }

    /* compiled from: LodgingCardProductSummarySection.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/m5$n;", "", "", "__typename", "Lke/n2;", "mark", "<init>", "(Ljava/lang/String;Lke/n2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/n2;", "()Lke/n2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.m5$n, reason: from toString */
    public static final /* data */ class Mark {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ke.Mark mark;

        public Mark(@NotNull String __typename, @NotNull ke.Mark mark) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(mark, "mark");
            this.__typename = __typename;
            this.mark = mark;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ke.Mark getMark() {
            return this.mark;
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
            if (!(other instanceof Mark)) {
                return false;
            }
            Mark mark = (Mark) other;
            return Intrinsics.m123810e(this.__typename, mark.__typename) && Intrinsics.m123810e(this.mark, mark.mark);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.mark.hashCode();
        }

        @NotNull
        public String toString() {
            return "Mark(__typename=" + this.__typename + ", mark=" + this.mark + ")";
        }
    }

    /* compiled from: LodgingCardProductSummarySection.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0012\u0010\n¨\u0006\u0018"}, m122960d2 = {"Loy/m5$o;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "Loy/m5$g;", "graphic", Constants.HOTEL_FILTER_ACCESSIBILITY, "<init>", "(Ljava/lang/String;Loy/m5$g;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Loy/m5$g;", "()Loy/m5$g;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.m5$o, reason: from toString */
    public static final /* data */ class OnEGDSGraphicText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Graphic graphic;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String accessibility;

        public OnEGDSGraphicText(@NotNull String text, @NotNull Graphic graphic, String str) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(graphic, "graphic");
            this.text = text;
            this.graphic = graphic;
            this.accessibility = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Graphic getGraphic() {
            return this.graphic;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnEGDSGraphicText)) {
                return false;
            }
            OnEGDSGraphicText onEGDSGraphicText = (OnEGDSGraphicText) other;
            return Intrinsics.m123810e(this.text, onEGDSGraphicText.text) && Intrinsics.m123810e(this.graphic, onEGDSGraphicText.graphic) && Intrinsics.m123810e(this.accessibility, onEGDSGraphicText.accessibility);
        }

        public int hashCode() {
            int iHashCode = ((this.text.hashCode() * 31) + this.graphic.hashCode()) * 31;
            String str = this.accessibility;
            return iHashCode + (str == null ? 0 : str.hashCode());
        }

        @NotNull
        public String toString() {
            return "OnEGDSGraphicText(text=" + this.text + ", graphic=" + this.graphic + ", accessibility=" + this.accessibility + ")";
        }
    }

    /* compiled from: LodgingCardProductSummarySection.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Loy/m5$p;", "", "", "Loy/m5$l;", "items", "Lmd0/rq0;", "listType", "<init>", "(Ljava/util/List;Lmd0/rq0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Lmd0/rq0;", "()Lmd0/rq0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.m5$p, reason: from toString */
    public static final /* data */ class OnEGDSSpannableList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Item> items;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final rq0 listType;

        public OnEGDSSpannableList(@NotNull List<Item> items, @NotNull rq0 listType) {
            Intrinsics.checkNotNullParameter(items, "items");
            Intrinsics.checkNotNullParameter(listType, "listType");
            this.items = items;
            this.listType = listType;
        }

        @NotNull
        /* renamed from: a */
        public final List<Item> m183744a() {
            return this.items;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final rq0 getListType() {
            return this.listType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnEGDSSpannableList)) {
                return false;
            }
            OnEGDSSpannableList onEGDSSpannableList = (OnEGDSSpannableList) other;
            return Intrinsics.m123810e(this.items, onEGDSSpannableList.items) && this.listType == onEGDSSpannableList.listType;
        }

        public int hashCode() {
            return (this.items.hashCode() * 31) + this.listType.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnEGDSSpannableList(items=" + this.items + ", listType=" + this.listType + ")";
        }
    }

    /* compiled from: LodgingCardProductSummarySection.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u000b¨\u0006\u001b"}, m122960d2 = {"Loy/m5$q;", "", "Loy/m5$n;", "mark", "Lmd0/oq0;", "style", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Loy/m5$n;Lmd0/oq0;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Loy/m5$n;", "()Loy/m5$n;", "b", "Lmd0/oq0;", "()Lmd0/oq0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.m5$q, reason: from toString */
    public static final /* data */ class OnEGDSTextWithMarkListItem {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Mark mark;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final oq0 style;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        public OnEGDSTextWithMarkListItem(Mark mark, oq0 oq0Var, @NotNull String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.mark = mark;
            this.style = oq0Var;
            this.text = text;
        }

        /* renamed from: a, reason: from getter */
        public final Mark getMark() {
            return this.mark;
        }

        /* renamed from: b, reason: from getter */
        public final oq0 getStyle() {
            return this.style;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnEGDSTextWithMarkListItem)) {
                return false;
            }
            OnEGDSTextWithMarkListItem onEGDSTextWithMarkListItem = (OnEGDSTextWithMarkListItem) other;
            return Intrinsics.m123810e(this.mark, onEGDSTextWithMarkListItem.mark) && this.style == onEGDSTextWithMarkListItem.style && Intrinsics.m123810e(this.text, onEGDSTextWithMarkListItem.text);
        }

        public int hashCode() {
            Mark mark = this.mark;
            int iHashCode = (mark == null ? 0 : mark.hashCode()) * 31;
            oq0 oq0Var = this.style;
            return ((iHashCode + (oq0Var != null ? oq0Var.hashCode() : 0)) * 31) + this.text.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnEGDSTextWithMarkListItem(mark=" + this.mark + ", style=" + this.style + ", text=" + this.text + ")";
        }
    }

    /* compiled from: LodgingCardProductSummarySection.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/m5$r;", "", "", "__typename", "Lke/c2;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "<init>", "(Ljava/lang/String;Lke/c2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/c2;", "()Lke/c2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.m5$r, reason: from toString */
    public static final /* data */ class OnImage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Image image;

        public OnImage(@NotNull String __typename, @NotNull Image image) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(image, "image");
            this.__typename = __typename;
            this.image = image;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Image getImage() {
            return this.image;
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
            if (!(other instanceof OnImage)) {
                return false;
            }
            OnImage onImage = (OnImage) other;
            return Intrinsics.m123810e(this.__typename, onImage.__typename) && Intrinsics.m123810e(this.image, onImage.image);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.image.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnImage(__typename=" + this.__typename + ", image=" + this.image + ")";
        }
    }

    /* compiled from: LodgingCardProductSummarySection.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u000bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0014\u001a\u0004\b\u0016\u0010\u000bR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019¨\u0006\u001a"}, m122960d2 = {"Loy/m5$s;", "", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "actionId", TextNodeElement.JSON_PROPERTY_TEXT, "Loy/m5$u;", "trailingIcon", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Loy/m5$u;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Loy/m5$u;", "()Loy/m5$u;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.m5$s, reason: from toString */
    public static final /* data */ class OnShoppingLink {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String accessibility;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String actionId;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final TrailingIcon trailingIcon;

        public OnShoppingLink(String str, @NotNull String actionId, @NotNull String text, TrailingIcon trailingIcon) {
            Intrinsics.checkNotNullParameter(actionId, "actionId");
            Intrinsics.checkNotNullParameter(text, "text");
            this.accessibility = str;
            this.actionId = actionId;
            this.text = text;
            this.trailingIcon = trailingIcon;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibility() {
            return this.accessibility;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getActionId() {
            return this.actionId;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* renamed from: d, reason: from getter */
        public final TrailingIcon getTrailingIcon() {
            return this.trailingIcon;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof OnShoppingLink)) {
                return false;
            }
            OnShoppingLink onShoppingLink = (OnShoppingLink) other;
            return Intrinsics.m123810e(this.accessibility, onShoppingLink.accessibility) && Intrinsics.m123810e(this.actionId, onShoppingLink.actionId) && Intrinsics.m123810e(this.text, onShoppingLink.text) && Intrinsics.m123810e(this.trailingIcon, onShoppingLink.trailingIcon);
        }

        public int hashCode() {
            String str = this.accessibility;
            int iHashCode = (((((str == null ? 0 : str.hashCode()) * 31) + this.actionId.hashCode()) * 31) + this.text.hashCode()) * 31;
            TrailingIcon trailingIcon = this.trailingIcon;
            return iHashCode + (trailingIcon != null ? trailingIcon.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "OnShoppingLink(accessibility=" + this.accessibility + ", actionId=" + this.actionId + ", text=" + this.text + ", trailingIcon=" + this.trailingIcon + ")";
        }
    }

    /* compiled from: LodgingCardProductSummarySection.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/m5$t;", "", "", "__typename", "Loy/m5$o;", "onEGDSGraphicText", "<init>", "(Ljava/lang/String;Loy/m5$o;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/m5$o;", "()Loy/m5$o;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.m5$t, reason: from toString */
    public static final /* data */ class TopRatedSentimentV2 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnEGDSGraphicText onEGDSGraphicText;

        public TopRatedSentimentV2(@NotNull String __typename, OnEGDSGraphicText onEGDSGraphicText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onEGDSGraphicText = onEGDSGraphicText;
        }

        /* renamed from: a, reason: from getter */
        public final OnEGDSGraphicText getOnEGDSGraphicText() {
            return this.onEGDSGraphicText;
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
            if (!(other instanceof TopRatedSentimentV2)) {
                return false;
            }
            TopRatedSentimentV2 topRatedSentimentV2 = (TopRatedSentimentV2) other;
            return Intrinsics.m123810e(this.__typename, topRatedSentimentV2.__typename) && Intrinsics.m123810e(this.onEGDSGraphicText, topRatedSentimentV2.onEGDSGraphicText);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnEGDSGraphicText onEGDSGraphicText = this.onEGDSGraphicText;
            return iHashCode + (onEGDSGraphicText == null ? 0 : onEGDSGraphicText.hashCode());
        }

        @NotNull
        public String toString() {
            return "TopRatedSentimentV2(__typename=" + this.__typename + ", onEGDSGraphicText=" + this.onEGDSGraphicText + ")";
        }
    }

    /* compiled from: LodgingCardProductSummarySection.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/m5$u;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.m5$u, reason: from toString */
    public static final /* data */ class TrailingIcon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final com.bex.graphqlmodels.egds.fragment.Icon icon;

        public TrailingIcon(@NotNull String __typename, @NotNull com.bex.graphqlmodels.egds.fragment.Icon icon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(icon, "icon");
            this.__typename = __typename;
            this.icon = icon;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final com.bex.graphqlmodels.egds.fragment.Icon getIcon() {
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
            if (!(other instanceof TrailingIcon)) {
                return false;
            }
            TrailingIcon trailingIcon = (TrailingIcon) other;
            return Intrinsics.m123810e(this.__typename, trailingIcon.__typename) && Intrinsics.m123810e(this.icon, trailingIcon.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "TrailingIcon(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: LodgingCardProductSummarySection.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Loy/m5$v;", "", "", "__typename", "Loy/m5$r;", "onImage", "<init>", "(Ljava/lang/String;Loy/m5$r;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/m5$r;", "()Loy/m5$r;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy.m5$v, reason: from toString */
    public static final /* data */ class VendorLogo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final OnImage onImage;

        public VendorLogo(@NotNull String __typename, @NotNull OnImage onImage) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(onImage, "onImage");
            this.__typename = __typename;
            this.onImage = onImage;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final OnImage getOnImage() {
            return this.onImage;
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
            if (!(other instanceof VendorLogo)) {
                return false;
            }
            VendorLogo vendorLogo = (VendorLogo) other;
            return Intrinsics.m123810e(this.__typename, vendorLogo.__typename) && Intrinsics.m123810e(this.onImage, vendorLogo.onImage);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.onImage.hashCode();
        }

        @NotNull
        public String toString() {
            return "VendorLogo(__typename=" + this.__typename + ", onImage=" + this.onImage + ")";
        }
    }

    public LodgingCardProductSummarySection(Heading heading, GuestRatingSectionV2 guestRatingSectionV2, @NotNull List<Amenity> amenities, ChangeActionDialog changeActionDialog, ChangeActionSheet changeActionSheet, DetailsAction detailsAction, DetailsLink detailsLink, FooterMessages footerMessages, VendorLogo vendorLogo, HighlightMessages highlightMessages, @NotNull List<TopRatedSentimentV2> topRatedSentimentV2) {
        Intrinsics.checkNotNullParameter(amenities, "amenities");
        Intrinsics.checkNotNullParameter(topRatedSentimentV2, "topRatedSentimentV2");
        this.heading = heading;
        this.guestRatingSectionV2 = guestRatingSectionV2;
        this.amenities = amenities;
        this.changeActionDialog = changeActionDialog;
        this.changeActionSheet = changeActionSheet;
        this.detailsAction = detailsAction;
        this.detailsLink = detailsLink;
        this.footerMessages = footerMessages;
        this.vendorLogo = vendorLogo;
        this.highlightMessages = highlightMessages;
        this.topRatedSentimentV2 = topRatedSentimentV2;
    }

    @NotNull
    /* renamed from: a */
    public final List<Amenity> m183703a() {
        return this.amenities;
    }

    /* renamed from: b, reason: from getter */
    public final ChangeActionDialog getChangeActionDialog() {
        return this.changeActionDialog;
    }

    /* renamed from: c, reason: from getter */
    public final ChangeActionSheet getChangeActionSheet() {
        return this.changeActionSheet;
    }

    /* renamed from: d, reason: from getter */
    public final DetailsAction getDetailsAction() {
        return this.detailsAction;
    }

    /* renamed from: e, reason: from getter */
    public final DetailsLink getDetailsLink() {
        return this.detailsLink;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingCardProductSummarySection)) {
            return false;
        }
        LodgingCardProductSummarySection lodgingCardProductSummarySection = (LodgingCardProductSummarySection) other;
        return Intrinsics.m123810e(this.heading, lodgingCardProductSummarySection.heading) && Intrinsics.m123810e(this.guestRatingSectionV2, lodgingCardProductSummarySection.guestRatingSectionV2) && Intrinsics.m123810e(this.amenities, lodgingCardProductSummarySection.amenities) && Intrinsics.m123810e(this.changeActionDialog, lodgingCardProductSummarySection.changeActionDialog) && Intrinsics.m123810e(this.changeActionSheet, lodgingCardProductSummarySection.changeActionSheet) && Intrinsics.m123810e(this.detailsAction, lodgingCardProductSummarySection.detailsAction) && Intrinsics.m123810e(this.detailsLink, lodgingCardProductSummarySection.detailsLink) && Intrinsics.m123810e(this.footerMessages, lodgingCardProductSummarySection.footerMessages) && Intrinsics.m123810e(this.vendorLogo, lodgingCardProductSummarySection.vendorLogo) && Intrinsics.m123810e(this.highlightMessages, lodgingCardProductSummarySection.highlightMessages) && Intrinsics.m123810e(this.topRatedSentimentV2, lodgingCardProductSummarySection.topRatedSentimentV2);
    }

    /* renamed from: f, reason: from getter */
    public final FooterMessages getFooterMessages() {
        return this.footerMessages;
    }

    /* renamed from: g, reason: from getter */
    public final GuestRatingSectionV2 getGuestRatingSectionV2() {
        return this.guestRatingSectionV2;
    }

    /* renamed from: h, reason: from getter */
    public final Heading getHeading() {
        return this.heading;
    }

    public int hashCode() {
        Heading heading = this.heading;
        int iHashCode = (heading == null ? 0 : heading.hashCode()) * 31;
        GuestRatingSectionV2 guestRatingSectionV2 = this.guestRatingSectionV2;
        int iHashCode2 = (((iHashCode + (guestRatingSectionV2 == null ? 0 : guestRatingSectionV2.hashCode())) * 31) + this.amenities.hashCode()) * 31;
        ChangeActionDialog changeActionDialog = this.changeActionDialog;
        int iHashCode3 = (iHashCode2 + (changeActionDialog == null ? 0 : changeActionDialog.hashCode())) * 31;
        ChangeActionSheet changeActionSheet = this.changeActionSheet;
        int iHashCode4 = (iHashCode3 + (changeActionSheet == null ? 0 : changeActionSheet.hashCode())) * 31;
        DetailsAction detailsAction = this.detailsAction;
        int iHashCode5 = (iHashCode4 + (detailsAction == null ? 0 : detailsAction.hashCode())) * 31;
        DetailsLink detailsLink = this.detailsLink;
        int iHashCode6 = (iHashCode5 + (detailsLink == null ? 0 : detailsLink.hashCode())) * 31;
        FooterMessages footerMessages = this.footerMessages;
        int iHashCode7 = (iHashCode6 + (footerMessages == null ? 0 : footerMessages.hashCode())) * 31;
        VendorLogo vendorLogo = this.vendorLogo;
        int iHashCode8 = (iHashCode7 + (vendorLogo == null ? 0 : vendorLogo.hashCode())) * 31;
        HighlightMessages highlightMessages = this.highlightMessages;
        return ((iHashCode8 + (highlightMessages != null ? highlightMessages.hashCode() : 0)) * 31) + this.topRatedSentimentV2.hashCode();
    }

    /* renamed from: i, reason: from getter */
    public final HighlightMessages getHighlightMessages() {
        return this.highlightMessages;
    }

    @NotNull
    /* renamed from: j */
    public final List<TopRatedSentimentV2> m183712j() {
        return this.topRatedSentimentV2;
    }

    /* renamed from: k, reason: from getter */
    public final VendorLogo getVendorLogo() {
        return this.vendorLogo;
    }

    @NotNull
    public String toString() {
        return "LodgingCardProductSummarySection(heading=" + this.heading + ", guestRatingSectionV2=" + this.guestRatingSectionV2 + ", amenities=" + this.amenities + ", changeActionDialog=" + this.changeActionDialog + ", changeActionSheet=" + this.changeActionSheet + ", detailsAction=" + this.detailsAction + ", detailsLink=" + this.detailsLink + ", footerMessages=" + this.footerMessages + ", vendorLogo=" + this.vendorLogo + ", highlightMessages=" + this.highlightMessages + ", topRatedSentimentV2=" + this.topRatedSentimentV2 + ")";
    }
}
