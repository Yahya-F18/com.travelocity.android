package com.expedia.analytics.uisprime;

import android.content.Context;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.time.Instant;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: UISPrimeStreamProvider.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0002\u001a\u00020\u0003¢\u0006\u0004\b\u0004\u0010\u0005J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fJ\u0011\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000e¢\u0006\u0002\u0010\u0010J\u0018\u0010\u0011\u001a\u00020\u000f2\u0006\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004¢\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082D¢\u0006\u0002\n\u0000¨\u0006\u0012"}, m122960d2 = {"Lcom/expedia/analytics/uisprime/UISPrimeStreamProvider;", "", "context", "Landroid/content/Context;", "<init>", "(Landroid/content/Context;)V", "directoryName", "", "provideStream", "Ljava/io/FileOutputStream;", "traceID", "instant", "Ljava/time/Instant;", "cachedFiles", "", "Ljava/io/File;", "()[Ljava/io/File;", "provideNewFile", "analytics_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes3.dex */
public final class UISPrimeStreamProvider {

    @NotNull
    private final Context context;

    @NotNull
    private final String directoryName;

    public UISPrimeStreamProvider(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        this.context = context;
        this.directoryName = "UISPrimeCache";
    }

    private final File provideNewFile(String traceID, Instant instant) {
        File file = new File(this.context.getFilesDir(), this.directoryName);
        file.mkdirs();
        return new File(file, traceID + " - " + instant);
    }

    @NotNull
    public final File[] cachedFiles() {
        List listM123231T;
        File[] fileArr;
        File[] fileArrListFiles = new File(this.context.getFilesDir(), this.directoryName).listFiles();
        return (fileArrListFiles == null || (listM123231T = ArraysKt___ArraysKt.m123231T(fileArrListFiles)) == null || (fileArr = (File[]) listM123231T.toArray(new File[0])) == null) ? new File[0] : fileArr;
    }

    @NotNull
    public final FileOutputStream provideStream(@NotNull String traceID, @NotNull Instant instant) throws FileNotFoundException {
        Intrinsics.checkNotNullParameter(traceID, "traceID");
        Intrinsics.checkNotNullParameter(instant, "instant");
        return new FileOutputStream(provideNewFile(traceID, instant));
    }
}
