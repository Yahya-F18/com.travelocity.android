package com.expedia.cars.data.dropoff;

import com.expedia.cars.data.details.ShareFeedbackAction;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tl.CarMap;

/* compiled from: DropOffSelection.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B9\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\u0016\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002HÆ\u0003¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0005HÆ\u0003¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0013\u001a\u00020\u0007HÆ\u0003¢\u0006\u0004\b\u0013\u0010\u0014J\u0012\u0010\u0015\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u0015\u0010\u0016J\u0012\u0010\u0017\u001a\u0004\u0018\u00010\u000bHÆ\u0003¢\u0006\u0004\b\u0017\u0010\u0018JL\u0010\u0019\u001a\u00020\u00002\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\b\u001a\u00020\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000bHÆ\u0001¢\u0006\u0004\b\u0019\u0010\u001aJ\u0010\u0010\u001b\u001a\u00020\u0005HÖ\u0001¢\u0006\u0004\b\u001b\u0010\u0012J\u0010\u0010\u001d\u001a\u00020\u001cHÖ\u0001¢\u0006\u0004\b\u001d\u0010\u001eJ\u001a\u0010!\u001a\u00020 2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b!\u0010\"R\u001d\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00028\u0006¢\u0006\f\n\u0004\b\u0004\u0010#\u001a\u0004\b$\u0010\u0010R\u0017\u0010\u0006\u001a\u00020\u00058\u0006¢\u0006\f\n\u0004\b\u0006\u0010%\u001a\u0004\b&\u0010\u0012R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\b\u0010'\u001a\u0004\b(\u0010\u0014R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u0010)\u001a\u0004\b*\u0010\u0016R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\f\u0010+\u001a\u0004\b,\u0010\u0018¨\u0006-"}, m122960d2 = {"Lcom/expedia/cars/data/dropoff/DropOffSelection;", "", "", "Lcom/expedia/cars/data/dropoff/CarDropOffOfferCard;", "carDropOffOfferCard", "", "carDropOffOfferCardTitle", "Lcom/expedia/cars/data/dropoff/CarDropOffTitle;", "carDropOffTitle", "Ltl/n1;", "map", "Lcom/expedia/cars/data/details/ShareFeedbackAction;", "shareFeedbackAction", "<init>", "(Ljava/util/List;Ljava/lang/String;Lcom/expedia/cars/data/dropoff/CarDropOffTitle;Ltl/n1;Lcom/expedia/cars/data/details/ShareFeedbackAction;)V", "component1", "()Ljava/util/List;", "component2", "()Ljava/lang/String;", "component3", "()Lcom/expedia/cars/data/dropoff/CarDropOffTitle;", "component4", "()Ltl/n1;", "component5", "()Lcom/expedia/cars/data/details/ShareFeedbackAction;", "copy", "(Ljava/util/List;Ljava/lang/String;Lcom/expedia/cars/data/dropoff/CarDropOffTitle;Ltl/n1;Lcom/expedia/cars/data/details/ShareFeedbackAction;)Lcom/expedia/cars/data/dropoff/DropOffSelection;", "toString", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/util/List;", "getCarDropOffOfferCard", "Ljava/lang/String;", "getCarDropOffOfferCardTitle", "Lcom/expedia/cars/data/dropoff/CarDropOffTitle;", "getCarDropOffTitle", "Ltl/n1;", "getMap", "Lcom/expedia/cars/data/details/ShareFeedbackAction;", "getShareFeedbackAction", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class DropOffSelection {
    public static final int $stable = 0;

    @NotNull
    private final List<CarDropOffOfferCard> carDropOffOfferCard;

    @NotNull
    private final String carDropOffOfferCardTitle;

    @NotNull
    private final CarDropOffTitle carDropOffTitle;
    private final CarMap map;
    private final ShareFeedbackAction shareFeedbackAction;

    public DropOffSelection(@NotNull List<CarDropOffOfferCard> carDropOffOfferCard, @NotNull String carDropOffOfferCardTitle, @NotNull CarDropOffTitle carDropOffTitle, CarMap carMap, ShareFeedbackAction shareFeedbackAction) {
        Intrinsics.checkNotNullParameter(carDropOffOfferCard, "carDropOffOfferCard");
        Intrinsics.checkNotNullParameter(carDropOffOfferCardTitle, "carDropOffOfferCardTitle");
        Intrinsics.checkNotNullParameter(carDropOffTitle, "carDropOffTitle");
        this.carDropOffOfferCard = carDropOffOfferCard;
        this.carDropOffOfferCardTitle = carDropOffOfferCardTitle;
        this.carDropOffTitle = carDropOffTitle;
        this.map = carMap;
        this.shareFeedbackAction = shareFeedbackAction;
    }

    public static /* synthetic */ DropOffSelection copy$default(DropOffSelection dropOffSelection, List list, String str, CarDropOffTitle carDropOffTitle, CarMap carMap, ShareFeedbackAction shareFeedbackAction, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            list = dropOffSelection.carDropOffOfferCard;
        }
        if ((i14 & 2) != 0) {
            str = dropOffSelection.carDropOffOfferCardTitle;
        }
        if ((i14 & 4) != 0) {
            carDropOffTitle = dropOffSelection.carDropOffTitle;
        }
        if ((i14 & 8) != 0) {
            carMap = dropOffSelection.map;
        }
        if ((i14 & 16) != 0) {
            shareFeedbackAction = dropOffSelection.shareFeedbackAction;
        }
        ShareFeedbackAction shareFeedbackAction2 = shareFeedbackAction;
        CarDropOffTitle carDropOffTitle2 = carDropOffTitle;
        return dropOffSelection.copy(list, str, carDropOffTitle2, carMap, shareFeedbackAction2);
    }

    @NotNull
    public final List<CarDropOffOfferCard> component1() {
        return this.carDropOffOfferCard;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getCarDropOffOfferCardTitle() {
        return this.carDropOffOfferCardTitle;
    }

    @NotNull
    /* renamed from: component3, reason: from getter */
    public final CarDropOffTitle getCarDropOffTitle() {
        return this.carDropOffTitle;
    }

    /* renamed from: component4, reason: from getter */
    public final CarMap getMap() {
        return this.map;
    }

    /* renamed from: component5, reason: from getter */
    public final ShareFeedbackAction getShareFeedbackAction() {
        return this.shareFeedbackAction;
    }

    @NotNull
    public final DropOffSelection copy(@NotNull List<CarDropOffOfferCard> carDropOffOfferCard, @NotNull String carDropOffOfferCardTitle, @NotNull CarDropOffTitle carDropOffTitle, CarMap map, ShareFeedbackAction shareFeedbackAction) {
        Intrinsics.checkNotNullParameter(carDropOffOfferCard, "carDropOffOfferCard");
        Intrinsics.checkNotNullParameter(carDropOffOfferCardTitle, "carDropOffOfferCardTitle");
        Intrinsics.checkNotNullParameter(carDropOffTitle, "carDropOffTitle");
        return new DropOffSelection(carDropOffOfferCard, carDropOffOfferCardTitle, carDropOffTitle, map, shareFeedbackAction);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DropOffSelection)) {
            return false;
        }
        DropOffSelection dropOffSelection = (DropOffSelection) other;
        return Intrinsics.m123810e(this.carDropOffOfferCard, dropOffSelection.carDropOffOfferCard) && Intrinsics.m123810e(this.carDropOffOfferCardTitle, dropOffSelection.carDropOffOfferCardTitle) && Intrinsics.m123810e(this.carDropOffTitle, dropOffSelection.carDropOffTitle) && Intrinsics.m123810e(this.map, dropOffSelection.map) && Intrinsics.m123810e(this.shareFeedbackAction, dropOffSelection.shareFeedbackAction);
    }

    @NotNull
    public final List<CarDropOffOfferCard> getCarDropOffOfferCard() {
        return this.carDropOffOfferCard;
    }

    @NotNull
    public final String getCarDropOffOfferCardTitle() {
        return this.carDropOffOfferCardTitle;
    }

    @NotNull
    public final CarDropOffTitle getCarDropOffTitle() {
        return this.carDropOffTitle;
    }

    public final CarMap getMap() {
        return this.map;
    }

    public final ShareFeedbackAction getShareFeedbackAction() {
        return this.shareFeedbackAction;
    }

    public int hashCode() {
        int iHashCode = ((((this.carDropOffOfferCard.hashCode() * 31) + this.carDropOffOfferCardTitle.hashCode()) * 31) + this.carDropOffTitle.hashCode()) * 31;
        CarMap carMap = this.map;
        int iHashCode2 = (iHashCode + (carMap == null ? 0 : carMap.hashCode())) * 31;
        ShareFeedbackAction shareFeedbackAction = this.shareFeedbackAction;
        return iHashCode2 + (shareFeedbackAction != null ? shareFeedbackAction.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "DropOffSelection(carDropOffOfferCard=" + this.carDropOffOfferCard + ", carDropOffOfferCardTitle=" + this.carDropOffOfferCardTitle + ", carDropOffTitle=" + this.carDropOffTitle + ", map=" + this.map + ", shareFeedbackAction=" + this.shareFeedbackAction + ")";
    }
}
