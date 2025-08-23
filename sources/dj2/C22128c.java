package dj2;

import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: SocialInteractionItems.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dj2.c */
/* loaded from: classes2.dex */
public final class C22128c {

    /* renamed from: a */
    @NotNull
    public static final C22128c f76437a = new C22128c();

    /* renamed from: b */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f76438b = C76975c.m241306c(105310714, false, a.f76441d);

    /* renamed from: c */
    @NotNull
    public static Function3<InterfaceC2021k, InterfaceC3048a, Integer, Unit> f76439c = C76975c.m241306c(3371409, false, b.f76442d);

    /* renamed from: d */
    @NotNull
    public static Function3<InterfaceC2021k, InterfaceC3048a, Integer, Unit> f76440d = C76975c.m241306c(-556564742, false, c.f76443d);

    /* compiled from: SocialInteractionItems.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dj2.c$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f76441d = new a();

        /* renamed from: a */
        public final void m64817a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(105310714, i14, -1, "com.eg.shareduicomponents.oneGraphExperience.locationScout.ComposableSingletons$SocialInteractionItemsKt.lambda-1.<anonymous> (SocialInteractionItems.kt:71)");
            }
            C22179o2.m64924k(interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m64817a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SocialInteractionItems.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dj2.c$b */
    public static final class b implements Function3<InterfaceC2021k, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final b f76442d = new b();

        /* renamed from: a */
        public final void m64818a(InterfaceC2021k EGDSSkeleton, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(EGDSSkeleton, "$this$EGDSSkeleton");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(3371409, i14, -1, "com.eg.shareduicomponents.oneGraphExperience.locationScout.ComposableSingletons$SocialInteractionItemsKt.lambda-2.<anonymous> (SocialInteractionItems.kt:173)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, InterfaceC3048a interfaceC3048a, Integer num) {
            m64818a(interfaceC2021k, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: SocialInteractionItems.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: dj2.c$c */
    public static final class c implements Function3<InterfaceC2021k, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final c f76443d = new c();

        /* renamed from: a */
        public final void m64819a(InterfaceC2021k EGDSSkeleton, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(EGDSSkeleton, "$this$EGDSSkeleton");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-556564742, i14, -1, "com.eg.shareduicomponents.oneGraphExperience.locationScout.ComposableSingletons$SocialInteractionItemsKt.lambda-3.<anonymous> (SocialInteractionItems.kt:186)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, InterfaceC3048a interfaceC3048a, Integer num) {
            m64819a(interfaceC2021k, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m64814a() {
        return f76438b;
    }

    @NotNull
    /* renamed from: b */
    public final Function3<InterfaceC2021k, InterfaceC3048a, Integer, Unit> m64815b() {
        return f76439c;
    }

    @NotNull
    /* renamed from: c */
    public final Function3<InterfaceC2021k, InterfaceC3048a, Integer, Unit> m64816c() {
        return f76440d;
    }
}
