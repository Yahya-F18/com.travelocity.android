package di1;

import android.content.Context;
import android.content.res.Resources;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2032n1;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2038p1;
import androidx.compose.foundation.layout.C2043r1;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.C2049t1;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.AndroidCompositionLocals_androidKt;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import ci1.ActivityRadioGroupDialog;
import ci1.ActivityTravelerSelectorDialog;
import ci1.Selection;
import com.bex.graphqlmodels.egds.fragment.Icon;
import com.expedia.bookings.androidcommon.mojo.adapters.extension.share.MJExtensionShareKt;
import com.expediagroup.egds.components.core.composables.C18465v0;
import com.expediagroup.egds.components.core.composables.C18470y;
import com.expediagroup.egds.tokens.C18518c;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import du3.C23268a;
import ge.EgdsGraphicText;
import java.util.List;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C53513x2;
import kotlin.C75356c;
import kotlin.C90423g0;
import kotlin.InterfaceC53449i1;
import kotlin.InterfaceC53450i2;
import kotlin.InterfaceC53486r;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.C41062e;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.AbstractC46506w0;
import md0.ActivityOfferFilterInput;
import md0.ActivitySelectedValueInput;
import md0.ActivityTicketInput;
import md0.uh1;
import md3.AbstractC52073a;
import md3.EnumC52075c;
import okhttp3.internal.p482ws.WebSocketProtocol;
import org.jetbrains.annotations.NotNull;
import p415lq.UIGraphicFragment;
import p707wk.ActivityFakeInputDialogTrigger;
import p707wk.Offers;
import pc3.EnumC59867a;
import qr1.C62959d;
import qr1.C62963h;
import rz2.C66903q;
import s72.C68036l;
import s72.C68042r;
import sb3.EnumC68191p;
import sb3.IconData;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xv3.InterfaceC84103o0;

