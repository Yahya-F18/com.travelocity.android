package pw2;

import a03.C0083j;
import android.content.Context;
import android.content.res.Resources;
import androidx.compose.animation.InterfaceC1813g;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.material.C2749h3;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.p063eg.shareduicomponents.common.composable.C9068b;
import com.p063eg.shareduicomponents.trips.C9483R;
import ev2.C25776b;
import iz2.InterfaceC35841c;
import java.util.Iterator;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import p658v0.C76975c;
import pw2.C61508z1;
import tv2.AbstractC74249l0;
import tv2.AbstractC74267u0;
import tv2.C74238g;
import tv2.C74240h;
import tv2.C74264t;
import tv2.C74266u;
import tv2.C74268v;
import u90.TripsUIItineraryFailureResponse;
import u90.TripsUIItinerarySuccessResponse;
import vj0.InterfaceC77835d;
import vu2.InterfaceC78415a;
import wt2.InterfaceC80868c;

/* compiled from: TripItinerarySheet.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a;\u0010\b\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u00022\u0014\b\u0002\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00030\u0005H\u0007¢\u0006\u0004\b\b\u0010\t\u001aK\u0010\u0016\u001a\u00020\u00032\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000f\u001a\u00020\u000e2\b\b\u0002\u0010\u0011\u001a\u00020\u00102\u0012\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u00130\u0012H\u0007¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u001f\u0010\u001b\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u000e2\u0006\u0010\u001a\u001a\u00020\u0019H\u0007¢\u0006\u0004\b\u001b\u0010\u001c\u001a\u0017\u0010 \u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e*\u00020\u001d¢\u0006\u0004\b \u0010!\u001a?\u0010'\u001a\u00020\u00032\u0006\u0010\u0018\u001a\u00020\u000e2\u0012\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\"\u0012\u0004\u0012\u00020#0\u00052\u0012\u0010&\u001a\u000e\u0012\u0004\u0012\u00020%\u0012\u0004\u0012\u00020#0\u0005H\u0003¢\u0006\u0004\b'\u0010(¨\u0006,²\u0006\f\u0010)\u001a\u00020\u000e8\nX\u008a\u0084\u0002²\u0006\u0010\u0010+\u001a\u0004\u0018\u00010*8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "tripId", "Lkotlin/Function0;", "", "onBackClickAction", "Lkotlin/Function1;", "Lwt2/c;", "navAction", "g", "(Ljava/lang/String;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Landroidx/compose/ui/Modifier;", "modifier", "", "isFullScreen", "Liz2/c;", "forceRefresh", "Landroidx/compose/material/h3;", "snackBarHostState", "Ln0/d3;", "Luz2/d;", "Ls90/a$b;", "state", "j", "(Landroidx/compose/ui/Modifier;ZLiz2/c;Landroidx/compose/material/h3;Ln0/d3;Landroidx/compose/runtime/a;II)V", "refreshDataAction", "La03/j;", "mutationsViewModel", "r", "(Liz2/c;La03/j;Landroidx/compose/runtime/a;I)V", "Landroid/content/Context;", "", "Lpw2/h1;", "t", "(Landroid/content/Context;)Ljava/util/List;", "Lpw2/e;", "Lvu2/a;", "refreshRemoveMutationFactory", "Ltv2/u0;", "saveUnsaveMutationFactory", "o", "(Liz2/c;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "currentOnRefresh", "Lu90/c6;", "latestSuccessResponse", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pw2.z1 */
/* loaded from: classes2.dex */
public final class C61508z1 {

    /* compiled from: TripItinerarySheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: pw2.z1$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function0<Unit> f244560d;

        /* renamed from: e */
        public final /* synthetic */ String f244561e;

        public a(Function0<Unit> function0, String str) {
            this.f244560d = function0;
            this.f244561e = str;
        }

