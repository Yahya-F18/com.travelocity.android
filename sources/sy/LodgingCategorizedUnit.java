package sy;

import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ImageElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeMicroMessage;
import com.expediagroup.p150ui.platform.mojo.protocol.model.UisPrimeTrackingAction;
import ge.EgdsButton;
import ge.EgdsHeading;
import io.ably.lib.transport.Defaults;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.vr0;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingHeader;
import p497oy.RatePlanMessages;

/* compiled from: LodgingCategorizedUnit.kt */
@Metadata(m122959d1 = {"\u0000\u008a\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b6\b\u0086\b\u0018\u00002\u00020\u0001:\u001a@1>:48CIQ]^3GZ<_N6KF`TabcWBÓ\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\b\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\b\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d\u0012\b\u0010 \u001a\u0004\u0018\u00010\u001f\u0012\u000e\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\b\u0012\u000e\u0010$\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\b¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b'\u0010(J\u0010\u0010*\u001a\u00020)HÖ\u0001¢\u0006\u0004\b*\u0010+J\u001a\u0010/\u001a\u00020.2\b\u0010-\u001a\u0004\u0018\u00010,HÖ\u0003¢\u0006\u0004\b/\u00100R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b1\u00102\u001a\u0004\b3\u0010(R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b:\u0010;R\u001f\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b6\u0010=\u001a\u0004\b1\u0010?R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\b4\u0010BR\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\bC\u0010D\u001a\u0004\b8\u0010ER\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00110\b8\u0006¢\u0006\f\n\u0004\bF\u0010=\u001a\u0004\b@\u0010?R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\bI\u0010JR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bF\u0010MR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\bN\u0010PR\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bQ\u0010SR\u001f\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\bT\u0010=\u001a\u0004\bG\u0010?R\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\b3\u0010U\u001a\u0004\bC\u0010VR\u0019\u0010 \u001a\u0004\u0018\u00010\u001f8\u0006¢\u0006\f\n\u0004\bW\u0010X\u001a\u0004\bK\u0010YR(\u0010\"\u001a\n\u0012\u0004\u0012\u00020!\u0018\u00010\b8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\bZ\u0010=\u0012\u0004\b[\u0010\\\u001a\u0004\b<\u0010?R\u001f\u0010$\u001a\n\u0012\u0004\u0012\u00020#\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b]\u0010=\u001a\u0004\bT\u0010?¨\u0006d"}, m122960d2 = {"Lsy/i4;", "Lma/m0;", "", "unitId", "Lsy/i4$i;", "header", "Lsy/i4$d;", "featureHeader", "", "Lsy/i4$a;", "baseFeatures", "Lsy/i4$c;", "features", "Lsy/i4$e;", "footerButton", "Lsy/i4$f;", "footerText", "Lsy/i4$j;", "highlightedMessages", "Lsy/i4$b;", "expandoItemsCard", "Lsy/i4$o;", "primaryHeader", "Lsy/i4$t;", "secondaryHeader", "Lsy/i4$w;", "tertiaryHeader", "Lsy/i4$q;", "primarySelections", "Lsy/i4$l;", "lodgingReview", "Lsy/i4$s;", "roomDifferentiators", "Lsy/i4$g;", "generatedHighlights", "Lsy/i4$y;", "tnlFields", "<init>", "(Ljava/lang/String;Lsy/i4$i;Lsy/i4$d;Ljava/util/List;Ljava/util/List;Lsy/i4$e;Lsy/i4$f;Ljava/util/List;Lsy/i4$b;Lsy/i4$o;Lsy/i4$t;Lsy/i4$w;Ljava/util/List;Lsy/i4$l;Lsy/i4$s;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "q", "e", "Lsy/i4$i;", "h", "()Lsy/i4$i;", PhoneLaunchActivity.TAG, "Lsy/i4$d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lsy/i4$d;", "g", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "i", "Lsy/i4$e;", "()Lsy/i4$e;", "j", "Lsy/i4$f;", "()Lsy/i4$f;", "k", "l", "Lsy/i4$b;", "b", "()Lsy/i4$b;", "m", "Lsy/i4$o;", "()Lsy/i4$o;", "n", "Lsy/i4$t;", "()Lsy/i4$t;", "o", "Lsy/i4$w;", "()Lsy/i4$w;", "p", "Lsy/i4$l;", "()Lsy/i4$l;", "r", "Lsy/i4$s;", "()Lsy/i4$s;", "s", "getGeneratedHighlights$annotations", "()V", "t", "w", "y", "z", Defaults.ABLY_VERSION_PARAM, "u", "x", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.i4, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class LodgingCategorizedUnit implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String unitId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Header header;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final FeatureHeader featureHeader;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final List<BaseFeature> baseFeatures;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final List<Feature> features;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final FooterButton footerButton;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final FooterText footerText;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<HighlightedMessage> highlightedMessages;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final ExpandoItemsCard expandoItemsCard;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final PrimaryHeader primaryHeader;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final SecondaryHeader secondaryHeader;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final TertiaryHeader tertiaryHeader;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final List<PrimarySelection> primarySelections;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    public final LodgingReview lodgingReview;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    public final RoomDifferentiators roomDifferentiators;

    /* renamed from: s, reason: from kotlin metadata and from toString */
    public final List<GeneratedHighlight> generatedHighlights;

    /* renamed from: t, reason: from kotlin metadata and from toString */
    public final List<TnlField> tnlFields;

    /* compiled from: LodgingCategorizedUnit.kt */
    @Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lsy/i4$a;", "", "Lsy/i4$n;", "primary", "<init>", "(Lsy/i4$n;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsy/i4$n;", "()Lsy/i4$n;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.i4$a, reason: from toString */
    public static final /* data */ class BaseFeature {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Primary primary;

        public BaseFeature(Primary primary) {
            this.primary = primary;
        }

        /* renamed from: a, reason: from getter */
        public final Primary getPrimary() {
            return this.primary;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof BaseFeature) && Intrinsics.m123810e(this.primary, ((BaseFeature) other).primary);
        }

        public int hashCode() {
            Primary primary = this.primary;
            if (primary == null) {
                return 0;
            }
            return primary.hashCode();
        }

        @NotNull
        public String toString() {
            return "BaseFeature(primary=" + this.primary + ")";
        }
    }

    /* compiled from: LodgingCategorizedUnit.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/i4$b;", "", "", "__typename", "Lsy/g6;", "lodgingExpandoItemsCard", "<init>", "(Ljava/lang/String;Lsy/g6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/g6;", "()Lsy/g6;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.i4$b, reason: from toString */
    public static final /* data */ class ExpandoItemsCard {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingExpandoItemsCard lodgingExpandoItemsCard;

        public ExpandoItemsCard(@NotNull String __typename, @NotNull LodgingExpandoItemsCard lodgingExpandoItemsCard) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingExpandoItemsCard, "lodgingExpandoItemsCard");
            this.__typename = __typename;
            this.lodgingExpandoItemsCard = lodgingExpandoItemsCard;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingExpandoItemsCard getLodgingExpandoItemsCard() {
            return this.lodgingExpandoItemsCard;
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
            if (!(other instanceof ExpandoItemsCard)) {
                return false;
            }
            ExpandoItemsCard expandoItemsCard = (ExpandoItemsCard) other;
            return Intrinsics.m123810e(this.__typename, expandoItemsCard.__typename) && Intrinsics.m123810e(this.lodgingExpandoItemsCard, expandoItemsCard.lodgingExpandoItemsCard);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingExpandoItemsCard.hashCode();
        }

        @NotNull
        public String toString() {
            return "ExpandoItemsCard(__typename=" + this.__typename + ", lodgingExpandoItemsCard=" + this.lodgingExpandoItemsCard + ")";
        }
    }

    /* compiled from: LodgingCategorizedUnit.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/i4$c;", "", "", "__typename", "Lsy/fl;", "propertyInfoItem", "<init>", "(Ljava/lang/String;Lsy/fl;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/fl;", "()Lsy/fl;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.i4$c, reason: from toString */
    public static final /* data */ class Feature {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyInfoItem propertyInfoItem;

        public Feature(@NotNull String __typename, @NotNull PropertyInfoItem propertyInfoItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertyInfoItem, "propertyInfoItem");
            this.__typename = __typename;
            this.propertyInfoItem = propertyInfoItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertyInfoItem getPropertyInfoItem() {
            return this.propertyInfoItem;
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
            if (!(other instanceof Feature)) {
                return false;
            }
            Feature feature = (Feature) other;
            return Intrinsics.m123810e(this.__typename, feature.__typename) && Intrinsics.m123810e(this.propertyInfoItem, feature.propertyInfoItem);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.propertyInfoItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "Feature(__typename=" + this.__typename + ", propertyInfoItem=" + this.propertyInfoItem + ")";
        }
    }

    /* compiled from: LodgingCategorizedUnit.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/i4$d;", "", "", "__typename", "Lge/g4;", "egdsHeading", "<init>", "(Ljava/lang/String;Lge/g4;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/g4;", "()Lge/g4;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.i4$d, reason: from toString */
    public static final /* data */ class FeatureHeader {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsHeading egdsHeading;

        public FeatureHeader(@NotNull String __typename, @NotNull EgdsHeading egdsHeading) {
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
            if (!(other instanceof FeatureHeader)) {
                return false;
            }
            FeatureHeader featureHeader = (FeatureHeader) other;
            return Intrinsics.m123810e(this.__typename, featureHeader.__typename) && Intrinsics.m123810e(this.egdsHeading, featureHeader.egdsHeading);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsHeading.hashCode();
        }

        @NotNull
        public String toString() {
            return "FeatureHeader(__typename=" + this.__typename + ", egdsHeading=" + this.egdsHeading + ")";
        }
    }

    /* compiled from: LodgingCategorizedUnit.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/i4$e;", "", "", "__typename", "Lge/m1;", "egdsButton", "<init>", "(Ljava/lang/String;Lge/m1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/m1;", "()Lge/m1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.i4$e, reason: from toString */
    public static final /* data */ class FooterButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsButton egdsButton;

        public FooterButton(@NotNull String __typename, @NotNull EgdsButton egdsButton) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsButton, "egdsButton");
            this.__typename = __typename;
            this.egdsButton = egdsButton;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsButton getEgdsButton() {
            return this.egdsButton;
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
            if (!(other instanceof FooterButton)) {
                return false;
            }
            FooterButton footerButton = (FooterButton) other;
            return Intrinsics.m123810e(this.__typename, footerButton.__typename) && Intrinsics.m123810e(this.egdsButton, footerButton.egdsButton);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsButton.hashCode();
        }

        @NotNull
        public String toString() {
            return "FooterButton(__typename=" + this.__typename + ", egdsButton=" + this.egdsButton + ")";
        }
    }

    /* compiled from: LodgingCategorizedUnit.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\t\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\nR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0013\u001a\u0004\b\u0012\u0010\n¨\u0006\u0018"}, m122960d2 = {"Lsy/i4$f;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lsy/i4$k;", "impressionAnalytics", ImageElement.JSON_PROPERTY_ACCESSIBILITY_LABEL, "<init>", "(Ljava/lang/String;Lsy/i4$k;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lsy/i4$k;", "()Lsy/i4$k;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.i4$f, reason: from toString */
    public static final /* data */ class FooterText {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final ImpressionAnalytics impressionAnalytics;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final String accessibilityLabel;

        public FooterText(String str, ImpressionAnalytics impressionAnalytics, String str2) {
            this.text = str;
            this.impressionAnalytics = impressionAnalytics;
            this.accessibilityLabel = str2;
        }

        /* renamed from: a, reason: from getter */
        public final String getAccessibilityLabel() {
            return this.accessibilityLabel;
        }

        /* renamed from: b, reason: from getter */
        public final ImpressionAnalytics getImpressionAnalytics() {
            return this.impressionAnalytics;
        }

        /* renamed from: c, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof FooterText)) {
                return false;
            }
            FooterText footerText = (FooterText) other;
            return Intrinsics.m123810e(this.text, footerText.text) && Intrinsics.m123810e(this.impressionAnalytics, footerText.impressionAnalytics) && Intrinsics.m123810e(this.accessibilityLabel, footerText.accessibilityLabel);
        }

        public int hashCode() {
            String str = this.text;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            ImpressionAnalytics impressionAnalytics = this.impressionAnalytics;
            int iHashCode2 = (iHashCode + (impressionAnalytics == null ? 0 : impressionAnalytics.hashCode())) * 31;
            String str2 = this.accessibilityLabel;
            return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "FooterText(text=" + this.text + ", impressionAnalytics=" + this.impressionAnalytics + ", accessibilityLabel=" + this.accessibilityLabel + ")";
        }
    }

    /* compiled from: LodgingCategorizedUnit.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/i4$g;", "", "", "__typename", "Lsy/c6;", "lodgingEgdsGraphicText", "<init>", "(Ljava/lang/String;Lsy/c6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/c6;", "()Lsy/c6;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.i4$g, reason: from toString */
    public static final /* data */ class GeneratedHighlight {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingEgdsGraphicText lodgingEgdsGraphicText;

        public GeneratedHighlight(@NotNull String __typename, @NotNull LodgingEgdsGraphicText lodgingEgdsGraphicText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingEgdsGraphicText, "lodgingEgdsGraphicText");
            this.__typename = __typename;
            this.lodgingEgdsGraphicText = lodgingEgdsGraphicText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingEgdsGraphicText getLodgingEgdsGraphicText() {
            return this.lodgingEgdsGraphicText;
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
            if (!(other instanceof GeneratedHighlight)) {
                return false;
            }
            GeneratedHighlight generatedHighlight = (GeneratedHighlight) other;
            return Intrinsics.m123810e(this.__typename, generatedHighlight.__typename) && Intrinsics.m123810e(this.lodgingEgdsGraphicText, generatedHighlight.lodgingEgdsGraphicText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingEgdsGraphicText.hashCode();
        }

        @NotNull
        public String toString() {
            return "GeneratedHighlight(__typename=" + this.__typename + ", lodgingEgdsGraphicText=" + this.lodgingEgdsGraphicText + ")";
        }
    }

    /* compiled from: LodgingCategorizedUnit.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/i4$h;", "", "", "__typename", "Lsy/i4$m;", "onIcon", "<init>", "(Ljava/lang/String;Lsy/i4$m;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/i4$m;", "()Lsy/i4$m;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.i4$h, reason: from toString */
    public static final /* data */ class Graphic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnIcon onIcon;

        public Graphic(@NotNull String __typename, OnIcon onIcon) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onIcon = onIcon;
        }

        /* renamed from: a, reason: from getter */
        public final OnIcon getOnIcon() {
            return this.onIcon;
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
            return Intrinsics.m123810e(this.__typename, graphic.__typename) && Intrinsics.m123810e(this.onIcon, graphic.onIcon);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnIcon onIcon = this.onIcon;
            return iHashCode + (onIcon == null ? 0 : onIcon.hashCode());
        }

        @NotNull
        public String toString() {
            return "Graphic(__typename=" + this.__typename + ", onIcon=" + this.onIcon + ")";
        }
    }

    /* compiled from: LodgingCategorizedUnit.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/i4$i;", "", "", "__typename", "Loy/d8;", "lodgingHeader", "<init>", "(Ljava/lang/String;Loy/d8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/d8;", "()Loy/d8;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.i4$i, reason: from toString */
    public static final /* data */ class Header {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingHeader lodgingHeader;

        public Header(@NotNull String __typename, @NotNull LodgingHeader lodgingHeader) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingHeader, "lodgingHeader");
            this.__typename = __typename;
            this.lodgingHeader = lodgingHeader;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingHeader getLodgingHeader() {
            return this.lodgingHeader;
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
            if (!(other instanceof Header)) {
                return false;
            }
            Header header = (Header) other;
            return Intrinsics.m123810e(this.__typename, header.__typename) && Intrinsics.m123810e(this.lodgingHeader, header.lodgingHeader);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingHeader.hashCode();
        }

        @NotNull
        public String toString() {
            return "Header(__typename=" + this.__typename + ", lodgingHeader=" + this.lodgingHeader + ")";
        }
    }

    /* compiled from: LodgingCategorizedUnit.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/i4$j;", "", "", "__typename", "Loy/qd;", "ratePlanMessages", "<init>", "(Ljava/lang/String;Loy/qd;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/qd;", "()Loy/qd;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.i4$j, reason: from toString */
    public static final /* data */ class HighlightedMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final RatePlanMessages ratePlanMessages;

        public HighlightedMessage(@NotNull String __typename, @NotNull RatePlanMessages ratePlanMessages) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(ratePlanMessages, "ratePlanMessages");
            this.__typename = __typename;
            this.ratePlanMessages = ratePlanMessages;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final RatePlanMessages getRatePlanMessages() {
            return this.ratePlanMessages;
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
            return Intrinsics.m123810e(this.__typename, highlightedMessage.__typename) && Intrinsics.m123810e(this.ratePlanMessages, highlightedMessage.ratePlanMessages);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.ratePlanMessages.hashCode();
        }

        @NotNull
        public String toString() {
            return "HighlightedMessage(__typename=" + this.__typename + ", ratePlanMessages=" + this.ratePlanMessages + ")";
        }
    }

    /* compiled from: LodgingCategorizedUnit.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\rR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u0018\u0010\rR\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0015\u0010\u001aR\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001b\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lsy/i4$k;", "", "", UisPrimeTrackingAction.JSON_PROPERTY_LINK_NAME, UisPrimeTrackingAction.JSON_PROPERTY_REFERRER_ID, "Lmd0/vr0;", ProductTemplateFailureEventKeys.EVENT_TYPE, "", "Lsy/i4$z;", "uisPrimeMessages", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lmd0/vr0;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lmd0/vr0;", "()Lmd0/vr0;", "d", "Ljava/util/List;", "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.i4$k, reason: from toString */
    public static final /* data */ class ImpressionAnalytics {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String linkName;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String referrerId;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final vr0 eventType;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<UisPrimeMessage> uisPrimeMessages;

        public ImpressionAnalytics(@NotNull String linkName, @NotNull String referrerId, vr0 vr0Var, @NotNull List<UisPrimeMessage> uisPrimeMessages) {
            Intrinsics.checkNotNullParameter(linkName, "linkName");
            Intrinsics.checkNotNullParameter(referrerId, "referrerId");
            Intrinsics.checkNotNullParameter(uisPrimeMessages, "uisPrimeMessages");
            this.linkName = linkName;
            this.referrerId = referrerId;
            this.eventType = vr0Var;
            this.uisPrimeMessages = uisPrimeMessages;
        }

        /* renamed from: a, reason: from getter */
        public final vr0 getEventType() {
            return this.eventType;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getLinkName() {
            return this.linkName;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getReferrerId() {
            return this.referrerId;
        }

        @NotNull
        /* renamed from: d */
        public final List<UisPrimeMessage> m220263d() {
            return this.uisPrimeMessages;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ImpressionAnalytics)) {
                return false;
            }
            ImpressionAnalytics impressionAnalytics = (ImpressionAnalytics) other;
            return Intrinsics.m123810e(this.linkName, impressionAnalytics.linkName) && Intrinsics.m123810e(this.referrerId, impressionAnalytics.referrerId) && this.eventType == impressionAnalytics.eventType && Intrinsics.m123810e(this.uisPrimeMessages, impressionAnalytics.uisPrimeMessages);
        }

        public int hashCode() {
            int iHashCode = ((this.linkName.hashCode() * 31) + this.referrerId.hashCode()) * 31;
            vr0 vr0Var = this.eventType;
            return ((iHashCode + (vr0Var == null ? 0 : vr0Var.hashCode())) * 31) + this.uisPrimeMessages.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImpressionAnalytics(linkName=" + this.linkName + ", referrerId=" + this.referrerId + ", eventType=" + this.eventType + ", uisPrimeMessages=" + this.uisPrimeMessages + ")";
        }
    }

    /* compiled from: LodgingCategorizedUnit.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/i4$l;", "", "", "__typename", "Lsy/t8;", "lodgingReviewSection", "<init>", "(Ljava/lang/String;Lsy/t8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/t8;", "()Lsy/t8;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.i4$l, reason: from toString */
    public static final /* data */ class LodgingReview {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingReviewSection lodgingReviewSection;

        public LodgingReview(@NotNull String __typename, @NotNull LodgingReviewSection lodgingReviewSection) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingReviewSection, "lodgingReviewSection");
            this.__typename = __typename;
            this.lodgingReviewSection = lodgingReviewSection;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingReviewSection getLodgingReviewSection() {
            return this.lodgingReviewSection;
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
            if (!(other instanceof LodgingReview)) {
                return false;
            }
            LodgingReview lodgingReview = (LodgingReview) other;
            return Intrinsics.m123810e(this.__typename, lodgingReview.__typename) && Intrinsics.m123810e(this.lodgingReviewSection, lodgingReview.lodgingReviewSection);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingReviewSection.hashCode();
        }

        @NotNull
        public String toString() {
            return "LodgingReview(__typename=" + this.__typename + ", lodgingReviewSection=" + this.lodgingReviewSection + ")";
        }
    }

    /* compiled from: LodgingCategorizedUnit.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/i4$m;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.i4$m, reason: from toString */
    public static final /* data */ class OnIcon {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Icon icon;

        public OnIcon(@NotNull String __typename, @NotNull Icon icon) {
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
            if (!(other instanceof OnIcon)) {
                return false;
            }
            OnIcon onIcon = (OnIcon) other;
            return Intrinsics.m123810e(this.__typename, onIcon.__typename) && Intrinsics.m123810e(this.icon, onIcon.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnIcon(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: LodgingCategorizedUnit.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/i4$n;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lsy/i4$h;", "graphic", "<init>", "(Ljava/lang/String;Lsy/i4$h;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/i4$h;", "()Lsy/i4$h;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.i4$n, reason: from toString */
    public static final /* data */ class Primary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Graphic graphic;

        public Primary(@NotNull String text, @NotNull Graphic graphic) {
            Intrinsics.checkNotNullParameter(text, "text");
            Intrinsics.checkNotNullParameter(graphic, "graphic");
            this.text = text;
            this.graphic = graphic;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Graphic getGraphic() {
            return this.graphic;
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
            if (!(other instanceof Primary)) {
                return false;
            }
            Primary primary = (Primary) other;
            return Intrinsics.m123810e(this.text, primary.text) && Intrinsics.m123810e(this.graphic, primary.graphic);
        }

        public int hashCode() {
            return (this.text.hashCode() * 31) + this.graphic.hashCode();
        }

        @NotNull
        public String toString() {
            return "Primary(text=" + this.text + ", graphic=" + this.graphic + ")";
        }
    }

    /* compiled from: LodgingCategorizedUnit.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/i4$o;", "", "", "__typename", "Lsy/f7;", "lodgingOfferSelectionHeader", "<init>", "(Ljava/lang/String;Lsy/f7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/f7;", "()Lsy/f7;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.i4$o, reason: from toString */
    public static final /* data */ class PrimaryHeader {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingOfferSelectionHeader lodgingOfferSelectionHeader;

        public PrimaryHeader(@NotNull String __typename, @NotNull LodgingOfferSelectionHeader lodgingOfferSelectionHeader) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingOfferSelectionHeader, "lodgingOfferSelectionHeader");
            this.__typename = __typename;
            this.lodgingOfferSelectionHeader = lodgingOfferSelectionHeader;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingOfferSelectionHeader getLodgingOfferSelectionHeader() {
            return this.lodgingOfferSelectionHeader;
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
            if (!(other instanceof PrimaryHeader)) {
                return false;
            }
            PrimaryHeader primaryHeader = (PrimaryHeader) other;
            return Intrinsics.m123810e(this.__typename, primaryHeader.__typename) && Intrinsics.m123810e(this.lodgingOfferSelectionHeader, primaryHeader.lodgingOfferSelectionHeader);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingOfferSelectionHeader.hashCode();
        }

        @NotNull
        public String toString() {
            return "PrimaryHeader(__typename=" + this.__typename + ", lodgingOfferSelectionHeader=" + this.lodgingOfferSelectionHeader + ")";
        }
    }

    /* compiled from: LodgingCategorizedUnit.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/i4$p;", "", "", "__typename", "Lsy/b7;", "lodgingOfferOption", "<init>", "(Ljava/lang/String;Lsy/b7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/b7;", "()Lsy/b7;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.i4$p, reason: from toString */
    public static final /* data */ class PrimarySelection1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingOfferOption lodgingOfferOption;

        public PrimarySelection1(@NotNull String __typename, @NotNull LodgingOfferOption lodgingOfferOption) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingOfferOption, "lodgingOfferOption");
            this.__typename = __typename;
            this.lodgingOfferOption = lodgingOfferOption;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingOfferOption getLodgingOfferOption() {
            return this.lodgingOfferOption;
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
            if (!(other instanceof PrimarySelection1)) {
                return false;
            }
            PrimarySelection1 primarySelection1 = (PrimarySelection1) other;
            return Intrinsics.m123810e(this.__typename, primarySelection1.__typename) && Intrinsics.m123810e(this.lodgingOfferOption, primarySelection1.lodgingOfferOption);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingOfferOption.hashCode();
        }

        @NotNull
        public String toString() {
            return "PrimarySelection1(__typename=" + this.__typename + ", lodgingOfferOption=" + this.lodgingOfferOption + ")";
        }
    }

    /* compiled from: LodgingCategorizedUnit.kt */
    @Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B)\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u001a\u0010\u001bR\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001c\u001a\u0004\b\u0018\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lsy/i4$q;", "", "Lsy/i4$p;", "primarySelection", "", "Lsy/i4$v;", "secondarySelections", "Lsy/i4$r;", "propertyUnit", "<init>", "(Lsy/i4$p;Ljava/util/List;Lsy/i4$r;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsy/i4$p;", "()Lsy/i4$p;", "b", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "Lsy/i4$r;", "()Lsy/i4$r;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.i4$q, reason: from toString */
    public static final /* data */ class PrimarySelection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final PrimarySelection1 primarySelection;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List<SecondarySelection> secondarySelections;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyUnit propertyUnit;

        public PrimarySelection(PrimarySelection1 primarySelection1, List<SecondarySelection> list, @NotNull PropertyUnit propertyUnit) {
            Intrinsics.checkNotNullParameter(propertyUnit, "propertyUnit");
            this.primarySelection = primarySelection1;
            this.secondarySelections = list;
            this.propertyUnit = propertyUnit;
        }

        /* renamed from: a, reason: from getter */
        public final PrimarySelection1 getPrimarySelection() {
            return this.primarySelection;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final PropertyUnit getPropertyUnit() {
            return this.propertyUnit;
        }

        /* renamed from: c */
        public final List<SecondarySelection> m220276c() {
            return this.secondarySelections;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof PrimarySelection)) {
                return false;
            }
            PrimarySelection primarySelection = (PrimarySelection) other;
            return Intrinsics.m123810e(this.primarySelection, primarySelection.primarySelection) && Intrinsics.m123810e(this.secondarySelections, primarySelection.secondarySelections) && Intrinsics.m123810e(this.propertyUnit, primarySelection.propertyUnit);
        }

        public int hashCode() {
            PrimarySelection1 primarySelection1 = this.primarySelection;
            int iHashCode = (primarySelection1 == null ? 0 : primarySelection1.hashCode()) * 31;
            List<SecondarySelection> list = this.secondarySelections;
            return ((iHashCode + (list != null ? list.hashCode() : 0)) * 31) + this.propertyUnit.hashCode();
        }

        @NotNull
        public String toString() {
            return "PrimarySelection(primarySelection=" + this.primarySelection + ", secondarySelections=" + this.secondarySelections + ", propertyUnit=" + this.propertyUnit + ")";
        }
    }

    /* compiled from: LodgingCategorizedUnit.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/i4$r;", "", "", "__typename", "Lsy/mp;", "propertyUnit", "<init>", "(Ljava/lang/String;Lsy/mp;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/mp;", "()Lsy/mp;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.i4$r, reason: from toString */
    public static final /* data */ class PropertyUnit {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final sy.PropertyUnit propertyUnit;

        public PropertyUnit(@NotNull String __typename, @NotNull sy.PropertyUnit propertyUnit) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertyUnit, "propertyUnit");
            this.__typename = __typename;
            this.propertyUnit = propertyUnit;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final sy.PropertyUnit getPropertyUnit() {
            return this.propertyUnit;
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
            if (!(other instanceof PropertyUnit)) {
                return false;
            }
            PropertyUnit propertyUnit = (PropertyUnit) other;
            return Intrinsics.m123810e(this.__typename, propertyUnit.__typename) && Intrinsics.m123810e(this.propertyUnit, propertyUnit.propertyUnit);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.propertyUnit.hashCode();
        }

        @NotNull
        public String toString() {
            return "PropertyUnit(__typename=" + this.__typename + ", propertyUnit=" + this.propertyUnit + ")";
        }
    }

    /* compiled from: LodgingCategorizedUnit.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/i4$s;", "", "", "__typename", "Lsy/l3;", "highlightedAttributesSection", "<init>", "(Ljava/lang/String;Lsy/l3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/l3;", "()Lsy/l3;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.i4$s, reason: from toString */
    public static final /* data */ class RoomDifferentiators {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final HighlightedAttributesSection highlightedAttributesSection;

        public RoomDifferentiators(@NotNull String __typename, @NotNull HighlightedAttributesSection highlightedAttributesSection) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(highlightedAttributesSection, "highlightedAttributesSection");
            this.__typename = __typename;
            this.highlightedAttributesSection = highlightedAttributesSection;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final HighlightedAttributesSection getHighlightedAttributesSection() {
            return this.highlightedAttributesSection;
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
            if (!(other instanceof RoomDifferentiators)) {
                return false;
            }
            RoomDifferentiators roomDifferentiators = (RoomDifferentiators) other;
            return Intrinsics.m123810e(this.__typename, roomDifferentiators.__typename) && Intrinsics.m123810e(this.highlightedAttributesSection, roomDifferentiators.highlightedAttributesSection);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.highlightedAttributesSection.hashCode();
        }

        @NotNull
        public String toString() {
            return "RoomDifferentiators(__typename=" + this.__typename + ", highlightedAttributesSection=" + this.highlightedAttributesSection + ")";
        }
    }

    /* compiled from: LodgingCategorizedUnit.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/i4$t;", "", "", "__typename", "Lsy/f7;", "lodgingOfferSelectionHeader", "<init>", "(Ljava/lang/String;Lsy/f7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/f7;", "()Lsy/f7;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.i4$t, reason: from toString */
    public static final /* data */ class SecondaryHeader {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingOfferSelectionHeader lodgingOfferSelectionHeader;

        public SecondaryHeader(@NotNull String __typename, @NotNull LodgingOfferSelectionHeader lodgingOfferSelectionHeader) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingOfferSelectionHeader, "lodgingOfferSelectionHeader");
            this.__typename = __typename;
            this.lodgingOfferSelectionHeader = lodgingOfferSelectionHeader;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingOfferSelectionHeader getLodgingOfferSelectionHeader() {
            return this.lodgingOfferSelectionHeader;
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
            if (!(other instanceof SecondaryHeader)) {
                return false;
            }
            SecondaryHeader secondaryHeader = (SecondaryHeader) other;
            return Intrinsics.m123810e(this.__typename, secondaryHeader.__typename) && Intrinsics.m123810e(this.lodgingOfferSelectionHeader, secondaryHeader.lodgingOfferSelectionHeader);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingOfferSelectionHeader.hashCode();
        }

        @NotNull
        public String toString() {
            return "SecondaryHeader(__typename=" + this.__typename + ", lodgingOfferSelectionHeader=" + this.lodgingOfferSelectionHeader + ")";
        }
    }

    /* compiled from: LodgingCategorizedUnit.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/i4$u;", "", "", "__typename", "Lsy/b7;", "lodgingOfferOption", "<init>", "(Ljava/lang/String;Lsy/b7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/b7;", "()Lsy/b7;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.i4$u, reason: from toString */
    public static final /* data */ class SecondarySelection1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingOfferOption lodgingOfferOption;

        public SecondarySelection1(@NotNull String __typename, @NotNull LodgingOfferOption lodgingOfferOption) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingOfferOption, "lodgingOfferOption");
            this.__typename = __typename;
            this.lodgingOfferOption = lodgingOfferOption;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingOfferOption getLodgingOfferOption() {
            return this.lodgingOfferOption;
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
            if (!(other instanceof SecondarySelection1)) {
                return false;
            }
            SecondarySelection1 secondarySelection1 = (SecondarySelection1) other;
            return Intrinsics.m123810e(this.__typename, secondarySelection1.__typename) && Intrinsics.m123810e(this.lodgingOfferOption, secondarySelection1.lodgingOfferOption);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingOfferOption.hashCode();
        }

        @NotNull
        public String toString() {
            return "SecondarySelection1(__typename=" + this.__typename + ", lodgingOfferOption=" + this.lodgingOfferOption + ")";
        }
    }

    /* compiled from: LodgingCategorizedUnit.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lsy/i4$v;", "", "Lsy/i4$u;", "secondarySelection", "", "Lsy/i4$x;", "tertiarySelections", "<init>", "(Lsy/i4$u;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsy/i4$u;", "()Lsy/i4$u;", "b", "Ljava/util/List;", "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.i4$v, reason: from toString */
    public static final /* data */ class SecondarySelection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final SecondarySelection1 secondarySelection;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List<TertiarySelection> tertiarySelections;

        public SecondarySelection(SecondarySelection1 secondarySelection1, List<TertiarySelection> list) {
            this.secondarySelection = secondarySelection1;
            this.tertiarySelections = list;
        }

        /* renamed from: a, reason: from getter */
        public final SecondarySelection1 getSecondarySelection() {
            return this.secondarySelection;
        }

        /* renamed from: b */
        public final List<TertiarySelection> m220286b() {
            return this.tertiarySelections;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SecondarySelection)) {
                return false;
            }
            SecondarySelection secondarySelection = (SecondarySelection) other;
            return Intrinsics.m123810e(this.secondarySelection, secondarySelection.secondarySelection) && Intrinsics.m123810e(this.tertiarySelections, secondarySelection.tertiarySelections);
        }

        public int hashCode() {
            SecondarySelection1 secondarySelection1 = this.secondarySelection;
            int iHashCode = (secondarySelection1 == null ? 0 : secondarySelection1.hashCode()) * 31;
            List<TertiarySelection> list = this.tertiarySelections;
            return iHashCode + (list != null ? list.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "SecondarySelection(secondarySelection=" + this.secondarySelection + ", tertiarySelections=" + this.tertiarySelections + ")";
        }
    }

    /* compiled from: LodgingCategorizedUnit.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/i4$w;", "", "", "__typename", "Lsy/f7;", "lodgingOfferSelectionHeader", "<init>", "(Ljava/lang/String;Lsy/f7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/f7;", "()Lsy/f7;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.i4$w, reason: from toString */
    public static final /* data */ class TertiaryHeader {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingOfferSelectionHeader lodgingOfferSelectionHeader;

        public TertiaryHeader(@NotNull String __typename, @NotNull LodgingOfferSelectionHeader lodgingOfferSelectionHeader) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingOfferSelectionHeader, "lodgingOfferSelectionHeader");
            this.__typename = __typename;
            this.lodgingOfferSelectionHeader = lodgingOfferSelectionHeader;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingOfferSelectionHeader getLodgingOfferSelectionHeader() {
            return this.lodgingOfferSelectionHeader;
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
            if (!(other instanceof TertiaryHeader)) {
                return false;
            }
            TertiaryHeader tertiaryHeader = (TertiaryHeader) other;
            return Intrinsics.m123810e(this.__typename, tertiaryHeader.__typename) && Intrinsics.m123810e(this.lodgingOfferSelectionHeader, tertiaryHeader.lodgingOfferSelectionHeader);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingOfferSelectionHeader.hashCode();
        }

        @NotNull
        public String toString() {
            return "TertiaryHeader(__typename=" + this.__typename + ", lodgingOfferSelectionHeader=" + this.lodgingOfferSelectionHeader + ")";
        }
    }

    /* compiled from: LodgingCategorizedUnit.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/i4$x;", "", "", "__typename", "Lsy/b7;", "lodgingOfferOption", "<init>", "(Ljava/lang/String;Lsy/b7;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/b7;", "()Lsy/b7;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.i4$x, reason: from toString */
    public static final /* data */ class TertiarySelection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingOfferOption lodgingOfferOption;

        public TertiarySelection(@NotNull String __typename, @NotNull LodgingOfferOption lodgingOfferOption) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingOfferOption, "lodgingOfferOption");
            this.__typename = __typename;
            this.lodgingOfferOption = lodgingOfferOption;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingOfferOption getLodgingOfferOption() {
            return this.lodgingOfferOption;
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
            if (!(other instanceof TertiarySelection)) {
                return false;
            }
            TertiarySelection tertiarySelection = (TertiarySelection) other;
            return Intrinsics.m123810e(this.__typename, tertiarySelection.__typename) && Intrinsics.m123810e(this.lodgingOfferOption, tertiarySelection.lodgingOfferOption);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingOfferOption.hashCode();
        }

        @NotNull
        public String toString() {
            return "TertiarySelection(__typename=" + this.__typename + ", lodgingOfferOption=" + this.lodgingOfferOption + ")";
        }
    }

    /* compiled from: LodgingCategorizedUnit.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lsy/i4$y;", "", "", Element.JSON_PROPERTY_KEY, "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.i4$y, reason: from toString */
    public static final /* data */ class TnlField {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String key;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String value;

        public TnlField(@NotNull String key, @NotNull String value) {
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
            if (!(other instanceof TnlField)) {
                return false;
            }
            TnlField tnlField = (TnlField) other;
            return Intrinsics.m123810e(this.key, tnlField.key) && Intrinsics.m123810e(this.value, tnlField.value);
        }

        public int hashCode() {
            return (this.key.hashCode() * 31) + this.value.hashCode();
        }

        @NotNull
        public String toString() {
            return "TnlField(key=" + this.key + ", value=" + this.value + ")";
        }
    }

    /* compiled from: LodgingCategorizedUnit.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lsy/i4$z;", "", "", UisPrimeMicroMessage.JSON_PROPERTY_MESSAGE_CONTENT, UisPrimeMicroMessage.JSON_PROPERTY_SCHEMA_NAME, "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.i4$z, reason: from toString */
    public static final /* data */ class UisPrimeMessage {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String messageContent;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final String schemaName;

        public UisPrimeMessage(@NotNull String messageContent, @NotNull String schemaName) {
            Intrinsics.checkNotNullParameter(messageContent, "messageContent");
            Intrinsics.checkNotNullParameter(schemaName, "schemaName");
            this.messageContent = messageContent;
            this.schemaName = schemaName;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getMessageContent() {
            return this.messageContent;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String getSchemaName() {
            return this.schemaName;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof UisPrimeMessage)) {
                return false;
            }
            UisPrimeMessage uisPrimeMessage = (UisPrimeMessage) other;
            return Intrinsics.m123810e(this.messageContent, uisPrimeMessage.messageContent) && Intrinsics.m123810e(this.schemaName, uisPrimeMessage.schemaName);
        }

        public int hashCode() {
            return (this.messageContent.hashCode() * 31) + this.schemaName.hashCode();
        }

        @NotNull
        public String toString() {
            return "UisPrimeMessage(messageContent=" + this.messageContent + ", schemaName=" + this.schemaName + ")";
        }
    }

    public LodgingCategorizedUnit(String str, Header header, FeatureHeader featureHeader, List<BaseFeature> list, List<Feature> list2, FooterButton footerButton, FooterText footerText, @NotNull List<HighlightedMessage> highlightedMessages, ExpandoItemsCard expandoItemsCard, PrimaryHeader primaryHeader, SecondaryHeader secondaryHeader, TertiaryHeader tertiaryHeader, List<PrimarySelection> list3, LodgingReview lodgingReview, RoomDifferentiators roomDifferentiators, List<GeneratedHighlight> list4, List<TnlField> list5) {
        Intrinsics.checkNotNullParameter(highlightedMessages, "highlightedMessages");
        this.unitId = str;
        this.header = header;
        this.featureHeader = featureHeader;
        this.baseFeatures = list;
        this.features = list2;
        this.footerButton = footerButton;
        this.footerText = footerText;
        this.highlightedMessages = highlightedMessages;
        this.expandoItemsCard = expandoItemsCard;
        this.primaryHeader = primaryHeader;
        this.secondaryHeader = secondaryHeader;
        this.tertiaryHeader = tertiaryHeader;
        this.primarySelections = list3;
        this.lodgingReview = lodgingReview;
        this.roomDifferentiators = roomDifferentiators;
        this.generatedHighlights = list4;
        this.tnlFields = list5;
    }

    /* renamed from: a */
    public final List<BaseFeature> m220223a() {
        return this.baseFeatures;
    }

    /* renamed from: b, reason: from getter */
    public final ExpandoItemsCard getExpandoItemsCard() {
        return this.expandoItemsCard;
    }

    /* renamed from: c, reason: from getter */
    public final FeatureHeader getFeatureHeader() {
        return this.featureHeader;
    }

    /* renamed from: d */
    public final List<Feature> m220226d() {
        return this.features;
    }

    /* renamed from: e, reason: from getter */
    public final FooterButton getFooterButton() {
        return this.footerButton;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LodgingCategorizedUnit)) {
            return false;
        }
        LodgingCategorizedUnit lodgingCategorizedUnit = (LodgingCategorizedUnit) other;
        return Intrinsics.m123810e(this.unitId, lodgingCategorizedUnit.unitId) && Intrinsics.m123810e(this.header, lodgingCategorizedUnit.header) && Intrinsics.m123810e(this.featureHeader, lodgingCategorizedUnit.featureHeader) && Intrinsics.m123810e(this.baseFeatures, lodgingCategorizedUnit.baseFeatures) && Intrinsics.m123810e(this.features, lodgingCategorizedUnit.features) && Intrinsics.m123810e(this.footerButton, lodgingCategorizedUnit.footerButton) && Intrinsics.m123810e(this.footerText, lodgingCategorizedUnit.footerText) && Intrinsics.m123810e(this.highlightedMessages, lodgingCategorizedUnit.highlightedMessages) && Intrinsics.m123810e(this.expandoItemsCard, lodgingCategorizedUnit.expandoItemsCard) && Intrinsics.m123810e(this.primaryHeader, lodgingCategorizedUnit.primaryHeader) && Intrinsics.m123810e(this.secondaryHeader, lodgingCategorizedUnit.secondaryHeader) && Intrinsics.m123810e(this.tertiaryHeader, lodgingCategorizedUnit.tertiaryHeader) && Intrinsics.m123810e(this.primarySelections, lodgingCategorizedUnit.primarySelections) && Intrinsics.m123810e(this.lodgingReview, lodgingCategorizedUnit.lodgingReview) && Intrinsics.m123810e(this.roomDifferentiators, lodgingCategorizedUnit.roomDifferentiators) && Intrinsics.m123810e(this.generatedHighlights, lodgingCategorizedUnit.generatedHighlights) && Intrinsics.m123810e(this.tnlFields, lodgingCategorizedUnit.tnlFields);
    }

    /* renamed from: f, reason: from getter */
    public final FooterText getFooterText() {
        return this.footerText;
    }

    /* renamed from: g */
    public final List<GeneratedHighlight> m220229g() {
        return this.generatedHighlights;
    }

    /* renamed from: h, reason: from getter */
    public final Header getHeader() {
        return this.header;
    }

    public int hashCode() {
        String str = this.unitId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Header header = this.header;
        int iHashCode2 = (iHashCode + (header == null ? 0 : header.hashCode())) * 31;
        FeatureHeader featureHeader = this.featureHeader;
        int iHashCode3 = (iHashCode2 + (featureHeader == null ? 0 : featureHeader.hashCode())) * 31;
        List<BaseFeature> list = this.baseFeatures;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        List<Feature> list2 = this.features;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        FooterButton footerButton = this.footerButton;
        int iHashCode6 = (iHashCode5 + (footerButton == null ? 0 : footerButton.hashCode())) * 31;
        FooterText footerText = this.footerText;
        int iHashCode7 = (((iHashCode6 + (footerText == null ? 0 : footerText.hashCode())) * 31) + this.highlightedMessages.hashCode()) * 31;
        ExpandoItemsCard expandoItemsCard = this.expandoItemsCard;
        int iHashCode8 = (iHashCode7 + (expandoItemsCard == null ? 0 : expandoItemsCard.hashCode())) * 31;
        PrimaryHeader primaryHeader = this.primaryHeader;
        int iHashCode9 = (iHashCode8 + (primaryHeader == null ? 0 : primaryHeader.hashCode())) * 31;
        SecondaryHeader secondaryHeader = this.secondaryHeader;
        int iHashCode10 = (iHashCode9 + (secondaryHeader == null ? 0 : secondaryHeader.hashCode())) * 31;
        TertiaryHeader tertiaryHeader = this.tertiaryHeader;
        int iHashCode11 = (iHashCode10 + (tertiaryHeader == null ? 0 : tertiaryHeader.hashCode())) * 31;
        List<PrimarySelection> list3 = this.primarySelections;
        int iHashCode12 = (iHashCode11 + (list3 == null ? 0 : list3.hashCode())) * 31;
        LodgingReview lodgingReview = this.lodgingReview;
        int iHashCode13 = (iHashCode12 + (lodgingReview == null ? 0 : lodgingReview.hashCode())) * 31;
        RoomDifferentiators roomDifferentiators = this.roomDifferentiators;
        int iHashCode14 = (iHashCode13 + (roomDifferentiators == null ? 0 : roomDifferentiators.hashCode())) * 31;
        List<GeneratedHighlight> list4 = this.generatedHighlights;
        int iHashCode15 = (iHashCode14 + (list4 == null ? 0 : list4.hashCode())) * 31;
        List<TnlField> list5 = this.tnlFields;
        return iHashCode15 + (list5 != null ? list5.hashCode() : 0);
    }

    @NotNull
    /* renamed from: i */
    public final List<HighlightedMessage> m220231i() {
        return this.highlightedMessages;
    }

    /* renamed from: j, reason: from getter */
    public final LodgingReview getLodgingReview() {
        return this.lodgingReview;
    }

    /* renamed from: k, reason: from getter */
    public final PrimaryHeader getPrimaryHeader() {
        return this.primaryHeader;
    }

    /* renamed from: l */
    public final List<PrimarySelection> m220234l() {
        return this.primarySelections;
    }

    /* renamed from: m, reason: from getter */
    public final RoomDifferentiators getRoomDifferentiators() {
        return this.roomDifferentiators;
    }

    /* renamed from: n, reason: from getter */
    public final SecondaryHeader getSecondaryHeader() {
        return this.secondaryHeader;
    }

    /* renamed from: o, reason: from getter */
    public final TertiaryHeader getTertiaryHeader() {
        return this.tertiaryHeader;
    }

    /* renamed from: p */
    public final List<TnlField> m220238p() {
        return this.tnlFields;
    }

    /* renamed from: q, reason: from getter */
    public final String getUnitId() {
        return this.unitId;
    }

    @NotNull
    public String toString() {
        return "LodgingCategorizedUnit(unitId=" + this.unitId + ", header=" + this.header + ", featureHeader=" + this.featureHeader + ", baseFeatures=" + this.baseFeatures + ", features=" + this.features + ", footerButton=" + this.footerButton + ", footerText=" + this.footerText + ", highlightedMessages=" + this.highlightedMessages + ", expandoItemsCard=" + this.expandoItemsCard + ", primaryHeader=" + this.primaryHeader + ", secondaryHeader=" + this.secondaryHeader + ", tertiaryHeader=" + this.tertiaryHeader + ", primarySelections=" + this.primarySelections + ", lodgingReview=" + this.lodgingReview + ", roomDifferentiators=" + this.roomDifferentiators + ", generatedHighlights=" + this.generatedHighlights + ", tnlFields=" + this.tnlFields + ")";
    }
}
