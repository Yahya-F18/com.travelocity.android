package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifier;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifierType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaType;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReflectJavaClassifierType.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class ReflectJavaClassifierType extends ReflectJavaType implements JavaClassifierType {

    /* renamed from: b */
    @NotNull
    public final Type f161441b;

    /* renamed from: c */
    @NotNull
    public final JavaClassifier f161442c;

    public ReflectJavaClassifierType(@NotNull Type reflectType) {
        JavaClassifier reflectJavaClass;
        Intrinsics.checkNotNullParameter(reflectType, "reflectType");
        this.f161441b = reflectType;
        Type typeMo125386O = mo125386O();
        if (typeMo125386O instanceof Class) {
            reflectJavaClass = new ReflectJavaClass((Class) typeMo125386O);
        } else if (typeMo125386O instanceof TypeVariable) {
            reflectJavaClass = new ReflectJavaTypeParameter((TypeVariable) typeMo125386O);
        } else {
            if (!(typeMo125386O instanceof ParameterizedType)) {
                throw new IllegalStateException("Not a classifier type (" + typeMo125386O.getClass() + "): " + typeMo125386O);
            }
            Type rawType = ((ParameterizedType) typeMo125386O).getRawType();
            Intrinsics.m123813h(rawType, "null cannot be cast to non-null type java.lang.Class<*>");
            reflectJavaClass = new ReflectJavaClass((Class) rawType);
        }
        this.f161442c = reflectJavaClass;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifierType
    /* renamed from: F */
    public boolean mo125426F() {
        Type typeMo125386O = mo125386O();
        if (typeMo125386O instanceof Class) {
            TypeVariable[] typeParameters = ((Class) typeMo125386O).getTypeParameters();
            Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
            if (!(typeParameters.length == 0)) {
                return true;
            }
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaType
    @NotNull
    /* renamed from: O */
    public Type mo125386O() {
        return this.f161441b;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaType, kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner
    /* renamed from: c */
    public JavaAnnotation mo125382c(@NotNull FqName fqName) {
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifierType
    @NotNull
    /* renamed from: g */
    public JavaClassifier mo125427g() {
        return this.f161442c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner
    @NotNull
    public Collection<JavaAnnotation> getAnnotations() {
        return C41063f.m123527n();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifierType
    @NotNull
    /* renamed from: r */
    public List<JavaType> mo125428r() {
        List<Type> listM125369h = ReflectClassUtilKt.m125369h(mo125386O());
        ReflectJavaType.Factory factory = ReflectJavaType.f161453a;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM125369h, 10));
        Iterator<T> it = listM125369h.iterator();
        while (it.hasNext()) {
            arrayList.add(factory.m125453a((Type) it.next()));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner
    /* renamed from: v */
    public boolean mo125389v() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifierType
    @NotNull
    /* renamed from: w */
    public String mo125429w() {
        return mo125386O().toString();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifierType
    @NotNull
    /* renamed from: y */
    public String mo125430y() {
        throw new UnsupportedOperationException("Type not found: " + mo125386O());
    }
}
