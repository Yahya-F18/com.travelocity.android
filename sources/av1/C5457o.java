package av1;

import androidx.compose.runtime.InterfaceC3048a;
import at1.C5389b;
import du3.C23268a;
import hu1.C33052b;
import iz2.InterfaceC35841c;
import ke.UiLinkAction;
import kotlin.C53512x1;
import kotlin.InterfaceC53426d3;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import md0.pa0;
import qt1.C63073f;
import vj0.InterfaceC77835d;
import vu1.C78371e;
import vu1.EnumC78408w0;
import xv3.InterfaceC84103o0;

/* compiled from: CreditCardComparisonTableSection.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a[\u0010\r\u001a\u00020\u00072\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0018\u0010\b\u001a\u0014\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u00042\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00070\t2\b\b\u0002\u0010\f\u001a\u00020\u000bH\u0001¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lwb/x$d;", "state", "Lkotlin/Function2;", "Lke/s3;", "Lmd0/pa0;", "", "onApplyClick", "Lkotlin/Function1;", "onInternalLinkAction", "Liz2/c;", "forceRefresh", "e", "(Ln0/d3;Lkotlin/jvm/functions/Function2;Lkotlin/jvm/functions/Function1;Liz2/c;Landroidx/compose/runtime/a;II)V", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: av1.o */
/* loaded from: classes18.dex */
public final class C5457o {

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: av1.o$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f29315d;

        /* renamed from: e */
        public /* synthetic */ Object f29316e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f29317f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f29318g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f29319h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f29320i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f29317f = interfaceC77835d;
            this.f29318g = coroutineContext;
            this.f29319h = function1;
            this.f29320i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f29317f, this.f29318g, this.f29319h, this.f29320i, continuation);
            aVar.f29316e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f29315d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f29316e;
            this.f29317f.subscribe(Reflection.m123839c(C33052b.class), interfaceC84103o0, this.f29318g, this.f29319h, this.f29320i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:114:0x021f  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00bc  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:76:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x0166  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0170  */
    /* renamed from: e */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m25197e(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p699wb.CreditCardComparisonTableSectionQuery.Data>> r17, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function2<? super ke.UiLinkAction, ? super md0.pa0, kotlin.Unit> r18, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ke.UiLinkAction, kotlin.Unit> r19, iz2.InterfaceC35841c r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 564
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: av1.C5457o.m25197e(n0.d3, kotlin.jvm.functions.Function2, kotlin.jvm.functions.Function1, iz2.c, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: f */
    public static final Unit m25198f(InterfaceC35841c interfaceC35841c, C33052b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC35841c.invoke();
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m25199g(C5389b c5389b, Function2 function2, UiLinkAction uiLinkAction, pa0 cardType) {
        Intrinsics.checkNotNullParameter(uiLinkAction, "uiLinkAction");
        Intrinsics.checkNotNullParameter(cardType, "cardType");
        c5389b.m25083a(C78371e.m246140a(cardType, EnumC78408w0.f321183e));
        function2.invoke(uiLinkAction, cardType);
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m25200h(C5389b c5389b, C63073f c63073f, Function1 function1, UiLinkAction uiLinkAction) {
        Intrinsics.checkNotNullParameter(uiLinkAction, "uiLinkAction");
        c5389b.m25083a(C78371e.m246141b(uiLinkAction));
        c63073f.m196315b(uiLinkAction, function1);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m25201i(InterfaceC53426d3 interfaceC53426d3, Function2 function2, Function1 function1, InterfaceC35841c interfaceC35841c, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m25197e(interfaceC53426d3, function2, function1, interfaceC35841c, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
