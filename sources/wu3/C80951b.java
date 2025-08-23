package wu3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SimpleFunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.BuiltinMethodsWithDifferentJvmName;

/* renamed from: wu3.b */
/* loaded from: classes11.dex */
public class C80951b implements Function1 {

    /* renamed from: d */
    public final SimpleFunctionDescriptor f334412d;

    public C80951b(SimpleFunctionDescriptor simpleFunctionDescriptor) {
        this.f334412d = simpleFunctionDescriptor;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return Boolean.valueOf(BuiltinMethodsWithDifferentJvmName.m125503l(this.f334412d, (CallableMemberDescriptor) obj));
    }
}
