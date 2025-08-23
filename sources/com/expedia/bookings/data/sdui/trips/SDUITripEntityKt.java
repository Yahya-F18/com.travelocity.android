package com.expedia.bookings.data.sdui.trips;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import md0.cr3;
import org.jetbrains.annotations.NotNull;

/* compiled from: SDUITripEntity.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0000*\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Lmd0/cr3;", "Lcom/expedia/bookings/data/sdui/trips/SDUITripEntity;", "toSDUITripEntity", "(Lmd0/cr3;)Lcom/expedia/bookings/data/sdui/trips/SDUITripEntity;", "toTripEntity", "(Lcom/expedia/bookings/data/sdui/trips/SDUITripEntity;)Lmd0/cr3;", "ExpediaBookings_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class SDUITripEntityKt {

    /* compiled from: SDUITripEntity.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;
        public static final /* synthetic */ int[] $EnumSwitchMapping$1;

        static {
            int[] iArr = new int[cr3.values().length];
            try {
                iArr[cr3.f189359j.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[cr3.f189356g.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[cr3.f189358i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            $EnumSwitchMapping$0 = iArr;
            int[] iArr2 = new int[SDUITripEntity.values().length];
            try {
                iArr2[SDUITripEntity.LODGING_PRODUCT.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[SDUITripEntity.ACTIVITY_PRODUCT.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[SDUITripEntity.FLIGHT_SEARCH.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            $EnumSwitchMapping$1 = iArr2;
        }
    }

    @NotNull
    public static final SDUITripEntity toSDUITripEntity(@NotNull cr3 cr3Var) {
        Intrinsics.checkNotNullParameter(cr3Var, "<this>");
        int i14 = WhenMappings.$EnumSwitchMapping$0[cr3Var.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? SDUITripEntity.UNKNOWN : SDUITripEntity.FLIGHT_SEARCH : SDUITripEntity.ACTIVITY_PRODUCT : SDUITripEntity.LODGING_PRODUCT;
    }

    @NotNull
    public static final cr3 toTripEntity(@NotNull SDUITripEntity sDUITripEntity) {
        Intrinsics.checkNotNullParameter(sDUITripEntity, "<this>");
        int i14 = WhenMappings.$EnumSwitchMapping$1[sDUITripEntity.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? cr3.f189361l : cr3.f189358i : cr3.f189356g : cr3.f189359j;
    }
}
