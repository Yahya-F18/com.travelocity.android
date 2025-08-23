package s30;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: TripsSignalFieldIdExistingValues.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u0002¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\rHÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001f\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015¨\u0006\u0018"}, m122960d2 = {"Ls30/gm;", "Lma/m0;", "", "", "ids", "prefixes", "<init>", "(Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "e", "b", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.gm, reason: from toString */
/* loaded from: classes16.dex */
public final /* data */ class TripsSignalFieldIdExistingValues implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> ids;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<String> prefixes;

    public TripsSignalFieldIdExistingValues(@NotNull List<String> ids, List<String> list) {
        Intrinsics.checkNotNullParameter(ids, "ids");
        this.ids = ids;
        this.prefixes = list;
    }

    @NotNull
    /* renamed from: a */
    public final List<String> m211301a() {
        return this.ids;
    }

    /* renamed from: b */
    public final List<String> m211302b() {
        return this.prefixes;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TripsSignalFieldIdExistingValues)) {
            return false;
        }
        TripsSignalFieldIdExistingValues tripsSignalFieldIdExistingValues = (TripsSignalFieldIdExistingValues) other;
        return Intrinsics.m123810e(this.ids, tripsSignalFieldIdExistingValues.ids) && Intrinsics.m123810e(this.prefixes, tripsSignalFieldIdExistingValues.prefixes);
    }

    public int hashCode() {
        int iHashCode = this.ids.hashCode() * 31;
        List<String> list = this.prefixes;
        return iHashCode + (list == null ? 0 : list.hashCode());
    }

    @NotNull
    public String toString() {
        return "TripsSignalFieldIdExistingValues(ids=" + this.ids + ", prefixes=" + this.prefixes + ")";
    }
}
