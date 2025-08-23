package nm3;

import java.io.Serializable;
import java.util.Arrays;
import java.util.Comparator;

/* compiled from: CompoundOrdering.java */
/* renamed from: nm3.c0 */
/* loaded from: classes10.dex */
public final class C55479c0<T> extends AbstractC55496h1<T> implements Serializable {
    private static final long serialVersionUID = 0;

    /* renamed from: d */
    public final Comparator<? super T>[] f219664d;

    public C55479c0(Comparator<? super T> comparator, Comparator<? super T> comparator2) {
        this.f219664d = new Comparator[]{comparator, comparator2};
    }

    @Override // nm3.AbstractC55496h1, java.util.Comparator
    public int compare(T t14, T t15) {
        int i14 = 0;
        while (true) {
            Comparator<? super T>[] comparatorArr = this.f219664d;
            if (i14 >= comparatorArr.length) {
                return 0;
            }
            int iCompare = comparatorArr[i14].compare(t14, t15);
            if (iCompare != 0) {
                return iCompare;
            }
            i14++;
        }
    }

    @Override // java.util.Comparator
    public boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof C55479c0) {
            return Arrays.equals(this.f219664d, ((C55479c0) obj).f219664d);
        }
        return false;
    }

    public int hashCode() {
        return Arrays.hashCode(this.f219664d);
    }

    public String toString() {
        return "Ordering.compound(" + Arrays.toString(this.f219664d) + ")";
    }
}
