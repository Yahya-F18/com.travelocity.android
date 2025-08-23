package kotlin.sequences;

import java.util.Iterator;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.Ref;

/* compiled from: _Sequences.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010(\n\u0002\b\u0003\b\n\u0018\u00002\b\u0012\u0004\u0012\u00028\u00000\u0001J\u0016\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0096\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"kotlin/sequences/SequencesKt___SequencesKt$minus$1", "Lkotlin/sequences/Sequence;", "", "iterator", "()Ljava/util/Iterator;", "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public final class SequencesKt___SequencesKt$minus$1 implements Sequence<Object> {

    /* renamed from: a */
    public final /* synthetic */ Sequence<Object> f164255a;

    /* renamed from: b */
    public final /* synthetic */ Object f164256b;

    /* compiled from: _Sequences.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0004\u0010\u0000\u001a\u00020\u0001\"\u0004\b\u0000\u0010\u00022\u0006\u0010\u0003\u001a\u0002H\u0002H\n¢\u0006\u0004\b\u0004\u0010\u0005"}, m122960d2 = {"<anonymous>", "", "T", "it", "invoke", "(Ljava/lang/Object;)Ljava/lang/Boolean;"}, m122961k = 3, m122962mv = {1, 9, 0}, m122964xi = 48)
    /* renamed from: kotlin.sequences.SequencesKt___SequencesKt$minus$1$a */
    public static final class C41366a extends Lambda implements Function1<Object, Boolean> {

        /* renamed from: d */
        public final /* synthetic */ Ref.BooleanRef f164257d;

        /* renamed from: e */
        public final /* synthetic */ Object f164258e;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public C41366a(Ref.BooleanRef booleanRef, Object obj) {
            super(1);
            this.f164257d = booleanRef;
            this.f164258e = obj;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function1
        public final Boolean invoke(Object obj) {
            boolean z14 = true;
            if (!this.f164257d.f160321d && Intrinsics.m123810e(obj, this.f164258e)) {
                this.f164257d.f160321d = true;
                z14 = false;
            }
            return Boolean.valueOf(z14);
        }
    }

    @Override // kotlin.sequences.Sequence
    public Iterator<Object> iterator() {
        return SequencesKt___SequencesKt.m130138r(this.f164255a, new C41366a(new Ref.BooleanRef(), this.f164256b)).iterator();
    }
}
