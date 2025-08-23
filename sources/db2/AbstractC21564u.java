package db2;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import md0.TripCreationMetadataInput;
import md0.TripsPlanInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsDrawerView.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0003\u0004\u0005\u0006B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0003\u0007\b\t¨\u0006\n"}, m122960d2 = {"Ldb2/u;", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ldb2/u$a;", "Ldb2/u$b;", "Ldb2/u$c;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: db2.u */
/* loaded from: classes19.dex */
public abstract class AbstractC21564u {

    /* compiled from: TripsDrawerView.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Ldb2/u$a;", "Ldb2/u;", "<init>", "()V", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: db2.u$a */
    public static final class a extends AbstractC21564u {

        /* renamed from: a */
        @NotNull
        public static final a f74484a = new a();

        public a() {
            super(null);
        }
    }

    /* compiled from: TripsDrawerView.kt */
    @Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u0015\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002¢\u0006\u0004\b\u0005\u0010\u0006J\u0010\u0010\b\u001a\u00020\u0007HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Ldb2/u$b;", "Ldb2/u;", "Lma/w0;", "Lmd0/yq3;", "input", "<init>", "(Lma/w0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/w0;", "()Lma/w0;", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: db2.u$b, reason: from toString */
    public static final /* data */ class Creation extends AbstractC21564u {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final AbstractC46506w0<TripCreationMetadataInput> input;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Creation(@NotNull AbstractC46506w0<TripCreationMetadataInput> input) {
            super(null);
            Intrinsics.checkNotNullParameter(input, "input");
            this.input = input;
        }

        @NotNull
        /* renamed from: a */
        public final AbstractC46506w0<TripCreationMetadataInput> m63338a() {
            return this.input;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Creation) && Intrinsics.m123810e(this.input, ((Creation) other).input);
        }

        public int hashCode() {
            return this.input.hashCode();
        }

        @NotNull
        public String toString() {
            return "Creation(input=" + this.input + ")";
        }
    }

    /* compiled from: TripsDrawerView.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\n\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u00042\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Ldb2/u$c;", "Ldb2/u;", "Lmd0/gz3;", "input", "", "showHalfSheet", "<init>", "(Lmd0/gz3;Z)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/gz3;", "()Lmd0/gz3;", "b", "Z", "()Z", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: db2.u$c, reason: from toString */
    public static final /* data */ class Plan extends AbstractC21564u {

        /* renamed from: c */
        public static final int f74486c = 8;

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final TripsPlanInput input;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final boolean showHalfSheet;

        public /* synthetic */ Plan(TripsPlanInput tripsPlanInput, boolean z14, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this(tripsPlanInput, (i14 & 2) != 0 ? false : z14);
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final TripsPlanInput getInput() {
            return this.input;
        }

        /* renamed from: b, reason: from getter */
        public final boolean getShowHalfSheet() {
            return this.showHalfSheet;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Plan)) {
                return false;
            }
            Plan plan = (Plan) other;
            return Intrinsics.m123810e(this.input, plan.input) && this.showHalfSheet == plan.showHalfSheet;
        }

        public int hashCode() {
            return (this.input.hashCode() * 31) + Boolean.hashCode(this.showHalfSheet);
        }

        @NotNull
        public String toString() {
            return "Plan(input=" + this.input + ", showHalfSheet=" + this.showHalfSheet + ")";
        }

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public Plan(@NotNull TripsPlanInput input, boolean z14) {
            super(null);
            Intrinsics.checkNotNullParameter(input, "input");
            this.input = input;
            this.showHalfSheet = z14;
        }
    }

    public /* synthetic */ AbstractC21564u(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC21564u() {
    }
}
