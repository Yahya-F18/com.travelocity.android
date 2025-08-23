package kotlin.collections;

import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.sequences.Sequence;

/* compiled from: Sequences.kt */
@Metadata(m122959d1 = {"\u0000\u0011\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010(\n\u0000*\u0001\u0000\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u000f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00028\u00000\u0003H\u0096\u0002¨\u0006\u0004¸\u0006\u0000"}, m122960d2 = {"kotlin/sequences/SequencesKt__SequencesKt$Sequence$1", "Lkotlin/sequences/Sequence;", "iterator", "", "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class SlidingWindowKt$windowedSequence$$inlined$Sequence$1 implements Sequence<List<Object>> {

    /* renamed from: a */
    public final /* synthetic */ Sequence f160043a;

    /* renamed from: b */
    public final /* synthetic */ int f160044b;

    /* renamed from: c */
    public final /* synthetic */ int f160045c;

    /* renamed from: d */
    public final /* synthetic */ boolean f160046d;

    /* renamed from: e */
    public final /* synthetic */ boolean f160047e;

    @Override // kotlin.sequences.Sequence
    public Iterator<List<Object>> iterator() {
        return SlidingWindowKt.m123399b(this.f160043a.iterator(), this.f160044b, this.f160045c, this.f160046d, this.f160047e);
    }
}
