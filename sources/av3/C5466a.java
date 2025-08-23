package av3;

import kotlin.jvm.functions.Function0;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeAttributes;
import kotlin.reflect.jvm.internal.impl.load.java.lazy.types.JavaTypeResolver;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifierType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;

/* renamed from: av3.a */
/* loaded from: classes11.dex */
public class C5466a implements Function0 {

    /* renamed from: d */
    public final JavaTypeResolver f29382d;

    /* renamed from: e */
    public final TypeParameterDescriptor f29383e;

    /* renamed from: f */
    public final JavaTypeAttributes f29384f;

    /* renamed from: g */
    public final TypeConstructor f29385g;

    /* renamed from: h */
    public final JavaClassifierType f29386h;

    public C5466a(JavaTypeResolver javaTypeResolver, TypeParameterDescriptor typeParameterDescriptor, JavaTypeAttributes javaTypeAttributes, TypeConstructor typeConstructor, JavaClassifierType javaClassifierType) {
        this.f29382d = javaTypeResolver;
        this.f29383e = typeParameterDescriptor;
        this.f29384f = javaTypeAttributes;
        this.f29385g = typeConstructor;
        this.f29386h = javaClassifierType;
    }

    @Override // kotlin.jvm.functions.Function0
    public Object invoke() {
        return JavaTypeResolver.m126033e(this.f29382d, this.f29383e, this.f29384f, this.f29385g, this.f29386h);
    }
}
