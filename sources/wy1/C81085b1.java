package wy1;

import androidx.compose.foundation.FocusableKt;
import androidx.compose.material.C2744g3;
import androidx.compose.material.C2749h3;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.egds.components.core.composables.C18422e0;
import kotlin.C53512x1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import sb3.AbstractC68185j;

/* compiled from: TripViewDataToast.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u0017\u0010\u0005\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0005\u0010\u0004\u001a%\u0010\n\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\bH\u0007¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Landroidx/compose/material/h3;", "snackBarHostState", "", "h", "(Landroidx/compose/material/h3;Landroidx/compose/runtime/a;I)V", "d", "Landroidx/compose/ui/Modifier;", "modifier", "", "contentDescription", PhoneLaunchActivity.TAG, "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Landroidx/compose/runtime/a;II)V", "destination_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wy1.b1 */
/* loaded from: classes18.dex */
public final class C81085b1 {
    /* renamed from: d */
    public static final void m256416d(@NotNull C2749h3 snackBarHostState, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final C2749h3 c2749h3;
        Intrinsics.checkNotNullParameter(snackBarHostState, "snackBarHostState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1069224128);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(snackBarHostState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            c2749h3 = snackBarHostState;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1069224128, i15, -1, "com.eg.shareduicomponents.destination.propertyrecs.TripViewDataEraseToast (TripViewDataToast.kt:32)");
            }
            c2749h3 = snackBarHostState;
            C2744g3.m10834b(c2749h3, C3519q2.m15206a(FocusableKt.m6657c(Modifier.INSTANCE, true, null, 2, null), "PropertyRecsCardTripSaveItemEraseToast"), C81086c.f334909a.m256423b(), interfaceC3048aMo12172C, (i15 & 14) | 432, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wy1.z0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81085b1.m256417e(c2749h3, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: e */
    public static final Unit m256417e(C2749h3 c2749h3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m256416d(c2749h3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final void m256418f(final Modifier modifier, final String str, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-223062023);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(modifier) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i18 = i15 & 2;
        if (i18 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (i18 != 0) {
                str = null;
            }
            String str2 = str;
            if (C3049b.m12463J()) {
                C3049b.m12472S(-223062023, i16, -1, "com.eg.shareduicomponents.destination.propertyrecs.TripViewDataLoading (TripViewDataToast.kt:47)");
            }
            C18422e0.m45866b(AbstractC68185j.b.f272771i, C3519q2.m15206a(modifier, "PropertyRecsCardTripSaveItemSpinner"), str2, interfaceC3048aMo12172C, AbstractC68185j.b.f272776n | ((i16 << 3) & 896), 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            str = str2;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wy1.a1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81085b1.m256419g(modifier, str, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: g */
    public static final Unit m256419g(Modifier modifier, String str, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m256418f(modifier, str, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final void m256420h(@NotNull C2749h3 snackBarHostState, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final C2749h3 c2749h3;
        Intrinsics.checkNotNullParameter(snackBarHostState, "snackBarHostState");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1372536965);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(snackBarHostState) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            c2749h3 = snackBarHostState;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1372536965, i15, -1, "com.eg.shareduicomponents.destination.propertyrecs.TripViewDataSaveToast (TripViewDataToast.kt:18)");
            }
            c2749h3 = snackBarHostState;
            C2744g3.m10834b(c2749h3, C3519q2.m15206a(FocusableKt.m6657c(Modifier.INSTANCE, true, null, 2, null), "PropertyRecsCardTripSaveItemSaveToast"), C81086c.f334909a.m256422a(), interfaceC3048aMo12172C, (i15 & 14) | 432, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: wy1.y0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C81085b1.m256421i(c2749h3, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m256421i(C2749h3 c2749h3, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m256420h(c2749h3, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
