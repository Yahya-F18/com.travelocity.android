package kotlin;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import ke.EgdsBasicMap;
import ke.PackageClientsideAnalytics;
import kotlin.AbstractC21841u;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PackageSeachVO.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0012\b\u0087\b\u0018\u00002\u00020\u0001BA\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\f\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u001a\u0010\u0015\u001a\u00020\u00142\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0015\u0010\u0016R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0017\u0010\u0018\u001a\u0004\b\u0017\u0010\u0019R\u0019\u0010\u0006\u001a\u0004\u0018\u00010\u00058\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u001b\u001a\u0004\b\u001c\u0010\u000fR\u0019\u0010\b\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b\u001d\u0010\u001e\u001a\u0004\b\u001f\u0010 R\u0019\u0010\t\u001a\u0004\u0018\u00010\u00078\u0006¢\u0006\f\n\u0004\b!\u0010\u001e\u001a\u0004\b\"\u0010 R\u0017\u0010\u000b\u001a\u00020\n8\u0006¢\u0006\f\n\u0004\b#\u0010$\u001a\u0004\b\u001a\u0010%¨\u0006&"}, m122960d2 = {"Ldh1/w;", "", "", "Ldh1/u$a;", "cards", "", Constants.HOTEL_FILTER_ACCESSIBILITY, "Lke/q2;", "openAnalytics", "closeAnalytics", "Lke/n0;", "map", "<init>", "(Ljava/util/List;Ljava/lang/String;Lke/q2;Lke/q2;Lke/n0;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Ljava/lang/String;", "getAccessibility", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lke/q2;", "getOpenAnalytics", "()Lke/q2;", "d", "getCloseAnalytics", "e", "Lke/n0;", "()Lke/n0;", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dh1.w, reason: from toString */
/* loaded from: classes18.dex */
public final /* data */ class PackagesMap {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<AbstractC21841u.PackageSearchCard> cards;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final String accessibility;

    /* renamed from: c, reason: from kotlin metadata and from toString */
    public final PackageClientsideAnalytics openAnalytics;

    /* renamed from: d, reason: from kotlin metadata and from toString */
    public final PackageClientsideAnalytics closeAnalytics;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final EgdsBasicMap map;

    public PackagesMap(@NotNull List<AbstractC21841u.PackageSearchCard> cards, String str, PackageClientsideAnalytics packageClientsideAnalytics, PackageClientsideAnalytics packageClientsideAnalytics2, @NotNull EgdsBasicMap map) {
        Intrinsics.checkNotNullParameter(cards, "cards");
        Intrinsics.checkNotNullParameter(map, "map");
        this.cards = cards;
        this.accessibility = str;
        this.openAnalytics = packageClientsideAnalytics;
        this.closeAnalytics = packageClientsideAnalytics2;
        this.map = map;
    }

    @NotNull
    /* renamed from: a */
    public final List<AbstractC21841u.PackageSearchCard> m64150a() {
        return this.cards;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final EgdsBasicMap getMap() {
        return this.map;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackagesMap)) {
            return false;
        }
        PackagesMap packagesMap = (PackagesMap) other;
        return Intrinsics.m123810e(this.cards, packagesMap.cards) && Intrinsics.m123810e(this.accessibility, packagesMap.accessibility) && Intrinsics.m123810e(this.openAnalytics, packagesMap.openAnalytics) && Intrinsics.m123810e(this.closeAnalytics, packagesMap.closeAnalytics) && Intrinsics.m123810e(this.map, packagesMap.map);
    }

    public int hashCode() {
        int iHashCode = this.cards.hashCode() * 31;
        String str = this.accessibility;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        PackageClientsideAnalytics packageClientsideAnalytics = this.openAnalytics;
        int iHashCode3 = (iHashCode2 + (packageClientsideAnalytics == null ? 0 : packageClientsideAnalytics.hashCode())) * 31;
        PackageClientsideAnalytics packageClientsideAnalytics2 = this.closeAnalytics;
        return ((iHashCode3 + (packageClientsideAnalytics2 != null ? packageClientsideAnalytics2.hashCode() : 0)) * 31) + this.map.hashCode();
    }

    @NotNull
    public String toString() {
        return "PackagesMap(cards=" + this.cards + ", accessibility=" + this.accessibility + ", openAnalytics=" + this.openAnalytics + ", closeAnalytics=" + this.closeAnalytics + ", map=" + this.map + ")";
    }
}
