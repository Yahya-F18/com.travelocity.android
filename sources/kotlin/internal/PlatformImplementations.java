package kotlin.internal;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysJvmKt;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.C41063f;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.random.FallbackThreadLocalRandom;
import kotlin.random.Random;
import org.jetbrains.annotations.NotNull;

/* compiled from: PlatformImplementations.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u0003\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0010\u0018\u00002\u00020\u0001:\u0001\bB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001f\u0010\b\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\n2\u0006\u0010\u0006\u001a\u00020\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fJ\u000f\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lkotlin/internal/PlatformImplementations;", "", "<init>", "()V", "", "cause", "exception", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/Throwable;Ljava/lang/Throwable;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/Throwable;)Ljava/util/List;", "Lkotlin/random/Random;", "b", "()Lkotlin/random/Random;", "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes11.dex */
public class PlatformImplementations {

    /* compiled from: PlatformImplementations.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\bÂ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u0016\u0010\u0007\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0005\u0010\u0006R\u0016\u0010\t\u001a\u0004\u0018\u00010\u00048\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\b\u0010\u0006¨\u0006\n"}, m122960d2 = {"Lkotlin/internal/PlatformImplementations$a;", "", "<init>", "()V", "Ljava/lang/reflect/Method;", "b", "Ljava/lang/reflect/Method;", "addSuppressed", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "getSuppressed", "kotlin-stdlib"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: kotlin.internal.PlatformImplementations$a */
    public static final class C41097a {

        /* renamed from: a */
        @NotNull
        public static final C41097a f160181a = new C41097a();

        /* renamed from: b, reason: from kotlin metadata */
        @JvmField
        public static final Method addSuppressed;

        /* renamed from: c, reason: from kotlin metadata */
        @JvmField
        public static final Method getSuppressed;

        static {
            Method method;
            Method method2;
            Method[] methods = Throwable.class.getMethods();
            Intrinsics.m123812g(methods);
            int length = methods.length;
            int i14 = 0;
            int i15 = 0;
            while (true) {
                method = null;
                if (i15 >= length) {
                    method2 = null;
                    break;
                }
                method2 = methods[i15];
                if (Intrinsics.m123810e(method2.getName(), "addSuppressed")) {
                    Class<?>[] parameterTypes = method2.getParameterTypes();
                    Intrinsics.checkNotNullExpressionValue(parameterTypes, "getParameterTypes(...)");
                    if (Intrinsics.m123810e(ArraysKt___ArraysKt.m123220N0(parameterTypes), Throwable.class)) {
                        break;
                    }
                }
                i15++;
            }
            addSuppressed = method2;
            int length2 = methods.length;
            while (true) {
                if (i14 >= length2) {
                    break;
                }
                Method method3 = methods[i14];
                if (Intrinsics.m123810e(method3.getName(), "getSuppressed")) {
                    method = method3;
                    break;
                }
                i14++;
            }
            getSuppressed = method;
        }
    }

    /* renamed from: a */
    public void mo123684a(@NotNull Throwable cause, @NotNull Throwable exception) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Intrinsics.checkNotNullParameter(cause, "cause");
        Intrinsics.checkNotNullParameter(exception, "exception");
        Method method = C41097a.addSuppressed;
        if (method != null) {
            method.invoke(cause, exception);
        }
    }

    @NotNull
    /* renamed from: b */
    public Random mo123685b() {
        return new FallbackThreadLocalRandom();
    }

    @NotNull
    /* renamed from: c */
    public List<Throwable> mo123686c(@NotNull Throwable exception) {
        Object objInvoke;
        List<Throwable> listM123146d;
        Intrinsics.checkNotNullParameter(exception, "exception");
        Method method = C41097a.getSuppressed;
        return (method == null || (objInvoke = method.invoke(exception, null)) == null || (listM123146d = ArraysKt___ArraysJvmKt.m123146d((Throwable[]) objInvoke)) == null) ? C41063f.m123527n() : listM123146d;
    }
}
