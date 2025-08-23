package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import np3.InterfaceC55851c;
import org.jetbrains.annotations.NotNull;

/* compiled from: ItinCar.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001Bk\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003¢\u0006\u0004\b\r\u0010\u000eJ\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010#\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u0081\u0001\u0010$\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003HÆ\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010(\u001a\u00020)HÖ\u0001J\t\u0010*\u001a\u00020+HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010R\u0018\u0010\u0006\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0010R\u0018\u0010\u0007\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0010R\u0018\u0010\b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0010R\u0018\u0010\t\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0018\u0010\n\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0010R\u0018\u0010\u000b\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0010R\u0018\u0010\f\u001a\u0004\u0018\u00010\u00038\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0010¨\u0006,"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/CarPriceBreakdownMap;", "", "posBasePrice", "Lcom/expedia/bookings/itin/tripstore/data/CarPriceBreakdownItem;", "posTaxesAndFees", "insuranceIncludedItem", "collisionDamageWaiver", "winterFeesIncludedItem", "equipment0", "equipment1", "equipment2", "equipment3", "equipment4", "<init>", "(Lcom/expedia/bookings/itin/tripstore/data/CarPriceBreakdownItem;Lcom/expedia/bookings/itin/tripstore/data/CarPriceBreakdownItem;Lcom/expedia/bookings/itin/tripstore/data/CarPriceBreakdownItem;Lcom/expedia/bookings/itin/tripstore/data/CarPriceBreakdownItem;Lcom/expedia/bookings/itin/tripstore/data/CarPriceBreakdownItem;Lcom/expedia/bookings/itin/tripstore/data/CarPriceBreakdownItem;Lcom/expedia/bookings/itin/tripstore/data/CarPriceBreakdownItem;Lcom/expedia/bookings/itin/tripstore/data/CarPriceBreakdownItem;Lcom/expedia/bookings/itin/tripstore/data/CarPriceBreakdownItem;Lcom/expedia/bookings/itin/tripstore/data/CarPriceBreakdownItem;)V", "getPosBasePrice", "()Lcom/expedia/bookings/itin/tripstore/data/CarPriceBreakdownItem;", "getPosTaxesAndFees", "getInsuranceIncludedItem", "getCollisionDamageWaiver", "getWinterFeesIncludedItem", "getEquipment0", "getEquipment1", "getEquipment2", "getEquipment3", "getEquipment4", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "component10", "copy", "equals", "", "other", "hashCode", "", "toString", "", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final /* data */ class CarPriceBreakdownMap {

    @InterfaceC55851c("collision-damage-waiver")
    private final CarPriceBreakdownItem collisionDamageWaiver;

    @InterfaceC55851c("Equipment")
    private final CarPriceBreakdownItem equipment0;

    @InterfaceC55851c("Equipment-1")
    private final CarPriceBreakdownItem equipment1;

    @InterfaceC55851c("Equipment-2")
    private final CarPriceBreakdownItem equipment2;

    @InterfaceC55851c("Equipment-3")
    private final CarPriceBreakdownItem equipment3;

    @InterfaceC55851c("Equipment-4")
    private final CarPriceBreakdownItem equipment4;

    @InterfaceC55851c("insurance-included-item")
    private final CarPriceBreakdownItem insuranceIncludedItem;
    private final CarPriceBreakdownItem posBasePrice;
    private final CarPriceBreakdownItem posTaxesAndFees;

    @InterfaceC55851c("winter-fees-included-item")
    private final CarPriceBreakdownItem winterFeesIncludedItem;

    public CarPriceBreakdownMap(CarPriceBreakdownItem carPriceBreakdownItem, CarPriceBreakdownItem carPriceBreakdownItem2, CarPriceBreakdownItem carPriceBreakdownItem3, CarPriceBreakdownItem carPriceBreakdownItem4, CarPriceBreakdownItem carPriceBreakdownItem5, CarPriceBreakdownItem carPriceBreakdownItem6, CarPriceBreakdownItem carPriceBreakdownItem7, CarPriceBreakdownItem carPriceBreakdownItem8, CarPriceBreakdownItem carPriceBreakdownItem9, CarPriceBreakdownItem carPriceBreakdownItem10) {
        this.posBasePrice = carPriceBreakdownItem;
        this.posTaxesAndFees = carPriceBreakdownItem2;
        this.insuranceIncludedItem = carPriceBreakdownItem3;
        this.collisionDamageWaiver = carPriceBreakdownItem4;
        this.winterFeesIncludedItem = carPriceBreakdownItem5;
        this.equipment0 = carPriceBreakdownItem6;
        this.equipment1 = carPriceBreakdownItem7;
        this.equipment2 = carPriceBreakdownItem8;
        this.equipment3 = carPriceBreakdownItem9;
        this.equipment4 = carPriceBreakdownItem10;
    }

    public static /* synthetic */ CarPriceBreakdownMap copy$default(CarPriceBreakdownMap carPriceBreakdownMap, CarPriceBreakdownItem carPriceBreakdownItem, CarPriceBreakdownItem carPriceBreakdownItem2, CarPriceBreakdownItem carPriceBreakdownItem3, CarPriceBreakdownItem carPriceBreakdownItem4, CarPriceBreakdownItem carPriceBreakdownItem5, CarPriceBreakdownItem carPriceBreakdownItem6, CarPriceBreakdownItem carPriceBreakdownItem7, CarPriceBreakdownItem carPriceBreakdownItem8, CarPriceBreakdownItem carPriceBreakdownItem9, CarPriceBreakdownItem carPriceBreakdownItem10, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            carPriceBreakdownItem = carPriceBreakdownMap.posBasePrice;
        }
        if ((i14 & 2) != 0) {
            carPriceBreakdownItem2 = carPriceBreakdownMap.posTaxesAndFees;
        }
        if ((i14 & 4) != 0) {
            carPriceBreakdownItem3 = carPriceBreakdownMap.insuranceIncludedItem;
        }
        if ((i14 & 8) != 0) {
            carPriceBreakdownItem4 = carPriceBreakdownMap.collisionDamageWaiver;
        }
        if ((i14 & 16) != 0) {
            carPriceBreakdownItem5 = carPriceBreakdownMap.winterFeesIncludedItem;
        }
        if ((i14 & 32) != 0) {
            carPriceBreakdownItem6 = carPriceBreakdownMap.equipment0;
        }
        if ((i14 & 64) != 0) {
            carPriceBreakdownItem7 = carPriceBreakdownMap.equipment1;
        }
        if ((i14 & 128) != 0) {
            carPriceBreakdownItem8 = carPriceBreakdownMap.equipment2;
        }
        if ((i14 & 256) != 0) {
            carPriceBreakdownItem9 = carPriceBreakdownMap.equipment3;
        }
        if ((i14 & 512) != 0) {
            carPriceBreakdownItem10 = carPriceBreakdownMap.equipment4;
        }
        CarPriceBreakdownItem carPriceBreakdownItem11 = carPriceBreakdownItem9;
        CarPriceBreakdownItem carPriceBreakdownItem12 = carPriceBreakdownItem10;
        CarPriceBreakdownItem carPriceBreakdownItem13 = carPriceBreakdownItem7;
        CarPriceBreakdownItem carPriceBreakdownItem14 = carPriceBreakdownItem8;
        CarPriceBreakdownItem carPriceBreakdownItem15 = carPriceBreakdownItem5;
        CarPriceBreakdownItem carPriceBreakdownItem16 = carPriceBreakdownItem6;
        return carPriceBreakdownMap.copy(carPriceBreakdownItem, carPriceBreakdownItem2, carPriceBreakdownItem3, carPriceBreakdownItem4, carPriceBreakdownItem15, carPriceBreakdownItem16, carPriceBreakdownItem13, carPriceBreakdownItem14, carPriceBreakdownItem11, carPriceBreakdownItem12);
    }

    /* renamed from: component1, reason: from getter */
    public final CarPriceBreakdownItem getPosBasePrice() {
        return this.posBasePrice;
    }

    /* renamed from: component10, reason: from getter */
    public final CarPriceBreakdownItem getEquipment4() {
        return this.equipment4;
    }

    /* renamed from: component2, reason: from getter */
    public final CarPriceBreakdownItem getPosTaxesAndFees() {
        return this.posTaxesAndFees;
    }

    /* renamed from: component3, reason: from getter */
    public final CarPriceBreakdownItem getInsuranceIncludedItem() {
        return this.insuranceIncludedItem;
    }

    /* renamed from: component4, reason: from getter */
    public final CarPriceBreakdownItem getCollisionDamageWaiver() {
        return this.collisionDamageWaiver;
    }

    /* renamed from: component5, reason: from getter */
    public final CarPriceBreakdownItem getWinterFeesIncludedItem() {
        return this.winterFeesIncludedItem;
    }

    /* renamed from: component6, reason: from getter */
    public final CarPriceBreakdownItem getEquipment0() {
        return this.equipment0;
    }

    /* renamed from: component7, reason: from getter */
    public final CarPriceBreakdownItem getEquipment1() {
        return this.equipment1;
    }

    /* renamed from: component8, reason: from getter */
    public final CarPriceBreakdownItem getEquipment2() {
        return this.equipment2;
    }

    /* renamed from: component9, reason: from getter */
    public final CarPriceBreakdownItem getEquipment3() {
        return this.equipment3;
    }

    @NotNull
    public final CarPriceBreakdownMap copy(CarPriceBreakdownItem posBasePrice, CarPriceBreakdownItem posTaxesAndFees, CarPriceBreakdownItem insuranceIncludedItem, CarPriceBreakdownItem collisionDamageWaiver, CarPriceBreakdownItem winterFeesIncludedItem, CarPriceBreakdownItem equipment0, CarPriceBreakdownItem equipment1, CarPriceBreakdownItem equipment2, CarPriceBreakdownItem equipment3, CarPriceBreakdownItem equipment4) {
        return new CarPriceBreakdownMap(posBasePrice, posTaxesAndFees, insuranceIncludedItem, collisionDamageWaiver, winterFeesIncludedItem, equipment0, equipment1, equipment2, equipment3, equipment4);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CarPriceBreakdownMap)) {
            return false;
        }
        CarPriceBreakdownMap carPriceBreakdownMap = (CarPriceBreakdownMap) other;
        return Intrinsics.m123810e(this.posBasePrice, carPriceBreakdownMap.posBasePrice) && Intrinsics.m123810e(this.posTaxesAndFees, carPriceBreakdownMap.posTaxesAndFees) && Intrinsics.m123810e(this.insuranceIncludedItem, carPriceBreakdownMap.insuranceIncludedItem) && Intrinsics.m123810e(this.collisionDamageWaiver, carPriceBreakdownMap.collisionDamageWaiver) && Intrinsics.m123810e(this.winterFeesIncludedItem, carPriceBreakdownMap.winterFeesIncludedItem) && Intrinsics.m123810e(this.equipment0, carPriceBreakdownMap.equipment0) && Intrinsics.m123810e(this.equipment1, carPriceBreakdownMap.equipment1) && Intrinsics.m123810e(this.equipment2, carPriceBreakdownMap.equipment2) && Intrinsics.m123810e(this.equipment3, carPriceBreakdownMap.equipment3) && Intrinsics.m123810e(this.equipment4, carPriceBreakdownMap.equipment4);
    }

    public final CarPriceBreakdownItem getCollisionDamageWaiver() {
        return this.collisionDamageWaiver;
    }

    public final CarPriceBreakdownItem getEquipment0() {
        return this.equipment0;
    }

    public final CarPriceBreakdownItem getEquipment1() {
        return this.equipment1;
    }

    public final CarPriceBreakdownItem getEquipment2() {
        return this.equipment2;
    }

    public final CarPriceBreakdownItem getEquipment3() {
        return this.equipment3;
    }

    public final CarPriceBreakdownItem getEquipment4() {
        return this.equipment4;
    }

    public final CarPriceBreakdownItem getInsuranceIncludedItem() {
        return this.insuranceIncludedItem;
    }

    public final CarPriceBreakdownItem getPosBasePrice() {
        return this.posBasePrice;
    }

    public final CarPriceBreakdownItem getPosTaxesAndFees() {
        return this.posTaxesAndFees;
    }

    public final CarPriceBreakdownItem getWinterFeesIncludedItem() {
        return this.winterFeesIncludedItem;
    }

    public int hashCode() {
        CarPriceBreakdownItem carPriceBreakdownItem = this.posBasePrice;
        int iHashCode = (carPriceBreakdownItem == null ? 0 : carPriceBreakdownItem.hashCode()) * 31;
        CarPriceBreakdownItem carPriceBreakdownItem2 = this.posTaxesAndFees;
        int iHashCode2 = (iHashCode + (carPriceBreakdownItem2 == null ? 0 : carPriceBreakdownItem2.hashCode())) * 31;
        CarPriceBreakdownItem carPriceBreakdownItem3 = this.insuranceIncludedItem;
        int iHashCode3 = (iHashCode2 + (carPriceBreakdownItem3 == null ? 0 : carPriceBreakdownItem3.hashCode())) * 31;
        CarPriceBreakdownItem carPriceBreakdownItem4 = this.collisionDamageWaiver;
        int iHashCode4 = (iHashCode3 + (carPriceBreakdownItem4 == null ? 0 : carPriceBreakdownItem4.hashCode())) * 31;
        CarPriceBreakdownItem carPriceBreakdownItem5 = this.winterFeesIncludedItem;
        int iHashCode5 = (iHashCode4 + (carPriceBreakdownItem5 == null ? 0 : carPriceBreakdownItem5.hashCode())) * 31;
        CarPriceBreakdownItem carPriceBreakdownItem6 = this.equipment0;
        int iHashCode6 = (iHashCode5 + (carPriceBreakdownItem6 == null ? 0 : carPriceBreakdownItem6.hashCode())) * 31;
        CarPriceBreakdownItem carPriceBreakdownItem7 = this.equipment1;
        int iHashCode7 = (iHashCode6 + (carPriceBreakdownItem7 == null ? 0 : carPriceBreakdownItem7.hashCode())) * 31;
        CarPriceBreakdownItem carPriceBreakdownItem8 = this.equipment2;
        int iHashCode8 = (iHashCode7 + (carPriceBreakdownItem8 == null ? 0 : carPriceBreakdownItem8.hashCode())) * 31;
        CarPriceBreakdownItem carPriceBreakdownItem9 = this.equipment3;
        int iHashCode9 = (iHashCode8 + (carPriceBreakdownItem9 == null ? 0 : carPriceBreakdownItem9.hashCode())) * 31;
        CarPriceBreakdownItem carPriceBreakdownItem10 = this.equipment4;
        return iHashCode9 + (carPriceBreakdownItem10 != null ? carPriceBreakdownItem10.hashCode() : 0);
    }

    @NotNull
    public String toString() {
        return "CarPriceBreakdownMap(posBasePrice=" + this.posBasePrice + ", posTaxesAndFees=" + this.posTaxesAndFees + ", insuranceIncludedItem=" + this.insuranceIncludedItem + ", collisionDamageWaiver=" + this.collisionDamageWaiver + ", winterFeesIncludedItem=" + this.winterFeesIncludedItem + ", equipment0=" + this.equipment0 + ", equipment1=" + this.equipment1 + ", equipment2=" + this.equipment2 + ", equipment3=" + this.equipment3 + ", equipment4=" + this.equipment4 + ")";
    }
}
