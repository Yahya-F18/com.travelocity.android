package kotlin.reflect.jvm.internal.impl.load.java;

import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaPackage;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* loaded from: classes11.dex */
public /* synthetic */ class JavaClassFinder$$Util {
    /* renamed from: a */
    public static /* synthetic */ JavaPackage m125541a(JavaClassFinder javaClassFinder, FqName fqName, boolean z14, int i14, Object obj) {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: findPackage");
        }
        if ((i14 & 2) != 0) {
            z14 = true;
        }
        return javaClassFinder.mo125317c(fqName, z14);
    }
}
