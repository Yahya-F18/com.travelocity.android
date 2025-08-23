package kotlin.reflect.jvm.internal;

import java.util.Collections;
import java.util.List;
import kotlin.jvm.internal.CallableReference;
import kotlin.jvm.internal.ClassBasedDeclarationContainer;
import kotlin.jvm.internal.FunctionBase;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Lambda;
import kotlin.jvm.internal.MutablePropertyReference0;
import kotlin.jvm.internal.MutablePropertyReference1;
import kotlin.jvm.internal.MutablePropertyReference2;
import kotlin.jvm.internal.PropertyReference0;
import kotlin.jvm.internal.PropertyReference1;
import kotlin.jvm.internal.PropertyReference2;
import kotlin.jvm.internal.ReflectionFactory;
import kotlin.reflect.KClass;
import kotlin.reflect.KClassifier;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KFunction;
import kotlin.reflect.KMutableProperty0;
import kotlin.reflect.KMutableProperty1;
import kotlin.reflect.KMutableProperty2;
import kotlin.reflect.KProperty0;
import kotlin.reflect.KProperty1;
import kotlin.reflect.KProperty2;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.full.KClassifiers;
import kotlin.reflect.jvm.ReflectLambdaKt;

/* loaded from: classes11.dex */
public class ReflectionFactoryImpl extends ReflectionFactory {
    /* renamed from: o */
    public static KDeclarationContainerImpl m124360o(CallableReference callableReference) {
        KDeclarationContainer owner = callableReference.getOwner();
        return owner instanceof KDeclarationContainerImpl ? (KDeclarationContainerImpl) owner : EmptyContainerForLocal.f160460g;
    }

    @Override // kotlin.jvm.internal.ReflectionFactory
    /* renamed from: a */
    public KClass mo123854a(Class cls) {
        return new KClassImpl(cls);
    }

    @Override // kotlin.jvm.internal.ReflectionFactory
    /* renamed from: b */
    public KFunction mo123855b(FunctionReference functionReference) {
        return new KFunctionImpl(m124360o(functionReference), functionReference.getName(), functionReference.getSignature(), functionReference.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.ReflectionFactory
    /* renamed from: c */
    public KClass mo123856c(Class cls) {
        return CachesKt.m124049m(cls);
    }

    @Override // kotlin.jvm.internal.ReflectionFactory
    /* renamed from: d */
    public KDeclarationContainer mo123857d(Class cls, String str) {
        return CachesKt.m124050n(cls);
    }

    @Override // kotlin.jvm.internal.ReflectionFactory
    /* renamed from: e */
    public KType mo123858e(KType kType) {
        return TypeOfImplKt.m124384a(kType);
    }

    @Override // kotlin.jvm.internal.ReflectionFactory
    /* renamed from: f */
    public KMutableProperty0 mo123859f(MutablePropertyReference0 mutablePropertyReference0) {
        return new KMutableProperty0Impl(m124360o(mutablePropertyReference0), mutablePropertyReference0.getName(), mutablePropertyReference0.getSignature(), mutablePropertyReference0.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.ReflectionFactory
    /* renamed from: g */
    public KMutableProperty1 mo123860g(MutablePropertyReference1 mutablePropertyReference1) {
        return new KMutableProperty1Impl(m124360o(mutablePropertyReference1), mutablePropertyReference1.getName(), mutablePropertyReference1.getSignature(), mutablePropertyReference1.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.ReflectionFactory
    /* renamed from: h */
    public KMutableProperty2 mo123861h(MutablePropertyReference2 mutablePropertyReference2) {
        return new KMutableProperty2Impl(m124360o(mutablePropertyReference2), mutablePropertyReference2.getName(), mutablePropertyReference2.getSignature());
    }

    @Override // kotlin.jvm.internal.ReflectionFactory
    /* renamed from: i */
    public KProperty0 mo123862i(PropertyReference0 propertyReference0) {
        return new KProperty0Impl(m124360o(propertyReference0), propertyReference0.getName(), propertyReference0.getSignature(), propertyReference0.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.ReflectionFactory
    /* renamed from: j */
    public KProperty1 mo123863j(PropertyReference1 propertyReference1) {
        return new KProperty1Impl(m124360o(propertyReference1), propertyReference1.getName(), propertyReference1.getSignature(), propertyReference1.getBoundReceiver());
    }

    @Override // kotlin.jvm.internal.ReflectionFactory
    /* renamed from: k */
    public KProperty2 mo123864k(PropertyReference2 propertyReference2) {
        return new KProperty2Impl(m124360o(propertyReference2), propertyReference2.getName(), propertyReference2.getSignature());
    }

    @Override // kotlin.jvm.internal.ReflectionFactory
    /* renamed from: l */
    public String mo123865l(FunctionBase functionBase) {
        KFunctionImpl kFunctionImplM124388c;
        KFunction kFunctionM124033a = ReflectLambdaKt.m124033a(functionBase);
        return (kFunctionM124033a == null || (kFunctionImplM124388c = UtilKt.m124388c(kFunctionM124033a)) == null) ? super.mo123865l(functionBase) : ReflectionObjectRenderer.f160591a.m124369h(kFunctionImplM124388c.mo124318h0());
    }

    @Override // kotlin.jvm.internal.ReflectionFactory
    /* renamed from: m */
    public String mo123866m(Lambda lambda) {
        return mo123865l(lambda);
    }

    @Override // kotlin.jvm.internal.ReflectionFactory
    /* renamed from: n */
    public KType mo123867n(KClassifier kClassifier, List<KTypeProjection> list, boolean z14) {
        return kClassifier instanceof ClassBasedDeclarationContainer ? CachesKt.m124047k(((ClassBasedDeclarationContainer) kClassifier).mo123786b(), list, z14) : KClassifiers.m124022b(kClassifier, list, z14, Collections.EMPTY_LIST);
    }
}
