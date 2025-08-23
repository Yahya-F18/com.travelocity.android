package p768y8;

import android.app.Application;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProcessUtils.kt */
@Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\bÃ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0011\u0010\u0007\u001a\u00020\u00048G¢\u0006\u0006\u001a\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m122960d2 = {"Ly8/a;", "", "<init>", "()V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/lang/String;", "processName", "work-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: y8.a */
/* loaded from: classes12.dex */
public final class C84946a {

    /* renamed from: a */
    @NotNull
    public static final C84946a f349857a = new C84946a();

    @NotNull
    /* renamed from: a */
    public final String m267190a() {
        String processName = Application.getProcessName();
        Intrinsics.checkNotNullExpressionValue(processName, "getProcessName()");
        return processName;
    }
}
