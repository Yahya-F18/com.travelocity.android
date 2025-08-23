package cw2;

import a03.C0083j;
import android.content.res.Resources;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.bex.graphqlmodels.egds.fragment.Icon;
import du3.C23268a;
import ib0.TripsUIUpdateTripItemDatesPrimer;
import java.util.Map;
import k50.TripsUIClickstreamAnalytics;
import ke.UisPrimeClientSideAnalytics;
import kotlin.C53512x1;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.SourceDebugExtension;
import qn0.ChangeAllDatesPresented;
import qn0.Event;
import rn0.ChangeAllDatesSelected;
import t50.TripsUIButton;
import t50.TripsUIDateSelectorAttributes;
import tz2.InterfaceC74590v;
import ub0.TripsUIBulkFlexibleChangeDatesButton;
import xv2.C84037a;
import xv3.InterfaceC84103o0;
import zz2.C89027h;

/* compiled from: TripsUIBulkFlexibleChangeDatesButton.kt */
@Metadata(m122959d1 = {"\u0000|\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\t\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\u001ar\u0010\u0010\u001a\u00020\n2\b\b\u0002\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u00022+\u0010\u000b\u001a'\u0012\u001d\u0012\u001b\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00060\u0005¢\u0006\f\b\u0007\u0012\b\b\b\u0012\u0004\b\b(\t\u0012\u0004\u0012\u00020\n0\u00042\"\b\u0002\u0010\u000f\u001a\u001c\u0012\u0006\u0012\u0004\u0018\u00010\f\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u000e\u0012\u0004\u0012\u00020\u000e0\r0\u0004H\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u001f\u0010\u0016\u001a\u00020\n2\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u0014H\u0003¢\u0006\u0004\b\u0016\u0010\u0017\u001a\u0013\u0010\u0019\u001a\u00020\u0018*\u00020\u0014H\u0002¢\u0006\u0004\b\u0019\u0010\u001a\u001a\u0013\u0010\u001c\u001a\u00020\u001b*\u00020\u0014H\u0002¢\u0006\u0004\b\u001c\u0010\u001d\"\u001a\u0010!\u001a\u0004\u0018\u00010\u000e*\u00020\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u001f\u0010 \"\u001a\u0010#\u001a\u0004\u0018\u00010\u000e*\u00020\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\"\u0010 \"\u001a\u0010'\u001a\u0004\u0018\u00010$*\u00020\u001e8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&\"\u001a\u0010*\u001a\u0004\u0018\u00010\u0014*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)\"\u0018\u0010.\u001a\u00020+*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b,\u0010-\"\u0018\u00102\u001a\u00020/*\u00020\u00028BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b0\u00101¨\u00065²\u0006\u000e\u00104\u001a\u0002038\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"La03/j;", "viewModule", "Lub0/p;", "tripsUIBulkFlexibleChangeDatesButton", "Lkotlin/Function1;", "", "Ltv2/l0;", "Lkotlin/ParameterName;", "name", "signal", "", "onResult", "", "", "", "getDuration", "g", "(La03/j;Lub0/p;Lkotlin/jvm/functions/Function1;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;II)V", "Ltz2/v;", "tracking", "Lk50/c;", "analytics", "e", "(Ltz2/v;Lk50/c;Landroidx/compose/runtime/a;I)V", "Lqn0/a;", "t", "(Lk50/c;)Lqn0/a;", "Lrn0/a;", "u", "(Lk50/c;)Lrn0/a;", "Lub0/p$a;", "p", "(Lub0/p$a;)Ljava/lang/String;", "primary", "r", "token", "Lke/m4;", "n", "(Lub0/p$a;)Lke/m4;", "clickAnalytics", "o", "(Lub0/p;)Lk50/c;", "clickStreamAnalytics", "Lib0/e;", "q", "(Lub0/p;)Lib0/e;", "primer", "Lt50/a2;", "s", "(Lub0/p;)Lt50/a2;", "tripsUIDateSelectorAttributes", "", "showDateSelector", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: cw2.d0 */
/* loaded from: classes2.dex */
public final class C20847d0 {

    /* compiled from: TripsUIBulkFlexibleChangeDatesButton.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.tripItems.changeDates.TripsUIBulkFlexibleChangeDatesButtonKt$TrackClickStreamImpressionAnalytics$1$1", m123675f = "TripsUIBulkFlexibleChangeDatesButton.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: cw2.d0$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f71832d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f71833e;

        /* renamed from: f */
        public final /* synthetic */ TripsUIClickstreamAnalytics f71834f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC74590v interfaceC74590v, TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f71833e = interfaceC74590v;
            this.f71834f = tripsUIClickstreamAnalytics;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f71833e, this.f71834f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f71832d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            this.f71833e.track(C20847d0.m60958t(this.f71834f), this.f71834f.getPayload());
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsUIBulkFlexibleChangeDatesButton.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: cw2.d0$b */
    public /* synthetic */ class b extends FunctionReferenceImpl implements Function1<Long, Map<String, ? extends String>> {

        /* renamed from: d */
        public static final b f71835d = new b();

        public b() {
            super(1, C89027h.class, "getLoadingDurationData", "getLoadingDurationData(Ljava/lang/Long;)Ljava/util/Map;", 1);
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public final Map<String, String> invoke(Long l14) {
            return C89027h.m279694a(l14);
        }
    }

    /* renamed from: e */
    public static final void m60943e(final InterfaceC74590v interfaceC74590v, final TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-72530513);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(tripsUIClickstreamAnalytics) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-72530513, i15, -1, "com.eg.shareduicomponents.trips.tripItems.changeDates.TrackClickStreamImpressionAnalytics (TripsUIBulkFlexibleChangeDatesButton.kt:101)");
            }
            interfaceC3048aMo12172C.mo12271u(469730054);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(interfaceC74590v) | ((i15 & 112) == 32);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(interfaceC74590v, tripsUIClickstreamAnalytics, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(tripsUIClickstreamAnalytics, (Function2) objMo12199O, interfaceC3048aMo12172C, (i15 >> 3) & 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: cw2.z
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C20847d0.m60944f(interfaceC74590v, tripsUIClickstreamAnalytics, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f */
    public static final Unit m60944f(InterfaceC74590v interfaceC74590v, TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m60943e(interfaceC74590v, tripsUIClickstreamAnalytics, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:12:0x0035  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0095  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x00b4  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00e5  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00fe  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x01ba  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0226  */
    /* JADX WARN: Removed duplicated region for block: B:96:? A[RETURN, SYNTHETIC] */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m60945g(a03.C0083j r28, @org.jetbrains.annotations.NotNull final ub0.TripsUIBulkFlexibleChangeDatesButton r29, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super java.util.List<? extends tv2.AbstractC74249l0<?>>, kotlin.Unit> r30, kotlin.jvm.functions.Function1<? super java.lang.Long, ? extends java.util.Map<java.lang.String, java.lang.String>> r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 566
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cw2.C20847d0.m60945g(a03.j, ub0.p, kotlin.jvm.functions.Function1, kotlin.jvm.functions.Function1, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final boolean m60946h(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: i */
    public static final void m60947i(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: j */
    public static final Unit m60948j(InterfaceC74590v interfaceC74590v, TripsUIBulkFlexibleChangeDatesButton tripsUIBulkFlexibleChangeDatesButton, InterfaceC53449i1 interfaceC53449i1) {
        m60947i(interfaceC53449i1, true);
        C84037a.m264407d(interfaceC74590v, m60952n(tripsUIBulkFlexibleChangeDatesButton.getButton()), null, null, 6, null);
        TripsUIClickstreamAnalytics tripsUIClickstreamAnalyticsM60953o = m60953o(tripsUIBulkFlexibleChangeDatesButton);
        if (tripsUIClickstreamAnalyticsM60953o != null) {
            interfaceC74590v.track(m60959u(tripsUIClickstreamAnalyticsM60953o), tripsUIClickstreamAnalyticsM60953o.getPayload());
        }
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m60949k(InterfaceC53449i1 interfaceC53449i1) {
        m60947i(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m60950l(C0083j c0083j, TripsUIBulkFlexibleChangeDatesButton tripsUIBulkFlexibleChangeDatesButton, Function1 function1, Function1 function12, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) throws Resources.NotFoundException {
        m60945g(c0083j, tripsUIBulkFlexibleChangeDatesButton, function1, function12, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final UisPrimeClientSideAnalytics m60952n(TripsUIBulkFlexibleChangeDatesButton.Button button) {
        TripsUIButton.ClickAnalytics clickAnalytics = button.getTripsUISecondaryButton().getTripsUIButton().getClickAnalytics();
        if (clickAnalytics != null) {
            return clickAnalytics.getUisPrimeClientSideAnalytics();
        }
        return null;
    }

    /* renamed from: o */
    public static final TripsUIClickstreamAnalytics m60953o(TripsUIBulkFlexibleChangeDatesButton tripsUIBulkFlexibleChangeDatesButton) {
        TripsUIButton.ClickstreamAnalytics clickstreamAnalytics = tripsUIBulkFlexibleChangeDatesButton.getButton().getTripsUISecondaryButton().getTripsUIButton().getClickstreamAnalytics();
        if (clickstreamAnalytics != null) {
            return clickstreamAnalytics.getTripsUIClickstreamAnalytics();
        }
        return null;
    }

    /* renamed from: p */
    public static final String m60954p(TripsUIBulkFlexibleChangeDatesButton.Button button) {
        return button.getTripsUISecondaryButton().getTripsUIButton().getPrimary();
    }

    /* renamed from: q */
    public static final TripsUIUpdateTripItemDatesPrimer m60955q(TripsUIBulkFlexibleChangeDatesButton tripsUIBulkFlexibleChangeDatesButton) {
        return tripsUIBulkFlexibleChangeDatesButton.getDateSelector().getTripsUIBulkFlexibleChangeDateSelector().getPrimer().getTripsUIUpdateTripItemDatesPrimer();
    }

    /* renamed from: r */
    public static final String m60956r(TripsUIBulkFlexibleChangeDatesButton.Button button) {
        Icon icon;
        TripsUIButton.Icon icon2 = button.getTripsUISecondaryButton().getTripsUIButton().getIcon();
        if (icon2 == null || (icon = icon2.getIcon()) == null) {
            return null;
        }
        return icon.getToken();
    }

    /* renamed from: s */
    public static final TripsUIDateSelectorAttributes m60957s(TripsUIBulkFlexibleChangeDatesButton tripsUIBulkFlexibleChangeDatesButton) {
        return tripsUIBulkFlexibleChangeDatesButton.getDateSelector().getTripsUIBulkFlexibleChangeDateSelector().getDateSelectorAttributes().getTripsUIDateSelectorAttributes();
    }

    /* renamed from: t */
    public static final ChangeAllDatesPresented m60958t(TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
        return new ChangeAllDatesPresented(new Event(tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventType(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventCategory(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventName(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventVersion(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getActionLocation(), null, null, null, 224, null));
    }

    /* renamed from: u */
    public static final ChangeAllDatesSelected m60959u(TripsUIClickstreamAnalytics tripsUIClickstreamAnalytics) {
        return new ChangeAllDatesSelected(new rn0.Event(tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventType(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventCategory(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventName(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getEventVersion(), tripsUIClickstreamAnalytics.getClickstreamEvent().getTripsUIEGClickstreamEvent().getActionLocation(), null, null, null, 224, null));
    }
}
