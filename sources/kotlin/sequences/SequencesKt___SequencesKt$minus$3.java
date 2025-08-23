package kotlin.sequences;

import java.util.Collection;
import java.util.Iterator;
import kotlin.Metadata;
import kotlin.collections.C41068k;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Lambda;

/* compiled from: _Sequences.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0003\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"kotlin/sequences/SequencesKt___SequencesKt$minus$3", "Lkotlin/sequences/Sequence;", "", "iterator", "()Ljava/util/Iterator;", "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public final class SequencesKt___SequencesKt$minus$3 implements Sequence<Object> {

    /* renamed from: a */
    public final /* synthetic */ Iterable<Object> f164262a;

    /* renamed from: b */
    public final /* synthetic */ Sequence<Object> f164263b;

    /* compiled from: _Sequences.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"<anonymous>", "", "T", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: kotlin.sequences.SequencesKt___SequencesKt$minus$3$a */
    public static final class C41368a extends Lambda implements Function1<Object, Boolean> {

        /* renamed from: d */
        public final /* synthetic */ Collection<Object> f164264d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C41368a(Collection<Object> collection) {
            super(1);
            this.f164264d = collection;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(Object obj) {
            return Boolean.valueOf(this.f164264d.contains(obj));
        }
    }

    @Override // kotlin.sequences.Sequence
    public Iterator<Object> iterator() {
        Collection collectionM123546G = C41068k.m123546G(this.f164262a);
        return collectionM123546G.isEmpty() ? this.f164263b.iterator() : SequencesKt___SequencesKt.m130139s(this.f164263b, new C41368a(collectionM123546G)).iterator();
    }
}
