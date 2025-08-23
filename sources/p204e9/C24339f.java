package p204e9;

import android.database.AbstractWindowedCursor;
import android.database.CursorWindow;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AndroidSqliteDriver.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u001b\u0010\b\u001a\u00020\u0007*\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0007¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Le9/f;", "", "<init>", "()V", "Landroid/database/AbstractWindowedCursor;", "", "windowSizeBytes", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroid/database/AbstractWindowedCursor;J)V", "sqldelight-android-driver_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: e9.f */
/* loaded from: classes12.dex */
public final class C24339f {

    /* renamed from: a */
    @NotNull
    public static final C24339f f86481a = new C24339f();

    @JvmStatic
    /* renamed from: a */
    public static final void m71940a(@NotNull AbstractWindowedCursor abstractWindowedCursor, long j14) {
        Intrinsics.checkNotNullParameter(abstractWindowedCursor, "<this>");
        abstractWindowedCursor.setWindow(new CursorWindow(null, j14));
    }
}
