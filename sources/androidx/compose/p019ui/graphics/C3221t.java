package androidx.compose.p019ui.graphics;

import android.graphics.Shader;
import android.os.Build;
import androidx.compose.p019ui.graphics.C3192k2;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: AndroidTileMode.android.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0014\u0010\u0002\u001a\u00020\u0001*\u00020\u0000ø\u0001\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0004"}, m122960d2 = {"Landroidx/compose/ui/graphics/k2;", "Landroid/graphics/Shader$TileMode;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(I)Landroid/graphics/Shader$TileMode;", "ui-graphics_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.graphics.t */
/* loaded from: classes.dex */
public final class C3221t {
    @NotNull
    /* renamed from: a */
    public static final Shader.TileMode m13576a(int i14) {
        C3192k2.Companion companion = C3192k2.INSTANCE;
        return C3192k2.m13457f(i14, companion.m13460a()) ? Shader.TileMode.CLAMP : C3192k2.m13457f(i14, companion.m13463d()) ? Shader.TileMode.REPEAT : C3192k2.m13457f(i14, companion.m13462c()) ? Shader.TileMode.MIRROR : C3192k2.m13457f(i14, companion.m13461b()) ? Build.VERSION.SDK_INT >= 31 ? C3200m2.f18191a.m13495b() : Shader.TileMode.CLAMP : Shader.TileMode.CLAMP;
    }
}
