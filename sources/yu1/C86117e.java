package yu1;

import androidx.compose.p019ui.Modifier;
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

/* compiled from: CreditCardIneligibleMessageBanner.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aK\u0010\f\u001a\u00020\b2\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00042\u0012\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\b0\u00062\b\b\u0002\u0010\u000b\u001a\u00020\nH\u0001¢\u0006\u0004\b\f\u0010\r¨\u0006\u000e"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lwb/b0$c;", "state", "Landroidx/compose/ui/Modifier;", "modifier", "Lkotlin/Function1;", "Lke/s3;", "", "onInternalLinkAction", "Liz2/c;", "forceRefresh", "d", "(Ln0/d3;Landroidx/compose/ui/Modifier;Lkotlin/jvm/functions/Function1;Liz2/c;Landroidx/compose/runtime/a;II)V", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: yu1.e */
/* loaded from: classes18.dex */
public final class C86117e {

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: yu1.e$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f355263d;

        /* renamed from: e */
        public /* synthetic */ Object f355264e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f355265f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f355266g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f355267h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f355268i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f355265f = interfaceC77835d;
            this.f355266g = coroutineContext;
            this.f355267h = function1;
            this.f355268i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f355265f, this.f355266g, this.f355267h, this.f355268i, continuation);
            aVar.f355264e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f355263d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f355264e;
            this.f355265f.subscribe(Reflection.m123839c(C33052b.class), interfaceC84103o0, this.f355266g, this.f355267h, this.f355268i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:111:0x01f3  */
    /* JADX WARN: Removed duplicated region for block: B:115:0x01ff  */
    /* JADX WARN: Removed duplicated region for block: B:117:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:26:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:27:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:36:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x0092  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00ae  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00b1  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00b6  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x00c1  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x00cc  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x0114  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x0152  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x0176  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x017b  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x017f  */
    /* renamed from: d */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m270379d(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p699wb.CreditCardIneligibleMessageBannerQuery.Data>> r18, androidx.compose.p019ui.Modifier r19, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ke.UiLinkAction, kotlin.Unit> r20, iz2.InterfaceC35841c r21, androidx.compose.runtime.InterfaceC3048a r22, final int r23, final int r24) {
        /*
            Method dump skipped, instructions count: 522
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: yu1.C86117e.m270379d(n0.d3, androidx.compose.ui.Modifier, kotlin.jvm.functions.Function1, iz2.c, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: e */
    public static final Unit m270380e(InterfaceC35841c interfaceC35841c, C33052b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC35841c.invoke();
        return Unit.f159932a;
    }

    /* renamed from: f */
    public static final Unit m270381f(C63073f c63073f, Function1 function1, UiLinkAction uiLinkAction) {
        Intrinsics.checkNotNullParameter(uiLinkAction, "uiLinkAction");
        c63073f.m196315b(uiLinkAction, function1);
        return Unit.f159932a;
    }

    /* renamed from: g */
    public static final Unit m270382g(InterfaceC53426d3 interfaceC53426d3, Modifier modifier, Function1 function1, InterfaceC35841c interfaceC35841c, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m270379d(interfaceC53426d3, modifier, function1, interfaceC35841c, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
