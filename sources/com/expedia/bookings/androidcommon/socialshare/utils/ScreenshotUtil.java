package com.expedia.bookings.androidcommon.socialshare.utils;

import android.app.Activity;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Environment;
import android.os.Handler;
import android.os.Looper;
import android.view.PixelCopy;
import android.view.View;
import android.view.Window;
import com.expedia.bookings.androidcommon.socialshare.data.GrowthConstants;
import com.expedia.bookings.androidcommon.utils.Log;
import com.google.android.libraries.places.api.model.PlaceTypes;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ScreenshotUtil.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J,\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\f\u0012\u0004\u0012\u00020\u00050\u000bH\u0016J,\u0010\r\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0012\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u00050\u000bH\u0002J\u0018\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0011\u001a\u00020\u000fH\u0002J\u0010\u0010\u0012\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u0007H\u0002¨\u0006\u0013"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/socialshare/utils/ScreenshotUtil;", "Lcom/expedia/bookings/androidcommon/socialshare/utils/IScreenshotUtil;", "<init>", "()V", "screenshot", "", "context", "Landroid/content/Context;", "view", "Landroid/view/View;", "file", "Lkotlin/Function1;", "Ljava/io/File;", "takeScreenshot", "bitmapCallback", "Landroid/graphics/Bitmap;", PlaceTypes.STORE, "bm", "getSaveFilePath", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class ScreenshotUtil implements IScreenshotUtil {
    public static final int $stable = 0;

    private final File getSaveFilePath(Context context) {
        File file = new File(context.getExternalFilesDir(Environment.DIRECTORY_PICTURES), GrowthConstants.TID_TRIP_SHARE_POSTFIX);
        if (!file.exists() && file.mkdir()) {
            Log.m40552d("Create Directory", "Main Directory Created : " + file);
        }
        return file;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final Unit screenshot$lambda$0(Function1 function1, ScreenshotUtil screenshotUtil, Context context, Bitmap bitmap) {
        Intrinsics.checkNotNullParameter(bitmap, "bitmap");
        function1.invoke(screenshotUtil.store(context, bitmap));
        return Unit.f159932a;
    }

    private final File store(Context context, Bitmap bm4) throws IOException {
        File file = new File(getSaveFilePath(context).getAbsolutePath());
        if (!file.exists()) {
            file.mkdirs();
        }
        File file2 = new File(getSaveFilePath(context).getAbsolutePath(), "Screenshot.jpeg");
        try {
            FileOutputStream fileOutputStream = new FileOutputStream(file2);
            bm4.compress(Bitmap.CompressFormat.JPEG, 85, fileOutputStream);
            fileOutputStream.flush();
            fileOutputStream.close();
            return file2;
        } catch (Exception e14) {
            Log.m40554d("Exception in storing screenshot", e14);
            return file2;
        }
    }

    private final void takeScreenshot(Context context, View view, final Function1<? super Bitmap, Unit> bitmapCallback) {
        if (context instanceof Activity) {
            final Bitmap bitmapCreateBitmap = Bitmap.createBitmap(view.getWidth(), view.getHeight(), Bitmap.Config.ARGB_8888);
            Intrinsics.checkNotNullExpressionValue(bitmapCreateBitmap, "createBitmap(...)");
            int[] iArr = new int[2];
            view.getLocationInWindow(iArr);
            try {
                Window window = ((Activity) context).getWindow();
                int i14 = iArr[0];
                PixelCopy.request(window, new Rect(i14, iArr[1], view.getWidth() + i14, iArr[1] + view.getHeight()), bitmapCreateBitmap, new PixelCopy.OnPixelCopyFinishedListener() { // from class: com.expedia.bookings.androidcommon.socialshare.utils.b
                    @Override // android.view.PixelCopy.OnPixelCopyFinishedListener
                    public final void onPixelCopyFinished(int i15) {
                        ScreenshotUtil.takeScreenshot$lambda$1(bitmapCallback, bitmapCreateBitmap, i15);
                    }
                }, new Handler(Looper.getMainLooper()));
                Unit unit = Unit.f159932a;
            } catch (IllegalArgumentException e14) {
                Log.m40556e(ScreenshotUtil.class.getSimpleName(), e14.getMessage());
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final void takeScreenshot$lambda$1(Function1 function1, Bitmap bitmap, int i14) {
        if (i14 == 0) {
            function1.invoke(bitmap);
        }
    }

    @Override // com.expedia.bookings.androidcommon.socialshare.utils.IScreenshotUtil
    public void screenshot(@NotNull final Context context, @NotNull View view, @NotNull final Function1<? super File, Unit> file) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(view, "view");
        Intrinsics.checkNotNullParameter(file, "file");
        View rootView = view.getRootView();
        Intrinsics.checkNotNullExpressionValue(rootView, "getRootView(...)");
        takeScreenshot(context, rootView, new Function1() { // from class: com.expedia.bookings.androidcommon.socialshare.utils.a
            @Override // kotlin.jvm.functions.Function1
            public final Object invoke(Object obj) {
                return ScreenshotUtil.screenshot$lambda$0(file, this, context, (Bitmap) obj);
            }
        });
    }
}
