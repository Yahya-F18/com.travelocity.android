package av3;

import kotlin.jvm.functions.Function1;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeAttributes;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.RawSubstitution;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.checker.KotlinTypeRefiner;

/* renamed from: av3.b */
/* loaded from: classes11.dex */
public class C5467b implements Function1 {

    /* renamed from: d */
    public final ClassDescriptor f29387d;

    /* renamed from: e */
    public final RawSubstitution f29388e;

    /* renamed from: f */
    public final SimpleType f29389f;

    /* renamed from: g */
    public final JavaTypeAttributes f29390g;

    public C5467b(ClassDescriptor classDescriptor, RawSubstitution rawSubstitution, SimpleType simpleType, JavaTypeAttributes javaTypeAttributes) {
        this.f29387d = classDescriptor;
        this.f29388e = rawSubstitution;
        this.f29389f = simpleType;
        this.f29390g = javaTypeAttributes;
    }

    @Override // kotlin.jvm.functions.Function1
    public Object invoke(Object obj) {
        return RawSubstitution.m126052k(this.f29387d, this.f29388e, this.f29389f, this.f29390g, (KotlinTypeRefiner) obj);
    }
}
