package eu2;

import androidx.compose.foundation.C2654u;
import androidx.compose.foundation.layout.BoxKt;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2024l;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2066z0;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expediagroup.egds.components.core.composables.C18449p0;
import com.expediagroup.egds.tokens.C18518c;
import db2.AbstractC21564u;
import db2.C21563t;
import dd3.AbstractC21641d;
import dd3.AbstractC21644g;
import du3.C23268a;
import eu2.C25710c0;
import eu2.InterfaceC25712d0;
import i60.TripsEducationCardQuery;
import iw2.C35696j;
import k60.TripsUICreateNewTripSheetAction;
import kb2.TripsViewData;
import kotlin.C20488n0;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53482q;
import kotlin.C53504v1;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C90423g0;
import kotlin.InterfaceC53426d3;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.xz3;
import org.jetbrains.annotations.NotNull;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import pt2.AbstractC60971a;
import rz2.C66903q;
import s30.TripsButton;
import s30.TripsButtonFields;
import s30.TripsInlineActionToast;
import s30.TripsNavigateToViewAction;
import s30.TripsToast;
import s72.C68042r;
import tv2.C74247k0;
import tv2.C74272x;
import tv2.C74274z;
import tv2.TripsToastSignalPayload;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import uz2.AbstractC76863d;
import vj0.InterfaceC77835d;
import wt2.InterfaceC80868c;
import xv2.C84037a;
import xv3.InterfaceC84103o0;

