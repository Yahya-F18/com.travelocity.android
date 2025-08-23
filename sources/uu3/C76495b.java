package uu3;

import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Iterator;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReflectKotlinClass.kt */
/* renamed from: uu3.b */
/* loaded from: classes11.dex */
public final class C76495b {

    /* renamed from: a */
    @NotNull
    public static final C76495b f310273a = new C76495b();

    @NotNull
    /* renamed from: a */
    public final String m239675a(@NotNull Constructor<?> constructor) {
        Intrinsics.checkNotNullParameter(constructor, "constructor");
        StringBuilder sb4 = new StringBuilder();
        sb4.append("(");
        Iterator itM123776a = ArrayIteratorKt.m123776a(constructor.getParameterTypes());
        while (itM123776a.hasNext()) {
            Class cls = (Class) itM123776a.next();
            Intrinsics.m123812g(cls);
            sb4.append(ReflectClassUtilKt.m125367f(cls));
        }
        sb4.append(")V");
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    @NotNull
    /* renamed from: b */
    public final String m239676b(@NotNull Field field) {
        Intrinsics.checkNotNullParameter(field, "field");
        Class<?> type = field.getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return ReflectClassUtilKt.m125367f(type);
    }

    @NotNull
    /* renamed from: c */
    public final String m239677c(@NotNull Method method) {
        Intrinsics.checkNotNullParameter(method, "method");
        StringBuilder sb4 = new StringBuilder();
        sb4.append("(");
        Iterator itM123776a = ArrayIteratorKt.m123776a(method.getParameterTypes());
        while (itM123776a.hasNext()) {
            Class cls = (Class) itM123776a.next();
            Intrinsics.m123812g(cls);
            sb4.append(ReflectClassUtilKt.m125367f(cls));
        }
        sb4.append(")");
        Class<?> returnType = method.getReturnType();
        Intrinsics.checkNotNullExpressionValue(returnType, "getReturnType(...)");
        sb4.append(ReflectClassUtilKt.m125367f(returnType));
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
