package kotlin;

import androidx.compose.foundation.lazy.InterfaceC2082c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import gy1.C31022a1;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: DestinationGalleryFiltersContainer.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oy1.b */
/* loaded from: classes18.dex */
public final class C58976b {

    /* renamed from: a */
    @NotNull
    public static final C58976b f234412a = new C58976b();

    /* renamed from: b */
    @NotNull
    public static Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> f234413b = C76975c.m241306c(1747826086, false, a.f234416d);

    /* renamed from: c */
    @NotNull
    public static Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> f234414c = C76975c.m241306c(-2042622595, false, b.f234417d);

    /* renamed from: d */
    @NotNull
    public static Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> f234415d = C76975c.m241306c(1241317693, false, c.f234418d);

    /* compiled from: DestinationGalleryFiltersContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy1.b$a */
    public static final class a implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f234416d = new a();

        /* renamed from: a */
        public final void m184598a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1747826086, i14, -1, "com.eg.shareduicomponents.destination.gallery.ComposableSingletons$DestinationGalleryFiltersContainerKt.lambda-1.<anonymous> (DestinationGalleryFiltersContainer.kt:137)");
            }
            C59018l1.m184654h(false, interfaceC3048a, 0, 1);
            C31022a1.m92525i(interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m184598a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DestinationGalleryFiltersContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy1.b$b */
    public static final class b implements Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final b f234417d = new b();

        /* renamed from: a */
        public final void m184599a(InterfaceC2082c items, int i14, InterfaceC3048a interfaceC3048a, int i15) {
            Intrinsics.checkNotNullParameter(items, "$this$items");
            if ((i15 & 129) == 128 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-2042622595, i15, -1, "com.eg.shareduicomponents.destination.gallery.ComposableSingletons$DestinationGalleryFiltersContainerKt.lambda-2.<anonymous> (DestinationGalleryFiltersContainer.kt:141)");
            }
            C58987d2.m184638g(interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function4
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
            m184599a(interfaceC2082c, num.intValue(), interfaceC3048a, num2.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: DestinationGalleryFiltersContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy1.b$c */
    public static final class c implements Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final c f234418d = new c();

        /* renamed from: a */
        public final void m184600a(InterfaceC2082c item, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(item, "$this$item");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1241317693, i14, -1, "com.eg.shareduicomponents.destination.gallery.ComposableSingletons$DestinationGalleryFiltersContainerKt.lambda-3.<anonymous> (DestinationGalleryFiltersContainer.kt:145)");
            }
            C59018l1.m184656j(interfaceC3048a, 0);
            C31022a1.m92525i(interfaceC3048a, 0);
            C58987d2.m184640i(interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2082c interfaceC2082c, InterfaceC3048a interfaceC3048a, Integer num) {
            m184600a(interfaceC2082c, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> m184595a() {
        return f234413b;
    }

    @NotNull
    /* renamed from: b */
    public final Function4<InterfaceC2082c, Integer, InterfaceC3048a, Integer, Unit> m184596b() {
        return f234414c;
    }

    @NotNull
    /* renamed from: c */
    public final Function3<InterfaceC2082c, InterfaceC3048a, Integer, Unit> m184597c() {
        return f234415d;
    }
}
