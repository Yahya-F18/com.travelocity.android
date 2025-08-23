package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.Map;
import jr3.C37921a;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: StringComposer.kt */
@Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010$\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J)\u0010\b\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0012\u0010\u0007\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0006¢\u0006\u0004\b\b\u0010\t¨\u0006\n"}, m122960d2 = {"Lfp2/y1;", "", "<init>", "()V", "", "stringWithPatterns", "", "keyValues", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/util/Map;)Ljava/lang/String;", "search-tools_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: fp2.y1 */
/* loaded from: classes2.dex */
public final class C27808y1 {
    @NotNull
    /* renamed from: a */
    public final String m82910a(@NotNull String stringWithPatterns, @NotNull Map<String, String> keyValues) {
        Intrinsics.checkNotNullParameter(stringWithPatterns, "stringWithPatterns");
        Intrinsics.checkNotNullParameter(keyValues, "keyValues");
        C37921a c37921aM113653e = C37921a.m113653e(stringWithPatterns);
        for (Map.Entry<String, String> entry : keyValues.entrySet()) {
            c37921aM113653e.m113662l(entry.getKey(), entry.getValue());
        }
        return c37921aM113653e.m113657b().toString();
    }
}
