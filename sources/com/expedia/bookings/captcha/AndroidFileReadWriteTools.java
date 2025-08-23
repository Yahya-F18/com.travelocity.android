package com.expedia.bookings.captcha;

import android.content.Context;
import com.expedia.bookings.androidcommon.utils.IoUtils;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FileReadWriteTools.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0018\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\tH\u0016J\u0012\u0010\u000b\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\f"}, m122960d2 = {"Lcom/expedia/bookings/captcha/AndroidFileReadWriteTools;", "Lcom/expedia/bookings/captcha/FileReadWriteTools;", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "writeStringToFile", "", "filename", "", "contents", "readStringFromFile", "project_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes4.dex */
public final class AndroidFileReadWriteTools implements FileReadWriteTools {
    public static final int $stable = 8;

    @NotNull
    private final Context context;

    public AndroidFileReadWriteTools(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
    }

    @Override // com.expedia.bookings.captcha.FileReadWriteTools
    public String readStringFromFile(@NotNull String filename) throws IOException {
        Intrinsics.checkNotNullParameter(filename, "filename");
        return IoUtils.readStringFromFile(filename, this.context);
    }

    @Override // com.expedia.bookings.captcha.FileReadWriteTools
    public void writeStringToFile(@NotNull String filename, @NotNull String contents) throws IOException {
        Intrinsics.checkNotNullParameter(filename, "filename");
        Intrinsics.checkNotNullParameter(contents, "contents");
        IoUtils.writeStringToFile(filename, contents, this.context);
    }
}