        /* renamed from: a */
        public final void m192088a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1347787275, i14, -1, "com.eg.shareduicomponents.trips.tripItinerary.TripItinerarySheet.<anonymous> (TripItinerarySheet.kt:120)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7571f = C2043r1.m7571f(companion, 0.0f, 1, null);
            Function0<Unit> function0 = this.f244560d;
            String str = this.f244561e;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048a, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048a, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048a.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048a, modifierM7571f);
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
            interfaceC3048a.mo12271u(1547965823);
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new C2749h3();
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C61449p2.m191978c(C71330i.m223057b(C9483R.string.itin_toolbar_title, interfaceC3048a, 0), function0, interfaceC3048a, 0);
            C61362d.m191734b(null, str, null, null, null, null, null, false, null, null, null, C2043r1.m7571f(companion, 0.0f, 1, null), true, (C2749h3) objMo12199O, interfaceC3048a, 0, 3504, 2045);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m192088a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TripItinerarySheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pw2.z1$b */
    public static final class b implements Function3<InterfaceC1813g, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f244562d;

        public b(boolean z14) {
            this.f244562d = z14;
        }

        /* renamed from: a */
        public final void m192089a(InterfaceC1813g AnimatedVisibility, InterfaceC3048a interfaceC3048a, int i14) {
            Intrinsics.checkNotNullParameter(AnimatedVisibility, "$this$AnimatedVisibility");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-623319547, i14, -1, "com.eg.shareduicomponents.trips.tripItinerary.TripItineraryView.<anonymous>.<anonymous> (TripItinerarySheet.kt:289)");
            }
            C61439o.m191972c(this.f244562d, interfaceC3048a, 0, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC1813g interfaceC1813g, InterfaceC3048a interfaceC3048a, Integer num) {
            m192089a(interfaceC1813g, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TripItinerarySheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: pw2.z1$c */
    public static final class c implements Function3<TripsUIItineraryFailureResponse, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC77835d f244563d;

        public c(InterfaceC77835d interfaceC77835d) {
            this.f244563d = interfaceC77835d;
        }

        /* renamed from: h */
        public static final Unit m192091h(InterfaceC77835d interfaceC77835d, List signals) {
            Intrinsics.checkNotNullParameter(signals, "signals");
            Iterator it = signals.iterator();
            while (it.hasNext()) {
                interfaceC77835d.publish((AbstractC74249l0) it.next());
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m192092g(TripsUIItineraryFailureResponse tripsUIItineraryFailureResponse, InterfaceC3048a interfaceC3048a, int i14) {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2042731892, i14, -1, "com.eg.shareduicomponents.trips.tripItinerary.TripItineraryView.<anonymous>.<anonymous>.<anonymous> (TripItinerarySheet.kt:237)");
            }
            Modifier modifierM7571f = C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null);
            interfaceC3048a.mo12271u(-308205235);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f244563d);
            final InterfaceC77835d interfaceC77835d = this.f244563d;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: pw2.a2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C61508z1.c.m192091h(interfaceC77835d, (List) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C61436n3.m191968i(modifierM7571f, false, tripsUIItineraryFailureResponse, null, (Function1) objMo12199O, interfaceC3048a, ((i14 << 6) & 896) | 6, 10);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(TripsUIItineraryFailureResponse tripsUIItineraryFailureResponse, InterfaceC3048a interfaceC3048a, Integer num) {
            m192092g(tripsUIItineraryFailureResponse, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TripItinerarySheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: pw2.z1$d */
    public static final class d implements Function3<TripsUIItinerarySuccessResponse, InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ boolean f244564d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC77835d f244565e;

        public d(boolean z14, InterfaceC77835d interfaceC77835d) {
            this.f244564d = z14;
            this.f244565e = interfaceC77835d;
        }

        /* JADX INFO: Access modifiers changed from: private */
        /* renamed from: h */
        public static final Unit m192094h(InterfaceC77835d interfaceC77835d, List signals) {
            Intrinsics.checkNotNullParameter(signals, "signals");
            Iterator it = signals.iterator();
            while (it.hasNext()) {
                interfaceC77835d.publish((AbstractC74249l0) it.next());
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m192095g(TripsUIItinerarySuccessResponse response, InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            Intrinsics.checkNotNullParameter(response, "response");
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1149149018, i14, -1, "com.eg.shareduicomponents.trips.tripItinerary.TripItineraryView.<anonymous>.<anonymous>.<anonymous> (TripItinerarySheet.kt:222)");
            }
            Modifier modifierM7571f = C2043r1.m7571f(Modifier.INSTANCE, 0.0f, 1, null);
            Boolean boolValueOf = Boolean.valueOf(this.f244564d);
            interfaceC3048a.mo12271u(-308225587);
            boolean zMo12203Q = interfaceC3048a.mo12203Q(this.f244565e);
            final InterfaceC77835d interfaceC77835d = this.f244565e;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: pw2.b2
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C61508z1.d.m192094h(interfaceC77835d, (List) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            C61431m5.m191915D(modifierM7571f, boolValueOf, null, (Function1) objMo12199O, response, false, interfaceC3048a, ((i14 << 12) & 57344) | 196614, 4);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function3
        public /* bridge */ /* synthetic */ Unit invoke(TripsUIItinerarySuccessResponse tripsUIItinerarySuccessResponse, InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m192095g(tripsUIItinerarySuccessResponse, interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: g */
    public static final void m192074g(@NotNull final String tripId, @NotNull final Function0<Unit> onBackClickAction, Function1<? super InterfaceC80868c, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        int i16;
        Function1<? super InterfaceC80868c, Unit> function12;
        final Function1<? super InterfaceC80868c, Unit> function13;
        Intrinsics.checkNotNullParameter(tripId, "tripId");
        Intrinsics.checkNotNullParameter(onBackClickAction, "onBackClickAction");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1221189924);
        if ((i15 & 1) != 0) {
            i16 = i14 | 6;
        } else if ((i14 & 6) == 0) {
            i16 = (interfaceC3048aMo12172C.mo12268t(tripId) ? 4 : 2) | i14;
        } else {
            i16 = i14;
        }
        if ((i15 & 2) != 0) {
            i16 |= 48;
        } else if ((i14 & 48) == 0) {
            i16 |= interfaceC3048aMo12172C.mo12203Q(onBackClickAction) ? 32 : 16;
        }
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            function13 = function1;
        } else {
            if ((i15 & 4) != 0) {
                interfaceC3048aMo12172C.mo12271u(-130291228);
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function1() { // from class: pw2.t1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C61508z1.m192075h((InterfaceC80868c) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                function12 = (Function1) objMo12199O;
            } else {
                function12 = function1;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(1221189924, i16, -1, "com.eg.shareduicomponents.trips.tripItinerary.TripItinerarySheet (TripItinerarySheet.kt:115)");
            }
            C9068b.m35798d(false, false, onBackClickAction, C76975c.m241308e(1347787275, true, new a(onBackClickAction, tripId), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, ((i16 << 3) & 896) | 3078, 2);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            function13 = function12;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pw2.u1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61508z1.m192076i(tripId, onBackClickAction, function13, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h */
    public static final Unit m192075h(InterfaceC80868c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m192076i(String str, Function0 function0, Function1 function1, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m192074g(str, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:101:0x0218  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x0237  */
    /* JADX WARN: Removed duplicated region for block: B:109:0x028d  */
    /* JADX WARN: Removed duplicated region for block: B:129:0x02ff  */
    /* JADX WARN: Removed duplicated region for block: B:135:0x0310  */
    /* JADX WARN: Removed duplicated region for block: B:141:0x0319  */
    /* JADX WARN: Removed duplicated region for block: B:144:0x0350  */
    /* JADX WARN: Removed duplicated region for block: B:145:0x036c  */
    /* JADX WARN: Removed duplicated region for block: B:148:0x038c  */
    /* JADX WARN: Removed duplicated region for block: B:152:0x039b  */
    /* JADX WARN: Removed duplicated region for block: B:156:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:28:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0075  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008c  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00ab  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00bd  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c6  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00ce  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00d1  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00f1  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x015f  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x016f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x019c  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x01ee  */
    /* renamed from: j */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m192077j(androidx.compose.p019ui.Modifier r25, boolean r26, iz2.InterfaceC35841c r27, androidx.compose.material.C2749h3 r28, @org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<s90.SharedUIAndroid_TripItineraryQuery.Data>> r29, androidx.compose.runtime.InterfaceC3048a r30, final int r31, final int r32) {
        /*
            Method dump skipped, instructions count: 949
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: pw2.C61508z1.m192077j(androidx.compose.ui.Modifier, boolean, iz2.c, androidx.compose.material.h3, n0.d3, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: k */
    public static final InterfaceC35841c m192078k(InterfaceC53426d3<? extends InterfaceC35841c> interfaceC53426d3) {
        return interfaceC53426d3.getValue();
    }

    /* renamed from: l */
    public static final TripsUIItinerarySuccessResponse m192079l(InterfaceC53449i1<TripsUIItinerarySuccessResponse> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: m */
    public static final void m192080m(InterfaceC53449i1<TripsUIItinerarySuccessResponse> interfaceC53449i1, TripsUIItinerarySuccessResponse tripsUIItinerarySuccessResponse) {
        interfaceC53449i1.setValue(tripsUIItinerarySuccessResponse);
    }

    /* renamed from: n */
    public static final Unit m192081n(Modifier modifier, boolean z14, InterfaceC35841c interfaceC35841c, C2749h3 c2749h3, InterfaceC53426d3 interfaceC53426d3, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m192077j(modifier, z14, interfaceC35841c, c2749h3, interfaceC53426d3, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m192082o(final InterfaceC35841c interfaceC35841c, final Function1<? super RefreshRemoveItineraryItemInput, ? extends InterfaceC78415a> function1, final Function1<? super AbstractC74267u0, ? extends InterfaceC78415a> function12, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-288064366);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(interfaceC35841c) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function12) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-288064366, i15, -1, "com.eg.shareduicomponents.trips.tripItinerary.TripsUIEGSignalHandler (TripItinerarySheet.kt:343)");
            }
            KClass[] kClassArr = {Reflection.m123839c(C74268v.class), Reflection.m123839c(C74264t.class), Reflection.m123839c(C74266u.class), Reflection.m123839c(C74240h.class)};
            interfaceC3048aMo12172C.mo12271u(-1273065117);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC35841c) | ((i15 & 112) == 32) | ((i15 & 896) == 256);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: pw2.x1
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C61508z1.m192083p(interfaceC35841c, function1, function12, (AbstractC74249l0) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C74238g.m233964b(kClassArr, null, null, null, (Function1) objMo12199O, interfaceC3048aMo12172C, 0, 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pw2.y1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61508z1.m192084q(interfaceC35841c, function1, function12, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m192083p(InterfaceC35841c interfaceC35841c, Function1 function1, Function1 function12, AbstractC74249l0 signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (signal instanceof C74268v) {
            interfaceC35841c.invoke();
        } else if (signal instanceof C74264t) {
            ((InterfaceC78415a) function1.invoke(new RefreshRemoveItineraryItemInput(((C74264t) signal).getPayload(), null, 2, null))).execute();
        } else if (signal instanceof C74266u) {
            ((InterfaceC78415a) function1.invoke(new RefreshRemoveItineraryItemInput(null, ((C74266u) signal).getPayload(), 1, null))).execute();
        } else if (signal instanceof C74240h) {
            ((InterfaceC78415a) function12.invoke(((C74240h) signal).getPayload())).execute();
        }
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m192084q(InterfaceC35841c interfaceC35841c, Function1 function1, Function1 function12, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m192082o(interfaceC35841c, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final void m192085r(@NotNull final InterfaceC35841c refreshDataAction, @NotNull final C0083j mutationsViewModel, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(refreshDataAction, "refreshDataAction");
        Intrinsics.checkNotNullParameter(mutationsViewModel, "mutationsViewModel");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(2071515479);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(refreshDataAction) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= (i14 & 64) == 0 ? interfaceC3048aMo12172C.mo12268t(mutationsViewModel) : interfaceC3048aMo12172C.mo12203Q(mutationsViewModel) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(2071515479, i15, -1, "com.eg.shareduicomponents.trips.tripItinerary.TripsUISignalHandler (TripItinerarySheet.kt:319)");
            }
            int i16 = C0083j.f360e;
            int i17 = i15 & 112;
            m192082o(refreshDataAction, C61397i.m191834h(null, mutationsViewModel, interfaceC3048aMo12172C, (i16 << 3) | i17, 1), C25776b.m76525j(null, mutationsViewModel, interfaceC3048aMo12172C, (i16 << 3) | i17, 1), interfaceC3048aMo12172C, i15 & 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: pw2.w1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C61508z1.m192086s(refreshDataAction, mutationsViewModel, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: s */
    public static final Unit m192086s(InterfaceC35841c interfaceC35841c, C0083j c0083j, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m192085r(interfaceC35841c, c0083j, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    @NotNull
    /* renamed from: t */
    public static final List<TripItineraryLoadingData> m192087t(@NotNull Context context) throws Resources.NotFoundException {
        Intrinsics.checkNotNullParameter(context, "<this>");
        String string = context.getResources().getString(C9483R.string.itin_loading_message1);
        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
        TripItineraryLoadingData tripItineraryLoadingData = new TripItineraryLoadingData(string, 0L);
        String string2 = context.getResources().getString(C9483R.string.itin_loading_message2);
        Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
        return C41063f.m123530q(tripItineraryLoadingData, new TripItineraryLoadingData(string2, 4000L));
    }
}
