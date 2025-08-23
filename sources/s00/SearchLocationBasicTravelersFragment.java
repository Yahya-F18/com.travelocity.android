package s00;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchLocationBasicTravelersFragment.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\u0000\n\u0002\b\u000f\b\u0087\b\u0018\u00002\u00020\u0001B)\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u000e\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u0004\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u0010\u0010\r\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\r\u0010\u000eJ\u001a\u0010\u0011\u001a\u00020\u00062\b\u0010\u0010\u001a\u0004\u0018\u00010\u000fHÖ\u0003¢\u0006\u0004\b\u0011\u0010\u0012R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u000eR\u001f\u0010\u0005\u001a\n\u0012\u0004\u0012\u00020\u0002\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0017\u001a\u0004\b\u0018\u0010\u0019R\u0019\u0010\u0007\u001a\u0004\u0018\u00010\u00068\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u001d¨\u0006\u001e"}, m122960d2 = {"Ls00/s;", "Lma/m0;", "", "adults", "", "childrenAges", "", "pets", "<init>", "(ILjava/util/List;Ljava/lang/Boolean;)V", "", "toString", "()Ljava/lang/String;", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "d", "I", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "e", "Ljava/util/List;", "b", "()Ljava/util/List;", PhoneLaunchActivity.TAG, "Ljava/lang/Boolean;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/lang/Boolean;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s00.s, reason: from toString */
/* loaded from: classes15.dex */
public final /* data */ class SearchLocationBasicTravelersFragment implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final int adults;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    public final List<Integer> childrenAges;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    public final Boolean pets;

    public SearchLocationBasicTravelersFragment(int i14, List<Integer> list, Boolean bool) {
        this.adults = i14;
        this.childrenAges = list;
        this.pets = bool;
    }

    /* renamed from: a, reason: from getter */
    public final int getAdults() {
        return this.adults;
    }

    /* renamed from: b */
    public final List<Integer> m210022b() {
        return this.childrenAges;
    }

    /* renamed from: c, reason: from getter */
    public final Boolean getPets() {
        return this.pets;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchLocationBasicTravelersFragment)) {
            return false;
        }
        SearchLocationBasicTravelersFragment searchLocationBasicTravelersFragment = (SearchLocationBasicTravelersFragment) other;
        return this.adults == searchLocationBasicTravelersFragment.adults && Intrinsics.m123810e(this.childrenAges, searchLocationBasicTravelersFragment.childrenAges) && Intrinsics.m123810e(this.pets, searchLocationBasicTravelersFragment.pets);
    }

    public int hashCode() {
        int iHashCode = Integer.hashCode(this.adults) * 31;
        List<Integer> list = this.childrenAges;
        int iHashCode2 = (iHashCode + (list == null ? 0 : list.hashCode())) * 31;
        Boolean bool = this.pets;
        return iHashCode2 + (bool != null ? bool.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "SearchLocationBasicTravelersFragment(adults=" + this.adults + ", childrenAges=" + this.childrenAges + ", pets=" + this.pets + ")";
    }
}
