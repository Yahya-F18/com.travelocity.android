package ul3;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import com.google.android.material.C18818R;
import com.google.android.material.internal.C18975m;
import nl3.C55414a;
import vl3.C78028c;

/* compiled from: BaseProgressIndicatorSpec.java */
/* renamed from: ul3.b */
/* loaded from: classes10.dex */
public abstract class AbstractC75962b {

    /* renamed from: a */
    public int f307824a;

    /* renamed from: b */
    public int f307825b;

    /* renamed from: c */
    @NonNull
    public int[] f307826c = new int[0];

    /* renamed from: d */
    public int f307827d;

    /* renamed from: e */
    public int f307828e;

    /* renamed from: f */
    public int f307829f;

    public AbstractC75962b(@NonNull Context context, AttributeSet attributeSet, int i14, int i15) throws Resources.NotFoundException {
        int dimensionPixelSize = context.getResources().getDimensionPixelSize(C18818R.dimen.mtrl_progress_track_thickness);
        TypedArray typedArrayM51108i = C18975m.m51108i(context, attributeSet, C18818R.styleable.BaseProgressIndicator, i14, i15, new int[0]);
        this.f307824a = C78028c.m245193d(context, typedArrayM51108i, C18818R.styleable.BaseProgressIndicator_trackThickness, dimensionPixelSize);
        this.f307825b = Math.min(C78028c.m245193d(context, typedArrayM51108i, C18818R.styleable.BaseProgressIndicator_trackCornerRadius, 0), this.f307824a / 2);
        this.f307828e = typedArrayM51108i.getInt(C18818R.styleable.BaseProgressIndicator_showAnimationBehavior, 0);
        this.f307829f = typedArrayM51108i.getInt(C18818R.styleable.BaseProgressIndicator_hideAnimationBehavior, 0);
        m238003c(context, typedArrayM51108i);
        m238004d(context, typedArrayM51108i);
        typedArrayM51108i.recycle();
    }

    /* renamed from: a */
    public boolean m238001a() {
        return this.f307829f != 0;
    }

    /* renamed from: b */
    public boolean m238002b() {
        return this.f307828e != 0;
    }

    /* renamed from: c */
    public final void m238003c(@NonNull Context context, @NonNull TypedArray typedArray) throws Resources.NotFoundException {
        if (!typedArray.hasValue(C18818R.styleable.BaseProgressIndicator_indicatorColor)) {
            this.f307826c = new int[]{C55414a.m172599b(context, C18818R.attr.colorPrimary, -1)};
            return;
        }
        if (typedArray.peekValue(C18818R.styleable.BaseProgressIndicator_indicatorColor).type != 1) {
            this.f307826c = new int[]{typedArray.getColor(C18818R.styleable.BaseProgressIndicator_indicatorColor, -1)};
            return;
        }
        int[] intArray = context.getResources().getIntArray(typedArray.getResourceId(C18818R.styleable.BaseProgressIndicator_indicatorColor, -1));
        this.f307826c = intArray;
        if (intArray.length == 0) {
            throw new IllegalArgumentException("indicatorColors cannot be empty when indicatorColor is not used.");
        }
    }

    /* renamed from: d */
    public final void m238004d(@NonNull Context context, @NonNull TypedArray typedArray) {
        if (typedArray.hasValue(C18818R.styleable.BaseProgressIndicator_trackColor)) {
            this.f307827d = typedArray.getColor(C18818R.styleable.BaseProgressIndicator_trackColor, -1);
            return;
        }
        this.f307827d = this.f307826c[0];
        TypedArray typedArrayObtainStyledAttributes = context.getTheme().obtainStyledAttributes(new int[]{R.attr.disabledAlpha});
        float f14 = typedArrayObtainStyledAttributes.getFloat(0, 0.2f);
        typedArrayObtainStyledAttributes.recycle();
        this.f307827d = C55414a.m172598a(this.f307827d, (int) (f14 * 255.0f));
    }

    /* renamed from: e */
    public abstract void mo238005e();
}
