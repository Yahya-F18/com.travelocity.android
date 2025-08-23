package com.expedia.bookings.launch;

import com.expedia.bookings.androidcommon.uilistitem.MojoItem;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MergedStateFlowHolder.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b#\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001Bm\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n\u0012\u0006\u0010\u000b\u001a\u00020\u0003\u0012\u0006\u0010\f\u001a\u00020\u0003\u0012\u0006\u0010\r\u001a\u00020\u0003\u0012\u0006\u0010\u000e\u001a\u00020\u0003\u0012\u0006\u0010\u000f\u001a\u00020\u0003¢\u0006\u0004\b\u0010\u0010\u0011J\t\u0010 \u001a\u00020\u0003HÆ\u0003J\t\u0010!\u001a\u00020\u0003HÆ\u0003J\t\u0010\"\u001a\u00020\u0003HÆ\u0003J\t\u0010#\u001a\u00020\u0003HÆ\u0003J\t\u0010$\u001a\u00020\u0003HÆ\u0003J\t\u0010%\u001a\u00020\u0003HÆ\u0003J\u000f\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00030\nHÆ\u0003J\t\u0010'\u001a\u00020\u0003HÆ\u0003J\t\u0010(\u001a\u00020\u0003HÆ\u0003J\t\u0010)\u001a\u00020\u0003HÆ\u0003J\t\u0010*\u001a\u00020\u0003HÆ\u0003J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\u0087\u0001\u0010,\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00032\b\b\u0002\u0010\f\u001a\u00020\u00032\b\b\u0002\u0010\r\u001a\u00020\u00032\b\b\u0002\u0010\u000e\u001a\u00020\u00032\b\b\u0002\u0010\u000f\u001a\u00020\u0003HÆ\u0001J\u0013\u0010-\u001a\u00020.2\b\u0010/\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00100\u001a\u000201HÖ\u0001J\t\u00102\u001a\u000203HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00030\n¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u000b\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013R\u0011\u0010\f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0013R\u0011\u0010\r\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0013R\u0011\u0010\u000e\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u0013R\u0011\u0010\u000f\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0013¨\u00064"}, m122960d2 = {"Lcom/expedia/bookings/launch/MojoCollection;", "", "mojoNextUpcomingAndTrips", "Lcom/expedia/bookings/androidcommon/uilistitem/MojoItem;", "mojoSavedTrips", "mojoMerchHero", "mojoSlimBrandMessaging", "mojoMerchTiles", "mojoSnowflake", "mojoRecentSearches", "", "mojoRTB", "mojoPromotions", "mojoDealsBanner", "mojoSavingFootnotes", "aerofoilHero", "<init>", "(Lcom/expedia/bookings/androidcommon/uilistitem/MojoItem;Lcom/expedia/bookings/androidcommon/uilistitem/MojoItem;Lcom/expedia/bookings/androidcommon/uilistitem/MojoItem;Lcom/expedia/bookings/androidcommon/uilistitem/MojoItem;Lcom/expedia/bookings/androidcommon/uilistitem/MojoItem;Lcom/expedia/bookings/androidcommon/uilistitem/MojoItem;Ljava/util/List;Lcom/expedia/bookings/androidcommon/uilistitem/MojoItem;Lcom/expedia/bookings/androidcommon/uilistitem/MojoItem;Lcom/expedia/bookings/androidcommon/uilistitem/MojoItem;Lcom/expedia/bookings/androidcommon/uilistitem/MojoItem;Lcom/expedia/bookings/androidcommon/uilistitem/MojoItem;)V", "getMojoNextUpcomingAndTrips", "()Lcom/expedia/bookings/androidcommon/uilistitem/MojoItem;", "getMojoSavedTrips", "getMojoMerchHero", "getMojoSlimBrandMessaging", "getMojoMerchTiles", "getMojoSnowflake", "getMojoRecentSearches", "()Ljava/util/List;", "getMojoRTB", "getMojoPromotions", "getMojoDealsBanner", "getMojoSavingFootnotes", "getAerofoilHero", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "component11", "component12", "copy", "equals", "", "other", "hashCode", "", "toString", "", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class MojoCollection {
    public static final int $stable = 8;

    @NotNull
    private final MojoItem aerofoilHero;

    @NotNull
    private final MojoItem mojoDealsBanner;

    @NotNull
    private final MojoItem mojoMerchHero;

    @NotNull
    private final MojoItem mojoMerchTiles;

    @NotNull
    private final MojoItem mojoNextUpcomingAndTrips;

    @NotNull
    private final MojoItem mojoPromotions;

    @NotNull
    private final MojoItem mojoRTB;

    @NotNull
    private final List<MojoItem> mojoRecentSearches;

    @NotNull
    private final MojoItem mojoSavedTrips;

    @NotNull
    private final MojoItem mojoSavingFootnotes;

    @NotNull
    private final MojoItem mojoSlimBrandMessaging;

    @NotNull
    private final MojoItem mojoSnowflake;

    public MojoCollection(@NotNull MojoItem mojoNextUpcomingAndTrips, @NotNull MojoItem mojoSavedTrips, @NotNull MojoItem mojoMerchHero, @NotNull MojoItem mojoSlimBrandMessaging, @NotNull MojoItem mojoMerchTiles, @NotNull MojoItem mojoSnowflake, @NotNull List<MojoItem> mojoRecentSearches, @NotNull MojoItem mojoRTB, @NotNull MojoItem mojoPromotions, @NotNull MojoItem mojoDealsBanner, @NotNull MojoItem mojoSavingFootnotes, @NotNull MojoItem aerofoilHero) {
        Intrinsics.checkNotNullParameter(mojoNextUpcomingAndTrips, "mojoNextUpcomingAndTrips");
        Intrinsics.checkNotNullParameter(mojoSavedTrips, "mojoSavedTrips");
        Intrinsics.checkNotNullParameter(mojoMerchHero, "mojoMerchHero");
        Intrinsics.checkNotNullParameter(mojoSlimBrandMessaging, "mojoSlimBrandMessaging");
        Intrinsics.checkNotNullParameter(mojoMerchTiles, "mojoMerchTiles");
        Intrinsics.checkNotNullParameter(mojoSnowflake, "mojoSnowflake");
        Intrinsics.checkNotNullParameter(mojoRecentSearches, "mojoRecentSearches");
        Intrinsics.checkNotNullParameter(mojoRTB, "mojoRTB");
        Intrinsics.checkNotNullParameter(mojoPromotions, "mojoPromotions");
        Intrinsics.checkNotNullParameter(mojoDealsBanner, "mojoDealsBanner");
        Intrinsics.checkNotNullParameter(mojoSavingFootnotes, "mojoSavingFootnotes");
        Intrinsics.checkNotNullParameter(aerofoilHero, "aerofoilHero");
        this.mojoNextUpcomingAndTrips = mojoNextUpcomingAndTrips;
        this.mojoSavedTrips = mojoSavedTrips;
        this.mojoMerchHero = mojoMerchHero;
        this.mojoSlimBrandMessaging = mojoSlimBrandMessaging;
        this.mojoMerchTiles = mojoMerchTiles;
        this.mojoSnowflake = mojoSnowflake;
        this.mojoRecentSearches = mojoRecentSearches;
        this.mojoRTB = mojoRTB;
        this.mojoPromotions = mojoPromotions;
        this.mojoDealsBanner = mojoDealsBanner;
        this.mojoSavingFootnotes = mojoSavingFootnotes;
        this.aerofoilHero = aerofoilHero;
    }

    public static /* synthetic */ MojoCollection copy$default(MojoCollection mojoCollection, MojoItem mojoItem, MojoItem mojoItem2, MojoItem mojoItem3, MojoItem mojoItem4, MojoItem mojoItem5, MojoItem mojoItem6, List list, MojoItem mojoItem7, MojoItem mojoItem8, MojoItem mojoItem9, MojoItem mojoItem10, MojoItem mojoItem11, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            mojoItem = mojoCollection.mojoNextUpcomingAndTrips;
        }
        if ((i14 & 2) != 0) {
            mojoItem2 = mojoCollection.mojoSavedTrips;
        }
        if ((i14 & 4) != 0) {
            mojoItem3 = mojoCollection.mojoMerchHero;
        }
        if ((i14 & 8) != 0) {
            mojoItem4 = mojoCollection.mojoSlimBrandMessaging;
        }
        if ((i14 & 16) != 0) {
            mojoItem5 = mojoCollection.mojoMerchTiles;
        }
        if ((i14 & 32) != 0) {
            mojoItem6 = mojoCollection.mojoSnowflake;
        }
        if ((i14 & 64) != 0) {
            list = mojoCollection.mojoRecentSearches;
        }
        if ((i14 & 128) != 0) {
            mojoItem7 = mojoCollection.mojoRTB;
        }
        if ((i14 & 256) != 0) {
            mojoItem8 = mojoCollection.mojoPromotions;
        }
        if ((i14 & 512) != 0) {
            mojoItem9 = mojoCollection.mojoDealsBanner;
        }
        if ((i14 & 1024) != 0) {
            mojoItem10 = mojoCollection.mojoSavingFootnotes;
        }
        if ((i14 & 2048) != 0) {
            mojoItem11 = mojoCollection.aerofoilHero;
        }
        MojoItem mojoItem12 = mojoItem10;
        MojoItem mojoItem13 = mojoItem11;
        MojoItem mojoItem14 = mojoItem8;
        MojoItem mojoItem15 = mojoItem9;
        List list2 = list;
        MojoItem mojoItem16 = mojoItem7;
        MojoItem mojoItem17 = mojoItem5;
        MojoItem mojoItem18 = mojoItem6;
        return mojoCollection.copy(mojoItem, mojoItem2, mojoItem3, mojoItem4, mojoItem17, mojoItem18, list2, mojoItem16, mojoItem14, mojoItem15, mojoItem12, mojoItem13);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final MojoItem getMojoNextUpcomingAndTrips() {
        return this.mojoNextUpcomingAndTrips;
    }

    @NotNull
    /* renamed from: component10, reason: from getter */
    public final MojoItem getMojoDealsBanner() {
        return this.mojoDealsBanner;
    }

    @NotNull
    /* renamed from: component11, reason: from getter */
    public final MojoItem getMojoSavingFootnotes() {
        return this.mojoSavingFootnotes;
    }

    @NotNull
    /* renamed from: component12, reason: from getter */
    public final MojoItem getAerofoilHero() {
        return this.aerofoilHero;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final MojoItem getMojoSavedTrips() {
        return this.mojoSavedTrips;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final MojoItem getMojoMerchHero() {
        return this.mojoMerchHero;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final MojoItem getMojoSlimBrandMessaging() {
        return this.mojoSlimBrandMessaging;
    }

    @NotNull
    /* renamed from: component5, reason: from getter */
    public final MojoItem getMojoMerchTiles() {
        return this.mojoMerchTiles;
    }

    @NotNull
    /* renamed from: component6, reason: from getter */
    public final MojoItem getMojoSnowflake() {
        return this.mojoSnowflake;
    }

    @NotNull
    public final List<MojoItem> component7() {
        return this.mojoRecentSearches;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final MojoItem getMojoRTB() {
        return this.mojoRTB;
    }

    @NotNull
    /* renamed from: component9, reason: from getter */
    public final MojoItem getMojoPromotions() {
        return this.mojoPromotions;
    }

    @NotNull
    public final MojoCollection copy(@NotNull MojoItem mojoNextUpcomingAndTrips, @NotNull MojoItem mojoSavedTrips, @NotNull MojoItem mojoMerchHero, @NotNull MojoItem mojoSlimBrandMessaging, @NotNull MojoItem mojoMerchTiles, @NotNull MojoItem mojoSnowflake, @NotNull List<MojoItem> mojoRecentSearches, @NotNull MojoItem mojoRTB, @NotNull MojoItem mojoPromotions, @NotNull MojoItem mojoDealsBanner, @NotNull MojoItem mojoSavingFootnotes, @NotNull MojoItem aerofoilHero) {
        Intrinsics.checkNotNullParameter(mojoNextUpcomingAndTrips, "mojoNextUpcomingAndTrips");
        Intrinsics.checkNotNullParameter(mojoSavedTrips, "mojoSavedTrips");
        Intrinsics.checkNotNullParameter(mojoMerchHero, "mojoMerchHero");
        Intrinsics.checkNotNullParameter(mojoSlimBrandMessaging, "mojoSlimBrandMessaging");
        Intrinsics.checkNotNullParameter(mojoMerchTiles, "mojoMerchTiles");
        Intrinsics.checkNotNullParameter(mojoSnowflake, "mojoSnowflake");
        Intrinsics.checkNotNullParameter(mojoRecentSearches, "mojoRecentSearches");
        Intrinsics.checkNotNullParameter(mojoRTB, "mojoRTB");
        Intrinsics.checkNotNullParameter(mojoPromotions, "mojoPromotions");
        Intrinsics.checkNotNullParameter(mojoDealsBanner, "mojoDealsBanner");
        Intrinsics.checkNotNullParameter(mojoSavingFootnotes, "mojoSavingFootnotes");
        Intrinsics.checkNotNullParameter(aerofoilHero, "aerofoilHero");
        return new MojoCollection(mojoNextUpcomingAndTrips, mojoSavedTrips, mojoMerchHero, mojoSlimBrandMessaging, mojoMerchTiles, mojoSnowflake, mojoRecentSearches, mojoRTB, mojoPromotions, mojoDealsBanner, mojoSavingFootnotes, aerofoilHero);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MojoCollection)) {
            return false;
        }
        MojoCollection mojoCollection = (MojoCollection) other;
        return Intrinsics.m123810e(this.mojoNextUpcomingAndTrips, mojoCollection.mojoNextUpcomingAndTrips) && Intrinsics.m123810e(this.mojoSavedTrips, mojoCollection.mojoSavedTrips) && Intrinsics.m123810e(this.mojoMerchHero, mojoCollection.mojoMerchHero) && Intrinsics.m123810e(this.mojoSlimBrandMessaging, mojoCollection.mojoSlimBrandMessaging) && Intrinsics.m123810e(this.mojoMerchTiles, mojoCollection.mojoMerchTiles) && Intrinsics.m123810e(this.mojoSnowflake, mojoCollection.mojoSnowflake) && Intrinsics.m123810e(this.mojoRecentSearches, mojoCollection.mojoRecentSearches) && Intrinsics.m123810e(this.mojoRTB, mojoCollection.mojoRTB) && Intrinsics.m123810e(this.mojoPromotions, mojoCollection.mojoPromotions) && Intrinsics.m123810e(this.mojoDealsBanner, mojoCollection.mojoDealsBanner) && Intrinsics.m123810e(this.mojoSavingFootnotes, mojoCollection.mojoSavingFootnotes) && Intrinsics.m123810e(this.aerofoilHero, mojoCollection.aerofoilHero);
    }

    @NotNull
    public final MojoItem getAerofoilHero() {
        return this.aerofoilHero;
    }

    @NotNull
    public final MojoItem getMojoDealsBanner() {
        return this.mojoDealsBanner;
    }

    @NotNull
    public final MojoItem getMojoMerchHero() {
        return this.mojoMerchHero;
    }

    @NotNull
    public final MojoItem getMojoMerchTiles() {
        return this.mojoMerchTiles;
    }

    @NotNull
    public final MojoItem getMojoNextUpcomingAndTrips() {
        return this.mojoNextUpcomingAndTrips;
    }

    @NotNull
    public final MojoItem getMojoPromotions() {
        return this.mojoPromotions;
    }

    @NotNull
    public final MojoItem getMojoRTB() {
        return this.mojoRTB;
    }

    @NotNull
    public final List<MojoItem> getMojoRecentSearches() {
        return this.mojoRecentSearches;
    }

    @NotNull
    public final MojoItem getMojoSavedTrips() {
        return this.mojoSavedTrips;
    }

    @NotNull
    public final MojoItem getMojoSavingFootnotes() {
        return this.mojoSavingFootnotes;
    }

    @NotNull
    public final MojoItem getMojoSlimBrandMessaging() {
        return this.mojoSlimBrandMessaging;
    }

    @NotNull
    public final MojoItem getMojoSnowflake() {
        return this.mojoSnowflake;
    }

    public int hashCode() {
        return (((((((((((((((((((((this.mojoNextUpcomingAndTrips.hashCode() * 31) + this.mojoSavedTrips.hashCode()) * 31) + this.mojoMerchHero.hashCode()) * 31) + this.mojoSlimBrandMessaging.hashCode()) * 31) + this.mojoMerchTiles.hashCode()) * 31) + this.mojoSnowflake.hashCode()) * 31) + this.mojoRecentSearches.hashCode()) * 31) + this.mojoRTB.hashCode()) * 31) + this.mojoPromotions.hashCode()) * 31) + this.mojoDealsBanner.hashCode()) * 31) + this.mojoSavingFootnotes.hashCode()) * 31) + this.aerofoilHero.hashCode();
    }

    @NotNull
    public String toString() {
        return "MojoCollection(mojoNextUpcomingAndTrips=" + this.mojoNextUpcomingAndTrips + ", mojoSavedTrips=" + this.mojoSavedTrips + ", mojoMerchHero=" + this.mojoMerchHero + ", mojoSlimBrandMessaging=" + this.mojoSlimBrandMessaging + ", mojoMerchTiles=" + this.mojoMerchTiles + ", mojoSnowflake=" + this.mojoSnowflake + ", mojoRecentSearches=" + this.mojoRecentSearches + ", mojoRTB=" + this.mojoRTB + ", mojoPromotions=" + this.mojoPromotions + ", mojoDealsBanner=" + this.mojoDealsBanner + ", mojoSavingFootnotes=" + this.mojoSavingFootnotes + ", aerofoilHero=" + this.aerofoilHero + ")";
    }
}
