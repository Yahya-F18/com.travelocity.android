package p615t9;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import ju3.C38171b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p283h9.C31555f;
import p509p9.C59709b;
import p509p9.EnumC59715h;
import p509p9.Size;

/* compiled from: DrawableUtils.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\b\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J7\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u001f\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\u0007\u001a\u00020\u0006H\u0002¢\u0006\u0004\b\u0012\u0010\u0013J/\u0010\u0014\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u000e2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\nH\u0002¢\u0006\u0004\b\u0014\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lt9/o;", "", "<init>", "()V", "Landroid/graphics/drawable/Drawable;", CarConstants.KEY_DRAWABLE, "Landroid/graphics/Bitmap$Config;", "config", "Lp9/i;", "size", "Lp9/h;", "scale", "", "allowInexactSize", "Landroid/graphics/Bitmap;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/graphics/drawable/Drawable;Landroid/graphics/Bitmap$Config;Lp9/i;Lp9/h;Z)Landroid/graphics/Bitmap;", "bitmap", "b", "(Landroid/graphics/Bitmap;Landroid/graphics/Bitmap$Config;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(ZLandroid/graphics/Bitmap;Lp9/i;Lp9/h;)Z", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: t9.o */
/* loaded from: classes12.dex */
public final class C71917o {

    /* renamed from: a */
    @NotNull
    public static final C71917o f288327a = new C71917o();

    @NotNull
    /* renamed from: a */
    public final Bitmap m224486a(@NotNull Drawable drawable, @NotNull Bitmap.Config config, @NotNull Size size, @NotNull EnumC59715h scale, boolean allowInexactSize) {
        if (drawable instanceof BitmapDrawable) {
            Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
            if (m224487b(bitmap, config) && m224488c(allowInexactSize, bitmap, size, scale)) {
                return bitmap;
            }
        }
        Drawable drawableMutate = drawable.mutate();
        int iM224474p = C71915m.m224474p(drawableMutate);
        if (iM224474p <= 0) {
            iM224474p = 512;
        }
        int iM224467i = C71915m.m224467i(drawableMutate);
        int i14 = iM224467i > 0 ? iM224467i : 512;
        double dM93750c = C31555f.m93750c(iM224474p, i14, C59709b.m186674b(size) ? iM224474p : C71915m.m224484z(size.m186681d(), scale), C59709b.m186674b(size) ? i14 : C71915m.m224484z(size.m186680c(), scale), scale);
        int iM114354c = C38171b.m114354c(iM224474p * dM93750c);
        int iM114354c2 = C38171b.m114354c(dM93750c * i14);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iM114354c, iM114354c2, C71903a.m224430e(config));
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(width, height, config)");
        Rect bounds = drawableMutate.getBounds();
        int i15 = bounds.left;
        int i16 = bounds.top;
        int i17 = bounds.right;
        int i18 = bounds.bottom;
        drawableMutate.setBounds(0, 0, iM114354c, iM114354c2);
        drawableMutate.draw(new Canvas(bitmapCreateBitmap));
        drawableMutate.setBounds(i15, i16, i17, i18);
        return bitmapCreateBitmap;
    }

    /* renamed from: b */
    public final boolean m224487b(Bitmap bitmap, Bitmap.Config config) {
        return bitmap.getConfig() == C71903a.m224430e(config);
    }

    /* renamed from: c */
    public final boolean m224488c(boolean allowInexactSize, Bitmap bitmap, Size size, EnumC59715h scale) {
        if (allowInexactSize) {
            return true;
        }
        return C31555f.m93750c(bitmap.getWidth(), bitmap.getHeight(), C59709b.m186674b(size) ? bitmap.getWidth() : C71915m.m224484z(size.m186681d(), scale), C59709b.m186674b(size) ? bitmap.getHeight() : C71915m.m224484z(size.m186680c(), scale), scale) == 1.0d;
    }
}
