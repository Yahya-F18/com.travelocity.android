package ob3;

import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3073a;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.egds.tokens.C18525j;
import java.security.InvalidParameterException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p396l2.EnumC42771t;
import p607t1.C71327f;

/* compiled from: ComposeHelpers.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u000b\u001a\"\u0010\u0003\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\"\u0010\u0005\u001a\u00020\u00002\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0004\u001a%\u0010\u000b\u001a\u00020\u0006*\u00020\u00062\u0006\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\tH\u0001¢\u0006\u0004\b\u000b\u0010\f\u001a\u000f\u0010\r\u001a\u00020\tH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a9\u0010\u0016\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00100\u00150\u00142\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\b\u0001\u0010\u0013\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\b\b\u0001\u0010\u0018\u001a\u00020\u0012H\u0001¢\u0006\u0004\b\u0019\u0010\u001a\u001a=\u0010\u001c\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\t\u0012\u0004\u0012\u00020\u00100\u00150\u00142\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\t0\u000fH\u0000¢\u0006\u0004\b\u001c\u0010\u001d\u001a\u000f\u0010\u001e\u001a\u00020\u0007H\u0001¢\u0006\u0004\b\u001e\u0010\u001f\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006 "}, m122960d2 = {"Ll2/h;", "lineHeight", "iconSize", "e", "(FF)F", "g", "Landroidx/compose/ui/Modifier;", "", "enabled", "", "disabledOpacity", "h", "(Landroidx/compose/ui/Modifier;ZFLandroidx/compose/runtime/a;II)Landroidx/compose/ui/Modifier;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroidx/compose/runtime/a;I)F", "", "Landroidx/compose/ui/graphics/Color;", "colors", "", "stopsId", "", "Lkotlin/Pair;", "d", "(Ljava/util/List;ILandroidx/compose/runtime/a;I)[Lkotlin/Pair;", "resource", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ILandroidx/compose/runtime/a;I)Ljava/util/List;", "stops", "b", "(Ljava/util/List;Ljava/util/List;)[Lkotlin/Pair;", PhoneLaunchActivity.TAG, "(Landroidx/compose/runtime/a;I)Z", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ob3.b */
/* loaded from: classes7.dex */
public final class C57260b {
    @NotNull
    /* renamed from: a */
    public static final List<Color> m178528a(int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        interfaceC3048a.mo12271u(-32395526);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-32395526, i15, -1, "com.expediagroup.egds.components.core.internal.util.colorArrayToList (ComposeHelpers.kt:75)");
        }
        int[] iArrM223051b = C71327f.m223051b(i14, interfaceC3048a, i15 & 14);
        ArrayList arrayList = new ArrayList(iArrM223051b.length);
        for (int i16 : iArrM223051b) {
            arrayList.add(Color.m13116j(ColorKt.Color(i16)));
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return arrayList;
    }

    @NotNull
    /* renamed from: b */
    public static final Pair<Float, Color>[] m178529b(@NotNull List<Color> colors, @NotNull List<Float> stops) {
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(stops, "stops");
        List<Float> list = stops;
        Iterator<T> it = list.iterator();
        List<Color> list2 = colors;
        Iterator<T> it4 = list2.iterator();
        ArrayList arrayList = new ArrayList(Math.min(C41064g.m123540y(list, 10), C41064g.m123540y(list2, 10)));
        while (it.hasNext() && it4.hasNext()) {
            arrayList.add(TuplesKt.m122991a(Float.valueOf(((Number) it.next()).floatValue() / ((Number) CollectionsKt.m123304G0(stops)).floatValue()), Color.m13116j(((Color) it4.next()).getValue())));
        }
        return (Pair[]) arrayList.toArray(new Pair[0]);
    }

    /* renamed from: c */
    public static final float m178530c(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-155175194);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-155175194, i14, -1, "com.expediagroup.egds.components.core.internal.util.getSystemFontScale (ComposeHelpers.kt:43)");
        }
        float fM123968f = 1.0f;
        try {
            fM123968f = C41123b.m123968f(((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources().getConfiguration().fontScale, 1.0f);
        } catch (Exception unused) {
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return fM123968f;
    }

    @NotNull
    /* renamed from: d */
    public static final Pair<Float, Color>[] m178531d(@NotNull List<Color> colors, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        float dimension;
        Intrinsics.checkNotNullParameter(colors, "colors");
        interfaceC3048a.mo12271u(100667344);
        if (C3049b.m12463J()) {
            C3049b.m12472S(100667344, i15, -1, "com.expediagroup.egds.components.core.internal.util.gradientColorStops (ComposeHelpers.kt:59)");
        }
        TypedArray typedArrayObtainTypedArray = ((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources().obtainTypedArray(i14);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainTypedArray, "obtainTypedArray(...)");
        int length = typedArrayObtainTypedArray.length();
        ArrayList arrayList = new ArrayList(length);
        for (int i16 = 0; i16 < length; i16++) {
            int type = typedArrayObtainTypedArray.getType(i16);
            if (type == 4) {
                dimension = typedArrayObtainTypedArray.getFloat(i16, 0.0f);
            } else if (type == 5) {
                dimension = typedArrayObtainTypedArray.getDimension(i16, 0.0f);
            } else {
                if (type != 16) {
                    throw new InvalidParameterException();
                }
                dimension = typedArrayObtainTypedArray.getFloat(i16, 0.0f);
            }
            arrayList.add(Float.valueOf(dimension));
        }
        typedArrayObtainTypedArray.recycle();
        Pair<Float, Color>[] pairArrM178529b = m178529b(colors, arrayList);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return pairArrM178529b;
    }

    /* renamed from: e */
    public static final float m178532e(float f14, float f15) {
        float f16 = 2;
        float fM134762p = C42759h.m134762p(C42759h.m134762p(f14 / f16) - C42759h.m134762p(f15 / f16));
        float f17 = 0;
        return C42759h.m134761m(fM134762p, C42759h.m134762p(f17)) > 0 ? fM134762p : C42759h.m134762p(f17);
    }

    /* renamed from: f */
    public static final boolean m178533f(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(1476882856);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1476882856, i14, -1, "com.expediagroup.egds.components.core.internal.util.isRtL (ComposeHelpers.kt:85)");
        }
        boolean z14 = interfaceC3048a.mo12231e(C3448c1.m14932m()) == EnumC42771t.Rtl;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return z14;
    }

    /* renamed from: g */
    public static final float m178534g(float f14, float f15) {
        float f16 = 2;
        float fM134762p = C42759h.m134762p(C42759h.m134762p(f15 / f16) - C42759h.m134762p(f14 / f16));
        float f17 = 0;
        return C42759h.m134761m(fM134762p, C42759h.m134762p(f17)) > 0 ? fM134762p : C42759h.m134762p(f17);
    }

    @NotNull
    /* renamed from: h */
    public static final Modifier m178535h(@NotNull Modifier modifier, boolean z14, float f14, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        Intrinsics.checkNotNullParameter(modifier, "<this>");
        interfaceC3048a.mo12271u(8236072);
        if ((i15 & 2) != 0) {
            f14 = C18525j.f60330a.m48601i(interfaceC3048a, C18525j.f60331b);
        }
        if (C3049b.m12463J()) {
            C3049b.m12472S(8236072, i14, -1, "com.expediagroup.egds.components.core.internal.util.resolveAlpha (ComposeHelpers.kt:38)");
        }
        if (!z14) {
            modifier = C3073a.m12816a(modifier, f14);
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return modifier;
    }
}
