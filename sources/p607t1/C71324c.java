package p607t1;

import android.content.res.Resources;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import androidx.compose.p019ui.graphics.C3177h;
import androidx.compose.p019ui.graphics.InterfaceC3155b1;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: ImageResources.android.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a#\u0010\u0006\u001a\u00020\u0005*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\b\b\u0001\u0010\u0004\u001a\u00020\u0003¢\u0006\u0004\b\u0006\u0010\u0007¨\u0006\b"}, m122960d2 = {"Landroidx/compose/ui/graphics/b1$a;", "Landroid/content/res/Resources;", "res", "", "id", "Landroidx/compose/ui/graphics/b1;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/graphics/b1$a;Landroid/content/res/Resources;I)Landroidx/compose/ui/graphics/b1;", "ui_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: t1.c */
/* loaded from: classes.dex */
public final class C71324c {
    @NotNull
    /* renamed from: a */
    public static final InterfaceC3155b1 m223040a(@NotNull InterfaceC3155b1.Companion companion, @NotNull Resources resources, int i14) throws Resources.NotFoundException {
        Drawable drawable = resources.getDrawable(i14, null);
        Intrinsics.m123813h(drawable, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
        return C3177h.m13343c(((BitmapDrawable) drawable).getBitmap());
    }
}
