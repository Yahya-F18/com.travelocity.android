package kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure;

import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;
import java.lang.annotation.Annotation;
import java.lang.reflect.AnnotatedElement;
import java.lang.reflect.Constructor;
import java.lang.reflect.Field;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Member;
import java.lang.reflect.Method;
import java.lang.reflect.Modifier;
import java.lang.reflect.Type;
import java.lang.reflect.TypeVariable;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.SpreadBuilder;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.Visibility;
import kotlin.reflect.jvm.internal.impl.descriptors.java.JavaVisibilities;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotation;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClassifierType;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaRecordComponent;
import kotlin.reflect.jvm.internal.impl.load.java.structure.LightClassOriginKind;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.sequences.Sequence;
import kotlin.sequences.SequencesKt__SequencesKt;
import kotlin.sequences.SequencesKt___SequencesKt;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import vu3.C78418c;
import vu3.C78419d;
import vu3.C78420e;

/* compiled from: ReflectJavaClass.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class ReflectJavaClass extends ReflectJavaElement implements ReflectJavaAnnotationOwner, ReflectJavaModifierListOwner, JavaClass {

    /* renamed from: a */
    @NotNull
    public final Class<?> f161434a;

    /* compiled from: ReflectJavaClass.kt */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass$a */
    public /* synthetic */ class C41171a extends FunctionReference implements Function1<Member, Boolean> {

        /* renamed from: d */
        public static final C41171a f161435d = new C41171a();

        public C41171a() {
            super(1);
        }

        @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
        public final String getName() {
            return "isSynthetic";
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m123839c(Member.class);
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "isSynthetic()Z";
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Member p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            return Boolean.valueOf(p04.isSynthetic());
        }
    }

    /* compiled from: ReflectJavaClass.kt */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass$b */
    public /* synthetic */ class C41172b extends FunctionReference implements Function1<Constructor<?>, ReflectJavaConstructor> {

        /* renamed from: d */
        public static final C41172b f161436d = new C41172b();

        public C41172b() {
            super(1);
        }

        @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
        public final String getName() {
            return "<init>";
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m123839c(ReflectJavaConstructor.class);
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "<init>(Ljava/lang/reflect/Constructor;)V";
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public final ReflectJavaConstructor invoke(Constructor<?> p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            return new ReflectJavaConstructor(p04);
        }
    }

    /* compiled from: ReflectJavaClass.kt */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass$c */
    public /* synthetic */ class C41173c extends FunctionReference implements Function1<Member, Boolean> {

        /* renamed from: d */
        public static final C41173c f161437d = new C41173c();

        public C41173c() {
            super(1);
        }

        @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
        public final String getName() {
            return "isSynthetic";
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m123839c(Member.class);
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "isSynthetic()Z";
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public final Boolean invoke(Member p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            return Boolean.valueOf(p04.isSynthetic());
        }
    }

    /* compiled from: ReflectJavaClass.kt */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass$d */
    public /* synthetic */ class C41174d extends FunctionReference implements Function1<Field, ReflectJavaField> {

        /* renamed from: d */
        public static final C41174d f161438d = new C41174d();

        public C41174d() {
            super(1);
        }

        @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
        public final String getName() {
            return "<init>";
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m123839c(ReflectJavaField.class);
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "<init>(Ljava/lang/reflect/Field;)V";
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public final ReflectJavaField invoke(Field p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            return new ReflectJavaField(p04);
        }
    }

    /* compiled from: ReflectJavaClass.kt */
    /* renamed from: kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaClass$e */
    public /* synthetic */ class C41175e extends FunctionReference implements Function1<Method, ReflectJavaMethod> {

        /* renamed from: d */
        public static final C41175e f161439d = new C41175e();

        public C41175e() {
            super(1);
        }

        @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
        public final String getName() {
            return "<init>";
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m123839c(ReflectJavaMethod.class);
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "<init>(Ljava/lang/reflect/Method;)V";
        }

        @Override // kotlin.jvm.functions.Function1
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public final ReflectJavaMethod invoke(Method p04) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            return new ReflectJavaMethod(p04);
        }
    }

    public ReflectJavaClass(@NotNull Class<?> klass) {
        Intrinsics.checkNotNullParameter(klass, "klass");
        this.f161434a = klass;
    }

    /* renamed from: O */
    public static final boolean m125390O(Class cls) {
        String simpleName = cls.getSimpleName();
        Intrinsics.checkNotNullExpressionValue(simpleName, "getSimpleName(...)");
        return simpleName.length() == 0;
    }

    /* renamed from: P */
    public static final Name m125391P(Class cls) {
        String simpleName = cls.getSimpleName();
        if (!Name.m127886q(simpleName)) {
            simpleName = null;
        }
        if (simpleName != null) {
            return Name.m127885m(simpleName);
        }
        return null;
    }

    /* renamed from: Q */
    public static final boolean m125392Q(ReflectJavaClass reflectJavaClass, Method method) {
        if (method.isSynthetic()) {
            return false;
        }
        if (!reflectJavaClass.mo125399H()) {
            return true;
        }
        Intrinsics.m123812g(method);
        return !reflectJavaClass.m125408a0(method);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass
    @NotNull
    /* renamed from: C */
    public Collection<JavaRecordComponent> mo125396C() {
        Object[] objArrM125351d = Java16SealedRecordLoader.f161411a.m125351d(this.f161434a);
        if (objArrM125351d == null) {
            objArrM125351d = new Object[0];
        }
        ArrayList arrayList = new ArrayList(objArrM125351d.length);
        for (Object obj : objArrM125351d) {
            arrayList.add(new ReflectJavaRecordComponent(obj));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass
    /* renamed from: D */
    public boolean mo125397D() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Boolean boolM125352e = Java16SealedRecordLoader.f161411a.m125352e(this.f161434a);
        if (boolM125352e != null) {
            return boolM125352e.booleanValue();
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass
    /* renamed from: E */
    public boolean mo125398E() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass
    /* renamed from: H */
    public boolean mo125399H() {
        return this.f161434a.isEnum();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass
    /* renamed from: I */
    public boolean mo125400I() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Boolean boolM125353f = Java16SealedRecordLoader.f161411a.m125353f(this.f161434a);
        if (boolM125353f != null) {
            return boolM125353f.booleanValue();
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass
    /* renamed from: L */
    public boolean mo125401L() {
        return this.f161434a.isInterface();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass
    @NotNull
    /* renamed from: U, reason: merged with bridge method [inline-methods] */
    public List<ReflectJavaConstructor> mo125415p() throws SecurityException {
        Constructor<?>[] declaredConstructors = this.f161434a.getDeclaredConstructors();
        Intrinsics.checkNotNullExpressionValue(declaredConstructors, "getDeclaredConstructors(...)");
        return SequencesKt___SequencesKt.m130130J(SequencesKt___SequencesKt.m130121A(SequencesKt___SequencesKt.m130139s(ArraysKt___ArraysKt.m123211J(declaredConstructors), C41171a.f161435d), C41172b.f161436d));
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaAnnotationOwner
    @NotNull
    /* renamed from: V, reason: merged with bridge method [inline-methods] */
    public Class<?> getElement() {
        return this.f161434a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass
    @NotNull
    /* renamed from: W, reason: merged with bridge method [inline-methods] */
    public List<ReflectJavaField> mo125409d() {
        Field[] declaredFields = this.f161434a.getDeclaredFields();
        Intrinsics.checkNotNullExpressionValue(declaredFields, "getDeclaredFields(...)");
        return SequencesKt___SequencesKt.m130130J(SequencesKt___SequencesKt.m130121A(SequencesKt___SequencesKt.m130139s(ArraysKt___ArraysKt.m123211J(declaredFields), C41173c.f161437d), C41174d.f161438d));
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass
    @NotNull
    /* renamed from: X, reason: merged with bridge method [inline-methods] */
    public List<Name> mo125416s() {
        Class<?>[] declaredClasses = this.f161434a.getDeclaredClasses();
        Intrinsics.checkNotNullExpressionValue(declaredClasses, "getDeclaredClasses(...)");
        return SequencesKt___SequencesKt.m130130J(SequencesKt___SequencesKt.m130122B(SequencesKt___SequencesKt.m130139s(ArraysKt___ArraysKt.m123211J(declaredClasses), C78418c.f321206d), C78419d.f321207d));
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass
    @NotNull
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public List<ReflectJavaMethod> mo125417t() throws SecurityException {
        Method[] declaredMethods = this.f161434a.getDeclaredMethods();
        Intrinsics.checkNotNullExpressionValue(declaredMethods, "getDeclaredMethods(...)");
        return SequencesKt___SequencesKt.m130130J(SequencesKt___SequencesKt.m130121A(SequencesKt___SequencesKt.m130138r(ArraysKt___ArraysKt.m123211J(declaredMethods), new C78420e(this)), C41175e.f161439d));
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass
    /* renamed from: Z, reason: merged with bridge method [inline-methods] */
    public ReflectJavaClass mo125413k() {
        Class<?> declaringClass = this.f161434a.getDeclaringClass();
        if (declaringClass != null) {
            return new ReflectJavaClass(declaringClass);
        }
        return null;
    }

    /* renamed from: a0 */
    public final boolean m125408a0(Method method) {
        String name = method.getName();
        if (Intrinsics.m123810e(name, "values")) {
            Class<?>[] parameterTypes = method.getParameterTypes();
            Intrinsics.checkNotNullExpressionValue(parameterTypes, "getParameterTypes(...)");
            return parameterTypes.length == 0;
        }
        if (Intrinsics.m123810e(name, "valueOf")) {
            return Arrays.equals(method.getParameterTypes(), new Class[]{String.class});
        }
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner
    /* renamed from: c */
    public /* bridge */ /* synthetic */ JavaAnnotation mo125382c(FqName fqName) {
        return mo125382c(fqName);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass
    @NotNull
    /* renamed from: e */
    public FqName mo125410e() {
        return ReflectClassUtilKt.m125366e(this.f161434a).m127839a();
    }

    public boolean equals(Object obj) {
        return (obj instanceof ReflectJavaClass) && Intrinsics.m123810e(this.f161434a, ((ReflectJavaClass) obj).f161434a);
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass
    @NotNull
    /* renamed from: f */
    public Collection<JavaClassifierType> mo125411f() {
        Class cls;
        cls = Object.class;
        if (Intrinsics.m123810e(this.f161434a, cls)) {
            return C41063f.m123527n();
        }
        SpreadBuilder spreadBuilder = new SpreadBuilder(2);
        Object genericSuperclass = this.f161434a.getGenericSuperclass();
        spreadBuilder.m123868a(genericSuperclass != null ? genericSuperclass : Object.class);
        spreadBuilder.m123869b(this.f161434a.getGenericInterfaces());
        List listM123530q = C41063f.m123530q(spreadBuilder.m123871d(new Type[spreadBuilder.m123870c()]));
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM123530q, 10));
        Iterator it = listM123530q.iterator();
        while (it.hasNext()) {
            arrayList.add(new ReflectJavaClassifierType((Type) it.next()));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner
    public /* bridge */ /* synthetic */ Collection getAnnotations() {
        return getAnnotations();
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaModifierListOwner
    public int getModifiers() {
        return this.f161434a.getModifiers();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaNamedElement
    @NotNull
    public Name getName() {
        if (!this.f161434a.isAnonymousClass()) {
            Name nameM127885m = Name.m127885m(this.f161434a.getSimpleName());
            Intrinsics.m123812g(nameM127885m);
            return nameM127885m;
        }
        String name = this.f161434a.getName();
        Intrinsics.checkNotNullExpressionValue(name, "getName(...)");
        Name nameM127885m2 = Name.m127885m(StringsKt.m130330i1(name, TypeaheadConstants.DOT_VALUE, null, 2, null));
        Intrinsics.m123812g(nameM127885m2);
        return nameM127885m2;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaTypeParameterListOwner
    @NotNull
    public List<ReflectJavaTypeParameter> getTypeParameters() {
        TypeVariable<Class<?>>[] typeParameters = this.f161434a.getTypeParameters();
        Intrinsics.checkNotNullExpressionValue(typeParameters, "getTypeParameters(...)");
        ArrayList arrayList = new ArrayList(typeParameters.length);
        for (TypeVariable<Class<?>> typeVariable : typeParameters) {
            arrayList.add(new ReflectJavaTypeParameter(typeVariable));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaModifierListOwner
    @NotNull
    public Visibility getVisibility() {
        int modifiers = getModifiers();
        return Modifier.isPublic(modifiers) ? Visibilities.Public.f161045c : Modifier.isPrivate(modifiers) ? Visibilities.Private.f161042c : Modifier.isProtected(modifiers) ? Modifier.isStatic(modifiers) ? JavaVisibilities.ProtectedStaticVisibility.f161389c : JavaVisibilities.ProtectedAndPackage.f161388c : JavaVisibilities.PackageVisibility.f161387c;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaModifierListOwner
    /* renamed from: h */
    public boolean mo125412h() {
        return Modifier.isStatic(getModifiers());
    }

    public int hashCode() {
        return this.f161434a.hashCode();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaModifierListOwner
    public boolean isAbstract() {
        return Modifier.isAbstract(getModifiers());
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaModifierListOwner
    public boolean isFinal() {
        return Modifier.isFinal(getModifiers());
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass
    /* renamed from: m */
    public boolean mo125414m() {
        return this.f161434a.isAnnotation();
    }

    @NotNull
    public String toString() {
        return ReflectJavaClass.class.getName() + ": " + this.f161434a;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass
    @NotNull
    /* renamed from: u */
    public Sequence<JavaClassifierType> mo125418u() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        Class<?>[] clsArrM125350c = Java16SealedRecordLoader.f161411a.m125350c(this.f161434a);
        if (clsArrM125350c != null) {
            ArrayList arrayList = new ArrayList(clsArrM125350c.length);
            for (Class<?> cls : clsArrM125350c) {
                arrayList.add(new ReflectJavaClassifierType(cls));
            }
            Sequence<JavaClassifierType> sequenceH0 = CollectionsKt.m123333h0(arrayList);
            if (sequenceH0 != null) {
                return sequenceH0;
            }
        }
        return SequencesKt__SequencesKt.m130111e();
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner
    /* renamed from: v */
    public boolean mo125389v() {
        return false;
    }

    @Override // kotlin.reflect.jvm.internal.impl.load.java.structure.JavaClass
    /* renamed from: z */
    public LightClassOriginKind mo125419z() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaAnnotationOwner, kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner
    /* renamed from: c */
    public ReflectJavaAnnotation mo125382c(FqName fqName) {
        Annotation[] declaredAnnotations;
        Intrinsics.checkNotNullParameter(fqName, "fqName");
        AnnotatedElement element = getElement();
        if (element == null || (declaredAnnotations = element.getDeclaredAnnotations()) == null) {
            return null;
        }
        return ReflectJavaAnnotationOwnerKt.m125383a(declaredAnnotations, fqName);
    }

    @Override // kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectJavaAnnotationOwner, kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationOwner
    @NotNull
    public List<ReflectJavaAnnotation> getAnnotations() {
        Annotation[] declaredAnnotations;
        List<ReflectJavaAnnotation> listM125384b;
        AnnotatedElement element = getElement();
        return (element == null || (declaredAnnotations = element.getDeclaredAnnotations()) == null || (listM125384b = ReflectJavaAnnotationOwnerKt.m125384b(declaredAnnotations)) == null) ? C41063f.m123527n() : listM125384b;
    }
}
