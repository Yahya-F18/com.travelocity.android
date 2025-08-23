package kotlin.reflect.jvm.internal.impl.descriptors.runtime.components;

import java.util.Set;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaPackage;
import kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.text.C41405k;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReflectJavaClassFinder.kt */
/* loaded from: classes11.dex */
public final class ReflectJavaClassFinder implements JavaClassFinder {

    /* renamed from: a */
    @NotNull
    public final ClassLoader f161394a;

    public ReflectJavaClassFinder(@NotNull ClassLoader classLoader) {
        Intrinsics.checkNotNullParameter(classLoader, "classLoader");
        this.f161394a = classLoader;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder
    /* renamed from: a */
    public Set<String> mo125315a(@NotNull FqName packageFqName) {
        Intrinsics.checkNotNullParameter(packageFqName, "packageFqName");
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder
    /* renamed from: b */
    public JavaClass mo125316b(@NotNull JavaClassFinder.Request request) {
        Intrinsics.checkNotNullParameter(request, "request");
        ClassId classIdM125542a = request.m125542a();
        FqName fqNameM127843f = classIdM125542a.m127843f();
        String strM127853b = classIdM125542a.m127844g().m127853b();
        Intrinsics.checkNotNullExpressionValue(strM127853b, "asString(...)");
        String strM130406I = C41405k.m130406I(strM127853b, '.', '$', false, 4, null);
        if (!fqNameM127843f.m127855d()) {
            strM130406I = fqNameM127843f.m127853b() + '.' + strM130406I;
        }
        Class<?> clsM125318a = ReflectJavaClassFinderKt.m125318a(this.f161394a, strM130406I);
        if (clsM125318a != null) {
            return new ReflectJavaClass(clsM125318a);
        }
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.JavaClassFinder
    /* renamed from: c */
    public JavaPackage mo125317c(@NotNull FqName fqName, boolean z14) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return new ReflectJavaPackage(fqName);
    }
}
