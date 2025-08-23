package aw3;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import du3.C23268a;
import kotlin.AbstractC7160d;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;
import zv3.EnumC88742a;
import zv3.InterfaceC88761t;

/* compiled from: Builders.kt */
@Metadata(m122959d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u0012\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002BT\u0012-\u0010\t\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003¢\u0006\u0002\b\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u0012\b\b\u0002\u0010\r\u001a\u00020\f\u0012\b\b\u0002\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J-\u0010\u0012\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000eH\u0014¢\u0006\u0004\b\u0012\u0010\u0013J\u001e\u0010\u0015\u001a\u00020\u00062\f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H\u0094@¢\u0006\u0004\b\u0015\u0010\u0016J\u000f\u0010\u0018\u001a\u00020\u0017H\u0016¢\u0006\u0004\b\u0018\u0010\u0019R;\u0010\t\u001a)\b\u0001\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u0003¢\u0006\u0002\b\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u0010\u001b¨\u0006\u001c"}, m122960d2 = {"Law3/f;", "T", "Lbw3/d;", "Lkotlin/Function2;", "Lzv3/t;", "Lkotlin/coroutines/Continuation;", "", "", "Lkotlin/ExtensionFunctionType;", "block", "Lkotlin/coroutines/CoroutineContext;", "context", "", "capacity", "Lzv3/a;", "onBufferOverflow", "<init>", "(Lkotlin/jvm/functions/Function2;Lkotlin/coroutines/CoroutineContext;ILzv3/a;)V", PhoneLaunchActivity.TAG, "(Lkotlin/coroutines/CoroutineContext;ILzv3/a;)Lbw3/d;", "scope", "e", "(Lzv3/t;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "", "toString", "()Ljava/lang/String;", "g", "Lkotlin/jvm/functions/Function2;", "kotlinx-coroutines-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: aw3.f */
/* loaded from: classes11.dex */
public class C5598f<T> extends AbstractC7160d<T> {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Function2<InterfaceC88761t<? super T>, Continuation<? super Unit>, Object> block;

    public /* synthetic */ C5598f(Function2 function2, CoroutineContext coroutineContext, int i14, EnumC88742a enumC88742a, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this(function2, (i15 & 2) != 0 ? EmptyCoroutineContext.f160155d : coroutineContext, (i15 & 4) != 0 ? -2 : i14, (i15 & 8) != 0 ? EnumC88742a.f367004d : enumC88742a);
    }

    /* renamed from: n */
    public static /* synthetic */ <T> Object m25608n(C5598f<T> c5598f, InterfaceC88761t<? super T> interfaceC88761t, Continuation<? super Unit> continuation) {
        Object objInvoke = c5598f.block.invoke(interfaceC88761t, continuation);
        return objInvoke == C23268a.m68194g() ? objInvoke : Unit.f159932a;
    }

    @Override // kotlin.AbstractC7160d
    /* renamed from: e */
    public Object mo25587e(@NotNull InterfaceC88761t<? super T> interfaceC88761t, @NotNull Continuation<? super Unit> continuation) {
        return m25608n(this, interfaceC88761t, continuation);
    }

    @Override // kotlin.AbstractC7160d
    @NotNull
    /* renamed from: f */
    public AbstractC7160d<T> mo25588f(@NotNull CoroutineContext context, int capacity, @NotNull EnumC88742a onBufferOverflow) {
        return new C5598f(this.block, context, capacity, onBufferOverflow);
    }

    @Override // kotlin.AbstractC7160d
    @NotNull
    public String toString() {
        return "block[" + this.block + "] -> " + super.toString();
    }

    /* JADX WARN: Multi-variable type inference failed */
    public C5598f(@NotNull Function2<? super InterfaceC88761t<? super T>, ? super Continuation<? super Unit>, ? extends Object> function2, @NotNull CoroutineContext coroutineContext, int i14, @NotNull EnumC88742a enumC88742a) {
        super(coroutineContext, i14, enumC88742a);
        this.block = function2;
    }
}
