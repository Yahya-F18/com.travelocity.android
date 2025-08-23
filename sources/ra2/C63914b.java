package ra2;

import android.content.Context;
import android.content.res.TypedArray;
import androidx.compose.p019ui.graphics.Color;
import androidx.compose.p019ui.graphics.ColorKt;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p607t1.C71327f;

/* compiled from: GradientColorStops.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0004\u001a\u00020\u00032\b\b\u0001\u0010\u0001\u001a\u00020\u00002\b\b\u0001\u0010\u0002\u001a\u00020\u0000H\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"", "colorsId", "stopsId", "Lra2/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(IILandroidx/compose/runtime/a;I)Lra2/a;", "common_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ra2.b */
/* loaded from: classes19.dex */
public final class C63914b {
    @NotNull
    /* renamed from: a */
    public static final GradientColorStops m198790a(int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        interfaceC3048a.mo12271u(-1036887645);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1036887645, i16, -1, "com.eg.shareduicomponents.internal.composables.gradientColorStops (GradientColorStops.kt:14)");
        }
        int[] iArrM223051b = C71327f.m223051b(i14, interfaceC3048a, i16 & 14);
        ArrayList arrayList = new ArrayList(iArrM223051b.length);
        for (int i17 : iArrM223051b) {
            arrayList.add(Color.m13116j(ColorKt.Color(i17)));
        }
        TypedArray typedArrayObtainTypedArray = ((Context) interfaceC3048a.mo12231e(AndroidCompositionLocals_androidKt.m14820g())).getResources().obtainTypedArray(i15);
        Intrinsics.checkNotNullExpressionValue(typedArrayObtainTypedArray, "obtainTypedArray(...)");
        int length = typedArrayObtainTypedArray.length();
        ArrayList arrayList2 = new ArrayList(length);
        for (int i18 = 0; i18 < length; i18++) {
            arrayList2.add(Float.valueOf(typedArrayObtainTypedArray.getDimension(i18, 0.0f)));
        }
        typedArrayObtainTypedArray.recycle();
        GradientColorStops gradientColorStops = new GradientColorStops(arrayList2, arrayList);
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return gradientColorStops;
    }
}
