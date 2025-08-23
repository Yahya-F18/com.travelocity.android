package com.expedia.bookings.sdui.triplist;

import com.expedia.android.design.component.UDSAspectRatio;
import j23.EnumC36065g;
import java.util.Map;
import kotlin.Metadata;
import kotlin.TuplesKt;
import kotlin.collections.C41076s;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ComponentAspectRatio.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\b\u001a\u00020\u0006¢\u0006\u0004\b\n\u0010\u000bR \u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u000eR \u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u000eR \u0010\u0010\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\t0\f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u000e¨\u0006\u0011"}, m122960d2 = {"Lcom/expedia/bookings/sdui/triplist/ComponentAspectRatio;", "", "<init>", "()V", "Lj23/g;", "componentType", "", "isStandalone", "isLargeScreen", "Lcom/expedia/android/design/component/UDSAspectRatio;", "getAspectRatioForComponent", "(Lj23/g;ZZ)Lcom/expedia/android/design/component/UDSAspectRatio;", "", "largeScreenStandaloneAspectRatios", "Ljava/util/Map;", "largeScreenAdjacentAspectRatios", "smallScreenAspectRatios", "trips_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class ComponentAspectRatio {
    public static final int $stable;

    @NotNull
    public static final ComponentAspectRatio INSTANCE = new ComponentAspectRatio();

    @NotNull
    private static final Map<EnumC36065g, UDSAspectRatio> largeScreenAdjacentAspectRatios;

    @NotNull
    private static final Map<EnumC36065g, UDSAspectRatio> largeScreenStandaloneAspectRatios;

    @NotNull
    private static final Map<EnumC36065g, UDSAspectRatio> smallScreenAspectRatios;

    static {
        EnumC36065g enumC36065g = EnumC36065g.f138311d;
        largeScreenStandaloneAspectRatios = C41076s.m123584f(TuplesKt.m122991a(enumC36065g, UDSAspectRatio.FOUR_TO_ONE));
        largeScreenAdjacentAspectRatios = C41076s.m123584f(TuplesKt.m122991a(enumC36065g, UDSAspectRatio.SIXTEEN_TO_NINE));
        smallScreenAspectRatios = C41076s.m123584f(TuplesKt.m122991a(enumC36065g, UDSAspectRatio.THREE_TO_TWO));
        $stable = 8;
    }

    private ComponentAspectRatio() {
    }

    public final UDSAspectRatio getAspectRatioForComponent(@NotNull EnumC36065g componentType, boolean isStandalone, boolean isLargeScreen) {
        Intrinsics.checkNotNullParameter(componentType, "componentType");
        return isLargeScreen ? isStandalone ? largeScreenStandaloneAspectRatios.get(componentType) : largeScreenAdjacentAspectRatios.get(componentType) : smallScreenAspectRatios.get(componentType);
    }
}
