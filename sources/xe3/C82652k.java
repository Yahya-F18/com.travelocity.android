package xe3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.MutablePropertyReference2Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.reflect.KProperty;
import org.jetbrains.annotations.NotNull;
import p659v1.C77037v;
import p659v1.InterfaceC77038w;

/* compiled from: ChartLineData.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R-\u0010\u000b\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nRE\u0010\u0010\u001a0\u0012,\u0012*\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0018\u00010\f\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0018\u00010\f0\u00050\u00048\u0006¢\u0006\f\n\u0004\b\u000e\u0010\b\u001a\u0004\b\u000f\u0010\nRO\u0010\u0019\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u0005*\u00020\u00112\u0016\u0010\u0012\u001a\u0012\u0012\u0006\u0012\u0004\u0018\u00010\u0006\u0012\u0006\u0012\u0004\u0018\u00010\u00060\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016*\u0004\b\u0017\u0010\u0018R\u007f\u0010\u001d\u001a*\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0018\u00010\f\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0018\u00010\f0\u0005*\u00020\u00112.\u0010\u0012\u001a*\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0018\u00010\f\u0012\u0012\u0012\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\r0\f\u0018\u00010\f0\u00058F@FX\u0086\u008e\u0002¢\u0006\u0012\u001a\u0004\b\u001a\u0010\u0014\"\u0004\b\u001b\u0010\u0016*\u0004\b\u001c\u0010\u0018¨\u0006\u001e"}, m122960d2 = {"Lxe3/k;", "", "<init>", "()V", "Lv1/v;", "Lkotlin/Pair;", "Lxe3/f;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lv1/v;", "getShadingRangeAreaKey", "()Lv1/v;", "shadingRangeAreaKey", "", "Lxe3/j;", "d", "getGraphLinesKey", "graphLinesKey", "Lv1/w;", "<set-?>", "getShadingRangeArea", "(Lv1/w;)Lkotlin/Pair;", "b", "(Lv1/w;Lkotlin/Pair;)V", "getShadingRangeArea$delegate", "(Lxe3/k;Lv1/w;)Ljava/lang/Object;", "shadingRangeArea", "getGraphLines", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "getGraphLines$delegate", "graphLines", "price-tracking-and-predictions_travelocityRelease"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: xe3.k */
/* loaded from: classes9.dex */
public final class C82652k {

    /* renamed from: b */
    public static final /* synthetic */ KProperty<Object>[] f341260b = {Reflection.m123845i(new MutablePropertyReference2Impl(C82652k.class, "shadingRangeArea", "getShadingRangeArea(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Lkotlin/Pair;", 0)), Reflection.m123845i(new MutablePropertyReference2Impl(C82652k.class, "graphLines", "getGraphLines(Landroidx/compose/ui/semantics/SemanticsPropertyReceiver;)Lkotlin/Pair;", 0))};

    /* renamed from: a */
    @NotNull
    public static final C82652k f341259a = new C82652k();

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<Pair<TimeSeriesGraphArea, TimeSeriesGraphArea>> shadingRangeAreaKey = new C77037v<>("ShadingRangeArea", null, 2, null);

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final C77037v<Pair<List<List<TimeSeriesGraphPoint>>, List<List<TimeSeriesGraphPoint>>>> graphLinesKey = new C77037v<>("GraphLines", null, 2, null);

    /* renamed from: a */
    public final void m261112a(@NotNull InterfaceC77038w interfaceC77038w, @NotNull Pair<? extends List<? extends List<TimeSeriesGraphPoint>>, ? extends List<? extends List<TimeSeriesGraphPoint>>> pair) {
        Intrinsics.checkNotNullParameter(interfaceC77038w, "<this>");
        Intrinsics.checkNotNullParameter(pair, "<set-?>");
        graphLinesKey.m241682d(interfaceC77038w, f341260b[1], pair);
    }

    /* renamed from: b */
    public final void m261113b(@NotNull InterfaceC77038w interfaceC77038w, @NotNull Pair<TimeSeriesGraphArea, TimeSeriesGraphArea> pair) {
        Intrinsics.checkNotNullParameter(interfaceC77038w, "<this>");
        Intrinsics.checkNotNullParameter(pair, "<set-?>");
        shadingRangeAreaKey.m241682d(interfaceC77038w, f341260b[0], pair);
    }
}
