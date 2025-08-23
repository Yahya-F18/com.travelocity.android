package hl3;

import android.graphics.Matrix;
import android.util.Property;
import android.widget.ImageView;
import androidx.annotation.NonNull;

/* compiled from: ImageMatrixProperty.java */
/* renamed from: hl3.f */
/* loaded from: classes10.dex */
public class C32374f extends Property<ImageView, Matrix> {

    /* renamed from: a */
    public final Matrix f121749a;

    public C32374f() {
        super(Matrix.class, "imageMatrixProperty");
        this.f121749a = new Matrix();
    }

    @Override // android.util.Property
    @NonNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public Matrix get(@NonNull ImageView imageView) {
        this.f121749a.set(imageView.getImageMatrix());
        return this.f121749a;
    }

    @Override // android.util.Property
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void set(@NonNull ImageView imageView, @NonNull Matrix matrix) {
        imageView.setImageMatrix(matrix);
    }
}
