package a52;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import defpackage.MoreInfoSheet;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsGraphicPlacardModel.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"La52/l;", "", "La52/r;", "card", "Lb0;", "sheet", "<init>", "(La52/r;Lb0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "La52/r;", "()La52/r;", "b", "Lb0;", "()Lb0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: a52.l, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightsGraphicPlacardModel {

    /* renamed from: c */
    public static final int f1243c = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final GraphicPlacard card;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final MoreInfoSheet sheet;

    public FlightsGraphicPlacardModel(GraphicPlacard c0271r, MoreInfoSheet c5804b0) {
        this.card = c0271r;
        this.sheet = c5804b0;
    }

    /* renamed from: a, reason: from getter */
    public final GraphicPlacard getCard() {
        return this.card;
    }

    /* renamed from: b, reason: from getter */
    public final MoreInfoSheet getSheet() {
        return this.sheet;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FlightsGraphicPlacardModel)) {
            return false;
        }
        FlightsGraphicPlacardModel flightsGraphicPlacardModel = (FlightsGraphicPlacardModel) other;
        return Intrinsics.m123810e(this.card, flightsGraphicPlacardModel.card) && Intrinsics.m123810e(this.sheet, flightsGraphicPlacardModel.sheet);
    }

    public int hashCode() {
        GraphicPlacard c0271r = this.card;
        int iHashCode = (c0271r == null ? 0 : c0271r.hashCode()) * 31;
        MoreInfoSheet c5804b0 = this.sheet;
        return iHashCode + (c5804b0 != null ? c5804b0.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsGraphicPlacardModel(card=" + this.card + ", sheet=" + this.sheet + ")";
    }
}
