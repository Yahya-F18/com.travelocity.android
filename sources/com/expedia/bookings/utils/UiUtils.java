package com.expedia.bookings.utils;

import android.app.Activity;
import android.content.Intent;
import android.net.Uri;
import android.os.Environment;
import android.view.WindowManager;
import android.webkit.ValueCallback;
import com.expedia.bookings.C9869R;
import com.expedia.bookings.androidcommon.utils.Log;
import com.expedia.cars.utils.TimeFormattersKt;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import java.util.Locale;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: UiUtils.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\n\u0010\u0006\u001a\u00020\u0007*\u00020\bJ\b\u0010\t\u001a\u0004\u0018\u00010\nJ\u0006\u0010\u000b\u001a\u00020\fJ\b\u0010\r\u001a\u0004\u0018\u00010\nJ\u001a\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\f2\b\u0010\u0011\u001a\u0004\u0018\u00010\nJ=\u0010\u0012\u001a\n\u0012\u0004\u0012\u00020\u0014\u0018\u00010\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u000f2\u0014\u0010\u0016\u001a\u0010\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00140\u0013\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\f¢\u0006\u0002\u0010\u0019J\u001a\u0010\u001a\u001a\u0004\u0018\u00010\u00142\u0006\u0010\u001b\u001a\u00020\u00052\b\u0010\u0015\u001a\u0004\u0018\u00010\u000fR\u000e\u0010\u0004\u001a\u00020\u0005X\u0086T¢\u0006\u0002\n\u0000¨\u0006\u001c"}, m122960d2 = {"Lcom/expedia/bookings/utils/UiUtils;", "", "<init>", "()V", "FCR", "", "transparentStatusAndNavigation", "", "Landroid/app/Activity;", "createImageFile", "Ljava/io/File;", "getCameraFileName", "", "getFileData", "generateFileOpenerIntent", "Landroid/content/Intent;", "filePath", "photoFile", "processIntentForSDKAbove21", "", "Landroid/net/Uri;", "data", "mUMA", "Landroid/webkit/ValueCallback;", "mCM", "(Landroid/content/Intent;Landroid/webkit/ValueCallback;Ljava/lang/String;)[Landroid/net/Uri;", "processIntentForSDKBelow21", "resultCode", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes5.dex */
public final class UiUtils {
    public static final int $stable = 0;
    public static final int FCR = 1;

    @NotNull
    public static final UiUtils INSTANCE = new UiUtils();

    private UiUtils() {
    }

    public final File createImageFile() throws IOException {
        String str = "img_" + getCameraFileName() + "_";
        File externalStoragePublicDirectory = Environment.getExternalStoragePublicDirectory(Environment.DIRECTORY_PICTURES);
        Intrinsics.checkNotNullExpressionValue(externalStoragePublicDirectory, "getExternalStoragePublicDirectory(...)");
        return File.createTempFile(str, ".jpg", externalStoragePublicDirectory);
    }

    @NotNull
    public final Intent generateFileOpenerIntent(String filePath, File photoFile) {
        Intent intent = new Intent("android.media.action.IMAGE_CAPTURE");
        intent.putExtra("PhotoPath", filePath);
        if (photoFile != null) {
            Intrinsics.m123812g(intent.putExtra("output", Uri.fromFile(photoFile)));
        } else {
            intent = null;
        }
        Intent intent2 = new Intent("android.intent.action.GET_CONTENT");
        intent2.addCategory("android.intent.category.OPENABLE");
        intent2.setType("*/*");
        Intent[] intentArr = intent != null ? new Intent[]{intent} : new Intent[0];
        Intent intent3 = new Intent("android.intent.action.CHOOSER");
        intent3.putExtra("android.intent.extra.INTENT", intent2);
        intent3.putExtra("android.intent.extra.TITLE", C9869R.string.file_chooser);
        intent3.putExtra("android.intent.extra.INITIAL_INTENTS", intentArr);
        return intent3;
    }

    @NotNull
    public final String getCameraFileName() {
        String str = new SimpleDateFormat(TimeFormattersKt.FILE_NAME_FORMAT, Locale.US).format(new Date());
        Intrinsics.checkNotNullExpressionValue(str, "format(...)");
        return str;
    }

    public final File getFileData() {
        try {
            return createImageFile();
        } catch (IOException e14) {
            Log.m40557e(INSTANCE.getClass().getName(), "Image file creation failed", e14);
            return null;
        }
    }

    public final Uri[] processIntentForSDKAbove21(Intent data, ValueCallback<Uri[]> mUMA, String mCM) {
        if (mUMA == null) {
            return null;
        }
        if (data == null) {
            if (mCM != null) {
                return new Uri[]{Uri.parse(mCM)};
            }
            return null;
        }
        String dataString = data.getDataString();
        if (dataString != null) {
            return new Uri[]{Uri.parse(dataString)};
        }
        return null;
    }

    public final Uri processIntentForSDKBelow21(int resultCode, Intent data) {
        if (data == null || resultCode != -1) {
            return null;
        }
        return data.getData();
    }

    public final void transparentStatusAndNavigation(@NotNull Activity activity) {
        Intrinsics.checkNotNullParameter(activity, "<this>");
        WindowManager.LayoutParams attributes = activity.getWindow().getAttributes();
        activity.getWindow().getDecorView().setSystemUiVisibility(16 | 256 | 1536);
        attributes.flags &= -201326593;
        activity.getWindow().setStatusBarColor(0);
        activity.getWindow().setNavigationBarColor(0);
        activity.getWindow().setAttributes(attributes);
    }
}
