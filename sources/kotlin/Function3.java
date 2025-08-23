package kotlin;

import aw3.InterfaceC5606j;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.SuspendFunction;
import kotlin.jvm.internal.FunctionReferenceImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.TypeIntrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SafeCollector.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\"D\u0010\t\u001a,\u0012\f\u0012\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u0001\u0012\u0006\u0012\u0004\u0018\u00010\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00008\u0002X\u0082\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u0012\u0004\b\u0007\u0010\b¨\u0006\n"}, m122960d2 = {"Lkotlin/Function3;", "Law3/j;", "", "Lkotlin/coroutines/Continuation;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function3;", "getEmitFun$annotations", "()V", "emitFun", "kotlinx-coroutines-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: bw3.u, reason: from Kotlin metadata */
/* loaded from: classes11.dex */
public final class Function3 {

    /* renamed from: a */
    @NotNull
    public static final kotlin.jvm.functions.Function3<InterfaceC5606j<Object>, Object, Continuation<? super Unit>, Object> f37376a;

    /* compiled from: SafeCollector.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: bw3.u$a */
    public /* synthetic */ class a extends FunctionReferenceImpl implements kotlin.jvm.functions.Function3<InterfaceC5606j<? super Object>, Object, Continuation<? super Unit>, Object>, SuspendFunction {

        /* renamed from: d */
        public static final a f37377d = new a();

        public a() {
            super(3, InterfaceC5606j.class, "emit", "emit(Ljava/lang/Object;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", 0);
        }

        @Override // kotlin.jvm.functions.Function3
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public final Object invoke(InterfaceC5606j<Object> interfaceC5606j, Object obj, Continuation<? super Unit> continuation) {
            return interfaceC5606j.emit(obj, continuation);
        }
    }

    static {
        a aVar = a.f37377d;
        Intrinsics.m123813h(aVar, "null cannot be cast to non-null type kotlin.Function3<kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>, kotlin.Any?, kotlin.coroutines.Continuation<kotlin.Unit>, kotlin.Any?>");
        f37376a = (kotlin.jvm.functions.Function3) TypeIntrinsics.m123877f(aVar, 3);
    }
}
