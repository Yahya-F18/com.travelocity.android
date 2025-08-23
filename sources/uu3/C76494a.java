package uu3;

import java.lang.annotation.Annotation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.Iterator;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.PrimitiveType;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.builtins.jvm.JavaToKotlinClassMap;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.ReflectAnnotationSource;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.ReflectKotlinClassKt;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.load.kotlin.KotlinJvmBinaryClass;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.name.SpecialNames;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ClassLiteralValue;
import kotlin.reflect.jvm.internal.impl.resolve.jvm.JvmPrimitiveType;
import org.jetbrains.annotations.NotNull;

/* compiled from: ReflectKotlinClass.kt */
/* renamed from: uu3.a */
/* loaded from: classes11.dex */
public final class C76494a {

    /* renamed from: a */
    @NotNull
    public static final C76494a f310272a = new C76494a();

    /* renamed from: a */
    public final ClassLiteralValue m239666a(Class<?> cls) {
        int i14 = 0;
        while (cls.isArray()) {
            i14++;
            cls = cls.getComponentType();
        }
        if (!cls.isPrimitive()) {
            ClassId classIdM125366e = ReflectClassUtilKt.m125366e(cls);
            ClassId classIdM124717m = JavaToKotlinClassMap.f160894a.m124717m(classIdM125366e.m127839a());
            if (classIdM124717m != null) {
                classIdM125366e = classIdM124717m;
            }
            return new ClassLiteralValue(classIdM125366e, i14);
        }
        if (!Intrinsics.m123810e(cls, Void.TYPE)) {
            PrimitiveType primitiveTypeM128931p = JvmPrimitiveType.m128927b(cls.getName()).m128931p();
            Intrinsics.checkNotNullExpressionValue(primitiveTypeM128931p, "getPrimitiveType(...)");
            return i14 > 0 ? new ClassLiteralValue(ClassId.f162852d.m127850c(primitiveTypeM128931p.m124602m()), i14 - 1) : new ClassLiteralValue(ClassId.f162852d.m127850c(primitiveTypeM128931p.m124604q()), i14);
        }
        ClassId.Companion companion = ClassId.f162852d;
        FqName fqNameM127874l = StandardNames.FqNames.f160786f.m127874l();
        Intrinsics.checkNotNullExpressionValue(fqNameM127874l, "toSafe(...)");
        return new ClassLiteralValue(companion.m127850c(fqNameM127874l), i14);
    }

    /* renamed from: b */
    public final void m239667b(@NotNull Class<?> klass, @NotNull KotlinJvmBinaryClass.AnnotationVisitor visitor) {
        Intrinsics.checkNotNullParameter(klass, "klass");
        Intrinsics.checkNotNullParameter(visitor, "visitor");
        Iterator itM123776a = ArrayIteratorKt.m123776a(klass.getDeclaredAnnotations());
        while (itM123776a.hasNext()) {
            Annotation annotation = (Annotation) itM123776a.next();
            Intrinsics.m123812g(annotation);
            m239671f(visitor, annotation);
        }
        visitor.mo124475a();
    }

