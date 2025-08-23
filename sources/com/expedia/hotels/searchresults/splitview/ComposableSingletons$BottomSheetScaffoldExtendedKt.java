package com.expedia.hotels.searchresults.splitview;

import androidx.compose.material3.C2928c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: BottomSheetScaffoldExtended.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ComposableSingletons$BottomSheetScaffoldExtendedKt {

    @NotNull
    public static final ComposableSingletons$BottomSheetScaffoldExtendedKt INSTANCE = new ComposableSingletons$BottomSheetScaffoldExtendedKt();

    /* renamed from: lambda-1, reason: not valid java name */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f368229lambda1 = C76975c.m241306c(2077862747, false, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.searchresults.splitview.ComposableSingletons$BottomSheetScaffoldExtendedKt$lambda-1$1
        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(2077862747, i14, -1, "com.expedia.hotels.searchresults.splitview.ComposableSingletons$BottomSheetScaffoldExtendedKt.lambda-1.<anonymous> (BottomSheetScaffoldExtended.kt:78)");
            }
            C2928c.f16582a.m11590a(null, 0.0f, 0.0f, null, 0L, interfaceC3048a, 196608, 31);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    });

    @NotNull
    /* renamed from: getLambda-1$hotels_release, reason: not valid java name */
    public final Function2<InterfaceC3048a, Integer, Unit> m280006getLambda1$hotels_release() {
        return f368229lambda1;
    }
}
