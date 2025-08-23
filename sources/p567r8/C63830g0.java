package p567r8;

import androidx.work.AbstractC4957v;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: WorkDatabasePathHelper.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\b\u0004\"\u0014\u0010\u0003\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\u0002\"\u001a\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00000\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m122960d2 = {"", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "TAG", "", "b", "[Ljava/lang/String;", "DATABASE_EXTRA_FILES", "work-runtime_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: r8.g0 */
/* loaded from: classes12.dex */
public final class C63830g0 {

    /* renamed from: a */
    @NotNull
    public static final String f254565a;

    /* renamed from: b */
    @NotNull
    public static final String[] f254566b;

    static {
        String strM23600i = AbstractC4957v.m23600i("WrkDbPathHelper");
        Intrinsics.checkNotNullExpressionValue(strM23600i, "tagWithPrefix(\"WrkDbPathHelper\")");
        f254565a = strM23600i;
        f254566b = new String[]{"-journal", "-shm", "-wal"};
    }
}
