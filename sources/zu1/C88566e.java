package zu1;

import androidx.compose.runtime.InterfaceC3048a;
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
import qt1.C63073f;
import vj0.InterfaceC77835d;
import xv3.InterfaceC84103o0;

/* compiled from: CreditCardOneKeyCashSection.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aA\u0010\n\u001a\u00020\u00062\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\b\b\u0002\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lwb/c0$e;", "state", "Lkotlin/Function1;", "Lke/s3;", "", "onInternalLinkAction", "Liz2/c;", "forceRefresh", "d", "(Ln0/d3;Lkotlin/jvm/functions/Function1;Liz2/c;Landroidx/compose/runtime/a;II)V", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: zu1.e */
/* loaded from: classes18.dex */
public final class C88566e {

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: zu1.e$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f366516d;

        /* renamed from: e */
        public /* synthetic */ Object f366517e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f366518f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f366519g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f366520h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f366521i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f366518f = interfaceC77835d;
            this.f366519g = coroutineContext;
            this.f366520h = function1;
            this.f366521i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f366518f, this.f366519g, this.f366520h, this.f366521i, continuation);
            aVar.f366517e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f366516d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f366517e;
            this.f366518f.subscribe(Reflection.m123839c(C33052b.class), interfaceC84103o0, this.f366519g, this.f366520h, this.f366521i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:52:0x008f  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00d7  */
    /* JADX WARN: Removed duplicated region for block: B:65:0x0115  */
    /* JADX WARN: Removed duplicated region for block: B:68:0x0139  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x013e  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0142  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x01a8  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m278458d(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p699wb.CreditCardOneKeyCashSectionQuery.Data>> r10, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ke.UiLinkAction, kotlin.Unit> r11, final iz2.InterfaceC35841c r12, androidx.compose.runtime.InterfaceC3048a r13, final int r14, final int r15) {
        /*
            Method dump skipped, instructions count: 448
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: zu1.C88566e.m278458d(n0.d3, kotlin.jvm.functions.Function1, iz2.c, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m278459e(InterfaceC35841c interfaceC35841c, C33052b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC35841c.invoke();
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m278460f(C63073f c63073f, Function1 function1, UiLinkAction uiLinkAction) {
        Intrinsics.checkNotNullParameter(uiLinkAction, "uiLinkAction");
        c63073f.m196315b(uiLinkAction, function1);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m278461g(InterfaceC53426d3 interfaceC53426d3, Function1 function1, InterfaceC35841c interfaceC35841c, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m278458d(interfaceC53426d3, function1, interfaceC35841c, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
