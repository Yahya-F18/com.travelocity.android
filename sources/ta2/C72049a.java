package ta2;

import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.graphics.Color;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import ra2.GradientColorStops;

/* compiled from: BrushExt.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a/\u0010\u0007\u001a\u00020\u0006*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0001H\u0000¢\u0006\u0004\b\u0007\u0010\b\u001a\u0019\u0010\u000b\u001a\u00020\u0006*\u00020\u00002\u0006\u0010\n\u001a\u00020\t¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Landroidx/compose/ui/graphics/b0$a;", "", "", "stops", "Landroidx/compose/ui/graphics/Color;", "colors", "Landroidx/compose/ui/graphics/b0;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/graphics/b0$a;Ljava/util/List;Ljava/util/List;)Landroidx/compose/ui/graphics/b0;", "Lra2/a;", "colorStops", "b", "(Landroidx/compose/ui/graphics/b0$a;Lra2/a;)Landroidx/compose/ui/graphics/b0;", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ta2.a */
/* loaded from: classes19.dex */
public final class C72049a {
    @NotNull
    /* renamed from: a */
    public static final AbstractC3154b0 m224844a(@NotNull AbstractC3154b0.Companion companion, @NotNull List<Float> stops, @NotNull List<Color> colors) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        Intrinsics.checkNotNullParameter(stops, "stops");
        Intrinsics.checkNotNullParameter(colors, "colors");
        List<Float> list = stops;
        Iterator<T> it = list.iterator();
        List<Color> list2 = colors;
        Iterator<T> it4 = list2.iterator();
        ArrayList arrayList = new ArrayList(Math.min(C41064g.m123540y(list, 10), C41064g.m123540y(list2, 10)));
        while (it.hasNext() && it4.hasNext()) {
            arrayList.add(TuplesKt.m122991a(Float.valueOf(((Number) it.next()).floatValue() / ((Number) CollectionsKt.m123304G0(stops)).floatValue()), Color.m13116j(((Color) it4.next()).getValue())));
        }
        Pair[] pairArr = (Pair[]) arrayList.toArray(new Pair[0]);
        return AbstractC3154b0.Companion.m13222n(companion, (Pair[]) Arrays.copyOf(pairArr, pairArr.length), 0.0f, ((Number) CollectionsKt.m123304G0(stops)).floatValue(), 0, 8, null);
    }

    @NotNull
    /* renamed from: b */
    public static final AbstractC3154b0 m224845b(@NotNull AbstractC3154b0.Companion companion, @NotNull GradientColorStops colorStops) {
        Intrinsics.checkNotNullParameter(companion, "<this>");
        Intrinsics.checkNotNullParameter(colorStops, "colorStops");
        return m224844a(companion, colorStops.m198789b(), colorStops.m198788a());
    }
}
