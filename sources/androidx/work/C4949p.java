package androidx.work;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.lang.reflect.InvocationTargetException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: InputMerger.kt */
@Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\u001a\u0019\u0010\u0003\u001a\u0004\u0018\u00010\u00022\u0006\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0003\u0010\u0004\"\u0014\u0010\u0006\u001a\u00020\u00008\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0003\u0010\u0005¨\u0006\u0007"}, m122960d2 = {"", "className", "Landroidx/work/n;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Landroidx/work/n;", "Ljava/lang/String;", "TAG", "work-runtime_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.work.p */
/* loaded from: classes12.dex */
public final class C4949p {

    /* renamed from: a */
    @NotNull
    public static final String f27043a;

    static {
        String strM23600i = AbstractC4957v.m23600i("InputMerger");
        Intrinsics.checkNotNullExpressionValue(strM23600i, "tagWithPrefix(\"InputMerger\")");
        f27043a = strM23600i;
    }

    /* renamed from: a */
    public static final AbstractC4947n m23588a(@NotNull String className) throws IllegalAccessException, InstantiationException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(className, "className");
        try {
            Object objNewInstance = Class.forName(className).getDeclaredConstructor(null).newInstance(null);
            Intrinsics.m123813h(objNewInstance, "null cannot be cast to non-null type androidx.work.InputMerger");
            return (AbstractC4947n) objNewInstance;
        } catch (Exception e14) {
            AbstractC4957v.m23598e().mo23604d(f27043a, "Trouble instantiating " + className, e14);
            return null;
        }
    }
}
