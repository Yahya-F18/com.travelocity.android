package mf3;

import android.app.DownloadManager;
import android.content.Context;
import android.net.Uri;
import android.os.Environment;
import android.webkit.URLUtil;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import lf3.EGDSTeamFileConfig;
import org.jetbrains.annotations.NotNull;

/* compiled from: DownloadUtils.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u001d\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0005\u0010\u0006¨\u0006\u0007"}, m122960d2 = {"Landroid/content/Context;", "context", "Llf3/d;", "fileConfig", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;Llf3/d;)Z", "sponsored-content_travelocityRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: mf3.a */
/* loaded from: classes6.dex */
public final class C52189a {
    /* renamed from: a */
    public static final boolean m164197a(@NotNull Context context, @NotNull EGDSTeamFileConfig fileConfig) {
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(fileConfig, "fileConfig");
        try {
            DownloadManager.Request request = new DownloadManager.Request(Uri.parse(fileConfig.getUrl()));
            request.setMimeType(fileConfig.m137673a());
            request.setNotificationVisibility(1);
            String fileName = fileConfig.getFileName();
            request.setDestinationInExternalPublicDir(Environment.DIRECTORY_DOWNLOADS, (fileName == null || fileName.length() == 0) ? URLUtil.guessFileName(fileConfig.getUrl(), null, fileConfig.m137673a()) : fileConfig.getFileName());
            Object systemService = context.getSystemService("download");
            Intrinsics.m123813h(systemService, "null cannot be cast to non-null type android.app.DownloadManager");
            ((DownloadManager) systemService).enqueue(request);
            return true;
        } catch (Exception unused) {
            return false;
        }
    }
}
