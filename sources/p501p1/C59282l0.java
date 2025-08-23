package p501p1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p500p0.C59138b;

/* compiled from: NestedVectorStack.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b\u0003\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\r\u0010\u0006\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\r\u0010\b\u001a\u00028\u0000¢\u0006\u0004\b\b\u0010\tJ\u001b\u0010\r\u001a\u00020\f2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00000\n¢\u0006\u0004\b\r\u0010\u000eR\u0016\u0010\u0011\u001a\u00020\u000f8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u0010R\u0016\u0010\u0014\u001a\u00020\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u0013R$\u0010\u0017\u001a\u0010\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\n0\u00158\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0016¨\u0006\u0018"}, m122960d2 = {"Lp1/l0;", "T", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Z", "b", "()Ljava/lang/Object;", "Lp0/b;", "vector", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lp0/b;)V", "", "I", "size", "", "[I", "currentIndexes", "", "[Lp0/b;", "vectors", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: p1.l0 */
/* loaded from: classes.dex */
public final class C59282l0<T> {

    /* renamed from: a, reason: from kotlin metadata */
    public int size;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public int[] currentIndexes = new int[16];

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public C59138b<T>[] vectors = new C59138b[16];

    /* renamed from: a */
    public final boolean m185322a() {
        int i14 = this.size;
        return i14 > 0 && this.currentIndexes[i14 - 1] >= 0;
    }

    /* renamed from: b */
    public final T m185323b() {
        int i14 = this.size;
        if (i14 <= 0) {
            throw new IllegalStateException("Cannot call pop() on an empty stack. Guard with a call to isNotEmpty()");
        }
        int i15 = i14 - 1;
        int i16 = this.currentIndexes[i15];
        C59138b<T> c59138b = this.vectors[i15];
        Intrinsics.m123812g(c59138b);
        if (i16 > 0) {
            this.currentIndexes[i15] = r5[i15] - 1;
        } else if (i16 == 0) {
            this.vectors[i15] = null;
            this.size--;
        }
        return c59138b.m185078p()[i16];
    }

    /* renamed from: c */
    public final void m185324c(@NotNull C59138b<T> vector) {
        if (vector.m185081s()) {
            return;
        }
        int i14 = this.size;
        int[] iArr = this.currentIndexes;
        if (i14 >= iArr.length) {
            int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length * 2);
            Intrinsics.checkNotNullExpressionValue(iArrCopyOf, "copyOf(this, newSize)");
            this.currentIndexes = iArrCopyOf;
            C59138b<T>[] c59138bArr = this.vectors;
            Object[] objArrCopyOf = Arrays.copyOf(c59138bArr, c59138bArr.length * 2);
            Intrinsics.checkNotNullExpressionValue(objArrCopyOf, "copyOf(this, newSize)");
            this.vectors = (C59138b[]) objArrCopyOf;
        }
        this.currentIndexes[i14] = vector.getSize() - 1;
        this.vectors[i14] = vector;
        this.size++;
    }
}
