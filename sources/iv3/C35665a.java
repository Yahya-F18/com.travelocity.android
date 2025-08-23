package iv3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValueFactory;

/* renamed from: iv3.a */
/* loaded from: classes11.dex */
public class C35665a implements Function1 {

    /* renamed from: d */
    public final PrimitiveType f136564d;

    public C35665a(PrimitiveType primitiveType) {
        this.f136564d = primitiveType;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return ConstantValueFactory.m128821d(this.f136564d, (ModuleDescriptor) obj);
    }
}
