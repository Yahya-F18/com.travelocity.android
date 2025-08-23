package com.expedia.cars.data.details;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import tl.RentalProtectionCard;

/* compiled from: CarDetails.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0017\n\u0002\u0010\b\n\u0002\b\u0016\b\u0087\b\u0018\u00002\u00020\u0001B[\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001\u0012\b\u0010\r\u001a\u0004\u0018\u00010\f\u0012\u0006\u0010\u000e\u001a\u00020\u0002\u0012\u0006\u0010\u0010\u001a\u00020\u000f\u0012\u0006\u0010\u0011\u001a\u00020\f¢\u0006\u0004\b\u0012\u0010\u0013J\u0010\u0010\u0014\u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b\u0014\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0004HÆ\u0003¢\u0006\u0004\b\u0016\u0010\u0017J\u0016\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006HÆ\u0003¢\u0006\u0004\b\u0018\u0010\u0019J\u0012\u0010\u001a\u001a\u0004\u0018\u00010\tHÆ\u0003¢\u0006\u0004\b\u001a\u0010\u001bJ\u0012\u0010\u001c\u001a\u0004\u0018\u00010\u0001HÆ\u0003¢\u0006\u0004\b\u001c\u0010\u001dJ\u0012\u0010\u001e\u001a\u0004\u0018\u00010\fHÆ\u0003¢\u0006\u0004\b\u001e\u0010\u001fJ\u0010\u0010 \u001a\u00020\u0002HÆ\u0003¢\u0006\u0004\b \u0010\u0015J\u0010\u0010!\u001a\u00020\u000fHÆ\u0003¢\u0006\u0004\b!\u0010\"J\u0010\u0010#\u001a\u00020\fHÆ\u0003¢\u0006\u0004\b#\u0010\u001fJv\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\f2\b\b\u0002\u0010\u000e\u001a\u00020\u00022\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0002\u0010\u0011\u001a\u00020\fHÆ\u0001¢\u0006\u0004\b$\u0010%J\u0010\u0010&\u001a\u00020\fHÖ\u0001¢\u0006\u0004\b&\u0010\u001fJ\u0010\u0010(\u001a\u00020'HÖ\u0001¢\u0006\u0004\b(\u0010)J\u001a\u0010+\u001a\u00020\u000f2\b\u0010*\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b+\u0010,R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010-\u001a\u0004\b.\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0005\u0010/\u001a\u0004\b0\u0010\u0017R\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00068\u0006¢\u0006\f\n\u0004\b\b\u00101\u001a\u0004\b2\u0010\u0019R\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\n\u00103\u001a\u0004\b4\u0010\u001bR\u0019\u0010\u000b\u001a\u0004\u0018\u00010\u00018\u0006¢\u0006\f\n\u0004\b\u000b\u00105\u001a\u0004\b6\u0010\u001dR\u0019\u0010\r\u001a\u0004\u0018\u00010\f8\u0006¢\u0006\f\n\u0004\b\r\u00107\u001a\u0004\b8\u0010\u001fR\u0017\u0010\u000e\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u000e\u0010-\u001a\u0004\b9\u0010\u0015R\u0017\u0010\u0010\u001a\u00020\u000f8\u0006¢\u0006\f\n\u0004\b\u0010\u0010:\u001a\u0004\b;\u0010\"R\u0017\u0010\u0011\u001a\u00020\f8\u0006¢\u0006\f\n\u0004\b\u0011\u00107\u001a\u0004\b<\u0010\u001f¨\u0006="}, m122960d2 = {"Lcom/expedia/cars/data/details/RentalProtectionCard;", "", "Lcom/expedia/cars/data/details/CarActionableItem;", "action", "Ltl/u9$d;", "dialog", "", "Ltl/u9$g;", "infos", "Lcom/expedia/cars/data/details/OfferBadge;", "offerBadges", "pricePeriod", "", "priceSummary", "seeDetailsAction", "", "selected", "title", "<init>", "(Lcom/expedia/cars/data/details/CarActionableItem;Ltl/u9$d;Ljava/util/List;Lcom/expedia/cars/data/details/OfferBadge;Ljava/lang/Object;Ljava/lang/String;Lcom/expedia/cars/data/details/CarActionableItem;ZLjava/lang/String;)V", "component1", "()Lcom/expedia/cars/data/details/CarActionableItem;", "component2", "()Ltl/u9$d;", "component3", "()Ljava/util/List;", "component4", "()Lcom/expedia/cars/data/details/OfferBadge;", "component5", "()Ljava/lang/Object;", "component6", "()Ljava/lang/String;", "component7", "component8", "()Z", "component9", "copy", "(Lcom/expedia/cars/data/details/CarActionableItem;Ltl/u9$d;Ljava/util/List;Lcom/expedia/cars/data/details/OfferBadge;Ljava/lang/Object;Ljava/lang/String;Lcom/expedia/cars/data/details/CarActionableItem;ZLjava/lang/String;)Lcom/expedia/cars/data/details/RentalProtectionCard;", "toString", "", "hashCode", "()I", "other", "equals", "(Ljava/lang/Object;)Z", "Lcom/expedia/cars/data/details/CarActionableItem;", "getAction", "Ltl/u9$d;", "getDialog", "Ljava/util/List;", "getInfos", "Lcom/expedia/cars/data/details/OfferBadge;", "getOfferBadges", "Ljava/lang/Object;", "getPricePeriod", "Ljava/lang/String;", "getPriceSummary", "getSeeDetailsAction", "Z", "getSelected", "getTitle", "cars_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final /* data */ class RentalProtectionCard {
    public static final int $stable = 8;

    @NotNull
    private final CarActionableItem action;

    @NotNull
    private final RentalProtectionCard.Dialog dialog;

    @NotNull
    private final List<RentalProtectionCard.Info> infos;
    private final OfferBadge offerBadges;
    private final Object pricePeriod;
    private final String priceSummary;

    @NotNull
    private final CarActionableItem seeDetailsAction;
    private final boolean selected;

    @NotNull
    private final String title;

    public RentalProtectionCard(@NotNull CarActionableItem action, @NotNull RentalProtectionCard.Dialog dialog, @NotNull List<RentalProtectionCard.Info> infos, OfferBadge offerBadge, Object obj, String str, @NotNull CarActionableItem seeDetailsAction, boolean z14, @NotNull String title) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(infos, "infos");
        Intrinsics.checkNotNullParameter(seeDetailsAction, "seeDetailsAction");
        Intrinsics.checkNotNullParameter(title, "title");
        this.action = action;
        this.dialog = dialog;
        this.infos = infos;
        this.offerBadges = offerBadge;
        this.pricePeriod = obj;
        this.priceSummary = str;
        this.seeDetailsAction = seeDetailsAction;
        this.selected = z14;
        this.title = title;
    }

    public static /* synthetic */ RentalProtectionCard copy$default(RentalProtectionCard rentalProtectionCard, CarActionableItem carActionableItem, RentalProtectionCard.Dialog dialog, List list, OfferBadge offerBadge, Object obj, String str, CarActionableItem carActionableItem2, boolean z14, String str2, int i14, Object obj2) {
        if ((i14 & 1) != 0) {
            carActionableItem = rentalProtectionCard.action;
        }
        if ((i14 & 2) != 0) {
            dialog = rentalProtectionCard.dialog;
        }
        if ((i14 & 4) != 0) {
            list = rentalProtectionCard.infos;
        }
        if ((i14 & 8) != 0) {
            offerBadge = rentalProtectionCard.offerBadges;
        }
        if ((i14 & 16) != 0) {
            obj = rentalProtectionCard.pricePeriod;
        }
        if ((i14 & 32) != 0) {
            str = rentalProtectionCard.priceSummary;
        }
        if ((i14 & 64) != 0) {
            carActionableItem2 = rentalProtectionCard.seeDetailsAction;
        }
        if ((i14 & 128) != 0) {
            z14 = rentalProtectionCard.selected;
        }
        if ((i14 & 256) != 0) {
            str2 = rentalProtectionCard.title;
        }
        boolean z15 = z14;
        String str3 = str2;
        String str4 = str;
        CarActionableItem carActionableItem3 = carActionableItem2;
        Object obj3 = obj;
        List list2 = list;
        return rentalProtectionCard.copy(carActionableItem, dialog, list2, offerBadge, obj3, str4, carActionableItem3, z15, str3);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final CarActionableItem getAction() {
        return this.action;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final RentalProtectionCard.Dialog getDialog() {
        return this.dialog;
    }

    @NotNull
    public final List<RentalProtectionCard.Info> component3() {
        return this.infos;
    }

    /* renamed from: component4, reason: from getter */
    public final OfferBadge getOfferBadges() {
        return this.offerBadges;
    }

    /* renamed from: component5, reason: from getter */
    public final Object getPricePeriod() {
        return this.pricePeriod;
    }

    /* renamed from: component6, reason: from getter */
    public final String getPriceSummary() {
        return this.priceSummary;
    }

    @NotNull
    /* renamed from: component7, reason: from getter */
    public final CarActionableItem getSeeDetailsAction() {
        return this.seeDetailsAction;
    }

    /* renamed from: component8, reason: from getter */
    public final boolean getSelected() {
        return this.selected;
    }

    @NotNull
    /* renamed from: component9, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    @NotNull
    public final RentalProtectionCard copy(@NotNull CarActionableItem action, @NotNull RentalProtectionCard.Dialog dialog, @NotNull List<RentalProtectionCard.Info> infos, OfferBadge offerBadges, Object pricePeriod, String priceSummary, @NotNull CarActionableItem seeDetailsAction, boolean selected, @NotNull String title) {
        Intrinsics.checkNotNullParameter(action, "action");
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(infos, "infos");
        Intrinsics.checkNotNullParameter(seeDetailsAction, "seeDetailsAction");
        Intrinsics.checkNotNullParameter(title, "title");
        return new RentalProtectionCard(action, dialog, infos, offerBadges, pricePeriod, priceSummary, seeDetailsAction, selected, title);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RentalProtectionCard)) {
            return false;
        }
        RentalProtectionCard rentalProtectionCard = (RentalProtectionCard) other;
        return Intrinsics.m123810e(this.action, rentalProtectionCard.action) && Intrinsics.m123810e(this.dialog, rentalProtectionCard.dialog) && Intrinsics.m123810e(this.infos, rentalProtectionCard.infos) && Intrinsics.m123810e(this.offerBadges, rentalProtectionCard.offerBadges) && Intrinsics.m123810e(this.pricePeriod, rentalProtectionCard.pricePeriod) && Intrinsics.m123810e(this.priceSummary, rentalProtectionCard.priceSummary) && Intrinsics.m123810e(this.seeDetailsAction, rentalProtectionCard.seeDetailsAction) && this.selected == rentalProtectionCard.selected && Intrinsics.m123810e(this.title, rentalProtectionCard.title);
    }

    @NotNull
    public final CarActionableItem getAction() {
        return this.action;
    }

    @NotNull
    public final RentalProtectionCard.Dialog getDialog() {
        return this.dialog;
    }

    @NotNull
    public final List<RentalProtectionCard.Info> getInfos() {
        return this.infos;
    }

    public final OfferBadge getOfferBadges() {
        return this.offerBadges;
    }

    public final Object getPricePeriod() {
        return this.pricePeriod;
    }

    public final String getPriceSummary() {
        return this.priceSummary;
    }

    @NotNull
    public final CarActionableItem getSeeDetailsAction() {
        return this.seeDetailsAction;
    }

    public final boolean getSelected() {
        return this.selected;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        int iHashCode = ((((this.action.hashCode() * 31) + this.dialog.hashCode()) * 31) + this.infos.hashCode()) * 31;
        OfferBadge offerBadge = this.offerBadges;
        int iHashCode2 = (iHashCode + (offerBadge == null ? 0 : offerBadge.hashCode())) * 31;
        Object obj = this.pricePeriod;
        int iHashCode3 = (iHashCode2 + (obj == null ? 0 : obj.hashCode())) * 31;
        String str = this.priceSummary;
        return ((((((iHashCode3 + (str != null ? str.hashCode() : 0)) * 31) + this.seeDetailsAction.hashCode()) * 31) + Boolean.hashCode(this.selected)) * 31) + this.title.hashCode();
    }

    @NotNull
    public String toString() {
        return "RentalProtectionCard(action=" + this.action + ", dialog=" + this.dialog + ", infos=" + this.infos + ", offerBadges=" + this.offerBadges + ", pricePeriod=" + this.pricePeriod + ", priceSummary=" + this.priceSummary + ", seeDetailsAction=" + this.seeDetailsAction + ", selected=" + this.selected + ", title=" + this.title + ")";
    }
}
