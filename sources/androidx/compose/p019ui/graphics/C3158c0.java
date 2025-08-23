package androidx.compose.p019ui.graphics;

import android.graphics.Shader;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: Brush.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u00032\n\u0010\u0002\u001a\u00060\u0000j\u0002`\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "shader", "Landroidx/compose/ui/graphics/b2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/graphics/Shader;)Landroidx/compose/ui/graphics/b2;", "ui-graphics_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.graphics.c0 */
/* loaded from: classes.dex */
public final class C3158c0 {

    /* compiled from: Brush.kt */
    @Metadata(m122959d1 = {"\u0000\u001b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J\u001e\u0010\u0006\u001a\u00060\u0004j\u0002`\u00052\u0006\u0010\u0003\u001a\u00020\u0002H\u0016ø\u0001\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\b"}, m122960d2 = {"androidx/compose/ui/graphics/c0$a", "Landroidx/compose/ui/graphics/b2;", "Ld1/m;", "size", "Landroid/graphics/Shader;", "Landroidx/compose/ui/graphics/Shader;", "b", "(J)Landroid/graphics/Shader;", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: androidx.compose.ui.graphics.c0$a */
    public static final class a extends AbstractC3156b2 {

        /* renamed from: e */
        public final /* synthetic */ Shader f18096e;

        public a(Shader shader) {
            this.f18096e = shader;
        }

        @Override // androidx.compose.p019ui.graphics.AbstractC3156b2
        @NotNull
        /* renamed from: b */
        public Shader mo13140b(long size) {
            return this.f18096e;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final AbstractC3156b2 m13234a(@NotNull Shader shader) {
        return new a(shader);
    }
}
