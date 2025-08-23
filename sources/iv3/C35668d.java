package iv3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.constants.TypedArrayValue;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;

/* renamed from: iv3.d */
/* loaded from: classes11.dex */
public class C35668d implements Function1 {

    /* renamed from: d */
    public final KotlinType f136567d;

    public C35668d(KotlinType kotlinType) {
        this.f136567d = kotlinType;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return TypedArrayValue.m128861c(this.f136567d, (ModuleDescriptor) obj);
    }
}
