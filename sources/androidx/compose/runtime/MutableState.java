package androidx.compose.runtime;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.InterfaceC53489r2;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.JvmName;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p760y0.AbstractC84449h0;
import p760y0.AbstractC84451i0;
import p760y0.AbstractC84454k;
import p760y0.C84461p;
import p760y0.InterfaceC84466u;

/* compiled from: SnapshotState.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\b\u0010\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u00022\b\u0012\u0004\u0012\u00028\u00000\u0003:\u0001+B\u001d\u0012\u0006\u0010\u0004\u001a\u00028\u0000\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u0017\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0004\u001a\u00020\tH\u0016¢\u0006\u0004\b\u000b\u0010\fJ)\u0010\u0010\u001a\u0004\u0018\u00010\t2\u0006\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\t2\u0006\u0010\u000f\u001a\u00020\tH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u000f\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0015\u001a\u00028\u0000H\u0096\u0002¢\u0006\u0004\b\u0015\u0010\u0016J\u001c\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00020\n0\u0017H\u0096\u0002¢\u0006\u0004\b\u0018\u0010\u0019R \u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u00058\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\u0006\u0010\u001a\u001a\u0004\b\u001b\u0010\u001cR\u001c\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00000\u001d8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010\u001fR*\u0010\u0004\u001a\u00028\u00002\u0006\u0010\u0004\u001a\u00028\u00008V@VX\u0096\u000e¢\u0006\u0012\u0012\u0004\b#\u0010$\u001a\u0004\b \u0010\u0016\"\u0004\b!\u0010\"R\u0017\u0010'\u001a\u00028\u00008G¢\u0006\f\u0012\u0004\b&\u0010$\u001a\u0004\b%\u0010\u0016R\u0014\u0010*\u001a\u00020\t8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b(\u0010)¨\u0006,"}, m122960d2 = {"Landroidx/compose/runtime/o;", "T", "Ly0/h0;", "Ly0/u;", "value", "Ln0/r2;", "policy", "<init>", "(Ljava/lang/Object;Ln0/r2;)V", "Ly0/i0;", "", "prependStateRecord", "(Ly0/i0;)V", "previous", "current", "applied", "mergeRecords", "(Ly0/i0;Ly0/i0;Ly0/i0;)Ly0/i0;", "", "toString", "()Ljava/lang/String;", "component1", "()Ljava/lang/Object;", "Lkotlin/Function1;", "component2", "()Lkotlin/jvm/functions/Function1;", "Ln0/r2;", "getPolicy", "()Ln0/r2;", "Landroidx/compose/runtime/o$a;", "next", "Landroidx/compose/runtime/o$a;", "getValue", "setValue", "(Ljava/lang/Object;)V", "getValue$annotations", "()V", "getDebuggerDisplayValue", "getDebuggerDisplayValue$annotations", "debuggerDisplayValue", "getFirstStateRecord", "()Ly0/i0;", "firstStateRecord", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.runtime.o, reason: from toString */
/* loaded from: classes.dex */
public class MutableState<T> extends AbstractC84449h0 implements InterfaceC84466u<T> {
    public static final int $stable = 0;

    @NotNull
    private a<T> next;

    @NotNull
    private final InterfaceC53489r2<T> policy;

