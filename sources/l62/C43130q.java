package l62;

import android.content.res.Resources;
import androidx.compose.foundation.layout.C1998d1;
import androidx.compose.foundation.layout.C2008g;
import androidx.compose.foundation.layout.C2036p;
import androidx.compose.foundation.layout.C2044s;
import androidx.compose.foundation.layout.InterfaceC2021k;
import androidx.compose.material.C2733e2;
import androidx.compose.material.C2738f2;
import androidx.compose.material.EnumC2743g2;
import androidx.compose.p019ui.C3067R;
import androidx.compose.p019ui.C3093f;
import androidx.compose.p019ui.InterfaceC3070c;
import androidx.compose.p019ui.Modifier;
import androidx.compose.p019ui.layout.InterfaceC3321k0;
import androidx.compose.p019ui.node.InterfaceC3377c;
import androidx.compose.p019ui.platform.C3519q2;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import c52.C7525e;
import cd3.AbstractC7990d;
import com.expediagroup.egds.components.core.composables.C18449p0;
import com.expediagroup.egds.tokens.C18518c;
import com.p063eg.shareduicomponents.common.composable.egds.text.egdsSpannableText.AbstractC9070a;
import d52.C21270a;
import dd3.AbstractC21640c;
import dd3.AbstractC21641d;
import dd3.AbstractC21644g;
import du3.C23268a;
import java.util.Iterator;
import java.util.List;
import kotlin.BottomSheetDialogData;
import kotlin.C20475j;
import kotlin.C53447i;
import kotlin.C53451i3;
import kotlin.C53512x1;
import kotlin.C90423g0;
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
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import md3.AbstractC52077e;
import org.jetbrains.annotations.NotNull;
import p607t1.C71330i;
import p658v0.C76975c;
import p659v1.C77028m;
import p659v1.C77035t;
import p659v1.InterfaceC77038w;
import p714wr.FlightsClientSideAnalyticsFragment;
import rz2.C66903q;
import s72.C68042r;
import tz2.InterfaceC74590v;
import tz2.InterfaceC74591w;
import xv3.InterfaceC84103o0;
import za3.C87004d;

/* compiled from: FlightsSplitTicketMessaging.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\u0019\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0003\u0010\u0004\u001a!\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u0007\u0010\b\u001a!\u0010\u000b\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u0001\u001a\u00020\u0000H\u0007¢\u0006\u0004\b\u000b\u0010\f\u001a-\u0010\u0011\u001a\u00020\u00022\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\n\u001a\u00020\t2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u000fH\u0007¢\u0006\u0004\b\u0011\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Landroidx/compose/ui/Modifier;", "modifier", "", "k", "(Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Ll62/i;", "data", "h", "(Ll62/i;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Ll62/l1;", "sheetContent", "m", "(Ll62/l1;Landroidx/compose/ui/Modifier;Landroidx/compose/runtime/a;II)V", "Lcq1/j;", "bottomSheetDialogHelper", "Lkotlin/Function0;", "content", "o", "(Lcq1/j;Ll62/l1;Lkotlin/jvm/functions/Function2;Landroidx/compose/runtime/a;I)V", "flights_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: l62.q */
/* loaded from: classes19.dex */
public final class C43130q {

    /* compiled from: FlightsSplitTicketMessaging.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l62.q$a */
    public static final class a implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ C20475j f172014d;

        /* renamed from: e */
        public final /* synthetic */ FlightsSplitTicketMessageData f172015e;

        /* compiled from: FlightsSplitTicketMessaging.kt */
        @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
        /* renamed from: l62.q$a$a, reason: collision with other inner class name */
        public static final class C89901a implements Function2<InterfaceC3048a, Integer, Unit> {

            /* renamed from: d */
            public final /* synthetic */ FlightsSplitTicketMessageData f172016d;

