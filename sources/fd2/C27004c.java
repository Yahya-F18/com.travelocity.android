package fd2;

import a02.C0066s;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import md0.nh0;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: LodgingPropertiesCarousel.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: fd2.c */
/* loaded from: classes19.dex */
public final class C27004c {

    /* renamed from: a */
    @NotNull
    public static final C27004c f99006a = new C27004c();

    /* renamed from: b */
    @NotNull
    public static Function2<InterfaceC3048a, Integer, Unit> f99007b = C76975c.m241306c(-551257797, false, a.f99008d);

    /* compiled from: LodgingPropertiesCarousel.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: fd2.c$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f99008d = new a();

        /* renamed from: a */
        public final void m80198a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-551257797, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.carousel.ComposableSingletons$LodgingPropertiesCarouselKt.lambda-1.<anonymous> (LodgingPropertiesCarousel.kt:265)");
            }
            C0066s.m193b(nh0.f196374h, interfaceC3048a, 6);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m80198a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function2<InterfaceC3048a, Integer, Unit> m80197a() {
        return f99007b;
    }
}
