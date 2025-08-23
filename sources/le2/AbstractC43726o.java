package le2;

import com.expedia.android.maps.api.Bounds;
import com.expedia.android.maps.api.EGLatLng;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import md0.ShoppingSearchCriteriaInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertiesQuickFilter.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0004\u0004\u0005\u0006\u0007B\t\b\u0004¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0001\u0004\b\t\n\u000b¨\u0006\f"}, m122960d2 = {"Lle2/o;", "", "<init>", "()V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "d", "b", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lle2/o$a;", "Lle2/o$b;", "Lle2/o$c;", "Lle2/o$d;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: le2.o */
/* loaded from: classes19.dex */
public abstract class AbstractC43726o {

    /* compiled from: PropertiesQuickFilter.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lle2/o$a;", "Lle2/o;", "<init>", "()V", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: le2.o$a */
    public static final class a extends AbstractC43726o {

        /* renamed from: a */
        @NotNull
        public static final a f175075a = new a();

        public a() {
            super(null);
        }
    }

    /* compiled from: PropertiesQuickFilter.kt */
    @Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\u0016\b\u0002\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0011\u001a\u00020\u00102\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R%\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lle2/o$b;", "Lle2/o;", "Lkotlin/Pair;", "Lcom/expedia/android/maps/api/EGLatLng;", "Lcom/expedia/android/maps/api/Bounds;", "cameraState", "<init>", "(Lkotlin/Pair;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/Pair;", "getCameraState", "()Lkotlin/Pair;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: le2.o$b, reason: from toString */
    public static final /* data */ class AllFiltersClicked extends AbstractC43726o {

        /* renamed from: b */
        public static final int f175076b = Bounds.$stable | EGLatLng.$stable;

        /* renamed from: a, reason: from kotlin metadata and from toString */
        public final Pair<EGLatLng, Bounds> cameraState;

        /* JADX WARN: Multi-variable type inference failed */
        public AllFiltersClicked() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof AllFiltersClicked) && Intrinsics.m123810e(this.cameraState, ((AllFiltersClicked) other).cameraState);
        }

        public int hashCode() {
            Pair<EGLatLng, Bounds> pair = this.cameraState;
            if (pair == null) {
                return 0;
            }
            return pair.hashCode();
        }

        @NotNull
        public String toString() {
            return "AllFiltersClicked(cameraState=" + this.cameraState + ")";
        }

        public /* synthetic */ AllFiltersClicked(Pair pair, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? null : pair);
        }

        public AllFiltersClicked(Pair<EGLatLng, Bounds> pair) {
            super(null);
            this.cameraState = pair;
        }
    }

    /* compiled from: PropertiesQuickFilter.kt */
    @Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0006\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0007\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0007\u0010\bJ\u0010\u0010\n\u001a\u00020\tHÖ\u0001¢\u0006\u0004\b\n\u0010\u000bJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\fHÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lle2/o$c;", "Lle2/o;", "Lmd0/ge3;", "serverFilterCriteria", "<init>", "(Lmd0/ge3;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/ge3;", "()Lmd0/ge3;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: le2.o$c, reason: from toString */
    public static final /* data */ class FilterCriteriaUpdated extends AbstractC43726o {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingSearchCriteriaInput serverFilterCriteria;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public FilterCriteriaUpdated(@NotNull ShoppingSearchCriteriaInput serverFilterCriteria) {
            super(null);
            Intrinsics.checkNotNullParameter(serverFilterCriteria, "serverFilterCriteria");
            this.serverFilterCriteria = serverFilterCriteria;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final ShoppingSearchCriteriaInput getServerFilterCriteria() {
            return this.serverFilterCriteria;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof FilterCriteriaUpdated) && Intrinsics.m123810e(this.serverFilterCriteria, ((FilterCriteriaUpdated) other).serverFilterCriteria);
        }

        public int hashCode() {
            return this.serverFilterCriteria.hashCode();
        }

        @NotNull
        public String toString() {
            return "FilterCriteriaUpdated(serverFilterCriteria=" + this.serverFilterCriteria + ")";
        }
    }

    /* compiled from: PropertiesQuickFilter.kt */
    @Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0016\b\u0002\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0004¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\u000e\u001a\u00020\rHÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u001a\u0010\u0013\u001a\u00020\u00122\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010HÖ\u0003¢\u0006\u0004\b\u0013\u0010\u0014R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R%\u0010\u0007\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0019\u001a\u0004\b\u0015\u0010\u001a¨\u0006\u001b"}, m122960d2 = {"Lle2/o$d;", "Lle2/o;", "Lmd0/ge3;", "newSearchCriteriaInput", "Lkotlin/Pair;", "Lcom/expedia/android/maps/api/EGLatLng;", "Lcom/expedia/android/maps/api/Bounds;", "cameraState", "<init>", "(Lmd0/ge3;Lkotlin/Pair;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/ge3;", "b", "()Lmd0/ge3;", "Lkotlin/Pair;", "()Lkotlin/Pair;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: le2.o$d, reason: from toString */
    public static final /* data */ class QuickFiltersApplied extends AbstractC43726o {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final ShoppingSearchCriteriaInput newSearchCriteriaInput;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        public final Pair<EGLatLng, Bounds> cameraState;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public QuickFiltersApplied(@NotNull ShoppingSearchCriteriaInput newSearchCriteriaInput, Pair<EGLatLng, Bounds> pair) {
            super(null);
            Intrinsics.checkNotNullParameter(newSearchCriteriaInput, "newSearchCriteriaInput");
            this.newSearchCriteriaInput = newSearchCriteriaInput;
            this.cameraState = pair;
        }

        /* renamed from: a */
        public final Pair<EGLatLng, Bounds> m137265a() {
            return this.cameraState;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final ShoppingSearchCriteriaInput getNewSearchCriteriaInput() {
            return this.newSearchCriteriaInput;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof QuickFiltersApplied)) {
                return false;
            }
            QuickFiltersApplied quickFiltersApplied = (QuickFiltersApplied) other;
            return Intrinsics.m123810e(this.newSearchCriteriaInput, quickFiltersApplied.newSearchCriteriaInput) && Intrinsics.m123810e(this.cameraState, quickFiltersApplied.cameraState);
        }

        public int hashCode() {
            int iHashCode = this.newSearchCriteriaInput.hashCode() * 31;
            Pair<EGLatLng, Bounds> pair = this.cameraState;
            return iHashCode + (pair == null ? 0 : pair.hashCode());
        }

        @NotNull
        public String toString() {
            return "QuickFiltersApplied(newSearchCriteriaInput=" + this.newSearchCriteriaInput + ", cameraState=" + this.cameraState + ")";
        }
    }

    public /* synthetic */ AbstractC43726o(DefaultConstructorMarker defaultConstructorMarker) {
        this();
    }

    public AbstractC43726o() {
    }
}
