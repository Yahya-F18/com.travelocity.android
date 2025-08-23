package ke;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.on0;
import org.jetbrains.annotations.NotNull;
import p813zj.Coordinates;

/* compiled from: EgdsBasicMap.kt */
@Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001d\b\u0086\b\u0018\u00002\u00020\u0001:\f;\u0017-%':/+15\")Bi\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\u000e\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\n¢\u0006\u0004\b\u0015\u0010\u0016J\u0084\u0001\u0010\u0017\u001a\u00020\u00002\n\b\u0002\u0010\u0003\u001a\u0004\u0018\u00010\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\u0010\b\u0002\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\nHÆ\u0001¢\u0006\u0004\b\u0017\u0010\u0018J\u0010\u0010\u0019\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u001cJ\u001a\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dHÖ\u0003¢\u0006\u0004\b \u0010!R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b\"\u0010$R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b-\u0010.\u001a\u0004\b/\u0010\u001aR\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u0019\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006¢\u0006\f\n\u0004\b1\u00103\u001a\u0004\b-\u00104R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b5\u00106\u001a\u0004\b)\u00107R\u0019\u0010\u0012\u001a\u0004\u0018\u00010\u00118\u0006¢\u0006\f\n\u0004\b+\u00108\u001a\u0004\b%\u00109R\u001f\u0010\u0014\u001a\n\u0012\u0004\u0012\u00020\u0013\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b:\u00100\u001a\u0004\b5\u00102¨\u0006<"}, m122960d2 = {"Lke/n0;", "Lma/m0;", "Lke/n0$b;", "center", "Lke/n0$a;", "bounds", "", "zoom", "", PillElement.JSON_PROPERTY_LABEL, "", "Lke/n0$g;", "markers", "Lmd0/on0;", "initialViewport", "Lke/n0$e;", "config", "Lke/n0$c;", "centeredBoundsOptions", "Lke/n0$l;", "tnlFields", "<init>", "(Lke/n0$b;Lke/n0$a;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Lmd0/on0;Lke/n0$e;Lke/n0$c;Ljava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lke/n0$b;Lke/n0$a;Ljava/lang/Integer;Ljava/lang/String;Ljava/util/List;Lmd0/on0;Lke/n0$e;Lke/n0$c;Ljava/util/List;)Lke/n0;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lke/n0$b;", "()Lke/n0$b;", "e", "Lke/n0$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lke/n0$a;", PhoneLaunchActivity.TAG, "Ljava/lang/Integer;", "k", "()Ljava/lang/Integer;", "g", "Ljava/lang/String;", "h", "Ljava/util/List;", "i", "()Ljava/util/List;", "Lmd0/on0;", "()Lmd0/on0;", "j", "Lke/n0$e;", "()Lke/n0$e;", "Lke/n0$c;", "()Lke/n0$c;", "l", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ke.n0, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class EgdsBasicMap implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final Center center;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final Bounds bounds;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Integer zoom;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final String label;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Marker> markers;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final on0 initialViewport;

    /* renamed from: j, reason: from kotlin metadata and from toString */
    @NotNull
    public final Config config;

    /* renamed from: k, reason: from kotlin metadata and from toString */
    public final CenteredBoundsOptions centeredBoundsOptions;

    /* renamed from: l, reason: from kotlin metadata and from toString */
    public final List<TnlField> tnlFields;

    /* compiled from: EgdsBasicMap.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lke/n0$a;", "", "Lke/n0$h;", "northeast", "Lke/n0$k;", "southwest", "<init>", "(Lke/n0$h;Lke/n0$k;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lke/n0$h;", "()Lke/n0$h;", "b", "Lke/n0$k;", "()Lke/n0$k;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ke.n0$a, reason: from toString */
    public static final /* data */ class Bounds {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final Northeast northeast;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Southwest southwest;

        public Bounds(@NotNull Northeast northeast, @NotNull Southwest southwest) {
            Intrinsics.checkNotNullParameter(northeast, "northeast");
            Intrinsics.checkNotNullParameter(southwest, "southwest");
            this.northeast = northeast;
            this.southwest = southwest;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Northeast getNortheast() {
            return this.northeast;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final Southwest getSouthwest() {
            return this.southwest;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Bounds)) {
                return false;
            }
            Bounds bounds = (Bounds) other;
            return Intrinsics.m123810e(this.northeast, bounds.northeast) && Intrinsics.m123810e(this.southwest, bounds.southwest);
        }

        public int hashCode() {
            return (this.northeast.hashCode() * 31) + this.southwest.hashCode();
        }

        @NotNull
        public String toString() {
            return "Bounds(northeast=" + this.northeast + ", southwest=" + this.southwest + ")";
        }
    }

    /* compiled from: EgdsBasicMap.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lke/n0$b;", "", "", "__typename", "Lzj/n;", "coordinates", "<init>", "(Ljava/lang/String;Lzj/n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/n;", "()Lzj/n;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ke.n0$b, reason: from toString */
    public static final /* data */ class Center {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Coordinates coordinates;

        public Center(@NotNull String __typename, @NotNull Coordinates coordinates) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(coordinates, "coordinates");
            this.__typename = __typename;
            this.coordinates = coordinates;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Coordinates getCoordinates() {
            return this.coordinates;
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
            if (!(other instanceof Center)) {
                return false;
            }
            Center center = (Center) other;
            return Intrinsics.m123810e(this.__typename, center.__typename) && Intrinsics.m123810e(this.coordinates, center.coordinates);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.coordinates.hashCode();
        }

        @NotNull
        public String toString() {
            return "Center(__typename=" + this.__typename + ", coordinates=" + this.coordinates + ")";
        }
    }

    /* compiled from: EgdsBasicMap.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015R\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0016\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Lke/n0$c;", "", "Lke/n0$d;", "centeredOn", "", "Lke/n0$f;", "coordinates", "<init>", "(Lke/n0$d;Ljava/util/List;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lke/n0$d;", "()Lke/n0$d;", "b", "Ljava/util/List;", "()Ljava/util/List;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ke.n0$c, reason: from toString */
    public static final /* data */ class CenteredBoundsOptions {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final CenteredOn centeredOn;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<Coordinate> coordinates;

        public CenteredBoundsOptions(@NotNull CenteredOn centeredOn, @NotNull List<Coordinate> coordinates) {
            Intrinsics.checkNotNullParameter(centeredOn, "centeredOn");
            Intrinsics.checkNotNullParameter(coordinates, "coordinates");
            this.centeredOn = centeredOn;
            this.coordinates = coordinates;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CenteredOn getCenteredOn() {
            return this.centeredOn;
        }

        @NotNull
        /* renamed from: b */
        public final List<Coordinate> m120778b() {
            return this.coordinates;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof CenteredBoundsOptions)) {
                return false;
            }
            CenteredBoundsOptions centeredBoundsOptions = (CenteredBoundsOptions) other;
            return Intrinsics.m123810e(this.centeredOn, centeredBoundsOptions.centeredOn) && Intrinsics.m123810e(this.coordinates, centeredBoundsOptions.coordinates);
        }

        public int hashCode() {
            return (this.centeredOn.hashCode() * 31) + this.coordinates.hashCode();
        }

        @NotNull
        public String toString() {
            return "CenteredBoundsOptions(centeredOn=" + this.centeredOn + ", coordinates=" + this.coordinates + ")";
        }
    }

    /* compiled from: EgdsBasicMap.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lke/n0$d;", "", "", "__typename", "Lzj/n;", "coordinates", "<init>", "(Ljava/lang/String;Lzj/n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/n;", "()Lzj/n;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ke.n0$d, reason: from toString */
    public static final /* data */ class CenteredOn {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Coordinates coordinates;

        public CenteredOn(@NotNull String __typename, @NotNull Coordinates coordinates) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(coordinates, "coordinates");
            this.__typename = __typename;
            this.coordinates = coordinates;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Coordinates getCoordinates() {
            return this.coordinates;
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
            if (!(other instanceof CenteredOn)) {
                return false;
            }
            CenteredOn centeredOn = (CenteredOn) other;
            return Intrinsics.m123810e(this.__typename, centeredOn.__typename) && Intrinsics.m123810e(this.coordinates, centeredOn.coordinates);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.coordinates.hashCode();
        }

        @NotNull
        public String toString() {
            return "CenteredOn(__typename=" + this.__typename + ", coordinates=" + this.coordinates + ")";
        }
    }

    /* compiled from: EgdsBasicMap.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\f\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ2\u0010\n\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00042\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0006HÆ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\f\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000f\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b\u000f\u0010\u0010J\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\n\u0010\u0015\u001a\u0004\b\u0016\u0010\rR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0019\u0010\u001aR\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Lke/n0$e;", "", "", "__typename", "Lke/b1;", "egdsDynamicMapConfig", "Lke/h1;", "egdsStaticMapConfig", "<init>", "(Ljava/lang/String;Lke/b1;Lke/h1;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lke/b1;Lke/h1;)Lke/n0$e;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "e", "b", "Lke/b1;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lke/b1;", "Lke/h1;", "d", "()Lke/h1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ke.n0$e, reason: from toString */
    public static final /* data */ class Config {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EgdsDynamicMapConfig egdsDynamicMapConfig;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final EgdsStaticMapConfig egdsStaticMapConfig;

        public Config(@NotNull String __typename, EgdsDynamicMapConfig egdsDynamicMapConfig, EgdsStaticMapConfig egdsStaticMapConfig) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.egdsDynamicMapConfig = egdsDynamicMapConfig;
            this.egdsStaticMapConfig = egdsStaticMapConfig;
        }

        /* renamed from: b */
        public static /* synthetic */ Config m120781b(Config config, String str, EgdsDynamicMapConfig egdsDynamicMapConfig, EgdsStaticMapConfig egdsStaticMapConfig, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = config.__typename;
            }
            if ((i14 & 2) != 0) {
                egdsDynamicMapConfig = config.egdsDynamicMapConfig;
            }
            if ((i14 & 4) != 0) {
                egdsStaticMapConfig = config.egdsStaticMapConfig;
            }
            return config.m120782a(str, egdsDynamicMapConfig, egdsStaticMapConfig);
        }

        @NotNull
        /* renamed from: a */
        public final Config m120782a(@NotNull String __typename, EgdsDynamicMapConfig egdsDynamicMapConfig, EgdsStaticMapConfig egdsStaticMapConfig) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            return new Config(__typename, egdsDynamicMapConfig, egdsStaticMapConfig);
        }

        /* renamed from: c, reason: from getter */
        public final EgdsDynamicMapConfig getEgdsDynamicMapConfig() {
            return this.egdsDynamicMapConfig;
        }

        /* renamed from: d, reason: from getter */
        public final EgdsStaticMapConfig getEgdsStaticMapConfig() {
            return this.egdsStaticMapConfig;
        }

        @NotNull
        /* renamed from: e, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Config)) {
                return false;
            }
            Config config = (Config) other;
            return Intrinsics.m123810e(this.__typename, config.__typename) && Intrinsics.m123810e(this.egdsDynamicMapConfig, config.egdsDynamicMapConfig) && Intrinsics.m123810e(this.egdsStaticMapConfig, config.egdsStaticMapConfig);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EgdsDynamicMapConfig egdsDynamicMapConfig = this.egdsDynamicMapConfig;
            int iHashCode2 = (iHashCode + (egdsDynamicMapConfig == null ? 0 : egdsDynamicMapConfig.hashCode())) * 31;
            EgdsStaticMapConfig egdsStaticMapConfig = this.egdsStaticMapConfig;
            return iHashCode2 + (egdsStaticMapConfig != null ? egdsStaticMapConfig.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Config(__typename=" + this.__typename + ", egdsDynamicMapConfig=" + this.egdsDynamicMapConfig + ", egdsStaticMapConfig=" + this.egdsStaticMapConfig + ")";
        }
    }

    /* compiled from: EgdsBasicMap.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lke/n0$f;", "", "", "__typename", "Lzj/n;", "coordinates", "<init>", "(Ljava/lang/String;Lzj/n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/n;", "()Lzj/n;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ke.n0$f, reason: from toString */
    public static final /* data */ class Coordinate {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Coordinates coordinates;

        public Coordinate(@NotNull String __typename, @NotNull Coordinates coordinates) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(coordinates, "coordinates");
            this.__typename = __typename;
            this.coordinates = coordinates;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Coordinates getCoordinates() {
            return this.coordinates;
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
            if (!(other instanceof Coordinate)) {
                return false;
            }
            Coordinate coordinate = (Coordinate) other;
            return Intrinsics.m123810e(this.__typename, coordinate.__typename) && Intrinsics.m123810e(this.coordinates, coordinate.coordinates);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.coordinates.hashCode();
        }

        @NotNull
        public String toString() {
            return "Coordinate(__typename=" + this.__typename + ", coordinates=" + this.coordinates + ")";
        }
    }

    /* compiled from: EgdsBasicMap.kt */
    @Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000bR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0013\u0010\u0018R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0019\u001a\u0004\b\u0016\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lke/n0$g;", "", "", "__typename", "Lke/n0$i;", "onEGDSMapFeature", "Lke/n0$j;", "onLodgingMapMarker", "<init>", "(Ljava/lang/String;Lke/n0$i;Lke/n0$j;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", "Lke/n0$i;", "()Lke/n0$i;", "Lke/n0$j;", "()Lke/n0$j;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ke.n0$g, reason: from toString */
    public static final /* data */ class Marker {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final OnEGDSMapFeature onEGDSMapFeature;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        public final OnLodgingMapMarker onLodgingMapMarker;

        public Marker(@NotNull String __typename, OnEGDSMapFeature onEGDSMapFeature, OnLodgingMapMarker onLodgingMapMarker) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.onEGDSMapFeature = onEGDSMapFeature;
            this.onLodgingMapMarker = onLodgingMapMarker;
        }

        /* renamed from: a, reason: from getter */
        public final OnEGDSMapFeature getOnEGDSMapFeature() {
            return this.onEGDSMapFeature;
        }

        /* renamed from: b, reason: from getter */
        public final OnLodgingMapMarker getOnLodgingMapMarker() {
            return this.onLodgingMapMarker;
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
            if (!(other instanceof Marker)) {
                return false;
            }
            Marker marker = (Marker) other;
            return Intrinsics.m123810e(this.__typename, marker.__typename) && Intrinsics.m123810e(this.onEGDSMapFeature, marker.onEGDSMapFeature) && Intrinsics.m123810e(this.onLodgingMapMarker, marker.onLodgingMapMarker);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            OnEGDSMapFeature onEGDSMapFeature = this.onEGDSMapFeature;
            int iHashCode2 = (iHashCode + (onEGDSMapFeature == null ? 0 : onEGDSMapFeature.hashCode())) * 31;
            OnLodgingMapMarker onLodgingMapMarker = this.onLodgingMapMarker;
            return iHashCode2 + (onLodgingMapMarker != null ? onLodgingMapMarker.hashCode() : 0);
        }

        @NotNull
        public String toString() {
            return "Marker(__typename=" + this.__typename + ", onEGDSMapFeature=" + this.onEGDSMapFeature + ", onLodgingMapMarker=" + this.onLodgingMapMarker + ")";
        }
    }

    /* compiled from: EgdsBasicMap.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lke/n0$h;", "", "", "__typename", "Lzj/n;", "coordinates", "<init>", "(Ljava/lang/String;Lzj/n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/n;", "()Lzj/n;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ke.n0$h, reason: from toString */
    public static final /* data */ class Northeast {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Coordinates coordinates;

        public Northeast(@NotNull String __typename, @NotNull Coordinates coordinates) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(coordinates, "coordinates");
            this.__typename = __typename;
            this.coordinates = coordinates;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Coordinates getCoordinates() {
            return this.coordinates;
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
            if (!(other instanceof Northeast)) {
                return false;
            }
            Northeast northeast = (Northeast) other;
            return Intrinsics.m123810e(this.__typename, northeast.__typename) && Intrinsics.m123810e(this.coordinates, northeast.coordinates);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.coordinates.hashCode();
        }

        @NotNull
        public String toString() {
            return "Northeast(__typename=" + this.__typename + ", coordinates=" + this.coordinates + ")";
        }
    }

    /* compiled from: EgdsBasicMap.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lke/n0$i;", "", "", "__typename", "Lke/d1;", "egdsMapFeature", "<init>", "(Ljava/lang/String;Lke/d1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/d1;", "()Lke/d1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ke.n0$i, reason: from toString */
    public static final /* data */ class OnEGDSMapFeature {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsMapFeature egdsMapFeature;

        public OnEGDSMapFeature(@NotNull String __typename, @NotNull EgdsMapFeature egdsMapFeature) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsMapFeature, "egdsMapFeature");
            this.__typename = __typename;
            this.egdsMapFeature = egdsMapFeature;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EgdsMapFeature getEgdsMapFeature() {
            return this.egdsMapFeature;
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
            if (!(other instanceof OnEGDSMapFeature)) {
                return false;
            }
            OnEGDSMapFeature onEGDSMapFeature = (OnEGDSMapFeature) other;
            return Intrinsics.m123810e(this.__typename, onEGDSMapFeature.__typename) && Intrinsics.m123810e(this.egdsMapFeature, onEGDSMapFeature.egdsMapFeature);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsMapFeature.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnEGDSMapFeature(__typename=" + this.__typename + ", egdsMapFeature=" + this.egdsMapFeature + ")";
        }
    }

    /* compiled from: EgdsBasicMap.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lke/n0$j;", "", "", "__typename", "Lke/h2;", "lodgingMapMarker", "<init>", "(Ljava/lang/String;Lke/h2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lke/h2;", "()Lke/h2;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ke.n0$j, reason: from toString */
    public static final /* data */ class OnLodgingMapMarker {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final LodgingMapMarker lodgingMapMarker;

        public OnLodgingMapMarker(@NotNull String __typename, @NotNull LodgingMapMarker lodgingMapMarker) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(lodgingMapMarker, "lodgingMapMarker");
            this.__typename = __typename;
            this.lodgingMapMarker = lodgingMapMarker;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final LodgingMapMarker getLodgingMapMarker() {
            return this.lodgingMapMarker;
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
            if (!(other instanceof OnLodgingMapMarker)) {
                return false;
            }
            OnLodgingMapMarker onLodgingMapMarker = (OnLodgingMapMarker) other;
            return Intrinsics.m123810e(this.__typename, onLodgingMapMarker.__typename) && Intrinsics.m123810e(this.lodgingMapMarker, onLodgingMapMarker.lodgingMapMarker);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.lodgingMapMarker.hashCode();
        }

        @NotNull
        public String toString() {
            return "OnLodgingMapMarker(__typename=" + this.__typename + ", lodgingMapMarker=" + this.lodgingMapMarker + ")";
        }
    }

    /* compiled from: EgdsBasicMap.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lke/n0$k;", "", "", "__typename", "Lzj/n;", "coordinates", "<init>", "(Ljava/lang/String;Lzj/n;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lzj/n;", "()Lzj/n;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ke.n0$k, reason: from toString */
    public static final /* data */ class Southwest {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final Coordinates coordinates;

        public Southwest(@NotNull String __typename, @NotNull Coordinates coordinates) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(coordinates, "coordinates");
            this.__typename = __typename;
            this.coordinates = coordinates;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final Coordinates getCoordinates() {
            return this.coordinates;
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
            if (!(other instanceof Southwest)) {
                return false;
            }
            Southwest southwest = (Southwest) other;
            return Intrinsics.m123810e(this.__typename, southwest.__typename) && Intrinsics.m123810e(this.coordinates, southwest.coordinates);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.coordinates.hashCode();
        }

        @NotNull
        public String toString() {
            return "Southwest(__typename=" + this.__typename + ", coordinates=" + this.coordinates + ")";
        }
    }

    /* compiled from: EgdsBasicMap.kt */
    @Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\u0007\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000e\u001a\u00020\r2\b\u0010\f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000e\u0010\u000fR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u0010\u0010\bR\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0011\u001a\u0004\b\u0012\u0010\b¨\u0006\u0013"}, m122960d2 = {"Lke/n0$l;", "", "", Element.JSON_PROPERTY_KEY, "value", "<init>", "(Ljava/lang/String;Ljava/lang/String;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ke.n0$l, reason: from toString */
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

    public EgdsBasicMap(Center center, Bounds bounds, Integer num, String str, @NotNull List<Marker> markers, on0 on0Var, @NotNull Config config, CenteredBoundsOptions centeredBoundsOptions, List<TnlField> list) {
        Intrinsics.checkNotNullParameter(markers, "markers");
        Intrinsics.checkNotNullParameter(config, "config");
        this.center = center;
        this.bounds = bounds;
        this.zoom = num;
        this.label = str;
        this.markers = markers;
        this.initialViewport = on0Var;
        this.config = config;
        this.centeredBoundsOptions = centeredBoundsOptions;
        this.tnlFields = list;
    }

    /* renamed from: b */
    public static /* synthetic */ EgdsBasicMap m120762b(EgdsBasicMap egdsBasicMap, Center center, Bounds bounds, Integer num, String str, List list, on0 on0Var, Config config, CenteredBoundsOptions centeredBoundsOptions, List list2, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            center = egdsBasicMap.center;
        }
        if ((i14 & 2) != 0) {
            bounds = egdsBasicMap.bounds;
        }
        if ((i14 & 4) != 0) {
            num = egdsBasicMap.zoom;
        }
        if ((i14 & 8) != 0) {
            str = egdsBasicMap.label;
        }
        if ((i14 & 16) != 0) {
            list = egdsBasicMap.markers;
        }
        if ((i14 & 32) != 0) {
            on0Var = egdsBasicMap.initialViewport;
        }
        if ((i14 & 64) != 0) {
            config = egdsBasicMap.config;
        }
        if ((i14 & 128) != 0) {
            centeredBoundsOptions = egdsBasicMap.centeredBoundsOptions;
        }
        if ((i14 & 256) != 0) {
            list2 = egdsBasicMap.tnlFields;
        }
        CenteredBoundsOptions centeredBoundsOptions2 = centeredBoundsOptions;
        List list3 = list2;
        on0 on0Var2 = on0Var;
        Config config2 = config;
        List list4 = list;
        Integer num2 = num;
        return egdsBasicMap.m120763a(center, bounds, num2, str, list4, on0Var2, config2, centeredBoundsOptions2, list3);
    }

    @NotNull
    /* renamed from: a */
    public final EgdsBasicMap m120763a(Center center, Bounds bounds, Integer zoom, String label, @NotNull List<Marker> markers, on0 initialViewport, @NotNull Config config, CenteredBoundsOptions centeredBoundsOptions, List<TnlField> tnlFields) {
        Intrinsics.checkNotNullParameter(markers, "markers");
        Intrinsics.checkNotNullParameter(config, "config");
        return new EgdsBasicMap(center, bounds, zoom, label, markers, initialViewport, config, centeredBoundsOptions, tnlFields);
    }

    /* renamed from: c, reason: from getter */
    public final Bounds getBounds() {
        return this.bounds;
    }

    /* renamed from: d, reason: from getter */
    public final Center getCenter() {
        return this.center;
    }

    /* renamed from: e, reason: from getter */
    public final CenteredBoundsOptions getCenteredBoundsOptions() {
        return this.centeredBoundsOptions;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EgdsBasicMap)) {
            return false;
        }
        EgdsBasicMap egdsBasicMap = (EgdsBasicMap) other;
        return Intrinsics.m123810e(this.center, egdsBasicMap.center) && Intrinsics.m123810e(this.bounds, egdsBasicMap.bounds) && Intrinsics.m123810e(this.zoom, egdsBasicMap.zoom) && Intrinsics.m123810e(this.label, egdsBasicMap.label) && Intrinsics.m123810e(this.markers, egdsBasicMap.markers) && this.initialViewport == egdsBasicMap.initialViewport && Intrinsics.m123810e(this.config, egdsBasicMap.config) && Intrinsics.m123810e(this.centeredBoundsOptions, egdsBasicMap.centeredBoundsOptions) && Intrinsics.m123810e(this.tnlFields, egdsBasicMap.tnlFields);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final Config getConfig() {
        return this.config;
    }

    /* renamed from: g, reason: from getter */
    public final on0 getInitialViewport() {
        return this.initialViewport;
    }

    /* renamed from: h, reason: from getter */
    public final String getLabel() {
        return this.label;
    }

    public int hashCode() {
        Center center = this.center;
        int iHashCode = (center == null ? 0 : center.hashCode()) * 31;
        Bounds bounds = this.bounds;
        int iHashCode2 = (iHashCode + (bounds == null ? 0 : bounds.hashCode())) * 31;
        Integer num = this.zoom;
        int iHashCode3 = (iHashCode2 + (num == null ? 0 : num.hashCode())) * 31;
        String str = this.label;
        int iHashCode4 = (((iHashCode3 + (str == null ? 0 : str.hashCode())) * 31) + this.markers.hashCode()) * 31;
        on0 on0Var = this.initialViewport;
        int iHashCode5 = (((iHashCode4 + (on0Var == null ? 0 : on0Var.hashCode())) * 31) + this.config.hashCode()) * 31;
        CenteredBoundsOptions centeredBoundsOptions = this.centeredBoundsOptions;
        int iHashCode6 = (iHashCode5 + (centeredBoundsOptions == null ? 0 : centeredBoundsOptions.hashCode())) * 31;
        List<TnlField> list = this.tnlFields;
        return iHashCode6 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    /* renamed from: i */
    public final List<Marker> m120770i() {
        return this.markers;
    }

    /* renamed from: j */
    public final List<TnlField> m120771j() {
        return this.tnlFields;
    }

    /* renamed from: k, reason: from getter */
    public final Integer getZoom() {
        return this.zoom;
    }

    @NotNull
    public String toString() {
        return "EgdsBasicMap(center=" + this.center + ", bounds=" + this.bounds + ", zoom=" + this.zoom + ", label=" + this.label + ", markers=" + this.markers + ", initialViewport=" + this.initialViewport + ", config=" + this.config + ", centeredBoundsOptions=" + this.centeredBoundsOptions + ", tnlFields=" + this.tnlFields + ")";
    }
}
