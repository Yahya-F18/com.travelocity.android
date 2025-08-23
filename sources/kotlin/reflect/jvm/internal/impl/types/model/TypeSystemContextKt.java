package kotlin.reflect.jvm.internal.impl.types.model;

import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import org.jetbrains.annotations.NotNull;

/* compiled from: TypeSystemContext.kt */
/* loaded from: classes11.dex */
public final class TypeSystemContextKt {

    /* compiled from: TypeSystemContext.kt */
    public /* synthetic */ class WhenMappings {

        /* renamed from: a */
        public static final /* synthetic */ int[] f164053a;

        static {
            int[] iArr = new int[Variance.values().length];
            try {
                iArr[Variance.f163859h.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[Variance.f163860i.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[Variance.f163861j.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f164053a = iArr;
        }
    }

    @NotNull
    /* renamed from: a */
    public static final TypeVariance m129920a(@NotNull Variance variance) {
        Intrinsics.checkNotNullParameter(variance, "<this>");
        int i14 = WhenMappings.f164053a[variance.ordinal()];
        if (i14 == 1) {
            return TypeVariance.f164056g;
        }
        if (i14 == 2) {
            return TypeVariance.f164054e;
        }
        if (i14 == 3) {
            return TypeVariance.f164055f;
        }
        throw new NoWhenBranchMatchedException();
    }
}
