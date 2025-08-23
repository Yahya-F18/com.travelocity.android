package kotlin.reflect.jvm;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.lang.reflect.AccessibleObject;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KCallable;
import kotlin.reflect.KFunction;
import kotlin.reflect.KMutableProperty;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.KCallableImpl;
import kotlin.reflect.jvm.internal.UtilKt;
import kotlin.reflect.jvm.internal.calls.Caller;
import org.jetbrains.annotations.NotNull;

/* compiled from: KCallablesJvm.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\",\u0010\u0007\u001a\u00020\u0001*\u0006\u0012\u0002\b\u00030\u00002\u0006\u0010\u0002\u001a\u00020\u00018F@FX\u0086\u000e¢\u0006\f\u001a\u0004\b\u0003\u0010\u0004\"\u0004\b\u0005\u0010\u0006¨\u0006\b"}, m122960d2 = {"Lkotlin/reflect/KCallable;", "", "value", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/reflect/KCallable;)Z", "b", "(Lkotlin/reflect/KCallable;Z)V", "isAccessible", "kotlin-reflection"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@JvmName
/* loaded from: classes11.dex */
public final class KCallablesJvm {
    /* renamed from: a */
    public static final boolean m124023a(@NotNull KCallable<?> kCallable) {
        Caller<?> callerMo124130b0;
        Intrinsics.checkNotNullParameter(kCallable, "<this>");
        if (kCallable instanceof KMutableProperty) {
            KProperty kProperty = (KProperty) kCallable;
            Field fieldM124028b = ReflectJvmMapping.m124028b(kProperty);
            if (fieldM124028b != null ? fieldM124028b.isAccessible() : true) {
                Method methodM124029c = ReflectJvmMapping.m124029c(kProperty);
                if (methodM124029c != null ? methodM124029c.isAccessible() : true) {
                    Method methodM124031e = ReflectJvmMapping.m124031e((KMutableProperty) kCallable);
                    if (methodM124031e != null ? methodM124031e.isAccessible() : true) {
                        return true;
                    }
                }
            }
            return false;
        }
        if (kCallable instanceof KProperty) {
            KProperty kProperty2 = (KProperty) kCallable;
            Field fieldM124028b2 = ReflectJvmMapping.m124028b(kProperty2);
            if (fieldM124028b2 != null ? fieldM124028b2.isAccessible() : true) {
                Method methodM124029c2 = ReflectJvmMapping.m124029c(kProperty2);
                if (methodM124029c2 != null ? methodM124029c2.isAccessible() : true) {
                    return true;
                }
            }
            return false;
        }
        if (kCallable instanceof KProperty.Getter) {
            Field fieldM124028b3 = ReflectJvmMapping.m124028b(((KProperty.Getter) kCallable).mo123994k());
            if (fieldM124028b3 != null ? fieldM124028b3.isAccessible() : true) {
                Method methodM124030d = ReflectJvmMapping.m124030d((KFunction) kCallable);
                if (methodM124030d != null ? methodM124030d.isAccessible() : true) {
                    return true;
                }
            }
            return false;
        }
        if (kCallable instanceof KMutableProperty.Setter) {
            Field fieldM124028b4 = ReflectJvmMapping.m124028b(((KMutableProperty.Setter) kCallable).mo123994k());
            if (fieldM124028b4 != null ? fieldM124028b4.isAccessible() : true) {
                Method methodM124030d2 = ReflectJvmMapping.m124030d((KFunction) kCallable);
                if (methodM124030d2 != null ? methodM124030d2.isAccessible() : true) {
                    return true;
                }
            }
            return false;
        }
        if (!(kCallable instanceof KFunction)) {
            throw new UnsupportedOperationException("Unknown callable: " + kCallable + " (" + kCallable.getClass() + ')');
        }
        KFunction kFunction = (KFunction) kCallable;
        Method methodM124030d3 = ReflectJvmMapping.m124030d(kFunction);
        if (methodM124030d3 != null ? methodM124030d3.isAccessible() : true) {
            KCallableImpl<?> kCallableImplM124387b = UtilKt.m124387b(kCallable);
            Object objMo124406a = (kCallableImplM124387b == null || (callerMo124130b0 = kCallableImplM124387b.mo124130b0()) == null) ? null : callerMo124130b0.mo124406a();
            AccessibleObject accessibleObject = objMo124406a instanceof AccessibleObject ? (AccessibleObject) objMo124406a : null;
            if (accessibleObject != null ? accessibleObject.isAccessible() : true) {
                Constructor constructorM124027a = ReflectJvmMapping.m124027a(kFunction);
                if (constructorM124027a != null ? constructorM124027a.isAccessible() : true) {
                    return true;
                }
            }
        }
        return false;
    }

