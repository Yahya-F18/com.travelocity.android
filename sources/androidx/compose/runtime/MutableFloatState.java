package androidx.compose.runtime;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.C53493s2;
import kotlin.InterfaceC53429e1;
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

/* compiled from: SnapshotFloatState.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0010\u0018\u00002\u00020\u00012\u00020\u00022\b\u0012\u0004\u0012\u00020\u00040\u0003:\u0001 B\u000f\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0004H\u0096\u0002¢\u0006\u0004\b\b\u0010\tJ\u001c\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u000b0\nH\u0096\u0002¢\u0006\u0004\b\f\u0010\rJ\u0017\u0010\u000f\u001a\u00020\u000b2\u0006\u0010\u0005\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u000f\u0010\u0010J)\u0010\u0014\u001a\u0004\u0018\u00010\u000e2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0012\u001a\u00020\u000e2\u0006\u0010\u0013\u001a\u00020\u000eH\u0016¢\u0006\u0004\b\u0014\u0010\u0015J\u000f\u0010\u0017\u001a\u00020\u0016H\u0016¢\u0006\u0004\b\u0017\u0010\u0018R\u0016\u0010\u001c\u001a\u00020\u00198\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001f\u001a\u00020\u000e8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u001d\u0010\u001eR$\u0010#\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00048V@VX\u0096\u000e¢\u0006\f\u001a\u0004\b \u0010!\"\u0004\b\"\u0010\u0007R\u001a\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00040$8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b%\u0010&¨\u0006("}, m122960d2 = {"Landroidx/compose/runtime/l;", "Ly0/h0;", "Ln0/e1;", "Ly0/u;", "", "value", "<init>", "(F)V", "s", "()Ljava/lang/Float;", "Lkotlin/Function1;", "", "component2", "()Lkotlin/jvm/functions/Function1;", "Ly0/i0;", "prependStateRecord", "(Ly0/i0;)V", "previous", "current", "applied", "mergeRecords", "(Ly0/i0;Ly0/i0;Ly0/i0;)Ly0/i0;", "", "toString", "()Ljava/lang/String;", "Landroidx/compose/runtime/l$a;", "d", "Landroidx/compose/runtime/l$a;", "next", "getFirstStateRecord", "()Ly0/i0;", "firstStateRecord", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()F", "k", "floatValue", "Ln0/r2;", "getPolicy", "()Ln0/r2;", "policy", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.runtime.l, reason: from toString */
/* loaded from: classes.dex */
public class MutableFloatState extends AbstractC84449h0 implements InterfaceC53429e1, InterfaceC84466u<Float> {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public a next;

    /* compiled from: SnapshotFloatState.kt */
    @Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\t\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0003\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\u0007\u0010\bJ\u000f\u0010\t\u001a\u00020\u0001H\u0016¢\u0006\u0004\b\t\u0010\nR\"\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u0007\u0010\u000b\u001a\u0004\b\f\u0010\r\"\u0004\b\u000e\u0010\u0005¨\u0006\u000f"}, m122960d2 = {"Landroidx/compose/runtime/l$a;", "Ly0/i0;", "", "value", "<init>", "(F)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ly0/i0;)V", "d", "()Ly0/i0;", "F", "i", "()F", "j", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.runtime.l$a */
    public static final class a extends AbstractC84451i0 {

        /* renamed from: c, reason: from kotlin metadata */
        public float value;

        public a(float f14) {
            this.value = f14;
        }

        @Override // p760y0.AbstractC84451i0
        /* renamed from: c */
        public void mo9482c(@NotNull AbstractC84451i0 value) {
            Intrinsics.m123813h(value, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
            this.value = ((a) value).value;
        }

        @Override // p760y0.AbstractC84451i0
        @NotNull
        /* renamed from: d */
        public AbstractC84451i0 mo9483d() {
            return new a(this.value);
        }

        /* renamed from: i, reason: from getter */
        public final float getValue() {
            return this.value;
        }

        /* renamed from: j */
        public final void m12775j(float f14) {
            this.value = f14;
        }
    }

    /* compiled from: SnapshotFloatState.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"", "it", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(F)V"}, m122961k = 3, m122962mv = {1, 8, 0})
    /* renamed from: androidx.compose.runtime.l$b */
    public static final class b extends Lambda implements Function1<Float, Unit> {
        public b() {
            super(1);
        }

        /* renamed from: a */
        public final void m12776a(float f14) {
            MutableFloatState.this.mo12772k(f14);
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(Float f14) {
            m12776a(f14.floatValue());
            return Unit.f159932a;
        }
    }

    public MutableFloatState(float f14) {
        a aVar = new a(f14);
        if (AbstractC84454k.INSTANCE.m265769e()) {
            a aVar2 = new a(f14);
            aVar2.m265743h(1);
            aVar.m265742g(aVar2);
        }
        this.next = aVar;
    }

    @Override // kotlin.InterfaceC53429e1, kotlin.InterfaceC53443h0
    /* renamed from: a */
    public float mo12771a() {
        return ((a) C84461p.m265836X(this.next, this)).getValue();
    }

    @Override // kotlin.InterfaceC53449i1
    @NotNull
    public Function1<Float, Unit> component2() {
        return new b();
    }

    @Override // p760y0.InterfaceC84447g0
    @NotNull
    public AbstractC84451i0 getFirstStateRecord() {
        return this.next;
    }

    @Override // p760y0.InterfaceC84466u
    @NotNull
    public InterfaceC53489r2<Float> getPolicy() {
        return C53493s2.m167633t();
    }

    @Override // kotlin.InterfaceC53429e1
    /* renamed from: k */
    public void mo12772k(float f14) {
        AbstractC84454k abstractC84454kM265767c;
        a aVar = (a) C84461p.m265818F(this.next);
        if (aVar.getValue() == f14) {
            return;
        }
        a aVar2 = this.next;
        C84461p.m265822J();
        synchronized (C84461p.m265821I()) {
            abstractC84454kM265767c = AbstractC84454k.INSTANCE.m265767c();
            ((a) C84461p.m265831S(aVar2, this, abstractC84454kM265767c, aVar)).m12775j(f14);
            Unit unit = Unit.f159932a;
        }
        C84461p.m265829Q(abstractC84454kM265767c, this);
    }

    @Override // p760y0.InterfaceC84447g0
    public AbstractC84451i0 mergeRecords(@NotNull AbstractC84451i0 previous, @NotNull AbstractC84451i0 current, @NotNull AbstractC84451i0 applied) {
        Intrinsics.m123813h(current, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        Intrinsics.m123813h(applied, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        if (((a) current).getValue() == ((a) applied).getValue()) {
            return current;
        }
        return null;
    }

    @Override // p760y0.InterfaceC84447g0
    public void prependStateRecord(@NotNull AbstractC84451i0 value) {
        Intrinsics.m123813h(value, "null cannot be cast to non-null type androidx.compose.runtime.SnapshotMutableFloatStateImpl.FloatStateStateRecord");
        this.next = (a) value;
    }

    @Override // kotlin.InterfaceC53449i1
    @NotNull
    /* renamed from: s, reason: merged with bridge method [inline-methods] */
    public Float component1() {
        return Float.valueOf(mo12771a());
    }

    @NotNull
    public String toString() {
        return "MutableFloatState(value=" + ((a) C84461p.m265818F(this.next)).getValue() + ")@" + hashCode();
    }
}
