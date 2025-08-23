package p591s0;

import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p627u0.C74598a;

/* compiled from: PersistentHashMapContentIterators.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010&\n\u0002\b\u0005\b\u0000\u0018\u0000*\u0006\b\u0000\u0010\u0001 \u0001*\u0006\b\u0001\u0010\u0002 \u00012 \u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\u0003B\u0007¢\u0006\u0004\b\u0005\u0010\u0006J\u001c\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004H\u0096\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Ls0/v;", "K", "V", "Ls0/u;", "", "<init>", "()V", "q", "()Ljava/util/Map$Entry;", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: s0.v */
/* loaded from: classes.dex */
public final class C66946v<K, V> extends AbstractC66945u<K, V, Map.Entry<? extends K, ? extends V>> {
    @Override // java.util.Iterator
    @NotNull
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public Map.Entry<K, V> next() {
        C74598a.m234687a(m209859g());
        m209865p(getIndex() + 2);
        return new C66926b(getBuffer()[getIndex() - 2], getBuffer()[getIndex() - 1]);
    }
}
