package wd2;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;

/* compiled from: LodgingPropertyListingCompactCard.kt */
@Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wd2.a */
/* loaded from: classes19.dex */
public final class C79177a {

    /* renamed from: a */
    @NotNull
    public static final C79177a f326154a = new C79177a();

    /* renamed from: b */
    @NotNull
    public static Function3<Modifier, InterfaceC3048a, Integer, Unit> f326155b = C76975c.m241306c(616560083, false, a.f326157d);

    /* renamed from: c */
    @NotNull
    public static Function3<Modifier, InterfaceC3048a, Integer, Unit> f326156c = C76975c.m241306c(983876334, false, b.f326158d);

    /* compiled from: LodgingPropertyListingCompactCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wd2.a$a */
    public static final class a implements Function3<Modifier, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final a f326157d = new a();

        /* renamed from: a */
        public final void m249598a(Modifier it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(616560083, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.ComposableSingletons$LodgingPropertyListingCompactCardKt.lambda-1.<anonymous> (LodgingPropertyListingCompactCard.kt:717)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            m249598a(modifier, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: LodgingPropertyListingCompactCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: wd2.a$b */
    public static final class b implements Function3<Modifier, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public static final b f326158d = new b();

        /* renamed from: a */
        public final void m249599a(Modifier it, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(it, "it");
            if ((i14 & 17) == 16 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(983876334, i14, -1, "com.eg.shareduicomponents.lodging.propertyListing.listing.internal.container.ComposableSingletons$LodgingPropertyListingCompactCardKt.lambda-2.<anonymous> (LodgingPropertyListingCompactCard.kt:1041)");
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(Modifier modifier, InterfaceC3048a interfaceC3048a, Integer num) {
            m249599a(modifier, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    @NotNull
    /* renamed from: a */
    public final Function3<Modifier, InterfaceC3048a, Integer, Unit> m249596a() {
        return f326155b;
    }

    @NotNull
    /* renamed from: b */
    public final Function3<Modifier, InterfaceC3048a, Integer, Unit> m249597b() {
        return f326156c;
    }
}
