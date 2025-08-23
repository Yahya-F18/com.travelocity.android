package hi3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: MTensor.kt */
@Metadata(m122959d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u0015\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u0014\n\u0002\b\b\u0018\u0000 \u000b2\u00020\u0001:\u0001\fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0015\u0010\b\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u000b\u0010\u0005R\u0016\u0010\u0003\u001a\u00020\u00028\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\f\u0010\rR\u0016\u0010\u000f\u001a\u00020\u00068\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010\u000eR$\u0010\u0015\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00108\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\f\u0010\u0014R\u0011\u0010\u0017\u001a\u00020\u00068F¢\u0006\u0006\u001a\u0004\b\u0012\u0010\u0016¨\u0006\u0018"}, m122960d2 = {"Lhi3/a;", "", "", "shape", "<init>", "([I)V", "", "i", "b", "(I)I", "", "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "[I", "I", "capacity", "", "<set-?>", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "[F", "()[F", "data", "()I", "shapeSize", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
/* renamed from: hi3.a */
/* loaded from: classes7.dex */
public final class C32181a {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public int[] shape;

    /* renamed from: b, reason: from kotlin metadata */
    public int capacity;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public float[] data;

    /* compiled from: MTensor.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0015\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0017\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lhi3/a$a;", "", "<init>", "()V", "", "shape", "", "b", "([I)I", "facebook-core_release"}, m122961k = 1, m122962mv = {1, 5, 1}, m122964xi = 48)
    /* renamed from: hi3.a$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: b */
        public final int m95263b(int[] shape) {
            if (shape.length == 0) {
                throw new UnsupportedOperationException("Empty array can't be reduced.");
            }
            int i14 = shape[0];
            int iM123247b0 = ArraysKt___ArraysKt.m123247b0(shape);
            int i15 = 1;
            if (1 <= iM123247b0) {
                while (true) {
                    i14 *= shape[i15];
                    if (i15 == iM123247b0) {
                        break;
                    }
                    i15++;
                }
            }
            return i14;
        }

        public Companion() {
        }
    }

    public C32181a(@NotNull int[] shape) {
        Intrinsics.checkNotNullParameter(shape, "shape");
        this.shape = shape;
        int iM95263b = INSTANCE.m95263b(shape);
        this.capacity = iM95263b;
        this.data = new float[iM95263b];
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final float[] getData() {
        return this.data;
    }

    /* renamed from: b */
    public final int m95259b(int i14) {
        return this.shape[i14];
    }

    /* renamed from: c */
    public final int m95260c() {
        return this.shape.length;
    }

    /* renamed from: d */
    public final void m95261d(@NotNull int[] shape) {
        Intrinsics.checkNotNullParameter(shape, "shape");
        this.shape = shape;
        int iM95263b = INSTANCE.m95263b(shape);
        float[] fArr = new float[iM95263b];
        System.arraycopy(this.data, 0, fArr, 0, Math.min(this.capacity, iM95263b));
        this.data = fArr;
        this.capacity = iM95263b;
    }
}
