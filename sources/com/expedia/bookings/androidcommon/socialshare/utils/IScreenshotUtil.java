package com.expedia.bookings.androidcommon.socialshare.utils;

import android.content.Context;
import android.view.View;
import java.io.File;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: IScreenshotUtil.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J,\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\n\u0012\u0004\u0012\u00020\u00030\tH&¨\u0006\u000b"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/socialshare/utils/IScreenshotUtil;", "", "screenshot", "", "context", "Landroid/content/Context;", "view", "Landroid/view/View;", "file", "Lkotlin/Function1;", "Ljava/io/File;", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public interface IScreenshotUtil {
    void screenshot(@NotNull Context context, @NotNull View view, @NotNull Function1<? super File, Unit> file);
}
