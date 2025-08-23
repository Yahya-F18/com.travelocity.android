package androidx.compose.p019ui.graphics;

import android.graphics.Paint;
import android.graphics.Shader;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: Paint.kt */
@Metadata(m122959d1 = {"\u0000h\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0013\u0010\u0004\u001a\u00060\u0002j\u0002`\u0003H&¢\u0006\u0004\b\u0004\u0010\u0005R\u001c\u0010\u000b\u001a\u00020\u00068&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u0007\u0010\b\"\u0004\b\t\u0010\nR\"\u0010\u0011\u001a\u00020\f8&@&X¦\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0017\u001a\u00020\u00128&@&X¦\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b\u0013\u0010\u0014\"\u0004\b\u0015\u0010\u0016R\"\u0010\u001b\u001a\u00020\u00188&@&X¦\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b\u0019\u0010\u0014\"\u0004\b\u001a\u0010\u0016R\u001c\u0010\u001e\u001a\u00020\u00068&@&X¦\u000e¢\u0006\f\u001a\u0004\b\u001c\u0010\b\"\u0004\b\u001d\u0010\nR\"\u0010\"\u001a\u00020\u001f8&@&X¦\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b \u0010\u0014\"\u0004\b!\u0010\u0016R\"\u0010&\u001a\u00020#8&@&X¦\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b$\u0010\u0014\"\u0004\b%\u0010\u0016R\u001c\u0010)\u001a\u00020\u00068&@&X¦\u000e¢\u0006\f\u001a\u0004\b'\u0010\b\"\u0004\b(\u0010\nR\"\u0010-\u001a\u00020*8&@&X¦\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\f\u001a\u0004\b+\u0010\u0014\"\u0004\b,\u0010\u0016R$\u00104\u001a\n\u0018\u00010.j\u0004\u0018\u0001`/8&@&X¦\u000e¢\u0006\f\u001a\u0004\b0\u00101\"\u0004\b2\u00103R\u001e\u0010:\u001a\u0004\u0018\u0001058&@&X¦\u000e¢\u0006\f\u001a\u0004\b6\u00107\"\u0004\b8\u00109R\u001e\u0010@\u001a\u0004\u0018\u00010;8&@&X¦\u000e¢\u0006\f\u001a\u0004\b<\u0010=\"\u0004\b>\u0010?ø\u0001\u0002\u0082\u0002\u0011\n\u0005\b¡\u001e0\u0001\n\u0002\b!\n\u0004\b!0\u0001¨\u0006AÀ\u0006\u0001"}, m122960d2 = {"Landroidx/compose/ui/graphics/j1;", "", "Landroid/graphics/Paint;", "Landroidx/compose/ui/graphics/NativePaint;", Defaults.ABLY_VERSION_PARAM, "()Landroid/graphics/Paint;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()F", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(F)V", "alpha", "Landroidx/compose/ui/graphics/Color;", "d", "()J", "s", "(J)V", "color", "Landroidx/compose/ui/graphics/w;", "n", "()I", "B", "(I)V", "blendMode", "Landroidx/compose/ui/graphics/k1;", "getStyle-TiuSbCo", "y", "style", "A", "z", "strokeWidth", "Landroidx/compose/ui/graphics/h2;", "q", "o", "strokeCap", "Landroidx/compose/ui/graphics/i2;", "t", "r", "strokeJoin", "u", "x", "strokeMiterLimit", "Landroidx/compose/ui/graphics/u0;", "G", "p", "filterQuality", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "w", "()Landroid/graphics/Shader;", "E", "(Landroid/graphics/Shader;)V", "shader", "Landroidx/compose/ui/graphics/j0;", "b", "()Landroidx/compose/ui/graphics/j0;", "F", "(Landroidx/compose/ui/graphics/j0;)V", "colorFilter", "Landroidx/compose/ui/graphics/m1;", "D", "()Landroidx/compose/ui/graphics/m1;", "C", "(Landroidx/compose/ui/graphics/m1;)V", "pathEffect", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.graphics.j1 */
/* loaded from: classes.dex */
public interface InterfaceC3187j1 {
    /* renamed from: A */
    float mo13390A();

    /* renamed from: B */
    void mo13391B(int i14);

    /* renamed from: C */
    void mo13392C(InterfaceC3199m1 interfaceC3199m1);

    /* renamed from: D */
    InterfaceC3199m1 mo13393D();

    /* renamed from: E */
    void mo13394E(Shader shader);

    /* renamed from: F */
    void mo13395F(C3186j0 c3186j0);

    /* renamed from: G */
    int mo13396G();

    /* renamed from: a */
    float mo13397a();

    /* renamed from: b */
    C3186j0 mo13398b();

    /* renamed from: c */
    void mo13399c(float f14);

    /* renamed from: d */
    long mo13400d();

    /* renamed from: n */
    int mo13401n();

    /* renamed from: o */
    void mo13402o(int i14);

    /* renamed from: p */
    void mo13403p(int i14);

    /* renamed from: q */
    int mo13404q();

    /* renamed from: r */
    void mo13405r(int i14);

    /* renamed from: s */
    void mo13406s(long j14);

    /* renamed from: t */
    int mo13407t();

    /* renamed from: u */
    float mo13408u();

    @NotNull
    /* renamed from: v */
    Paint mo13409v();

    /* renamed from: w */
    Shader mo13410w();

    /* renamed from: x */
    void mo13411x(float f14);

    /* renamed from: y */
    void mo13412y(int i14);

    /* renamed from: z */
    void mo13413z(float f14);
}
