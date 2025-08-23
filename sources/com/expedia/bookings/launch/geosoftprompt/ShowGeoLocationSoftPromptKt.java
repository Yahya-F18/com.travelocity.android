package com.expedia.bookings.launch.geosoftprompt;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.bookings.launch.geosoftprompt.ShowGeoLocationSoftPromptKt;
import com.p063eg.shareduicomponents.globalnav.C9254a;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.EnumC52075c;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p723x0.C81225c;

/* compiled from: ShowGeoLocationSoftPrompt.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u001d\u0010\u0003\u001a\u00020\u00012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0007²\u0006\u000e\u0010\u0006\u001a\u00020\u00058\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lkotlin/Function0;", "", "onEnableLocation", "ShowGeoLocationScreen", "(Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "", "showGeoLocationSoftPrompt", "project_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes4.dex */
public final class ShowGeoLocationSoftPromptKt {

    /* compiled from: ShowGeoLocationSoftPrompt.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: com.expedia.bookings.launch.geosoftprompt.ShowGeoLocationSoftPromptKt$ShowGeoLocationScreen$1 */
    public static final class C117361 implements Function2<InterfaceC3048a, Integer, Unit> {
        final /* synthetic */ Function0<Unit> $onEnableLocation;
        final /* synthetic */ InterfaceC53449i1<Boolean> $showGeoLocationSoftPrompt$delegate;

        public C117361(InterfaceC53449i1<Boolean> interfaceC53449i1, Function0<Unit> function0) {
            this.$showGeoLocationSoftPrompt$delegate = interfaceC53449i1;
            this.$onEnableLocation = function0;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$1$lambda$0(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
            ShowGeoLocationSoftPromptKt.ShowGeoLocationScreen$lambda$3(interfaceC53449i1, false);
            return Unit.f159932a;
        }

        /* JADX INFO: Access modifiers changed from: private */
        public static final Unit invoke$lambda$3$lambda$2(Function0 function0, InterfaceC53449i1 interfaceC53449i1) {
            function0.invoke();
            ShowGeoLocationSoftPromptKt.ShowGeoLocationScreen$lambda$3(interfaceC53449i1, false);
            return Unit.f159932a;
        }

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
                C3049b.m12472S(782231748, i14, -1, "com.expedia.bookings.launch.geosoftprompt.ShowGeoLocationScreen.<anonymous> (ShowGeoLocationSoftPrompt.kt:17)");
            }
            EnumC52075c enumC52075c = EnumC52075c.f208135f;
            interfaceC3048a.mo12271u(-608767680);
            boolean zMo12268t = interfaceC3048a.mo12268t(this.$showGeoLocationSoftPrompt$delegate);
            final InterfaceC53449i1<Boolean> interfaceC53449i1 = this.$showGeoLocationSoftPrompt$delegate;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12268t || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: com.expedia.bookings.launch.geosoftprompt.c
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return ShowGeoLocationSoftPromptKt.C117361.invoke$lambda$1$lambda$0(interfaceC53449i1, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            Function1 function1 = (Function1) objMo12199O;
            interfaceC3048a.mo12262r();
            interfaceC3048a.mo12271u(-608763705);
            boolean zMo12268t2 = interfaceC3048a.mo12268t(this.$onEnableLocation) | interfaceC3048a.mo12268t(this.$showGeoLocationSoftPrompt$delegate);
            final Function0<Unit> function0 = this.$onEnableLocation;
            final InterfaceC53449i1<Boolean> interfaceC53449i12 = this.$showGeoLocationSoftPrompt$delegate;
            Object objMo12199O2 = interfaceC3048a.mo12199O();
            if (zMo12268t2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function0() { // from class: com.expedia.bookings.launch.geosoftprompt.d
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ShowGeoLocationSoftPromptKt.C117361.invoke$lambda$3$lambda$2(function0, interfaceC53449i12);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O2);
            }
            interfaceC3048a.mo12262r();
            C9254a.m36334g(enumC52075c, function1, (Function0) objMo12199O2, interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
    }

    public static final void ShowGeoLocationScreen(@NotNull final Function0<Unit> onEnableLocation, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(onEnableLocation, "onEnableLocation");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1936265767);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(onEnableLocation) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1936265767, i15, -1, "com.expedia.bookings.launch.geosoftprompt.ShowGeoLocationScreen (ShowGeoLocationSoftPrompt.kt:12)");
            }
            Object[] objArr = new Object[0];
            interfaceC3048aMo12172C.mo12271u(-862247344);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: com.expedia.bookings.launch.geosoftprompt.a
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return ShowGeoLocationSoftPromptKt.ShowGeoLocationScreen$lambda$1$lambda$0();
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) C81225c.m256795d(objArr, null, null, (Function0) objMo12199O, interfaceC3048aMo12172C, 3072, 6);
            if (ShowGeoLocationScreen$lambda$2(interfaceC53449i1)) {
                kotlin.Function0.m31516e(C76975c.m241308e(782231748, true, new C117361(interfaceC53449i1, onEnableLocation), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, 6);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: com.expedia.bookings.launch.geosoftprompt.b
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return ShowGeoLocationSoftPromptKt.ShowGeoLocationScreen$lambda$4(onEnableLocation, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final InterfaceC53449i1 ShowGeoLocationScreen$lambda$1$lambda$0() {
        return C53513x2.m167685f(Boolean.TRUE, null, 2, null);
    }

    private static final boolean ShowGeoLocationScreen$lambda$2(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void ShowGeoLocationScreen$lambda$3(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit ShowGeoLocationScreen$lambda$4(Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        ShowGeoLocationScreen(function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
