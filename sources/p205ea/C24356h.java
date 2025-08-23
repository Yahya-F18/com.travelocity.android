package p205ea;

import android.graphics.Canvas;
import android.graphics.Color;
import android.graphics.ColorFilter;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import com.airbnb.lottie.InterfaceC8626k0;
import com.airbnb.lottie.LottieDrawable;
import p341ja.C36310c;
import p697w9.C79009a;
import p769y9.AbstractC85093a;
import p769y9.C85109q;

/* compiled from: SolidLayer.java */
/* renamed from: ea.h */
/* loaded from: classes12.dex */
public class C24356h extends AbstractC24350b {

    /* renamed from: D */
    public final RectF f86599D;

    /* renamed from: E */
    public final Paint f86600E;

    /* renamed from: F */
    public final float[] f86601F;

    /* renamed from: G */
    public final Path f86602G;

    /* renamed from: H */
    public final C24353e f86603H;

    /* renamed from: I */
    public AbstractC85093a<ColorFilter, ColorFilter> f86604I;

    public C24356h(LottieDrawable lottieDrawable, C24353e c24353e) {
        super(lottieDrawable, c24353e);
        this.f86599D = new RectF();
        C79009a c79009a = new C79009a();
        this.f86600E = c79009a;
        this.f86601F = new float[8];
        this.f86602G = new Path();
        this.f86603H = c24353e;
        c79009a.setAlpha(0);
        c79009a.setStyle(Paint.Style.FILL);
        c79009a.setColor(c24353e.m72006o());
    }

    @Override // p205ea.AbstractC24350b, ba.InterfaceC6263f
    /* renamed from: a */
    public <T> void mo27534a(T t14, C36310c<T> c36310c) {
        super.mo27534a(t14, c36310c);
        if (t14 == InterfaceC8626k0.f43672K) {
            if (c36310c == null) {
                this.f86604I = null;
            } else {
                this.f86604I = new C85109q(c36310c);
            }
        }
    }

    @Override // p205ea.AbstractC24350b, p732x9.InterfaceC81832e
    /* renamed from: c */
    public void mo71970c(RectF rectF, Matrix matrix, boolean z14) {
        super.mo71970c(rectF, matrix, z14);
        this.f86599D.set(0.0f, 0.0f, this.f86603H.m72008q(), this.f86603H.m72007p());
        this.f86531o.mapRect(this.f86599D);
        rectF.set(this.f86599D);
    }

    @Override // p205ea.AbstractC24350b
    /* renamed from: t */
    public void mo71984t(Canvas canvas, Matrix matrix, int i14) {
        int iAlpha = Color.alpha(this.f86603H.m72006o());
        if (iAlpha == 0) {
            return;
        }
        int iIntValue = (int) ((i14 / 255.0f) * (((iAlpha / 255.0f) * (this.f86540x.m267607h() == null ? 100 : this.f86540x.m267607h().mo267552h().intValue())) / 100.0f) * 255.0f);
        this.f86600E.setAlpha(iIntValue);
        AbstractC85093a<ColorFilter, ColorFilter> abstractC85093a = this.f86604I;
        if (abstractC85093a != null) {
            this.f86600E.setColorFilter(abstractC85093a.mo267552h());
        }
        if (iIntValue > 0) {
            float[] fArr = this.f86601F;
            fArr[0] = 0.0f;
            fArr[1] = 0.0f;
            fArr[2] = this.f86603H.m72008q();
            float[] fArr2 = this.f86601F;
            fArr2[3] = 0.0f;
            fArr2[4] = this.f86603H.m72008q();
            this.f86601F[5] = this.f86603H.m72007p();
            float[] fArr3 = this.f86601F;
            fArr3[6] = 0.0f;
            fArr3[7] = this.f86603H.m72007p();
            matrix.mapPoints(this.f86601F);
            this.f86602G.reset();
            Path path = this.f86602G;
            float[] fArr4 = this.f86601F;
            path.moveTo(fArr4[0], fArr4[1]);
            Path path2 = this.f86602G;
            float[] fArr5 = this.f86601F;
            path2.lineTo(fArr5[2], fArr5[3]);
            Path path3 = this.f86602G;
            float[] fArr6 = this.f86601F;
            path3.lineTo(fArr6[4], fArr6[5]);
            Path path4 = this.f86602G;
            float[] fArr7 = this.f86601F;
            path4.lineTo(fArr7[6], fArr7[7]);
            Path path5 = this.f86602G;
            float[] fArr8 = this.f86601F;
            path5.lineTo(fArr8[0], fArr8[1]);
            this.f86602G.close();
            canvas.drawPath(this.f86602G, this.f86600E);
        }
    }
}
