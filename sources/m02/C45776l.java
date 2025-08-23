package m02;

import androidx.compose.foundation.layout.InterfaceC2006f1;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: CatRecsModuleLoading.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: m02.l */
/* loaded from: classes19.dex */
public final class C45776l {

    /* renamed from: a */
    @NotNull
    public static final C45776l f183823a = new C45776l();

    /* renamed from: b */
    @NotNull
    public static Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> f183824b = C76975c.m241306c(1012530288, false, a.f183826d);

    /* renamed from: c */
    @NotNull
    public static Function3<InterfaceC2021k, InterfaceC3048a, Integer, Unit> f183825c = C76975c.m241306c(593111909, false, b.f183827d);

    /* compiled from: CatRecsModuleLoading.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: m02.l$a */
    public static final class a implements Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f183826d = new a();

        /* renamed from: a */
        public final void m144185a(InterfaceC2006f1 it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1012530288, i14, -1, "com.eg.shareduicomponents.discovery.modules.ComposableSingletons$CatRecsModuleLoadingKt.lambda-1.<anonymous> (CatRecsModuleLoading.kt:62)");
            }
            C45740c.m144083c(interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2006f1 interfaceC2006f1, InterfaceC3048a interfaceC3048a, Integer num) {
            m144185a(interfaceC2006f1, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: CatRecsModuleLoading.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: m02.l$b */
    public static final class b implements Function3<InterfaceC2021k, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final b f183827d = new b();

        /* renamed from: a */
        public final void m144186a(InterfaceC2021k EGDSSkeleton, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(EGDSSkeleton, "$this$EGDSSkeleton");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(593111909, i14, -1, "com.eg.shareduicomponents.discovery.modules.ComposableSingletons$CatRecsModuleLoadingKt.lambda-2.<anonymous> (CatRecsModuleLoading.kt:84)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, InterfaceC3048a interfaceC3048a, Integer num) {
            m144186a(interfaceC2021k, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function3<InterfaceC2006f1, InterfaceC3048a, Integer, Unit> m144183a() {
        return f183824b;
    }

    @NotNull
    /* renamed from: b */
    public final Function3<InterfaceC2021k, InterfaceC3048a, Integer, Unit> m144184b() {
        return f183825c;
    }
}
