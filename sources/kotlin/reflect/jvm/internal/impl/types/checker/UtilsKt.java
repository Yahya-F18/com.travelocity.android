package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayDeque;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructorKt;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructorSubstitution;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.typesApproximation.CapturedTypeApproximationKt;
import org.jetbrains.annotations.NotNull;
import pv3.C61199e;

/* compiled from: utils.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class UtilsKt {
    /* renamed from: a */
    public static final KotlinType m129873a(KotlinType kotlinType) {
        return CapturedTypeApproximationKt.m129959b(kotlinType).m129957d();
    }

    /* renamed from: b */
    public static final String m129874b(TypeConstructor typeConstructor) {
        StringBuilder sb4 = new StringBuilder();
        m129875c("type: " + typeConstructor, sb4);
        m129875c("hashCode: " + typeConstructor.hashCode(), sb4);
        m129875c("javaClass: " + typeConstructor.getClass().getCanonicalName(), sb4);
        for (DeclarationDescriptor declarationDescriptorMo124677c = typeConstructor.mo124677c(); declarationDescriptorMo124677c != null; declarationDescriptorMo124677c = declarationDescriptorMo124677c.mo124658b()) {
            m129875c("fqName: " + DescriptorRenderer.f163159h.mo128289Q(declarationDescriptorMo124677c), sb4);
            m129875c("javaClass: " + declarationDescriptorMo124677c.getClass().getCanonicalName(), sb4);
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }

    /* renamed from: c */
    public static final StringBuilder m129875c(String str, StringBuilder sb4) {
        Intrinsics.checkNotNullParameter(str, "<this>");
        sb4.append(str);
        Intrinsics.checkNotNullExpressionValue(sb4, "append(...)");
        sb4.append('\n');
        Intrinsics.checkNotNullExpressionValue(sb4, "append(...)");
        return sb4;
    }

    /* renamed from: d */
    public static final KotlinType m129876d(@NotNull KotlinType subtype, @NotNull KotlinType supertype, @NotNull TypeCheckingProcedureCallbacks typeCheckingProcedureCallbacks) {
        Intrinsics.checkNotNullParameter(subtype, "subtype");
        Intrinsics.checkNotNullParameter(supertype, "supertype");
        Intrinsics.checkNotNullParameter(typeCheckingProcedureCallbacks, "typeCheckingProcedureCallbacks");
        ArrayDeque arrayDeque = new ArrayDeque();
        arrayDeque.add(new C61199e(subtype, null));
        TypeConstructor typeConstructorMo128792M0 = supertype.mo128792M0();
        while (!arrayDeque.isEmpty()) {
            C61199e c61199e = (C61199e) arrayDeque.poll();
            KotlinType kotlinTypeM191164b = c61199e.m191164b();
            TypeConstructor typeConstructorMo128792M02 = kotlinTypeM191164b.mo128792M0();
            if (typeCheckingProcedureCallbacks.mo129857a(typeConstructorMo128792M02, typeConstructorMo128792M0)) {
                boolean zMo126119N0 = kotlinTypeM191164b.mo126119N0();
                for (C61199e c61199eM191163a = c61199e.m191163a(); c61199eM191163a != null; c61199eM191163a = c61199eM191163a.m191163a()) {
                    KotlinType kotlinTypeM191164b2 = c61199eM191163a.m191164b();
                    List<TypeProjection> listMo128790K0 = kotlinTypeM191164b2.mo128790K0();
                    if ((listMo128790K0 instanceof Collection) && listMo128790K0.isEmpty()) {
                        kotlinTypeM191164b = TypeConstructorSubstitution.f163825c.m129647a(kotlinTypeM191164b2).m129666c().m129689n(kotlinTypeM191164b, Variance.f163859h);
                        Intrinsics.m123812g(kotlinTypeM191164b);
                    } else {
                        Iterator<T> it = listMo128790K0.iterator();
                        while (it.hasNext()) {
                            Variance varianceMo129576c = ((TypeProjection) it.next()).mo129576c();
                            Variance variance = Variance.f163859h;
                            if (varianceMo129576c != variance) {
                                KotlinType kotlinTypeM129689n = CapturedTypeConstructorKt.m128807h(TypeConstructorSubstitution.f163825c.m129647a(kotlinTypeM191164b2), false, 1, null).m129666c().m129689n(kotlinTypeM191164b, variance);
                                Intrinsics.checkNotNullExpressionValue(kotlinTypeM129689n, "safeSubstitute(...)");
                                kotlinTypeM191164b = m129873a(kotlinTypeM129689n);
                                break;
                            }
                        }
                        kotlinTypeM191164b = TypeConstructorSubstitution.f163825c.m129647a(kotlinTypeM191164b2).m129666c().m129689n(kotlinTypeM191164b, Variance.f163859h);
                        Intrinsics.m123812g(kotlinTypeM191164b);
                    }
                    zMo126119N0 = zMo126119N0 || kotlinTypeM191164b2.mo126119N0();
                }
                TypeConstructor typeConstructorMo128792M03 = kotlinTypeM191164b.mo128792M0();
                if (typeCheckingProcedureCallbacks.mo129857a(typeConstructorMo128792M03, typeConstructorMo128792M0)) {
                    return TypeUtils.m129714p(kotlinTypeM191164b, zMo126119N0);
                }
                throw new AssertionError("Type constructors should be equals!\nsubstitutedSuperType: " + m129874b(typeConstructorMo128792M03) + ", \n\nsupertype: " + m129874b(typeConstructorMo128792M0) + " \n" + typeCheckingProcedureCallbacks.mo129857a(typeConstructorMo128792M03, typeConstructorMo128792M0));
            }
            for (KotlinType kotlinType : typeConstructorMo128792M02.mo125053f()) {
                Intrinsics.m123812g(kotlinType);
                arrayDeque.add(new C61199e(kotlinType, c61199e));
            }
        }
        return null;
    }
}
