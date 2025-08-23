package o33;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.TripItemInput;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGItemPricePrimer.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0016\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"Lo33/h;", "", "Lmd0/ir3;", "item", "Lo33/g;", "tripsItemPriceCache", "<init>", "(Lmd0/ir3;Lo33/g;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lmd0/ir3;", "getItem", "()Lmd0/ir3;", "b", "Lo33/g;", "egcomponents_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: o33.h, reason: from toString */
/* loaded from: classes3.dex */
public final /* data */ class EGItemPricePrimer {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final TripItemInput item;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final InterfaceC56960g<TripItemInput> tripsItemPriceCache;

    public EGItemPricePrimer(@NotNull TripItemInput item, @NotNull InterfaceC56960g<TripItemInput> tripsItemPriceCache) {
        Intrinsics.checkNotNullParameter(item, "item");
        Intrinsics.checkNotNullParameter(tripsItemPriceCache, "tripsItemPriceCache");
        this.item = item;
        this.tripsItemPriceCache = tripsItemPriceCache;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EGItemPricePrimer)) {
            return false;
        }
        EGItemPricePrimer eGItemPricePrimer = (EGItemPricePrimer) other;
        return Intrinsics.m123810e(this.item, eGItemPricePrimer.item) && Intrinsics.m123810e(this.tripsItemPriceCache, eGItemPricePrimer.tripsItemPriceCache);
    }

    public int hashCode() {
        return (this.item.hashCode() * 31) + this.tripsItemPriceCache.hashCode();
    }

    @NotNull
    public String toString() {
        return "EGItemPricePrimer(item=" + this.item + ", tripsItemPriceCache=" + this.tripsItemPriceCache + ")";
    }
}
