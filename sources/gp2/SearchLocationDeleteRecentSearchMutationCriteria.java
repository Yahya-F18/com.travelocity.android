package gp2;

import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.InterfaceC27756j;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchLocationDeleteRecentSearchMutationCriteria.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u000b\b\u0081\b\u0018\u00002\u00020\u0001B?\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0002\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0002¢\u0006\u0004\b\n\u0010\u000bJJ\u0010\f\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00022\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0002HÆ\u0001¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0003HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0010\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001a\u0010\u0014\u001a\u00020\u00132\b\u0010\u0012\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0016\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\u0005\u001a\u00020\u00038\u0006¢\u0006\f\n\u0004\b\u0019\u0010\u001a\u001a\u0004\b\u001b\u0010\u000fR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0016\u001a\u0004\b\u001c\u0010\u0018R\u001d\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00028\u0006¢\u0006\f\n\u0004\b\u001c\u0010\u0016\u001a\u0004\b\u001d\u0010\u0018¨\u0006\u001e"}, m122960d2 = {"Lgp2/e;", "", "", "", "gaiaIdList", CarConstants.KEY_LINE_OF_BUSINESS, "Lfp2/j;", "itemList", "", "positionList", "<init>", "(Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)Lgp2/e;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "b", "Ljava/lang/String;", "e", "d", "getPositionList", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gp2.e, reason: from toString */
/* loaded from: classes2.dex */
public final /* data */ class SearchLocationDeleteRecentSearchMutationCriteria {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<String> gaiaIdList;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final String lineOfBusiness;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<InterfaceC27756j> itemList;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Integer> positionList;

    /* JADX WARN: Multi-variable type inference failed */
    public SearchLocationDeleteRecentSearchMutationCriteria(@NotNull List<String> gaiaIdList, @NotNull String lineOfBusiness, @NotNull List<? extends InterfaceC27756j> itemList, @NotNull List<Integer> positionList) {
        Intrinsics.checkNotNullParameter(gaiaIdList, "gaiaIdList");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        Intrinsics.checkNotNullParameter(positionList, "positionList");
        this.gaiaIdList = gaiaIdList;
        this.lineOfBusiness = lineOfBusiness;
        this.itemList = itemList;
        this.positionList = positionList;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: b */
    public static /* synthetic */ SearchLocationDeleteRecentSearchMutationCriteria m91124b(SearchLocationDeleteRecentSearchMutationCriteria searchLocationDeleteRecentSearchMutationCriteria, List list, String str, List list2, List list3, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = searchLocationDeleteRecentSearchMutationCriteria.gaiaIdList;
        }
        if ((i14 & 2) != 0) {
            str = searchLocationDeleteRecentSearchMutationCriteria.lineOfBusiness;
        }
        if ((i14 & 4) != 0) {
            list2 = searchLocationDeleteRecentSearchMutationCriteria.itemList;
        }
        if ((i14 & 8) != 0) {
            list3 = searchLocationDeleteRecentSearchMutationCriteria.positionList;
        }
        return searchLocationDeleteRecentSearchMutationCriteria.m91125a(list, str, list2, list3);
    }

    @NotNull
    /* renamed from: a */
    public final SearchLocationDeleteRecentSearchMutationCriteria m91125a(@NotNull List<String> gaiaIdList, @NotNull String lineOfBusiness, @NotNull List<? extends InterfaceC27756j> itemList, @NotNull List<Integer> positionList) {
        Intrinsics.checkNotNullParameter(gaiaIdList, "gaiaIdList");
        Intrinsics.checkNotNullParameter(lineOfBusiness, "lineOfBusiness");
        Intrinsics.checkNotNullParameter(itemList, "itemList");
        Intrinsics.checkNotNullParameter(positionList, "positionList");
        return new SearchLocationDeleteRecentSearchMutationCriteria(gaiaIdList, lineOfBusiness, itemList, positionList);
    }

    @NotNull
    /* renamed from: c */
    public final List<String> m91126c() {
        return this.gaiaIdList;
    }

    @NotNull
    /* renamed from: d */
    public final List<InterfaceC27756j> m91127d() {
        return this.itemList;
    }

    @NotNull
    /* renamed from: e, reason: from getter */
    public final String getLineOfBusiness() {
        return this.lineOfBusiness;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SearchLocationDeleteRecentSearchMutationCriteria)) {
            return false;
        }
        SearchLocationDeleteRecentSearchMutationCriteria searchLocationDeleteRecentSearchMutationCriteria = (SearchLocationDeleteRecentSearchMutationCriteria) other;
        return Intrinsics.m123810e(this.gaiaIdList, searchLocationDeleteRecentSearchMutationCriteria.gaiaIdList) && Intrinsics.m123810e(this.lineOfBusiness, searchLocationDeleteRecentSearchMutationCriteria.lineOfBusiness) && Intrinsics.m123810e(this.itemList, searchLocationDeleteRecentSearchMutationCriteria.itemList) && Intrinsics.m123810e(this.positionList, searchLocationDeleteRecentSearchMutationCriteria.positionList);
    }

    public int hashCode() {
        return (((((this.gaiaIdList.hashCode() * 31) + this.lineOfBusiness.hashCode()) * 31) + this.itemList.hashCode()) * 31) + this.positionList.hashCode();
    }

    @NotNull
    public String toString() {
        return "SearchLocationDeleteRecentSearchMutationCriteria(gaiaIdList=" + this.gaiaIdList + ", lineOfBusiness=" + this.lineOfBusiness + ", itemList=" + this.itemList + ", positionList=" + this.positionList + ")";
    }

    public /* synthetic */ SearchLocationDeleteRecentSearchMutationCriteria(List list, String str, List list2, List list3, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? C41063f.m123527n() : list, str, (i14 & 4) != 0 ? C41063f.m123527n() : list2, (i14 & 8) != 0 ? C41063f.m123527n() : list3);
    }
}
