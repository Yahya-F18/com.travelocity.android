package z22;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SeatMapUtils.kt */
@Metadata(m122959d1 = {"\u00008\n\u0002\u0010\u0007\n\u0002\b\u0006\n\u0002\u0010\b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u001f\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u001f\u0010\n\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\n\u0010\u000b\u001a'\u0010\u000f\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u00072\u0006\u0010\u000e\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a\u0017\u0010\u0013\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u0017\u0010\u0015\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0011H\u0001¢\u0006\u0004\b\u0015\u0010\u0016\u001a'\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0019H\u0000¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u001f\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0018\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u001d\u0010\u0006\u001a\u001f\u0010 \u001a\u00020\u00002\u0006\u0010\u001e\u001a\u00020\u00072\u0006\u0010\u001f\u001a\u00020\u0000H\u0001¢\u0006\u0004\b \u0010\u000b\u001a+\u0010#\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00000\"2\u0006\u0010!\u001a\u00020\u00072\u0006\u0010\u0017\u001a\u00020\u0000H\u0000¢\u0006\u0004\b#\u0010$\u001a'\u0010&\u001a\u00020%2\u0006\u0010\u0018\u001a\u00020\u00002\u0006\u0010\u0017\u001a\u00020\u00002\u0006\u0010\u0012\u001a\u00020\u0011H\u0000¢\u0006\u0004\b&\u0010'\u001a!\u0010+\u001a\u00020\u00002\b\u0010)\u001a\u0004\u0018\u00010(2\u0006\u0010*\u001a\u00020\u0019H\u0000¢\u0006\u0004\b+\u0010,\u001a\u001f\u0010.\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u00192\u0006\u0010-\u001a\u00020\u0000H\u0000¢\u0006\u0004\b.\u0010/\u001a\u0017\u00100\u001a\u00020\u00002\u0006\u0010*\u001a\u00020\u0019H\u0000¢\u0006\u0004\b0\u00101¨\u00062"}, m122960d2 = {"", "g", "()F", "seatWidth", "seatPadding", PhoneLaunchActivity.TAG, "(FF)F", "", "itemCount", "itemTotalPadding", "i", "(IF)F", "seatCount", "exitsCount", "aislesCount", "d", "(III)F", "Lz22/j0;", "cabinDimensionDetails", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lz22/j0;)F", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lz22/j0;)I", "cabinWidth", "horizontalPaddingStart", "", "isWingAvailable", "j", "(FFZ)F", "k", "rowCount", "heightPadding", "h", "viewPortWidth", "Lkotlin/Pair;", "b", "(IF)Lkotlin/Pair;", "Lz22/r0;", "e", "(FFLz22/j0;)Lz22/r0;", "Lz22/k0;", "wingDetails", "isFISSteppedEnabled", "m", "(Lz22/k0;Z)F", "seatHorizontalPadding", "n", "(ZF)F", "l", "(Z)F", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: z22.v0 */
/* loaded from: classes19.dex */
public final class C86688v0 {
    /* renamed from: a */
    public static final float m272154a(@NotNull SeatMapCabinDetails cabinDimensionDetails) {
        Intrinsics.checkNotNullParameter(cabinDimensionDetails, "cabinDimensionDetails");
        return m272157d(m272156c(cabinDimensionDetails), cabinDimensionDetails.getExitsCount(), cabinDimensionDetails.getAislesCount());
    }

    @NotNull
    /* renamed from: b */
    public static final Pair<Boolean, Float> m272155b(int i14, float f14) {
        float f15 = i14;
        boolean z14 = f14 + 36.0f > f15;
        return new Pair<>(Boolean.valueOf(z14), Float.valueOf(z14 ? 36.0f : (f15 - f14) / 2));
    }

    /* renamed from: c */
    public static final int m272156c(@NotNull SeatMapCabinDetails cabinDimensionDetails) {
        Intrinsics.checkNotNullParameter(cabinDimensionDetails, "cabinDimensionDetails");
        return (cabinDimensionDetails.getColumnsCount() - cabinDimensionDetails.getAislesCount()) - cabinDimensionDetails.getExitsCount();
    }

    /* renamed from: d */
    public static final float m272157d(int i14, int i15, int i16) {
        float fM272159f = m272159f(36.0f, 8.0f);
        float fM272159f2 = m272159f(18.0f, 8.0f);
        return m272162i(i14, fM272159f) + m272162i(i15, fM272159f2) + m272162i(i16, fM272159f2) + 8.0f;
    }

    @NotNull
    /* renamed from: e */
    public static final SeatMapOutlineData m272158e(float f14, float f15, @NotNull SeatMapCabinDetails cabinDimensionDetails) {
        Intrinsics.checkNotNullParameter(cabinDimensionDetails, "cabinDimensionDetails");
        boolean z14 = cabinDimensionDetails.getWingDetails() != null;
        float fM272159f = m272159f(36.0f, 8.0f);
        float fM272163j = m272163j(f15, f14, z14);
        float fM272161h = m272161h(cabinDimensionDetails.getRowsCount(), fM272159f);
        float fM272167n = m272167n(z14, f14);
        float f16 = f15 + fM272167n;
        ArrayList arrayListM123521h = C41063f.m123521h(new SeatMapPoints(fM272167n, fM272161h), new SeatMapPoints(f16, fM272161h), new SeatMapPoints(f16, 0.0f), new SeatMapPoints(fM272167n, 0.0f));
        if (cabinDimensionDetails.getWingDetails() != null) {
            float startRow = r3.getStartRow() * fM272159f;
            float endRow = (r3.getEndRow() + 1) * fM272159f;
            float f17 = (0.49f * f14) + startRow;
            float f18 = (f14 * 0.16f) + endRow;
            arrayListM123521h = C41063f.m123521h(new SeatMapPoints(fM272167n, startRow), new SeatMapPoints(0.0f, f17), new SeatMapPoints(0.0f, f18), new SeatMapPoints(fM272167n, endRow), new SeatMapPoints(fM272167n, fM272161h), new SeatMapPoints(f16, fM272161h), new SeatMapPoints(f16, endRow), new SeatMapPoints(fM272163j, f18), new SeatMapPoints(fM272163j, f17), new SeatMapPoints(f16, startRow), new SeatMapPoints(f16, 0.0f), new SeatMapPoints(fM272167n, 0.0f));
        }
        return new SeatMapOutlineData(fM272163j, fM272161h, arrayListM123521h);
    }

    /* renamed from: f */
    public static final float m272159f(float f14, float f15) {
        return f14 + f15;
    }

    /* renamed from: g */
    public static final float m272160g() {
        return m272159f(36.0f, 8.0f);
    }

    /* renamed from: h */
    public static final float m272161h(int i14, float f14) {
        return m272162i(i14, f14) + 8.0f;
    }

    /* renamed from: i */
    public static final float m272162i(int i14, float f14) {
        return i14 * f14;
    }

    /* renamed from: j */
    public static final float m272163j(float f14, float f15, boolean z14) {
        return z14 ? m272164k(f14, f15 * 0.58f) : m272164k(f14, f15);
    }

    /* renamed from: k */
    public static final float m272164k(float f14, float f15) {
        return f14 + (f15 * 2);
    }

    /* renamed from: l */
    public static final float m272165l(boolean z14) {
        return z14 ? 24.0f : 0.0f;
    }

    /* renamed from: m */
    public static final float m272166m(SeatMapCabinWingDetails seatMapCabinWingDetails, boolean z14) {
        return seatMapCabinWingDetails != null ? ((seatMapCabinWingDetails.getEndRow() - seatMapCabinWingDetails.getStartRow()) + 1) * m272160g() : z14 ? 16.0f : 36.0f;
    }

    /* renamed from: n */
    public static final float m272167n(boolean z14, float f14) {
        return z14 ? f14 * 0.58f : f14;
    }
}
