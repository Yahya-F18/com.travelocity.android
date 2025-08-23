package ee2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: PBPackageSearchEntryCard.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ee2.a */
/* loaded from: classes19.dex */
public final class C24637a {

    /* renamed from: a */
    @NotNull
    public static final C24637a f87965a = new C24637a();

    /* renamed from: b */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f87966b = C76975c.m241306c(1843842990, false, a.f87968d);

    /* renamed from: c */
    @NotNull
    public static Function3<Throwable, InterfaceC3048a, Integer, Unit> f87967c = C76975c.m241306c(1864406896, false, b.f87969d);

    /* compiled from: PBPackageSearchEntryCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ee2.a$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f87968d = new a();

        /* renamed from: a */
        public final void m72858a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1843842990, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.prebundle.ComposableSingletons$PBPackageSearchEntryCardKt.lambda-1.<anonymous> (PBPackageSearchEntryCard.kt:25)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m72858a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: PBPackageSearchEntryCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ee2.a$b */
    public static final class b implements Function3<Throwable, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final b f87969d = new b();

        /* renamed from: a */
        public final void m72859a(Throwable it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if (C3049b.m12463J()) {
                C3049b.m12472S(1864406896, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.prebundle.ComposableSingletons$PBPackageSearchEntryCardKt.lambda-2.<anonymous> (PBPackageSearchEntryCard.kt:26)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Throwable th4, InterfaceC3048a interfaceC3048a, Integer num) {
            m72859a(th4, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m72856a() {
        return f87966b;
    }

    @NotNull
    /* renamed from: b */
    public final Function3<Throwable, InterfaceC3048a, Integer, Unit> m72857b() {
        return f87967c;
    }
}
