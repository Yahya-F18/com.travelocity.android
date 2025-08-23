package tu3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ModuleDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.FqName;

/* renamed from: tu3.g */
/* loaded from: classes11.dex */
public class C74188g implements Function1 {

    /* renamed from: d */
    public final ModuleDescriptorImpl f299783d;

    public C74188g(ModuleDescriptorImpl moduleDescriptorImpl) {
        this.f299783d = moduleDescriptorImpl;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return ModuleDescriptorImpl.m125193S0(this.f299783d, (FqName) obj);
    }
}
