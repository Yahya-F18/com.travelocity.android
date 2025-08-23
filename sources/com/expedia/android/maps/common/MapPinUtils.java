package com.expedia.android.maps.common;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import com.expedia.android.maps.BuildConfig;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p273h.C31123a;

/* compiled from: MapPinUtils.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0016\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t¨\u0006\n"}, m122960d2 = {"Lcom/expedia/android/maps/common/MapPinUtils;", "", "<init>", "()V", "getBitmapFromVectorDrawable", "Landroid/graphics/Bitmap;", "drawableId", "", "context", "Landroid/content/Context;", BuildConfig.LIBRARY_PACKAGE_NAME}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class MapPinUtils {
    public static final int $stable = 0;

    @NotNull
    public static final MapPinUtils INSTANCE = new MapPinUtils();

    private MapPinUtils() {
    }

    @NotNull
    public final Bitmap getBitmapFromVectorDrawable(int drawableId, @NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        Drawable drawableM92802b = C31123a.m92802b(context, drawableId);
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(drawableM92802b != null ? drawableM92802b.getIntrinsicWidth() : 0, drawableM92802b != null ? drawableM92802b.getIntrinsicHeight() : 0, Bitmap.Config.ARGB_8888);
        Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        if (drawableM92802b != null) {
            drawableM92802b.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
        }
        if (drawableM92802b != null) {
            drawableM92802b.draw(canvas);
        }
        return bitmapCreateBitmap;
    }
}
