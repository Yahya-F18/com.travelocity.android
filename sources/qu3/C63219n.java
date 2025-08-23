package qu3;

import kotlin.reflect.jvm.internal.impl.builtins.jvm.JvmBuiltInsCustomizer;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.utils.DFS;

/* renamed from: qu3.n */
/* loaded from: classes11.dex */
public class C63219n implements DFS.Neighbors {

    /* renamed from: a */
    public final JvmBuiltInsCustomizer f252073a;

    public C63219n(JvmBuiltInsCustomizer jvmBuiltInsCustomizer) {
        this.f252073a = jvmBuiltInsCustomizer;
    }

    @Override // kotlin.reflect.jvm.internal.impl.utils.DFS.Neighbors
    /* renamed from: a */
    public Iterable mo114662a(Object obj) {
        return JvmBuiltInsCustomizer.m124752B(this.f252073a, (ClassDescriptor) obj);
    }
}