    /* compiled from: SnapshotState.kt */
    @Metadata(m122959d1 = {"\u0000\u0016\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\t\b\u0002\u0018\u0000*\u0004\b\u0001\u0010\u00012\u00020\u0002B\u000f\u0012\u0006\u0010\u0003\u001a\u00028\u0001¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00072\u0006\u0010\u0006\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\b\u0010\tJ\u000f\u0010\n\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\n\u0010\u000bR\"\u0010\u0006\u001a\u00028\u00018\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0005¨\u0006\u0010"}, m122960d2 = {"Landroidx/compose/runtime/o$a;", "T", "Ly0/i0;", "myValue", "<init>", "(Ljava/lang/Object;)V", "value", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ly0/i0;)V", "d", "()Ly0/i0;", "Ljava/lang/Object;", "i", "()Ljava/lang/Object;", "j", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.runtime.o$a */
    public static final class a<T> extends AbstractC84451i0 {

        /* renamed from: c, reason: from kotlin metadata */
        public T value;

        public a(T t14) {
            this.value = t14;
        }

        @Override // p760y0.AbstractC84451i0
        /* renamed from: c */
        public void mo9482c(@NotNull AbstractC84451i0 value) {
            Intrinsics.m123813h(value, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord>");
            this.value = ((a) value).value;
        }

        @Override // p760y0.AbstractC84451i0
        @NotNull
        /* renamed from: d */
        public AbstractC84451i0 mo9483d() {
            return new a(this.value);
        }

        /* renamed from: i */
        public final T m12787i() {
            return this.value;
        }

        /* renamed from: j */
        public final void m12788j(T t14) {
            this.value = t14;
        }
    }

    /* compiled from: SnapshotState.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u0002\"\u0004\b\u0000\u0010\u00002\u0006\u0010\u0001\u001a\u00028\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"T", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Object;)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.runtime.o$b */
    public static final class b extends Lambda implements Function1<T, Unit> {

        /* renamed from: d */
        public final /* synthetic */ MutableState<T> f17848d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(MutableState<T> mutableState) {
            super(1);
            this.f17848d = mutableState;
        }

        /* renamed from: a */
        public final void m12789a(T t14) {
            this.f17848d.setValue(t14);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Object obj) {
            m12789a(obj);
            return Unit.f159932a;
        }
    }

    public MutableState(T t14, @NotNull InterfaceC53489r2<T> interfaceC53489r2) {
        this.policy = interfaceC53489r2;
        a<T> aVar = new a<>(t14);
        if (AbstractC84454k.INSTANCE.m265769e()) {
            a aVar2 = new a(t14);
            aVar2.m265743h(1);
            aVar.m265742g(aVar2);
        }
        this.next = aVar;
    }

    @Override // kotlin.InterfaceC53449i1
    public T component1() {
        return getValue();
    }

    @Override // kotlin.InterfaceC53449i1
    @NotNull
    public Function1<T, Unit> component2() {
        return new b(this);
    }

    @JvmName
    public final T getDebuggerDisplayValue() {
        return (T) ((a) C84461p.m265818F(this.next)).m12787i();
    }

    @Override // p760y0.InterfaceC84447g0
    @NotNull
    public AbstractC84451i0 getFirstStateRecord() {
        return this.next;
    }

    @Override // p760y0.InterfaceC84466u
    @NotNull
    public InterfaceC53489r2<T> getPolicy() {
        return this.policy;
    }

    @Override // kotlin.InterfaceC53449i1, kotlin.InterfaceC53426d3
    public T getValue() {
        return (T) ((a) C84461p.m265836X(this.next, this)).m12787i();
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // p760y0.InterfaceC84447g0
    public AbstractC84451i0 mergeRecords(@NotNull AbstractC84451i0 previous, @NotNull AbstractC84451i0 current, @NotNull AbstractC84451i0 applied) {
        Intrinsics.m123813h(previous, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        a aVar = (a) previous;
        Intrinsics.m123813h(current, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        a aVar2 = (a) current;
        Intrinsics.m123813h(applied, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        a aVar3 = (a) applied;
        if (getPolicy().mo9509a(aVar2.m12787i(), aVar3.m12787i())) {
            return current;
        }
        Object objM167609b = getPolicy().m167609b(aVar.m12787i(), aVar2.m12787i(), aVar3.m12787i());
        if (objM167609b == null) {
            return null;
        }
        AbstractC84451i0 abstractC84451i0Mo9483d = aVar3.mo9483d();
        Intrinsics.m123813h(abstractC84451i0Mo9483d, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl.mergeRecords$lambda$4>");
        ((a) abstractC84451i0Mo9483d).m12788j(objM167609b);
        return abstractC84451i0Mo9483d;
    }

    @Override // p760y0.InterfaceC84447g0
    public void prependStateRecord(@NotNull AbstractC84451i0 value) {
        Intrinsics.m123813h(value, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableStateImpl.StateStateRecord<T of androidx.compose.runtime.SnapshotMutableStateImpl>");
        this.next = (a) value;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // kotlin.InterfaceC53449i1
    public void setValue(T t14) {
        AbstractC84454k abstractC84454kM265767c;
        a aVar = (a) C84461p.m265818F(this.next);
        if (getPolicy().mo9509a(aVar.m12787i(), t14)) {
            return;
        }
        a<T> aVar2 = this.next;
        C84461p.m265822J();
        synchronized (C84461p.m265821I()) {
            abstractC84454kM265767c = AbstractC84454k.INSTANCE.m265767c();
            ((a) C84461p.m265831S(aVar2, this, abstractC84454kM265767c, aVar)).m12788j(t14);
            Unit unit = Unit.f159932a;
        }
        C84461p.m265829Q(abstractC84454kM265767c, this);
    }

    @NotNull
    public String toString() {
        return "MutableState(value=" + ((a) C84461p.m265818F(this.next)).m12787i() + ")@" + hashCode();
    }

    public static /* synthetic */ void getDebuggerDisplayValue$annotations() {
    }

    public static /* synthetic */ void getValue$annotations() {
    }
}