    /* renamed from: b */
    public static final void m124024b(@NotNull KCallable<?> kCallable, boolean z14) throws SecurityException {
        Caller<?> callerMo124130b0;
        Intrinsics.checkNotNullParameter(kCallable, "<this>");
        if (kCallable instanceof KMutableProperty) {
            KProperty kProperty = (KProperty) kCallable;
            Field fieldM124028b = ReflectJvmMapping.m124028b(kProperty);
            if (fieldM124028b != null) {
                fieldM124028b.setAccessible(z14);
            }
            Method methodM124029c = ReflectJvmMapping.m124029c(kProperty);
            if (methodM124029c != null) {
                methodM124029c.setAccessible(z14);
            }
            Method methodM124031e = ReflectJvmMapping.m124031e((KMutableProperty) kCallable);
            if (methodM124031e != null) {
                methodM124031e.setAccessible(z14);
                return;
            }
            return;
        }
        if (kCallable instanceof KProperty) {
            KProperty kProperty2 = (KProperty) kCallable;
            Field fieldM124028b2 = ReflectJvmMapping.m124028b(kProperty2);
            if (fieldM124028b2 != null) {
                fieldM124028b2.setAccessible(z14);
            }
            Method methodM124029c2 = ReflectJvmMapping.m124029c(kProperty2);
            if (methodM124029c2 != null) {
                methodM124029c2.setAccessible(z14);
                return;
            }
            return;
        }
        if (kCallable instanceof KProperty.Getter) {
            Field fieldM124028b3 = ReflectJvmMapping.m124028b(((KProperty.Getter) kCallable).mo123994k());
            if (fieldM124028b3 != null) {
                fieldM124028b3.setAccessible(z14);
            }
            Method methodM124030d = ReflectJvmMapping.m124030d((KFunction) kCallable);
            if (methodM124030d != null) {
                methodM124030d.setAccessible(z14);
                return;
            }
            return;
        }
        if (kCallable instanceof KMutableProperty.Setter) {
            Field fieldM124028b4 = ReflectJvmMapping.m124028b(((KMutableProperty.Setter) kCallable).mo123994k());
            if (fieldM124028b4 != null) {
                fieldM124028b4.setAccessible(z14);
            }
            Method methodM124030d2 = ReflectJvmMapping.m124030d((KFunction) kCallable);
            if (methodM124030d2 != null) {
                methodM124030d2.setAccessible(z14);
                return;
            }
            return;
        }
        if (!(kCallable instanceof KFunction)) {
            throw new UnsupportedOperationException("Unknown callable: " + kCallable + " (" + kCallable.getClass() + ')');
        }
        KFunction kFunction = (KFunction) kCallable;
        Method methodM124030d3 = ReflectJvmMapping.m124030d(kFunction);
        if (methodM124030d3 != null) {
            methodM124030d3.setAccessible(z14);
        }
        KCallableImpl<?> kCallableImplM124387b = UtilKt.m124387b(kCallable);
        Object objMo124406a = (kCallableImplM124387b == null || (callerMo124130b0 = kCallableImplM124387b.mo124130b0()) == null) ? null : callerMo124130b0.mo124406a();
        AccessibleObject accessibleObject = objMo124406a instanceof AccessibleObject ? (AccessibleObject) objMo124406a : null;
        if (accessibleObject != null) {
            accessibleObject.setAccessible(true);
        }
        Constructor constructorM124027a = ReflectJvmMapping.m124027a(kFunction);
        if (constructorM124027a != null) {
            constructorM124027a.setAccessible(z14);
        }
    }
}
