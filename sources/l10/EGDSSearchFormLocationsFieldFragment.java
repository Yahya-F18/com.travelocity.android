package l10;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import n10.EgdsSearchFormLocationField;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSSearchFormLocationsFieldFragment.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0016\b\u0086\b\u0018\u00002\u00020\u0001:\u0005$\u0011/\u001f\u001dBC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\u0010\t\u001a\u0004\u0018\u00010\b\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\n\u0012\u000e\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f¢\u0006\u0004\b\u000f\u0010\u0010JX\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\n2\u0010\b\u0002\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\fHÆ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001b\u001a\u00020\u001a2\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001b\u0010\u001cR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001d\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b!\u0010#\u001a\u0004\b$\u0010%R\u0019\u0010\t\u001a\u0004\u0018\u00010\b8\u0006¢\u0006\f\n\u0004\b&\u0010'\u001a\u0004\b\u001f\u0010(R\u0019\u0010\u000b\u001a\u0004\u0018\u00010\n8\u0006¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b)\u0010+R\u001f\u0010\u000e\u001a\n\u0012\u0004\u0012\u00020\r\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b,\u0010-\u001a\u0004\b&\u0010.¨\u00060"}, m122960d2 = {"Ll10/j0;", "Lma/m0;", "", "egdsElementId", "Ll10/j0$c;", "origin", "Ll10/j0$a;", "destination", "Ll10/j0$b;", "horizontalSwapper", "Ll10/j0$e;", "verticalSwapper", "", "Ll10/j0$d;", "validations", "<init>", "(Ljava/lang/String;Ll10/j0$c;Ll10/j0$a;Ll10/j0$b;Ll10/j0$e;Ljava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ll10/j0$c;Ll10/j0$a;Ll10/j0$b;Ll10/j0$e;Ljava/util/List;)Ll10/j0;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/lang/String;", "e", "Ll10/j0$c;", PhoneLaunchActivity.TAG, "()Ll10/j0$c;", "Ll10/j0$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ll10/j0$a;", "g", "Ll10/j0$b;", "()Ll10/j0$b;", "h", "Ll10/j0$e;", "()Ll10/j0$e;", "i", "Ljava/util/List;", "()Ljava/util/List;", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l10.j0, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class EGDSSearchFormLocationsFieldFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final String egdsElementId;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final Origin origin;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final Destination destination;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    public final HorizontalSwapper horizontalSwapper;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    public final VerticalSwapper verticalSwapper;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    public final List<Validation> validations;

    /* compiled from: EGDSSearchFormLocationsFieldFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Ll10/j0$a;", "", "", "__typename", "Ln10/a;", "egdsSearchFormLocationField", "<init>", "(Ljava/lang/String;Ln10/a;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ln10/a;)Ll10/j0$a;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "b", "Ln10/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ln10/a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l10.j0$a, reason: from toString */
    public static final /* data */ class Destination {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsSearchFormLocationField egdsSearchFormLocationField;

        public Destination(@NotNull String __typename, @NotNull EgdsSearchFormLocationField egdsSearchFormLocationField) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsSearchFormLocationField, "egdsSearchFormLocationField");
            this.__typename = __typename;
            this.egdsSearchFormLocationField = egdsSearchFormLocationField;
        }

        /* renamed from: b */
        public static /* synthetic */ Destination m134438b(Destination destination, String str, EgdsSearchFormLocationField egdsSearchFormLocationField, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = destination.__typename;
            }
            if ((i14 & 2) != 0) {
                egdsSearchFormLocationField = destination.egdsSearchFormLocationField;
            }
            return destination.m134439a(str, egdsSearchFormLocationField);
        }

        @NotNull
        /* renamed from: a */
        public final Destination m134439a(@NotNull String __typename, @NotNull EgdsSearchFormLocationField egdsSearchFormLocationField) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsSearchFormLocationField, "egdsSearchFormLocationField");
            return new Destination(__typename, egdsSearchFormLocationField);
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final EgdsSearchFormLocationField getEgdsSearchFormLocationField() {
            return this.egdsSearchFormLocationField;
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
            if (!(other instanceof Destination)) {
                return false;
            }
            Destination destination = (Destination) other;
            return Intrinsics.m123810e(this.__typename, destination.__typename) && Intrinsics.m123810e(this.egdsSearchFormLocationField, destination.egdsSearchFormLocationField);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsSearchFormLocationField.hashCode();
        }

        @NotNull
        public String toString() {
            return "Destination(__typename=" + this.__typename + ", egdsSearchFormLocationField=" + this.egdsSearchFormLocationField + ")";
        }
    }

    /* compiled from: EGDSSearchFormLocationsFieldFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ll10/j0$b;", "", "", "__typename", "Ll10/g1;", "eGDSSecondaryButtonSwapperFragment", "<init>", "(Ljava/lang/String;Ll10/g1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ll10/g1;", "()Ll10/g1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l10.j0$b, reason: from toString */
    public static final /* data */ class HorizontalSwapper {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EGDSSecondaryButtonSwapperFragment eGDSSecondaryButtonSwapperFragment;

        public HorizontalSwapper(@NotNull String __typename, EGDSSecondaryButtonSwapperFragment eGDSSecondaryButtonSwapperFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.eGDSSecondaryButtonSwapperFragment = eGDSSecondaryButtonSwapperFragment;
        }

        /* renamed from: a, reason: from getter */
        public final EGDSSecondaryButtonSwapperFragment getEGDSSecondaryButtonSwapperFragment() {
            return this.eGDSSecondaryButtonSwapperFragment;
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
            if (!(other instanceof HorizontalSwapper)) {
                return false;
            }
            HorizontalSwapper horizontalSwapper = (HorizontalSwapper) other;
            return Intrinsics.m123810e(this.__typename, horizontalSwapper.__typename) && Intrinsics.m123810e(this.eGDSSecondaryButtonSwapperFragment, horizontalSwapper.eGDSSecondaryButtonSwapperFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EGDSSecondaryButtonSwapperFragment eGDSSecondaryButtonSwapperFragment = this.eGDSSecondaryButtonSwapperFragment;
            return iHashCode + (eGDSSecondaryButtonSwapperFragment == null ? 0 : eGDSSecondaryButtonSwapperFragment.hashCode());
        }

        @NotNull
        public String toString() {
            return "HorizontalSwapper(__typename=" + this.__typename + ", eGDSSecondaryButtonSwapperFragment=" + this.eGDSSecondaryButtonSwapperFragment + ")";
        }
    }

    /* compiled from: EGDSSearchFormLocationsFieldFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J$\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u0004HÆ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\n\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u0010\u0010\r\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\u0013\u001a\u0004\b\u0014\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018¨\u0006\u0019"}, m122960d2 = {"Ll10/j0$c;", "", "", "__typename", "Ln10/a;", "egdsSearchFormLocationField", "<init>", "(Ljava/lang/String;Ln10/a;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ln10/a;)Ll10/j0$c;", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "d", "b", "Ln10/a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ln10/a;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l10.j0$c, reason: from toString */
    public static final /* data */ class Origin {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EgdsSearchFormLocationField egdsSearchFormLocationField;

        public Origin(@NotNull String __typename, @NotNull EgdsSearchFormLocationField egdsSearchFormLocationField) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsSearchFormLocationField, "egdsSearchFormLocationField");
            this.__typename = __typename;
            this.egdsSearchFormLocationField = egdsSearchFormLocationField;
        }

        /* renamed from: b */
        public static /* synthetic */ Origin m134444b(Origin origin, String str, EgdsSearchFormLocationField egdsSearchFormLocationField, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                str = origin.__typename;
            }
            if ((i14 & 2) != 0) {
                egdsSearchFormLocationField = origin.egdsSearchFormLocationField;
            }
            return origin.m134445a(str, egdsSearchFormLocationField);
        }

        @NotNull
        /* renamed from: a */
        public final Origin m134445a(@NotNull String __typename, @NotNull EgdsSearchFormLocationField egdsSearchFormLocationField) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(egdsSearchFormLocationField, "egdsSearchFormLocationField");
            return new Origin(__typename, egdsSearchFormLocationField);
        }

        @NotNull
        /* renamed from: c, reason: from getter */
        public final EgdsSearchFormLocationField getEgdsSearchFormLocationField() {
            return this.egdsSearchFormLocationField;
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
            if (!(other instanceof Origin)) {
                return false;
            }
            Origin origin = (Origin) other;
            return Intrinsics.m123810e(this.__typename, origin.__typename) && Intrinsics.m123810e(this.egdsSearchFormLocationField, origin.egdsSearchFormLocationField);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.egdsSearchFormLocationField.hashCode();
        }

        @NotNull
        public String toString() {
            return "Origin(__typename=" + this.__typename + ", egdsSearchFormLocationField=" + this.egdsSearchFormLocationField + ")";
        }
    }

    /* compiled from: EGDSSearchFormLocationsFieldFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ll10/j0$d;", "", "", "__typename", "Ll10/o;", "eGDSInputValidationFragment", "<init>", "(Ljava/lang/String;Ll10/o;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ll10/o;", "()Ll10/o;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l10.j0$d, reason: from toString */
    public static final /* data */ class Validation {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final EGDSInputValidationFragment eGDSInputValidationFragment;

        public Validation(@NotNull String __typename, @NotNull EGDSInputValidationFragment eGDSInputValidationFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(eGDSInputValidationFragment, "eGDSInputValidationFragment");
            this.__typename = __typename;
            this.eGDSInputValidationFragment = eGDSInputValidationFragment;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final EGDSInputValidationFragment getEGDSInputValidationFragment() {
            return this.eGDSInputValidationFragment;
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
            if (!(other instanceof Validation)) {
                return false;
            }
            Validation validation = (Validation) other;
            return Intrinsics.m123810e(this.__typename, validation.__typename) && Intrinsics.m123810e(this.eGDSInputValidationFragment, validation.eGDSInputValidationFragment);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.eGDSInputValidationFragment.hashCode();
        }

        @NotNull
        public String toString() {
            return "Validation(__typename=" + this.__typename + ", eGDSInputValidationFragment=" + this.eGDSInputValidationFragment + ")";
        }
    }

    /* compiled from: EGDSSearchFormLocationsFieldFragment.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Ll10/j0$e;", "", "", "__typename", "Ll10/g1;", "eGDSSecondaryButtonSwapperFragment", "<init>", "(Ljava/lang/String;Ll10/g1;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Ll10/g1;", "()Ll10/g1;", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l10.j0$e, reason: from toString */
    public static final /* data */ class VerticalSwapper {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final EGDSSecondaryButtonSwapperFragment eGDSSecondaryButtonSwapperFragment;

        public VerticalSwapper(@NotNull String __typename, EGDSSecondaryButtonSwapperFragment eGDSSecondaryButtonSwapperFragment) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            this.__typename = __typename;
            this.eGDSSecondaryButtonSwapperFragment = eGDSSecondaryButtonSwapperFragment;
        }

        /* renamed from: a, reason: from getter */
        public final EGDSSecondaryButtonSwapperFragment getEGDSSecondaryButtonSwapperFragment() {
            return this.eGDSSecondaryButtonSwapperFragment;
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
            if (!(other instanceof VerticalSwapper)) {
                return false;
            }
            VerticalSwapper verticalSwapper = (VerticalSwapper) other;
            return Intrinsics.m123810e(this.__typename, verticalSwapper.__typename) && Intrinsics.m123810e(this.eGDSSecondaryButtonSwapperFragment, verticalSwapper.eGDSSecondaryButtonSwapperFragment);
        }

        public int hashCode() {
            int iHashCode = this.__typename.hashCode() * 31;
            EGDSSecondaryButtonSwapperFragment eGDSSecondaryButtonSwapperFragment = this.eGDSSecondaryButtonSwapperFragment;
            return iHashCode + (eGDSSecondaryButtonSwapperFragment == null ? 0 : eGDSSecondaryButtonSwapperFragment.hashCode());
        }

        @NotNull
        public String toString() {
            return "VerticalSwapper(__typename=" + this.__typename + ", eGDSSecondaryButtonSwapperFragment=" + this.eGDSSecondaryButtonSwapperFragment + ")";
        }
    }

    public EGDSSearchFormLocationsFieldFragment(@NotNull String egdsElementId, @NotNull Origin origin, @NotNull Destination destination, HorizontalSwapper horizontalSwapper, VerticalSwapper verticalSwapper, List<Validation> list) {
        Intrinsics.checkNotNullParameter(egdsElementId, "egdsElementId");
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(destination, "destination");
        this.egdsElementId = egdsElementId;
        this.origin = origin;
        this.destination = destination;
        this.horizontalSwapper = horizontalSwapper;
        this.verticalSwapper = verticalSwapper;
        this.validations = list;
    }

    /* renamed from: b */
    public static /* synthetic */ EGDSSearchFormLocationsFieldFragment m134430b(EGDSSearchFormLocationsFieldFragment eGDSSearchFormLocationsFieldFragment, String str, Origin origin, Destination destination, HorizontalSwapper horizontalSwapper, VerticalSwapper verticalSwapper, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = eGDSSearchFormLocationsFieldFragment.egdsElementId;
        }
        if ((i14 & 2) != 0) {
            origin = eGDSSearchFormLocationsFieldFragment.origin;
        }
        if ((i14 & 4) != 0) {
            destination = eGDSSearchFormLocationsFieldFragment.destination;
        }
        if ((i14 & 8) != 0) {
            horizontalSwapper = eGDSSearchFormLocationsFieldFragment.horizontalSwapper;
        }
        if ((i14 & 16) != 0) {
            verticalSwapper = eGDSSearchFormLocationsFieldFragment.verticalSwapper;
        }
        if ((i14 & 32) != 0) {
            list = eGDSSearchFormLocationsFieldFragment.validations;
        }
        VerticalSwapper verticalSwapper2 = verticalSwapper;
        List list2 = list;
        return eGDSSearchFormLocationsFieldFragment.m134431a(str, origin, destination, horizontalSwapper, verticalSwapper2, list2);
    }

    @NotNull
    /* renamed from: a */
    public final EGDSSearchFormLocationsFieldFragment m134431a(@NotNull String egdsElementId, @NotNull Origin origin, @NotNull Destination destination, HorizontalSwapper horizontalSwapper, VerticalSwapper verticalSwapper, List<Validation> validations) {
        Intrinsics.checkNotNullParameter(egdsElementId, "egdsElementId");
        Intrinsics.checkNotNullParameter(origin, "origin");
        Intrinsics.checkNotNullParameter(destination, "destination");
        return new EGDSSearchFormLocationsFieldFragment(egdsElementId, origin, destination, horizontalSwapper, verticalSwapper, validations);
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final Destination getDestination() {
        return this.destination;
    }

    @NotNull
    /* renamed from: d, reason: from getter */
    public final String getEgdsElementId() {
        return this.egdsElementId;
    }

    /* renamed from: e, reason: from getter */
    public final HorizontalSwapper getHorizontalSwapper() {
        return this.horizontalSwapper;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGDSSearchFormLocationsFieldFragment)) {
            return false;
        }
        EGDSSearchFormLocationsFieldFragment eGDSSearchFormLocationsFieldFragment = (EGDSSearchFormLocationsFieldFragment) other;
        return Intrinsics.m123810e(this.egdsElementId, eGDSSearchFormLocationsFieldFragment.egdsElementId) && Intrinsics.m123810e(this.origin, eGDSSearchFormLocationsFieldFragment.origin) && Intrinsics.m123810e(this.destination, eGDSSearchFormLocationsFieldFragment.destination) && Intrinsics.m123810e(this.horizontalSwapper, eGDSSearchFormLocationsFieldFragment.horizontalSwapper) && Intrinsics.m123810e(this.verticalSwapper, eGDSSearchFormLocationsFieldFragment.verticalSwapper) && Intrinsics.m123810e(this.validations, eGDSSearchFormLocationsFieldFragment.validations);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final Origin getOrigin() {
        return this.origin;
    }

    /* renamed from: g */
    public final List<Validation> m134436g() {
        return this.validations;
    }

    /* renamed from: h, reason: from getter */
    public final VerticalSwapper getVerticalSwapper() {
        return this.verticalSwapper;
    }

    public int hashCode() {
        int iHashCode = ((((this.egdsElementId.hashCode() * 31) + this.origin.hashCode()) * 31) + this.destination.hashCode()) * 31;
        HorizontalSwapper horizontalSwapper = this.horizontalSwapper;
        int iHashCode2 = (iHashCode + (horizontalSwapper == null ? 0 : horizontalSwapper.hashCode())) * 31;
        VerticalSwapper verticalSwapper = this.verticalSwapper;
        int iHashCode3 = (iHashCode2 + (verticalSwapper == null ? 0 : verticalSwapper.hashCode())) * 31;
        List<Validation> list = this.validations;
        return iHashCode3 + (list != null ? list.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "EGDSSearchFormLocationsFieldFragment(egdsElementId=" + this.egdsElementId + ", origin=" + this.origin + ", destination=" + this.destination + ", horizontalSwapper=" + this.horizontalSwapper + ", verticalSwapper=" + this.verticalSwapper + ", validations=" + this.validations + ")";
    }
}
