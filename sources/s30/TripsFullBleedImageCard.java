package s30;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import java.util.List;
import ke.Image;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.ox1;
import md0.zs3;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsFullBleedImageCard.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b(\b\u0086\b\u0018\u00002\u00020\u0001:\r@,)>.<-B086:4B¯\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0002\u0012\u000e\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\u000e\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u0005\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u0005\u0012\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u0005\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0015\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017\u0012\u000e\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u0005\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u001b¢\u0006\u0004\b\u001d\u0010\u001eJ\u0010\u0010\u001f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u001f\u0010 J\u0010\u0010\"\u001a\u00020!HÖ\u0001¢\u0006\u0004\b\"\u0010#J\u001a\u0010'\u001a\u00020&2\b\u0010%\u001a\u0004\u0018\u00010$HÖ\u0003¢\u0006\u0004\b'\u0010(R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010 R\u0019\u0010\u0004\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b,\u0010*\u001a\u0004\b-\u0010 R(\u0010\u0006\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b.\u0010/\u0012\u0004\b2\u00103\u001a\u0004\b0\u00101R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b4\u00105\u001a\u0004\b6\u00107R(\u0010\n\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\u00058\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b8\u0010/\u0012\u0004\b9\u00103\u001a\u0004\b,\u00101R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b:\u0010;\u001a\u0004\b<\u0010=R\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b>\u0010/\u001a\u0004\b4\u00101R\u001f\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u000f\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b-\u0010/\u001a\u0004\b)\u00101R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b0\u0010?\u001a\u0004\b@\u0010AR\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\bB\u0010C\u001a\u0004\b8\u0010DR\u0019\u0010\u0016\u001a\u0004\u0018\u00010\u00158\u0006¢\u0006\f\n\u0004\b+\u0010E\u001a\u0004\bB\u0010FR\u0019\u0010\u0018\u001a\u0004\u0018\u00010\u00178\u0006¢\u0006\f\n\u0004\bG\u0010H\u001a\u0004\b:\u0010IR\u001f\u0010\u001a\u001a\n\u0012\u0004\u0012\u00020\u0019\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\bJ\u0010/\u001a\u0004\b.\u00101R\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u001b8\u0006¢\u0006\f\n\u0004\bK\u0010L\u001a\u0004\b>\u0010M¨\u0006N"}, m122960d2 = {"Ls30/fb;", "Lma/m0;", "", "__typename", "primary", "", "secondaries", "Ls30/fb$b;", Constants.HOTEL_FILTER_ACCESSIBILITY, "Ls30/fb$e;", "badges", "Ls30/fb$d;", "background", "Ls30/fb$j;", "icons", "Ls30/fb$f;", "badgeList", "Ls30/fb$c;", "action", "Ls30/fb$k;", "impressionTracking", "Ls30/fb$m;", "tripsViewContentItem", "Ls30/fb$l;", "inviteButton", "Ls30/fb$h;", "enrichedSecondaries", "Lmd0/ox1;", "layout", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ls30/fb$b;Ljava/util/List;Ls30/fb$d;Ljava/util/List;Ljava/util/List;Ls30/fb$c;Ls30/fb$k;Ls30/fb$m;Ls30/fb$l;Ljava/util/List;Lmd0/ox1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "n", "e", "k", PhoneLaunchActivity.TAG, "Ljava/util/List;", "l", "()Ljava/util/List;", "getSecondaries$annotations", "()V", "g", "Ls30/fb$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ls30/fb$b;", "h", "getBadges$annotations", "i", "Ls30/fb$d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ls30/fb$d;", "j", "Ls30/fb$c;", "b", "()Ls30/fb$c;", "m", "Ls30/fb$k;", "()Ls30/fb$k;", "Ls30/fb$m;", "()Ls30/fb$m;", "o", "Ls30/fb$l;", "()Ls30/fb$l;", "p", "q", "Lmd0/ox1;", "()Lmd0/ox1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.fb, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsFullBleedImageCard implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String __typename;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String primary;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final List<String> secondaries;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final Accessibility accessibility;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final List<Badge> badges;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final Background background;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final List<Icon> icons;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final List<BadgeList> badgeList;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final Action action;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final ImpressionTracking impressionTracking;

    /* renamed from: n, reason: from kotlin metadata and from toString */
    public final TripsViewContentItem tripsViewContentItem;

    /* renamed from: o, reason: from kotlin metadata and from toString */
    public final InviteButton inviteButton;

    /* renamed from: p, reason: from kotlin metadata and from toString */
    public final List<EnrichedSecondary> enrichedSecondaries;

    /* renamed from: q, reason: from kotlin metadata and from toString */
    public final ox1 layout;

    /* compiled from: TripsFullBleedImageCard.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Ls30/fb$a;", "", "", PillElement.JSON_PROPERTY_LABEL, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.fb$a, reason: from toString */
    public static final /* data */ class Accessibility1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String label;

        public Accessibility1(String str) {
            this.label = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Accessibility1) && Intrinsics.m123810e(this.label, ((Accessibility1) other).label);
        }

        public int hashCode() {
            String str = this.label;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "Accessibility1(label=" + this.label + ")";
        }
    }

    /* compiled from: TripsFullBleedImageCard.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0086\b\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u001a\u0010\r\u001a\u00020\f2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\r\u0010\u000eR\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0010\u001a\u0004\b\u000f\u0010\u0007¨\u0006\u0011"}, m122960d2 = {"Ls30/fb$b;", "", "", PillElement.JSON_PROPERTY_LABEL, "<init>", "(Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.fb$b, reason: from toString */
    public static final /* data */ class Accessibility {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final String label;

        public Accessibility(String str) {
            this.label = str;
        }

        /* renamed from: a, reason: from getter */
        public final String getLabel() {
            return this.label;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Accessibility) && Intrinsics.m123810e(this.label, ((Accessibility) other).label);
        }

        public int hashCode() {
            String str = this.label;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public String toString() {
            return "Accessibility(label=" + this.label + ")";
        }
    }

    /* compiled from: TripsFullBleedImageCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/fb$c;", "", "", "__typename", "Ls30/k2;", "tripsActionOrActionContainerAction", "<init>", "(Ljava/lang/String;Ls30/k2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/k2;", "()Ls30/k2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.fb$c, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsActionOrActionContainerAction tripsActionOrActionContainerAction;

        public Action(@NotNull String __typename, @NotNull TripsActionOrActionContainerAction tripsActionOrActionContainerAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsActionOrActionContainerAction, "tripsActionOrActionContainerAction");
            this.__typename = __typename;
            this.tripsActionOrActionContainerAction = tripsActionOrActionContainerAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsActionOrActionContainerAction getTripsActionOrActionContainerAction() {
            return this.tripsActionOrActionContainerAction;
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
            if (!(other instanceof Action)) {
                return false;
            }
            Action action = (Action) other;
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.tripsActionOrActionContainerAction, action.tripsActionOrActionContainerAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsActionOrActionContainerAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", tripsActionOrActionContainerAction=" + this.tripsActionOrActionContainerAction + ")";
        }
    }

    /* compiled from: TripsFullBleedImageCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/fb$d;", "", "", "__typename", "Lke/c2;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "<init>", "(Ljava/lang/String;Lke/c2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/c2;", "()Lke/c2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.fb$d, reason: from toString */
    public static final /* data */ class Background {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Image image;

        public Background(@NotNull String __typename, @NotNull Image image) {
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
            if (!(other instanceof Background)) {
                return false;
            }
            Background background = (Background) other;
            return Intrinsics.m123810e(this.__typename, background.__typename) && Intrinsics.m123810e(this.image, background.image);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.image.hashCode();
        }

        @NotNull
        public String toString() {
            return "Background(__typename=" + this.__typename + ", image=" + this.image + ")";
        }
    }

    /* compiled from: TripsFullBleedImageCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/fb$e;", "", "", "__typename", "Ls30/a3;", "tripsBadge", "<init>", "(Ljava/lang/String;Ls30/a3;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/a3;", "()Ls30/a3;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.fb$e, reason: from toString */
    public static final /* data */ class Badge {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsBadge tripsBadge;

        public Badge(@NotNull String __typename, @NotNull TripsBadge tripsBadge) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsBadge, "tripsBadge");
            this.__typename = __typename;
            this.tripsBadge = tripsBadge;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsBadge getTripsBadge() {
            return this.tripsBadge;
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
            return Intrinsics.m123810e(this.__typename, badge.__typename) && Intrinsics.m123810e(this.tripsBadge, badge.tripsBadge);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsBadge.hashCode();
        }

        @NotNull
        public String toString() {
            return "Badge(__typename=" + this.__typename + ", tripsBadge=" + this.tripsBadge + ")";
        }
    }

    /* compiled from: TripsFullBleedImageCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/fb$f;", "", "", "__typename", "Ls30/d9;", "tripsEgdsBadge", "<init>", "(Ljava/lang/String;Ls30/d9;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/d9;", "()Ls30/d9;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.fb$f, reason: from toString */
    public static final /* data */ class BadgeList {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsEgdsBadge tripsEgdsBadge;

        public BadgeList(@NotNull String __typename, @NotNull TripsEgdsBadge tripsEgdsBadge) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsEgdsBadge, "tripsEgdsBadge");
            this.__typename = __typename;
            this.tripsEgdsBadge = tripsEgdsBadge;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsEgdsBadge getTripsEgdsBadge() {
            return this.tripsEgdsBadge;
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
            if (!(other instanceof BadgeList)) {
                return false;
            }
            BadgeList badgeList = (BadgeList) other;
            return Intrinsics.m123810e(this.__typename, badgeList.__typename) && Intrinsics.m123810e(this.tripsEgdsBadge, badgeList.tripsEgdsBadge);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsEgdsBadge.hashCode();
        }

        @NotNull
        public String toString() {
            return "BadgeList(__typename=" + this.__typename + ", tripsEgdsBadge=" + this.tripsEgdsBadge + ")";
        }
    }

    /* compiled from: TripsFullBleedImageCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/fb$g;", "", "", "__typename", "Ls30/k2;", "tripsActionOrActionContainerAction", "<init>", "(Ljava/lang/String;Ls30/k2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/k2;", "()Ls30/k2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.fb$g, reason: from toString */
    public static final /* data */ class ButtonAction {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsActionOrActionContainerAction tripsActionOrActionContainerAction;

        public ButtonAction(@NotNull String __typename, @NotNull TripsActionOrActionContainerAction tripsActionOrActionContainerAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsActionOrActionContainerAction, "tripsActionOrActionContainerAction");
            this.__typename = __typename;
            this.tripsActionOrActionContainerAction = tripsActionOrActionContainerAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsActionOrActionContainerAction getTripsActionOrActionContainerAction() {
            return this.tripsActionOrActionContainerAction;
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
            if (!(other instanceof ButtonAction)) {
                return false;
            }
            ButtonAction buttonAction = (ButtonAction) other;
            return Intrinsics.m123810e(this.__typename, buttonAction.__typename) && Intrinsics.m123810e(this.tripsActionOrActionContainerAction, buttonAction.tripsActionOrActionContainerAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsActionOrActionContainerAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "ButtonAction(__typename=" + this.__typename + ", tripsActionOrActionContainerAction=" + this.tripsActionOrActionContainerAction + ")";
        }
    }

    /* compiled from: TripsFullBleedImageCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/fb$h;", "", "", "__typename", "Ls30/yb;", "tripsGraphicTextGroup", "<init>", "(Ljava/lang/String;Ls30/yb;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/yb;", "()Ls30/yb;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.fb$h, reason: from toString */
    public static final /* data */ class EnrichedSecondary {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsGraphicTextGroup tripsGraphicTextGroup;

        public EnrichedSecondary(@NotNull String __typename, @NotNull TripsGraphicTextGroup tripsGraphicTextGroup) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsGraphicTextGroup, "tripsGraphicTextGroup");
            this.__typename = __typename;
            this.tripsGraphicTextGroup = tripsGraphicTextGroup;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsGraphicTextGroup getTripsGraphicTextGroup() {
            return this.tripsGraphicTextGroup;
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
            if (!(other instanceof EnrichedSecondary)) {
                return false;
            }
            EnrichedSecondary enrichedSecondary = (EnrichedSecondary) other;
            return Intrinsics.m123810e(this.__typename, enrichedSecondary.__typename) && Intrinsics.m123810e(this.tripsGraphicTextGroup, enrichedSecondary.tripsGraphicTextGroup);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsGraphicTextGroup.hashCode();
        }

        @NotNull
        public String toString() {
            return "EnrichedSecondary(__typename=" + this.__typename + ", tripsGraphicTextGroup=" + this.tripsGraphicTextGroup + ")";
        }
    }

    /* compiled from: TripsFullBleedImageCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/fb$i;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.fb$i, reason: from toString */
    public static final /* data */ class Icon1 {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final com.bex.graphqlmodels.egds.fragment.Icon icon;

        public Icon1(@NotNull String __typename, @NotNull com.bex.graphqlmodels.egds.fragment.Icon icon) {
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
            if (!(other instanceof Icon1)) {
                return false;
            }
            Icon1 icon1 = (Icon1) other;
            return Intrinsics.m123810e(this.__typename, icon1.__typename) && Intrinsics.m123810e(this.icon, icon1.icon);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.icon.hashCode();
        }

        @NotNull
        public String toString() {
            return "Icon1(__typename=" + this.__typename + ", icon=" + this.icon + ")";
        }
    }

    /* compiled from: TripsFullBleedImageCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/fb$j;", "", "", "__typename", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", IconElement.JSON_PROPERTY_ICON, "<init>", "(Ljava/lang/String;Lcom/bex/graphqlmodels/egds/fragment/Icon;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lcom/bex/graphqlmodels/egds/fragment/Icon;", "()Lcom/bex/graphqlmodels/egds/fragment/Icon;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.fb$j, reason: from toString */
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

    /* compiled from: TripsFullBleedImageCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/fb$k;", "", "", "__typename", "Ls30/h;", "clientSideImpressionAnalytics", "<init>", "(Ljava/lang/String;Ls30/h;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/h;", "()Ls30/h;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.fb$k, reason: from toString */
    public static final /* data */ class ImpressionTracking {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ClientSideImpressionAnalytics clientSideImpressionAnalytics;

        public ImpressionTracking(@NotNull String __typename, @NotNull ClientSideImpressionAnalytics clientSideImpressionAnalytics) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(clientSideImpressionAnalytics, "clientSideImpressionAnalytics");
            this.__typename = __typename;
            this.clientSideImpressionAnalytics = clientSideImpressionAnalytics;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ClientSideImpressionAnalytics getClientSideImpressionAnalytics() {
            return this.clientSideImpressionAnalytics;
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
            if (!(other instanceof ImpressionTracking)) {
                return false;
            }
            ImpressionTracking impressionTracking = (ImpressionTracking) other;
            return Intrinsics.m123810e(this.__typename, impressionTracking.__typename) && Intrinsics.m123810e(this.clientSideImpressionAnalytics, impressionTracking.clientSideImpressionAnalytics);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.clientSideImpressionAnalytics.hashCode();
        }

        @NotNull
        public String toString() {
            return "ImpressionTracking(__typename=" + this.__typename + ", clientSideImpressionAnalytics=" + this.clientSideImpressionAnalytics + ")";
        }
    }

    /* compiled from: TripsFullBleedImageCard.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0017\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u001a\u0010\u0016\u001a\u00020\u00042\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0016\u0010\u0017R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0018\u0010\u001aR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b \u0010\"\u001a\u0004\b#\u0010\u0011R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b%\u0010&R\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b%\u0010'\u001a\u0004\b\u001b\u0010(¨\u0006)"}, m122960d2 = {"Ls30/fb$l;", "", "Ls30/fb$a;", Constants.HOTEL_FILTER_ACCESSIBILITY, "", "disabled", "Ls30/fb$i;", IconElement.JSON_PROPERTY_ICON, "", "primary", "Lmd0/zs3;", OTUXParamsKeys.OT_UX_WIDTH, "Ls30/fb$g;", "buttonAction", "<init>", "(Ls30/fb$a;ZLs30/fb$i;Ljava/lang/String;Lmd0/zs3;Ls30/fb$g;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ls30/fb$a;", "()Ls30/fb$a;", "b", "Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Z", "Ls30/fb$i;", "d", "()Ls30/fb$i;", "Ljava/lang/String;", "e", "Lmd0/zs3;", PhoneLaunchActivity.TAG, "()Lmd0/zs3;", "Ls30/fb$g;", "()Ls30/fb$g;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.fb$l, reason: from toString */
    public static final /* data */ class InviteButton {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Accessibility1 accessibility;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean disabled;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final Icon1 icon;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final String primary;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        @NotNull
        public final zs3 width;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final ButtonAction buttonAction;

        public InviteButton(Accessibility1 accessibility1, boolean z14, Icon1 icon1, String str, @NotNull zs3 width, ButtonAction buttonAction) {
            Intrinsics.checkNotNullParameter(width, "width");
            this.accessibility = accessibility1;
            this.disabled = z14;
            this.icon = icon1;
            this.primary = str;
            this.width = width;
            this.buttonAction = buttonAction;
        }

        /* renamed from: a, reason: from getter */
        public final Accessibility1 getAccessibility() {
            return this.accessibility;
        }

        /* renamed from: b, reason: from getter */
        public final ButtonAction getButtonAction() {
            return this.buttonAction;
        }

        /* renamed from: c, reason: from getter */
        public final boolean getDisabled() {
            return this.disabled;
        }

        /* renamed from: d, reason: from getter */
        public final Icon1 getIcon() {
            return this.icon;
        }

        /* renamed from: e, reason: from getter */
        public final String getPrimary() {
            return this.primary;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof InviteButton)) {
                return false;
            }
            InviteButton inviteButton = (InviteButton) other;
            return Intrinsics.m123810e(this.accessibility, inviteButton.accessibility) && this.disabled == inviteButton.disabled && Intrinsics.m123810e(this.icon, inviteButton.icon) && Intrinsics.m123810e(this.primary, inviteButton.primary) && this.width == inviteButton.width && Intrinsics.m123810e(this.buttonAction, inviteButton.buttonAction);
        }

        @NotNull
        /* renamed from: f, reason: from getter */
        public final zs3 getWidth() {
            return this.width;
        }

        public int hashCode() {
            Accessibility1 accessibility1 = this.accessibility;
            int iHashCode = (((accessibility1 == null ? 0 : accessibility1.hashCode()) * 31) + Boolean.hashCode(this.disabled)) * 31;
            Icon1 icon1 = this.icon;
            int iHashCode2 = (iHashCode + (icon1 == null ? 0 : icon1.hashCode())) * 31;
            String str = this.primary;
            int iHashCode3 = (((iHashCode2 + (str == null ? 0 : str.hashCode())) * 31) + this.width.hashCode()) * 31;
            ButtonAction buttonAction = this.buttonAction;
            return iHashCode3 + (buttonAction != null ? buttonAction.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "InviteButton(accessibility=" + this.accessibility + ", disabled=" + this.disabled + ", icon=" + this.icon + ", primary=" + this.primary + ", width=" + this.width + ", buttonAction=" + this.buttonAction + ")";
        }
    }

    /* compiled from: TripsFullBleedImageCard.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ls30/fb$m;", "", "", "__typename", "Ls30/jp;", "tripsViewContentItem", "<init>", "(Ljava/lang/String;Ls30/jp;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ls30/jp;", "()Ls30/jp;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: s30.fb$m, reason: from toString */
    public static final /* data */ class TripsViewContentItem {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final s30.TripsViewContentItem tripsViewContentItem;

        public TripsViewContentItem(@NotNull String __typename, @NotNull s30.TripsViewContentItem tripsViewContentItem) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(tripsViewContentItem, "tripsViewContentItem");
            this.__typename = __typename;
            this.tripsViewContentItem = tripsViewContentItem;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final s30.TripsViewContentItem getTripsViewContentItem() {
            return this.tripsViewContentItem;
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
            if (!(other instanceof TripsViewContentItem)) {
                return false;
            }
            TripsViewContentItem tripsViewContentItem = (TripsViewContentItem) other;
            return Intrinsics.m123810e(this.__typename, tripsViewContentItem.__typename) && Intrinsics.m123810e(this.tripsViewContentItem, tripsViewContentItem.tripsViewContentItem);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.tripsViewContentItem.hashCode();
        }

        @NotNull
        public String toString() {
            return "TripsViewContentItem(__typename=" + this.__typename + ", tripsViewContentItem=" + this.tripsViewContentItem + ")";
        }
    }

    public TripsFullBleedImageCard(@NotNull String __typename, String str, List<String> list, Accessibility accessibility, List<Badge> list2, Background background, List<Icon> list3, List<BadgeList> list4, Action action, ImpressionTracking impressionTracking, TripsViewContentItem tripsViewContentItem, InviteButton inviteButton, List<EnrichedSecondary> list5, ox1 ox1Var) {
        Intrinsics.checkNotNullParameter(__typename, "__typename");
        this.__typename = __typename;
        this.primary = str;
        this.secondaries = list;
        this.accessibility = accessibility;
        this.badges = list2;
        this.background = background;
        this.icons = list3;
        this.badgeList = list4;
        this.action = action;
        this.impressionTracking = impressionTracking;
        this.tripsViewContentItem = tripsViewContentItem;
        this.inviteButton = inviteButton;
        this.enrichedSecondaries = list5;
        this.layout = ox1Var;
    }

    /* renamed from: a, reason: from getter */
    public final Accessibility getAccessibility() {
        return this.accessibility;
    }

    /* renamed from: b, reason: from getter */
    public final Action getAction() {
        return this.action;
    }

    /* renamed from: c, reason: from getter */
    public final Background getBackground() {
        return this.background;
    }

    /* renamed from: d */
    public final List<BadgeList> m211069d() {
        return this.badgeList;
    }

    /* renamed from: e */
    public final List<Badge> m211070e() {
        return this.badges;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsFullBleedImageCard)) {
            return false;
        }
        TripsFullBleedImageCard tripsFullBleedImageCard = (TripsFullBleedImageCard) other;
        return Intrinsics.m123810e(this.__typename, tripsFullBleedImageCard.__typename) && Intrinsics.m123810e(this.primary, tripsFullBleedImageCard.primary) && Intrinsics.m123810e(this.secondaries, tripsFullBleedImageCard.secondaries) && Intrinsics.m123810e(this.accessibility, tripsFullBleedImageCard.accessibility) && Intrinsics.m123810e(this.badges, tripsFullBleedImageCard.badges) && Intrinsics.m123810e(this.background, tripsFullBleedImageCard.background) && Intrinsics.m123810e(this.icons, tripsFullBleedImageCard.icons) && Intrinsics.m123810e(this.badgeList, tripsFullBleedImageCard.badgeList) && Intrinsics.m123810e(this.action, tripsFullBleedImageCard.action) && Intrinsics.m123810e(this.impressionTracking, tripsFullBleedImageCard.impressionTracking) && Intrinsics.m123810e(this.tripsViewContentItem, tripsFullBleedImageCard.tripsViewContentItem) && Intrinsics.m123810e(this.inviteButton, tripsFullBleedImageCard.inviteButton) && Intrinsics.m123810e(this.enrichedSecondaries, tripsFullBleedImageCard.enrichedSecondaries) && this.layout == tripsFullBleedImageCard.layout;
    }

    /* renamed from: f */
    public final List<EnrichedSecondary> m211071f() {
        return this.enrichedSecondaries;
    }

    /* renamed from: g */
    public final List<Icon> m211072g() {
        return this.icons;
    }

    /* renamed from: h, reason: from getter */
    public final ImpressionTracking getImpressionTracking() {
        return this.impressionTracking;
    }

    public int hashCode() {
        int iHashCode = this.__typename.hashCode() * 31;
        String str = this.primary;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        List<String> list = this.secondaries;
        int iHashCode3 = (iHashCode2 + (list == null ? 0 : list.hashCode())) * 31;
        Accessibility accessibility = this.accessibility;
        int iHashCode4 = (iHashCode3 + (accessibility == null ? 0 : accessibility.hashCode())) * 31;
        List<Badge> list2 = this.badges;
        int iHashCode5 = (iHashCode4 + (list2 == null ? 0 : list2.hashCode())) * 31;
        Background background = this.background;
        int iHashCode6 = (iHashCode5 + (background == null ? 0 : background.hashCode())) * 31;
        List<Icon> list3 = this.icons;
        int iHashCode7 = (iHashCode6 + (list3 == null ? 0 : list3.hashCode())) * 31;
        List<BadgeList> list4 = this.badgeList;
        int iHashCode8 = (iHashCode7 + (list4 == null ? 0 : list4.hashCode())) * 31;
        Action action = this.action;
        int iHashCode9 = (iHashCode8 + (action == null ? 0 : action.hashCode())) * 31;
        ImpressionTracking impressionTracking = this.impressionTracking;
        int iHashCode10 = (iHashCode9 + (impressionTracking == null ? 0 : impressionTracking.hashCode())) * 31;
        TripsViewContentItem tripsViewContentItem = this.tripsViewContentItem;
        int iHashCode11 = (iHashCode10 + (tripsViewContentItem == null ? 0 : tripsViewContentItem.hashCode())) * 31;
        InviteButton inviteButton = this.inviteButton;
        int iHashCode12 = (iHashCode11 + (inviteButton == null ? 0 : inviteButton.hashCode())) * 31;
        List<EnrichedSecondary> list5 = this.enrichedSecondaries;
        int iHashCode13 = (iHashCode12 + (list5 == null ? 0 : list5.hashCode())) * 31;
        ox1 ox1Var = this.layout;
        return iHashCode13 + (ox1Var != null ? ox1Var.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final InviteButton getInviteButton() {
        return this.inviteButton;
    }

    /* renamed from: j, reason: from getter */
    public final ox1 getLayout() {
        return this.layout;
    }

    /* renamed from: k, reason: from getter */
    public final String getPrimary() {
        return this.primary;
    }

    /* renamed from: l */
    public final List<String> m211077l() {
        return this.secondaries;
    }

    /* renamed from: m, reason: from getter */
    public final TripsViewContentItem getTripsViewContentItem() {
        return this.tripsViewContentItem;
    }

    @NotNull
    /* renamed from: n, reason: from getter */
    public final String get__typename() {
        return this.__typename;
    }

    @NotNull
    public String toString() {
        return "TripsFullBleedImageCard(__typename=" + this.__typename + ", primary=" + this.primary + ", secondaries=" + this.secondaries + ", accessibility=" + this.accessibility + ", badges=" + this.badges + ", background=" + this.background + ", icons=" + this.icons + ", badgeList=" + this.badgeList + ", action=" + this.action + ", impressionTracking=" + this.impressionTracking + ", tripsViewContentItem=" + this.tripsViewContentItem + ", inviteButton=" + this.inviteButton + ", enrichedSecondaries=" + this.enrichedSecondaries + ", layout=" + this.layout + ")";
    }
}
