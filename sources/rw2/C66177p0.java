package rw2;

import android.content.Context;
import androidx.compose.foundation.ScrollKt;
import androidx.compose.foundation.ScrollState;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.material.C2809s0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.draw.C3089q;
import androidx.compose.p019ui.layout.C3297c0;
import androidx.compose.p019ui.layout.C3352y;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.p019ui.platform.C3448c1;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import androidx.constraintlayout.compose.AbstractC3653b0;
import androidx.constraintlayout.compose.C3660f;
import androidx.constraintlayout.compose.C3662g;
import androidx.constraintlayout.compose.C3673l0;
import androidx.constraintlayout.compose.C3679o0;
import androidx.constraintlayout.compose.C3685s;
import androidx.constraintlayout.compose.ConstraintLayoutKt;
import androidx.constraintlayout.compose.InterfaceC3661f0;
import androidx.constraintlayout.compose.InterfaceC3669j0;
import androidx.constraintlayout.compose.InterfaceC3676n;
import androidx.constraintlayout.compose.InterfaceC3681p0;
import androidx.constraintlayout.compose.InterfaceC3691y;
import com.expediagroup.egds.components.core.composables.C18436j;
import com.expediagroup.egds.components.core.composables.C18460t;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18516a;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import ge.EgdsExpando;
import io.ably.lib.transport.Defaults;
import ke.ClientSideAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53460k2;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C76914j;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.functions.Function4;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import ma3.C46540c;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import md3.EnumC52076d;
import na3.AbstractC53901a;
import nc3.EGDSExpandoListItem;
import org.jetbrains.annotations.NotNull;
import p307i2.C33529t;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p658v0.C76975c;
import p658v0.InterfaceC76973a;
import p659v1.C77028m;
import p659v1.InterfaceC77038w;
import pc3.EnumC59867a;
import re.IconFragment;
import re.UiGraphicFragment;
import rz2.C66903q;
import s72.C68036l;
import s72.C68042r;
import sb3.EGDSCardAttributes;
import sb3.EGDSCardContent;
import sb3.EnumC68177b;
import sb3.EnumC68178c;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import u90.TripsUIGraphicExpando;
import u90.TripsUIItineraryCarousel;
import u90.TripsUIItineraryExpandoSectionItem;
import u90.TripsUIItineraryExploreMoreItem;
import u90.TripsUIItinerarySavedItem;

/* compiled from: TripsUIItineraryExpandoSectionItemCard.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0003¢\u0006\u0004\b\t\u0010\n\u001a\u0017\u0010\r\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0003¢\u0006\u0004\b\r\u0010\u000e\u001a\u000f\u0010\u0010\u001a\u00020\u000fH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\"\u0018\u0010\u0015\u001a\u00020\u0012*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0013\u0010\u0014\"\u001a\u0010\u0019\u001a\u0004\u0018\u00010\u000b*\u00020\u00168BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018\"\u001a\u0010\u001d\u001a\u0004\u0018\u00010\u001a*\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001b\u0010\u001c\"\u0018\u0010!\u001a\u00020\u001e*\u00020\u00078BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 \"\u001a\u0010%\u001a\u0004\u0018\u00010\"*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b#\u0010$\"\u001a\u0010'\u001a\u0004\u0018\u00010\"*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b&\u0010$¨\u0006)²\u0006\u000e\u0010(\u001a\u00020\u00128\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lu90/w3;", "tripsUIItineraryExpandoSectionItem", "Landroidx/compose/ui/Modifier;", "modifier", "", "l", "(Lu90/w3;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lu90/t0;", "tripsUIGraphicExpando", "j", "(Lu90/t0;Landroidx/compose/runtime/a;I)V", "Lu90/o3;", "tripsUIItineraryCarousel", "h", "(Lu90/o3;Landroidx/compose/runtime/a;I)V", "Landroidx/constraintlayout/compose/n;", Defaults.ABLY_VERSION_PARAM, "()Landroidx/constraintlayout/compose/n;", "", "A", "(Lu90/w3;)Z", "expanded", "Lu90/w3$a;", "t", "(Lu90/w3$a;)Lu90/o3;", "carousel", "Lre/kx;", "B", "(Lu90/t0;)Lre/kx;", IconElement.JSON_PROPERTY_ICON, "", "C", "(Lu90/t0;)Ljava/lang/String;", PillElement.JSON_PROPERTY_LABEL, "Lke/l;", "z", "(Lu90/w3;)Lke/l;", "expandAnalytics", "u", "collapseAnalytics", "expand", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rw2.p0 */
/* loaded from: classes2.dex */
public final class C66177p0 {

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rw2.p0$a */
    public static final class a extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f265664d;

