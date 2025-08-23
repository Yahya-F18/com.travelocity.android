package zu3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.descriptors.LazyJavaStaticClassScope;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;

/* renamed from: zu3.m0 */
/* loaded from: classes11.dex */
public class C88612m0 implements Function1 {

    /* renamed from: d */
    public final Name f366620d;

    public C88612m0(Name name) {
        this.f366620d = name;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return LazyJavaStaticClassScope.m126004n0(this.f366620d, (MemberScope) obj);
    }
}
