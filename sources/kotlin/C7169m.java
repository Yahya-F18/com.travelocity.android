package kotlin;

import aw3.InterfaceC5604i;
import aw3.InterfaceC5606j;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import du3.C23268a;
import dw3.C23606b;
import kotlin.BuilderInference;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.DebugMetadata;
import kotlin.coroutines.jvm.internal.DebugProbesKt;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import xv3.InterfaceC84103o0;

/* compiled from: FlowCoroutine.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001aA\u0010\u0007\u001a\u00028\u0000\"\u0004\b\u0000\u0010\u00002)\b\u0001\u0010\u0006\u001a#\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u0001¢\u0006\u0002\b\u0005H\u0080@¢\u0006\u0004\b\u0007\u0010\b\u001aR\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\u0004\b\u0000\u0010\u000025\b\u0001\u0010\u0006\u001a/\b\u0001\u0012\u0004\u0012\u00020\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\n\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00040\t¢\u0006\u0002\b\u0005H\u0000¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"R", "Lkotlin/Function2;", "Lxv3/o0;", "Lkotlin/coroutines/Continuation;", "", "Lkotlin/ExtensionFunctionType;", "block", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lkotlin/Function3;", "Law3/j;", "", "Law3/i;", "b", "(Lkotlin/jvm/functions/Function3;)Law3/i;", "kotlinx-coroutines-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: bw3.m */
/* loaded from: classes11.dex */
public final class C7169m {

    /* JADX INFO: Add missing generic type declarations: [R] */
    /* compiled from: SafeCollector.common.kt */
    @Metadata(m122959d1 = {"\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u001e\u0010\u0005\u001a\u00020\u00042\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096@¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"bw3/m$a", "Law3/i;", "Law3/j;", "collector", "", "collect", "(Law3/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: bw3.m$a */
    public static final class a<R> implements InterfaceC5604i<R> {

        /* renamed from: d */
        public final /* synthetic */ Function3 f37360d;

        public a(Function3 function3) {
            this.f37360d = function3;
        }

        @Override // aw3.InterfaceC5604i
        public Object collect(InterfaceC5606j<? super R> interfaceC5606j, Continuation<? super Unit> continuation) {
            Object objM30399a = C7169m.m30399a(new b(this.f37360d, interfaceC5606j, null), continuation);
            return objM30399a == C23268a.m68194g() ? objM30399a : Unit.f159932a;
        }
    }

    /* compiled from: FlowCoroutine.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0002\u001a\u00020\u0001*\u00020\u0000H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"Lxv3/o0;", "", "<anonymous>", "(Lxv3/o0;)V"}, m122961k = 3, m122962mv = {2, 0, 0})
    @DebugMetadata(m123674c = "kotlinx.coroutines.flow.internal.FlowCoroutineKt$scopedFlow$1$1", m123675f = "FlowCoroutine.kt", m123676l = {47}, m123677m = "invokeSuspend")
    /* renamed from: bw3.m$b */
    public static final class b extends SuspendLambda implements Function2<InterfaceC84103o0, Continuation<? super Unit>, Object> {

        /* renamed from: d */
        public int f37361d;

        /* renamed from: e */
        public /* synthetic */ Object f37362e;

        /* renamed from: f */
        public final /* synthetic */ Function3<InterfaceC84103o0, InterfaceC5606j<? super R>, Continuation<? super Unit>, Object> f37363f;

        /* renamed from: g */
        public final /* synthetic */ InterfaceC5606j<R> f37364g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public b(Function3<? super InterfaceC84103o0, ? super InterfaceC5606j<? super R>, ? super Continuation<? super Unit>, ? extends Object> function3, InterfaceC5606j<? super R> interfaceC5606j, Continuation<? super b> continuation) {
            super(2, continuation);
            this.f37363f = function3;
            this.f37364g = interfaceC5606j;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Continuation<Unit> create(Object obj, Continuation<?> continuation) {
            b bVar = new b(this.f37363f, this.f37364g, continuation);
            bVar.f37362e = obj;
            return bVar;
        }

        @Override // kotlin.coroutines.jvm.internal.BaseContinuationImpl
        public final Object invokeSuspend(Object obj) {
            Object objM68194g = C23268a.m68194g();
            int i14 = this.f37361d;
            if (i14 == 0) {
                ResultKt.m122984b(obj);
                InterfaceC84103o0 interfaceC84103o0 = (InterfaceC84103o0) this.f37362e;
                Function3<InterfaceC84103o0, InterfaceC5606j<? super R>, Continuation<? super Unit>, Object> function3 = this.f37363f;
                Object obj2 = this.f37364g;
                this.f37361d = 1;
                if (function3.invoke(interfaceC84103o0, obj2, this) == objM68194g) {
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
            return ((b) create(interfaceC84103o0, continuation)).invokeSuspend(Unit.f159932a);
        }
    }

    /* renamed from: a */
    public static final <R> Object m30399a(@BuilderInference @NotNull Function2<? super InterfaceC84103o0, ? super Continuation<? super R>, ? extends Object> function2, @NotNull Continuation<? super R> continuation) {
        C7168l c7168l = new C7168l(continuation.getContext(), continuation);
        Object objM69408b = C23606b.m69408b(c7168l, c7168l, function2);
        if (objM69408b == C23268a.m68194g()) {
            DebugProbesKt.c(continuation);
        }
        return objM69408b;
    }

    @NotNull
    /* renamed from: b */
    public static final <R> InterfaceC5604i<R> m30400b(@BuilderInference @NotNull Function3<? super InterfaceC84103o0, ? super InterfaceC5606j<? super R>, ? super Continuation<? super Unit>, ? extends Object> function3) {
        return new a(function3);
    }
}