            public C89901a(FlightsSplitTicketMessageData flightsSplitTicketMessageData) {
                this.f172016d = flightsSplitTicketMessageData;
            }

            /* renamed from: a */
            public final void m135942a(InterfaceC3048a interfaceC3048a, int i14) {
                if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                    interfaceC3048a.mo12256p();
                    return;
                }
                if (C3049b.m12463J()) {
                    C3049b.m12472S(1926430543, i14, -1, "com.eg.shareduicomponents.flights.oneclickfareupgrade.FlightsSplitTicketMessageLoaded.<anonymous>.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FlightsSplitTicketMessaging.kt:103)");
                }
                C43130q.m135935m(this.f172016d.getActionContent(), null, interfaceC3048a, 0, 2);
                if (C3049b.m12463J()) {
                    C3049b.m12471R();
                }
            }

            @Override // kotlin.jvm.functions.Function2
            public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
                m135942a(interfaceC3048a, num.intValue());
                return Unit.f159932a;
            }
        }

        public a(C20475j c20475j, FlightsSplitTicketMessageData flightsSplitTicketMessageData) {
            this.f172014d = c20475j;
            this.f172015e = flightsSplitTicketMessageData;
        }

        /* renamed from: a */
        public final void m135941a(InterfaceC3048a interfaceC3048a, int i14) throws Resources.NotFoundException {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-989683982, i14, -1, "com.eg.shareduicomponents.flights.oneclickfareupgrade.FlightsSplitTicketMessageLoaded.<anonymous>.<anonymous>.<anonymous>.<anonymous> (FlightsSplitTicketMessaging.kt:102)");
            }
            C43130q.m135937o(this.f172014d, this.f172015e.getActionContent(), C76975c.m241308e(1926430543, true, new C89901a(this.f172015e), interfaceC3048a, 54), interfaceC3048a, C20475j.f70343e | 384);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) throws Resources.NotFoundException {
            m135941a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: FlightsSplitTicketMessaging.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.oneclickfareupgrade.FlightsSplitTicketMessagingKt$FlightsSplitTicketSheetContent$1$1", m123675f = "FlightsSplitTicketMessaging.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: l62.q$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f172017d;

        /* renamed from: e */
        public final /* synthetic */ SheetContent f172018e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC74590v f172019f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(SheetContent sheetContent, InterfaceC74590v interfaceC74590v, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f172018e = sheetContent;
            this.f172019f = interfaceC74590v;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new b(this.f172018e, this.f172019f, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f172017d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            List<FlightsClientSideAnalyticsFragment> listM135917c = this.f172018e.m135917c();
            if (listM135917c != null) {
                InterfaceC74590v interfaceC74590v = this.f172019f;
                Iterator<T> it = listM135917c.iterator();
                while (it.hasNext()) {
                    C68042r.m213549l(interfaceC74590v, C21270a.m62459b((FlightsClientSideAnalyticsFragment) it.next()));
                }
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: FlightsSplitTicketMessaging.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: l62.q$c */
    public static final class c implements Function2<InterfaceC3048a, Integer, Unit> {

        /* renamed from: d */
        public final /* synthetic */ Function2<InterfaceC3048a, Integer, Unit> f172020d;

        /* JADX WARN: Multi-variable type inference failed */
        public c(Function2<? super InterfaceC3048a, ? super Integer, Unit> function2) {
            this.f172020d = function2;
        }

        /* renamed from: a */
        public final void m135943a(InterfaceC3048a interfaceC3048a, int i14) {
            if ((i14 & 3) == 2 && interfaceC3048a.mo12229d()) {
                interfaceC3048a.mo12256p();
                return;
            }
            if (C3049b.m12463J()) {
                C3049b.m12472S(-1173868342, i14, -1, "com.eg.shareduicomponents.flights.oneclickfareupgrade.SplitTicketBottomSheet.<anonymous> (FlightsSplitTicketMessaging.kt:150)");
            }
            this.f172020d.invoke(interfaceC3048a, 0);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }

        @Override // kotlin.jvm.functions.Function2
        public /* bridge */ /* synthetic */ Unit invoke(InterfaceC3048a interfaceC3048a, Integer num) {
            m135943a(interfaceC3048a, num.intValue());
            return Unit.f159932a;
        }
    }

    /* compiled from: FlightsSplitTicketMessaging.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.flights.oneclickfareupgrade.FlightsSplitTicketMessagingKt$SplitTicketBottomSheet$4$1", m123675f = "FlightsSplitTicketMessaging.kt", m123676l = {173}, m123677m = "invokeSuspend")
    /* renamed from: l62.q$d */
    public static final class d extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f172021d;

        /* renamed from: e */
        public final /* synthetic */ C2738f2 f172022e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public d(C2738f2 c2738f2, Continuation<? super d> continuation) {
            super(2, continuation);
            this.f172022e = c2738f2;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            return new d(this.f172022e, continuation);
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f172021d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                C2738f2 c2738f2 = this.f172022e;
                this.f172021d = 1;
                if (c2738f2.m10814n(this) == objM68194g) {
                    return objM68194g;
                }
            } else {
                if (i14 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.m122984b(obj);
            }
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((d) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:31:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x005f  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x0063  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x01b2  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x01bb  */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /* renamed from: h */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m135930h(@org.jetbrains.annotations.NotNull final l62.FlightsSplitTicketMessageData r21, androidx.compose.p019ui.Modifier r22, androidx.compose.runtime.InterfaceC3048a r23, final int r24, final int r25) {
        /*
            Method dump skipped, instructions count: 451
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l62.C43130q.m135930h(l62.i, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: i */
    public static final Unit m135931i(InterfaceC74590v interfaceC74590v, FlightsSplitTicketMessageData flightsSplitTicketMessageData, C20475j c20475j, AbstractC9070a it) {
        Intrinsics.checkNotNullParameter(it, "it");
        C68042r.m213549l(interfaceC74590v, C7525e.m31474b(flightsSplitTicketMessageData.getSpannableText()));
        C20475j.m59705i(c20475j, new BottomSheetDialogData(null, C76975c.m241306c(-989683982, true, new a(c20475j, flightsSplitTicketMessageData)), 0, 5, null), false, false, 6, null);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m135932j(FlightsSplitTicketMessageData flightsSplitTicketMessageData, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m135930h(flightsSplitTicketMessageData, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final void m135933k(Modifier modifier, InterfaceC3048a interfaceC3048a, final int i14, final int i15) {
        final Modifier modifier2;
        int i16;
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(969991389);
        int i17 = i15 & 1;
        if (i17 != 0) {
            i16 = i14 | 6;
            modifier2 = modifier;
        } else if ((i14 & 6) == 0) {
            modifier2 = modifier;
            i16 = i14 | (interfaceC3048aMo12172C.mo12268t(modifier2) ? 4 : 2);
        } else {
            modifier2 = modifier;
            i16 = i14;
        }
        if ((i16 & 3) == 2 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            Modifier modifier3 = i17 != 0 ? Modifier.INSTANCE : modifier2;
            if (C3049b.m12463J()) {
                C3049b.m12472S(969991389, i16, -1, "com.eg.shareduicomponents.flights.oneclickfareupgrade.FlightsSplitTicketMessageLoading (FlightsSplitTicketMessaging.kt:41)");
            }
            C18518c c18518c = C18518c.f60317a;
            int i18 = C18518c.f60318b;
            Modifier modifierM15206a = C3519q2.m15206a(C1998d1.m7350m(modifier3, c18518c.m48120B5(interfaceC3048aMo12172C, i18), 0.0f, 2, null), "FlightsSplitTicketMessageLoading");
            InterfaceC3321k0 interfaceC3321k0M7539a = C2036p.m7539a(C2008g.f10113a.m7434o(c18518c.m48120B5(interfaceC3048aMo12172C, i18)), InterfaceC3070c.INSTANCE.m12808k(), interfaceC3048aMo12172C, 48);
            int iM167445a = C53447i.m167445a(interfaceC3048aMo12172C, 0);
            InterfaceC53486r interfaceC53486rMo12239i = interfaceC3048aMo12172C.mo12239i();
            Modifier modifierM12883f = C3093f.m12883f(interfaceC3048aMo12172C, modifierM15206a);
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
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC3321k0M7539a, companion.m14361e());
            C53451i3.m167457c(interfaceC3048aM167455a, interfaceC53486rMo12239i, companion.m14363g());
            Function2<InterfaceC3377c, Integer, Unit> function2M14358b = companion.m14358b();
            if (interfaceC3048aM167455a.getInserting() || !Intrinsics.m123810e(interfaceC3048aM167455a.mo12199O(), Integer.valueOf(iM167445a))) {
                interfaceC3048aM167455a.mo12187I(Integer.valueOf(iM167445a));
                interfaceC3048aM167455a.mo12235g(Integer.valueOf(iM167445a), function2M14358b);
            }
            C53451i3.m167457c(interfaceC3048aM167455a, modifierM12883f, companion.m14362f());
            C2044s c2044s = C2044s.f10280a;
            AbstractC21644g.b.Primary primary = new AbstractC21644g.b.Primary(new AbstractC21641d.FromTypography(AbstractC52077e.g.f208213b));
            AbstractC21640c.Rounded rounded = new AbstractC21640c.Rounded(c18518c.m48325b5(interfaceC3048aMo12172C, i18), null);
            C43085a c43085a = C43085a.f171827a;
            Function3<InterfaceC2021k, InterfaceC3048a, Integer, Unit> function3M135811a = c43085a.m135811a();
            int i19 = AbstractC21644g.b.Primary.f74855d;
            int i24 = AbstractC21640c.Rounded.f74835c;
            Modifier modifier4 = modifier3;
            C18449p0.m46232b(false, primary, null, 0, false, null, rounded, null, function3M135811a, interfaceC3048aMo12172C, (i19 << 3) | 100663302 | (i24 << 18), 188);
            AbstractC21641d.a aVar = AbstractC21641d.a.f74838a;
            C18449p0.m46232b(false, new AbstractC21644g.b.Primary(aVar), null, 0, false, null, new AbstractC21640c.Rounded(c18518c.m48325b5(interfaceC3048aMo12172C, i18), null), null, c43085a.m135812b(), interfaceC3048aMo12172C, (i19 << 3) | 100663302 | (i24 << 18), 188);
            C18449p0.m46232b(false, new AbstractC21644g.b.Secondary(aVar), null, 0, false, null, new AbstractC21640c.Rounded(c18518c.m48325b5(interfaceC3048aMo12172C, i18), null), null, c43085a.m135813c(), interfaceC3048aMo12172C, (AbstractC21644g.b.Secondary.f74857d << 3) | 100663302 | (i24 << 18), 188);
            interfaceC3048aMo12172C.mo12244l();
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
            modifier2 = modifier4;
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: l62.j
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C43130q.m135934l(modifier2, i14, i15, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: l */
    public static final Unit m135934l(Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m135933k(modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x005d  */
    /* JADX WARN: Removed duplicated region for block: B:32:0x0061  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0187  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0190  */
    /* JADX WARN: Removed duplicated region for block: B:68:? A[RETURN, SYNTHETIC] */
    /* renamed from: m */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m135935m(@org.jetbrains.annotations.NotNull final l62.SheetContent r20, androidx.compose.p019ui.Modifier r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 408
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: l62.C43130q.m135935m(l62.l1, androidx.compose.ui.Modifier, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: n */
    public static final Unit m135936n(SheetContent sheetContent, Modifier modifier, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m135935m(sheetContent, modifier, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: o */
    public static final void m135937o(@NotNull final C20475j bottomSheetDialogHelper, @NotNull final SheetContent sheetContent, @NotNull final Function2<? super InterfaceC3048a, ? super Integer, Unit> content, InterfaceC3048a interfaceC3048a, final int i14) throws Resources.NotFoundException {
        int i15;
        Continuation continuation;
        int i16;
        Intrinsics.checkNotNullParameter(bottomSheetDialogHelper, "bottomSheetDialogHelper");
        Intrinsics.checkNotNullParameter(sheetContent, "sheetContent");
        Intrinsics.checkNotNullParameter(content, "content");
        InterfaceC3048a interfaceC3048aMo12172C = interfaceC3048a.mo12172C(1983081903);
        if ((i14 & 6) == 0) {
            i15 = ((i14 & 8) == 0 ? interfaceC3048aMo12172C.mo12268t(bottomSheetDialogHelper) : interfaceC3048aMo12172C.mo12203Q(bottomSheetDialogHelper) ? 4 : 2) | i14;
        } else {
            i15 = i14;
        }
        if ((i14 & 48) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12268t(sheetContent) ? 32 : 16;
        }
        if ((i14 & 384) == 0) {
            i15 |= interfaceC3048aMo12172C.mo12203Q(content) ? 256 : 128;
        }
        int i17 = i15;
        if ((i17 & 147) == 146 && interfaceC3048aMo12172C.mo12229d()) {
            interfaceC3048aMo12172C.mo12256p();
        } else {
            if (C3049b.m12463J()) {
                C3049b.m12472S(1983081903, i17, -1, "com.eg.shareduicomponents.flights.oneclickfareupgrade.SplitTicketBottomSheet (FlightsSplitTicketMessaging.kt:141)");
            }
            Object objMo12231e = interfaceC3048aMo12172C.mo12231e(C66903q.m209722U());
            if (objMo12231e == null) {
                throw new IllegalArgumentException("Required value was null.");
            }
            final InterfaceC74590v tracking = ((InterfaceC74591w) objMo12231e).getTracking();
            EnumC2743g2 enumC2743g2 = EnumC2743g2.Expanded;
            C2738f2 c2738f2M10779j = C2733e2.m10779j(enumC2743g2, null, null, false, interfaceC3048aMo12172C, 6, 14);
            interfaceC3048aMo12172C.mo12271u(-1515932182);
            if (c2738f2M10779j.m10805e() == enumC2743g2) {
                String closeAccessibility = sheetContent.getCloseAccessibility();
                interfaceC3048aMo12172C.mo12271u(-1515925290);
                if (closeAccessibility == null) {
                    closeAccessibility = C71330i.m223057b(C3067R.string.close_sheet, interfaceC3048aMo12172C, 0);
                }
                interfaceC3048aMo12172C.mo12262r();
                interfaceC3048aMo12172C.mo12271u(-1515920262);
                boolean zMo12203Q = interfaceC3048aMo12172C.mo12203Q(tracking) | ((i17 & 112) == 32) | ((i17 & 14) == 4 || ((i17 & 8) != 0 && interfaceC3048aMo12172C.mo12203Q(bottomSheetDialogHelper)));
                Object objMo12199O = interfaceC3048aMo12172C.mo12199O();
                if (zMo12203Q || objMo12199O == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O = new Function0() { // from class: l62.m
                        @Override // kotlin.jvm.functions.Function0
                        public final Object invoke() {
                            return C43130q.m135938p(tracking, sheetContent, bottomSheetDialogHelper);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O);
                }
                interfaceC3048aMo12172C.mo12262r();
                AbstractC7990d.b bVar = new AbstractC7990d.b((Function0) objMo12199O, closeAccessibility, true, C76975c.m241308e(-1173868342, true, new c(content), interfaceC3048aMo12172C, 54));
                Modifier.Companion companion = Modifier.INSTANCE;
                interfaceC3048aMo12172C.mo12271u(-1515912921);
                Object objMo12199O2 = interfaceC3048aMo12172C.mo12199O();
                if (objMo12199O2 == InterfaceC3048a.INSTANCE.m12453a()) {
                    objMo12199O2 = new Function1() { // from class: l62.n
                        @Override // kotlin.jvm.functions.Function1
                        public final Object invoke(Object obj) {
                            return C43130q.m135939q((InterfaceC77038w) obj);
                        }
                    };
                    interfaceC3048aMo12172C.mo12187I(objMo12199O2);
                }
                interfaceC3048aMo12172C.mo12262r();
                continuation = null;
                i16 = 6;
                C87004d.m273024e(bVar, C3519q2.m15206a(C77028m.m241498f(companion, false, (Function1) objMo12199O2, 1, null), "FlightsCloseFullWidthBottomSheet"), c2738f2M10779j, false, false, false, C43085a.f171827a.m135814d(), interfaceC3048aMo12172C, 1794048 | AbstractC7990d.b.f41029f | (C2738f2.f14586e << 6), 8);
            } else {
                continuation = null;
                i16 = 6;
                bottomSheetDialogHelper.m59708g();
            }
            interfaceC3048aMo12172C.mo12262r();
            Boolean bool = Boolean.TRUE;
            interfaceC3048aMo12172C.mo12271u(-1515903033);
            boolean zMo12203Q2 = interfaceC3048aMo12172C.mo12203Q(c2738f2M10779j);
            Object objMo12199O3 = interfaceC3048aMo12172C.mo12199O();
            if (zMo12203Q2 || objMo12199O3 == InterfaceC3048a.INSTANCE.m12453a()) {
                objMo12199O3 = new d(c2738f2M10779j, continuation);
                interfaceC3048aMo12172C.mo12187I(objMo12199O3);
            }
            interfaceC3048aMo12172C.mo12262r();
            C90423g0.m167427g(bool, (Function2) objMo12199O3, interfaceC3048aMo12172C, i16);
            if (C3049b.m12463J()) {
                C3049b.m12471R();
            }
        }
        InterfaceC53450i2 interfaceC53450i2Mo12181F = interfaceC3048aMo12172C.mo12181F();
        if (interfaceC53450i2Mo12181F != null) {
            interfaceC53450i2Mo12181F.mo12535a(new Function2() { // from class: l62.o
                @Override // kotlin.jvm.functions.Function2
                public final Object invoke(Object obj, Object obj2) {
                    return C43130q.m135940r(bottomSheetDialogHelper, sheetContent, content, i14, (InterfaceC3048a) obj, ((Integer) obj2).intValue());
                }
            });
        }
    }

    /* renamed from: p */
    public static final Unit m135938p(InterfaceC74590v interfaceC74590v, SheetContent sheetContent, C20475j c20475j) {
        FlightsClientSideAnalyticsFragment closeAnalytics = sheetContent.getCloseAnalytics();
        C68042r.m213549l(interfaceC74590v, closeAnalytics != null ? C21270a.m62459b(closeAnalytics) : null);
        c20475j.m59708g();
        return Unit.f159932a;
    }

    /* renamed from: q */
    public static final Unit m135939q(InterfaceC77038w semantics) {
        Intrinsics.checkNotNullParameter(semantics, "$this$semantics");
        C77035t.m241645k(semantics);
        return Unit.f159932a;
    }

    /* renamed from: r */
    public static final Unit m135940r(C20475j c20475j, SheetContent sheetContent, Function2 function2, int i14, InterfaceC3048a interfaceC3048a, int i15) throws Resources.NotFoundException {
        m135937o(c20475j, sheetContent, function2, interfaceC3048a, C53512x1.m167679a(i14 | 1));
        return Unit.f159932a;
    }
}
