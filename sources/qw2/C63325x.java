package qw2;

import androidx.compose.foundation.layout.C2042r0;
import androidx.compose.foundation.layout.EnumC2048t0;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.EGDSButtonKt;
import da0.TripsUIItineraryActionButton;
import da0.TripsUIItineraryActionButtonItem;
import da0.TripsUINoteSheet;
import db0.TripsUIScheduleItemSheet;
import db0.TripsUITripScheduleTripItemPrimer;
import dn0.AddItineraryNoteSelected;
import dn0.Event;
import k50.TripsUIClickstreamAnalytics;
import kotlin.C20475j;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90463m0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pw2.C61364d1;
import rz2.C66903q;
import t50.TripsUISheetToolbar;
import tv2.C74257p0;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import vj0.InterfaceC77835d;
import xb3.AbstractC82441k;
import xb3.EGDSButtonAttributes;
import xb3.EnumC82438h;

/* compiled from: TripsUIItineraryActionButtonItem.kt */
@Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a!\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u0002H\u0007¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u0017\u0010\f\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\u0007H\u0007¢\u0006\u0004\b\f\u0010\n\u001a\u0013\u0010\u000f\u001a\u00020\u000e*\u00020\rH\u0002¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0013²\u0006\u000e\u0010\u0012\u001a\u00020\u00118\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Lda0/g;", "actionButtonItem", "Landroidx/compose/ui/Modifier;", "modifier", "", "n", "(Lda0/g;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lda0/a;", "addANote", "q", "(Lda0/a;Landroidx/compose/runtime/a;I)V", "scheduleItem", "h", "Lk50/c;", "Ldn0/a;", "t", "(Lk50/c;)Ldn0/a;", "", "onClickSchedulePLan", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: qw2.x */
/* loaded from: classes2.dex */
public final class C63325x {
    /* renamed from: h */
    public static final void m196907h(@NotNull final TripsUIItineraryActionButton scheduleItem, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        TripsUIScheduleItemSheet tripsUIScheduleItemSheet;
        Intrinsics.checkNotNullParameter(scheduleItem, "scheduleItem");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1058305544);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(scheduleItem) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1058305544, i15, -1, "com.eg.shareduicomponents.trips.tripItinerary.notes.TripsScheduleItemButton (TripsUIItineraryActionButtonItem.kt:138)");
            }
            interfaceC3048aMo12172C.mo12271u(-1446271657);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Secondary(EnumC82438h.f340252f), null, scheduleItem.getButton().getTripsUIButton().getPrimary(), false, false, false, null, 122, null);
            Modifier modifierM15206a = C3519q2.m15206a(C2042r0.m7556b(Modifier.INSTANCE, EnumC2048t0.Max), "ScheduleItemButton");
            interfaceC3048aMo12172C.mo12271u(-1446259885);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: qw2.s
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C63325x.m196910k(interfaceC53449i1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O2, modifierM15206a, null, interfaceC3048aMo12172C, 432, 8);
            interfaceC3048aMo12172C.mo12271u(-1446256761);
            C20475j c20475j = new C20475j();
            int i16 = C20475j.f70343e;
            c20475j.m59707d(interfaceC3048aMo12172C, i16);
            interfaceC3048aMo12172C.mo12262r();
            if (m196908i(interfaceC53449i1) && (tripsUIScheduleItemSheet = scheduleItem.getAction().getTripsUIItineraryActionButtonAction().getTripsUIScheduleItemSheet()) != null) {
                TripsUITripScheduleTripItemPrimer tripsUITripScheduleTripItemPrimer = tripsUIScheduleItemSheet.getPrimer().getTripsUITripScheduleItemPrimer().getTripsUITripScheduleTripItemPrimer();
                interfaceC3048aMo12172C.mo12271u(-1446248632);
                if (tripsUITripScheduleTripItemPrimer != null) {
                    TripsUISheetToolbar tripsUISheetToolbar = tripsUIScheduleItemSheet.getToolbar().getTripsUISheetToolbar();
                    interfaceC3048aMo12172C.mo12271u(-825942510);
                    Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                    if (objMo12199O3 == companion.m12453a()) {
                        objMo12199O3 = new Function0() { // from class: qw2.t
                            @Override // kotlin.jvm.functions.Function0
                            public final Object invoke() {
                                return C63325x.m196911l(interfaceC53449i1);
                            }
                        };
                        interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                    }
                    interfaceC3048aMo12172C.mo12262r();
                    C90463m0.m270801B((Function0) objMo12199O3, tripsUITripScheduleTripItemPrimer, c20475j, tripsUISheetToolbar, interfaceC3048aMo12172C, (i16 << 6) | 6, 0);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048aMo12172C.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qw2.u
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C63325x.m196912m(scheduleItem, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: i */
    public static final boolean m196908i(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: j */
    public static final void m196909j(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: k */
    public static final Unit m196910k(InterfaceC53449i1 interfaceC53449i1) {
        m196909j(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m196911l(InterfaceC53449i1 interfaceC53449i1) {
        m196909j(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: m */
    public static final Unit m196912m(TripsUIItineraryActionButton tripsUIItineraryActionButton, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m196907h(tripsUIItineraryActionButton, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x0058  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005e  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0065  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:42:0x00c8  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x01cb  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x01d7  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01db  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x0208  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0233  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0291  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x029c  */
    /* JADX WARN: Removed duplicated region for block: B:85:? A[RETURN, SYNTHETIC] */
    /* renamed from: n */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m196913n(@org.jetbrains.annotations.NotNull final da0.TripsUIItineraryActionButtonItem r29, androidx.compose.p019ui.Modifier r30, androidx.compose.runtime.InterfaceC3048a r31, final int r32, final int r33) {
        /*
            Method dump skipped, instructions count: 677
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: qw2.C63325x.m196913n(da0.g, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: o */
    public static final Unit m196914o(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241675z(semantics);
        return Unit.f159932a;
    }

    /* renamed from: p */
    public static final Unit m196915p(TripsUIItineraryActionButtonItem tripsUIItineraryActionButtonItem, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m196913n(tripsUIItineraryActionButtonItem, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final void m196916q(@NotNull final TripsUIItineraryActionButton addANote, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(addANote, "addANote");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(561390414);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(addANote) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(561390414, i15, -1, "com.eg.shareduicomponents.trips.tripItinerary.notes.TripsUINote (TripsUIItineraryActionButtonItem.kt:103)");
            }
            final InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            final InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            EGDSButtonAttributes eGDSButtonAttributes = new EGDSButtonAttributes(new AbstractC82441k.Secondary(EnumC82438h.f340252f), null, addANote.getButton().getTripsUIButton().getPrimary(), false, false, false, null, 122, null);
            Modifier modifierM15206a = C3519q2.m15206a(C2042r0.m7556b(Modifier.INSTANCE, EnumC2048t0.Max), "addANoteButton");
            interfaceC3048aMo12172C.mo12271u(634381656);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(addANote) | interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(interfaceC77835d);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: qw2.v
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C63325x.m196917r(addANote, tracking, interfaceC77835d);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            EGDSButtonKt.m45617f(eGDSButtonAttributes, (Function0) objMo12199O, modifierM15206a, null, interfaceC3048aMo12172C, 384, 8);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: qw2.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C63325x.m196918s(addANote, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: r */
    public static final Unit m196917r(TripsUIItineraryActionButton tripsUIItineraryActionButton, InterfaceC74590v interfaceC74590v, InterfaceC77835d interfaceC77835d) {
        TripsUIClickstreamAnalytics tripsUIClickstreamAnalyticsM191738b = C61364d1.m191738b(tripsUIItineraryActionButton);
        if (tripsUIClickstreamAnalyticsM191738b != null) {
            interfaceC74590v.track(m196919t(tripsUIClickstreamAnalyticsM191738b), tripsUIClickstreamAnalyticsM191738b.getPayload());
        }
        TripsUINoteSheet tripsUINoteSheet = tripsUIItineraryActionButton.getAction().getTripsUIItineraryActionButtonAction().getTripsUINoteSheet();
        if (tripsUINoteSheet != null) {
            interfaceC77835d.publish(new C74257p0(new C74257p0.Payload(tripsUINoteSheet, true)));
        }
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final Unit m196918s(TripsUIItineraryActionButton tripsUIItineraryActionButton, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m196916q(tripsUIItineraryActionButton, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: t */
    public static final AddItineraryNoteSelected m196919t(TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
        return new AddItineraryNoteSelected(new Event(tripsUIClickstreamAnalytics.getDeprecatedEvent().getEgClickStreamEvent().getEventType(), tripsUIClickstreamAnalytics.getDeprecatedEvent().getEgClickStreamEvent().getEventCategory(), tripsUIClickstreamAnalytics.getDeprecatedEvent().getEgClickStreamEvent().getEventName(), tripsUIClickstreamAnalytics.getDeprecatedEvent().getEgClickStreamEvent().getEventVersion(), tripsUIClickstreamAnalytics.getDeprecatedEvent().getEgClickStreamEvent().getActionLocation(), null, null, null, 224, null));
    }
}
