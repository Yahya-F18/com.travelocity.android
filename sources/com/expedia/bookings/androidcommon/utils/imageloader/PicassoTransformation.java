package com.expedia.bookings.androidcommon.utils.imageloader;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.graphics.Rect;
import android.graphics.RectF;
import com.squareup.picasso.InterfaceC20365c0;
import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX WARN: Unknown enum class pattern. Please report as an issue! */
/* compiled from: PicassoTransformation.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0018\u0002\n\u0002\b\b\b\u0086\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0011\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0003\u0010\u0006\u001a\u0004\b\u0007\u0010\bj\u0002\b\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/utils/imageloader/PicassoTransformation;", "", "Lcom/squareup/picasso/c0;", "transformation", "<init>", "(Ljava/lang/String;ILcom/squareup/picasso/c0;)V", "Lcom/squareup/picasso/c0;", "getTransformation", "()Lcom/squareup/picasso/c0;", "ROUNDEDCORNER", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class PicassoTransformation {
    private static final /* synthetic */ EnumEntries $ENTRIES;
    private static final /* synthetic */ PicassoTransformation[] $VALUES;
    public static final PicassoTransformation ROUNDEDCORNER = new PicassoTransformation("ROUNDEDCORNER", 0, new InterfaceC20365c0() { // from class: com.expedia.bookings.androidcommon.utils.imageloader.RoundedCornerTransformation
        public static final int $stable = 0;

        private final Bitmap createRoundedRectBitmap(Bitmap bitmap, float topLeftCorner, float topRightCorner, float bottomRightCorner, float bottomLeftCorner) {
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(bitmap.getWidth(), bitmap.getHeight(), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            Paint paint = new Paint();
            Rect rect = new Rect(0, 0, bitmap.getWidth(), bitmap.getHeight());
            RectF rectF = new RectF(rect);
            Path path = new Path();
            paint.setAntiAlias(true);
            canvas.drawARGB(0, 0, 0, 0);
            paint.setColor(-1);
            path.addRoundRect(rectF, new float[]{topLeftCorner, bottomLeftCorner, topRightCorner, topRightCorner, bottomRightCorner, bottomRightCorner, bottomLeftCorner, bottomLeftCorner}, Path.Direction.CW);
            canvas.drawPath(path, paint);
            paint.setXfermode(new PorterDuffXfermode(PorterDuff.Mode.SRC_IN));
            canvas.drawBitmap(bitmap, rect, rect, paint);
            return bitmapCreateBitmap;
        }

        @Override // com.squareup.picasso.InterfaceC20365c0
        @NotNull
        public String key() {
            return "rounded_corners";
        }

        @Override // com.squareup.picasso.InterfaceC20365c0
        @NotNull
        public Bitmap transform(@NotNull Bitmap source) {
            Intrinsics.checkNotNullParameter(source, "source");
            int iMin = Math.min(source.getWidth(), source.getHeight());
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(source, (source.getWidth() - iMin) / 2, (source.getHeight() - iMin) / 2, iMin, iMin);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
            if (!Intrinsics.m123810e(bitmapCreateBitmap, source)) {
                source.recycle();
            }
            float f14 = iMin / 4.0f;
            Bitmap bitmapCreateRoundedRectBitmap = createRoundedRectBitmap(bitmapCreateBitmap, f14, f14, f14, f14);
            bitmapCreateBitmap.recycle();
            return bitmapCreateRoundedRectBitmap;
        }
    });

    @NotNull
    private final InterfaceC20365c0 transformation;

    private static final /* synthetic */ PicassoTransformation[] $values() {
        return new PicassoTransformation[]{ROUNDEDCORNER};
    }

    static {
        PicassoTransformation[] picassoTransformationArr$values = $values();
        $VALUES = picassoTransformationArr$values;
        $ENTRIES = EnumEntriesKt.m123683a(picassoTransformationArr$values);
    }

    private PicassoTransformation(String str, int i14, InterfaceC20365c0 interfaceC20365c0) {
        this.transformation = interfaceC20365c0;
    }

    @NotNull
    public static EnumEntries<PicassoTransformation> getEntries() {
        return $ENTRIES;
    }

    public static PicassoTransformation valueOf(String str) {
        return (PicassoTransformation) Enum.valueOf(PicassoTransformation.class, str);
    }

    public static PicassoTransformation[] values() {
        return (PicassoTransformation[]) $VALUES.clone();
    }

    @NotNull
    public final InterfaceC20365c0 getTransformation() {
        return this.transformation;
    }
}
