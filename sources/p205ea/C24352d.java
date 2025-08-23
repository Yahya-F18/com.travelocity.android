package p205ea;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Rect;
import android.graphics.RectF;
import androidx.annotation.NonNull;
import com.airbnb.lottie.C8618g0;
import com.airbnb.lottie.InterfaceC8626k0;
import com.airbnb.lottie.LottieDrawable;
import p315ia.C33944h;
import p341ja.C36310c;
import p697w9.C79009a;
import p769y9.AbstractC85093a;
import p769y9.C85109q;

/* compiled from: ImageLayer.java */
/* renamed from: ea.d */
/* loaded from: classes12.dex */
public class C24352d extends AbstractC24350b {

    /* renamed from: D */
    public final Paint f86552D;

    /* renamed from: E */
    public final Rect f86553E;

    /* renamed from: F */
    public final Rect f86554F;

    /* renamed from: G */
    public final C8618g0 f86555G;

    /* renamed from: H */
    public AbstractC85093a<ColorFilter, ColorFilter> f86556H;

    /* renamed from: I */
    public AbstractC85093a<Bitmap, Bitmap> f86557I;

    public C24352d(LottieDrawable lottieDrawable, C24353e c24353e) {
        super(lottieDrawable, c24353e);
        this.f86552D = new C79009a(3);
        this.f86553E = new Rect();
        this.f86554F = new Rect();
        this.f86555G = lottieDrawable.m34781M(c24353e.m72004m());
    }

    /* renamed from: N */
    public final Bitmap m71991N() {
        Bitmap bitmapMo267552h;
        AbstractC85093a<Bitmap, Bitmap> abstractC85093a = this.f86557I;
        if (abstractC85093a != null && (bitmapMo267552h = abstractC85093a.mo267552h()) != null) {
            return bitmapMo267552h;
        }
        Bitmap bitmapM34765E = this.f86532p.m34765E(this.f86533q.m72004m());
        if (bitmapM34765E != null) {
            return bitmapM34765E;
        }
        C8618g0 c8618g0 = this.f86555G;
        if (c8618g0 != null) {
            return c8618g0.m34841a();
        }
        return null;
    }

    @Override // p205ea.AbstractC24350b, ba.InterfaceC6263f
    /* renamed from: a */
    public <T> void mo27534a(T t14, C36310c<T> c36310c) {
        super.mo27534a(t14, c36310c);
        if (t14 == InterfaceC8626k0.f43672K) {
            if (c36310c == null) {
                this.f86556H = null;
                return;
            } else {
                this.f86556H = new C85109q(c36310c);
                return;
            }
        }
        if (t14 == InterfaceC8626k0.f43675N) {
            if (c36310c == null) {
                this.f86557I = null;
            } else {
                this.f86557I = new C85109q(c36310c);
            }
        }
    }

    @Override // p205ea.AbstractC24350b, p732x9.InterfaceC81832e
    /* renamed from: c */
    public void mo71970c(RectF rectF, Matrix matrix, boolean z14) {
        super.mo71970c(rectF, matrix, z14);
        if (this.f86555G != null) {
            float fM101008e = C33944h.m101008e();
            rectF.set(0.0f, 0.0f, this.f86555G.m34845e() * fM101008e, this.f86555G.m34843c() * fM101008e);
            this.f86531o.mapRect(rectF);
        }
    }

    @Override // p205ea.AbstractC24350b
    /* renamed from: t */
    public void mo71984t(@NonNull Canvas canvas, Matrix matrix, int i14) {
        Bitmap bitmapM71991N = m71991N();
        if (bitmapM71991N == null || bitmapM71991N.isRecycled() || this.f86555G == null) {
            return;
        }
        float fM101008e = C33944h.m101008e();
        this.f86552D.setAlpha(i14);
        AbstractC85093a<ColorFilter, ColorFilter> abstractC85093a = this.f86556H;
        if (abstractC85093a != null) {
            this.f86552D.setColorFilter(abstractC85093a.mo267552h());
        }
        canvas.save();
        canvas.concat(matrix);
        this.f86553E.set(0, 0, bitmapM71991N.getWidth(), bitmapM71991N.getHeight());
        if (this.f86532p.m34783N()) {
            this.f86554F.set(0, 0, (int) (this.f86555G.m34845e() * fM101008e), (int) (this.f86555G.m34843c() * fM101008e));
        } else {
            this.f86554F.set(0, 0, (int) (bitmapM71991N.getWidth() * fM101008e), (int) (bitmapM71991N.getHeight() * fM101008e));
        }
        canvas.drawBitmap(bitmapM71991N, this.f86553E, this.f86554F, this.f86552D);
        canvas.restore();
    }
}
