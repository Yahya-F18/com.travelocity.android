package androidx.compose.p019ui.graphics;

import android.graphics.Paint;
import android.graphics.Shader;
import androidx.compose.p019ui.graphics.C3180h2;
import androidx.compose.p019ui.graphics.C3184i2;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: AndroidPaint.android.kt */
@Metadata(m122959d1 = {"\u0000n\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a\r\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0011\u0010\u0004\u001a\u00020\u0000*\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005\u001a\u000f\u0010\u0006\u001a\u00020\u0003H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001a\"\u0010\f\u001a\u00020\u000b*\u00060\u0003j\u0002`\b2\u0006\u0010\n\u001a\u00020\tH\u0000ø\u0001\u0000¢\u0006\u0004\b\f\u0010\r\u001a!\u0010\u0010\u001a\u00020\u000b*\u00060\u0003j\u0002`\b2\b\u0010\u000f\u001a\u0004\u0018\u00010\u000eH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a\u0017\u0010\u0013\u001a\u00020\u0012*\u00060\u0003j\u0002`\bH\u0000¢\u0006\u0004\b\u0013\u0010\u0014\u001a\u001f\u0010\u0015\u001a\u00020\u000b*\u00060\u0003j\u0002`\b2\u0006\u0010\u000f\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u0015\u0010\u0016\u001a\u0017\u0010\u0018\u001a\u00020\u0017*\u00060\u0003j\u0002`\bH\u0000¢\u0006\u0004\b\u0018\u0010\u0019\u001a\"\u0010\u001a\u001a\u00020\u000b*\u00060\u0003j\u0002`\b2\u0006\u0010\u000f\u001a\u00020\u0017H\u0000ø\u0001\u0000¢\u0006\u0004\b\u001a\u0010\u001b\u001a\"\u0010\u001d\u001a\u00020\u000b*\u00060\u0003j\u0002`\b2\u0006\u0010\u000f\u001a\u00020\u001cH\u0000ø\u0001\u0000¢\u0006\u0004\b\u001d\u0010\r\u001a\u0017\u0010\u001e\u001a\u00020\u0012*\u00060\u0003j\u0002`\bH\u0000¢\u0006\u0004\b\u001e\u0010\u0014\u001a\u001f\u0010\u001f\u001a\u00020\u000b*\u00060\u0003j\u0002`\b2\u0006\u0010\u000f\u001a\u00020\u0012H\u0000¢\u0006\u0004\b\u001f\u0010\u0016\u001a\u0017\u0010!\u001a\u00020 *\u00060\u0003j\u0002`\bH\u0000¢\u0006\u0004\b!\u0010\"\u001a\"\u0010#\u001a\u00020\u000b*\u00060\u0003j\u0002`\b2\u0006\u0010\u000f\u001a\u00020 H\u0000ø\u0001\u0000¢\u0006\u0004\b#\u0010\r\u001a\u0017\u0010%\u001a\u00020$*\u00060\u0003j\u0002`\bH\u0000¢\u0006\u0004\b%\u0010\"\u001a\"\u0010&\u001a\u00020\u000b*\u00060\u0003j\u0002`\b2\u0006\u0010\u000f\u001a\u00020$H\u0000ø\u0001\u0000¢\u0006\u0004\b&\u0010\r\u001a\u0017\u0010'\u001a\u00020\u0012*\u00060\u0003j\u0002`\bH\u0000¢\u0006\u0004\b'\u0010\u0014\u001a\u001f\u0010(\u001a\u00020\u000b*\u00060\u0003j\u0002`\b2\u0006\u0010\u000f\u001a\u00020\u0012H\u0000¢\u0006\u0004\b(\u0010\u0016\u001a\u0017\u0010*\u001a\u00020)*\u00060\u0003j\u0002`\bH\u0000¢\u0006\u0004\b*\u0010\"\u001a\"\u0010+\u001a\u00020\u000b*\u00060\u0003j\u0002`\b2\u0006\u0010\u000f\u001a\u00020)H\u0000ø\u0001\u0000¢\u0006\u0004\b+\u0010\r\u001a'\u0010.\u001a\u00020\u000b*\u00060\u0003j\u0002`\b2\u000e\u0010\u000f\u001a\n\u0018\u00010,j\u0004\u0018\u0001`-H\u0000¢\u0006\u0004\b.\u0010/\u001a!\u00101\u001a\u00020\u000b*\u00060\u0003j\u0002`\b2\b\u0010\u000f\u001a\u0004\u0018\u000100H\u0000¢\u0006\u0004\b1\u00102*\n\u00103\"\u00020\u00032\u00020\u0003\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u00064"}, m122960d2 = {"Landroidx/compose/ui/graphics/j1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Landroidx/compose/ui/graphics/j1;", "Landroid/graphics/Paint;", "b", "(Landroid/graphics/Paint;)Landroidx/compose/ui/graphics/j1;", "j", "()Landroid/graphics/Paint;", "Landroidx/compose/ui/graphics/NativePaint;", "Landroidx/compose/ui/graphics/w;", "mode", "", "l", "(Landroid/graphics/Paint;I)V", "Landroidx/compose/ui/graphics/j0;", "value", "n", "(Landroid/graphics/Paint;Landroidx/compose/ui/graphics/j0;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Landroid/graphics/Paint;)F", "k", "(Landroid/graphics/Paint;F)V", "Landroidx/compose/ui/graphics/Color;", "d", "(Landroid/graphics/Paint;)J", "m", "(Landroid/graphics/Paint;J)V", "Landroidx/compose/ui/graphics/k1;", Defaults.ABLY_VERSION_PARAM, "i", "u", "Landroidx/compose/ui/graphics/h2;", PhoneLaunchActivity.TAG, "(Landroid/graphics/Paint;)I", "r", "Landroidx/compose/ui/graphics/i2;", "g", "s", "h", "t", "Landroidx/compose/ui/graphics/u0;", "e", "o", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "q", "(Landroid/graphics/Paint;Landroid/graphics/Shader;)V", "Landroidx/compose/ui/graphics/m1;", "p", "(Landroid/graphics/Paint;Landroidx/compose/ui/graphics/m1;)V", "NativePaint", "ui-graphics_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.graphics.k */
/* loaded from: classes.dex */
public final class C3189k {

    /* compiled from: AndroidPaint.android.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.graphics.k$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f18166a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f18167b;

        /* renamed from: c */
        public static final /* synthetic */ int[] f18168c;

        static {
            int[] iArr = new int[Paint.Style.values().length];
            try {
                iArr[Paint.Style.STROKE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            f18166a = iArr;
            int[] iArr2 = new int[Paint.Cap.values().length];
            try {
                iArr2[Paint.Cap.BUTT.ordinal()] = 1;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr2[Paint.Cap.ROUND.ordinal()] = 2;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[Paint.Cap.SQUARE.ordinal()] = 3;
            } catch (NoSuchFieldError unused4) {
            }
            f18167b = iArr2;
            int[] iArr3 = new int[Paint.Join.values().length];
            try {
                iArr3[Paint.Join.MITER.ordinal()] = 1;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr3[Paint.Join.BEVEL.ordinal()] = 2;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[Paint.Join.ROUND.ordinal()] = 3;
            } catch (NoSuchFieldError unused7) {
            }
            f18168c = iArr3;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final InterfaceC3187j1 m13418a() {
        return new C3185j();
    }

    @NotNull
    /* renamed from: b */
    public static final InterfaceC3187j1 m13419b(@NotNull Paint paint) {
        return new C3185j(paint);
    }

    /* renamed from: c */
    public static final float m13420c(@NotNull Paint paint) {
        return paint.getAlpha() / 255.0f;
    }

    /* renamed from: d */
    public static final long m13421d(@NotNull Paint paint) {
        return ColorKt.Color(paint.getColor());
    }

    /* renamed from: e */
    public static final int m13422e(@NotNull Paint paint) {
        return !paint.isFilterBitmap() ? C3225u0.INSTANCE.m13600b() : C3225u0.INSTANCE.m13599a();
    }

    /* renamed from: f */
    public static final int m13423f(@NotNull Paint paint) {
        Paint.Cap strokeCap = paint.getStrokeCap();
        int i14 = strokeCap == null ? -1 : a.f18167b[strokeCap.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? C3180h2.INSTANCE.m13359a() : C3180h2.INSTANCE.m13361c() : C3180h2.INSTANCE.m13360b() : C3180h2.INSTANCE.m13359a();
    }

    /* renamed from: g */
    public static final int m13424g(@NotNull Paint paint) {
        Paint.Join strokeJoin = paint.getStrokeJoin();
        int i14 = strokeJoin == null ? -1 : a.f18168c[strokeJoin.ordinal()];
        return i14 != 1 ? i14 != 2 ? i14 != 3 ? C3184i2.INSTANCE.m13388b() : C3184i2.INSTANCE.m13389c() : C3184i2.INSTANCE.m13387a() : C3184i2.INSTANCE.m13388b();
    }

    /* renamed from: h */
    public static final float m13425h(@NotNull Paint paint) {
        return paint.getStrokeMiter();
    }

    /* renamed from: i */
    public static final float m13426i(@NotNull Paint paint) {
        return paint.getStrokeWidth();
    }

    @NotNull
    /* renamed from: j */
    public static final Paint m13427j() {
        return new Paint(7);
    }

    /* renamed from: k */
    public static final void m13428k(@NotNull Paint paint, float f14) {
        paint.setAlpha((int) Math.rint(f14 * 255.0f));
    }

    /* renamed from: l */
    public static final void m13429l(@NotNull Paint paint, int i14) {
        C3212p2.f18207a.m13530a(paint, i14);
    }

    /* renamed from: m */
    public static final void m13430m(@NotNull Paint paint, long j14) {
        paint.setColor(ColorKt.m279789toArgb8_81llA(j14));
    }

    /* renamed from: n */
    public static final void m13431n(@NotNull Paint paint, C3186j0 c3186j0) {
        paint.setColorFilter(c3186j0 != null ? C3161d.m13258d(c3186j0) : null);
    }

    /* renamed from: o */
    public static final void m13432o(@NotNull Paint paint, int i14) {
        paint.setFilterBitmap(!C3225u0.m13596d(i14, C3225u0.INSTANCE.m13600b()));
    }

    /* renamed from: p */
    public static final void m13433p(@NotNull Paint paint, InterfaceC3199m1 interfaceC3199m1) {
        C3197m c3197m = (C3197m) interfaceC3199m1;
        paint.setPathEffect(c3197m != null ? c3197m.getNativePathEffect() : null);
    }

    /* renamed from: q */
    public static final void m13434q(@NotNull Paint paint, Shader shader) {
        paint.setShader(shader);
    }

    /* renamed from: r */
    public static final void m13435r(@NotNull Paint paint, int i14) {
        C3180h2.Companion companion = C3180h2.INSTANCE;
        paint.setStrokeCap(C3180h2.m13356e(i14, companion.m13361c()) ? Paint.Cap.SQUARE : C3180h2.m13356e(i14, companion.m13360b()) ? Paint.Cap.ROUND : C3180h2.m13356e(i14, companion.m13359a()) ? Paint.Cap.BUTT : Paint.Cap.BUTT);
    }

    /* renamed from: s */
    public static final void m13436s(@NotNull Paint paint, int i14) {
        C3184i2.Companion companion = C3184i2.INSTANCE;
        paint.setStrokeJoin(C3184i2.m13384e(i14, companion.m13388b()) ? Paint.Join.MITER : C3184i2.m13384e(i14, companion.m13387a()) ? Paint.Join.BEVEL : C3184i2.m13384e(i14, companion.m13389c()) ? Paint.Join.ROUND : Paint.Join.MITER);
    }

    /* renamed from: t */
    public static final void m13437t(@NotNull Paint paint, float f14) {
        paint.setStrokeMiter(f14);
    }

    /* renamed from: u */
    public static final void m13438u(@NotNull Paint paint, float f14) {
        paint.setStrokeWidth(f14);
    }

    /* renamed from: v */
    public static final void m13439v(@NotNull Paint paint, int i14) {
        paint.setStyle(C3191k1.m13449d(i14, C3191k1.INSTANCE.m13451b()) ? Paint.Style.STROKE : Paint.Style.FILL);
    }
}
