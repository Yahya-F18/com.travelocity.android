package kotlin.reflect.jvm.internal.impl.load.java.structure;

import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import org.jetbrains.annotations.NotNull;

/* compiled from: javaLoading.kt */
/* loaded from: classes11.dex */
public final class JavaLoadingKt {
    /* renamed from: a */
    public static final boolean m126074a(JavaMethod javaMethod) {
        FqName fqNameMo125410e;
        JavaValueParameter javaValueParameter = (JavaValueParameter) CollectionsKt.m123326c1(javaMethod.mo125446j());
        JavaType type = javaValueParameter != null ? javaValueParameter.getType() : null;
        JavaClassifierType javaClassifierType = type instanceof JavaClassifierType ? (JavaClassifierType) type : null;
        if (javaClassifierType == null) {
            return false;
        }
        JavaClassifier javaClassifierMo125427g = javaClassifierType.mo125427g();
        return (javaClassifierMo125427g instanceof JavaClass) && (fqNameMo125410e = ((JavaClass) javaClassifierMo125427g).mo125410e()) != null && Intrinsics.m123810e(fqNameMo125410e.m127853b(), "java.lang.Object");
    }

    /* renamed from: b */
    public static final boolean m126075b(JavaMethod javaMethod) {
        String strM127888b = javaMethod.getName().m127888b();
        int iHashCode = strM127888b.hashCode();
        if (iHashCode != -1776922004) {
            if (iHashCode == -1295482945) {
                if (strM127888b.equals("equals")) {
                    return m126074a(javaMethod);
                }
                return false;
            }
            if (iHashCode != 147696667 || !strM127888b.equals("hashCode")) {
                return false;
            }
        } else if (!strM127888b.equals("toString")) {
            return false;
        }
        return javaMethod.mo125446j().isEmpty();
    }

    /* renamed from: c */
    public static final boolean m126076c(@NotNull JavaMember javaMember) {
        Intrinsics.checkNotNullParameter(javaMember, "<this>");
        return javaMember.mo125440B().mo125401L() && (javaMember instanceof JavaMethod) && m126075b((JavaMethod) javaMember);
    }
}
