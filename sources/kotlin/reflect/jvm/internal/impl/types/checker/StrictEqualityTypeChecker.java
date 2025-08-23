package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.AbstractStrictEqualityTypeChecker;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import org.jetbrains.annotations.NotNull;

/* compiled from: NewKotlinTypeChecker.kt */
/* loaded from: classes11.dex */
public final class StrictEqualityTypeChecker {

    /* renamed from: a */
    @NotNull
    public static final StrictEqualityTypeChecker f163899a = new StrictEqualityTypeChecker();

    private StrictEqualityTypeChecker() {
    }

    /* renamed from: a */
    public final boolean m129853a(@NotNull UnwrappedType a14, @NotNull UnwrappedType b14) {
        Intrinsics.checkNotNullParameter(a14, "a");
        Intrinsics.checkNotNullParameter(b14, "b");
        return AbstractStrictEqualityTypeChecker.f163727a.m129413b(SimpleClassicTypeSystemContext.f163898a, a14, b14);
    }
}
