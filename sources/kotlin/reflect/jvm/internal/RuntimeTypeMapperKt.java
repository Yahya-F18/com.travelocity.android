package kotlin.reflect.jvm.internal;

import java.lang.reflect.Method;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import nu3.C56265z1;

/* compiled from: RuntimeTypeMapper.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\"\u0018\u0010\u0004\u001a\u00020\u0001*\u00020\u00008BX\u0082\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m122960d2 = {"Ljava/lang/reflect/Method;", "", "d", "(Ljava/lang/reflect/Method;)Ljava/lang/String;", "signature", "kotlin-reflection"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public final class RuntimeTypeMapperKt {
    /* renamed from: a */
    public static final CharSequence m124380a(Class cls) {
        Intrinsics.m123812g(cls);
        return ReflectClassUtilKt.m125367f(cls);
    }

    /* renamed from: d */
    public static final String m124383d(Method method) {
        StringBuilder sb4 = new StringBuilder();
        sb4.append(method.getName());
        Class<?>[] parameterTypes = method.getParameterTypes();
        Intrinsics.checkNotNullExpressionValue(parameterTypes, "getParameterTypes(...)");
        sb4.append(ArraysKt___ArraysKt.m123285w0(parameterTypes, "", "(", ")", 0, null, C56265z1.f223143d, 24, null));
        Class<?> returnType = method.getReturnType();
        Intrinsics.checkNotNullExpressionValue(returnType, "getReturnType(...)");
        sb4.append(ReflectClassUtilKt.m125367f(returnType));
        return sb4.toString();
    }
}
