package p591s0;

import kotlin.Metadata;
import p627u0.C74598a;

/* compiled from: PersistentHashMapContentIterators.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u0001*\u0006\b\u0001\u0010\u0002 \u00012\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00010\u0003B\u0007¢\u0006\u0004\b\u0004\u0010\u0005J\u0010\u0010\u0006\u001a\u00028\u0001H\u0096\u0002¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Ls0/z;", "K", "V", "Ls0/u;", "<init>", "()V", "next", "()Ljava/lang/Object;", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: s0.z */
/* loaded from: classes.dex */
public final class C66950z<K, V> extends AbstractC66945u<K, V, V> {
    @Override // java.util.Iterator
    public V next() {
        C74598a.m234687a(m209859g());
        m209865p(getIndex() + 2);
        return (V) getBuffer()[getIndex() - 1];
    }
}
