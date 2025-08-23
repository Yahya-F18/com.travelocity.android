package com.expediagroup.egds.components.core.composables;

import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;

/* compiled from: EGDSSpacers.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\u001a$\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0001ø\u0001\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0007"}, m122960d2 = {"Ll2/h;", OTUXParamsKeys.OT_UX_HEIGHT, "Landroidx/compose/ui/Modifier;", "modifier", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(FLandroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "core_travelocityRelease"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: com.expediagroup.egds.components.core.composables.r0 */
/* loaded from: classes7.dex */
public final class C18453r0 {

    /* compiled from: EGDSSpacers.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: com.expediagroup.egds.components.core.composables.r0$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ float f58043d;

        /* renamed from: e */
        public final /* synthetic */ Modifier f58044e;

        /* renamed from: f */
        public final /* synthetic */ int f58045f;

        /* renamed from: g */
        public final /* synthetic */ int f58046g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(float f14, Modifier modifier, int i14, int i15) {
            super(2);
            this.f58043d = f14;
            this.f58044e = modifier;
            this.f58045f = i14;
            this.f58046g = i15;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            C18453r0.m46349a(this.f58043d, this.f58044e, interfaceC3048a, C53512x1.m167679a(this.f58045f | 1), this.f58046g);
        }
    }

    /* renamed from: a */
    public static final void m46349a(float f14, Modifier modifier, InterfaceC3048a interfaceC3048a, int i14, int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1489512440);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 14) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12277w(f14) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 112) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i16 & 91) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1489512440, i16, -1, "com.expediagroup.egds.components.core.composables.EGDSVerticalSpacer (EGDSSpacers.kt:12)");
            }
            C2049t1.m7612a(C2043r1.m7574i(modifier, f14), interfaceC3048aMo12172C, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new a(f14, modifier, i14, i15));
        }
    }
}
