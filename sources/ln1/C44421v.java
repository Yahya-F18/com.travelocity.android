package ln1;

import androidx.compose.p019ui.Modifier;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.cars.utils.CarConstants;
import com.p063eg.clickstream.schema_v5.Event;
import du3.C23268a;
import iz2.InterfaceC35841c;
import jm1.C37276t1;
import jm1.EnumC37216d;
import jn1.C37328a;
import kotlin.C53512x1;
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
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.xx1;
import tz2.InterfaceC74590v;
import uz2.AbstractC76863d;
import vj0.InterfaceC77835d;
import xv3.C84060e1;
import xv3.InterfaceC84103o0;

/* compiled from: LegalCollapsibleContainer.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aI\u0010\r\u001a\u00020\f2\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00010\u00002\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\t\u001a\u00020\u00052\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\r\u0010\u000e\u001a-\u0010\u0015\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\u000f2\f\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\f0\u00112\u0006\u0010\u0014\u001a\u00020\u0013H\u0002¢\u0006\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Luz2/d;", "Lbh/b$c;", "result", "Landroidx/compose/ui/Modifier;", "modifier", "", "sessionId", "Lmd0/xx1;", CarConstants.KEY_LINE_OF_BUSINESS, "buildVariant", "Liz2/c;", "refreshDataAction", "", "g", "(Luz2/d;Landroidx/compose/ui/Modifier;Ljava/lang/String;Lmd0/xx1;Ljava/lang/String;Liz2/c;Landroidx/compose/runtime/a;II)V", "Lvj0/d;", "signalProvider", "Lkotlin/Function0;", "onModuleRefreshSignalReceived", "Lxv3/o0;", "scope", "n", "(Lvj0/d;Lkotlin/jvm/functions/Function0;Lxv3/o0;)V", "checkout_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: ln1.v */
/* loaded from: classes18.dex */
public final class C44421v {

    /* compiled from: LegalCollapsibleContainer.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.shareduicomponents.checkout.legal.presentation.ui.variant.collapsible.LegalCollapsibleContainerKt$LegalCollapsibleContainer$3$1", m123675f = "LegalCollapsibleContainer.kt", m123676l = {}, m123677m = "invokeSuspend")
    /* renamed from: ln1.v$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f178300d;

        /* renamed from: e */
        public /* synthetic */ Object f178301e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f178302f;

        /* renamed from: g */
        public final /* synthetic */ Function0<Unit> f178303g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC77835d interfaceC77835d, Function0<Unit> function0, Continuation<? super a> continuation) {
            super(2, continuation);
            this.f178302f = interfaceC77835d;
            this.f178303g = function0;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f178302f, this.f178303g, continuation);
            aVar.f178301e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f178300d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            C44421v.m139865n(this.f178302f, this.f178303g, (InterfaceC84103o0) this.f178301e);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* compiled from: LegalCollapsibleContainer.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ln1.v$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f178304a;

        static {
            int[] iArr = new int[EnumC37216d.values().length];
            try {
                iArr[EnumC37216d.f143024j.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f178304a = iArr;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x015d  */
    /* JADX WARN: Removed duplicated region for block: B:104:0x01b9  */
    /* JADX WARN: Removed duplicated region for block: B:105:0x01c4  */
    /* JADX WARN: Removed duplicated region for block: B:110:0x01e6  */
    /* JADX WARN: Removed duplicated region for block: B:113:0x0207  */
    /* JADX WARN: Removed duplicated region for block: B:116:0x021a  */
    /* JADX WARN: Removed duplicated region for block: B:117:0x0232  */
    /* JADX WARN: Removed duplicated region for block: B:136:0x029d  */
    /* JADX WARN: Removed duplicated region for block: B:140:0x02a9  */
    /* JADX WARN: Removed duplicated region for block: B:144:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:29:0x0068  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x0080  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x0096  */
    /* JADX WARN: Removed duplicated region for block: B:50:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00af  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00b3  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:75:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x00de  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x00e1  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00e4  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00e7  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x00ee  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x0126  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x013f  */
    /* JADX WARN: Removed duplicated region for block: B:92:0x0141  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x0146  */
    /* JADX WARN: Removed duplicated region for block: B:96:0x0148  */
    /* renamed from: g */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m139858g(@org.jetbrains.annotations.NotNull uz2.AbstractC76863d<bh.LegalImportantInfoQuery.Data> r26, androidx.compose.p019ui.Modifier r27, @org.jetbrains.annotations.NotNull final java.lang.String r28, @org.jetbrains.annotations.NotNull final md0.xx1 r29, @org.jetbrains.annotations.NotNull final java.lang.String r30, iz2.InterfaceC35841c r31, androidx.compose.runtime.InterfaceC3048a r32, final int r33, final int r34) {
        /*
            Method dump skipped, instructions count: 716
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: ln1.C44421v.m139858g(uz2.d, androidx.compose.ui.Modifier, java.lang.String, md0.xx1, java.lang.String, iz2.c, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: h */
    public static final Unit m139859h(InterfaceC35841c interfaceC35841c) {
        interfaceC35841c.invoke();
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m139860i(AbstractC76863d abstractC76863d, Modifier modifier, String str, xx1 xx1Var, String str2, InterfaceC35841c interfaceC35841c, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m139858g(abstractC76863d, modifier, str, xx1Var, str2, interfaceC35841c, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m139861j(xx1 xx1Var, String str, InterfaceC74590v interfaceC74590v, AbstractC76863d.Error errorResponse) {
        Intrinsics.checkNotNullParameter(errorResponse, "errorResponse");
        InterfaceC74590v.a.m234671e(interfaceC74590v, C37328a.f143360a.m111568c("checkout.important_info_collapsible", str, errorResponse.m240754c(), xx1Var), xx1Var.name(), null, 4, null);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m139862k(InterfaceC35841c interfaceC35841c) {
        interfaceC35841c.invoke();
        return Unit.f159932a;
    }

    /* renamed from: l */
    public static final Unit m139863l(xx1 xx1Var, InterfaceC74590v interfaceC74590v, String eventName) {
        Intrinsics.checkNotNullParameter(eventName, "eventName");
        Event eventM111567b = C37328a.f143360a.m111567b(eventName, "checkout.important_info_collapsible", xx1Var);
        if (eventM111567b != null) {
            InterfaceC74590v.a.m234671e(interfaceC74590v, eventM111567b, xx1Var.name(), null, 4, null);
        }
        return Unit.f159932a;
    }

    /* renamed from: n */
    public static final void m139865n(InterfaceC77835d interfaceC77835d, final Function0<Unit> function0, InterfaceC84103o0 interfaceC84103o0) {
        Function1 function1 = new Function1() { // from class: ln1.p
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return C44421v.m139866o(function0, (C37276t1) obj);
            }
        };
        interfaceC77835d.subscribe(Reflection.m123839c(C37276t1.class), interfaceC84103o0, C84060e1.m264496c(), null, function1);
    }

    /* renamed from: o */
    public static final Unit m139866o(Function0 function0, C37276t1 signal) {
        Intrinsics.checkNotNullParameter(signal, "signal");
        if (b.f178304a[signal.getPayload().getSignal().ordinal()] == 1) {
            function0.invoke();
        }
        return Unit.f159932a;
    }
}
