package kotlin.reflect.jvm.internal.impl.resolve.constants;

import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.C41062e;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeKt;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeProjectionImpl;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: constantValues.kt */
/* loaded from: classes11.dex */
public final class KClassValue extends ConstantValue<Value> {

    /* renamed from: b */
    @NotNull
    public static final Companion f163342b = new Companion(null);

    /* compiled from: constantValues.kt */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final ConstantValue<?> m128851a(@NotNull KotlinType argumentType) {
            Intrinsics.checkNotNullParameter(argumentType, "argumentType");
            if (KotlinTypeKt.m129553a(argumentType)) {
                return null;
            }
            int i14 = 0;
            KotlinType type = argumentType;
            while (KotlinBuiltIns.m124522c0(type)) {
                type = ((TypeProjection) CollectionsKt.m123324a1(type.mo128790K0())).getType();
                i14++;
            }
            ClassifierDescriptor classifierDescriptorMo124677c = type.mo128792M0().mo124677c();
            if (classifierDescriptorMo124677c instanceof ClassDescriptor) {
                ClassId classIdM128884n = DescriptorUtilsKt.m128884n(classifierDescriptorMo124677c);
                return classIdM128884n == null ? new KClassValue(new Value.LocalClass(argumentType)) : new KClassValue(classIdM128884n, i14);
            }
            if (!(classifierDescriptorMo124677c instanceof TypeParameterDescriptor)) {
                return null;
            }
            ClassId.Companion companion = ClassId.f162852d;
            FqName fqNameM127874l = StandardNames.FqNames.f160778b.m127874l();
            Intrinsics.checkNotNullExpressionValue(fqNameM127874l, "toSafe(...)");
            return new KClassValue(companion.m127850c(fqNameM127874l), 0);
        }

        private Companion() {
        }
    }

    /* compiled from: constantValues.kt */
    public static abstract class Value {

        /* compiled from: constantValues.kt */
        public static final class LocalClass extends Value {

            /* renamed from: a */
            @NotNull
            public final KotlinType f163343a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public LocalClass(@NotNull KotlinType type) {
                super(null);
                Intrinsics.checkNotNullParameter(type, "type");
                this.f163343a = type;
            }

            @NotNull
            /* renamed from: a */
            public final KotlinType m128852a() {
                return this.f163343a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof LocalClass) && Intrinsics.m123810e(this.f163343a, ((LocalClass) obj).f163343a);
            }

            public int hashCode() {
                return this.f163343a.hashCode();
            }

            @NotNull
            public String toString() {
                return "LocalClass(type=" + this.f163343a + ')';
            }
        }

        /* compiled from: constantValues.kt */
        public static final class NormalClass extends Value {

            /* renamed from: a */
            @NotNull
            public final ClassLiteralValue f163344a;

            /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
            public NormalClass(@NotNull ClassLiteralValue value) {
                super(null);
                Intrinsics.checkNotNullParameter(value, "value");
                this.f163344a = value;
            }

            /* renamed from: a */
            public final int m128853a() {
                return this.f163344a.m128817c();
            }

            @NotNull
            /* renamed from: b */
            public final ClassId m128854b() {
                return this.f163344a.m128818d();
            }

            @NotNull
            /* renamed from: c */
            public final ClassLiteralValue m128855c() {
                return this.f163344a;
            }

            public boolean equals(Object obj) {
                if (this == obj) {
                    return true;
                }
                return (obj instanceof NormalClass) && Intrinsics.m123810e(this.f163344a, ((NormalClass) obj).f163344a);
            }

            public int hashCode() {
                return this.f163344a.hashCode();
            }

            @NotNull
            public String toString() {
                return "NormalClass(value=" + this.f163344a + ')';
            }
        }

        public /* synthetic */ Value(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        private Value() {
        }
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public KClassValue(@NotNull Value value) {
        super(value);
        Intrinsics.checkNotNullParameter(value, "value");
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue
    @NotNull
    /* renamed from: a */
    public KotlinType mo128809a(@NotNull ModuleDescriptor module) {
        Intrinsics.checkNotNullParameter(module, "module");
        TypeAttributes typeAttributesM129618j = TypeAttributes.f163804e.m129618j();
        ClassDescriptor classDescriptorM124551E = module.mo124917q().m124551E();
        Intrinsics.checkNotNullExpressionValue(classDescriptorM124551E, "getKClass(...)");
        return KotlinTypeFactory.m129538h(typeAttributesM129618j, classDescriptorM124551E, C41062e.m123518e(new TypeProjectionImpl(m128850c(module))));
    }

    @NotNull
    /* renamed from: c */
    public final KotlinType m128850c(@NotNull ModuleDescriptor module) {
        Intrinsics.checkNotNullParameter(module, "module");
        Value valueMo128819b = mo128819b();
        if (valueMo128819b instanceof Value.LocalClass) {
            return ((Value.LocalClass) mo128819b()).m128852a();
        }
        if (!(valueMo128819b instanceof Value.NormalClass)) {
            throw new NoWhenBranchMatchedException();
        }
        ClassLiteralValue classLiteralValueM128855c = ((Value.NormalClass) mo128819b()).m128855c();
        ClassId classIdM128815a = classLiteralValueM128855c.m128815a();
        int iM128816b = classLiteralValueM128855c.m128816b();
        ClassDescriptor classDescriptorM124876b = FindClassInModuleKt.m124876b(module, classIdM128815a);
        if (classDescriptorM124876b == null) {
            return ErrorUtils.m129899d(ErrorTypeKind.f164016k, classIdM128815a.toString(), String.valueOf(iM128816b));
        }
        SimpleType simpleTypeMo124825t = classDescriptorM124876b.mo124825t();
        Intrinsics.checkNotNullExpressionValue(simpleTypeMo124825t, "getDefaultType(...)");
        KotlinType kotlinTypeM129925D = TypeUtilsKt.m129925D(simpleTypeMo124825t);
        for (int i14 = 0; i14 < iM128816b; i14++) {
            kotlinTypeM129925D = module.mo124917q().m124577l(Variance.f163859h, kotlinTypeM129925D);
        }
        return kotlinTypeM129925D;
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KClassValue(@NotNull ClassLiteralValue value) {
        this(new Value.NormalClass(value));
        Intrinsics.checkNotNullParameter(value, "value");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public KClassValue(@NotNull ClassId classId, int i14) {
        this(new ClassLiteralValue(classId, i14));
        Intrinsics.checkNotNullParameter(classId, "classId");
    }
}
