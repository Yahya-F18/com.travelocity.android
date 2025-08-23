package ul3;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import androidx.annotation.NonNull;
import com.google.android.material.C18818R;
import com.google.android.material.internal.C18975m;
import com.google.android.material.progressindicator.LinearProgressIndicator;

/* compiled from: LinearProgressIndicatorSpec.java */
/* renamed from: ul3.f */
/* loaded from: classes10.dex */
public final class C75966f extends AbstractC75962b {

    /* renamed from: g */
    public int f307854g;

    /* renamed from: h */
    public int f307855h;

    /* renamed from: i */
    public boolean f307856i;

    public C75966f(@NonNull Context context, AttributeSet attributeSet) {
        this(context, attributeSet, C18818R.attr.linearProgressIndicatorStyle);
    }

    @Override // ul3.AbstractC75962b
    /* renamed from: e */
    public void mo238005e() {
        if (this.f307854g == 0) {
            if (this.f307825b > 0) {
                throw new IllegalArgumentException("Rounded corners are not supported in contiguous indeterminate animation.");
            }
            if (this.f307826c.length < 3) {
                throw new IllegalArgumentException("Contiguous indeterminate animation must be used with 3 or more indicator colors.");
            }
        }
    }

    public C75966f(@NonNull Context context, AttributeSet attributeSet, int i14) {
        this(context, attributeSet, i14, LinearProgressIndicator.f62498s);
    }

    public C75966f(@NonNull Context context, AttributeSet attributeSet, int i14, int i15) {
        super(context, attributeSet, i14, i15);
        TypedArray typedArrayM51108i = C18975m.m51108i(context, attributeSet, C18818R.styleable.LinearProgressIndicator, C18818R.attr.linearProgressIndicatorStyle, LinearProgressIndicator.f62498s, new int[0]);
        this.f307854g = typedArrayM51108i.getInt(C18818R.styleable.LinearProgressIndicator_indeterminateAnimationType, 1);
        this.f307855h = typedArrayM51108i.getInt(C18818R.styleable.LinearProgressIndicator_indicatorDirectionLinear, 0);
        typedArrayM51108i.recycle();
        mo238005e();
        this.f307856i = this.f307855h == 1;
    }
}