/* compiled from: LXOfferSelectorCardNew.kt */
@Metadata(m122959d1 = {"\u0000f\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a3\u0010\u0007\u001a\u00020\u00052\u000e\u0010\u0002\u001a\n\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u00002\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u0001¢\u0006\u0004\b\u0007\u0010\b\u001a1\u0010\u000b\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00012\u0018\u0010\u0006\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0000\u0012\u0004\u0012\u00020\u00050\u0003H\u0003¢\u0006\u0004\b\u000b\u0010\f\u001a+\u0010\u000e\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00050\u0003H\u0003¢\u0006\u0004\b\u000e\u0010\f\u001a\u0017\u0010\u000f\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u0001H\u0003¢\u0006\u0004\b\u000f\u0010\u0010\u001a9\u0010\u0013\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00112\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00050\u0003H\u0003¢\u0006\u0004\b\u0013\u0010\u0014\u001a?\u0010\u0015\u001a\u00020\u00052\u0006\u0010\t\u001a\u00020\u00012\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00112\u0018\u0010\u0006\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0000\u0012\u0004\u0012\u00020\u00050\u0003H\u0003¢\u0006\u0004\b\u0015\u0010\u0014\u001a9\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00162\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00112\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\r\u0012\u0004\u0012\u00020\u00050\u0003H\u0003¢\u0006\u0004\b\u0018\u0010\u0019\u001a?\u0010\u001c\u001a\u00020\u00052\u0006\u0010\u001b\u001a\u00020\u001a2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00050\u00112\u0018\u0010\u0006\u001a\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\n0\u0000\u0012\u0004\u0012\u00020\u00050\u0003H\u0007¢\u0006\u0004\b\u001c\u0010\u001d\u001a=\u0010%\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u001e2\f\u0010!\u001a\b\u0012\u0004\u0012\u00020\u001e0 2\b\u0010#\u001a\u0004\u0018\u00010\"2\f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00050\u0011H\u0003¢\u0006\u0004\b%\u0010&\u001a!\u0010)\u001a\u00020\u00052\b\u0010(\u001a\u0004\u0018\u00010'2\u0006\u0010\u001f\u001a\u00020\u001eH\u0003¢\u0006\u0004\b)\u0010*¨\u0006.²\u0006\u000e\u0010,\u001a\u00020+8\n@\nX\u008a\u008e\u0002²\u0006\u000e\u0010-\u001a\u00020+8\n@\nX\u008a\u008e\u0002"}, m122960d2 = {"", "Lci1/v;", "selections", "Lkotlin/Function1;", "Lmd0/z2;", "", "onUpdate", "a0", "(Ljava/util/List;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "item", "Lmd0/c5;", "T", "(Lci1/v;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lmd0/u4;", "M", "K", "(Lci1/v;Landroidx/compose/runtime/a;I)V", "Lkotlin/Function0;", "onDismiss", "x", "(Lci1/v;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "B", "Lci1/a;", "radioDialog", "F", "(Lci1/a;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "Lci1/b;", "dialog", "I", "(Lci1/b;Lkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function1;Landroidx/compose/runtime/a;I)V", "", PillElement.JSON_PROPERTY_LABEL, "Ln0/i1;", "selected", "", MJExtensionShareKt.SHARE_TRIP_ICON_ID, "onClick", "e0", "(Ljava/lang/String;Ln0/i1;Ljava/lang/Integer;Lkotlin/jvm/functions/Function0;Landroidx/compose/runtime/a;I)V", "Lqr1/d;", IconElement.JSON_PROPERTY_ICON, "g0", "(Lqr1/d;Ljava/lang/String;Landroidx/compose/runtime/a;I)V", "", "showTravelerDialog", "showRadioDialog", "activities_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: di1.s1 */
/* loaded from: classes18.dex */
public final class C21944s1 {

    /* compiled from: LXOfferSelectorCardNew.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.activities.lx.pdp.offerComponent.presentation.LXOfferSelectorCardNewKt$OpenFullScreenDialogNew$1$1", m123675f = "LXOfferSelectorCardNew.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: di1.s1$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f75907d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f75908e;

        /* renamed from: f */
        public final /* synthetic */ ActivityRadioGroupDialog f75909f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC74590v interfaceC74590v, ActivityRadioGroupDialog activityRadioGroupDialog, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f75908e = interfaceC74590v;
            this.f75909f = activityRadioGroupDialog;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new a(this.f75908e, this.f75909f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ActivityFakeInputDialogTrigger.Analytics analytics;
            C23268a.m68194g();
            if (this.f75907d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC74590v interfaceC74590v = this.f75908e;
            ActivityFakeInputDialogTrigger trigger = this.f75909f.getTrigger();
            C68042r.m213549l(interfaceC74590v, (trigger == null || (analytics = trigger.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics());
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LXOfferSelectorCardNew.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.activities.lx.pdp.offerComponent.presentation.LXOfferSelectorCardNewKt$OpenTravelerSelectorDialogNew$1$1", m123675f = "LXOfferSelectorCardNew.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: di1.s1$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f75910d;

        /* renamed from: e */
        public final /* synthetic */ InterfaceC74590v f75911e;

        /* renamed from: f */
        public final /* synthetic */ ActivityTravelerSelectorDialog f75912f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC74590v interfaceC74590v, ActivityTravelerSelectorDialog activityTravelerSelectorDialog, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f75911e = interfaceC74590v;
            this.f75912f = activityTravelerSelectorDialog;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f75911e, this.f75912f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            ActivityFakeInputDialogTrigger.Analytics analytics;
            C23268a.m68194g();
            if (this.f75910d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC74590v interfaceC74590v = this.f75911e;
            ActivityFakeInputDialogTrigger trigger = this.f75912f.getTrigger();
            C68042r.m213549l(interfaceC74590v, (trigger == null || (analytics = trigger.getAnalytics()) == null) ? null : analytics.getClientSideAnalytics());
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: A */
    public static final Unit m64367A(Selection selection, Function0 function0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m64424x(selection, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: B */
    public static final void m64368B(final Selection selection, final Function0<Unit> function0, final Function1<? super List<ActivityTicketInput>, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1083053551);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(selection) ? 4 : 2) | i14;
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
                C3049b.m12472S(-1083053551, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.offerComponent.presentation.HandleTravellerDialog (LXOfferSelectorCardNew.kt:171)");
            }
            ActivityTravelerSelectorDialog onActivityTravelerSelectorDialog = selection.getOnActivityTravelerSelectorDialog();
            if (onActivityTravelerSelectorDialog != null) {
                interfaceC3048aMo12172C.mo12271u(-1572966841);
                int i16 = i15 & 112;
                boolean z14 = i16 == 32;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: di1.b1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C21944s1.m64369C(function0);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                Function0 function02 = (Function0) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-1572965610);
                boolean z15 = (i16 == 32) | ((i15 & 896) == 256);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: di1.c1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C21944s1.m64370D(function0, function1, (List) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                m64375I(onActivityTravelerSelectorDialog, function02, (Function1) objMo12199O2, interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: di1.d1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C21944s1.m64371E(selection, function0, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: C */
    public static final Unit m64369C(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: D */
    public static final Unit m64370D(Function0 function0, Function1 function1, List ticketList) {
        Intrinsics.checkNotNullParameter(ticketList, "ticketList");
        function0.invoke();
        function1.invoke(ticketList);
        return Unit.f159932a;
    }

    /* renamed from: E */
    public static final Unit m64371E(Selection selection, Function0 function0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m64368B(selection, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: F */
    public static final void m64372F(final ActivityRadioGroupDialog activityRadioGroupDialog, final Function0<Unit> function0, final Function1<? super ActivitySelectedValueInput, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1860891930);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(activityRadioGroupDialog) ? 4 : 2) | i14;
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
                C3049b.m12472S(1860891930, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.offerComponent.presentation.OpenFullScreenDialogNew (LXOfferSelectorCardNew.kt:187)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(782980307);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(activityRadioGroupDialog);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new a(tracking, activityRadioGroupDialog, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            interfaceC3048aMo12172C.mo12271u(782987821);
            boolean zMo12203Q2 = ((i15 & 896) == 256) | interfaceC3048aMo12172C.mo12203Q(activityRadioGroupDialog);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O2 = new Function1() { // from class: di1.v0
                    @Override // kotlin.jvm.functions.Function1
                    public final Object invoke(Object obj) {
                        return C21944s1.m64373G(function1, activityRadioGroupDialog, ((Integer) obj).intValue());
                    }
                };
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            interfaceC3048aMo12172C.mo12262r();
            C21949u0.m64459d(activityRadioGroupDialog, function0, (Function1) objMo12199O2, interfaceC3048aMo12172C, i15 & WebSocketProtocol.PAYLOAD_SHORT);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: di1.g1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C21944s1.m64374H(activityRadioGroupDialog, function0, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: G */
    public static final Unit m64373G(Function1 function1, ActivityRadioGroupDialog activityRadioGroupDialog, int i14) {
        String groupName = activityRadioGroupDialog.getRadioGroupData().getGroupName();
        String value = activityRadioGroupDialog.getRadioGroupData().m33701c().get(i14).getValue();
        if (value == null) {
            value = "";
        }
        function1.invoke(new ActivitySelectedValueInput(groupName, value));
        return Unit.f159932a;
    }

    /* renamed from: H */
    public static final Unit m64374H(ActivityRadioGroupDialog activityRadioGroupDialog, Function0 function0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m64372F(activityRadioGroupDialog, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: I */
    public static final void m64375I(@NotNull final ActivityTravelerSelectorDialog dialog, @NotNull final Function0<Unit> onDismiss, @NotNull final Function1<? super List<ActivityTicketInput>, Unit> onUpdate, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        Intrinsics.checkNotNullParameter(onDismiss, "onDismiss");
        Intrinsics.checkNotNullParameter(onUpdate, "onUpdate");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1682297849);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(dialog) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onDismiss) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onUpdate) ? 256 : 128;
        }
        if ((i15 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1682297849, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.offerComponent.presentation.OpenTravelerSelectorDialogNew (LXOfferSelectorCardNew.kt:215)");
            }
            InterfaceC74590v tracking = ((InterfaceC74591w) interfaceC3048aMo12172C.mo12231e(C66903q.m209722U())).getTracking();
            Unit unit = Unit.f159932a;
            interfaceC3048aMo12172C.mo12271u(728747132);
            boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | interfaceC3048aMo12172C.mo12203Q(dialog);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = new b(tracking, dialog, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(unit, (Function2) objMo12199O, interfaceC3048aMo12172C, 6);
            C21893b2.m64279g(dialog, onDismiss, onUpdate, interfaceC3048aMo12172C, i15 & 1022);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: di1.k1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C21944s1.m64376J(dialog, onDismiss, onUpdate, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: J */
    public static final Unit m64376J(ActivityTravelerSelectorDialog activityTravelerSelectorDialog, Function0 function0, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m64375I(activityTravelerSelectorDialog, function0, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: K */
    public static final void m64377K(final Selection selection, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        Offers.GraphicText graphicText;
        EgdsGraphicText egdsGraphicText;
        EgdsGraphicText.Graphic graphic;
        UIGraphicFragment uIGraphicFragment;
        UIGraphicFragment.OnIcon onIcon;
        Icon icon;
        Offers.GraphicText graphicText2;
        EgdsGraphicText egdsGraphicText2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1895284341);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(selection) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i15 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1895284341, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.offerComponent.presentation.RenderGraphicTextItem (LXOfferSelectorCardNew.kt:143)");
            }
            Offers.OnActivityOfferSelectionGraphicText onActivityOfferSelectionGraphicText = selection.getOnActivityOfferSelectionGraphicText();
            C62959d c62959dM195969j = null;
            String text = (onActivityOfferSelectionGraphicText == null || (graphicText2 = onActivityOfferSelectionGraphicText.getGraphicText()) == null || (egdsGraphicText2 = graphicText2.getEgdsGraphicText()) == null) ? null : egdsGraphicText2.getText();
            if (text == null) {
                text = "";
            }
            Offers.OnActivityOfferSelectionGraphicText onActivityOfferSelectionGraphicText2 = selection.getOnActivityOfferSelectionGraphicText();
            if (onActivityOfferSelectionGraphicText2 != null && (graphicText = onActivityOfferSelectionGraphicText2.getGraphicText()) != null && (egdsGraphicText = graphicText.getEgdsGraphicText()) != null && (graphic = egdsGraphicText.getGraphic()) != null && (uIGraphicFragment = graphic.getUIGraphicFragment()) != null && (onIcon = uIGraphicFragment.getOnIcon()) != null && (icon = onIcon.getIcon()) != null) {
                c62959dM195969j = C62963h.m195969j(icon, uh1.SMALL, null, 2, null);
            }
            m64406g0(c62959dM195969j, text, interfaceC3048aMo12172C, C62959d.f251130g);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: di1.a1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C21944s1.m64378L(selection, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: L */
    public static final Unit m64378L(Selection selection, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m64377K(selection, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: M */
    public static final void m64379M(final Selection selection, final Function1<? super ActivitySelectedValueInput, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        ActivityFakeInputDialogTrigger.Icon icon;
        Icon icon2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-291580195);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(selection) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-291580195, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.offerComponent.presentation.RenderRadioSelectorItem (LXOfferSelectorCardNew.kt:114)");
            }
            interfaceC3048aMo12172C.mo12271u(2146742175);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(2146744412);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f("", null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(2146745759);
            if (m64380N(interfaceC53449i1)) {
                interfaceC3048aMo12172C.mo12271u(2146747756);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: di1.o1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C21944s1.m64382P(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                Function0 function0 = (Function0) objMo12199O3;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(2146749349);
                boolean z14 = (i15 & 112) == 32;
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O4 == companion.m12453a()) {
                    objMo12199O4 = new Function1() { // from class: di1.p1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C21944s1.m64383Q(function1, interfaceC53449i1, (ActivitySelectedValueInput) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                m64424x(selection, function0, (Function1) objMo12199O4, interfaceC3048aMo12172C, (i15 & 14) | 48);
            }
            interfaceC3048aMo12172C.mo12262r();
            ActivityRadioGroupDialog onActivityRadioGroupDialog = selection.getOnActivityRadioGroupDialog();
            if (onActivityRadioGroupDialog != null) {
                ActivityFakeInputDialogTrigger trigger = onActivityRadioGroupDialog.getTrigger();
                interfaceC53449i12.setValue(String.valueOf(trigger != null ? trigger.getValue() : null));
                ActivityFakeInputDialogTrigger trigger2 = selection.getOnActivityRadioGroupDialog().getTrigger();
                String token = (trigger2 == null || (icon = trigger2.getIcon()) == null || (icon2 = icon.getIcon()) == null) ? null : icon2.getToken();
                interfaceC3048aMo12172C.mo12271u(2146758987);
                Integer numM195972m = token != null ? C62963h.m195972m(token, null, interfaceC3048aMo12172C, 0, 1) : null;
                interfaceC3048aMo12172C.mo12262r();
                String toolBarHeading = selection.getOnActivityRadioGroupDialog().getToolBarHeading();
                String str = toolBarHeading == null ? "" : toolBarHeading;
                interfaceC3048aMo12172C.mo12271u(-12752854);
                Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O5 == companion.m12453a()) {
                    objMo12199O5 = new Function0() { // from class: di1.q1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C21944s1.m64384R(interfaceC53449i1);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                }
                interfaceC3048aMo12172C.mo12262r();
                m64402e0(str, interfaceC53449i12, numM195972m, (Function0) objMo12199O5, interfaceC3048aMo12172C, 3120);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: di1.r1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C21944s1.m64385S(selection, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: N */
    public static final boolean m64380N(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: O */
    public static final void m64381O(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: P */
    public static final Unit m64382P(InterfaceC53449i1 interfaceC53449i1) {
        m64381O(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: Q */
    public static final Unit m64383Q(Function1 function1, InterfaceC53449i1 interfaceC53449i1, ActivitySelectedValueInput it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m64381O(interfaceC53449i1, false);
        function1.invoke(it);
        return Unit.f159932a;
    }

    /* renamed from: R */
    public static final Unit m64384R(InterfaceC53449i1 interfaceC53449i1) {
        m64381O(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: S */
    public static final Unit m64385S(Selection selection, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m64379M(selection, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: T */
    public static final void m64386T(final Selection selection, final Function1<? super List<ActivityTicketInput>, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        ActivityFakeInputDialogTrigger.Icon icon;
        Icon icon2;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(147044721);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(selection) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function1) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(147044721, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.offerComponent.presentation.RenderTravelerSelectorItem (LXOfferSelectorCardNew.kt:82)");
            }
            interfaceC3048aMo12172C.mo12271u(758674120);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            InterfaceC3048a.Companion companion = InterfaceC3048a.INSTANCE;
            if (objMo12199O == companion.m12453a()) {
                objMo12199O = C53513x2.m167685f("", null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(758676107);
            Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O2 == companion.m12453a()) {
                objMo12199O2 = C53513x2.m167685f(Boolean.FALSE, null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O2);
            }
            final InterfaceC53449i1 interfaceC53449i12 = (InterfaceC53449i1) objMo12199O2;
            interfaceC3048aMo12172C.mo12262r();
            interfaceC3048aMo12172C.mo12271u(758677560);
            if (m64387U(interfaceC53449i12)) {
                interfaceC3048aMo12172C.mo12271u(758679771);
                Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O3 == companion.m12453a()) {
                    objMo12199O3 = new Function0() { // from class: di1.w0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C21944s1.m64389W(interfaceC53449i12);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                }
                Function0 function0 = (Function0) objMo12199O3;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(758681460);
                boolean z14 = (i15 & 112) == 32;
                Object objMo12199O4 = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O4 == companion.m12453a()) {
                    objMo12199O4 = new Function1() { // from class: di1.x0
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C21944s1.m64390X(function1, interfaceC53449i12, (List) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O4);
                }
                interfaceC3048aMo12172C.mo12262r();
                m64368B(selection, function0, (Function1) objMo12199O4, interfaceC3048aMo12172C, (i15 & 14) | 48);
            }
            interfaceC3048aMo12172C.mo12262r();
            ActivityTravelerSelectorDialog onActivityTravelerSelectorDialog = selection.getOnActivityTravelerSelectorDialog();
            if (onActivityTravelerSelectorDialog != null) {
                ActivityFakeInputDialogTrigger trigger = selection.getOnActivityTravelerSelectorDialog().getTrigger();
                interfaceC53449i1.setValue(String.valueOf(trigger != null ? trigger.getValue() : null));
                ActivityFakeInputDialogTrigger trigger2 = onActivityTravelerSelectorDialog.getTrigger();
                String token = (trigger2 == null || (icon = trigger2.getIcon()) == null || (icon2 = icon.getIcon()) == null) ? null : icon2.getToken();
                interfaceC3048aMo12172C.mo12271u(758693655);
                Integer numM195972m = token != null ? C62963h.m195972m(token, null, interfaceC3048aMo12172C, 0, 1) : null;
                interfaceC3048aMo12172C.mo12262r();
                String toolBarHeading = onActivityTravelerSelectorDialog.getToolBarHeading();
                String str = toolBarHeading == null ? "" : toolBarHeading;
                interfaceC3048aMo12172C.mo12271u(1299510329);
                Object objMo12199O5 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O5 == companion.m12453a()) {
                    objMo12199O5 = new Function0() { // from class: di1.y0
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C21944s1.m64391Y(interfaceC53449i12);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O5);
                }
                interfaceC3048aMo12172C.mo12262r();
                m64402e0(str, interfaceC53449i1, numM195972m, (Function0) objMo12199O5, interfaceC3048aMo12172C, 3120);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: di1.z0
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C21944s1.m64392Z(selection, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: U */
    public static final boolean m64387U(InterfaceC53449i1<Boolean> interfaceC53449i1) {
        return interfaceC53449i1.getValue().booleanValue();
    }

    /* renamed from: V */
    public static final void m64388V(InterfaceC53449i1<Boolean> interfaceC53449i1, boolean z14) {
        interfaceC53449i1.setValue(Boolean.valueOf(z14));
    }

    /* renamed from: W */
    public static final Unit m64389W(InterfaceC53449i1 interfaceC53449i1) {
        m64388V(interfaceC53449i1, false);
        return Unit.f159932a;
    }

    /* renamed from: X */
    public static final Unit m64390X(Function1 function1, InterfaceC53449i1 interfaceC53449i1, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        m64388V(interfaceC53449i1, false);
        function1.invoke(it);
        return Unit.f159932a;
    }

    /* renamed from: Y */
    public static final Unit m64391Y(InterfaceC53449i1 interfaceC53449i1) {
        m64388V(interfaceC53449i1, true);
        return Unit.f159932a;
    }

    /* renamed from: Z */
    public static final Unit m64392Z(Selection selection, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m64386T(selection, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: a0 */
    public static final void m64394a0(final List<Selection> list, @NotNull final Function1<? super ActivityOfferFilterInput, Unit> onUpdate, InterfaceC3048a interfaceC3048a, final int i14) {
        boolean z14;
        Intrinsics.checkNotNullParameter(onUpdate, "onUpdate");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-894997192);
        int i15 = (i14 & 6) == 0 ? (interfaceC3048aMo12172C.mo12203Q(list) ? 4 : 2) | i14 : i14;
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(onUpdate) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(-894997192, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.offerComponent.presentation.SelectorCardViewNew (LXOfferSelectorCardNew.kt:43)");
            }
            interfaceC3048aMo12172C.mo12271u(-410396311);
            Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
            if (objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O = C53513x2.m167685f(new ActivityOfferFilterInput(null, null, 3, null), null, 2, null);
                interfaceC3048aMo12172C.mo12187I(objMo12199O);
            }
            final InterfaceC53449i1 interfaceC53449i1 = (InterfaceC53449i1) objMo12199O;
            interfaceC3048aMo12172C.mo12262r();
            if (list != null) {
                Modifier.Companion companion = Modifier.INSTANCE;
                C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48136D5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
                InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
                int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
                InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
                Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
                C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
                Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
                if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                    interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                    interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
                }
                C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
                C2044s c2044s = C2044s.f10280a;
                interfaceC3048aMo12172C.mo12271u(708270844);
                for (Selection selection : list) {
                    if (selection.getOnActivityRadioGroupDialog() != null) {
                        interfaceC3048aMo12172C.mo12271u(-1446357573);
                        interfaceC3048aMo12172C.mo12271u(-1155033639);
                        z14 = (i15 & 112) == 32;
                        Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                        if (z14 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O2 = new Function1() { // from class: di1.l1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C21944s1.m64396b0(interfaceC53449i1, onUpdate, (ActivitySelectedValueInput) obj);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        m64379M(selection, (Function1) objMo12199O2, interfaceC3048aMo12172C, 0);
                        interfaceC3048aMo12172C.mo12262r();
                    } else if (selection.getOnActivityTravelerSelectorDialog() != null) {
                        interfaceC3048aMo12172C.mo12271u(-1445914397);
                        interfaceC3048aMo12172C.mo12271u(-1155019250);
                        z14 = (i15 & 112) == 32;
                        Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
                        if (z14 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                            objMo12199O3 = new Function1() { // from class: di1.m1
                                @Override // kotlin.jvm.functions.Function1
                                public final Object invoke(Object obj) {
                                    return C21944s1.m64398c0(interfaceC53449i1, onUpdate, (List) obj);
                                }
                            };
                            interfaceC3048aMo12172C.mo12187I(objMo12199O3);
                        }
                        interfaceC3048aMo12172C.mo12262r();
                        m64386T(selection, (Function1) objMo12199O3, interfaceC3048aMo12172C, 0);
                        interfaceC3048aMo12172C.mo12262r();
                    } else if (selection.getOnActivityOfferSelectionGraphicText() != null) {
                        interfaceC3048aMo12172C.mo12271u(-1445485016);
                        m64377K(selection, interfaceC3048aMo12172C, 0);
                        interfaceC3048aMo12172C.mo12262r();
                    } else {
                        interfaceC3048aMo12172C.mo12271u(-1445395085);
                        interfaceC3048aMo12172C.mo12262r();
                    }
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12244l();
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: di1.n1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C21944s1.m64400d0(list, onUpdate, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: b0 */
    public static final Unit m64396b0(InterfaceC53449i1 interfaceC53449i1, Function1 function1, ActivitySelectedValueInput it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53449i1.setValue(ActivityOfferFilterInput.m163172b((ActivityOfferFilterInput) interfaceC53449i1.getValue(), AbstractC46506w0.INSTANCE.m146519c(C41062e.m123518e(it)), null, 2, null));
        function1.invoke(interfaceC53449i1.getValue());
        return Unit.f159932a;
    }

    /* renamed from: c0 */
    public static final Unit m64398c0(InterfaceC53449i1 interfaceC53449i1, Function1 function1, List it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC53449i1.setValue(ActivityOfferFilterInput.m163172b((ActivityOfferFilterInput) interfaceC53449i1.getValue(), null, AbstractC46506w0.INSTANCE.m146519c(it), 1, null));
        function1.invoke(interfaceC53449i1.getValue());
        return Unit.f159932a;
    }

    /* renamed from: d0 */
    public static final Unit m64400d0(List list, Function1 function1, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m64394a0(list, function1, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: e0 */
    public static final void m64402e0(final String str, InterfaceC53449i1<String> interfaceC53449i1, final Integer num, final Function0<Unit> function0, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC53449i1<String> interfaceC53449i12;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(426915330);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12268t(str) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            interfaceC53449i12 = interfaceC53449i1;
            i15 |= interfaceC3048aMo12172C.mo12268t(interfaceC53449i12) ? 32 : 16;
        } else {
            interfaceC53449i12 = interfaceC53449i1;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(num) ? 256 : 128;
        }
        if ((i14 & 3072) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(function0) ? 2048 : 1024;
        }
        if ((i15 & 1171) == 1170 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(426915330, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.offerComponent.presentation.SelectorViewWithActionElementNew (LXOfferSelectorCardNew.kt:234)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7427h(), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion2.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion2.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion2.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion2.m14362f());
            C2044s c2044s = C2044s.f10280a;
            C75356c.m236281d(str, null, EnumC68191p.f272825m, interfaceC53449i12.getValue(), null, null, null, num != null ? new IconData(num.intValue(), "", null, 4, null) : null, null, false, false, false, 0, null, null, null, function0, null, interfaceC3048aMo12172C, (i15 & 14) | 384 | (IconData.f272847d << 21), (i15 << 9) & 3670016, 196466);
            C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            final InterfaceC53449i1<String> interfaceC53449i13 = interfaceC53449i12;
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: di1.j1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C21944s1.m64404f0(str, interfaceC53449i13, num, function0, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: f0 */
    public static final Unit m64404f0(String str, InterfaceC53449i1 interfaceC53449i1, Integer num, Function0 function0, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m64402e0(str, interfaceC53449i1, num, function0, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: g0 */
    public static final void m64406g0(final C62959d c62959d, final String str, InterfaceC3048a interfaceC3048a, final int i14) {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(816415379);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(c62959d) : interfaceC3048aMo12172C.mo12203Q(c62959d) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(str) ? 32 : 16;
        }
        if ((i15 & 19) == 18 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(816415379, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.offerComponent.presentation.SelectorViewWithReadOnlyElementNew (LXOfferSelectorCardNew.kt:253)");
            }
            Modifier.Companion companion = Modifier.INSTANCE;
            C2008g c2008g = C2008g.f10113a;
            C2008g.m mVarM7427h = c2008g.m7427h();
            InterfaceC3070c.Companion companion2 = InterfaceC3070c.INSTANCE;
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(mVarM7427h, companion2.m12808k(), interfaceC3048aMo12172C, 0);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion3.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion3.m14362f());
            C2044s c2044s = C2044s.f10280a;
            InterfaceC3321k0 interfaceC3321k0M7537b = C2032n1.m7537b(c2008g.m7426g(), companion2.m12809l(), interfaceC3048aMo12172C, 0);
            int iM167445a2 = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i2 = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f2 = C3093f.m12883f(interfaceC3048aMo12172C, companion);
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
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC3321k0M7537b, companion3.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a2, interfaceC53486rMo12239i2, companion3.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b2 = companion3.m14358b();
            if (interfaceC3048aM167455a2.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a2.mo12199O(), Integer.valueOf(iM167445a2))) {
                interfaceC3048aM167455a2.mo12187I(Integer.valueOf(iM167445a2));
                interfaceC3048aM167455a2.mo12235g(Integer.valueOf(iM167445a2), function2M14358b2);
            }
            C53451i3.m167457c(interfaceC3048aM167455a2, modifierM12883f2, companion3.m14362f());
            C2038p1 c2038p1 = C2038p1.f10238a;
            interfaceC3048aMo12172C.mo12271u(1838256556);
            if (c62959d != null) {
                C18470y.m46500a(C68036l.m213517a((Context) interfaceC3048aMo12172C.mo12231e(AndroidCompositionLocals_androidKt.m14820g()), c62959d.getToken()), EnumC59867a.f237975f, null, null, Integer.valueOf(EnumC52075c.f208134e.getColor()), interfaceC3048aMo12172C, 48, 12);
                C2049t1.m7612a(C2043r1.m7557A(companion, C18518c.f60317a.m48112A5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            }
            interfaceC3048aMo12172C.mo12262r();
            C18465v0.m46468a(str, new AbstractC52073a.c(null, null, 0, null, 15, null), null, 0, 0, null, interfaceC3048aMo12172C, ((i15 >> 3) & 14) | (AbstractC52073a.c.f208127f << 3), 60);
            interfaceC3048aMo12172C.mo12244l();
            C2049t1.m7612a(C2043r1.m7574i(companion, C18518c.f60317a.m48120B5(interfaceC3048aMo12172C, C18518c.f60318b)), interfaceC3048aMo12172C, 0);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: di1.e1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C21944s1.m64408h0(c62959d, str, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: h0 */
    public static final Unit m64408h0(C62959d c62959d, String str, int i14, InterfaceC3048a interfaceC3048a, int i15) {
        m64406g0(c62959d, str, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }

    /* renamed from: x */
    public static final void m64424x(final Selection selection, final Function0<Unit> function0, final Function1<? super ActivitySelectedValueInput, Unit> function1, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(-1361188787);
        if ((i14 & 6) == 0) {
            i15 = (interfaceC3048aMo12172C.mo12203Q(selection) ? 4 : 2) | i14;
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
                C3049b.m12472S(-1361188787, i15, -1, "com.eg.shareduicomponents.activities.lx.pdp.offerComponent.presentation.HandleRadioDialog (LXOfferSelectorCardNew.kt:155)");
            }
            ActivityRadioGroupDialog onActivityRadioGroupDialog = selection.getOnActivityRadioGroupDialog();
            if (onActivityRadioGroupDialog != null) {
                interfaceC3048aMo12172C.mo12271u(460570787);
                int i16 = i15 & 112;
                boolean z14 = i16 == 32;
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (z14 || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: di1.f1
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C21944s1.m64425y(function0);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                Function0 function02 = (Function0) objMo12199O;
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(460572018);
                boolean z15 = (i16 == 32) | ((i15 & 896) == 256);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (z15 || objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: di1.h1
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C21944s1.m64426z(function0, function1, (ActivitySelectedValueInput) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                m64372F(onActivityRadioGroupDialog, function02, (Function1) objMo12199O2, interfaceC3048aMo12172C, 0);
            }
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: di1.i1
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C21944s1.m64367A(selection, function0, function1, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: y */
    public static final Unit m64425y(Function0 function0) {
        function0.invoke();
        return Unit.f159932a;
    }

    /* renamed from: z */
    public static final Unit m64426z(Function0 function0, Function1 function1, ActivitySelectedValueInput selections) {
        Intrinsics.checkNotNullParameter(selections, "selections");
        function0.invoke();
        function1.invoke(selections);
        return Unit.f159932a;
    }
}
