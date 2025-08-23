package qw2;

import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.material.C2749h3;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import cd3.AbstractC7990d;
import com.expediagroup.egds.components.core.composables.C18422e0;
import com.expediagroup.egds.components.core.composables.C18467w0;
import da0.TripsUINoteSheet;
import io.ably.lib.transport.Defaults;
import jo0.ItineraryNotesModulePresented;
import k50.TripsUIClickstreamAnalytics;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import ma.AbstractC46506w0;
import org.jetbrains.annotations.NotNull;
import p396l2.C42759h;
import p658v0.C76975c;
import pw2.C61379f2;
import rz2.C66903q;
import sb3.AbstractC68185j;
import sb3.EnumC68193r;
import tv2.AbstractC74249l0;
import tv2.C74238g;
import tv2.C74273y;
import tv2.InterfaceC74271w0;
import tz2.C74592x;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import un0.CloseNotesModuleSelected;
import un0.Event;
import za3.C87006f;

/* compiled from: TripsUINotesSheet.kt */
@Metadata(m122959d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0010\u001a%\u0010\u0005\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00030\u0002H\u0001¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u000f\u0010\u0007\u001a\u00020\u0003H\u0003¢\u0006\u0004\b\u0007\u0010\b\u001a#\u0010\f\u001a\u00020\u00032\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00030\tH\u0003¢\u0006\u0004\b\f\u0010\r\u001a\u0013\u0010\u0010\u001a\u00020\u000f*\u00020\u000eH\u0002¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0013\u0010\u0013\u001a\u00020\u0012*\u00020\u000eH\u0002¢\u0006\u0004\b\u0013\u0010\u0014\"\u001a\u0010\u0019\u001a\u0004\u0018\u00010\u0016*\u00020\u00158BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0017\u0010\u0018\"\u0018\u0010\u001c\u001a\u00020\u0016*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001a\u0010\u001b\"\u0018\u0010\u001f\u001a\u00020\u000e*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001e\"\u0018\u0010!\u001a\u00020\u0016*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b \u0010\u001b\"\u001a\u0010#\u001a\u0004\u0018\u00010\u0016*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010\u001b\"\u0018\u0010%\u001a\u00020\u0016*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b$\u0010\u001b¨\u0006&"}, m122960d2 = {"Lda0/m;", "sheet", "Lkotlin/Function0;", "", "onDismiss", "j", "(Lda0/m;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "h", "(Landroidx/compose/runtime/a;I)V", "Lkotlin/Function1;", "", "displayLoader", "y", "(Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lk50/c;", "Lun0/a;", "B", "(Lk50/c;)Lun0/a;", "Ljo0/b;", "C", "(Lk50/c;)Ljo0/b;", "Lda0/m$c;", "", "w", "(Lda0/m$c;)Ljava/lang/String;", "title", "s", "(Lda0/m;)Ljava/lang/String;", "closeAccessibility", "t", "(Lda0/m;)Lk50/c;", "closeClickstreamAnalytics", "u", "date", Defaults.ABLY_VERSION_PARAM, "noteId", "x", "tripId", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qw2.w0 */
/* loaded from: classes2.dex */
public final class C63324w0 {

    /* compiled from: TripsUINotesSheet.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: qw2.w0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ TripsUINoteSheet f252475d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC53449i1<Boolean> f252476e;

        /* renamed from: f */
        public final /* synthetic */ C2749h3 f252477f;

        public a(TripsUINoteSheet tripsUINoteSheet, InterfaceC53449i1<Boolean> interfaceC53449i1, C2749h3 c2749h3) {
            this.f252475d = tripsUINoteSheet;
            this.f252476e = interfaceC53449i1;
            this.f252477f = c2749h3;
        }

        /* renamed from: a */
        public final void m196899a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-711486998, i14, -1, "com.eg.shareduicomponents.trips.tripItinerary.notes.TripsUINotesSheet.<anonymous> (TripsUINotesSheet.kt:75)");
            }
            C63309p.m196867b(null, C63324w0.m196893u(this.f252475d), AbstractC46506w0.INSTANCE.m146518b(C63324w0.m196894v(this.f252475d)), C63324w0.m196896x(this.f252475d), null, null, null, false, null, null, null, interfaceC3048a, 0, 0, 2033);
            interfaceC3048a.mo12271u(158440245);
            if (this.f252476e.getValue().booleanValue()) {
                C63324w0.m196880h(interfaceC3048a, 0);
            }
            interfaceC3048a.mo12262r();
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7571f = C2043r1.m7571f(companion, 0.0f, 1, null);
            C2749h3 c2749h3 = this.f252477f;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(InterfaceC3070c.INSTANCE.m12812o(), false);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2024l c2024l = C2024l.f10204a;
            C18467w0.m46480b(C2043r1.m7573h(companion, 0.0f, 1, null), c2749h3, EnumC68193r.f272842d, interfaceC3048a, 438, 0);
            interfaceC3048a.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m196899a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* renamed from: A */
    public static final Unit m196870A(Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m196897y(function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final CloseNotesModuleSelected m196871B(TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
        return new CloseNotesModuleSelected(new Event(tripsUIClickstreamAnalytics.getDeprecatedEvent().getEgClickStreamEvent().getEventType(), tripsUIClickstreamAnalytics.getDeprecatedEvent().getEgClickStreamEvent().getEventCategory(), tripsUIClickstreamAnalytics.getDeprecatedEvent().getEgClickStreamEvent().getEventName(), tripsUIClickstreamAnalytics.getDeprecatedEvent().getEgClickStreamEvent().getEventVersion(), tripsUIClickstreamAnalytics.getDeprecatedEvent().getEgClickStreamEvent().getActionLocation(), null, null, null, 224, null));
    }

    /* renamed from: C */
    public static final ItineraryNotesModulePresented m196872C(TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
        return new ItineraryNotesModulePresented(new jo0.Event(tripsUIClickstreamAnalytics.getDeprecatedEvent().getEgClickStreamEvent().getEventType(), tripsUIClickstreamAnalytics.getDeprecatedEvent().getEgClickStreamEvent().getEventCategory(), tripsUIClickstreamAnalytics.getDeprecatedEvent().getEgClickStreamEvent().getEventName(), tripsUIClickstreamAnalytics.getDeprecatedEvent().getEgClickStreamEvent().getEventVersion(), tripsUIClickstreamAnalytics.getDeprecatedEvent().getEgClickStreamEvent().getActionLocation(), null, null, null, 224, null));
    }

    /* renamed from: h */
    public static final void m196880h(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-291348792);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-291348792, i14, -1, "com.eg.shareduicomponents.trips.tripItinerary.notes.LoadingIndicator (TripsUINotesSheet.kt:97)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            Modifier modifierM7352o = C1998d1.m7352o(C2043r1.m7571f(C3519q2.m15206a(companion, "TripsNoteLoadingIndicator"), 0.0f, 1, null), 0.0f, 0.0f, 0.0f, C42759h.m134762p(16), 7, null);
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7352o);
            InterfaceC3377c.Companion companion3 = InterfaceC3377c.INSTANCE;
            Function0<InterfaceC3377c> function0M14357a = companion3.m14357a();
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7207h, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C18422e0.m45866b(AbstractC68185j.b.f272771i, C2024l.f10204a.mo7508d(companion, companion2.m12799b()), null, interfaceC3048aMo12172C, AbstractC68185j.b.f272776n, 4);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qw2.v0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C63324w0.m196881i(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final Unit m196881i(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m196880h(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final void m196882j(@NotNull final TripsUINoteSheet sheet, @NotNull final Function0<Unit> onDismiss, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(sheet, "sheet");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(626102466);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(sheet) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 32 : 16;
        }
        int i16 = i15;
        if ((i16 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(626102466, i16, -1, "com.eg.shareduicomponents.trips.tripItinerary.notes.TripsUINotesSheet (TripsUINotesSheet.kt:37)");
            }
            interfaceC3048aMo12172C.mo12271u(772791949);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            TripsUINoteSheet.ClickstreamAnalytics clickstreamAnalytics = sheet.getClickstreamAnalytics();
            if (clickstreamAnalytics != null) {
                tracking.track(m196872C(clickstreamAnalytics.getTripsUIClickstreamAnalytics()), clickstreamAnalytics.getTripsUIClickstreamAnalytics().getPayload());
            }
            interfaceC3048aMo12172C.mo12271u(772804731);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function1() { // from class: qw2.p0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C63324w0.m196885m(interfaceC53449i1, ((Boolean) obj).booleanValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            m196897y((Function1) objMo12199O2, interfaceC3048aMo12172C, 6);
            interfaceC3048aMo12172C.mo12271u(772807787);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new C2749h3();
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            C2749h3 c2749h3 = (C2749h3) objMo12199O3;
            interfaceC3048aMo12172C.mo12262r();
            C61379f2.m191814g(c2749h3, null, null, null, interfaceC3048aMo12172C, 6, 14);
            final InterfaceC74590v interfaceC74590vM234673a = C74592x.m234673a((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U()));
            Modifier modifierM15206a = C3519q2.m15206a(Modifier.INSTANCE, "TripsNotesSheet");
            String strM196895w = m196895w(sheet.getToolbar());
            if (strM196895w == null) {
                strM196895w = "";
            }
            String str = strM196895w;
            String strM196891s = m196891s(sheet);
            interfaceC3048aMo12172C.mo12271u(772830004);
            int i17 = i16 & 112;
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(sheet) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | (i17 == 32);
            Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
                objMo12199O4 = new Function0() { // from class: qw2.q0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C63324w0.m196886n(sheet, onDismiss, interfaceC74590vM234673a);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O4);
            }
            interfaceC3048aMo12172C.mo12262r();
            AbstractC7990d.e eVar = new AbstractC7990d.e(str, (Function0) objMo12199O4, strM196891s, null, null, null, false, C76975c.m241308e(-711486998, true, new a(sheet, interfaceC53449i1, c2749h3), interfaceC3048aMo12172C, 54), 56, null);
            interfaceC3048aMo12172C.mo12271u(772816988);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(sheet) | interfaceC3048aMo12172C.mo12203Q(interfaceC74590vM234673a) | (i17 == 32);
            Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O5 == companion.m12453a()) {
                objMo12199O5 = new Function0() { // from class: qw2.r0
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C63324w0.m196883k(sheet, onDismiss, interfaceC74590vM234673a);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O5);
            }
            interfaceC3048aMo12172C.mo12262r();
            C87006f.m273044b(modifierM15206a, null, (Function0) objMo12199O5, eVar, true, false, interfaceC3048aMo12172C, (AbstractC7990d.e.f41035o << 9) | 221190, 2);
            interfaceC3048aMo12172C = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qw2.s0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C63324w0.m196884l(sheet, onDismiss, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: k */
    public static final Unit m196883k(TripsUINoteSheet tripsUINoteSheet, Function0 function0, InterfaceC74590v interfaceC74590v) {
        TripsUIClickstreamAnalytics tripsUIClickstreamAnalyticsM196892t = m196892t(tripsUINoteSheet);
        interfaceC74590v.track(m196871B(tripsUIClickstreamAnalyticsM196892t), tripsUIClickstreamAnalyticsM196892t.getPayload());
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m196884l(TripsUINoteSheet tripsUINoteSheet, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m196882j(tripsUINoteSheet, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m196885m(InterfaceC53449i1 interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m196886n(TripsUINoteSheet tripsUINoteSheet, Function0 function0, InterfaceC74590v interfaceC74590v) {
        TripsUIClickstreamAnalytics tripsUIClickstreamAnalyticsM196892t = m196892t(tripsUINoteSheet);
        interfaceC74590v.track(m196871B(tripsUIClickstreamAnalyticsM196892t), tripsUIClickstreamAnalyticsM196892t.getPayload());
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final String m196891s(TripsUINoteSheet tripsUINoteSheet) {
        return tripsUINoteSheet.getToolbar().getTripsUISheetToolbar().getCloseAccessibility();
    }

    /* renamed from: t */
    public static final TripsUIClickstreamAnalytics m196892t(TripsUINoteSheet tripsUINoteSheet) {
        return tripsUINoteSheet.getToolbar().getTripsUISheetToolbar().getCloseClickstreamAnalytics().getTripsUIClickstreamAnalytics();
    }

    /* renamed from: u */
    public static final String m196893u(TripsUINoteSheet tripsUINoteSheet) {
        return tripsUINoteSheet.getPrimer().getTripsUINotePrimer().getDate();
    }

    /* renamed from: v */
    public static final String m196894v(TripsUINoteSheet tripsUINoteSheet) {
        return tripsUINoteSheet.getPrimer().getTripsUINotePrimer().getNoteId();
    }

    /* renamed from: w */
    public static final String m196895w(TripsUINoteSheet.Toolbar toolbar) {
        return toolbar.getTripsUISheetToolbar().getTitle();
    }

    /* renamed from: x */
    public static final String m196896x(TripsUINoteSheet tripsUINoteSheet) {
        return tripsUINoteSheet.getPrimer().getTripsUINotePrimer().getTripId();
    }

    /* renamed from: y */
    public static final void m196897y(final Function1<? super Boolean, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(932222921);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(function1) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(932222921, i15, -1, "com.eg.shareduicomponents.trips.tripItinerary.notes.handleSignals (TripsUINotesSheet.kt:112)");
            }
            boolean z14 = true;
            KClass[] kClassArr = {Reflection.m123839c(C74273y.class)};
            interfaceC3048aMo12172C.mo12271u(2045611629);
            if ((i15 & 14) != 4) {
                z14 = false;
            }
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: qw2.t0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C63324w0.m196898z(function1, (AbstractC74249l0) obj);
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
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qw2.u0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C63324w0.m196870A(function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: z */
    public static final Unit m196898z(Function1 function1, AbstractC74249l0 signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        function1.invoke(Boolean.valueOf(signal.getPayload() instanceof InterfaceC74271w0.c));
        return Unit.f159932a;
    }
}
