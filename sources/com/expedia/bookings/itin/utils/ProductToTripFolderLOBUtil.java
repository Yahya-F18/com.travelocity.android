package com.expedia.bookings.itin.utils;

import com.expedia.bookings.itin.tripstore.data.TripFolderLOB;
import com.expedia.bookings.itin.tripstore.data.TripProducts;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductToTripFolderLOBUtil.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0010\u0010\u0004\u001a\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007¨\u0006\b"}, m122960d2 = {"Lcom/expedia/bookings/itin/utils/ProductToTripFolderLOBUtil;", "", "<init>", "()V", "getTripFolderLOB", "Lcom/expedia/bookings/itin/tripstore/data/TripFolderLOB;", "product", "Lcom/expedia/bookings/itin/tripstore/data/TripProducts;", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class ProductToTripFolderLOBUtil {
    public static final int $stable = 0;

    @NotNull
    public static final ProductToTripFolderLOBUtil INSTANCE = new ProductToTripFolderLOBUtil();

    /* compiled from: ProductToTripFolderLOBUtil.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] iArr = new int[TripProducts.values().length];
            try {
                iArr[TripProducts.HOTEL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[TripProducts.FLIGHT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[TripProducts.CAR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[TripProducts.CRUISE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[TripProducts.f48576LX.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[TripProducts.RAIL.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$0 = iArr;
        }
    }

    private ProductToTripFolderLOBUtil() {
    }

    @NotNull
    public final TripFolderLOB getTripFolderLOB(TripProducts product) {
        switch (product == null ? -1 : WhenMappings.$EnumSwitchMapping$0[product.ordinal()]) {
            case 1:
                return TripFolderLOB.HOTEL;
            case 2:
                return TripFolderLOB.AIR;
            case 3:
                return TripFolderLOB.CAR;
            case 4:
                return TripFolderLOB.CRUISE;
            case 5:
                return TripFolderLOB.ACTIVITY;
            case 6:
                return TripFolderLOB.RAIL;
            default:
                return TripFolderLOB.UNKNOWN;
        }
    }
}
