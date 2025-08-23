package zu3;

import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaStaticClassScope;
import kotlin.reflect.jvm.internal.impl.utils.DFS;

/* renamed from: zu3.n0 */
/* loaded from: classes11.dex */
public class C88614n0 implements DFS.Neighbors {

    /* renamed from: a */
    public static final C88614n0 f366623a = new C88614n0();

    @Override // kotlin.reflect.jvm.internal.impl.utils.DFS.Neighbors
    /* renamed from: a */
    public Iterable mo114662a(Object obj) {
        return LazyJavaStaticClassScope.m126006q0((ClassDescriptor) obj);
    }
}
