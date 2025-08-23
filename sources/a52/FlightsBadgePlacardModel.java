package a52;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import defpackage.MoreInfoSheet;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlightsBadgePlacard.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\t\b\u0087\b\u0018\u00002\u00020\u0001B\u001b\u0012\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\t\u001a\u00020\bHÖ\u0001¢\u0006\u0004\b\t\u0010\nJ\u0010\u0010\f\u001a\u00020\u000bHÖ\u0001¢\u0006\u0004\b\f\u0010\rJ\u001a\u0010\u0010\u001a\u00020\u000f2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u0010\u0010\u0011R\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0012\u0010\u0014R\u0019\u0010\u0005\u001a\u0004\u0018\u00010\u00048\u0006¢\u0006\f\n\u0004\b\u0015\u0010\u0016\u001a\u0004\b\u0015\u0010\u0017¨\u0006\u0018"}, m122960d2 = {"La52/k;", "", "La52/a;", "card", "Lb0;", "sheet", "<init>", "(La52/a;Lb0;)V", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "La52/a;", "()La52/a;", "b", "Lb0;", "()Lb0;", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: a52.k, reason: from toString */
/* loaded from: classes19.dex */
public final /* data */ class FlightsBadgePlacardModel {

    /* renamed from: c */
    public static final int f1240c = 8;

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final BadgePlacard card;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    public final MoreInfoSheet sheet;

    public FlightsBadgePlacardModel(BadgePlacard c0254a, MoreInfoSheet c5804b0) {
        this.card = c0254a;
        this.sheet = c5804b0;
    }

    /* renamed from: a, reason: from getter */
    public final BadgePlacard getCard() {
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
        if (!(other instanceof FlightsBadgePlacardModel)) {
            return false;
        }
        FlightsBadgePlacardModel flightsBadgePlacardModel = (FlightsBadgePlacardModel) other;
        return Intrinsics.m123810e(this.card, flightsBadgePlacardModel.card) && Intrinsics.m123810e(this.sheet, flightsBadgePlacardModel.sheet);
    }

    public int hashCode() {
        BadgePlacard c0254a = this.card;
        int iHashCode = (c0254a == null ? 0 : c0254a.hashCode()) * 31;
        MoreInfoSheet c5804b0 = this.sheet;
        return iHashCode + (c5804b0 != null ? c5804b0.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "FlightsBadgePlacardModel(card=" + this.card + ", sheet=" + this.sheet + ")";
    }
}
