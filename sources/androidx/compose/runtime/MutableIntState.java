package androidx.compose.runtime;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53493s2;
import kotlin.InterfaceC53434f1;
import kotlin.InterfaceC53489r2;
import kotlin.Metadata;
import kotlin.Unit;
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

/* compiled from: SnapshotIntState.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0010\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003:\u0001(B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\nH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR$\u0010#\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010\u0007R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00040$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006)"}, m122960d2 = {"Landroidx/compose/runtime/m;", "Ly0/h0;", "Ln0/f1;", "Ly0/u;", "", "value", "<init>", "(I)V", "s", "()Ljava/lang/Integer;", "Lkotlin/Function1;", "", "component2", "()Lkotlin/jvm/functions/Function1;", "Ly0/i0;", "prependStateRecord", "(Ly0/i0;)V", "previous", "current", "applied", "mergeRecords", "(Ly0/i0;Ly0/i0;Ly0/i0;)Ly0/i0;", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/runtime/m$a;", "d", "Landroidx/compose/runtime/m$a;", "next", "getFirstStateRecord", "()Ly0/i0;", "firstStateRecord", "getIntValue", "()I", "setIntValue", "intValue", "Ln0/r2;", "getPolicy", "()Ln0/r2;", "policy", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.runtime.m, reason: from toString */
/* loaded from: classes.dex */
public class MutableIntState extends AbstractC84449h0 implements InterfaceC53434f1, InterfaceC84466u<Integer> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public a next;

    /* compiled from: SnapshotIntState.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u0005¨\u0006\u000f"}, m122960d2 = {"Landroidx/compose/runtime/m$a;", "Ly0/i0;", "", "value", "<init>", "(I)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ly0/i0;)V", "d", "()Ly0/i0;", "I", "i", "()I", "j", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.runtime.m$a */
    public static final class a extends AbstractC84451i0 {

        /* renamed from: c, reason: from kotlin metadata */
        public int value;

        public a(int i14) {
            this.value = i14;
        }

        @Override // p760y0.AbstractC84451i0
        /* renamed from: c */
        public void mo9482c(@NotNull AbstractC84451i0 value) {
            Intrinsics.m123813h(value, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
            this.value = ((a) value).value;
        }

        @Override // p760y0.AbstractC84451i0
        @NotNull
        /* renamed from: d */
        public AbstractC84451i0 mo9483d() {
            return new a(this.value);
        }

        /* renamed from: i, reason: from getter */
        public final int getValue() {
            return this.value;
        }

        /* renamed from: j */
        public final void m12779j(int i14) {
            this.value = i14;
        }
    }

    /* compiled from: SnapshotIntState.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.runtime.m$b */
    public static final class b extends Lambda implements Function1<Integer, Unit> {
        public b() {
            super(1);
        }

        /* renamed from: a */
        public final void m12780a(int i14) {
            MutableIntState.this.setIntValue(i14);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Integer num) {
            m12780a(num.intValue());
            return Unit.f159932a;
        }
    }

    public MutableIntState(int i14) {
        a aVar = new a(i14);
        if (AbstractC84454k.INSTANCE.m265769e()) {
            a aVar2 = new a(i14);
            aVar2.m265743h(1);
            aVar.m265742g(aVar2);
        }
        this.next = aVar;
    }

    @Override // kotlin.InterfaceC53449i1
    @NotNull
    public Function1<Integer, Unit> component2() {
        return new b();
    }

    @Override // p760y0.InterfaceC84447g0
    @NotNull
    public AbstractC84451i0 getFirstStateRecord() {
        return this.next;
    }

    @Override // kotlin.InterfaceC53434f1, kotlin.InterfaceC53467m0
    public int getIntValue() {
        return ((a) C84461p.m265836X(this.next, this)).getValue();
    }

    @Override // p760y0.InterfaceC84466u
    @NotNull
    public InterfaceC53489r2<Integer> getPolicy() {
        return C53493s2.m167633t();
    }

    @Override // p760y0.InterfaceC84447g0
    public AbstractC84451i0 mergeRecords(@NotNull AbstractC84451i0 previous, @NotNull AbstractC84451i0 current, @NotNull AbstractC84451i0 applied) {
        Intrinsics.m123813h(current, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        Intrinsics.m123813h(applied, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        if (((a) current).getValue() == ((a) applied).getValue()) {
            return current;
        }
        return null;
    }

    @Override // p760y0.InterfaceC84447g0
    public void prependStateRecord(@NotNull AbstractC84451i0 value) {
        Intrinsics.m123813h(value, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableIntStateImpl.IntStateStateRecord");
        this.next = (a) value;
    }

    @Override // kotlin.InterfaceC53449i1
    @NotNull
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public Integer component1() {
        return Integer.valueOf(getIntValue());
    }

    @Override // kotlin.InterfaceC53434f1
    public void setIntValue(int i14) {
        AbstractC84454k abstractC84454kM265767c;
        a aVar = (a) C84461p.m265818F(this.next);
        if (aVar.getValue() != i14) {
            a aVar2 = this.next;
            C84461p.m265822J();
            synchronized (C84461p.m265821I()) {
                abstractC84454kM265767c = AbstractC84454k.INSTANCE.m265767c();
                ((a) C84461p.m265831S(aVar2, this, abstractC84454kM265767c, aVar)).m12779j(i14);
                Unit unit = Unit.f159932a;
            }
            C84461p.m265829Q(abstractC84454kM265767c, this);
        }
    }

    @NotNull
    public String toString() {
        return "MutableIntState(value=" + ((a) C84461p.m265818F(this.next)).getValue() + ")@" + hashCode();
    }
}