    /* renamed from: c */
    public final void m239668c(Class<?> cls, KotlinJvmBinaryClass.MemberVisitor memberVisitor) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Iterator itM123776a = ArrayIteratorKt.m123776a(cls.getDeclaredConstructors());
        while (itM123776a.hasNext()) {
            Constructor<?> constructor = (Constructor) itM123776a.next();
            Name name = SpecialNames.f162881j;
            C76495b c76495b = C76495b.f310273a;
            Intrinsics.m123812g(constructor);
            KotlinJvmBinaryClass.MethodAnnotationVisitor methodAnnotationVisitorMo126273a = memberVisitor.mo126273a(name, c76495b.m239675a(constructor));
            if (methodAnnotationVisitorMo126273a != null) {
                Iterator itM123776a2 = ArrayIteratorKt.m123776a(constructor.getDeclaredAnnotations());
                while (itM123776a2.hasNext()) {
                    Annotation annotation = (Annotation) itM123776a2.next();
                    Intrinsics.m123812g(annotation);
                    m239671f(methodAnnotationVisitorMo126273a, annotation);
                }
                Annotation[][] parameterAnnotations = constructor.getParameterAnnotations();
                Intrinsics.m123812g(parameterAnnotations);
                if (!(parameterAnnotations.length == 0)) {
                    int length = constructor.getParameterTypes().length - parameterAnnotations.length;
                    int length2 = parameterAnnotations.length;
                    for (int i14 = 0; i14 < length2; i14++) {
                        Iterator itM123776a3 = ArrayIteratorKt.m123776a(parameterAnnotations[i14]);
                        while (itM123776a3.hasNext()) {
                            Annotation annotation2 = (Annotation) itM123776a3.next();
                            Class<?> clsM123762b = JvmClassMappingKt.m123762b(JvmClassMappingKt.m123761a(annotation2));
                            ClassId classIdM125366e = ReflectClassUtilKt.m125366e(clsM123762b);
                            Intrinsics.m123812g(annotation2);
                            KotlinJvmBinaryClass.AnnotationArgumentVisitor annotationArgumentVisitorMo126275b = methodAnnotationVisitorMo126273a.mo126275b(i14 + length, classIdM125366e, new ReflectAnnotationSource(annotation2));
                            if (annotationArgumentVisitorMo126275b != null) {
                                f310272a.m239673h(annotationArgumentVisitorMo126275b, annotation2, clsM123762b);
                            }
                        }
                    }
                }
                methodAnnotationVisitorMo126273a.mo124475a();
            }
        }
    }

    /* renamed from: d */
    public final void m239669d(Class<?> cls, KotlinJvmBinaryClass.MemberVisitor memberVisitor) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Iterator itM123776a = ArrayIteratorKt.m123776a(cls.getDeclaredFields());
        while (itM123776a.hasNext()) {
            Field field = (Field) itM123776a.next();
            Name nameM127885m = Name.m127885m(field.getName());
            Intrinsics.checkNotNullExpressionValue(nameM127885m, "identifier(...)");
            C76495b c76495b = C76495b.f310273a;
            Intrinsics.m123812g(field);
            KotlinJvmBinaryClass.AnnotationVisitor annotationVisitorMo126274b = memberVisitor.mo126274b(nameM127885m, c76495b.m239676b(field), null);
            if (annotationVisitorMo126274b != null) {
                Iterator itM123776a2 = ArrayIteratorKt.m123776a(field.getDeclaredAnnotations());
                while (itM123776a2.hasNext()) {
                    Annotation annotation = (Annotation) itM123776a2.next();
                    Intrinsics.m123812g(annotation);
                    m239671f(annotationVisitorMo126274b, annotation);
                }
                annotationVisitorMo126274b.mo124475a();
            }
        }
    }

    /* renamed from: e */
    public final void m239670e(Class<?> cls, KotlinJvmBinaryClass.MemberVisitor memberVisitor) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Iterator itM123776a = ArrayIteratorKt.m123776a(cls.getDeclaredMethods());
        while (itM123776a.hasNext()) {
            Method method = (Method) itM123776a.next();
            Name nameM127885m = Name.m127885m(method.getName());
            Intrinsics.checkNotNullExpressionValue(nameM127885m, "identifier(...)");
            C76495b c76495b = C76495b.f310273a;
            Intrinsics.m123812g(method);
            KotlinJvmBinaryClass.MethodAnnotationVisitor methodAnnotationVisitorMo126273a = memberVisitor.mo126273a(nameM127885m, c76495b.m239677c(method));
            if (methodAnnotationVisitorMo126273a != null) {
                Iterator itM123776a2 = ArrayIteratorKt.m123776a(method.getDeclaredAnnotations());
                while (itM123776a2.hasNext()) {
                    Annotation annotation = (Annotation) itM123776a2.next();
                    Intrinsics.m123812g(annotation);
                    m239671f(methodAnnotationVisitorMo126273a, annotation);
                }
                Annotation[][] parameterAnnotations = method.getParameterAnnotations();
                Intrinsics.checkNotNullExpressionValue(parameterAnnotations, "getParameterAnnotations(...)");
                Annotation[][] annotationArr = parameterAnnotations;
                int length = annotationArr.length;
                for (int i14 = 0; i14 < length; i14++) {
                    Iterator itM123776a3 = ArrayIteratorKt.m123776a(annotationArr[i14]);
                    while (itM123776a3.hasNext()) {
                        Annotation annotation2 = (Annotation) itM123776a3.next();
                        Class<?> clsM123762b = JvmClassMappingKt.m123762b(JvmClassMappingKt.m123761a(annotation2));
                        ClassId classIdM125366e = ReflectClassUtilKt.m125366e(clsM123762b);
                        Intrinsics.m123812g(annotation2);
                        KotlinJvmBinaryClass.AnnotationArgumentVisitor annotationArgumentVisitorMo126275b = methodAnnotationVisitorMo126273a.mo126275b(i14, classIdM125366e, new ReflectAnnotationSource(annotation2));
                        if (annotationArgumentVisitorMo126275b != null) {
                            f310272a.m239673h(annotationArgumentVisitorMo126275b, annotation2, clsM123762b);
                        }
                    }
                }
                methodAnnotationVisitorMo126273a.mo124475a();
            }
        }
    }

    /* renamed from: f */
    public final void m239671f(KotlinJvmBinaryClass.AnnotationVisitor annotationVisitor, Annotation annotation) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Class<?> clsM123762b = JvmClassMappingKt.m123762b(JvmClassMappingKt.m123761a(annotation));
        KotlinJvmBinaryClass.AnnotationArgumentVisitor annotationArgumentVisitorMo124476c = annotationVisitor.mo124476c(ReflectClassUtilKt.m125366e(clsM123762b), new ReflectAnnotationSource(annotation));
        if (annotationArgumentVisitorMo124476c != null) {
            f310272a.m239673h(annotationArgumentVisitorMo124476c, annotation, clsM123762b);
        }
    }

    /* renamed from: g */
    public final void m239672g(KotlinJvmBinaryClass.AnnotationArgumentVisitor annotationArgumentVisitor, Name name, Object obj) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Class<?> enclosingClass = obj.getClass();
        if (Intrinsics.m123810e(enclosingClass, Class.class)) {
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type java.lang.Class<*>");
            annotationArgumentVisitor.mo126317d(name, m239666a((Class) obj));
            return;
        }
        if (ReflectKotlinClassKt.f161400a.contains(enclosingClass)) {
            annotationArgumentVisitor.mo126318e(name, obj);
            return;
        }
        if (ReflectClassUtilKt.m125373l(enclosingClass)) {
            if (!enclosingClass.isEnum()) {
                enclosingClass = enclosingClass.getEnclosingClass();
            }
            Intrinsics.m123812g(enclosingClass);
            ClassId classIdM125366e = ReflectClassUtilKt.m125366e(enclosingClass);
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.Enum<*>");
            Name nameM127885m = Name.m127885m(((Enum) obj).name());
            Intrinsics.checkNotNullExpressionValue(nameM127885m, "identifier(...)");
            annotationArgumentVisitor.mo126315b(name, classIdM125366e, nameM127885m);
            return;
        }
        if (Annotation.class.isAssignableFrom(enclosingClass)) {
            Class<?>[] interfaces = enclosingClass.getInterfaces();
            Intrinsics.checkNotNullExpressionValue(interfaces, "getInterfaces(...)");
            Class<?> cls = (Class) ArraysKt___ArraysKt.m123218M0(interfaces);
            Intrinsics.m123812g(cls);
            KotlinJvmBinaryClass.AnnotationArgumentVisitor annotationArgumentVisitorMo126316c = annotationArgumentVisitor.mo126316c(name, ReflectClassUtilKt.m125366e(cls));
            if (annotationArgumentVisitorMo126316c == null) {
                return;
            }
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.Annotation");
            m239673h(annotationArgumentVisitorMo126316c, (Annotation) obj, cls);
            return;
        }
        if (!enclosingClass.isArray()) {
            throw new UnsupportedOperationException("Unsupported annotation argument value (" + enclosingClass + "): " + obj);
        }
        KotlinJvmBinaryClass.AnnotationArrayArgumentVisitor annotationArrayArgumentVisitorMo126319f = annotationArgumentVisitor.mo126319f(name);
        if (annotationArrayArgumentVisitorMo126319f == null) {
            return;
        }
        Class<?> componentType = enclosingClass.getComponentType();
        int i14 = 0;
        if (componentType.isEnum()) {
            Intrinsics.m123812g(componentType);
            ClassId classIdM125366e2 = ReflectClassUtilKt.m125366e(componentType);
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] objArr = (Object[]) obj;
            int length = objArr.length;
            while (i14 < length) {
                Object obj2 = objArr[i14];
                Intrinsics.m123813h(obj2, "null cannot be cast to non-null type kotlin.Enum<*>");
                Name nameM127885m2 = Name.m127885m(((Enum) obj2).name());
                Intrinsics.checkNotNullExpressionValue(nameM127885m2, "identifier(...)");
                annotationArrayArgumentVisitorMo126319f.mo126327d(classIdM125366e2, nameM127885m2);
                i14++;
            }
        } else if (Intrinsics.m123810e(componentType, Class.class)) {
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] objArr2 = (Object[]) obj;
            int length2 = objArr2.length;
            while (i14 < length2) {
                Object obj3 = objArr2[i14];
                Intrinsics.m123813h(obj3, "null cannot be cast to non-null type java.lang.Class<*>");
                annotationArrayArgumentVisitorMo126319f.mo126328e(m239666a((Class) obj3));
                i14++;
            }
        } else if (Annotation.class.isAssignableFrom(componentType)) {
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] objArr3 = (Object[]) obj;
            int length3 = objArr3.length;
            while (i14 < length3) {
                Object obj4 = objArr3[i14];
                Intrinsics.m123812g(componentType);
                KotlinJvmBinaryClass.AnnotationArgumentVisitor annotationArgumentVisitorMo126326c = annotationArrayArgumentVisitorMo126319f.mo126326c(ReflectClassUtilKt.m125366e(componentType));
                if (annotationArgumentVisitorMo126326c != null) {
                    Intrinsics.m123813h(obj4, "null cannot be cast to non-null type kotlin.Annotation");
                    m239673h(annotationArgumentVisitorMo126326c, (Annotation) obj4, componentType);
                }
                i14++;
            }
        } else {
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type kotlin.Array<*>");
            Object[] objArr4 = (Object[]) obj;
            int length4 = objArr4.length;
            while (i14 < length4) {
                annotationArrayArgumentVisitorMo126319f.mo126325b(objArr4[i14]);
                i14++;
            }
        }
        annotationArrayArgumentVisitorMo126319f.mo126324a();
    }

    /* renamed from: h */
    public final void m239673h(KotlinJvmBinaryClass.AnnotationArgumentVisitor annotationArgumentVisitor, Annotation annotation, Class<?> cls) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Iterator itM123776a = ArrayIteratorKt.m123776a(cls.getDeclaredMethods());
        while (itM123776a.hasNext()) {
            Method method = (Method) itM123776a.next();
            try {
                Object objInvoke = method.invoke(annotation, null);
                Intrinsics.m123812g(objInvoke);
                Name nameM127885m = Name.m127885m(method.getName());
                Intrinsics.checkNotNullExpressionValue(nameM127885m, "identifier(...)");
                m239672g(annotationArgumentVisitor, nameM127885m, objInvoke);
            } catch (IllegalAccessException unused) {
            }
        }
        annotationArgumentVisitor.mo126322a();
    }

    /* renamed from: i */
    public final void m239674i(@NotNull Class<?> klass, @NotNull KotlinJvmBinaryClass.MemberVisitor memberVisitor) {
        Intrinsics.checkNotNullParameter(klass, "klass");
        Intrinsics.checkNotNullParameter(memberVisitor, "memberVisitor");
        m239670e(klass, memberVisitor);
        m239668c(klass, memberVisitor);
        m239669d(klass, memberVisitor);
    }
}
