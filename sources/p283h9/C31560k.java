package p283h9;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.RectF;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import okio.BufferedSource;
import org.jetbrains.annotations.NotNull;
import p439n4.C53672a;
import p615t9.C71903a;

/* compiled from: ExifUtils.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\bÀ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J'\u0010\u000b\u001a\u00020\n2\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001d\u0010\u0010\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u000f\u001a\u00020\n¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0014\u001a\u00020\u00128\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0013¨\u0006\u0015"}, m122960d2 = {"Lh9/k;", "", "<init>", "()V", "", "mimeType", "Lokio/BufferedSource;", "source", "Lh9/j;", "policy", "Lh9/h;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Lokio/BufferedSource;Lh9/j;)Lh9/h;", "Landroid/graphics/Bitmap;", "inBitmap", "exifData", "b", "(Landroid/graphics/Bitmap;Lh9/h;)Landroid/graphics/Bitmap;", "Landroid/graphics/Paint;", "Landroid/graphics/Paint;", "PAINT", "coil-base_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: h9.k */
/* loaded from: classes12.dex */
public final class C31560k {

    /* renamed from: a */
    @NotNull
    public static final C31560k f118540a = new C31560k();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final Paint PAINT = new Paint(3);

    @NotNull
    /* renamed from: a */
    public final C31557h m93756a(String mimeType, @NotNull BufferedSource source, @NotNull EnumC31559j policy) {
        if (!C31561l.m93760c(policy, mimeType)) {
            return C31557h.f118531d;
        }
        C53672a c53672a = new C53672a(new C31558i(source.peek().inputStream()));
        return new C31557h(c53672a.m168321s(), c53672a.m168315l());
    }

    @NotNull
    /* renamed from: b */
    public final Bitmap m93757b(@NotNull Bitmap inBitmap, @NotNull C31557h exifData) {
        Bitmap bitmapCreateBitmap;
        if (!exifData.getIsFlipped() && !C31561l.m93758a(exifData)) {
            return inBitmap;
        }
        Matrix matrix = new Matrix();
        float width = inBitmap.getWidth() / 2.0f;
        float height = inBitmap.getHeight() / 2.0f;
        if (exifData.getIsFlipped()) {
            matrix.postScale(-1.0f, 1.0f, width, height);
        }
        if (C31561l.m93758a(exifData)) {
            matrix.postRotate(exifData.getRotationDegrees(), width, height);
        }
        RectF rectF = new RectF(0.0f, 0.0f, inBitmap.getWidth(), inBitmap.getHeight());
        matrix.mapRect(rectF);
        float f14 = rectF.left;
        if (f14 != 0.0f || rectF.top != 0.0f) {
            matrix.postTranslate(-f14, -rectF.top);
        }
        if (C31561l.m93759b(exifData)) {
            bitmapCreateBitmap = Bitmap.createBitmap(inBitmap.getHeight(), inBitmap.getWidth(), C71903a.m224428c(inBitmap));
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(width, height, config)");
        } else {
            bitmapCreateBitmap = Bitmap.createBitmap(inBitmap.getWidth(), inBitmap.getHeight(), C71903a.m224428c(inBitmap));
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(width, height, config)");
        }
        new Canvas(bitmapCreateBitmap).drawBitmap(inBitmap, matrix, PAINT);
        inBitmap.recycle();
        return bitmapCreateBitmap;
    }
}
