package com.expedia.packages.psr.common.sharedUI.compose.map;

import java.util.List;
import ke.EgdsBasicMap;
import kotlin.AbstractC21841u;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import uz2.AbstractC76863d;

/* compiled from: PackagesMap.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005¢\u0006\u0004\b\b\u0010\tJ\u0016\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\n\u0010\u000bJ\u0016\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0003¢\u0006\u0004\b\f\u0010\rJ0\u0010\u000e\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005HÆ\u0001¢\u0006\u0004\b\u000e\u0010\u000fJ\u0010\u0010\u0011\u001a\u00020\u0010HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0018\u001a\u00020\u00172\b\u0010\u0016\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0018\u0010\u0019R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010\u001a\u001a\u0004\b\u001b\u0010\u000bR\u001d\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00060\u00058\u0006¢\u0006\f\n\u0004\b\u0007\u0010\u001c\u001a\u0004\b\u001d\u0010\r¨\u0006\u001e"}, m122960d2 = {"Lcom/expedia/packages/psr/common/sharedUI/compose/map/PackagesMapData;", "", "Luz2/d;", "Lke/n0;", "mapData", "", "Ldh1/u$a;", "cards", "<init>", "(Luz2/d;Ljava/util/List;)V", "component1", "()Luz2/d;", "component2", "()Ljava/util/List;", "copy", "(Luz2/d;Ljava/util/List;)Lcom/expedia/packages/psr/common/sharedUI/compose/map/PackagesMapData;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Luz2/d;", "getMapData", "Ljava/util/List;", "getCards", "packages_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes6.dex */
public final /* data */ class PackagesMapData {
    public static final int $stable = 0;

    @NotNull
    private final List<AbstractC21841u.PackageSearchCard> cards;

    @NotNull
    private final AbstractC76863d<EgdsBasicMap> mapData;

    public PackagesMapData(@NotNull AbstractC76863d<EgdsBasicMap> mapData, @NotNull List<AbstractC21841u.PackageSearchCard> cards) {
        Intrinsics.checkNotNullParameter(mapData, "mapData");
        Intrinsics.checkNotNullParameter(cards, "cards");
        this.mapData = mapData;
        this.cards = cards;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ PackagesMapData copy$default(PackagesMapData packagesMapData, AbstractC76863d abstractC76863d, List list, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            abstractC76863d = packagesMapData.mapData;
        }
        if ((i14 & 2) != 0) {
            list = packagesMapData.cards;
        }
        return packagesMapData.copy(abstractC76863d, list);
    }

    @NotNull
    public final AbstractC76863d<EgdsBasicMap> component1() {
        return this.mapData;
    }

    @NotNull
    public final List<AbstractC21841u.PackageSearchCard> component2() {
        return this.cards;
    }

    @NotNull
    public final PackagesMapData copy(@NotNull AbstractC76863d<EgdsBasicMap> mapData, @NotNull List<AbstractC21841u.PackageSearchCard> cards) {
        Intrinsics.checkNotNullParameter(mapData, "mapData");
        Intrinsics.checkNotNullParameter(cards, "cards");
        return new PackagesMapData(mapData, cards);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PackagesMapData)) {
            return false;
        }
        PackagesMapData packagesMapData = (PackagesMapData) other;
        return Intrinsics.m123810e(this.mapData, packagesMapData.mapData) && Intrinsics.m123810e(this.cards, packagesMapData.cards);
    }

    @NotNull
    public final List<AbstractC21841u.PackageSearchCard> getCards() {
        return this.cards;
    }

    @NotNull
    public final AbstractC76863d<EgdsBasicMap> getMapData() {
        return this.mapData;
    }

    public int hashCode() {
        return (this.mapData.hashCode() * 31) + this.cards.hashCode();
    }

    @NotNull
    public String toString() {
        return "PackagesMapData(mapData=" + this.mapData + ", cards=" + this.cards + ")";
    }
}
