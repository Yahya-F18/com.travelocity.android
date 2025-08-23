package androidx.compose.p019ui.graphics;

import android.graphics.Shader;
import androidx.compose.p019ui.graphics.Color;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21067m;

/* compiled from: Brush.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b'\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001e\u0010\b\u001a\u00060\u0006j\u0002`\u00072\u0006\u0010\u0005\u001a\u00020\u0004H&ø\u0001\u0000¢\u0006\u0004\b\b\u0010\tJ(\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fø\u0001\u0000¢\u0006\u0004\b\u000f\u0010\u0010R\u001e\u0010\u0013\u001a\n\u0018\u00010\u0006j\u0004\u0018\u0001`\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u001c\u0010\u0016\u001a\u00020\u00048\u0002@\u0002X\u0082\u000eø\u0001\u0000ø\u0001\u0001¢\u0006\u0006\n\u0004\b\u0014\u0010\u0015\u0082\u0002\u000b\n\u0005\b¡\u001e0\u0001\n\u0002\b!¨\u0006\u0017"}, m122960d2 = {"Landroidx/compose/ui/graphics/b2;", "Landroidx/compose/ui/graphics/b0;", "<init>", "()V", "Ld1/m;", "size", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "b", "(J)Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/j1;", "p", "", "alpha", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(JLandroidx/compose/ui/graphics/j1;F)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroid/graphics/Shader;", "internalShader", "d", "J", "createdSize", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: androidx.compose.ui.graphics.b2 */
/* loaded from: classes.dex */
public abstract class AbstractC3156b2 extends AbstractC3154b0 {

    /* renamed from: c, reason: from kotlin metadata */
    public Shader internalShader;

    /* renamed from: d, reason: from kotlin metadata */
    public long createdSize;

    public AbstractC3156b2() {
        super(null);
        this.createdSize = C21067m.INSTANCE.m61974a();
    }

    @Override // androidx.compose.p019ui.graphics.AbstractC3154b0
    /* renamed from: a */
    public final void mo13141a(long size, @NotNull InterfaceC3187j1 p14, float alpha) {
        Shader shaderMo13140b = this.internalShader;
        if (shaderMo13140b == null || !C21067m.m61965f(this.createdSize, size)) {
            if (C21067m.m61970k(size)) {
                shaderMo13140b = null;
                this.internalShader = null;
                this.createdSize = C21067m.INSTANCE.m61974a();
            } else {
                shaderMo13140b = mo13140b(size);
                this.internalShader = shaderMo13140b;
                this.createdSize = size;
            }
        }
        long jMo13400d = p14.mo13400d();
        Color.Companion companion = Color.INSTANCE;
        if (!Color.m13122p(jMo13400d, companion.m13131a())) {
            p14.mo13406s(companion.m13131a());
        }
        if (!Intrinsics.m123810e(p14.mo13410w(), shaderMo13140b)) {
            p14.mo13394E(shaderMo13140b);
        }
        if (p14.mo13397a() == alpha) {
            return;
        }
        p14.mo13399c(alpha);
    }

    @NotNull
    /* renamed from: b */
    public abstract Shader mo13140b(long size);
}