        /* renamed from: e */
        public final /* synthetic */ C3673l0 f265665e;

        /* renamed from: f */
        public final /* synthetic */ Function2 f265666f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(C3673l0 c3673l0, Function2 function2, int i14) {
            super(2);
            this.f265665e = c3673l0;
            this.f265666f = function2;
            this.f265664d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
            } else {
                this.f265665e.m15715g(interfaceC3048a, 8);
                this.f265666f.invoke(interfaceC3048a, Integer.valueOf((this.f265664d >> 18) & 14));
            }
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rw2.p0$b */
    public static final class b extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f265667d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(C3673l0 c3673l0) {
            super(1);
            this.f265667d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f265667d);
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rw2.p0$c */
    public static final class c extends Lambda implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ int f265668d;

        /* renamed from: e */
        public final /* synthetic */ C3673l0 f265669e;

        /* renamed from: f */
        public final /* synthetic */ Function2 f265670f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public c(C3673l0 c3673l0, Function2 function2, int i14) {
            super(2);
            this.f265669e = c3673l0;
            this.f265670f = function2;
            this.f265668d = i14;
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            invoke(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }

        public final void invoke(InterfaceC3048a interfaceC3048a, int i14) {
            if (((i14 & 11) ^ 2) == 0 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
            } else {
                this.f265669e.m15715g(interfaceC3048a, 8);
                this.f265670f.invoke(interfaceC3048a, Integer.valueOf((this.f265668d >> 18) & 14));
            }
        }
    }

