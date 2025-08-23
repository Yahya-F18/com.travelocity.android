package p591s0;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: PersistentHashMapBuilderContentIterators.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u0001*\u0004\b\u0001\u0010\u00022\u0014\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u0001\u0012\u0004\u0012\u00028\u00010\u0003B\u001b\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00028\u0000\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Ls0/m;", "K", "V", "Ls0/g;", "Ls0/f;", "builder", "<init>", "(Ls0/f;)V", "runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: s0.m */
/* loaded from: classes.dex */
public final class C66937m<K, V> extends C66931g<K, V, V> {
    /* JADX WARN: Illegal instructions before constructor call */
    public C66937m(@NotNull C66930f<K, V> c66930f) {
        AbstractC66945u[] abstractC66945uArr = new AbstractC66945u[8];
        for (int i14 = 0; i14 < 8; i14++) {
            abstractC66945uArr[i14] = new C66950z();
        }
        super(c66930f, abstractC66945uArr);
    }
}
