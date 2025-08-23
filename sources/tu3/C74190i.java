package tu3;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.TypeAliasConstructorDescriptorImpl;

/* renamed from: tu3.i */
/* loaded from: classes11.dex */
public class C74190i implements Function0 {

    /* renamed from: d */
    public final TypeAliasConstructorDescriptorImpl f299785d;

    /* renamed from: e */
    public final ClassConstructorDescriptor f299786e;

    public C74190i(TypeAliasConstructorDescriptorImpl typeAliasConstructorDescriptorImpl, ClassConstructorDescriptor classConstructorDescriptor) {
        this.f299785d = typeAliasConstructorDescriptorImpl;
        this.f299786e = classConstructorDescriptor;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return TypeAliasConstructorDescriptorImpl.m125280r1(this.f299785d, this.f299786e);
    }
}
