package kotlin.reflect.jvm.internal.impl.resolve.deprecation;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeprecationInfo.kt */
/* loaded from: classes11.dex */
public abstract class DeprecationInfo implements Comparable<DeprecationInfo> {
    @Override // java.lang.Comparable
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public int compareTo(@NotNull DeprecationInfo other) {
        Intrinsics.checkNotNullParameter(other, "other");
        int iCompareTo = mo125528b().compareTo(other.mo125528b());
        if (iCompareTo == 0 && !mo128865i() && other.mo128865i()) {
            return 1;
        }
        return iCompareTo;
    }

    @NotNull
    /* renamed from: b */
    public abstract DeprecationLevelValue mo125528b();

    /* renamed from: i */
    public abstract boolean mo128865i();
}
