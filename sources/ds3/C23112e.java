package ds3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.branch.referral.C35134i;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DependencyUtils.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a\u0015\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0001\u001a\u00020\u0000¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"", "className", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Z", "Branch-SDK_release"}, m122961k = 2, m122962mv = {1, 6, 0}, m122964xi = 48)
/* renamed from: ds3.e */
/* loaded from: classes11.dex */
public final class C23112e {
    /* renamed from: a */
    public static final boolean m67671a(@NotNull String className) throws ClassNotFoundException {
        Intrinsics.checkNotNullParameter(className, "className");
        try {
            Class.forName(className);
            return true;
        } catch (ClassNotFoundException unused) {
            C35134i.m105076l("Could not find " + className + ". If expected, import the dependency into your app.");
            return false;
        }
    }
}
