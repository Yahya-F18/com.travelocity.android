package p257g1;

import android.graphics.Outline;
import androidx.compose.p019ui.graphics.C3193l;
import androidx.compose.p019ui.graphics.InterfaceC3195l1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: AndroidGraphicsLayer.android.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\t\u001a\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0007¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"Lg1/l;", "", "<init>", "()V", "Landroid/graphics/Outline;", "outline", "Landroidx/compose/ui/graphics/l1;", "path", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/graphics/Outline;Landroidx/compose/ui/graphics/l1;)V", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: g1.l */
/* loaded from: classes.dex */
public final class C28700l {

    /* renamed from: a */
    @NotNull
    public static final C28700l f106527a = new C28700l();

    /* renamed from: a */
    public final void m85573a(@NotNull Outline outline, @NotNull InterfaceC3195l1 path) {
        if (!(path instanceof C3193l)) {
            throw new UnsupportedOperationException("Unable to obtain android.graphics.Path");
        }
        outline.setPath(((C3193l) path).getInternalPath());
    }
}
