package androidx.compose.p019ui.graphics;

import android.graphics.Bitmap;
import android.graphics.ColorSpace;
import android.util.DisplayMetrics;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import org.jetbrains.annotations.NotNull;
import p196e1.AbstractC23811c;
import p196e1.C23815g;

/* compiled from: AndroidImageBitmap.android.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\bÁ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J:\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000bH\u0001ø\u0001\u0000¢\u0006\u0004\b\u000e\u0010\u000fJ\u0013\u0010\u0010\u001a\u00020\u000b*\u00020\rH\u0001¢\u0006\u0004\b\u0010\u0010\u0011\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0012"}, m122960d2 = {"Landroidx/compose/ui/graphics/u;", "", "<init>", "()V", "", OTUXParamsKeys.OT_UX_WIDTH, OTUXParamsKeys.OT_UX_HEIGHT, "Landroidx/compose/ui/graphics/c1;", "bitmapConfig", "", "hasAlpha", "Le1/c;", "colorSpace", "Landroid/graphics/Bitmap;", "b", "(IIIZLe1/c;)Landroid/graphics/Bitmap;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/graphics/Bitmap;)Le1/c;", "ui-graphics_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.ui.graphics.u */
/* loaded from: classes.dex */
public final class C3224u {

    /* renamed from: a */
    @NotNull
    public static final C3224u f18229a = new C3224u();

    @JvmStatic
    @NotNull
    /* renamed from: a */
    public static final AbstractC23811c m13591a(@NotNull Bitmap bitmap) {
        AbstractC23811c abstractC23811cM13273b;
        ColorSpace colorSpace = bitmap.getColorSpace();
        return (colorSpace == null || (abstractC23811cM13273b = C3165e.m13273b(colorSpace)) == null) ? C23815g.f83478a.m70011w() : abstractC23811cM13273b;
    }

    @JvmStatic
    @NotNull
    /* renamed from: b */
    public static final Bitmap m13592b(int width, int height, int bitmapConfig, boolean hasAlpha, @NotNull AbstractC23811c colorSpace) {
        return Bitmap.createBitmap((DisplayMetrics) null, width, height, C3177h.m13344d(bitmapConfig), hasAlpha, C3165e.m13272a(colorSpace));
    }
}
