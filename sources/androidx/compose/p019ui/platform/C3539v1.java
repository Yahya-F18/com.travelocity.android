package androidx.compose.p019ui.platform;

import android.graphics.Matrix;
import androidx.compose.p019ui.graphics.C3171f1;
import androidx.compose.p019ui.graphics.C3181i;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LayerMatrixCache.android.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\b\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\u00020\u0002B?\u00126\u0010\n\u001a2\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0003¢\u0006\u0004\b\u000b\u0010\fJ\r\u0010\r\u001a\u00020\t¢\u0006\u0004\b\r\u0010\u000eJ\u001b\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0006\u001a\u00028\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0010\u0010\u0011J\u001d\u0010\u0012\u001a\u0004\u0018\u00010\u000f2\u0006\u0010\u0006\u001a\u00028\u0000ø\u0001\u0000ø\u0001\u0001¢\u0006\u0004\b\u0012\u0010\u0011RD\u0010\n\u001a2\u0012\u0013\u0012\u00118\u0000¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\u0006\u0012\u0013\u0012\u00110\u0007¢\u0006\f\b\u0004\u0012\b\b\u0005\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013R\u0018\u0010\u0015\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u0014R\u0018\u0010\u0016\u001a\u0004\u0018\u00010\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u0014R\u001e\u0010\u0019\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000eø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u001e\u0010\u001b\u001a\u0004\u0018\u00010\u000f8\u0002@\u0002X\u0082\u000eø\u0001\u0001ø\u0001\u0000¢\u0006\u0006\n\u0004\b\u001a\u0010\u0018R\u0016\u0010\u001f\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\u0016\u0010!\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u0010\u001eR\u0016\u0010#\u001a\u00020\u001c8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u0010\u001e\u0082\u0002\u000b\n\u0002\b!\n\u0005\b¡\u001e0\u0001¨\u0006$"}, m122960d2 = {"Landroidx/compose/ui/platform/v1;", "T", "", "Lkotlin/Function2;", "Lkotlin/ParameterName;", "name", "target", "Landroid/graphics/Matrix;", "matrix", "", "getMatrix", "<init>", "(Lkotlin/jvm/functions/Function2;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()V", "Landroidx/compose/ui/graphics/f1;", "b", "(Ljava/lang/Object;)[F", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/jvm/functions/Function2;", "Landroid/graphics/Matrix;", "androidMatrixCache", "previousAndroidMatrix", "d", "[F", "matrixCache", "e", "inverseMatrixCache", "", PhoneLaunchActivity.TAG, "Z", "isDirty", "g", "isInverseDirty", "h", "isInverseValid", "ui_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.platform.v1 */
/* loaded from: classes.dex */
public final class C3539v1<T> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function2<T, Matrix, Unit> getMatrix;

    /* renamed from: b, reason: from kotlin metadata */
    public Matrix androidMatrixCache;

    /* renamed from: c, reason: from kotlin metadata */
    public Matrix previousAndroidMatrix;

    /* renamed from: d, reason: from kotlin metadata */
    public float[] matrixCache;

    /* renamed from: e, reason: from kotlin metadata */
    public float[] inverseMatrixCache;

    /* renamed from: f, reason: from kotlin metadata */
    public boolean isDirty = true;

    /* renamed from: g, reason: from kotlin metadata */
    public boolean isInverseDirty = true;

    /* renamed from: h, reason: from kotlin metadata */
    public boolean isInverseValid = true;

    /* JADX WARN: Multi-variable type inference failed */
    public C3539v1(@NotNull Function2<? super T, ? super Matrix, Unit> function2) {
        this.getMatrix = function2;
    }

    /* renamed from: a */
    public final float[] m15342a(T target) {
        float[] fArrM13282c = this.inverseMatrixCache;
        if (fArrM13282c == null) {
            fArrM13282c = C3171f1.m13282c(null, 1, null);
            this.inverseMatrixCache = fArrM13282c;
        }
        if (this.isInverseDirty) {
            this.isInverseValid = C3531t1.m15221a(m15343b(target), fArrM13282c);
            this.isInverseDirty = false;
        }
        if (this.isInverseValid) {
            return fArrM13282c;
        }
        return null;
    }

    @NotNull
    /* renamed from: b */
    public final float[] m15343b(T target) {
        float[] fArrM13282c = this.matrixCache;
        if (fArrM13282c == null) {
            fArrM13282c = C3171f1.m13282c(null, 1, null);
            this.matrixCache = fArrM13282c;
        }
        if (!this.isDirty) {
            return fArrM13282c;
        }
        Matrix matrix = this.androidMatrixCache;
        if (matrix == null) {
            matrix = new Matrix();
            this.androidMatrixCache = matrix;
        }
        this.getMatrix.invoke(target, matrix);
        Matrix matrix2 = this.previousAndroidMatrix;
        if (matrix2 == null || !Intrinsics.m123810e(matrix, matrix2)) {
            C3181i.m13363b(fArrM13282c, matrix);
            this.androidMatrixCache = matrix2;
            this.previousAndroidMatrix = matrix;
        }
        this.isDirty = false;
        return fArrM13282c;
    }

    /* renamed from: c */
    public final void m15344c() {
        this.isDirty = true;
        this.isInverseDirty = true;
    }
}