    /* compiled from: ConstraintLayout.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rw2.p0$d */
    public static final class d extends Lambda implements Function1<InterfaceC77038w, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C3673l0 f265671d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C3673l0 c3673l0) {
            super(1);
            this.f265671d = c3673l0;
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC77038w interfaceC77038w) {
            invoke2(interfaceC77038w);
            return Unit.f159932a;
        }

        /* renamed from: invoke, reason: avoid collision after fix types in other method */
        public final void invoke2(@NotNull InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            C3679o0.m15752a(semantics, this.f265671d);
        }
    }

    /* compiled from: TripsUIItineraryExpandoSectionItemCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: rw2.p0$e */
    public static final class e implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsUIItineraryCarousel f265672d;

        /* compiled from: TripsUIItineraryExpandoSectionItemCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        @SourceDebugExtension
        /* renamed from: rw2.p0$e$a */
        public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ TripsUIItineraryCarousel f265673d;

            /* compiled from: TripsUIItineraryExpandoSectionItemCard.kt */
            @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
            /* renamed from: rw2.p0$e$a$a, reason: collision with other inner class name */
            public static final class C90104a implements Function4<InterfaceC2021k, Integer, InterfaceC3048a, Integer, Unit> {

                /* renamed from: d */
                public final /* synthetic */ TripsUIItineraryCarousel f265674d;

                public C90104a(TripsUIItineraryCarousel tripsUIItineraryCarousel) {
                    this.f265674d = tripsUIItineraryCarousel;
                }

                /* renamed from: a */
                public final void m207548a(InterfaceC2021k EGDSCarousel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
                    InterfaceC3048a interfaceC3048a2;
                    Intrinsics.checkNotNullParameter(EGDSCarousel, "$this$EGDSCarousel");
                    if ((i15 & 48) == 0) {
                        i15 |= interfaceC3048a.mo12283y(i14) ? 32 : 16;
                    }
                    if ((i15 & 145) == 144 && interfaceC3048a.mo12229d()) {
                        interfaceC3048a.mo12256p();
                        return;
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12472S(-2055666967, i15, -1, "com.eg.shareduicomponents.trips.tripItinerary.savedItemSection.TripsUIItineraryExpandoContent.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (TripsUIItineraryExpandoSectionItemCard.kt:174)");
                    }
                    TripsUIItinerarySavedItem tripsUIItinerarySavedItem = this.f265674d.m235778c().get(i14).getTripsUIItineraryCarouselItem().getTripsUIItinerarySavedItem();
                    TripsUIItineraryExploreMoreItem tripsUIItineraryExploreMoreItem = this.f265674d.m235778c().get(i14).getTripsUIItineraryCarouselItem().getTripsUIItineraryExploreMoreItem();
                    interfaceC3048a.mo12271u(1484679116);
                    if (tripsUIItinerarySavedItem != null) {
                        interfaceC3048a2 = interfaceC3048a;
                        C66161h0.m207471R(tripsUIItinerarySavedItem, null, null, interfaceC3048a2, 0, 6);
                    } else {
                        interfaceC3048a2 = interfaceC3048a;
                    }
                    interfaceC3048a2.mo12262r();
                    if (tripsUIItineraryExploreMoreItem != null) {
                        C66160h.m207439h(tripsUIItineraryExploreMoreItem, interfaceC3048a2, 0);
                    }
                    if (C3049b.m12463J()) {
                        C3049b.m12471R();
                    }
                }

                @Override // kotlin.jvm.functions.Function4
                public /* bridge */ /* synthetic */ Unit invoke(InterfaceC2021k interfaceC2021k, Integer num, InterfaceC3048a interfaceC3048a, Integer num2) {
                    m207548a(interfaceC2021k, num.intValue(), interfaceC3048a, num2.intValue());
                    return Unit.f159932a;
                }
            }

            public a(TripsUIItineraryCarousel tripsUIItineraryCarousel) {
                this.f265673d = tripsUIItineraryCarousel;
            }

            /* renamed from: a */
            public final void m207547a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(-495126500, i14, -1, "com.eg.shareduicomponents.trips.tripItinerary.savedItemSection.TripsUIItineraryExpandoContent.<anonymous>.<anonymous>.<anonymous> (TripsUIItineraryExpandoSectionItemCard.kt:163)");
                }
                TripsUIItineraryCarousel tripsUIItineraryCarousel = this.f265673d;
                Modifier.Companion companion = Modifier.INSTANCE;
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, companion);
                InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
                if (interfaceC3048a.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048a.mo12250n();
                if (interfaceC3048a.getInserting()) {
                    interfaceC3048a.mo12213V(function0M14357a);
                } else {
                    interfaceC3048a.mo12241j();
                }
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                C2044s c2044s = C2044s.f10280a;
                ScrollState scrollStateM6664c = ScrollKt.m6664c(0, interfaceC3048a, 0, 1);
                int size = tripsUIItineraryCarousel.m235778c().size();
                C18518c c18518c = C18518c.f60317a;
                int i15 = C18518c.f60318b;
                C46540c.m146578c(size, scrollStateM6664c, C1998d1.m7348k(companion, c18518c.m48112A5(interfaceC3048a, i15)), false, null, new AbstractC53901a.a(c18518c.m48112A5(interfaceC3048a, i15), null), null, null, null, C76975c.m241308e(-2055666967, true, new C90104a(tripsUIItineraryCarousel), interfaceC3048a, 54), interfaceC3048a, (AbstractC53901a.a.f216054e << 15) | 805306368, 472);
                interfaceC3048a.mo12244l();
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m207547a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public e(TripsUIItineraryCarousel tripsUIItineraryCarousel) {
            this.f265672d = tripsUIItineraryCarousel;
        }

        /* renamed from: a */
        public final void m207546a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1257638771, i14, -1, "com.eg.shareduicomponents.trips.tripItinerary.savedItemSection.TripsUIItineraryExpandoContent.<anonymous> (TripsUIItineraryExpandoSectionItemCard.kt:146)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM14165b = C3352y.m14165b(companion, "TripsUIExpandoSection");
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM7573h = C2043r1.m7573h(C1998d1.m7352o(modifierM14165b, c18518c.m48144E5(interfaceC3048a, i15), 0.0f, 0.0f, 0.0f, 14, null), 0.0f, 1, null);
            TripsUIItineraryCarousel tripsUIItineraryCarousel = this.f265672d;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7573h);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048a.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048a.mo12250n();
            if (interfaceC3048a.getInserting()) {
                interfaceC3048a.mo12213V(function0M14357a);
            } else {
                interfaceC3048a.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048a);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C18436j.m46018h(new EGDSCardAttributes(new EGDSCardContent(false, null, C76975c.m241308e(-495126500, true, new a(tripsUIItineraryCarousel), interfaceC3048a, 54), 2, null), EnumC68177b.f272714f, null, null, EnumC68178c.f272727d, false, false, 108, null), C3519q2.m15206a(C2043r1.m7573h(C2043r1.m7561E(companion, null, false, 3, null), 0.0f, 1, null), "TripsUIItineraryExpandoContentCard"), null, interfaceC3048a, EGDSCardAttributes.f272704i | 48, 4);
            interfaceC3048a.mo12244l();
            C2809s0.m11172a(C3519q2.m15206a(C2043r1.m7557A(C1998d1.m7352o(C3352y.m14165b(companion, "TripItineraryTimelineLine"), c18518c.m48112A5(interfaceC3048a, i15), 0.0f, 0.0f, 0.0f, 14, null), c18518c.m48396k4(interfaceC3048a, i15)), "TripItineraryTimelineLine"), C18516a.f60310a.m47042Ll(interfaceC3048a, C18516a.f60311b), 0.0f, 0.0f, interfaceC3048a, 0, 12);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m207546a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TripsUIItineraryExpandoSectionItemCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rw2.p0$f */
    public static final class f implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsUIItineraryExpandoSectionItem f265675d;

        public f(TripsUIItineraryExpandoSectionItem tripsUIItineraryExpandoSectionItem) {
            this.f265675d = tripsUIItineraryExpandoSectionItem;
        }

        /* renamed from: a */
        public final void m207549a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(33003118, i14, -1, "com.eg.shareduicomponents.trips.tripItinerary.savedItemSection.TripsUIItineraryExpandoSectionItemCard.<anonymous>.<anonymous> (TripsUIItineraryExpandoSectionItemCard.kt:67)");
            }
            C66177p0.m207529j(this.f265675d.getExpando().getTripsUIGraphicExpando(), interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m207549a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TripsUIItineraryExpandoSectionItemCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: rw2.p0$g */
    public static final class g implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsUIItineraryExpandoSectionItem f265676d;

        public g(TripsUIItineraryExpandoSectionItem tripsUIItineraryExpandoSectionItem) {
            this.f265676d = tripsUIItineraryExpandoSectionItem;
        }

        /* renamed from: a */
        public final void m207550a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(377566477, i14, -1, "com.eg.shareduicomponents.trips.tripItinerary.savedItemSection.TripsUIItineraryExpandoSectionItemCard.<anonymous>.<anonymous> (TripsUIItineraryExpandoSectionItemCard.kt:72)");
            }
            TripsUIItineraryCarousel tripsUIItineraryCarouselM207539t = C66177p0.m207539t(this.f265676d.getContent());
            if (tripsUIItineraryCarouselM207539t != null) {
                C66177p0.m207527h(tripsUIItineraryCarouselM207539t, interfaceC3048a, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m207550a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final boolean m207517A(TripsUIItineraryExpandoSectionItem tripsUIItineraryExpandoSectionItem) {
        return tripsUIItineraryExpandoSectionItem.getExpando().getTripsUIGraphicExpando().getExpando().getEgdsExpando().getExpanded();
    }

    /* renamed from: B */
    public static final IconFragment m207518B(TripsUIGraphicExpando tripsUIGraphicExpando) {
        UiGraphicFragment.OnIcon onIcon = tripsUIGraphicExpando.getGraphic().getUiGraphicFragment().getOnIcon();
        if (onIcon != null) {
            return onIcon.getIconFragment();
        }
        return null;
    }

    /* renamed from: C */
    public static final String m207519C(TripsUIGraphicExpando tripsUIGraphicExpando) {
        return tripsUIGraphicExpando.getExpando().getEgdsExpando().getExpandedLabel();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* renamed from: h */
    public static final void m207527h(final TripsUIItineraryCarousel tripsUIItineraryCarousel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-22039507);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIItineraryCarousel) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-22039507, i15, -1, "com.eg.shareduicomponents.trips.tripItinerary.savedItemSection.TripsUIItineraryExpandoContent (TripsUIItineraryExpandoSectionItemCard.kt:138)");
            }
            InterfaceC3676n interfaceC3676nM207541v = m207541v();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(companion, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null), "TripItinerarySectionCard");
            InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(1257638771, true, new e(tripsUIItineraryCarousel), interfaceC3048aMo12172C, 54);
            interfaceC3048aMo12172C.mo12197N(-270262697);
            C76914j.m240974n(0, 0, null, 7, null);
            interfaceC3048aMo12172C.mo12197N(-270260906);
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = C53513x2.m167685f(0L, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12221Z();
            InterfaceC53449i1<Long> interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12197N(-3687241);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = new C3673l0();
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12221Z();
            C3673l0 c3673l0 = (C3673l0) objMo12199O2;
            InterfaceC3321k0 interfaceC3321k0M15573i = ConstraintLayoutKt.m15573i(257, interfaceC53449i1, interfaceC3676nM207541v, c3673l0, interfaceC3048aMo12172C, 4144);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (interfaceC3676nM207541v instanceof AbstractC3653b0) {
                ((AbstractC3653b0) interfaceC3676nM207541v).m15621j(interfaceC53449i1);
            }
            c3673l0.m15711c(interfaceC3676nM207541v instanceof InterfaceC3669j0 ? (InterfaceC3669j0) interfaceC3676nM207541v : null);
            float forcedScaleFactor = c3673l0.getForcedScaleFactor();
            if (Float.isNaN(forcedScaleFactor)) {
                interfaceC3048aMo12172C.mo12197N(-270259702);
                C3297c0.m13978a(C77028m.m241498f(modifierM15206a, false, new d(c3673l0), 1, null), C76975c.m241305b(interfaceC3048aMo12172C, -819901122, true, new a(c3673l0, interfaceC76973aM241308e, 1572864)), interfaceC3321k0M15573i, interfaceC3048aMo12172C, 48, 0);
                interfaceC3048aMo12172C.mo12221Z();
            } else {
                interfaceC3048aMo12172C.mo12197N(-270260292);
                Modifier modifierM12869a = C3089q.m12869a(modifierM15206a, c3673l0.getForcedScaleFactor());
                interfaceC3048aMo12172C.mo12197N(-1990474327);
                InterfaceC3321k0 interfaceC3321k0M7209j = BoxKt.m7209j(InterfaceC3070c.INSTANCE.m12812o(), false, interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12197N(1376089335);
                InterfaceC42755d interfaceC42755d = (InterfaceC42755d) interfaceC3048aMo12172C.mo12231e(C3448c1.m14926g());
                EnumC42771t enumC42771t = (EnumC42771t) interfaceC3048aMo12172C.mo12231e(C3448c1.m14932m());
                InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
                Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
                Function3<C53460k2<InterfaceC3377c>, InterfaceC3048a, Integer, Unit> function3M13980c = C3297c0.m13980c(companion);
                if (interfaceC3048aMo12172C.mo12178E() == null) {
                    C53447i.m167447c();
                }
                interfaceC3048aMo12172C.mo12250n();
                if (interfaceC3048aMo12172C.getInserting()) {
                    interfaceC3048aMo12172C.mo12213V(function0M14357a);
                } else {
                    interfaceC3048aMo12172C.mo12241j();
                }
                interfaceC3048aMo12172C.mo12211U();
                InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7209j, companion3.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC42755d, companion3.m14359c());
                C53451i3.m167457c(interfaceC3048aM167455a, enumC42771t, companion3.m14360d());
                interfaceC3048aMo12172C.mo12280x();
                function3M13980c.invoke(C53460k2.m167471a(C53460k2.m167472b(interfaceC3048aMo12172C)), interfaceC3048aMo12172C, 0);
                interfaceC3048aMo12172C.mo12197N(2058660585);
                interfaceC3048aMo12172C.mo12197N(-1253629305);
                C2024l c2024l = C2024l.f10204a;
                C3297c0.m13978a(C77028m.m241498f(modifierM12869a, false, new b(c3673l0), 1, null), C76975c.m241305b(interfaceC3048aMo12172C, -819900598, true, new c(c3673l0, interfaceC76973aM241308e, 1572864)), interfaceC3321k0M15573i, interfaceC3048aMo12172C, 48, 0);
                c3673l0.m15716h(c2024l, forcedScaleFactor, interfaceC3048aMo12172C, 518);
                interfaceC3048aMo12172C.mo12221Z();
                interfaceC3048aMo12172C.mo12221Z();
                interfaceC3048aMo12172C.mo12244l();
                interfaceC3048aMo12172C.mo12221Z();
                interfaceC3048aMo12172C.mo12221Z();
                interfaceC3048aMo12172C.mo12221Z();
            }
            interfaceC3048aMo12172C.mo12221Z();
            interfaceC3048aMo12172C.mo12221Z();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rw2.n0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C66177p0.m207528i(tripsUIItineraryCarousel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m207528i(TripsUIItineraryCarousel tripsUIItineraryCarousel, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m207527h(tripsUIItineraryCarousel, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m207529j(final TripsUIGraphicExpando tripsUIGraphicExpando, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-876560879);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsUIGraphicExpando) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-876560879, i15, -1, "com.eg.shareduicomponents.trips.tripItinerary.savedItemSection.TripsUIItineraryExpandoHeader (TripsUIItineraryExpandoSectionItemCard.kt:99)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            IconFragment iconFragment = null;
            Modifier modifierM15206a = C3519q2.m15206a(C2043r1.m7573h(companion, 0.0f, 1, null), "TripsUIItineraryExpandoHeader");
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(C2008g.f10113a.m7426g(), InterfaceC3070c.INSTANCE.m12806i(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
            InterfaceC3377c.Companion companion2 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion2.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7537b, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            IconFragment iconFragmentM207518B = m207518B(tripsUIGraphicExpando);
            interfaceC3048aMo12172C.mo12271u(-1123739396);
            if (iconFragmentM207518B != null) {
                C18470y.m46500a(C68036l.m213517a((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), iconFragmentM207518B.getToken()), EnumC59867a.f237977h, C3519q2.m15206a(companion, "TripItineraryExpandoIcon"), iconFragmentM207518B.getDescription(), Integer.valueOf(EnumC52075c.f208134e.getColor()), interfaceC3048aMo12172C, 432, 0);
                iconFragment = iconFragmentM207518B;
            }
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1123740171);
            if (iconFragment == null) {
                BoxKt.m7200a(C2043r1.m7587v(companion, C18518c.f60317a.m48247R4(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(m207519C(tripsUIGraphicExpando), new AbstractC52073a.c(EnumC52076d.f208149f, EnumC52075c.f208135f, 0, null, 12, null), C1998d1.m7352o(C3519q2.m15206a(companion, "TripItineraryExpandoTitle"), C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b), 0.0f, 0.0f, 0.0f, 14, null), C33529t.INSTANCE.m99605c(), 0, null, interfaceC3048aMo12172C, (AbstractC52073a.c.f208127f << 3) | 3072, 48);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rw2.m0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C66177p0.m207530k(tripsUIGraphicExpando, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m207530k(TripsUIGraphicExpando tripsUIGraphicExpando, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m207529j(tripsUIGraphicExpando, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final void m207531l(@NotNull final TripsUIItineraryExpandoSectionItem tripsUIItineraryExpandoSectionItem, final Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Intrinsics.checkNotNullParameter(tripsUIItineraryExpandoSectionItem, "tripsUIItineraryExpandoSectionItem");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1561404426);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12203Q(tripsUIItineraryExpandoSectionItem) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        int i17 = i15 & 2;
        if (i17 != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12268t(modifier) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (i17 != 0) {
                modifier = Modifier.INSTANCE;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1561404426, i16, -1, "com.eg.shareduicomponents.trips.tripItinerary.savedItemSection.TripsUIItineraryExpandoSectionItemCard (TripsUIItineraryExpandoSectionItemCard.kt:54)");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifier);
            InterfaceC3377c.Companion companion = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2024l c2024l = C2024l.f10204a;
            interfaceC3048aMo12172C.mo12271u(-1531867598);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion2 = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion2.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.valueOf(m207517A(tripsUIItineraryExpandoSectionItem)), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            boolean zM207532m = m207532m(interfaceC53449i1);
            InterfaceC76973a interfaceC76973aM241308e = C76975c.m241308e(33003118, true, new f(tripsUIItineraryExpandoSectionItem), interfaceC3048aMo12172C, 54);
            InterfaceC76973a interfaceC76973aM241308e2 = C76975c.m241308e(377566477, true, new g(tripsUIItineraryExpandoSectionItem), interfaceC3048aMo12172C, 54);
            interfaceC3048aMo12172C.mo12271u(-1531844167);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(tripsUIItineraryExpandoSectionItem);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O2 == companion2.m12453a()) {
                objMo12199O2 = new Function1() { // from class: rw2.k0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C66177p0.m207534o(tracking, tripsUIItineraryExpandoSectionItem, interfaceC53449i1, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18460t.m46397a(C41062e.m123518e(new EGDSExpandoListItem(interfaceC76973aM241308e, interfaceC76973aM241308e2, zM207532m, (Function1) objMo12199O2)), C3519q2.m15206a(C3352y.m14165b(Modifier.INSTANCE, "TripItineraryExpandoSectionItem"), "TripItineraryExpandoSectionItem"), false, false, false, interfaceC3048aMo12172C, 3504, 16);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: rw2.l0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C66177p0.m207535p(tripsUIItineraryExpandoSectionItem, modifier, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: m */
    public static final boolean m207532m(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: n */
    public static final void m207533n(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: o */
    public static final Unit m207534o(InterfaceC74590v interfaceC74590v, TripsUIItineraryExpandoSectionItem tripsUIItineraryExpandoSectionItem, InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        if (m207532m(interfaceC53449i1)) {
            C68042r.m213549l(interfaceC74590v, m207540u(tripsUIItineraryExpandoSectionItem));
        } else {
            C68042r.m213549l(interfaceC74590v, m207545z(tripsUIItineraryExpandoSectionItem));
        }
        m207533n(interfaceC53449i1, !m207532m(interfaceC53449i1));
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m207535p(TripsUIItineraryExpandoSectionItem tripsUIItineraryExpandoSectionItem, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m207531l(tripsUIItineraryExpandoSectionItem, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final TripsUIItineraryCarousel m207539t(TripsUIItineraryExpandoSectionItem.Content content) {
        return content.getTripsUIItineraryExpandoContent().getTripsUIItineraryCarousel();
    }

    /* renamed from: u */
    public static final ClientSideAnalytics m207540u(TripsUIItineraryExpandoSectionItem tripsUIItineraryExpandoSectionItem) {
        EgdsExpando.CollapseAnalytics collapseAnalytics = tripsUIItineraryExpandoSectionItem.getExpando().getTripsUIGraphicExpando().getExpando().getEgdsExpando().getCollapseAnalytics();
        if (collapseAnalytics != null) {
            return collapseAnalytics.getClientSideAnalytics();
        }
        return null;
    }

    /* renamed from: v */
    public static final InterfaceC3676n m207541v() {
        return ConstraintLayoutKt.m15565a(new Function1() { // from class: rw2.o0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C66177p0.m207542w((C3685s) obj);
            }
        });
    }

    /* renamed from: w */
    public static final Unit m207542w(C3685s ConstraintSet) {
        Intrinsics.checkNotNullParameter(ConstraintSet, "$this$ConstraintSet");
        C3662g c3662gM15778p = ConstraintSet.m15778p("TripItineraryTimelineLine");
        final C3662g c3662gM15778p2 = ConstraintSet.m15778p("TripsUIExpandoSection");
        ConstraintSet.m15777o(c3662gM15778p, new Function1() { // from class: rw2.i0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C66177p0.m207543x(c3662gM15778p2, (C3660f) obj);
            }
        });
        ConstraintSet.m15777o(c3662gM15778p2, new Function1() { // from class: rw2.j0
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C66177p0.m207544y((C3660f) obj);
            }
        });
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m207543x(C3662g c3662g, C3660f constrain) {
        Intrinsics.checkNotNullParameter(constrain, "$this$constrain");
        InterfaceC3661f0.a.m15662a(constrain.getTop(), c3662g.getTop(), 0.0f, 0.0f, 6, null);
        InterfaceC3661f0.a.m15662a(constrain.getBottom(), c3662g.getBottom(), 0.0f, 0.0f, 6, null);
        InterfaceC3681p0.a.m15753a(constrain.getStart(), constrain.getParent().getStart(), 0.0f, 0.0f, 6, null);
        InterfaceC3681p0.a.m15753a(constrain.getEnd(), c3662g.getStart(), 0.0f, 0.0f, 6, null);
        constrain.m15652s(InterfaceC3691y.INSTANCE.m15785a());
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m207544y(C3660f constrain) {
        Intrinsics.checkNotNullParameter(constrain, "$this$constrain");
        InterfaceC3661f0.a.m15662a(constrain.getTop(), constrain.getParent().getTop(), 0.0f, 0.0f, 6, null);
        InterfaceC3661f0.a.m15662a(constrain.getBottom(), constrain.getParent().getBottom(), 0.0f, 0.0f, 6, null);
        InterfaceC3681p0.a.m15753a(constrain.getEnd(), constrain.getParent().getEnd(), 0.0f, 0.0f, 6, null);
        constrain.m15655v(InterfaceC3691y.INSTANCE.m15785a());
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final ClientSideAnalytics m207545z(TripsUIItineraryExpandoSectionItem tripsUIItineraryExpandoSectionItem) {
        EgdsExpando.ExpandAnalytics expandAnalytics = tripsUIItineraryExpandoSectionItem.getExpando().getTripsUIGraphicExpando().getExpando().getEgdsExpando().getExpandAnalytics();
        if (expandAnalytics != null) {
            return expandAnalytics.getClientSideAnalytics();
        }
        return null;
    }
}
