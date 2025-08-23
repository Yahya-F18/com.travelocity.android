package sy;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import ge.EgdsElement;
import io.ably.lib.transport.Defaults;
import java.util.List;
import ke.Mark;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;
import p497oy.LodgingAdaptExAnalyticsEvent;
import p497oy.LodgingHeader;
import p497oy.LodgingPlainMessage;
import p497oy.PropertyInfoContentItems;
import p825zx.ShoppingProductJoinListContainer;

/* compiled from: PropertyUnit.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b2\b\u0086\b\u0018\u00002\u00020\u0001:\u0018@TNQUV2.-WKX84F/+:I6C=YDB©\u0001\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\t\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0019\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u001d¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010!\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b!\u0010\"J\u0010\u0010$\u001a\u00020#HÖ\u0001¢\u0006\u0004\b$\u0010%J\u001a\u0010)\u001a\u00020(2\b\u0010'\u001a\u0004\u0018\u00010&HÖ\u0003¢\u0006\u0004\b)\u0010*R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010\"R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b.\u0010,\u001a\u0004\b/\u0010\"R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b.\u00101R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\t8\u0006¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u00109R\u001f\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b8\u00107\u001a\u0004\b6\u00109R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b:\u0010<R\u0019\u0010\u0010\u001a\u0004\u0018\u00010\u000f8\u0006¢\u0006\f\n\u0004\b=\u0010>\u001a\u0004\b=\u0010?R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\b@\u0010BR\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00130\t8\u0006¢\u0006\f\n\u0004\bC\u00107\u001a\u0004\b+\u00109R\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\bD\u0010E\u001a\u0004\bF\u0010GR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\b4\u0010H\u001a\u0004\bI\u0010JR\u0019\u0010\u001a\u001a\u0004\u0018\u00010\u00198\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\bD\u0010MR\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006¢\u0006\f\n\u0004\bN\u0010O\u001a\u0004\b2\u0010PR\u0019\u0010\u001e\u001a\u0004\u0018\u00010\u001d8\u0006¢\u0006\f\n\u0004\bQ\u0010R\u001a\u0004\bC\u0010S¨\u0006Z"}, m122960d2 = {"Lsy/mp;", "Lma/m0;", "", "description", "id", "Lsy/mp$l;", "header", "Lsy/mp$x;", "unitGallery", "", "Lsy/mp$q;", "ratePlans", "matchingFilterIds", "Lsy/mp$r;", "roomAmenities", "Lsy/mp$s;", "roomHighlights", "Lsy/mp$t;", "roomHighlightsV2", "Lsy/mp$g;", "features", "Lsy/mp$e;", "detailsDialog", "Lsy/mp$b;", "availabilityCallToAction", "Lsy/mp$w;", "spaceDetails", "Lsy/mp$p;", "lodgingReview", "Lsy/mp$u;", "shoppingJoinListContainer", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lsy/mp$l;Lsy/mp$x;Ljava/util/List;Ljava/util/List;Lsy/mp$r;Lsy/mp$s;Lsy/mp$t;Ljava/util/List;Lsy/mp$e;Lsy/mp$b;Lsy/mp$w;Lsy/mp$p;Lsy/mp$u;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "b", "e", PhoneLaunchActivity.TAG, "Lsy/mp$l;", "()Lsy/mp$l;", "g", "Lsy/mp$x;", "o", "()Lsy/mp$x;", "h", "Ljava/util/List;", "i", "()Ljava/util/List;", "j", "Lsy/mp$r;", "()Lsy/mp$r;", "k", "Lsy/mp$s;", "()Lsy/mp$s;", "l", "Lsy/mp$t;", "()Lsy/mp$t;", "m", "n", "Lsy/mp$e;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lsy/mp$e;", "Lsy/mp$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lsy/mp$b;", "p", "Lsy/mp$w;", "()Lsy/mp$w;", "q", "Lsy/mp$p;", "()Lsy/mp$p;", "r", "Lsy/mp$u;", "()Lsy/mp$u;", "x", "s", "t", "w", "u", Defaults.ABLY_VERSION_PARAM, "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.mp, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class PropertyUnit implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final String description;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final String id;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Header header;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final UnitGallery unitGallery;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<RatePlan> ratePlans;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final List<String> matchingFilterIds;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final RoomAmenities roomAmenities;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final RoomHighlights roomHighlights;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final RoomHighlightsV2 roomHighlightsV2;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Feature> features;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final DetailsDialog detailsDialog;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final AvailabilityCallToAction availabilityCallToAction;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final SpaceDetails spaceDetails;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    public final LodgingReview lodgingReview;

    /* renamed from: r, reason: from kotlin metadata and from toString */
    public final ShoppingJoinListContainer shoppingJoinListContainer;

    /* compiled from: PropertyUnit.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/mp$a;", "", "", "__typename", "Loy/t0;", "lodgingAdaptExAnalyticsEvent", "<init>", "(Ljava/lang/String;Loy/t0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/t0;", "()Loy/t0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.mp$a, reason: from toString */
    public static final /* data */ class AdaptExAttemptEvent {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingAdaptExAnalyticsEvent lodgingAdaptExAnalyticsEvent;

        public AdaptExAttemptEvent(@NotNull String __typename, @NotNull LodgingAdaptExAnalyticsEvent lodgingAdaptExAnalyticsEvent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingAdaptExAnalyticsEvent, "lodgingAdaptExAnalyticsEvent");
            this.__typename = __typename;
            this.lodgingAdaptExAnalyticsEvent = lodgingAdaptExAnalyticsEvent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingAdaptExAnalyticsEvent getLodgingAdaptExAnalyticsEvent() {
            return this.lodgingAdaptExAnalyticsEvent;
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
            if (!(other instanceof AdaptExAttemptEvent)) {
                return false;
            }
            AdaptExAttemptEvent adaptExAttemptEvent = (AdaptExAttemptEvent) other;
            return Intrinsics.m123810e(this.__typename, adaptExAttemptEvent.__typename) && Intrinsics.m123810e(this.lodgingAdaptExAnalyticsEvent, adaptExAttemptEvent.lodgingAdaptExAnalyticsEvent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingAdaptExAnalyticsEvent.hashCode();
        }

        @NotNull
        public String toString() {
            return "AdaptExAttemptEvent(__typename=" + this.__typename + ", lodgingAdaptExAnalyticsEvent=" + this.lodgingAdaptExAnalyticsEvent + ")";
        }
    }

    /* compiled from: PropertyUnit.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lsy/mp$b;", "", "", "__typename", "Lsy/f4;", "lodgingButton", "Loy/t8;", "lodgingPlainMessage", "<init>", "(Ljava/lang/String;Lsy/f4;Loy/t8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lsy/f4;", "()Lsy/f4;", "Loy/t8;", "()Loy/t8;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.mp$b, reason: from toString */
    public static final /* data */ class AvailabilityCallToAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final LodgingButton lodgingButton;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final LodgingPlainMessage lodgingPlainMessage;

        public AvailabilityCallToAction(@NotNull String __typename, LodgingButton lodgingButton, LodgingPlainMessage lodgingPlainMessage) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.lodgingButton = lodgingButton;
            this.lodgingPlainMessage = lodgingPlainMessage;
        }

        /* renamed from: a, reason: from getter */
        public final LodgingButton getLodgingButton() {
            return this.lodgingButton;
        }

        /* renamed from: b, reason: from getter */
        public final LodgingPlainMessage getLodgingPlainMessage() {
            return this.lodgingPlainMessage;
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
            if (!(other instanceof AvailabilityCallToAction)) {
                return false;
            }
            AvailabilityCallToAction availabilityCallToAction = (AvailabilityCallToAction) other;
            return Intrinsics.m123810e(this.__typename, availabilityCallToAction.__typename) && Intrinsics.m123810e(this.lodgingButton, availabilityCallToAction.lodgingButton) && Intrinsics.m123810e(this.lodgingPlainMessage, availabilityCallToAction.lodgingPlainMessage);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            LodgingButton lodgingButton = this.lodgingButton;
            int iHashCode2 = (iHashCode + (lodgingButton == null ? 0 : lodgingButton.hashCode())) * 31;
            LodgingPlainMessage lodgingPlainMessage = this.lodgingPlainMessage;
            return iHashCode2 + (lodgingPlainMessage != null ? lodgingPlainMessage.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "AvailabilityCallToAction(__typename=" + this.__typename + ", lodgingButton=" + this.lodgingButton + ", lodgingPlainMessage=" + this.lodgingPlainMessage + ")";
        }
    }

    /* compiled from: PropertyUnit.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0016\u0010\u0017R&\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00028\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010\u0015\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0014\u0010\u0017R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001a\u0010\u000f¨\u0006\u001c"}, m122960d2 = {"Lsy/mp$c;", "", "", "Lsy/mp$f;", "elements", "Lsy/mp$d;", "contents", "", "maxColumns", "<init>", "(Ljava/util/List;Ljava/util/List;I)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "b", "()Ljava/util/List;", "getContents$annotations", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "I", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.mp$c, reason: from toString */
    public static final /* data */ class BodySubSection {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Element> elements;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Content> contents;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final int maxColumns;

        public BodySubSection(@NotNull List<Element> elements, @NotNull List<Content> contents, int i14) {
            Intrinsics.checkNotNullParameter(elements, "elements");
            Intrinsics.checkNotNullParameter(contents, "contents");
            this.elements = elements;
            this.contents = contents;
            this.maxColumns = i14;
        }

        @NotNull
        /* renamed from: a */
        public final List<Content> m220925a() {
            return this.contents;
        }

        @NotNull
        /* renamed from: b */
        public final List<Element> m220926b() {
            return this.elements;
        }

        /* renamed from: c, reason: from getter */
        public final int getMaxColumns() {
            return this.maxColumns;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof BodySubSection)) {
                return false;
            }
            BodySubSection bodySubSection = (BodySubSection) other;
            return Intrinsics.m123810e(this.elements, bodySubSection.elements) && Intrinsics.m123810e(this.contents, bodySubSection.contents) && this.maxColumns == bodySubSection.maxColumns;
        }

        public int hashCode() {
            return (((this.elements.hashCode() * 31) + this.contents.hashCode()) * 31) + Integer.hashCode(this.maxColumns);
        }

        @NotNull
        public String toString() {
            return "BodySubSection(elements=" + this.elements + ", contents=" + this.contents + ", maxColumns=" + this.maxColumns + ")";
        }
    }

    /* compiled from: PropertyUnit.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/mp$d;", "", "", "__typename", "Lsy/te;", "propertyContent", "<init>", "(Ljava/lang/String;Lsy/te;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/te;", "()Lsy/te;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.mp$d, reason: from toString */
    public static final /* data */ class Content {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyContent propertyContent;

        public Content(@NotNull String __typename, @NotNull PropertyContent propertyContent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertyContent, "propertyContent");
            this.__typename = __typename;
            this.propertyContent = propertyContent;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertyContent getPropertyContent() {
            return this.propertyContent;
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
            if (!(other instanceof Content)) {
                return false;
            }
            Content content = (Content) other;
            return Intrinsics.m123810e(this.__typename, content.__typename) && Intrinsics.m123810e(this.propertyContent, content.propertyContent);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.propertyContent.hashCode();
        }

        @NotNull
        public String toString() {
            return "Content(__typename=" + this.__typename + ", propertyContent=" + this.propertyContent + ")";
        }
    }

    /* compiled from: PropertyUnit.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/mp$e;", "", "", "__typename", "Lsy/rr;", "propertyUnitDetailsDialog", "<init>", "(Ljava/lang/String;Lsy/rr;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/rr;", "()Lsy/rr;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.mp$e, reason: from toString */
    public static final /* data */ class DetailsDialog {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final PropertyUnitDetailsDialog propertyUnitDetailsDialog;

        public DetailsDialog(@NotNull String __typename, PropertyUnitDetailsDialog c70893rr) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.propertyUnitDetailsDialog = c70893rr;
        }

        /* renamed from: a, reason: from getter */
        public final PropertyUnitDetailsDialog getPropertyUnitDetailsDialog() {
            return this.propertyUnitDetailsDialog;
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
            if (!(other instanceof DetailsDialog)) {
                return false;
            }
            DetailsDialog detailsDialog = (DetailsDialog) other;
            return Intrinsics.m123810e(this.__typename, detailsDialog.__typename) && Intrinsics.m123810e(this.propertyUnitDetailsDialog, detailsDialog.propertyUnitDetailsDialog);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            PropertyUnitDetailsDialog c70893rr = this.propertyUnitDetailsDialog;
            return iHashCode + (c70893rr == null ? 0 : c70893rr.hashCode());
        }

        @NotNull
        public String toString() {
            return "DetailsDialog(__typename=" + this.__typename + ", propertyUnitDetailsDialog=" + this.propertyUnitDetailsDialog + ")";
        }
    }

    /* compiled from: PropertyUnit.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lsy/mp$f;", "", "", "__typename", "Lge/r2;", "egdsElement", "Lsy/te;", "propertyContent", "<init>", "(Ljava/lang/String;Lge/r2;Lsy/te;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lge/r2;", "()Lge/r2;", "Lsy/te;", "()Lsy/te;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.mp$f, reason: from toString */
    public static final /* data */ class Element {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EgdsElement egdsElement;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final PropertyContent propertyContent;

        public Element(@NotNull String __typename, EgdsElement egdsElement, PropertyContent propertyContent) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.egdsElement = egdsElement;
            this.propertyContent = propertyContent;
        }

        /* renamed from: a, reason: from getter */
        public final EgdsElement getEgdsElement() {
            return this.egdsElement;
        }

        /* renamed from: b, reason: from getter */
        public final PropertyContent getPropertyContent() {
            return this.propertyContent;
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
            if (!(other instanceof Element)) {
                return false;
            }
            Element element = (Element) other;
            return Intrinsics.m123810e(this.__typename, element.__typename) && Intrinsics.m123810e(this.egdsElement, element.egdsElement) && Intrinsics.m123810e(this.propertyContent, element.propertyContent);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EgdsElement egdsElement = this.egdsElement;
            int iHashCode2 = (iHashCode + (egdsElement == null ? 0 : egdsElement.hashCode())) * 31;
            PropertyContent propertyContent = this.propertyContent;
            return iHashCode2 + (propertyContent != null ? propertyContent.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Element(__typename=" + this.__typename + ", egdsElement=" + this.egdsElement + ", propertyContent=" + this.propertyContent + ")";
        }
    }

    /* compiled from: PropertyUnit.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\"\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0016\u0010\u0017\u0012\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0013\u0010\u0018R\"\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u0015\u0010\u001b\u0012\u0004\b\u001d\u0010\u001a\u001a\u0004\b\u0016\u0010\u001c¨\u0006\u001e"}, m122960d2 = {"Lsy/mp$g;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lsy/mp$h;", "graphic", "Lsy/mp$m;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lsy/mp$h;Lsy/mp$m;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lsy/mp$h;", "()Lsy/mp$h;", "getGraphic$annotations", "()V", "Lsy/mp$m;", "()Lsy/mp$m;", "getIcon$annotations", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.mp$g, reason: from toString */
    public static final /* data */ class Feature {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Graphic graphic;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Icon1 icon;

        public Feature(@NotNull String text, Graphic graphic, Icon1 icon1) {
            Intrinsics.checkNotNullParameter(text, "text");
            this.text = text;
            this.graphic = graphic;
            this.icon = icon1;
        }

        /* renamed from: a, reason: from getter */
        public final Graphic getGraphic() {
            return this.graphic;
        }

        /* renamed from: b, reason: from getter */
        public final Icon1 getIcon() {
            return this.icon;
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
            if (!(other instanceof Feature)) {
                return false;
            }
            Feature feature = (Feature) other;
            return Intrinsics.m123810e(this.text, feature.text) && Intrinsics.m123810e(this.graphic, feature.graphic) && Intrinsics.m123810e(this.icon, feature.icon);
        }

        public int hashCode() {
            int iHashCode = this.text.hashCode() * 31;
            Graphic graphic = this.graphic;
            int iHashCode2 = (iHashCode + (graphic == null ? 0 : graphic.hashCode())) * 31;
            Icon1 icon1 = this.icon;
            return iHashCode2 + (icon1 != null ? icon1.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Feature(text=" + this.text + ", graphic=" + this.graphic + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: PropertyUnit.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lsy/mp$h;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "Lke/n2;", "mark", "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;Lke/n2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "Lke/n2;", "()Lke/n2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.mp$h, reason: from toString */
    public static final /* data */ class Graphic {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final com.bex.graphqlmodels.egds.fragment.Icon icon;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Mark mark;

        public Graphic(@NotNull String __typename, com.bex.graphqlmodels.egds.fragment.Icon icon, Mark mark) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.icon = icon;
            this.mark = mark;
        }

        /* renamed from: a, reason: from getter */
        public final com.bex.graphqlmodels.egds.fragment.Icon getIcon() {
            return this.icon;
        }

        /* renamed from: b, reason: from getter */
        public final Mark getMark() {
            return this.mark;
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
            if (!(other instanceof Graphic)) {
                return false;
            }
            Graphic graphic = (Graphic) other;
            return Intrinsics.m123810e(this.__typename, graphic.__typename) && Intrinsics.m123810e(this.icon, graphic.icon) && Intrinsics.m123810e(this.mark, graphic.mark);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            com.bex.graphqlmodels.egds.fragment.Icon icon = this.icon;
            int iHashCode2 = (iHashCode + (icon == null ? 0 : icon.hashCode())) * 31;
            Mark mark = this.mark;
            return iHashCode2 + (mark != null ? mark.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Graphic(__typename=" + this.__typename + ", icon=" + this.icon + ", mark=" + this.mark + ")";
        }
    }

    /* compiled from: PropertyUnit.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/mp$i;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "Lsy/mp$o;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lsy/mp$o;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/mp$o;", "()Lsy/mp$o;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.mp$i, reason: from toString */
    public static final /* data */ class Header1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String text;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Icon icon;

        public Header1(String str, Icon icon) {
            this.text = str;
            this.icon = icon;
        }

        /* renamed from: a, reason: from getter */
        public final Icon getIcon() {
            return this.icon;
        }

        /* renamed from: b, reason: from getter */
        public final String getText() {
            return this.text;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Header1)) {
                return false;
            }
            Header1 header1 = (Header1) other;
            return Intrinsics.m123810e(this.text, header1.text) && Intrinsics.m123810e(this.icon, header1.icon);
        }

        public int hashCode() {
            String str = this.text;
            int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
            Icon icon = this.icon;
            return iHashCode + (icon != null ? icon.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Header1(text=" + this.text + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: PropertyUnit.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/mp$j;", "", "", "__typename", "Loy/d8;", "lodgingHeader", "<init>", "(Ljava/lang/String;Loy/d8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/d8;", "()Loy/d8;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.mp$j, reason: from toString */
    public static final /* data */ class Header2 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingHeader lodgingHeader;

        public Header2(@NotNull String __typename, @NotNull LodgingHeader lodgingHeader) {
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
            if (!(other instanceof Header2)) {
                return false;
            }
            Header2 header2 = (Header2) other;
            return Intrinsics.m123810e(this.__typename, header2.__typename) && Intrinsics.m123810e(this.lodgingHeader, header2.lodgingHeader);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingHeader.hashCode();
        }

        @NotNull
        public String toString() {
            return "Header2(__typename=" + this.__typename + ", lodgingHeader=" + this.lodgingHeader + ")";
        }
    }

    /* compiled from: PropertyUnit.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/mp$k;", "", "", "__typename", "Loy/d8;", "lodgingHeader", "<init>", "(Ljava/lang/String;Loy/d8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Loy/d8;", "()Loy/d8;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.mp$k, reason: from toString */
    public static final /* data */ class Header3 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingHeader lodgingHeader;

        public Header3(@NotNull String __typename, @NotNull LodgingHeader lodgingHeader) {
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
            if (!(other instanceof Header3)) {
                return false;
            }
            Header3 header3 = (Header3) other;
            return Intrinsics.m123810e(this.__typename, header3.__typename) && Intrinsics.m123810e(this.lodgingHeader, header3.lodgingHeader);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingHeader.hashCode();
        }

        @NotNull
        public String toString() {
            return "Header3(__typename=" + this.__typename + ", lodgingHeader=" + this.lodgingHeader + ")";
        }
    }

    /* compiled from: PropertyUnit.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lsy/mp$l;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.mp$l, reason: from toString */
    public static final /* data */ class Header {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String text;

        public Header(String str) {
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
            return (other instanceof Header) && Intrinsics.m123810e(this.text, ((Header) other).text);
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
            return "Header(text=" + this.text + ")";
        }
    }

    /* compiled from: PropertyUnit.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Lsy/mp$m;", "", "", "id", "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.mp$m, reason: from toString */
    public static final /* data */ class Icon1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        public Icon1(@NotNull String id4) {
            Intrinsics.checkNotNullParameter(id4, "id");
            this.id = id4;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final String getId() {
            return this.id;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Icon1) && Intrinsics.m123810e(this.id, ((Icon1) other).id);
        }

        public int hashCode() {
            return this.id.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon1(id=" + this.id + ")";
        }
    }

    /* compiled from: PropertyUnit.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/mp$n;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.mp$n, reason: from toString */
    public static final /* data */ class Icon2 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final com.bex.graphqlmodels.egds.fragment.Icon icon;

        public Icon2(@NotNull String __typename, @NotNull com.bex.graphqlmodels.egds.fragment.Icon icon) {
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
            if (!(other instanceof Icon2)) {
                return false;
            }
            Icon2 icon2 = (Icon2) other;
            return Intrinsics.m123810e(this.__typename, icon2.__typename) && Intrinsics.m123810e(this.icon, icon2.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon2(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: PropertyUnit.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/mp$o;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.mp$o, reason: from toString */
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

    /* compiled from: PropertyUnit.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/mp$p;", "", "", "__typename", "Lsy/t8;", "lodgingReviewSection", "<init>", "(Ljava/lang/String;Lsy/t8;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/t8;", "()Lsy/t8;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.mp$p, reason: from toString */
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

    /* compiled from: PropertyUnit.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/mp$q;", "", "", "__typename", "Lsy/qt;", "ratePlan", "<init>", "(Ljava/lang/String;Lsy/qt;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/qt;", "()Lsy/qt;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.mp$q, reason: from toString */
    public static final /* data */ class RatePlan {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final sy.RatePlan ratePlan;

        public RatePlan(@NotNull String __typename, @NotNull sy.RatePlan ratePlan) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(ratePlan, "ratePlan");
            this.__typename = __typename;
            this.ratePlan = ratePlan;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final sy.RatePlan getRatePlan() {
            return this.ratePlan;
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
            if (!(other instanceof RatePlan)) {
                return false;
            }
            RatePlan ratePlan = (RatePlan) other;
            return Intrinsics.m123810e(this.__typename, ratePlan.__typename) && Intrinsics.m123810e(this.ratePlan, ratePlan.ratePlan);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.ratePlan.hashCode();
        }

        @NotNull
        public String toString() {
            return "RatePlan(__typename=" + this.__typename + ", ratePlan=" + this.ratePlan + ")";
        }
    }

    /* compiled from: PropertyUnit.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lsy/mp$r;", "", "Lsy/mp$i;", "header", "", "Lsy/mp$c;", "bodySubSections", "<init>", "(Lsy/mp$i;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsy/mp$i;", "b", "()Lsy/mp$i;", "Ljava/util/List;", "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.mp$r, reason: from toString */
    public static final /* data */ class RoomAmenities {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Header1 header;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<BodySubSection> bodySubSections;

        public RoomAmenities(Header1 header1, @NotNull List<BodySubSection> bodySubSections) {
            Intrinsics.checkNotNullParameter(bodySubSections, "bodySubSections");
            this.header = header1;
            this.bodySubSections = bodySubSections;
        }

        @NotNull
        /* renamed from: a */
        public final List<BodySubSection> m220957a() {
            return this.bodySubSections;
        }

        /* renamed from: b, reason: from getter */
        public final Header1 getHeader() {
            return this.header;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof RoomAmenities)) {
                return false;
            }
            RoomAmenities roomAmenities = (RoomAmenities) other;
            return Intrinsics.m123810e(this.header, roomAmenities.header) && Intrinsics.m123810e(this.bodySubSections, roomAmenities.bodySubSections);
        }

        public int hashCode() {
            Header1 header1 = this.header;
            return ((header1 == null ? 0 : header1.hashCode()) * 31) + this.bodySubSections.hashCode();
        }

        @NotNull
        public String toString() {
            return "RoomAmenities(header=" + this.header + ", bodySubSections=" + this.bodySubSections + ")";
        }
    }

    /* compiled from: PropertyUnit.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000e\b\u0086\b\u0018\u00002\u00020\u0001B1\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0006\u0012\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u0010\u001a\u00020\u000fHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u000eR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u0019\u0010\u001bR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u001d\u001a\u0004\b\u0016\u0010\u001eR\u0017\u0010\n\u001a\u00020\t8\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u001f\u001a\u0004\b\u001c\u0010 ¨\u0006!"}, m122960d2 = {"Lsy/mp$s;", "", "", "__typename", "Lsy/mp$j;", "header", "", "Lsy/mp$a;", "adaptExAttemptEvents", "Loy/wc;", "propertyInfoContentItems", "<init>", "(Ljava/lang/String;Lsy/mp$j;Ljava/util/List;Loy/wc;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "d", "b", "Lsy/mp$j;", "()Lsy/mp$j;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "Loy/wc;", "()Loy/wc;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.mp$s, reason: from toString */
    public static final /* data */ class RoomHighlights {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Header2 header;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final List<AdaptExAttemptEvent> adaptExAttemptEvents;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyInfoContentItems propertyInfoContentItems;

        public RoomHighlights(@NotNull String __typename, Header2 header2, List<AdaptExAttemptEvent> list, @NotNull PropertyInfoContentItems propertyInfoContentItems) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertyInfoContentItems, "propertyInfoContentItems");
            this.__typename = __typename;
            this.header = header2;
            this.adaptExAttemptEvents = list;
            this.propertyInfoContentItems = propertyInfoContentItems;
        }

        /* renamed from: a */
        public final List<AdaptExAttemptEvent> m220959a() {
            return this.adaptExAttemptEvents;
        }

        /* renamed from: b, reason: from getter */
        public final Header2 getHeader() {
            return this.header;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final PropertyInfoContentItems getPropertyInfoContentItems() {
            return this.propertyInfoContentItems;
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
            if (!(other instanceof RoomHighlights)) {
                return false;
            }
            RoomHighlights roomHighlights = (RoomHighlights) other;
            return Intrinsics.m123810e(this.__typename, roomHighlights.__typename) && Intrinsics.m123810e(this.header, roomHighlights.header) && Intrinsics.m123810e(this.adaptExAttemptEvents, roomHighlights.adaptExAttemptEvents) && Intrinsics.m123810e(this.propertyInfoContentItems, roomHighlights.propertyInfoContentItems);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            Header2 header2 = this.header;
            int iHashCode2 = (iHashCode + (header2 == null ? 0 : header2.hashCode())) * 31;
            List<AdaptExAttemptEvent> list = this.adaptExAttemptEvents;
            return ((iHashCode2 + (list != null ? list.hashCode() : 0)) * 31) + this.propertyInfoContentItems.hashCode();
        }

        @NotNull
        public String toString() {
            return "RoomHighlights(__typename=" + this.__typename + ", header=" + this.header + ", adaptExAttemptEvents=" + this.adaptExAttemptEvents + ", propertyInfoContentItems=" + this.propertyInfoContentItems + ")";
        }
    }

    /* compiled from: PropertyUnit.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/mp$t;", "", "", "__typename", "Lsy/l3;", "highlightedAttributesSection", "<init>", "(Ljava/lang/String;Lsy/l3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/l3;", "()Lsy/l3;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.mp$t, reason: from toString */
    public static final /* data */ class RoomHighlightsV2 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final HighlightedAttributesSection highlightedAttributesSection;

        public RoomHighlightsV2(@NotNull String __typename, @NotNull HighlightedAttributesSection highlightedAttributesSection) {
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
            if (!(other instanceof RoomHighlightsV2)) {
                return false;
            }
            RoomHighlightsV2 roomHighlightsV2 = (RoomHighlightsV2) other;
            return Intrinsics.m123810e(this.__typename, roomHighlightsV2.__typename) && Intrinsics.m123810e(this.highlightedAttributesSection, roomHighlightsV2.highlightedAttributesSection);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.highlightedAttributesSection.hashCode();
        }

        @NotNull
        public String toString() {
            return "RoomHighlightsV2(__typename=" + this.__typename + ", highlightedAttributesSection=" + this.highlightedAttributesSection + ")";
        }
    }

    /* compiled from: PropertyUnit.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/mp$u;", "", "", "__typename", "Lzx/k0;", "shoppingProductJoinListContainer", "<init>", "(Ljava/lang/String;Lzx/k0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzx/k0;", "()Lzx/k0;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.mp$u, reason: from toString */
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

    /* compiled from: PropertyUnit.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u001f\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u001f\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lsy/mp$v;", "", "", "name", "", "description", "Lsy/mp$n;", "icons", "<init>", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Ljava/util/List;", "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.mp$v, reason: from toString */
    public static final /* data */ class Space {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String name;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List<String> description;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final List<Icon2> icons;

        public Space(@NotNull String name, List<String> list, List<Icon2> list2) {
            Intrinsics.checkNotNullParameter(name, "name");
            this.name = name;
            this.description = list;
            this.icons = list2;
        }

        /* renamed from: a */
        public final List<String> m220967a() {
            return this.description;
        }

        /* renamed from: b */
        public final List<Icon2> m220968b() {
            return this.icons;
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final String getName() {
            return this.name;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Space)) {
                return false;
            }
            Space space = (Space) other;
            return Intrinsics.m123810e(this.name, space.name) && Intrinsics.m123810e(this.description, space.description) && Intrinsics.m123810e(this.icons, space.icons);
        }

        public int hashCode() {
            int iHashCode = this.name.hashCode() * 31;
            List<String> list = this.description;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            List<Icon2> list2 = this.icons;
            return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Space(name=" + this.name + ", description=" + this.description + ", icons=" + this.icons + ")";
        }
    }

    /* compiled from: PropertyUnit.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\n\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u0004\u0012\u000e\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u0004¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0012\u001a\u00020\u00112\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0014\u0010\u0015\u001a\u0004\b\u0014\u0010\u0016R\u001f\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u001f\u0010\b\u001a\n\u0012\u0004\u0012\u00020\u0007\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u0018\u001a\u0004\b\u0017\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lsy/mp$w;", "", "Lsy/mp$k;", "header", "", "", OTUXParamsKeys.OT_UX_SUMMARY, "Lsy/mp$v;", "spaces", "<init>", "(Lsy/mp$k;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lsy/mp$k;", "()Lsy/mp$k;", "b", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.mp$w, reason: from toString */
    public static final /* data */ class SpaceDetails {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Header3 header;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final List<String> summary;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final List<Space> spaces;

        public SpaceDetails(@NotNull Header3 header, List<String> list, List<Space> list2) {
            Intrinsics.checkNotNullParameter(header, "header");
            this.header = header;
            this.summary = list;
            this.spaces = list2;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Header3 getHeader() {
            return this.header;
        }

        /* renamed from: b */
        public final List<Space> m220971b() {
            return this.spaces;
        }

        /* renamed from: c */
        public final List<String> m220972c() {
            return this.summary;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof SpaceDetails)) {
                return false;
            }
            SpaceDetails spaceDetails = (SpaceDetails) other;
            return Intrinsics.m123810e(this.header, spaceDetails.header) && Intrinsics.m123810e(this.summary, spaceDetails.summary) && Intrinsics.m123810e(this.spaces, spaceDetails.spaces);
        }

        public int hashCode() {
            int iHashCode = this.header.hashCode() * 31;
            List<String> list = this.summary;
            int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
            List<Space> list2 = this.spaces;
            return iHashCode2 + (list2 != null ? list2.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "SpaceDetails(header=" + this.header + ", summary=" + this.summary + ", spaces=" + this.spaces + ")";
        }
    }

    /* compiled from: PropertyUnit.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lsy/mp$x;", "", "", "__typename", "Lsy/ok;", "propertyImageGallery", "<init>", "(Ljava/lang/String;Lsy/ok;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lsy/ok;", "()Lsy/ok;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sy.mp$x, reason: from toString */
    public static final /* data */ class UnitGallery {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final PropertyImageGallery propertyImageGallery;

        public UnitGallery(@NotNull String __typename, @NotNull PropertyImageGallery propertyImageGallery) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(propertyImageGallery, "propertyImageGallery");
            this.__typename = __typename;
            this.propertyImageGallery = propertyImageGallery;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final PropertyImageGallery getPropertyImageGallery() {
            return this.propertyImageGallery;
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
            if (!(other instanceof UnitGallery)) {
                return false;
            }
            UnitGallery unitGallery = (UnitGallery) other;
            return Intrinsics.m123810e(this.__typename, unitGallery.__typename) && Intrinsics.m123810e(this.propertyImageGallery, unitGallery.propertyImageGallery);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.propertyImageGallery.hashCode();
        }

        @NotNull
        public String toString() {
            return "UnitGallery(__typename=" + this.__typename + ", propertyImageGallery=" + this.propertyImageGallery + ")";
        }
    }

    public PropertyUnit(String str, @NotNull String id4, Header header, UnitGallery unitGallery, @NotNull List<RatePlan> ratePlans, List<String> list, RoomAmenities roomAmenities, RoomHighlights roomHighlights, RoomHighlightsV2 roomHighlightsV2, @NotNull List<Feature> features, DetailsDialog detailsDialog, AvailabilityCallToAction availabilityCallToAction, SpaceDetails spaceDetails, LodgingReview lodgingReview, ShoppingJoinListContainer shoppingJoinListContainer) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(ratePlans, "ratePlans");
        Intrinsics.checkNotNullParameter(features, "features");
        this.description = str;
        this.id = id4;
        this.header = header;
        this.unitGallery = unitGallery;
        this.ratePlans = ratePlans;
        this.matchingFilterIds = list;
        this.roomAmenities = roomAmenities;
        this.roomHighlights = roomHighlights;
        this.roomHighlightsV2 = roomHighlightsV2;
        this.features = features;
        this.detailsDialog = detailsDialog;
        this.availabilityCallToAction = availabilityCallToAction;
        this.spaceDetails = spaceDetails;
        this.lodgingReview = lodgingReview;
        this.shoppingJoinListContainer = shoppingJoinListContainer;
    }

    /* renamed from: a, reason: from getter */
    public final AvailabilityCallToAction getAvailabilityCallToAction() {
        return this.availabilityCallToAction;
    }

    /* renamed from: b, reason: from getter */
    public final String getDescription() {
        return this.description;
    }

    /* renamed from: c, reason: from getter */
    public final DetailsDialog getDetailsDialog() {
        return this.detailsDialog;
    }

    @NotNull
    /* renamed from: d */
    public final List<Feature> m220908d() {
        return this.features;
    }

    /* renamed from: e, reason: from getter */
    public final Header getHeader() {
        return this.header;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PropertyUnit)) {
            return false;
        }
        PropertyUnit propertyUnit = (PropertyUnit) other;
        return Intrinsics.m123810e(this.description, propertyUnit.description) && Intrinsics.m123810e(this.id, propertyUnit.id) && Intrinsics.m123810e(this.header, propertyUnit.header) && Intrinsics.m123810e(this.unitGallery, propertyUnit.unitGallery) && Intrinsics.m123810e(this.ratePlans, propertyUnit.ratePlans) && Intrinsics.m123810e(this.matchingFilterIds, propertyUnit.matchingFilterIds) && Intrinsics.m123810e(this.roomAmenities, propertyUnit.roomAmenities) && Intrinsics.m123810e(this.roomHighlights, propertyUnit.roomHighlights) && Intrinsics.m123810e(this.roomHighlightsV2, propertyUnit.roomHighlightsV2) && Intrinsics.m123810e(this.features, propertyUnit.features) && Intrinsics.m123810e(this.detailsDialog, propertyUnit.detailsDialog) && Intrinsics.m123810e(this.availabilityCallToAction, propertyUnit.availabilityCallToAction) && Intrinsics.m123810e(this.spaceDetails, propertyUnit.spaceDetails) && Intrinsics.m123810e(this.lodgingReview, propertyUnit.lodgingReview) && Intrinsics.m123810e(this.shoppingJoinListContainer, propertyUnit.shoppingJoinListContainer);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final String getId() {
        return this.id;
    }

    /* renamed from: g, reason: from getter */
    public final LodgingReview getLodgingReview() {
        return this.lodgingReview;
    }

    /* renamed from: h */
    public final List<String> m220912h() {
        return this.matchingFilterIds;
    }

    public int hashCode() {
        String str = this.description;
        int iHashCode = (((str == null ? 0 : str.hashCode()) * 31) + this.id.hashCode()) * 31;
        Header header = this.header;
        int iHashCode2 = (iHashCode + (header == null ? 0 : header.hashCode())) * 31;
        UnitGallery unitGallery = this.unitGallery;
        int iHashCode3 = (((iHashCode2 + (unitGallery == null ? 0 : unitGallery.hashCode())) * 31) + this.ratePlans.hashCode()) * 31;
        List<String> list = this.matchingFilterIds;
        int iHashCode4 = (iHashCode3 + (list == null ? 0 : list.hashCode())) * 31;
        RoomAmenities roomAmenities = this.roomAmenities;
        int iHashCode5 = (iHashCode4 + (roomAmenities == null ? 0 : roomAmenities.hashCode())) * 31;
        RoomHighlights roomHighlights = this.roomHighlights;
        int iHashCode6 = (iHashCode5 + (roomHighlights == null ? 0 : roomHighlights.hashCode())) * 31;
        RoomHighlightsV2 roomHighlightsV2 = this.roomHighlightsV2;
        int iHashCode7 = (((iHashCode6 + (roomHighlightsV2 == null ? 0 : roomHighlightsV2.hashCode())) * 31) + this.features.hashCode()) * 31;
        DetailsDialog detailsDialog = this.detailsDialog;
        int iHashCode8 = (iHashCode7 + (detailsDialog == null ? 0 : detailsDialog.hashCode())) * 31;
        AvailabilityCallToAction availabilityCallToAction = this.availabilityCallToAction;
        int iHashCode9 = (iHashCode8 + (availabilityCallToAction == null ? 0 : availabilityCallToAction.hashCode())) * 31;
        SpaceDetails spaceDetails = this.spaceDetails;
        int iHashCode10 = (iHashCode9 + (spaceDetails == null ? 0 : spaceDetails.hashCode())) * 31;
        LodgingReview lodgingReview = this.lodgingReview;
        int iHashCode11 = (iHashCode10 + (lodgingReview == null ? 0 : lodgingReview.hashCode())) * 31;
        ShoppingJoinListContainer shoppingJoinListContainer = this.shoppingJoinListContainer;
        return iHashCode11 + (shoppingJoinListContainer != null ? shoppingJoinListContainer.hashCode() : 0);
    }

    @NotNull
    /* renamed from: i */
    public final List<RatePlan> m220913i() {
        return this.ratePlans;
    }

    /* renamed from: j, reason: from getter */
    public final RoomAmenities getRoomAmenities() {
        return this.roomAmenities;
    }

    /* renamed from: k, reason: from getter */
    public final RoomHighlights getRoomHighlights() {
        return this.roomHighlights;
    }

    /* renamed from: l, reason: from getter */
    public final RoomHighlightsV2 getRoomHighlightsV2() {
        return this.roomHighlightsV2;
    }

    /* renamed from: m, reason: from getter */
    public final ShoppingJoinListContainer getShoppingJoinListContainer() {
        return this.shoppingJoinListContainer;
    }

    /* renamed from: n, reason: from getter */
    public final SpaceDetails getSpaceDetails() {
        return this.spaceDetails;
    }

    /* renamed from: o, reason: from getter */
    public final UnitGallery getUnitGallery() {
        return this.unitGallery;
    }

    @NotNull
    public String toString() {
        return "PropertyUnit(description=" + this.description + ", id=" + this.id + ", header=" + this.header + ", unitGallery=" + this.unitGallery + ", ratePlans=" + this.ratePlans + ", matchingFilterIds=" + this.matchingFilterIds + ", roomAmenities=" + this.roomAmenities + ", roomHighlights=" + this.roomHighlights + ", roomHighlightsV2=" + this.roomHighlightsV2 + ", features=" + this.features + ", detailsDialog=" + this.detailsDialog + ", availabilityCallToAction=" + this.availabilityCallToAction + ", spaceDetails=" + this.spaceDetails + ", lodgingReview=" + this.lodgingReview + ", shoppingJoinListContainer=" + this.shoppingJoinListContainer + ")";
    }
}
