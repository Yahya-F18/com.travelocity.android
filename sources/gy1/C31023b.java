package gy1;

import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: DestinationCategoryLoading.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: gy1.b */
/* loaded from: classes18.dex */
public final class C31023b {

    /* renamed from: a */
    @NotNull
    public static final C31023b f116107a = new C31023b();

    /* renamed from: b */
    @NotNull
    public static Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> f116108b = C76975c.m241306c(1071956966, false, a.f116110d);

    /* renamed from: c */
    @NotNull
    public static Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> f116109c = C76975c.m241306c(-160814275, false, b.f116111d);

    /* compiled from: DestinationCategoryLoading.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gy1.b$a */
    public static final class a implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f116110d = new a();

        /* renamed from: a */
        public final void m92532a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1071956966, i14, -1, "com.eg.shareduicomponents.destination.category.ComposableSingletons$DestinationCategoryLoadingKt.lambda-1.<anonymous> (DestinationCategoryLoading.kt:28)");
            }
            C31084v0.m92712j(interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m92532a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DestinationCategoryLoading.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: gy1.b$b */
    public static final class b implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final b f116111d = new b();

        /* renamed from: a */
        public final void m92533a(InterfaceC2082c items, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(items, "$this$items");
            if ((i15 & 129) == 128 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-160814275, i15, -1, "com.eg.shareduicomponents.destination.category.ComposableSingletons$DestinationCategoryLoadingKt.lambda-2.<anonymous> (DestinationCategoryLoading.kt:31)");
            }
            C31084v0.m92710h(interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m92533a(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> m92530a() {
        return f116108b;
    }

    @NotNull
    /* renamed from: b */
    public final Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> m92531b() {
        return f116109c;
    }
}
