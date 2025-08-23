package kotlin.reflect.jvm.internal.impl.load.java.components;

import com.expedia.packages.data.PackagesConstants;
import java.util.ArrayList;
import java.util.EnumSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.C41064g;
import kotlin.collections.C41068k;
import kotlin.collections.C41077t;
import kotlin.collections.C41081x;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.StandardNames;
import kotlin.reflect.jvm.internal.impl.descriptors.ModuleDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ValueParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.KotlinRetention;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.KotlinTarget;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.load.java.structure.JavaEnumValueAnnotationArgument;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ArrayValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.ConstantValue;
import kotlin.reflect.jvm.internal.impl.resolve.constants.EnumValue;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import org.jetbrains.annotations.NotNull;
import xu3.C84017b;

/* compiled from: JavaAnnotationMapper.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class JavaAnnotationTargetMapper {

    /* renamed from: a */
    @NotNull
    public static final JavaAnnotationTargetMapper f161679a = new JavaAnnotationTargetMapper();

    /* renamed from: b */
    @NotNull
    public static final Map<String, EnumSet<KotlinTarget>> f161680b = C41077t.m123594n(TuplesKt.m122991a(PackagesConstants.UDP_LOB, EnumSet.noneOf(KotlinTarget.class)), TuplesKt.m122991a("TYPE", EnumSet.of(KotlinTarget.f161142w, KotlinTarget.f161106J)), TuplesKt.m122991a("ANNOTATION_TYPE", EnumSet.of(KotlinTarget.f161144x)), TuplesKt.m122991a("TYPE_PARAMETER", EnumSet.of(KotlinTarget.f161146y)), TuplesKt.m122991a("FIELD", EnumSet.of(KotlinTarget.f161088A)), TuplesKt.m122991a("LOCAL_VARIABLE", EnumSet.of(KotlinTarget.f161090B)), TuplesKt.m122991a("PARAMETER", EnumSet.of(KotlinTarget.f161092C)), TuplesKt.m122991a("CONSTRUCTOR", EnumSet.of(KotlinTarget.f161094D)), TuplesKt.m122991a("METHOD", EnumSet.of(KotlinTarget.f161096E, KotlinTarget.f161098F, KotlinTarget.f161100G)), TuplesKt.m122991a("TYPE_USE", EnumSet.of(KotlinTarget.f161102H)));

    /* renamed from: c */
    @NotNull
    public static final Map<String, KotlinRetention> f161681c = C41077t.m123594n(TuplesKt.m122991a("RUNTIME", KotlinRetention.f161083d), TuplesKt.m122991a("CLASS", KotlinRetention.f161084e), TuplesKt.m122991a("SOURCE", KotlinRetention.f161085f));

    private JavaAnnotationTargetMapper() {
    }

    /* renamed from: e */
    public static final KotlinType m125695e(ModuleDescriptor module) {
        KotlinType type;
        Intrinsics.checkNotNullParameter(module, "module");
        ValueParameterDescriptor valueParameterDescriptorM125675b = DescriptorResolverUtils.m125675b(JavaAnnotationMapper.f161674a.m125692d(), module.mo124917q().m124580o(StandardNames.FqNames.f160749H));
        return (valueParameterDescriptorM125675b == null || (type = valueParameterDescriptorM125675b.getType()) == null) ? ErrorUtils.m129899d(ErrorTypeKind.f164004a1, new String[0]) : type;
    }

    /* renamed from: b */
    public final ConstantValue<?> m125696b(JavaAnnotationArgument javaAnnotationArgument) {
        JavaEnumValueAnnotationArgument javaEnumValueAnnotationArgument = javaAnnotationArgument instanceof JavaEnumValueAnnotationArgument ? (JavaEnumValueAnnotationArgument) javaAnnotationArgument : null;
        if (javaEnumValueAnnotationArgument != null) {
            Map<String, KotlinRetention> map = f161681c;
            Name nameMo125435e = javaEnumValueAnnotationArgument.mo125435e();
            KotlinRetention kotlinRetention = map.get(nameMo125435e != null ? nameMo125435e.m127888b() : null);
            if (kotlinRetention != null) {
                ClassId classIdM127850c = ClassId.f162852d.m127850c(StandardNames.FqNames.f160755K);
                Name nameM127885m = Name.m127885m(kotlinRetention.name());
                Intrinsics.checkNotNullExpressionValue(nameM127885m, "identifier(...)");
                return new EnumValue(classIdM127850c, nameM127885m);
            }
        }
        return null;
    }

    @NotNull
    /* renamed from: c */
    public final Set<KotlinTarget> m125697c(String str) {
        EnumSet<KotlinTarget> enumSet = f161680b.get(str);
        return enumSet != null ? enumSet : C41081x.m123629e();
    }

    @NotNull
    /* renamed from: d */
    public final ConstantValue<?> m125698d(@NotNull List<? extends JavaAnnotationArgument> arguments) {
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        ArrayList<JavaEnumValueAnnotationArgument> arrayList = new ArrayList();
        for (Object obj : arguments) {
            if (obj instanceof JavaEnumValueAnnotationArgument) {
                arrayList.add(obj);
            }
        }
        ArrayList<KotlinTarget> arrayList2 = new ArrayList();
        for (JavaEnumValueAnnotationArgument javaEnumValueAnnotationArgument : arrayList) {
            JavaAnnotationTargetMapper javaAnnotationTargetMapper = f161679a;
            Name nameMo125435e = javaEnumValueAnnotationArgument.mo125435e();
            C41068k.m123544E(arrayList2, javaAnnotationTargetMapper.m125697c(nameMo125435e != null ? nameMo125435e.m127888b() : null));
        }
        ArrayList arrayList3 = new ArrayList(C41064g.m123540y(arrayList2, 10));
        for (KotlinTarget kotlinTarget : arrayList2) {
            ClassId classIdM127850c = ClassId.f162852d.m127850c(StandardNames.FqNames.f160753J);
            Name nameM127885m = Name.m127885m(kotlinTarget.name());
            Intrinsics.checkNotNullExpressionValue(nameM127885m, "identifier(...)");
            arrayList3.add(new EnumValue(classIdM127850c, nameM127885m));
        }
        return new ArrayValue(arrayList3, C84017b.f346624d);
    }
}
