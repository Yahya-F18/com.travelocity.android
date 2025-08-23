package p168d4;

import android.content.Context;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.File;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DataStoreFile.kt */
@Metadata(m122959d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0019\u0010\u0004\u001a\u00020\u0003*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0001¢\u0006\u0004\b\u0004\u0010\u0005¨\u0006\u0006"}, m122960d2 = {"Landroid/content/Context;", "", "fileName", "Ljava/io/File;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/content/Context;Ljava/lang/String;)Ljava/io/File;", "datastore_release"}, m122961k = 2, m122962mv = {1, 5, 1}, m122964xi = 48)
@JvmName
/* renamed from: d4.a */
/* loaded from: classes.dex */
public final class C21241a {
    @NotNull
    /* renamed from: a */
    public static final File m62393a(@NotNull Context context, @NotNull String fileName) {
        Intrinsics.checkNotNullParameter(context, "<this>");
        Intrinsics.checkNotNullParameter(fileName, "fileName");
        return new File(context.getApplicationContext().getFilesDir(), Intrinsics.m123821p("datastore/", fileName));
    }
}
