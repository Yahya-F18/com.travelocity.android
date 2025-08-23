package p214em;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.hotels.utils.HotelDetailConstants;
import ge.EgdsPlainText;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.ez2;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductVideoInfo.kt */
@Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0087\b\u0018\u00002\u00020\u0001:\u0006#*.(!%Bu\u0012\u000e\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0005\u0012\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u0002\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0013¢\u0006\u0004\b\u0015\u0010\u0016J\u0010\u0010\u0017\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u001a\u001a\u00020\u0019HÖ\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ\u001a\u0010\u001f\u001a\u00020\u001e2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001cHÖ\u0003¢\u0006\u0004\b\u001f\u0010 R\u001f\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b!\u0010\"\u001a\u0004\b#\u0010$R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010\u0018R\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b*\u0010+R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b.\u0010/R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b'\u00100\u001a\u0004\b1\u00102R\u0019\u0010\r\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b1\u0010&\u001a\u0004\b!\u0010\u0018R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b3\u0010&\u001a\u0004\b%\u0010\u0018R\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00028\u0006¢\u0006\f\n\u0004\b4\u0010\"\u001a\u0004\b(\u0010$R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b,\u00107R\u0019\u0010\u0014\u001a\u0004\u0018\u00010\u00138\u0006¢\u0006\f\n\u0004\b8\u00109\u001a\u0004\b3\u0010:¨\u0006;"}, m122960d2 = {"Lem/s;", "Lma/m0;", "", "Lem/s$a;", "actions", "", "videoAnalytics", "Lem/s$b;", "caption", "Lem/s$c;", "creator", "Lem/s$f;", "videoDescription", HotelDetailConstants.LODGING_PDP_LOAD_VIEW_DURATION_KEY, "errorAnalytics", "Lem/s$d;", "resolutions", "Lem/s$e;", "thumbnail", "Lmd0/ez2;", "videoType", "<init>", "(Ljava/util/List;Ljava/lang/String;Lem/s$b;Lem/s$c;Lem/s$f;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lem/s$e;Lmd0/ez2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", "Ljava/lang/String;", "h", PhoneLaunchActivity.TAG, "Lem/s$b;", "b", "()Lem/s$b;", "g", "Lem/s$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lem/s$c;", "Lem/s$f;", "i", "()Lem/s$f;", "j", "k", "l", "Lem/s$e;", "()Lem/s$e;", "m", "Lmd0/ez2;", "()Lmd0/ez2;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: em.s, reason: from toString */
/* loaded from: classes14.dex */
public final /* data */ class ProductVideoInfo implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final List<Action> actions;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final String videoAnalytics;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Caption caption;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final Creator creator;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final VideoDescription videoDescription;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final String duration;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    public final String errorAnalytics;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Resolution> resolutions;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final Thumbnail thumbnail;

    /* renamed from: m, reason: from kotlin metadata and from toString */
    public final ez2 videoType;

    /* compiled from: ProductVideoInfo.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lem/s$a;", "", "", "__typename", "Lem/m;", "productVideoAction", "<init>", "(Ljava/lang/String;Lem/m;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lem/m;", "()Lem/m;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: em.s$a, reason: from toString */
    public static final /* data */ class Action {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ProductVideoAction productVideoAction;

        public Action(@NotNull String __typename, @NotNull ProductVideoAction productVideoAction) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(productVideoAction, "productVideoAction");
            this.__typename = __typename;
            this.productVideoAction = productVideoAction;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ProductVideoAction getProductVideoAction() {
            return this.productVideoAction;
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
            return Intrinsics.m123810e(this.__typename, action.__typename) && Intrinsics.m123810e(this.productVideoAction, action.productVideoAction);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.productVideoAction.hashCode();
        }

        @NotNull
        public String toString() {
            return "Action(__typename=" + this.__typename + ", productVideoAction=" + this.productVideoAction + ")";
        }
    }

    /* compiled from: ProductVideoInfo.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lem/s$b;", "", "", "__typename", "Lge/p6;", "egdsPlainText", "<init>", "(Ljava/lang/String;Lge/p6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/p6;", "()Lge/p6;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: em.s$b, reason: from toString */
    public static final /* data */ class Caption {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsPlainText egdsPlainText;

        public Caption(@NotNull String __typename, @NotNull EgdsPlainText egdsPlainText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsPlainText, "egdsPlainText");
            this.__typename = __typename;
            this.egdsPlainText = egdsPlainText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsPlainText getEgdsPlainText() {
            return this.egdsPlainText;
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
            if (!(other instanceof Caption)) {
                return false;
            }
            Caption caption = (Caption) other;
            return Intrinsics.m123810e(this.__typename, caption.__typename) && Intrinsics.m123810e(this.egdsPlainText, caption.egdsPlainText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsPlainText.hashCode();
        }

        @NotNull
        public String toString() {
            return "Caption(__typename=" + this.__typename + ", egdsPlainText=" + this.egdsPlainText + ")";
        }
    }

    /* compiled from: ProductVideoInfo.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lem/s$c;", "", "", "__typename", "Lem/p;", "productVideoCreator", "<init>", "(Ljava/lang/String;Lem/p;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lem/p;", "()Lem/p;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: em.s$c, reason: from toString */
    public static final /* data */ class Creator {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ProductVideoCreator productVideoCreator;

        public Creator(@NotNull String __typename, @NotNull ProductVideoCreator productVideoCreator) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(productVideoCreator, "productVideoCreator");
            this.__typename = __typename;
            this.productVideoCreator = productVideoCreator;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ProductVideoCreator getProductVideoCreator() {
            return this.productVideoCreator;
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
            if (!(other instanceof Creator)) {
                return false;
            }
            Creator creator = (Creator) other;
            return Intrinsics.m123810e(this.__typename, creator.__typename) && Intrinsics.m123810e(this.productVideoCreator, creator.productVideoCreator);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.productVideoCreator.hashCode();
        }

        @NotNull
        public String toString() {
            return "Creator(__typename=" + this.__typename + ", productVideoCreator=" + this.productVideoCreator + ")";
        }
    }

    /* compiled from: ProductVideoInfo.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lem/s$d;", "", "", "__typename", "Lem/e0;", "resolution", "<init>", "(Ljava/lang/String;Lem/e0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lem/e0;", "()Lem/e0;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: em.s$d, reason: from toString */
    public static final /* data */ class Resolution {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final p214em.Resolution resolution;

        public Resolution(@NotNull String __typename, @NotNull p214em.Resolution resolution) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(resolution, "resolution");
            this.__typename = __typename;
            this.resolution = resolution;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final p214em.Resolution getResolution() {
            return this.resolution;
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
            if (!(other instanceof Resolution)) {
                return false;
            }
            Resolution resolution = (Resolution) other;
            return Intrinsics.m123810e(this.__typename, resolution.__typename) && Intrinsics.m123810e(this.resolution, resolution.resolution);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.resolution.hashCode();
        }

        @NotNull
        public String toString() {
            return "Resolution(__typename=" + this.__typename + ", resolution=" + this.resolution + ")";
        }
    }

    /* compiled from: ProductVideoInfo.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lem/s$e;", "", "", "__typename", "Lem/a0;", "productVideoThumbnail", "<init>", "(Ljava/lang/String;Lem/a0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lem/a0;", "()Lem/a0;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: em.s$e, reason: from toString */
    public static final /* data */ class Thumbnail {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final ProductVideoThumbnail productVideoThumbnail;

        public Thumbnail(@NotNull String __typename, @NotNull ProductVideoThumbnail productVideoThumbnail) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(productVideoThumbnail, "productVideoThumbnail");
            this.__typename = __typename;
            this.productVideoThumbnail = productVideoThumbnail;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ProductVideoThumbnail getProductVideoThumbnail() {
            return this.productVideoThumbnail;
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
            if (!(other instanceof Thumbnail)) {
                return false;
            }
            Thumbnail thumbnail = (Thumbnail) other;
            return Intrinsics.m123810e(this.__typename, thumbnail.__typename) && Intrinsics.m123810e(this.productVideoThumbnail, thumbnail.productVideoThumbnail);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.productVideoThumbnail.hashCode();
        }

        @NotNull
        public String toString() {
            return "Thumbnail(__typename=" + this.__typename + ", productVideoThumbnail=" + this.productVideoThumbnail + ")";
        }
    }

    /* compiled from: ProductVideoInfo.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lem/s$f;", "", "", "__typename", "Lge/p6;", "egdsPlainText", "<init>", "(Ljava/lang/String;Lge/p6;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lge/p6;", "()Lge/p6;", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: em.s$f, reason: from toString */
    public static final /* data */ class VideoDescription {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsPlainText egdsPlainText;

        public VideoDescription(@NotNull String __typename, @NotNull EgdsPlainText egdsPlainText) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsPlainText, "egdsPlainText");
            this.__typename = __typename;
            this.egdsPlainText = egdsPlainText;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsPlainText getEgdsPlainText() {
            return this.egdsPlainText;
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
            if (!(other instanceof VideoDescription)) {
                return false;
            }
            VideoDescription videoDescription = (VideoDescription) other;
            return Intrinsics.m123810e(this.__typename, videoDescription.__typename) && Intrinsics.m123810e(this.egdsPlainText, videoDescription.egdsPlainText);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsPlainText.hashCode();
        }

        @NotNull
        public String toString() {
            return "VideoDescription(__typename=" + this.__typename + ", egdsPlainText=" + this.egdsPlainText + ")";
        }
    }

    public ProductVideoInfo(List<Action> list, String str, Caption caption, Creator creator, VideoDescription videoDescription, String str2, String str3, @NotNull List<Resolution> resolutions, Thumbnail thumbnail, ez2 ez2Var) {
        Intrinsics.checkNotNullParameter(resolutions, "resolutions");
        this.actions = list;
        this.videoAnalytics = str;
        this.caption = caption;
        this.creator = creator;
        this.videoDescription = videoDescription;
        this.duration = str2;
        this.errorAnalytics = str3;
        this.resolutions = resolutions;
        this.thumbnail = thumbnail;
        this.videoType = ez2Var;
    }

    /* renamed from: a */
    public final List<Action> m74687a() {
        return this.actions;
    }

    /* renamed from: b, reason: from getter */
    public final Caption getCaption() {
        return this.caption;
    }

    /* renamed from: c, reason: from getter */
    public final Creator getCreator() {
        return this.creator;
    }

    /* renamed from: d, reason: from getter */
    public final String getDuration() {
        return this.duration;
    }

    /* renamed from: e, reason: from getter */
    public final String getErrorAnalytics() {
        return this.errorAnalytics;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ProductVideoInfo)) {
            return false;
        }
        ProductVideoInfo productVideoInfo = (ProductVideoInfo) other;
        return Intrinsics.m123810e(this.actions, productVideoInfo.actions) && Intrinsics.m123810e(this.videoAnalytics, productVideoInfo.videoAnalytics) && Intrinsics.m123810e(this.caption, productVideoInfo.caption) && Intrinsics.m123810e(this.creator, productVideoInfo.creator) && Intrinsics.m123810e(this.videoDescription, productVideoInfo.videoDescription) && Intrinsics.m123810e(this.duration, productVideoInfo.duration) && Intrinsics.m123810e(this.errorAnalytics, productVideoInfo.errorAnalytics) && Intrinsics.m123810e(this.resolutions, productVideoInfo.resolutions) && Intrinsics.m123810e(this.thumbnail, productVideoInfo.thumbnail) && this.videoType == productVideoInfo.videoType;
    }

    @NotNull
    /* renamed from: f */
    public final List<Resolution> m74692f() {
        return this.resolutions;
    }

    /* renamed from: g, reason: from getter */
    public final Thumbnail getThumbnail() {
        return this.thumbnail;
    }

    /* renamed from: h, reason: from getter */
    public final String getVideoAnalytics() {
        return this.videoAnalytics;
    }

    public int hashCode() {
        List<Action> list = this.actions;
        int iHashCode = (list == null ? 0 : list.hashCode()) * 31;
        String str = this.videoAnalytics;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        Caption caption = this.caption;
        int iHashCode3 = (iHashCode2 + (caption == null ? 0 : caption.hashCode())) * 31;
        Creator creator = this.creator;
        int iHashCode4 = (iHashCode3 + (creator == null ? 0 : creator.hashCode())) * 31;
        VideoDescription videoDescription = this.videoDescription;
        int iHashCode5 = (iHashCode4 + (videoDescription == null ? 0 : videoDescription.hashCode())) * 31;
        String str2 = this.duration;
        int iHashCode6 = (iHashCode5 + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.errorAnalytics;
        int iHashCode7 = (((iHashCode6 + (str3 == null ? 0 : str3.hashCode())) * 31) + this.resolutions.hashCode()) * 31;
        Thumbnail thumbnail = this.thumbnail;
        int iHashCode8 = (iHashCode7 + (thumbnail == null ? 0 : thumbnail.hashCode())) * 31;
        ez2 ez2Var = this.videoType;
        return iHashCode8 + (ez2Var != null ? ez2Var.hashCode() : 0);
    }

    /* renamed from: i, reason: from getter */
    public final VideoDescription getVideoDescription() {
        return this.videoDescription;
    }

    /* renamed from: j, reason: from getter */
    public final ez2 getVideoType() {
        return this.videoType;
    }

    @NotNull
    public String toString() {
        return "ProductVideoInfo(actions=" + this.actions + ", videoAnalytics=" + this.videoAnalytics + ", caption=" + this.caption + ", creator=" + this.creator + ", videoDescription=" + this.videoDescription + ", duration=" + this.duration + ", errorAnalytics=" + this.errorAnalytics + ", resolutions=" + this.resolutions + ", thumbnail=" + this.thumbnail + ", videoType=" + this.videoType + ")";
    }
}
