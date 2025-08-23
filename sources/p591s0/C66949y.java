package p591s0;

import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p627u0.C74598a;

/* compiled from: PersistentHashMapBuilderContentIterators.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010'\n\u0002\u0018\u0002\n\u0002\b\b\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022 \u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00040\u0003B\u001b\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0005¢\u0006\u0004\b\u0007\u0010\bJ\u001c\u0010\t\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004H\u0096\u0002¢\u0006\u0004\b\t\u0010\nR \u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u00058\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Ls0/y;", "K", "V", "Ls0/u;", "", "Ls0/i;", "parentIterator", "<init>", "(Ls0/i;)V", "q", "()Ljava/util/Map$Entry;", "g", "Ls0/i;", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: s0.y */
/* loaded from: classes.dex */
public final class C66949y<K, V> extends AbstractC66945u<K, V, Map.Entry<K, V>> {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final C66933i<K, V> parentIterator;

    public C66949y(@NotNull C66933i<K, V> c66933i) {
        this.parentIterator = c66933i;
    }

    @Override // java.util.Iterator
    @NotNull
    /* renamed from: q, reason: merged with bridge method [inline-methods] */
    public Map.Entry<K, V> next() {
        C74598a.m234687a(m209859g());
        m209865p(getIndex() + 2);
        return new C66927c(this.parentIterator, getBuffer()[getIndex() - 2], getBuffer()[getIndex() - 1]);
    }
}
