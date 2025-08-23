package qw2;

import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import av2.C5463d;
import com.expediagroup.egds.components.core.composables.C18450q;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import k50.TripsUIClickstreamAnalytics;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41063f;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import mc3.EGDSDialogButtonAttributes;
import mc3.EnumC46643c;
import org.jetbrains.annotations.NotNull;
import po0.Event;
import po0.NoteMenuSelected;
import pw2.C61364d1;
import rz2.C66903q;
import t50.TripsUIButton;
import t50.TripsUICloseDialogButton;
import tv2.AbstractC74249l0;
import tv2.C74259q0;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import u90.DeleteItineraryNote;
import u90.TripsUIDeleteNoteDialogSubmitButton;
import vj0.InterfaceC77835d;
import vu2.InterfaceC78415a;
import xv3.InterfaceC84103o0;

/* compiled from: DeleteNoteDialogListener.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a\u0017\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001aF\u0010\u000f\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0006\u001a\u00020\u00052+\u0010\r\u001a'\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\t0\b¢\u0006\f\b\n\u0012\b\b\u000b\u0012\u0004\b\b(\f\u0012\u0004\u0012\u00020\u00020\u0007H\u0001¢\u0006\u0004\b\u000f\u0010\u0010\u001a'\u0010\u0012\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0006\u001a\u00020\u00052\f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00020\u0011H\u0001¢\u0006\u0004\b\u0012\u0010\u0013\u001a\u0013\u0010\u0016\u001a\u00020\u0015*\u00020\u0014H\u0002¢\u0006\u0004\b\u0016\u0010\u0017¨\u0006\u001a²\u0006\u000e\u0010\u0019\u001a\u00020\u00188\n@\nX\u008a\u008e\u0002²\u0006\u0010\u0010\u0006\u001a\u0004\u0018\u00010\u00058\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lxv3/o0;", "scope", "", "k", "(Lxv3/o0;Landroidx/compose/runtime/a;I)V", "Lu90/a;", "itineraryNote", "Lkotlin/Function1;", "", "Ltv2/l0;", "Lkotlin/ParameterName;", "name", "signals", "onItemClick", "Lmc3/b;", "u", "(Lu90/a;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)Lmc3/b;", "Lkotlin/Function0;", "i", "(Lu90/a;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)Lmc3/b;", "Lk50/c;", "Lpo0/b;", "x", "(Lk50/c;)Lpo0/b;", "", "showDeleteNoteDialog", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qw2.j */
/* loaded from: classes2.dex */
public final class C63297j {
    /* renamed from: i */
    public static final EGDSDialogButtonAttributes m196786i(@NotNull DeleteItineraryNote itineraryNote, @NotNull final Function0<Unit> onItemClick, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(itineraryNote, "itineraryNote");
        Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
        interfaceC3048a.mo12271u(199844546);
        if (C3049b.m12463J()) {
            C3049b.m12472S(199844546, i14, -1, "com.eg.shareduicomponents.trips.tripItinerary.notes.CloseDialogButton (DeleteNoteDialogListener.kt:102)");
        }
        final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U())).getTracking();
        final TripsUICloseDialogButton tripsUICloseDialogButtonM191757u = C61364d1.m191757u(itineraryNote);
        EGDSDialogButtonAttributes eGDSDialogButtonAttributes = null;
        if (tripsUICloseDialogButtonM191757u != null) {
            String primary = tripsUICloseDialogButtonM191757u.getButton().getTripsUIButton().getPrimary();
            interfaceC3048a.mo12271u(-904668252);
            if (primary != null) {
                interfaceC3048a.mo12271u(-1810259357);
                boolean zMo12203Q = ((((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12268t(onItemClick)) || (i14 & 48) == 32) | interfaceC3048a.mo12203Q(tripsUICloseDialogButtonM191757u) | interfaceC3048a.mo12203Q(tracking);
                Object objMo12199O = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: qw2.g
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C63297j.m196787j(tripsUICloseDialogButtonM191757u, onItemClick, tracking);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O);
                }
                interfaceC3048a.mo12262r();
                eGDSDialogButtonAttributes = new EGDSDialogButtonAttributes(primary, false, (Function0) objMo12199O);
            }
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return eGDSDialogButtonAttributes;
    }

    /* renamed from: j */
    public static final Unit m196787j(TripsUICloseDialogButton tripsUICloseDialogButton, Function0 function0, InterfaceC74590v interfaceC74590v) {
        TripsUIButton.ClickstreamAnalytics clickstreamAnalytics = tripsUICloseDialogButton.getButton().getTripsUIButton().getClickstreamAnalytics();
        if (clickstreamAnalytics != null) {
            interfaceC74590v.track(m196801x(clickstreamAnalytics.getTripsUIClickstreamAnalytics()), clickstreamAnalytics.getTripsUIClickstreamAnalytics().getPayload());
        }
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m196788k(@NotNull final InterfaceC84103o0 scope, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048a2;
        DeleteItineraryNote deleteItineraryNoteM196795r;
        Intrinsics.checkNotNullParameter(scope, "scope");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(170891939);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(scope) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(170891939, i15, -1, "com.eg.shareduicomponents.trips.tripItinerary.notes.DeleteNoteDialogListener (DeleteNoteDialogListener.kt:28)");
            }
            interfaceC3048aMo12172C.mo12271u(1775837872);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(1775839813);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(null, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            KClass kClassM123839c = Reflection.m123839c(C74259q0.class);
            interfaceC3048aMo12172C.mo12271u(1775848086);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O3 == companion.m12453a()) {
                objMo12199O3 = new Function1() { // from class: qw2.b
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C63297j.m196797t(interfaceC53449i1, interfaceC53449i12, (C74259q0) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            InterfaceC77835d.a.m244739a(interfaceC77835d, kClassM123839c, scope, null, null, (Function1) objMo12199O3, 12, null);
            if (!m196789l(interfaceC53449i1) || (deleteItineraryNoteM196795r = m196795r(interfaceC53449i12)) == null) {
                interfaceC3048a2 = interfaceC3048aMo12172C;
            } else {
                interfaceC3048aMo12172C.mo12271u(-623305519);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O4 == companion.m12453a()) {
                    objMo12199O4 = new Function0() { // from class: qw2.c
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C63297j.m196792o(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                EGDSDialogButtonAttributes eGDSDialogButtonAttributesM196786i = m196786i(deleteItineraryNoteM196795r, (Function0) objMo12199O4, interfaceC3048aMo12172C, 48);
                interfaceC3048aMo12172C.mo12271u(-623301525);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC77835d);
                Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O5 == companion.m12453a()) {
                    objMo12199O5 = new Function1() { // from class: qw2.d
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C63297j.m196790m(interfaceC77835d, interfaceC53449i1, (List) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                }
                interfaceC3048aMo12172C.mo12262r();
                List listM123532s = C41063f.m123532s(eGDSDialogButtonAttributesM196786i, m196798u(deleteItineraryNoteM196795r, (Function1) objMo12199O5, interfaceC3048aMo12172C, 0));
                String strM191739c = C61364d1.m191739c(deleteItineraryNoteM196795r.getDialog());
                EnumC46643c enumC46643c = EnumC46643c.f187444e;
                EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr = (EGDSDialogButtonAttributes[]) listM123532s.toArray(new EGDSDialogButtonAttributes[0]);
                EGDSDialogButtonAttributes[] eGDSDialogButtonAttributesArr2 = (EGDSDialogButtonAttributes[]) Arrays.copyOf(eGDSDialogButtonAttributesArr, eGDSDialogButtonAttributesArr.length);
                interfaceC3048aMo12172C.mo12271u(-623287927);
                Object objMo12199O6 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O6 == companion.m12453a()) {
                    objMo12199O6 = new Function0() { // from class: qw2.e
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C63297j.m196791n(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O6);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048a2 = interfaceC3048aMo12172C;
                C18450q.m46268e(strM191739c, enumC46643c, eGDSDialogButtonAttributesArr2, (Function0) objMo12199O6, interfaceC3048a2, (EGDSDialogButtonAttributes.f187439d << 6) | 3120);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qw2.f
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C63297j.m196793p(scope, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final boolean m196789l(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: m */
    public static final Unit m196790m(InterfaceC77835d interfaceC77835d, InterfaceC53449i1 interfaceC53449i1, List signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        Iterator it = signal.iterator();
        while (it.hasNext()) {
            interfaceC77835d.publish((AbstractC74249l0) it.next());
        }
        m196794q(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final Unit m196791n(InterfaceC53449i1 interfaceC53449i1) {
        m196794q(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final Unit m196792o(InterfaceC53449i1 interfaceC53449i1) {
        m196794q(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m196793p(InterfaceC84103o0 interfaceC84103o0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m196788k(interfaceC84103o0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m196794q(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: r */
    public static final DeleteItineraryNote m196795r(InterfaceC53449i1<DeleteItineraryNote> interfaceC53449i1) {
        return interfaceC53449i1.getValue();
    }

    /* renamed from: s */
    public static final void m196796s(InterfaceC53449i1<DeleteItineraryNote> interfaceC53449i1, DeleteItineraryNote deleteItineraryNote) {
        interfaceC53449i1.setValue(deleteItineraryNote);
    }

    /* renamed from: t */
    public static final Unit m196797t(InterfaceC53449i1 interfaceC53449i1, InterfaceC53449i1 interfaceC53449i12, C74259q0 it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m196794q(interfaceC53449i1, true);
        m196796s(interfaceC53449i12, it.getPayload().getItineraryNote());
        return Unit.f159932a;
    }

    /* renamed from: u */
    public static final EGDSDialogButtonAttributes m196798u(@NotNull DeleteItineraryNote itineraryNote, @NotNull final Function1<? super List<? extends AbstractC74249l0<?>>, Unit> onItemClick, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(itineraryNote, "itineraryNote");
        Intrinsics.checkNotNullParameter(onItemClick, "onItemClick");
        interfaceC3048a.mo12271u(1768141788);
        if (C3049b.m12463J()) {
            C3049b.m12472S(1768141788, i14, -1, "com.eg.shareduicomponents.trips.tripItinerary.notes.DeleteNoteDialogSubmitButton (DeleteNoteDialogListener.kt:69)");
        }
        final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048a.mo12231e(C66903q.m209722U())).getTracking();
        final TripsUIDeleteNoteDialogSubmitButton tripsUIDeleteNoteDialogSubmitButtonM191740d = C61364d1.m191740d(itineraryNote);
        EGDSDialogButtonAttributes eGDSDialogButtonAttributes = null;
        if (tripsUIDeleteNoteDialogSubmitButtonM191740d != null) {
            interfaceC3048a.mo12271u(-1317221598);
            boolean z14 = (((i14 & 112) ^ 48) > 32 && interfaceC3048a.mo12268t(onItemClick)) || (i14 & 48) == 32;
            Object objMo12199O = interfaceC3048a.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function1() { // from class: qw2.h
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C63297j.m196799v(onItemClick, (List) obj);
                    }
                };
                interfaceC3048a.mo12187I(objMo12199O);
            }
            interfaceC3048a.mo12262r();
            final InterfaceC78415a interfaceC78415aM25211a = C5463d.m25211a(tripsUIDeleteNoteDialogSubmitButtonM191740d, "DeleteNoteFromItinerary", (Function1) objMo12199O, interfaceC3048a, 48);
            String primary = tripsUIDeleteNoteDialogSubmitButtonM191740d.getButton().getTripsUIPrimaryButton().getTripsUIButton().getPrimary();
            interfaceC3048a.mo12271u(1998640559);
            if (primary != null) {
                interfaceC3048a.mo12271u(2007234879);
                boolean zMo12203Q = interfaceC3048a.mo12203Q(tripsUIDeleteNoteDialogSubmitButtonM191740d) | interfaceC3048a.mo12203Q(tracking) | interfaceC3048a.mo12203Q(interfaceC78415aM25211a);
                Object objMo12199O2 = interfaceC3048a.mo12199O();
                if (zMo12203Q || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function0() { // from class: qw2.i
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C63297j.m196800w(tripsUIDeleteNoteDialogSubmitButtonM191740d, interfaceC78415aM25211a, tracking);
                        }
                    };
                    interfaceC3048a.mo12187I(objMo12199O2);
                }
                interfaceC3048a.mo12262r();
                eGDSDialogButtonAttributes = new EGDSDialogButtonAttributes(primary, true, (Function0) objMo12199O2);
            }
            interfaceC3048a.mo12262r();
        }
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return eGDSDialogButtonAttributes;
    }

    /* renamed from: v */
    public static final Unit m196799v(Function1 function1, List signals) {
        Intrinsics.checkNotNullParameter(signals, "signals");
        function1.invoke(signals);
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m196800w(TripsUIDeleteNoteDialogSubmitButton tripsUIDeleteNoteDialogSubmitButton, InterfaceC78415a interfaceC78415a, InterfaceC74590v interfaceC74590v) {
        TripsUIButton.ClickstreamAnalytics clickstreamAnalytics = tripsUIDeleteNoteDialogSubmitButton.getButton().getTripsUIPrimaryButton().getTripsUIButton().getClickstreamAnalytics();
        if (clickstreamAnalytics != null) {
            interfaceC74590v.track(m196801x(clickstreamAnalytics.getTripsUIClickstreamAnalytics()), clickstreamAnalytics.getTripsUIClickstreamAnalytics().getPayload());
        }
        interfaceC78415a.execute();
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final NoteMenuSelected m196801x(TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
        return new NoteMenuSelected(new Event(tripsUIClickstreamAnalytics.getDeprecatedEvent().getEgClickStreamEvent().getEventType(), tripsUIClickstreamAnalytics.getDeprecatedEvent().getEgClickStreamEvent().getEventCategory(), tripsUIClickstreamAnalytics.getDeprecatedEvent().getEgClickStreamEvent().getEventName(), tripsUIClickstreamAnalytics.getDeprecatedEvent().getEgClickStreamEvent().getEventVersion(), tripsUIClickstreamAnalytics.getDeprecatedEvent().getEgClickStreamEvent().getActionLocation(), null, null, null, 224, null));
    }
}
