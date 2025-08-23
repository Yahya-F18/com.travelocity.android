package xl3;

import android.graphics.Canvas;
import android.graphics.LinearGradient;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RadialGradient;
import android.graphics.RectF;
import android.graphics.Region;
import android.graphics.Shader;
import androidx.annotation.NonNull;
import com.expedia.android.maps.api.DefaultPolylineConfiguration;
import p052c3.C7441b;

/* compiled from: ShadowRenderer.java */
/* renamed from: xl3.a */
/* loaded from: classes10.dex */
public class C83222a {

    /* renamed from: i */
    public static final int[] f343437i = new int[3];

    /* renamed from: j */
    public static final float[] f343438j = {0.0f, 0.5f, 1.0f};

    /* renamed from: k */
    public static final int[] f343439k = new int[4];

    /* renamed from: l */
    public static final float[] f343440l = {0.0f, 0.0f, 0.5f, 1.0f};

    /* renamed from: a */
    @NonNull
    public final Paint f343441a;

    /* renamed from: b */
    @NonNull
    public final Paint f343442b;

    /* renamed from: c */
    @NonNull
    public final Paint f343443c;

    /* renamed from: d */
    public int f343444d;

    /* renamed from: e */
    public int f343445e;

    /* renamed from: f */
    public int f343446f;

    /* renamed from: g */
    public final Path f343447g;

    /* renamed from: h */
    public final Paint f343448h;

    public C83222a() {
        this(DefaultPolylineConfiguration.color);
    }

    /* renamed from: a */
    public void m262575a(@NonNull Canvas canvas, Matrix matrix, @NonNull RectF rectF, int i14, float f14, float f15) {
        float f16;
        boolean z14 = f15 < 0.0f;
        Path path = this.f343447g;
        if (z14) {
            int[] iArr = f343439k;
            iArr[0] = 0;
            iArr[1] = this.f343446f;
            iArr[2] = this.f343445e;
            iArr[3] = this.f343444d;
            f16 = f14;
        } else {
            path.rewind();
            path.moveTo(rectF.centerX(), rectF.centerY());
            f16 = f14;
            path.arcTo(rectF, f16, f15);
            path.close();
            float f17 = -i14;
            rectF.inset(f17, f17);
            int[] iArr2 = f343439k;
            iArr2[0] = 0;
            iArr2[1] = this.f343444d;
            iArr2[2] = this.f343445e;
            iArr2[3] = this.f343446f;
        }
        float fWidth = rectF.width() / 2.0f;
        if (fWidth <= 0.0f) {
            return;
        }
        float f18 = 1.0f - (i14 / fWidth);
        float[] fArr = f343440l;
        fArr[1] = f18;
        fArr[2] = ((1.0f - f18) / 2.0f) + f18;
        this.f343442b.setShader(new RadialGradient(rectF.centerX(), rectF.centerY(), fWidth, f343439k, fArr, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.scale(1.0f, rectF.height() / rectF.width());
        if (!z14) {
            canvas.clipPath(path, Region.Op.DIFFERENCE);
            canvas.drawPath(path, this.f343448h);
        }
        canvas.drawArc(rectF, f16, f15, true, this.f343442b);
        canvas.restore();
    }

    /* renamed from: b */
    public void m262576b(@NonNull Canvas canvas, Matrix matrix, @NonNull RectF rectF, int i14) {
        rectF.bottom += i14;
        rectF.offset(0.0f, -i14);
        int[] iArr = f343437i;
        iArr[0] = this.f343446f;
        iArr[1] = this.f343445e;
        iArr[2] = this.f343444d;
        Paint paint = this.f343443c;
        float f14 = rectF.left;
        paint.setShader(new LinearGradient(f14, rectF.top, f14, rectF.bottom, iArr, f343438j, Shader.TileMode.CLAMP));
        canvas.save();
        canvas.concat(matrix);
        canvas.drawRect(rectF, this.f343443c);
        canvas.restore();
    }

    @NonNull
    /* renamed from: c */
    public Paint m262577c() {
        return this.f343441a;
    }

    /* renamed from: d */
    public void m262578d(int i14) {
        this.f343444d = C7441b.m31279q(i14, 68);
        this.f343445e = C7441b.m31279q(i14, 20);
        this.f343446f = C7441b.m31279q(i14, 0);
        this.f343441a.setColor(this.f343444d);
    }

    public C83222a(int i14) {
        this.f343447g = new Path();
        Paint paint = new Paint();
        this.f343448h = paint;
        this.f343441a = new Paint();
        m262578d(i14);
        paint.setColor(0);
        Paint paint2 = new Paint(4);
        this.f343442b = paint2;
        paint2.setStyle(Paint.Style.FILL);
        this.f343443c = new Paint(paint2);
    }
}
