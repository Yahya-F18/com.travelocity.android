package sy;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import io.ably.lib.transport.Defaults;
import java.util.List;
import ke.UisPrimeClientSideAnalytics;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.EnumC50299rk;
import md0.y13;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingCardShoppingButton;
import p497oy.LodgingEnrichedMessage;

/* compiled from: RatePlan.kt */
@Metadata(m122959d1 = {"\u0000\u008e\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b;\b\u0086\b\u0018\u00002\u00020\u0001:\u0015?EH<Q[C9K;JU8:L=X5P7NBç\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t\u0012\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\t\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\t\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\b\u0010\"\u001a\u0004\u0018\u00010!\u0012\b\u0010$\u001a\u0004\u0018\u00010#\u0012\b\u0010&\u001a\u0004\u0018\u00010%\u0012\u0006\u0010(\u001a\u00020'¢\u0006\u0004\b)\u0010*J\u0010\u0010+\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b+\u0010,J\u0010\u0010.\u001a\u00020-HÖ\u0001¢\u0006\u0004\b.\u0010/J\u001a\u00103\u001a\u0002022\b\u00101\u001a\u0004\u0018\u000100HÖ\u0003¢\u0006\u0004\b3\u00104R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b7\u0010,R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b8\u00106\u001a\u0004\b9\u0010,R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b:\u00106\u001a\u0004\b;\u0010,R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b<\u00106\u001a\u0004\b8\u0010,R\"\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b=\u0010>\u0012\u0004\bA\u0010B\u001a\u0004\b?\u0010@R\u001f\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\bE\u0010FR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b9\u0010G\u001a\u0004\bH\u0010IR\u001f\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\bJ\u0010D\u001a\u0004\bC\u0010FR\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\t8\u0006¢\u0006\f\n\u0004\bK\u0010D\u001a\u0004\bL\u0010FR\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0006¢\u0006\f\n\u0004\b;\u0010M\u001a\u0004\bN\u0010OR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\bP\u00106\u001a\u0004\b5\u0010,R\"\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bQ\u0010R\u0012\u0004\bT\u0010B\u001a\u0004\bJ\u0010SR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\bU\u0010V\u001a\u0004\bK\u0010WR\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00190\t8\u0006¢\u0006\f\n\u0004\bL\u0010D\u001a\u0004\bQ\u0010FR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006¢\u0006\f\n\u0004\bX\u0010Y\u001a\u0004\bU\u0010ZR\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\b[\u0010\\\u001a\u0004\bP\u0010]R\"\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bN\u0010^\u0012\u0004\b`\u0010B\u001a\u0004\bX\u0010_R\"\u0010\"\u001a\u0004\u0018\u00010!8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b7\u0010a\u0012\u0004\bc\u0010B\u001a\u0004\b:\u0010bR\u0019\u0010$\u001a\u0004\u0018\u00010#8\u0006¢\u0006\f\n\u0004\bd\u0010e\u001a\u0004\b<\u0010fR\u0019\u0010&\u001a\u0004\u0018\u00010%8\u0006¢\u0006\f\n\u0004\bg\u0010h\u001a\u0004\b[\u0010iR\u0017\u0010(\u001a\u00020'8\u0006¢\u0006\f\n\u0004\bj\u0010k\u001a\u0004\b=\u0010l¨\u0006m"}, m122960d2 = {"Lsy/qt;", "Lma/m0;", "", "__typename", "id", "name", "description", "Lsy/qt$b;", "badge", "", "Lsy/qt$a;", Constants.HOTEL_FILTER_AMENITIES_KEY, "Lsy/qt$c;", "clientSideAnalytics", "Lsy/qt$g;", "highlightedMessages", "Lsy/qt$o;", "priceDetails", "Lsy/qt$s;", "standardBadge", "confidenceMessage", "Lsy/qt$i;", "loyaltyMessage", "Lsy/qt$j;", "loyaltyMessages", "Lsy/qt$l;", "paymentPolicy", "Lsy/qt$m;", "paymentReassuranceMessage", "Lsy/qt$k;", "offerNotifications", "Lsy/qt$p;", "reserveCallToAction", "Lsy/qt$e;", "etpDialogTopMessage", "Lsy/qt$f;", "etpPresentedEvent", "Lsy/qt$q;", "shoppingButton", "Lsy/f3;", "freeCancellation", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lsy/qt$b;Ljava/util/List;Lsy/qt$c;Ljava/util/List;Ljava/util/List;Lsy/qt$s;Ljava/lang/String;Lsy/qt$i;Lsy/qt$j;Ljava/util/List;Lsy/qt$m;Lsy/qt$k;Lsy/qt$p;Lsy/qt$e;Lsy/qt$f;Lsy/qt$q;Lsy/f3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "u", "e", "j", PhoneLaunchActivity.TAG, "m", "g", "h", "Lsy/qt$b;", "b", "()Lsy/qt$b;", "getBadge$annotations", "()V", "i", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "Lsy/qt$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lsy/qt$c;", "k", "l", "q", "Lsy/qt$s;", "t", "()Lsy/qt$s;", "n", "o", "Lsy/qt$i;", "()Lsy/qt$i;", "getLoyaltyMessage$annotations", "p", "Lsy/qt$j;", "()Lsy/qt$j;", "r", "Lsy/qt$m;", "()Lsy/qt$m;", "s", "Lsy/qt$k;", "()Lsy/qt$k;", "Lsy/qt$p;", "()Lsy/qt$p;", "getReserveCallToAction$annotations", "Lsy/qt$e;", "()Lsy/qt$e;", "getEtpDialogTopMessage$annotations", Defaults.ABLY_VERSION_PARAM, "Lsy/qt$f;", "()Lsy/qt$f;", "w", "Lsy/qt$q;", "()Lsy/qt$q;", "x", "Lsy/f3;", "()Lsy/f3;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.qt, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class RatePlan implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String id;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final String name;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String description;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final Badge badge;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final List<Amenity> amenities;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final ClientSideAnalytics clientSideAnalytics;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final List<HighlightedMessage> highlightedMessages;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<PriceDetail> priceDetails;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final StandardBadge standardBadge;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final String confidenceMessage;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final LoyaltyMessage loyaltyMessage;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final LoyaltyMessages loyaltyMessages;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<PaymentPolicy> paymentPolicy;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    public final PaymentReassuranceMessage1 paymentReassuranceMessage;

    /* renamed from: s, reason: from kotlin metadata and from toString */
    public final OfferNotifications offerNotifications;

    /* renamed from: t, reason: from kotlin metadata and from toString */
    public final ReserveCallToAction reserveCallToAction;

    /* renamed from: u, reason: from kotlin metadata and from toString */
    public final EtpDialogTopMessage etpDialogTopMessage;

    /* renamed from: v, reason: from kotlin metadata and from toString */
    public final EtpPresentedEvent etpPresentedEvent;

    /* renamed from: w, reason: from kotlin metadata and from toString */
    public final ShoppingButton shoppingButton;

    /* renamed from: x, reason: from kotlin metadata and from toString */
    @NotNull
    public final FreeCancellation freeCancellation;

    /* compiled from: RatePlan.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\fR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0015\u001a\u0004\b\u0019\u0010\fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u001c¨\u0006\u001d"}, m122960d2 = {"Lsy/qt$a;", "", "", "additionalInformation", "Lmd0/rk;", "category", "description", "Lsy/qt$h;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lmd0/rk;Ljava/lang/String;Lsy/qt$h;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lmd0/rk;", "()Lmd0/rk;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lsy/qt$h;", "()Lsy/qt$h;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.qt$a, reason: from toString */
    public static final /* data */ class Amenity {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String additionalInformation;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EnumC50299rk category;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String description;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final Icon icon;

        public Amenity(String str, EnumC50299rk enumC50299rk, String str2, Icon icon) {
            this.additionalInformation = str;
            this.category = enumC50299rk;
            this.description = str2;
            this.icon = icon;
        }

        /* renamed from: a, reason: from getter */
        public final String getAdditionalInformation() {
            return this.additionalInformation;
        }

        /* renamed from: b, reason: from getter */
        public final EnumC50299rk getCategory() {
            return this.category;
        }

        /* renamed from: c, reason: from getter */
        public final String getDescription() {
            return this.description;
        }

        /* renamed from: d, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Amenity)) {
                return false;
            }
            Amenity amenity = (Amenity) other;
            return Intrinsics.m123810e(this.additionalInformation, amenity.additionalInformation) && this.category == amenity.category && Intrinsics.m123810e(this.description, amenity.description) && Intrinsics.m123810e(this.icon, amenity.icon);
        }

        public int hashCode() {
            String str = this.additionalInformation;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            EnumC50299rk enumC50299rk = this.category;
            int iHashCode2 = (iHashCode + (enumC50299rk == null ? 0 : enumC50299rk.hashCode())) * 31;
            String str2 = this.description;
            int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
            Icon icon = this.icon;
            return iHashCode3 + (icon != null ? icon.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Amenity(additionalInformation=" + this.additionalInformation + ", category=" + this.category + ", description=" + this.description + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: RatePlan.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/qt$b;", "", "", "__typename", "Loy/s;", "badge", "<init>", "(Ljava/lang/String;Loy/s;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/s;", "()Loy/s;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.qt$b, reason: from toString */
    public static final /* data */ class Badge {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final p497oy.Badge badge;

        public Badge(@NotNull String __typename, @NotNull p497oy.Badge badge) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(badge, "badge");
            this.__typename = __typename;
            this.badge = badge;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final p497oy.Badge getBadge() {
            return this.badge;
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
            if (!(other instanceof Badge)) {
                return false;
            }
            Badge badge = (Badge) other;
            return Intrinsics.m123810e(this.__typename, badge.__typename) && Intrinsics.m123810e(this.badge, badge.badge);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.badge.hashCode();
        }

        @NotNull
        public String toString() {
            return "Badge(__typename=" + this.__typename + ", badge=" + this.badge + ")";
        }
    }

    /* compiled from: RatePlan.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/qt$c;", "", "", "__typename", "Lke/m4;", "uisPrimeClientSideAnalytics", "<init>", "(Ljava/lang/String;Lke/m4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/m4;", "()Lke/m4;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.qt$c, reason: from toString */
    public static final /* data */ class ClientSideAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics;

        public ClientSideAnalytics(@NotNull String __typename, @NotNull UisPrimeClientSideAnalytics uisPrimeClientSideAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uisPrimeClientSideAnalytics, "uisPrimeClientSideAnalytics");
            this.__typename = __typename;
            this.uisPrimeClientSideAnalytics = uisPrimeClientSideAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UisPrimeClientSideAnalytics getUisPrimeClientSideAnalytics() {
            return this.uisPrimeClientSideAnalytics;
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
            if (!(other instanceof ClientSideAnalytics)) {
                return false;
            }
            ClientSideAnalytics clientSideAnalytics = (ClientSideAnalytics) other;
            return Intrinsics.m123810e(this.__typename, clientSideAnalytics.__typename) && Intrinsics.m123810e(this.uisPrimeClientSideAnalytics, clientSideAnalytics.uisPrimeClientSideAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uisPrimeClientSideAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ClientSideAnalytics(__typename=" + this.__typename + ", uisPrimeClientSideAnalytics=" + this.uisPrimeClientSideAnalytics + ")";
        }
    }

    /* compiled from: RatePlan.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/qt$d;", "", "", "__typename", "Lsy/jm;", "propertyPaymentPolicyDescriptions", "<init>", "(Ljava/lang/String;Lsy/jm;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/jm;", "()Lsy/jm;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.qt$d, reason: from toString */
    public static final /* data */ class DescriptionsV2 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyPaymentPolicyDescriptions propertyPaymentPolicyDescriptions;

        public DescriptionsV2(@NotNull String __typename, @NotNull PropertyPaymentPolicyDescriptions propertyPaymentPolicyDescriptions) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertyPaymentPolicyDescriptions, "propertyPaymentPolicyDescriptions");
            this.__typename = __typename;
            this.propertyPaymentPolicyDescriptions = propertyPaymentPolicyDescriptions;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertyPaymentPolicyDescriptions getPropertyPaymentPolicyDescriptions() {
            return this.propertyPaymentPolicyDescriptions;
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
            if (!(other instanceof DescriptionsV2)) {
                return false;
            }
            DescriptionsV2 descriptionsV2 = (DescriptionsV2) other;
            return Intrinsics.m123810e(this.__typename, descriptionsV2.__typename) && Intrinsics.m123810e(this.propertyPaymentPolicyDescriptions, descriptionsV2.propertyPaymentPolicyDescriptions);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.propertyPaymentPolicyDescriptions.hashCode();
        }

        @NotNull
        public String toString() {
            return "DescriptionsV2(__typename=" + this.__typename + ", propertyPaymentPolicyDescriptions=" + this.propertyPaymentPolicyDescriptions + ")";
        }
    }

    /* compiled from: RatePlan.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000f\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u0012\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0013\u0010\u000bR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0017\u0010\u0018\u0012\u0004\b\u001b\u0010\u0016\u001a\u0004\b\u0019\u0010\u001aR\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0019\u0010\u001c\u0012\u0004\b\u001e\u0010\u0016\u001a\u0004\b\u0017\u0010\u001d¨\u0006\u001f"}, m122960d2 = {"Lsy/qt$e;", "", "", ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "Lsy/qt$u;", "title", "Lsy/qt$t;", NotificationMessage.NOTIF_KEY_SUB_TITLE, "<init>", "(Ljava/lang/String;Lsy/qt$u;Lsy/qt$t;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getAccessibilityLabel$annotations", "()V", "b", "Lsy/qt$u;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lsy/qt$u;", "getTitle$annotations", "Lsy/qt$t;", "()Lsy/qt$t;", "getSubtitle$annotations", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.qt$e, reason: from toString */
    public static final /* data */ class EtpDialogTopMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String accessibilityLabel;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Title title;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Subtitle subtitle;

        public EtpDialogTopMessage(String str, Title title, Subtitle subtitle) {
            this.accessibilityLabel = str;
            this.title = title;
            this.subtitle = subtitle;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibilityLabel() {
            return this.accessibilityLabel;
        }

        /* renamed from: b, reason: from getter */
        public final Subtitle getSubtitle() {
            return this.subtitle;
        }

        /* renamed from: c, reason: from getter */
        public final Title getTitle() {
            return this.title;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EtpDialogTopMessage)) {
                return false;
            }
            EtpDialogTopMessage etpDialogTopMessage = (EtpDialogTopMessage) other;
            return Intrinsics.m123810e(this.accessibilityLabel, etpDialogTopMessage.accessibilityLabel) && Intrinsics.m123810e(this.title, etpDialogTopMessage.title) && Intrinsics.m123810e(this.subtitle, etpDialogTopMessage.subtitle);
        }

        public int hashCode() {
            String str = this.accessibilityLabel;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Title title = this.title;
            int iHashCode2 = (iHashCode + (title == null ? 0 : title.hashCode())) * 31;
            Subtitle subtitle = this.subtitle;
            return iHashCode2 + (subtitle != null ? subtitle.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "EtpDialogTopMessage(accessibilityLabel=" + this.accessibilityLabel + ", title=" + this.title + ", subtitle=" + this.subtitle + ")";
        }
    }

    /* compiled from: RatePlan.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lsy/qt$f;", "", "", "eventName", "payload", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.qt$f, reason: from toString */
    public static final /* data */ class EtpPresentedEvent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String eventName;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String payload;

        public EtpPresentedEvent(@NotNull String eventName, @NotNull String payload) {
            Intrinsics.checkNotNullParameter(eventName, "eventName");
            Intrinsics.checkNotNullParameter(payload, "payload");
            this.eventName = eventName;
            this.payload = payload;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getEventName() {
            return this.eventName;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getPayload() {
            return this.payload;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof EtpPresentedEvent)) {
                return false;
            }
            EtpPresentedEvent etpPresentedEvent = (EtpPresentedEvent) other;
            return Intrinsics.m123810e(this.eventName, etpPresentedEvent.eventName) && Intrinsics.m123810e(this.payload, etpPresentedEvent.payload);
        }

        public int hashCode() {
            return (this.eventName.hashCode() * 31) + this.payload.hashCode();
        }

        @NotNull
        public String toString() {
            return "EtpPresentedEvent(eventName=" + this.eventName + ", payload=" + this.payload + ")";
        }
    }

    /* compiled from: RatePlan.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/qt$g;", "", "", "__typename", "Lsy/k7;", "lodgingPlainDialog", "<init>", "(Ljava/lang/String;Lsy/k7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/k7;", "()Lsy/k7;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.qt$g, reason: from toString */
    public static final /* data */ class HighlightedMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final LodgingPlainDialog lodgingPlainDialog;

        public HighlightedMessage(@NotNull String __typename, LodgingPlainDialog lodgingPlainDialog) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.lodgingPlainDialog = lodgingPlainDialog;
        }

        /* renamed from: a, reason: from getter */
        public final LodgingPlainDialog getLodgingPlainDialog() {
            return this.lodgingPlainDialog;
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
            if (!(other instanceof HighlightedMessage)) {
                return false;
            }
            HighlightedMessage highlightedMessage = (HighlightedMessage) other;
            return Intrinsics.m123810e(this.__typename, highlightedMessage.__typename) && Intrinsics.m123810e(this.lodgingPlainDialog, highlightedMessage.lodgingPlainDialog);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            LodgingPlainDialog lodgingPlainDialog = this.lodgingPlainDialog;
            return iHashCode + (lodgingPlainDialog == null ? 0 : lodgingPlainDialog.hashCode());
        }

        @NotNull
        public String toString() {
            return "HighlightedMessage(__typename=" + this.__typename + ", lodgingPlainDialog=" + this.lodgingPlainDialog + ")";
        }
    }

    /* compiled from: RatePlan.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/qt$h;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.qt$h, reason: from toString */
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

    /* compiled from: RatePlan.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/qt$i;", "", "", "__typename", "Loy/n7;", "lodgingEnrichedMessage", "<init>", "(Ljava/lang/String;Loy/n7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/n7;", "()Loy/n7;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.qt$i, reason: from toString */
    public static final /* data */ class LoyaltyMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingEnrichedMessage lodgingEnrichedMessage;

        public LoyaltyMessage(@NotNull String __typename, @NotNull LodgingEnrichedMessage lodgingEnrichedMessage) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingEnrichedMessage, "lodgingEnrichedMessage");
            this.__typename = __typename;
            this.lodgingEnrichedMessage = lodgingEnrichedMessage;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingEnrichedMessage getLodgingEnrichedMessage() {
            return this.lodgingEnrichedMessage;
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
            if (!(other instanceof LoyaltyMessage)) {
                return false;
            }
            LoyaltyMessage loyaltyMessage = (LoyaltyMessage) other;
            return Intrinsics.m123810e(this.__typename, loyaltyMessage.__typename) && Intrinsics.m123810e(this.lodgingEnrichedMessage, loyaltyMessage.lodgingEnrichedMessage);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingEnrichedMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "LoyaltyMessage(__typename=" + this.__typename + ", lodgingEnrichedMessage=" + this.lodgingEnrichedMessage + ")";
        }
    }

    /* compiled from: RatePlan.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/qt$j;", "", "", "__typename", "Lsy/m9;", "loyaltyMessages", "<init>", "(Ljava/lang/String;Lsy/m9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/m9;", "()Lsy/m9;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.qt$j, reason: from toString */
    public static final /* data */ class LoyaltyMessages {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final sy.LoyaltyMessages loyaltyMessages;

        public LoyaltyMessages(@NotNull String __typename, @NotNull sy.LoyaltyMessages loyaltyMessages) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(loyaltyMessages, "loyaltyMessages");
            this.__typename = __typename;
            this.loyaltyMessages = loyaltyMessages;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final sy.LoyaltyMessages getLoyaltyMessages() {
            return this.loyaltyMessages;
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
            if (!(other instanceof LoyaltyMessages)) {
                return false;
            }
            LoyaltyMessages loyaltyMessages = (LoyaltyMessages) other;
            return Intrinsics.m123810e(this.__typename, loyaltyMessages.__typename) && Intrinsics.m123810e(this.loyaltyMessages, loyaltyMessages.loyaltyMessages);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.loyaltyMessages.hashCode();
        }

        @NotNull
        public String toString() {
            return "LoyaltyMessages(__typename=" + this.__typename + ", loyaltyMessages=" + this.loyaltyMessages + ")";
        }
    }

    /* compiled from: RatePlan.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/qt$k;", "", "", "__typename", "Lsy/hc;", "offerNotifications", "<init>", "(Ljava/lang/String;Lsy/hc;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/hc;", "()Lsy/hc;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.qt$k, reason: from toString */
    public static final /* data */ class OfferNotifications {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final sy.OfferNotifications offerNotifications;

        public OfferNotifications(@NotNull String __typename, @NotNull sy.OfferNotifications offerNotifications) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(offerNotifications, "offerNotifications");
            this.__typename = __typename;
            this.offerNotifications = offerNotifications;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final sy.OfferNotifications getOfferNotifications() {
            return this.offerNotifications;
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
            if (!(other instanceof OfferNotifications)) {
                return false;
            }
            OfferNotifications offerNotifications = (OfferNotifications) other;
            return Intrinsics.m123810e(this.__typename, offerNotifications.__typename) && Intrinsics.m123810e(this.offerNotifications, offerNotifications.offerNotifications);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.offerNotifications.hashCode();
        }

        @NotNull
        public String toString() {
            return "OfferNotifications(__typename=" + this.__typename + ", offerNotifications=" + this.offerNotifications + ")";
        }
    }

    /* compiled from: RatePlan.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0004HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u000eR\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0016\u0010\u001eR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001f\u001a\u0004\b\u001c\u0010 ¨\u0006!"}, m122960d2 = {"Lsy/qt$l;", "", "Lmd0/y13;", Constants.HOTEL_FILTER_PAYMENT_TYPE_KEY, "", "heading", "", "Lsy/qt$d;", "descriptionsV2", "Lsy/qt$n;", "paymentReassuranceMessage", "<init>", "(Lmd0/y13;Ljava/lang/String;Ljava/util/List;Lsy/qt$n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/y13;", "d", "()Lmd0/y13;", "b", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "Lsy/qt$n;", "()Lsy/qt$n;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.qt$l, reason: from toString */
    public static final /* data */ class PaymentPolicy {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final y13 paymentType;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String heading;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<DescriptionsV2> descriptionsV2;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final PaymentReassuranceMessage paymentReassuranceMessage;

        public PaymentPolicy(@NotNull y13 paymentType, @NotNull String heading, @NotNull List<DescriptionsV2> descriptionsV2, PaymentReassuranceMessage paymentReassuranceMessage) {
            Intrinsics.checkNotNullParameter(paymentType, "paymentType");
            Intrinsics.checkNotNullParameter(heading, "heading");
            Intrinsics.checkNotNullParameter(descriptionsV2, "descriptionsV2");
            this.paymentType = paymentType;
            this.heading = heading;
            this.descriptionsV2 = descriptionsV2;
            this.paymentReassuranceMessage = paymentReassuranceMessage;
        }

        @NotNull
        /* renamed from: a */
        public final List<DescriptionsV2> m221678a() {
            return this.descriptionsV2;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getHeading() {
            return this.heading;
        }

        /* renamed from: c, reason: from getter */
        public final PaymentReassuranceMessage getPaymentReassuranceMessage() {
            return this.paymentReassuranceMessage;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final y13 getPaymentType() {
            return this.paymentType;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PaymentPolicy)) {
                return false;
            }
            PaymentPolicy paymentPolicy = (PaymentPolicy) other;
            return this.paymentType == paymentPolicy.paymentType && Intrinsics.m123810e(this.heading, paymentPolicy.heading) && Intrinsics.m123810e(this.descriptionsV2, paymentPolicy.descriptionsV2) && Intrinsics.m123810e(this.paymentReassuranceMessage, paymentPolicy.paymentReassuranceMessage);
        }

        public int hashCode() {
            int iHashCode = ((((this.paymentType.hashCode() * 31) + this.heading.hashCode()) * 31) + this.descriptionsV2.hashCode()) * 31;
            PaymentReassuranceMessage paymentReassuranceMessage = this.paymentReassuranceMessage;
            return iHashCode + (paymentReassuranceMessage == null ? 0 : paymentReassuranceMessage.hashCode());
        }

        @NotNull
        public String toString() {
            return "PaymentPolicy(paymentType=" + this.paymentType + ", heading=" + this.heading + ", descriptionsV2=" + this.descriptionsV2 + ", paymentReassuranceMessage=" + this.paymentReassuranceMessage + ")";
        }
    }

    /* compiled from: RatePlan.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/qt$m;", "", "", "__typename", "Loy/n7;", "lodgingEnrichedMessage", "<init>", "(Ljava/lang/String;Loy/n7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/n7;", "()Loy/n7;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.qt$m, reason: from toString */
    public static final /* data */ class PaymentReassuranceMessage1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingEnrichedMessage lodgingEnrichedMessage;

        public PaymentReassuranceMessage1(@NotNull String __typename, @NotNull LodgingEnrichedMessage lodgingEnrichedMessage) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingEnrichedMessage, "lodgingEnrichedMessage");
            this.__typename = __typename;
            this.lodgingEnrichedMessage = lodgingEnrichedMessage;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingEnrichedMessage getLodgingEnrichedMessage() {
            return this.lodgingEnrichedMessage;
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
            if (!(other instanceof PaymentReassuranceMessage1)) {
                return false;
            }
            PaymentReassuranceMessage1 paymentReassuranceMessage1 = (PaymentReassuranceMessage1) other;
            return Intrinsics.m123810e(this.__typename, paymentReassuranceMessage1.__typename) && Intrinsics.m123810e(this.lodgingEnrichedMessage, paymentReassuranceMessage1.lodgingEnrichedMessage);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingEnrichedMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "PaymentReassuranceMessage1(__typename=" + this.__typename + ", lodgingEnrichedMessage=" + this.lodgingEnrichedMessage + ")";
        }
    }

    /* compiled from: RatePlan.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/qt$n;", "", "", "__typename", "Loy/n7;", "lodgingEnrichedMessage", "<init>", "(Ljava/lang/String;Loy/n7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/n7;", "()Loy/n7;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.qt$n, reason: from toString */
    public static final /* data */ class PaymentReassuranceMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingEnrichedMessage lodgingEnrichedMessage;

        public PaymentReassuranceMessage(@NotNull String __typename, @NotNull LodgingEnrichedMessage lodgingEnrichedMessage) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingEnrichedMessage, "lodgingEnrichedMessage");
            this.__typename = __typename;
            this.lodgingEnrichedMessage = lodgingEnrichedMessage;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingEnrichedMessage getLodgingEnrichedMessage() {
            return this.lodgingEnrichedMessage;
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
            if (!(other instanceof PaymentReassuranceMessage)) {
                return false;
            }
            PaymentReassuranceMessage paymentReassuranceMessage = (PaymentReassuranceMessage) other;
            return Intrinsics.m123810e(this.__typename, paymentReassuranceMessage.__typename) && Intrinsics.m123810e(this.lodgingEnrichedMessage, paymentReassuranceMessage.lodgingEnrichedMessage);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingEnrichedMessage.hashCode();
        }

        @NotNull
        public String toString() {
            return "PaymentReassuranceMessage(__typename=" + this.__typename + ", lodgingEnrichedMessage=" + this.lodgingEnrichedMessage + ")";
        }
    }

    /* compiled from: RatePlan.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/qt$o;", "", "", "__typename", "Lsy/ca;", "offer", "<init>", "(Ljava/lang/String;Lsy/ca;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/ca;", "()Lsy/ca;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.qt$o, reason: from toString */
    public static final /* data */ class PriceDetail {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Offer offer;

        public PriceDetail(@NotNull String __typename, @NotNull Offer offer) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(offer, "offer");
            this.__typename = __typename;
            this.offer = offer;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Offer getOffer() {
            return this.offer;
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
            if (!(other instanceof PriceDetail)) {
                return false;
            }
            PriceDetail priceDetail = (PriceDetail) other;
            return Intrinsics.m123810e(this.__typename, priceDetail.__typename) && Intrinsics.m123810e(this.offer, priceDetail.offer);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.offer.hashCode();
        }

        @NotNull
        public String toString() {
            return "PriceDetail(__typename=" + this.__typename + ", offer=" + this.offer + ")";
        }
    }

    /* compiled from: RatePlan.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B-\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001dR\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u001e\u001a\u0004\b\u0015\u0010\u001f¨\u0006 "}, m122960d2 = {"Lsy/qt$p;", "", "", "__typename", "Lsy/x2;", "etpDialog", "Lsy/o6;", "lodgingForm", "Lsy/k2;", "datelessCheckAvailability", "<init>", "(Ljava/lang/String;Lsy/x2;Lsy/o6;Lsy/k2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Lsy/x2;", "()Lsy/x2;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lsy/o6;", "()Lsy/o6;", "Lsy/k2;", "()Lsy/k2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.qt$p, reason: from toString */
    public static final /* data */ class ReserveCallToAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EtpDialog etpDialog;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final LodgingForm lodgingForm;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final DatelessCheckAvailability datelessCheckAvailability;

        public ReserveCallToAction(@NotNull String __typename, EtpDialog etpDialog, LodgingForm lodgingForm, DatelessCheckAvailability datelessCheckAvailability) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.etpDialog = etpDialog;
            this.lodgingForm = lodgingForm;
            this.datelessCheckAvailability = datelessCheckAvailability;
        }

        /* renamed from: a, reason: from getter */
        public final DatelessCheckAvailability getDatelessCheckAvailability() {
            return this.datelessCheckAvailability;
        }

        /* renamed from: b, reason: from getter */
        public final EtpDialog getEtpDialog() {
            return this.etpDialog;
        }

        /* renamed from: c, reason: from getter */
        public final LodgingForm getLodgingForm() {
            return this.lodgingForm;
        }

        @NotNull
        /* renamed from: d, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ReserveCallToAction)) {
                return false;
            }
            ReserveCallToAction reserveCallToAction = (ReserveCallToAction) other;
            return Intrinsics.m123810e(this.__typename, reserveCallToAction.__typename) && Intrinsics.m123810e(this.etpDialog, reserveCallToAction.etpDialog) && Intrinsics.m123810e(this.lodgingForm, reserveCallToAction.lodgingForm) && Intrinsics.m123810e(this.datelessCheckAvailability, reserveCallToAction.datelessCheckAvailability);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EtpDialog etpDialog = this.etpDialog;
            int iHashCode2 = (iHashCode + (etpDialog == null ? 0 : etpDialog.hashCode())) * 31;
            LodgingForm lodgingForm = this.lodgingForm;
            int iHashCode3 = (iHashCode2 + (lodgingForm == null ? 0 : lodgingForm.hashCode())) * 31;
            DatelessCheckAvailability datelessCheckAvailability = this.datelessCheckAvailability;
            return iHashCode3 + (datelessCheckAvailability != null ? datelessCheckAvailability.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "ReserveCallToAction(__typename=" + this.__typename + ", etpDialog=" + this.etpDialog + ", lodgingForm=" + this.lodgingForm + ", datelessCheckAvailability=" + this.datelessCheckAvailability + ")";
        }
    }

    /* compiled from: RatePlan.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/qt$q;", "", "", "__typename", "Loy/y6;", "lodgingCardShoppingButton", "<init>", "(Ljava/lang/String;Loy/y6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/y6;", "()Loy/y6;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.qt$q, reason: from toString */
    public static final /* data */ class ShoppingButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingCardShoppingButton lodgingCardShoppingButton;

        public ShoppingButton(@NotNull String __typename, @NotNull LodgingCardShoppingButton lodgingCardShoppingButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingCardShoppingButton, "lodgingCardShoppingButton");
            this.__typename = __typename;
            this.lodgingCardShoppingButton = lodgingCardShoppingButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingCardShoppingButton getLodgingCardShoppingButton() {
            return this.lodgingCardShoppingButton;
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
            if (!(other instanceof ShoppingButton)) {
                return false;
            }
            ShoppingButton shoppingButton = (ShoppingButton) other;
            return Intrinsics.m123810e(this.__typename, shoppingButton.__typename) && Intrinsics.m123810e(this.lodgingCardShoppingButton, shoppingButton.lodgingCardShoppingButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingCardShoppingButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "ShoppingButton(__typename=" + this.__typename + ", lodgingCardShoppingButton=" + this.lodgingCardShoppingButton + ")";
        }
    }

    /* compiled from: RatePlan.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0012\u0010\bR\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0010\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lsy/qt$r;", "", "", "theme", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.qt$r, reason: from toString */
    public static final /* data */ class StandardBadge1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String theme;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final String text;

        public StandardBadge1(String str, String str2) {
            this.theme = str;
            this.text = str2;
        }

        /* renamed from: a, reason: from getter */
        public final String getText() {
            return this.text;
        }

        /* renamed from: b, reason: from getter */
        public final String getTheme() {
            return this.theme;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof StandardBadge1)) {
                return false;
            }
            StandardBadge1 standardBadge1 = (StandardBadge1) other;
            return Intrinsics.m123810e(this.theme, standardBadge1.theme) && Intrinsics.m123810e(this.text, standardBadge1.text);
        }

        public int hashCode() {
            String str = this.theme;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            String str2 = this.text;
            return iHashCode + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "StandardBadge1(theme=" + this.theme + ", text=" + this.text + ")";
        }
    }

    /* compiled from: RatePlan.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lsy/qt$s;", "", "Lsy/qt$r;", "standardBadge", "<init>", "(Lsy/qt$r;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsy/qt$r;", "()Lsy/qt$r;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.qt$s, reason: from toString */
    public static final /* data */ class StandardBadge {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final StandardBadge1 standardBadge;

        public StandardBadge(@NotNull StandardBadge1 standardBadge) {
            Intrinsics.checkNotNullParameter(standardBadge, "standardBadge");
            this.standardBadge = standardBadge;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final StandardBadge1 getStandardBadge() {
            return this.standardBadge;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof StandardBadge) && Intrinsics.m123810e(this.standardBadge, ((StandardBadge) other).standardBadge);
        }

        public int hashCode() {
            return this.standardBadge.hashCode();
        }

        @NotNull
        public String toString() {
            return "StandardBadge(standardBadge=" + this.standardBadge + ")";
        }
    }

    /* compiled from: RatePlan.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0013"}, m122960d2 = {"Lsy/qt$t;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getText$annotations", "()V", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.qt$t, reason: from toString */
    public static final /* data */ class Subtitle {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String text;

        public Subtitle(String str) {
            this.text = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Subtitle) && Intrinsics.m123810e(this.text, ((Subtitle) other).text);
        }

        public int hashCode() {
            String str = this.text;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "Subtitle(text=" + this.text + ")";
        }
    }

    /* compiled from: RatePlan.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\"\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u000f\u0010\u0010\u0012\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0013"}, m122960d2 = {"Lsy/qt$u;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "getText$annotations", "()V", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.qt$u, reason: from toString */
    public static final /* data */ class Title {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String text;

        public Title(String str) {
            this.text = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Title) && Intrinsics.m123810e(this.text, ((Title) other).text);
        }

        public int hashCode() {
            String str = this.text;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "Title(text=" + this.text + ")";
        }
    }

    public RatePlan(@NotNull String __typename, @NotNull String id4, String str, String str2, Badge badge, List<Amenity> list, ClientSideAnalytics clientSideAnalytics, List<HighlightedMessage> list2, @NotNull List<PriceDetail> priceDetails, StandardBadge standardBadge, String str3, LoyaltyMessage loyaltyMessage, LoyaltyMessages loyaltyMessages, @NotNull List<PaymentPolicy> paymentPolicy, PaymentReassuranceMessage1 paymentReassuranceMessage1, OfferNotifications offerNotifications, ReserveCallToAction reserveCallToAction, EtpDialogTopMessage etpDialogTopMessage, EtpPresentedEvent etpPresentedEvent, ShoppingButton shoppingButton, @NotNull FreeCancellation freeCancellation) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(priceDetails, "priceDetails");
        Intrinsics.checkNotNullParameter(paymentPolicy, "paymentPolicy");
        Intrinsics.checkNotNullParameter(freeCancellation, "freeCancellation");
        this.__typename = __typename;
        this.id = id4;
        this.name = str;
        this.description = str2;
        this.badge = badge;
        this.amenities = list;
        this.clientSideAnalytics = clientSideAnalytics;
        this.highlightedMessages = list2;
        this.priceDetails = priceDetails;
        this.standardBadge = standardBadge;
        this.confidenceMessage = str3;
        this.loyaltyMessage = loyaltyMessage;
        this.loyaltyMessages = loyaltyMessages;
        this.paymentPolicy = paymentPolicy;
        this.paymentReassuranceMessage = paymentReassuranceMessage1;
        this.offerNotifications = offerNotifications;
        this.reserveCallToAction = reserveCallToAction;
        this.etpDialogTopMessage = etpDialogTopMessage;
        this.etpPresentedEvent = etpPresentedEvent;
        this.shoppingButton = shoppingButton;
        this.freeCancellation = freeCancellation;
    }

    /* renamed from: a */
    public final List<Amenity> m221632a() {
        return this.amenities;
    }

    /* renamed from: b, reason: from getter */
    public final Badge getBadge() {
        return this.badge;
    }

    /* renamed from: c, reason: from getter */
    public final ClientSideAnalytics getClientSideAnalytics() {
        return this.clientSideAnalytics;
    }

    /* renamed from: d, reason: from getter */
    public final String getConfidenceMessage() {
        return this.confidenceMessage;
    }

    /* renamed from: e, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RatePlan)) {
            return false;
        }
        RatePlan ratePlan = (RatePlan) other;
        return Intrinsics.m123810e(this.__typename, ratePlan.__typename) && Intrinsics.m123810e(this.id, ratePlan.id) && Intrinsics.m123810e(this.name, ratePlan.name) && Intrinsics.m123810e(this.description, ratePlan.description) && Intrinsics.m123810e(this.badge, ratePlan.badge) && Intrinsics.m123810e(this.amenities, ratePlan.amenities) && Intrinsics.m123810e(this.clientSideAnalytics, ratePlan.clientSideAnalytics) && Intrinsics.m123810e(this.highlightedMessages, ratePlan.highlightedMessages) && Intrinsics.m123810e(this.priceDetails, ratePlan.priceDetails) && Intrinsics.m123810e(this.standardBadge, ratePlan.standardBadge) && Intrinsics.m123810e(this.confidenceMessage, ratePlan.confidenceMessage) && Intrinsics.m123810e(this.loyaltyMessage, ratePlan.loyaltyMessage) && Intrinsics.m123810e(this.loyaltyMessages, ratePlan.loyaltyMessages) && Intrinsics.m123810e(this.paymentPolicy, ratePlan.paymentPolicy) && Intrinsics.m123810e(this.paymentReassuranceMessage, ratePlan.paymentReassuranceMessage) && Intrinsics.m123810e(this.offerNotifications, ratePlan.offerNotifications) && Intrinsics.m123810e(this.reserveCallToAction, ratePlan.reserveCallToAction) && Intrinsics.m123810e(this.etpDialogTopMessage, ratePlan.etpDialogTopMessage) && Intrinsics.m123810e(this.etpPresentedEvent, ratePlan.etpPresentedEvent) && Intrinsics.m123810e(this.shoppingButton, ratePlan.shoppingButton) && Intrinsics.m123810e(this.freeCancellation, ratePlan.freeCancellation);
    }

    /* renamed from: f, reason: from getter */
    public final EtpDialogTopMessage getEtpDialogTopMessage() {
        return this.etpDialogTopMessage;
    }

    /* renamed from: g, reason: from getter */
    public final EtpPresentedEvent getEtpPresentedEvent() {
        return this.etpPresentedEvent;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final FreeCancellation getFreeCancellation() {
        return this.freeCancellation;
    }

    public int hashCode() {
        int iHashCode = ((this.__typename.hashCode() * 31) + this.id.hashCode()) * 31;
        String str = this.name;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.description;
        int iHashCode3 = (iHashCode2 + (str2 == null ? 0 : str2.hashCode())) * 31;
        Badge badge = this.badge;
        int iHashCode4 = (iHashCode3 + (badge == null ? 0 : badge.hashCode())) * 31;
        List<Amenity> list = this.amenities;
        int iHashCode5 = (iHashCode4 + (list == null ? 0 : list.hashCode())) * 31;
        ClientSideAnalytics clientSideAnalytics = this.clientSideAnalytics;
        int iHashCode6 = (iHashCode5 + (clientSideAnalytics == null ? 0 : clientSideAnalytics.hashCode())) * 31;
        List<HighlightedMessage> list2 = this.highlightedMessages;
        int iHashCode7 = (((iHashCode6 + (list2 == null ? 0 : list2.hashCode())) * 31) + this.priceDetails.hashCode()) * 31;
        StandardBadge standardBadge = this.standardBadge;
        int iHashCode8 = (iHashCode7 + (standardBadge == null ? 0 : standardBadge.hashCode())) * 31;
        String str3 = this.confidenceMessage;
        int iHashCode9 = (iHashCode8 + (str3 == null ? 0 : str3.hashCode())) * 31;
        LoyaltyMessage loyaltyMessage = this.loyaltyMessage;
        int iHashCode10 = (iHashCode9 + (loyaltyMessage == null ? 0 : loyaltyMessage.hashCode())) * 31;
        LoyaltyMessages loyaltyMessages = this.loyaltyMessages;
        int iHashCode11 = (((iHashCode10 + (loyaltyMessages == null ? 0 : loyaltyMessages.hashCode())) * 31) + this.paymentPolicy.hashCode()) * 31;
        PaymentReassuranceMessage1 paymentReassuranceMessage1 = this.paymentReassuranceMessage;
        int iHashCode12 = (iHashCode11 + (paymentReassuranceMessage1 == null ? 0 : paymentReassuranceMessage1.hashCode())) * 31;
        OfferNotifications offerNotifications = this.offerNotifications;
        int iHashCode13 = (iHashCode12 + (offerNotifications == null ? 0 : offerNotifications.hashCode())) * 31;
        ReserveCallToAction reserveCallToAction = this.reserveCallToAction;
        int iHashCode14 = (iHashCode13 + (reserveCallToAction == null ? 0 : reserveCallToAction.hashCode())) * 31;
        EtpDialogTopMessage etpDialogTopMessage = this.etpDialogTopMessage;
        int iHashCode15 = (iHashCode14 + (etpDialogTopMessage == null ? 0 : etpDialogTopMessage.hashCode())) * 31;
        EtpPresentedEvent etpPresentedEvent = this.etpPresentedEvent;
        int iHashCode16 = (iHashCode15 + (etpPresentedEvent == null ? 0 : etpPresentedEvent.hashCode())) * 31;
        ShoppingButton shoppingButton = this.shoppingButton;
        return ((iHashCode16 + (shoppingButton != null ? shoppingButton.hashCode() : 0)) * 31) + this.freeCancellation.hashCode();
    }

    /* renamed from: i */
    public final List<HighlightedMessage> m221640i() {
        return this.highlightedMessages;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: k, reason: from getter */
    public final LoyaltyMessage getLoyaltyMessage() {
        return this.loyaltyMessage;
    }

    /* renamed from: l, reason: from getter */
    public final LoyaltyMessages getLoyaltyMessages() {
        return this.loyaltyMessages;
    }

    /* renamed from: m, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: n, reason: from getter */
    public final OfferNotifications getOfferNotifications() {
        return this.offerNotifications;
    }

    @NotNull
    /* renamed from: o */
    public final List<PaymentPolicy> m221646o() {
        return this.paymentPolicy;
    }

    /* renamed from: p, reason: from getter */
    public final PaymentReassuranceMessage1 getPaymentReassuranceMessage() {
        return this.paymentReassuranceMessage;
    }

    @NotNull
    /* renamed from: q */
    public final List<PriceDetail> m221648q() {
        return this.priceDetails;
    }

    /* renamed from: r, reason: from getter */
    public final ReserveCallToAction getReserveCallToAction() {
        return this.reserveCallToAction;
    }

    /* renamed from: s, reason: from getter */
    public final ShoppingButton getShoppingButton() {
        return this.shoppingButton;
    }

    /* renamed from: t, reason: from getter */
    public final StandardBadge getStandardBadge() {
        return this.standardBadge;
    }

    @NotNull
    public String toString() {
        return "RatePlan(__typename=" + this.__typename + ", id=" + this.id + ", name=" + this.name + ", description=" + this.description + ", badge=" + this.badge + ", amenities=" + this.amenities + ", clientSideAnalytics=" + this.clientSideAnalytics + ", highlightedMessages=" + this.highlightedMessages + ", priceDetails=" + this.priceDetails + ", standardBadge=" + this.standardBadge + ", confidenceMessage=" + this.confidenceMessage + ", loyaltyMessage=" + this.loyaltyMessage + ", loyaltyMessages=" + this.loyaltyMessages + ", paymentPolicy=" + this.paymentPolicy + ", paymentReassuranceMessage=" + this.paymentReassuranceMessage + ", offerNotifications=" + this.offerNotifications + ", reserveCallToAction=" + this.reserveCallToAction + ", etpDialogTopMessage=" + this.etpDialogTopMessage + ", etpPresentedEvent=" + this.etpPresentedEvent + ", shoppingButton=" + this.shoppingButton + ", freeCancellation=" + this.freeCancellation + ")";
    }

    @NotNull
    /* renamed from: u, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }
}
