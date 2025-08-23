package com.expedia.bookings.itin.tripstore.data;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: ItinCar.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0019\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003j\u0002\b\u0004j\u0002\b\u0005j\u0002\b\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/itin/tripstore/data/CarType;", "", "<init>", "(Ljava/lang/String;I)V", "TwoDoorCar", "ThreeDoorCar", "FourDoorCar", "Van", "Wagon", "Limousine", "RecreationalVehicle", "Convertible", "SportsCar", "SUV", "PickupRegularCab", "OpenAirAllTerrain", "Special", "CommercialVanTruck", "PickupExtendedCab", "SpecialOfferCar", "Coupe", "Monospace", "Motorhome", "TwoWheelVehicle", "Roadster", "Crossover", "ExpediaBookings_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class CarType {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ CarType[] $VALUES;
    public static final CarType TwoDoorCar = new CarType("TwoDoorCar", 0);
    public static final CarType ThreeDoorCar = new CarType("ThreeDoorCar", 1);
    public static final CarType FourDoorCar = new CarType("FourDoorCar", 2);
    public static final CarType Van = new CarType("Van", 3);
    public static final CarType Wagon = new CarType("Wagon", 4);
    public static final CarType Limousine = new CarType("Limousine", 5);
    public static final CarType RecreationalVehicle = new CarType("RecreationalVehicle", 6);
    public static final CarType Convertible = new CarType("Convertible", 7);
    public static final CarType SportsCar = new CarType("SportsCar", 8);
    public static final CarType SUV = new CarType("SUV", 9);
    public static final CarType PickupRegularCab = new CarType("PickupRegularCab", 10);
    public static final CarType OpenAirAllTerrain = new CarType("OpenAirAllTerrain", 11);
    public static final CarType Special = new CarType("Special", 12);
    public static final CarType CommercialVanTruck = new CarType("CommercialVanTruck", 13);
    public static final CarType PickupExtendedCab = new CarType("PickupExtendedCab", 14);
    public static final CarType SpecialOfferCar = new CarType("SpecialOfferCar", 15);
    public static final CarType Coupe = new CarType("Coupe", 16);
    public static final CarType Monospace = new CarType("Monospace", 17);
    public static final CarType Motorhome = new CarType("Motorhome", 18);
    public static final CarType TwoWheelVehicle = new CarType("TwoWheelVehicle", 19);
    public static final CarType Roadster = new CarType("Roadster", 20);
    public static final CarType Crossover = new CarType("Crossover", 21);

    private static final /* synthetic */ CarType[] $values() {
        return new CarType[]{TwoDoorCar, ThreeDoorCar, FourDoorCar, Van, Wagon, Limousine, RecreationalVehicle, Convertible, SportsCar, SUV, PickupRegularCab, OpenAirAllTerrain, Special, CommercialVanTruck, PickupExtendedCab, SpecialOfferCar, Coupe, Monospace, Motorhome, TwoWheelVehicle, Roadster, Crossover};
    }

    static {
        CarType[] carTypeArr$values = $values();
        $VALUES = carTypeArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(carTypeArr$values);
    }

    private CarType(String str, int i14) {
    }

    @NotNull
    public static EnumEntries<CarType> getEntries() {
        return $ENTRIES;
    }

    public static CarType valueOf(String str) {
        return (CarType) Enum.valueOf(CarType.class, str);
    }

    public static CarType[] values() {
        return (CarType[]) $VALUES.clone();
    }
}
