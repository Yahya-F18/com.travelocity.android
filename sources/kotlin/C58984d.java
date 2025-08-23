package kotlin;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: QueryComponents_DestinationGalleryFiltersContainer.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oy1.d */
/* loaded from: classes18.dex */
public final class C58984d {

    /* renamed from: a */
    @NotNull
    public static final C58984d f234442a = new C58984d();

    /* renamed from: b */
    @NotNull
    public static Function3<Throwable, InterfaceC3048a, Integer, Unit> f234443b = C76975c.m241306c(1245806547, false, a.f234445d);

    /* renamed from: c */
    @NotNull
    public static Function3<Throwable, InterfaceC3048a, Integer, Unit> f234444c = C76975c.m241306c(-1451480360, false, b.f234446d);

    /* compiled from: QueryComponents_DestinationGalleryFiltersContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy1.d$a */
    public static final class a implements Function3<Throwable, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f234445d = new a();

        /* renamed from: a */
        public final void m184605a(Throwable it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(1245806547, i14, -1, "com.eg.shareduicomponents.destination.gallery.ComposableSingletons$QueryComponents_DestinationGalleryFiltersContainerKt.lambda-1.<anonymous> (QueryComponents_DestinationGalleryFiltersContainer.kt:45)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, InterfaceC3048a interfaceC3048a, Integer num) {
            m184605a(th4, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: QueryComponents_DestinationGalleryFiltersContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: oy1.d$b */
    public static final class b implements Function3<Throwable, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final b f234446d = new b();

        /* renamed from: a */
        public final void m184606a(Throwable it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1451480360, i14, -1, "com.eg.shareduicomponents.destination.gallery.ComposableSingletons$QueryComponents_DestinationGalleryFiltersContainerKt.lambda-2.<anonymous> (QueryComponents_DestinationGalleryFiltersContainer.kt:136)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, InterfaceC3048a interfaceC3048a, Integer num) {
            m184606a(th4, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function3<Throwable, InterfaceC3048a, Integer, Unit> m184604a() {
        return f234443b;
    }
}
