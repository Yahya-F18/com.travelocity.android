package kotlin.reflect.jvm.internal.impl.types.checker;

import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.AbstractNullabilityChecker;
import kotlin.reflect.jvm.internal.impl.types.FlexibleTypesKt;
import kotlin.reflect.jvm.internal.impl.types.TypeCheckerState;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import org.jetbrains.annotations.NotNull;

/* compiled from: NewKotlinTypeChecker.kt */
/* loaded from: classes11.dex */
public final class NullabilityChecker {

    /* renamed from: a */
    @NotNull
    public static final NullabilityChecker f163896a = new NullabilityChecker();

    private NullabilityChecker() {
    }

    /* renamed from: a */
    public final boolean m129850a(@NotNull UnwrappedType type) {
        Intrinsics.checkNotNullParameter(type, "type");
        return AbstractNullabilityChecker.f163726a.m129407a(SimpleClassicTypeSystemContext.f163898a.m129852J0(false, true), FlexibleTypesKt.m129514c(type), TypeCheckerState.SupertypesPolicy.LowerIfFlexible.f163822a);
    }
}
