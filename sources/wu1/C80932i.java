package wu1;

import androidx.compose.runtime.InterfaceC3048a;
import at1.C5389b;
import bt1.InterfaceC7001a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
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
import vu1.C78371e;
import xv3.InterfaceC84103o0;

/* compiled from: CreditCardFAQSection.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001aA\u0010\n\u001a\u00020\u00062\u0012\u0010\u0003\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00020\u00010\u00002\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00060\u00042\b\b\u0002\u0010\t\u001a\u00020\bH\u0001¢\u0006\u0004\b\n\u0010\u000b¨\u0006\f"}, m122960d2 = {"Ln0/d3;", "Luz2/d;", "Lwb/a0$h;", "state", "Lkotlin/Function1;", "Lke/s3;", "", "onInternalLinkAction", "Liz2/c;", "forceRefresh", PhoneLaunchActivity.TAG, "(Ln0/d3;Lkotlin/jvm/functions/Function1;Liz2/c;Landroidx/compose/runtime/a;II)V", "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: wu1.i */
/* loaded from: classes18.dex */
public final class C80932i {

    /* compiled from: SignalExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "com.eg.android.core.signals.SignalExtensionsKt$subscribeComposable$1$1", m123675f = "SignalExtensions.kt", m123676l = {}, m123677m = "invokeSuspend")
    @SourceDebugExtension
    /* renamed from: wu1.i$a */
    public static final class a extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f334337d;

        /* renamed from: e */
        public /* synthetic */ Object f334338e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC77835d f334339f;

        /* renamed from: g */
        public final /* synthetic */ CoroutineContext f334340g;

        /* renamed from: h */
        public final /* synthetic */ Function1 f334341h;

        /* renamed from: i */
        public final /* synthetic */ Function1 f334342i;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC77835d interfaceC77835d, CoroutineContext coroutineContext, Function1 function1, Function1 function12, Continuation continuation) {
            super(2, continuation);
            this.f334339f = interfaceC77835d;
            this.f334340g = coroutineContext;
            this.f334341h = function1;
            this.f334342i = function12;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            a aVar = new a(this.f334339f, this.f334340g, this.f334341h, this.f334342i, continuation);
            aVar.f334338e = obj;
            return aVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            C23268a.m68194g();
            if (this.f334337d != 0) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.m122984b(obj);
            InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f334338e;
            this.f334339f.subscribe(Reflection.m123839c(C33052b.class), interfaceC84103o0, this.f334340g, this.f334341h, this.f334342i);
            return Unit.f159932a;
        }

        @Override // kotlin.jvm.functions.Function2
        public final Object invoke(InterfaceC84103o0 interfaceC84103o0, Continuation<? super Unit> continuation) {
            return ((a) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:105:0x0225  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00a3  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:62:0x00eb  */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0129  */
    /* JADX WARN: Removed duplicated region for block: B:70:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0153  */
    /* JADX WARN: Removed duplicated region for block: B:74:0x0158  */
    /* renamed from: f */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final void m256072f(@org.jetbrains.annotations.NotNull final kotlin.InterfaceC53426d3<? extends uz2.AbstractC76863d<p699wb.CreditCardFAQSectionQuery.Data>> r18, @org.jetbrains.annotations.NotNull final kotlin.jvm.functions.Function1<? super ke.UiLinkAction, kotlin.Unit> r19, iz2.InterfaceC35841c r20, androidx.compose.runtime.InterfaceC3048a r21, final int r22, final int r23) {
        /*
            Method dump skipped, instructions count: 569
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: wu1.C80932i.m256072f(n0.d3, kotlin.jvm.functions.Function1, iz2.c, androidx.compose.runtime.a, int, int):void");
    }

    /* renamed from: g */
    public static final Unit m256073g(InterfaceC35841c interfaceC35841c, C33052b it) {
        Intrinsics.checkNotNullParameter(it, "it");
        interfaceC35841c.invoke();
        return Unit.f159932a;
    }

    /* renamed from: h */
    public static final Unit m256074h(C5389b c5389b, C63073f c63073f, Function1 function1, UiLinkAction uiLinkAction) {
        Intrinsics.checkNotNullParameter(uiLinkAction, "uiLinkAction");
        c5389b.m25083a(C78371e.m246141b(uiLinkAction));
        c63073f.m196315b(uiLinkAction, function1);
        return Unit.f159932a;
    }

    /* renamed from: i */
    public static final Unit m256075i(C5389b c5389b, String article) {
        Intrinsics.checkNotNullParameter(article, "article");
        c5389b.m25083a(new InterfaceC7001a.FaqArticleSelected(article));
        return Unit.f159932a;
    }

    /* renamed from: j */
    public static final Unit m256076j(C5389b c5389b) {
        c5389b.m25083a(InterfaceC7001a.f.f36567a);
        return Unit.f159932a;
    }

    /* renamed from: k */
    public static final Unit m256077k(InterfaceC53426d3 interfaceC53426d3, Function1 function1, InterfaceC35841c interfaceC35841c, int i14, int i15, InterfaceC3048a interfaceC3048a, int i16) {
        m256072f(interfaceC53426d3, function1, interfaceC35841c, interfaceC3048a, C53512x1.m167679a(i14 | 1), i15);
        return Unit.f159932a;
    }
}
