package com.expedia.hotels.infosite.details;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Function0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: HotelDetailView.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class ComposableSingletons$HotelDetailViewKt {

    @NotNull
    public static final ComposableSingletons$HotelDetailViewKt INSTANCE = new ComposableSingletons$HotelDetailViewKt();

    /* renamed from: lambda-1, reason: not valid java name */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f368226lambda1 = C76975c.m241306c(-1548583583, false, ComposableSingletons$HotelDetailViewKt$lambda1$1.INSTANCE);

    /* renamed from: lambda-2, reason: not valid java name */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f368227lambda2 = C76975c.m241306c(-1496571705, false, new Function2<InterfaceC3048a, Integer, Unit>() { // from class: com.expedia.hotels.infosite.details.ComposableSingletons$HotelDetailViewKt$lambda-2$1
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
                C3049b.m12472S(-1496571705, i14, -1, "com.expedia.hotels.infosite.details.ComposableSingletons$HotelDetailViewKt.lambda-2.<anonymous> (HotelDetailView.kt:397)");
            }
            Function0.m31516e(ComposableSingletons$HotelDetailViewKt.INSTANCE.m279990getLambda1$hotels_release(), interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    });

    @NotNull
    /* renamed from: getLambda-1$hotels_release, reason: not valid java name */
    public final Function2<InterfaceC3048a, Integer, Unit> m279990getLambda1$hotels_release() {
        return f368226lambda1;
    }

    @NotNull
    /* renamed from: getLambda-2$hotels_release, reason: not valid java name */
    public final Function2<InterfaceC3048a, Integer, Unit> m279991getLambda2$hotels_release() {
        return f368227lambda2;
    }
}