/* compiled from: TripsEducationCard.kt */
@Metadata(m122959d1 = {"\u0000l\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u001a7\u0010\b\u001a\u00020\u00062\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\b\u0010\t\u001a7\u0010\f\u001a\u00020\u00062\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\u0004H\u0007¢\u0006\u0004\b\f\u0010\t\u001a5\u0010\u0011\u001a\u00020\u00062\b\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\u0004H\u0001¢\u0006\u0004\b\u0011\u0010\u0012\u001aE\u0010\u0015\u001a\u00020\u00062\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00132\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\u0015\u0010\u0016\u001a)\u0010\u001a\u001a\u00020\u00062\b\b\u0002\u0010\u0018\u001a\u00020\u00172\u000e\b\u0002\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00060\u0013H\u0007¢\u0006\u0004\b\u001a\u0010\u001b\u001a9\u0010\u001e\u001a\u00020\u00062\u0006\u0010\u001d\u001a\u00020\u001c2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u00132\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00060\u0004H\u0003¢\u0006\u0004\b\u001e\u0010\u001f\u001aG\u0010%\u001a\u00020\u00062\b\b\u0002\u0010\u0018\u001a\u00020\u00172\u0006\u0010!\u001a\u00020 2\n\b\u0002\u0010\"\u001a\u0004\u0018\u00010 2\n\b\u0002\u0010$\u001a\u0004\u0018\u00010#2\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00060\u0013H\u0007¢\u0006\u0004\b%\u0010&\u001a\u000f\u0010'\u001a\u00020\u0006H\u0007¢\u0006\u0004\b'\u0010(\u001a\u000f\u0010*\u001a\u00020)H\u0003¢\u0006\u0004\b*\u0010+¨\u0006.²\u0006\u000e\u0010-\u001a\u00020,8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Li60/a$d;", "state", "Lkotlin/Function1;", "Lpt2/a;", "", "interactionHandler", "u", "(Ln0/d3;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lwt2/c;", "navHandler", "C", "Lkb2/k2;", "tripsViewData", "Lvj0/d;", "signalProvider", "N", "(Lkb2/k2;Lvj0/d;Lkotlin/jvm/functions/Function1;)V", "Lkotlin/Function0;", "onCreateNewTrip", "t", "(Ln0/d3;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Landroidx/compose/ui/Modifier;", "modifier", "content", "A", "(Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;II)V", "Li60/a$f;", "tripsEducationCardFragment", "s", "(Li60/a$f;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", "heading", "subHeading", "Li60/a$b;", "button", "p", "(Landroidx/compose/ui/Modifier;Ljava/lang/String;Ljava/lang/String;Li60/a$b;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;II)V", "K", "(Landroidx/compose/runtime/a;I)V", "Leu2/d0;", "P", "(Landroidx/compose/runtime/a;I)Leu2/d0;", "", "showDrawer", "trips_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: eu2.c0 */
/* loaded from: classes2.dex */
public final class C25710c0 {

    /* compiled from: TripsEducationCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: eu2.c0$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC53426d3<AbstractC76863d<TripsEducationCardQuery.Data>> f92958d;

        /* renamed from: e */
        public final /* synthetic */ Function0<Unit> f92959e;

        /* renamed from: f */
        public final /* synthetic */ Function1<InterfaceC80868c, Unit> f92960f;

        /* compiled from: TripsEducationCard.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: eu2.c0$a$a, reason: collision with other inner class name */
        public static final class C89667a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ TripsEducationCardQuery.TripsEducationCard f92961d;

            /* renamed from: e */
            public final /* synthetic */ Function0<Unit> f92962e;

            /* renamed from: f */
            public final /* synthetic */ Function1<InterfaceC80868c, Unit> f92963f;

            /* JADX WARN: Multi-variable type inference failed */
            public C89667a(TripsEducationCardQuery.TripsEducationCard tripsEducationCard, Function0<Unit> function0, Function1<? super InterfaceC80868c, Unit> function1) {
                this.f92961d = tripsEducationCard;
                this.f92962e = function0;
                this.f92963f = function1;
            }

            /* renamed from: a */
            public final void m76387a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1864926138, i14, -1, "com.eg.shareduicomponents.trips.educationCard.TripsEducationCard.<anonymous>.<anonymous>.<anonymous> (TripsEducationCard.kt:198)");
                }
                C25710c0.m76376s(this.f92961d, this.f92962e, this.f92963f, interfaceC3048a, 0);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m76387a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public a(InterfaceC53426d3<? extends AbstractC76863d<TripsEducationCardQuery.Data>> interfaceC53426d3, Function0<Unit> function0, Function1<? super InterfaceC80868c, Unit> function1) {
            this.f92958d = interfaceC53426d3;
            this.f92959e = function0;
            this.f92960f = function1;
        }

        /* renamed from: h */
        public static final Unit m76385h(TripsEducationCardQuery.TripsEducationCard tripsEducationCard, InterfaceC77038w semantics) {
            Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
            String accessibility = tripsEducationCard.getAccessibility();
            if (accessibility != null) {
                C77035t.m241632d0(semantics, accessibility);
            }
            return Unit.f159932a;
        }

        /* renamed from: g */
        public final void m76386g(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-611806672, i14, -1, "com.eg.shareduicomponents.trips.educationCard.TripsEducationCard.<anonymous> (TripsEducationCard.kt:181)");
            }
            AbstractC76863d<TripsEducationCardQuery.Data> value = this.f92958d.getValue();
            if (value instanceof AbstractC76863d.Loading) {
                interfaceC3048a.mo12271u(1204782692);
                C25710c0.m76342A(null, C25707b.f92937a.m76334a(), interfaceC3048a, 48, 1);
                interfaceC3048a.mo12262r();
            } else if (value instanceof AbstractC76863d.Success) {
                interfaceC3048a.mo12271u(1204963143);
                TripsEducationCardQuery.Data dataMo240752a = this.f92958d.getValue().mo240752a();
                final TripsEducationCardQuery.TripsEducationCard tripsEducationCard = dataMo240752a != null ? dataMo240752a.getTripsEducationCard() : null;
                if (tripsEducationCard != null) {
                    Function0<Unit> function0 = this.f92959e;
                    Function1<InterfaceC80868c, Unit> function1 = this.f92960f;
                    Modifier.Companion companion = Modifier.INSTANCE;
                    interfaceC3048a.mo12271u(1177251315);
                    boolean zMo12203Q = interfaceC3048a.mo12203Q(tripsEducationCard);
                    Object objMo12199O = interfaceC3048a.mo12199O();
                    if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                        objMo12199O = new Function1() { // from class: eu2.b0
                            @Override // kotlin.jvm.functions.Function1
                            public final Object invoke(Object obj) {
                                return C25710c0.a.m76385h(tripsEducationCard, (InterfaceC77038w) obj);
                            }
                        };
                        interfaceC3048a.mo12187I(objMo12199O);
                    }
                    interfaceC3048a.mo12262r();
                    C25710c0.m76342A(C77028m.m241498f(companion, false, (Function1) objMo12199O, 1, null), C76975c.m241308e(1864926138, true, new C89667a(tripsEducationCard, function0, function1), interfaceC3048a, 54), interfaceC3048a, 48, 0);
                    Unit unit = Unit.f159932a;
                }
                interfaceC3048a.mo12262r();
            } else {
                interfaceC3048a.mo12271u(1205657729);
                interfaceC3048a.mo12262r();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m76386g(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: TripsEducationCard.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.trips.educationCard.TripsEducationCardKt$TripsEducationCard$6$1", m123675f = "TripsEducationCard.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: eu2.c0$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f92964d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f92965e;

        /* renamed from: f */
        public final /* synthetic */ TripsEducationCardQuery.TripsEducationCard f92966f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC74590v interfaceC74590v, TripsEducationCardQuery.TripsEducationCard tripsEducationCard, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f92965e = interfaceC74590v;
            this.f92966f = tripsEducationCard;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f92965e, this.f92966f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f92964d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C84037a.m264406c(this.f92965e, this.f92966f.getAnalytics().getClientSideImpressionEventAnalytics(), null, 2, null);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: TripsEducationCard.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: eu2.c0$c */
    public /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f92967a;

        static {
            int[] iArr = new int[xz3.values().length];
            try {
                iArr[xz3.f206464h.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f92967a = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005a  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005c  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0070  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00ea  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:53:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:58:? A[RETURN, SYNTHETIC] */
    /* renamed from: A */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m76342A(androidx.compose.p019ui.Modifier r24, kotlin.jvm.functions.Function2<? super androidx.compose.runtime.InterfaceC3048a, ? super java.lang.Integer, kotlin.Unit> r25, androidx.compose.runtime.InterfaceC3048a r26, final int r27, final int r28) {
        /*
            Method dump skipped, instructions count: 344
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: eu2.C25710c0.m76342A(androidx.compose.ui.Modifier, kotlin.jvm.functions.Function2, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: B */
    public static final Unit m76343B(Modifier modifier, Function2 function2, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m76342A(modifier, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: C */
    public static final void m76344C(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<TripsEducationCardQuery.Data>> state, @NotNull final Function1<? super InterfaceC80868c, Unit> navHandler, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(navHandler, "navHandler");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1458798289);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(navHandler) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1458798289, i15, -1, "com.eg.shareduicomponents.trips.educationCard.TripsEducationCardComponent (TripsEducationCard.kt:117)");
            }
            interfaceC3048aMo12172C.mo12271u(-757748705);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            final InterfaceC77835d interfaceC77835d = (InterfaceC77835d) interfaceC3048aMo12172C.mo12231e(C66903q.m209713L());
            interfaceC3048aMo12172C.mo12271u(-757743502);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = new Function0() { // from class: eu2.m
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C25710c0.m76351J(interfaceC53449i1);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            m76377t(state, (Function0) objMo12199O2, navHandler, interfaceC3048aMo12172C, (i15 & 14) | 48 | ((i15 << 3) & 896));
            if (m76349H(interfaceC53449i1)) {
                AbstractC21564u.Creation creation = new AbstractC21564u.Creation(AbstractC46506w0.INSTANCE.m146517a());
                interfaceC3048aMo12172C.mo12271u(-757736973);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: eu2.s
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C25710c0.m76345D(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                Function0 function0 = (Function0) objMo12199O3;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-757735211);
                boolean zMo12203Q = ((i15 & 112) == 32) | interfaceC3048aMo12172C.mo12203Q(interfaceC77835d);
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O4 == companion.m12453a()) {
                    objMo12199O4 = new Function1() { // from class: eu2.t
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C25710c0.m76346E(interfaceC77835d, navHandler, (TripsViewData) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                Function1 function1 = (Function1) objMo12199O4;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-757731285);
                boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(interfaceC77835d);
                Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q2 || objMo12199O5 == companion.m12453a()) {
                    objMo12199O5 = new Function0() { // from class: eu2.u
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C25710c0.m76347F(interfaceC77835d, interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                }
                interfaceC3048aMo12172C.mo12262r();
                C21563t.m63319l(null, null, creation, function0, function1, (Function0) objMo12199O5, interfaceC3048aMo12172C, 3072, 3);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: eu2.v
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25710c0.m76348G(state, navHandler, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: D */
    public static final Unit m76345D(InterfaceC53449i1 interfaceC53449i1) {
        m76350I(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m76346E(InterfaceC77835d interfaceC77835d, Function1 function1, TripsViewData tripsViewData) {
        m76355N(tripsViewData, interfaceC77835d, function1);
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final Unit m76347F(InterfaceC77835d interfaceC77835d, InterfaceC53449i1 interfaceC53449i1) {
        interfaceC77835d.publish(C74274z.f300130a.m234048c());
        m76350I(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: G */
    public static final Unit m76348G(InterfaceC53426d3 interfaceC53426d3, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m76344C(interfaceC53426d3, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final boolean m76349H(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: I */
    public static final void m76350I(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: J */
    public static final Unit m76351J(InterfaceC53449i1 interfaceC53449i1) {
        m76350I(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final void m76352K(InterfaceC3048a interfaceC3048a, final int i14) {
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-138312397);
        if (i14 == 0 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-138312397, i14, -1, "com.eg.shareduicomponents.trips.educationCard.TripsEducationCardLoader (TripsEducationCard.kt:309)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i15 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7352o(companion, c18518c.m48128C5(interfaceC3048aMo12172C, i15), 0.0f, 0.0f, c18518c.m48136D5(interfaceC3048aMo12172C, i15), 6, null), "TripsEducationCardLoader");
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7207h = BoxKt.m7207h(companion2.m12812o(), false);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C2024l c2024l = C2024l.f10204a;
            Modifier modifierM7644e = C2066z0.m7644e(C2043r1.m7573h(companion, 0.0f, 1, null), 0.0f, c18518c.m48477u5(interfaceC3048aMo12172C, i15), 1, null);
            C2008g c2008g = C2008g.f10113a;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(c2008g.m7434o(c18518c.m48112A5(interfaceC3048aMo12172C, i15)), companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7644e);
            Function0<InterfaceC3377c> function0M14357a2 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a2);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a2 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            AbstractC21641d.a aVar = AbstractC21641d.a.f74838a;
            AbstractC21644g.b.Primary primary = new AbstractC21644g.b.Primary(aVar);
            C25707b c25707b = C25707b.f92937a;
            C18449p0.m46232b(false, primary, null, 0, false, null, null, null, c25707b.m76336c(), interfaceC3048aMo12172C, (AbstractC21644g.b.Primary.f74855d << 3) | 100663302, 252);
            C18449p0.m46232b(false, new AbstractC21644g.b.Secondary(aVar), null, 0, false, null, null, null, c25707b.m76337d(), interfaceC3048aMo12172C, (AbstractC21644g.b.Secondary.f74857d << 3) | 100663302, 252);
            interfaceC3048aMo12172C.mo12244l();
            Modifier modifierM7644e2 = C2066z0.m7644e(C2043r1.m7573h(C2043r1.m7574i(companion, c18518c.m48404l4(interfaceC3048aMo12172C, i15)), 0.0f, 1, null), 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i15), 1, null);
            InterfaceC3321k0 interfaceC3321k0M7539a2 = C2036p.m7539a(c2008g.m7421b(), companion2.m12808k(), interfaceC3048aMo12172C, 6);
            int iM167445a3 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i3 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f3 = C3093f.m12883f(interfaceC3048aMo12172C, modifierM7644e2);
            Function0<InterfaceC3377c> function0M14357a3 = companion3.m14357a();
            if (interfaceC3048aMo12172C.mo12178E() == null) {
                C53447i.m167447c();
            }
            interfaceC3048aMo12172C.mo12250n();
            if (interfaceC3048aMo12172C.getInserting()) {
                interfaceC3048aMo12172C.mo12213V(function0M14357a3);
            } else {
                interfaceC3048aMo12172C.mo12241j();
            }
            InterfaceC3048a interfaceC3048aM167455a3 = C53451i3.m167455a(interfaceC3048aMo12172C);
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC3321k0M7539a2, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a3, interfaceC53486rMo12239i3, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b3 = companion3.m14358b();
            if (interfaceC3048aM167455a3.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a3.mo12199O(), Integer.valueOf(iM167445a3))) {
                interfaceC3048aM167455a3.mo12187I(Integer.valueOf(iM167445a3));
                interfaceC3048aM167455a3.mo12235g(Integer.valueOf(iM167445a3), function2M14358b3);
            }
            C53451i3.m167457c(interfaceC3048aM167455a3, modifierM12883f3, companion3.m14362f());
            C20488n0.m59765b(c2044s.mo7548c(companion, companion2.m12804g()), interfaceC3048aMo12172C, 0, 0);
            interfaceC3048aMo12172C.mo12244l();
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: eu2.p
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25710c0.m76353L(i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: L */
    public static final Unit m76353L(int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m76352K(interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: N */
    public static final void m76355N(TripsViewData tripsViewData, @NotNull InterfaceC77835d signalProvider, @NotNull final Function1<? super InterfaceC80868c, Unit> navHandler) {
        final TripsToast toast;
        TripsInlineActionToast.Button button;
        TripsButton tripsButton;
        TripsButtonFields tripsButtonFields;
        Intrinsics.checkNotNullParameter(signalProvider, "signalProvider");
        Intrinsics.checkNotNullParameter(navHandler, "navHandler");
        String primary = null;
        xz3 status = tripsViewData != null ? tripsViewData.getStatus() : null;
        if ((status == null ? -1 : c.f92967a[status.ordinal()]) == 1) {
            signalProvider.publish(C74274z.f300130a.m234046a());
            signalProvider.publish(new C74272x());
        } else {
            signalProvider.publish(C74274z.f300130a.m234047b());
        }
        if (tripsViewData == null || (toast = tripsViewData.getToast()) == null) {
            return;
        }
        String primary2 = toast.getPrimary();
        TripsInlineActionToast tripsInlineActionToast = toast.getTripsInlineActionToast();
        if (tripsInlineActionToast != null && (button = tripsInlineActionToast.getButton()) != null && (tripsButton = button.getTripsButton()) != null && (tripsButtonFields = tripsButton.getTripsButtonFields()) != null) {
            primary = tripsButtonFields.getPrimary();
        }
        signalProvider.publish(new C74247k0(new TripsToastSignalPayload(primary2, primary, null, null, new Function0() { // from class: eu2.x
            @Override // kotlin.jvm.functions.Function0
            public final Object invoke() {
                return C25710c0.m76356O(toast, navHandler);
            }
        }, null, false, null, 236, null)));
    }

    /* renamed from: O */
    public static final Unit m76356O(TripsToast tripsToast, Function1 function1) {
        String viewUrl;
        TripsNavigateToViewAction tripsNavigateToViewActionM106772j = C35696j.m106772j(tripsToast);
        if (tripsNavigateToViewActionM106772j != null && (viewUrl = tripsNavigateToViewActionM106772j.getViewUrl()) != null) {
            function1.invoke(new InterfaceC80868c.e(viewUrl, false, false, false, false, 30, null));
        }
        return Unit.f159932a;
    }

    /* renamed from: P */
    public static final InterfaceC25712d0 m76357P(InterfaceC3048a interfaceC3048a, int i14) {
        interfaceC3048a.mo12271u(-1678157557);
        if (C3049b.m12463J()) {
            C3049b.m12472S(-1678157557, i14, -1, "com.eg.shareduicomponents.trips.educationCard.useTripsEducationCardTheme (TripsEducationCard.kt:347)");
        }
        InterfaceC25712d0 interfaceC25712d0 = C2654u.m10476a(interfaceC3048a, 0) ? InterfaceC25712d0.a.f92976a : InterfaceC25712d0.b.f92977a;
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return interfaceC25712d0;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:102:0x02e4  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x02f0  */
    /* JADX WARN: Removed duplicated region for block: B:108:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x0088  */
    /* JADX WARN: Removed duplicated region for block: B:48:0x008b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00b2  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00c2  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x0109  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0119  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x01d8  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x01dd  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x0255  */
    /* JADX WARN: Type inference failed for: r6v3 */
    /* JADX WARN: Type inference failed for: r6v4, types: [int] */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* renamed from: p */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m76373p(androidx.compose.p019ui.Modifier r42, @org.jetbrains.annotations.NotNull final java.lang.String r43, java.lang.String r44, i60.TripsEducationCardQuery.Button r45, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function0<kotlin.Unit> r46, androidx.compose.runtime.InterfaceC3048a r47, final int r48, final int r49) {
        /*
            Method dump skipped, instructions count: 767
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: eu2.C25710c0.m76373p(androidx.compose.ui.Modifier, java.lang.String, java.lang.String, i60.a$b, kotlin.jvm.functions.Function0, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: q */
    public static final Unit m76374q(TripsEducationCardQuery.Button button, InterfaceC74590v interfaceC74590v, Function0 function0) {
        TripsUICreateNewTripSheetAction tripsUICreateNewTripSheetAction = button.getTripsUIEducationActionButton().getAction().getTripsUIEducationAction().getTripsUICreateNewTripSheetAction();
        if (tripsUICreateNewTripSheetAction != null) {
            C68042r.m213549l(interfaceC74590v, tripsUICreateNewTripSheetAction.getAnalytics().getClientSideAnalytics());
            function0.invoke();
        }
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m76375r(Modifier modifier, String str, String str2, TripsEducationCardQuery.Button button, Function0 function0, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m76373p(modifier, str, str2, button, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: s */
    public static final void m76376s(final TripsEducationCardQuery.TripsEducationCard tripsEducationCard, Function0<Unit> function0, Function1<? super InterfaceC80868c, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        final Function0<Unit> function02;
        final Function1<? super InterfaceC80868c, Unit> function12;
        InterfaceC3048a interfaceC3048a2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-95388343);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(tripsEducationCard) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        int i16 = i15;
        if ((i16 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
            interfaceC3048a2 = interfaceC3048aMo12172C;
            function02 = function0;
            function12 = function1;
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-95388343, i16, -1, "com.eg.shareduicomponents.trips.educationCard.TripsEducationCard (TripsEducationCard.kt:234)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(-1109796889);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(tripsEducationCard);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new b(tracking, tripsEducationCard, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            Modifier.Companion companion = Modifier.INSTANCE;
            C18518c c18518c = C18518c.f60317a;
            int i17 = C18518c.f60318b;
            m76373p(C1998d1.m7352o(companion, c18518c.m48128C5(interfaceC3048aMo12172C, i17), c18518c.m48152F5(interfaceC3048aMo12172C, i17), 0.0f, c18518c.m48493w5(interfaceC3048aMo12172C, i17), 4, null), tripsEducationCard.getHeading(), tripsEducationCard.getSubheading(), tripsEducationCard.getButton(), function0, interfaceC3048aMo12172C, (i16 << 9) & 57344, 0);
            function02 = function0;
            function12 = function1;
            C25726l.m76422h(C3519q2.m15206a(C2066z0.m7644e(companion, 0.0f, c18518c.m48112A5(interfaceC3048aMo12172C, i17), 1, null), "TripEducationCardCarousel"), tripsEducationCard.getEducationCardsCarousel().getTripsUIEducationCardsCarousel().m115862a(), function12, interfaceC3048aMo12172C, i16 & 896, 0);
            interfaceC3048a2 = interfaceC3048aMo12172C;
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048a2.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: eu2.n
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25710c0.m76381x(tripsEducationCard, function02, function12, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: t */
    public static final void m76377t(final InterfaceC53426d3<? extends AbstractC76863d<TripsEducationCardQuery.Data>> interfaceC53426d3, final Function0<Unit> function0, final Function1<? super InterfaceC80868c, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-338546960);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(interfaceC53426d3) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-338546960, i15, -1, "com.eg.shareduicomponents.trips.educationCard.TripsEducationCard (TripsEducationCard.kt:178)");
            }
            C53482q.m167585a(C25718g0.m76401f().m167645d(m76357P(interfaceC3048aMo12172C, 0)), C76975c.m241308e(-611806672, true, new a(interfaceC53426d3, function0, function1), interfaceC3048aMo12172C, 54), interfaceC3048aMo12172C, C53504v1.f214261i | 48);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: eu2.w
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25710c0.m76380w(interfaceC53426d3, function0, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: u */
    public static final void m76378u(@NotNull final InterfaceC53426d3<? extends AbstractC76863d<TripsEducationCardQuery.Data>> state, @NotNull final Function1<? super AbstractC60971a, Unit> interactionHandler, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(interactionHandler, "interactionHandler");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1449307556);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(state) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(interactionHandler) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1449307556, i15, -1, "com.eg.shareduicomponents.trips.educationCard.TripsEducationCard (TripsEducationCard.kt:89)");
            }
            interfaceC3048aMo12172C.mo12271u(-1109951354);
            int i16 = i15 & 112;
            boolean z14 = i16 == 32;
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new Function0() { // from class: eu2.y
                    @Override // kotlin.jvm.functions.Function0
                    public final Object invoke() {
                        return C25710c0.m76379v(interactionHandler);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            Function0 function0 = (Function0) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(-1109947343);
            boolean z15 = i16 == 32;
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: eu2.z
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C25710c0.m76382y(interactionHandler, (InterfaceC80868c) obj);
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            m76377t(state, function0, (Function1) objMo12199O2, interfaceC3048aMo12172C, i15 & 14);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: eu2.a0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C25710c0.m76383z(state, interactionHandler, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: v */
    public static final Unit m76379v(Function1 function1) {
        function1.invoke(new AbstractC60971a.CreateNewTripAction(null, 1, null));
        return Unit.f159932a;
    }

    /* renamed from: w */
    public static final Unit m76380w(InterfaceC53426d3 interfaceC53426d3, Function0 function0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m76377t(interfaceC53426d3, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final Unit m76381x(TripsEducationCardQuery.TripsEducationCard tripsEducationCard, Function0 function0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m76376s(tripsEducationCard, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: y */
    public static final Unit m76382y(Function1 function1, InterfaceC80868c it) {
        Intrinsics.checkNotNullParameter(it, "it");
        function1.invoke(new AbstractC60971a.UILinkNavigationAction(null, it));
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m76383z(InterfaceC53426d3 interfaceC53426d3, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m76378u(interfaceC53426d3, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
