package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import kotlin.collections.C41064g;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.types.DefinitelyNotNullType;
import kotlin.reflect.jvm.internal.impl.types.checker.NewCapturedType;
import org.jetbrains.annotations.NotNull;

/* compiled from: SpecialTypes.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class SpecialTypesKt {
    /* renamed from: a */
    public static final AbbreviatedType m129563a(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        UnwrappedType unwrappedTypeMo129532P0 = kotlinType.mo129532P0();
        if (unwrappedTypeMo129532P0 instanceof AbbreviatedType) {
            return (AbbreviatedType) unwrappedTypeMo129532P0;
        }
        return null;
    }

    /* renamed from: b */
    public static final SimpleType m129564b(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        AbbreviatedType abbreviatedTypeM129563a = m129563a(kotlinType);
        if (abbreviatedTypeM129563a != null) {
            return abbreviatedTypeM129563a.m129400Y0();
        }
        return null;
    }

    /* renamed from: c */
    public static final boolean m129565c(@NotNull KotlinType kotlinType) {
        Intrinsics.checkNotNullParameter(kotlinType, "<this>");
        return kotlinType.mo129532P0() instanceof DefinitelyNotNullType;
    }

    /* renamed from: d */
    public static final IntersectionTypeConstructor m129566d(IntersectionTypeConstructor intersectionTypeConstructor) {
        KotlinType kotlinType;
        Collection<KotlinType> collectionMo125053f = intersectionTypeConstructor.mo125053f();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(collectionMo125053f, 10));
        Iterator<T> it = collectionMo125053f.iterator();
        boolean z14 = false;
        while (true) {
            kotlinType = null;
            if (!it.hasNext()) {
                break;
            }
            KotlinType kotlinTypeM129568f = (KotlinType) it.next();
            if (TypeUtils.m129710l(kotlinTypeM129568f)) {
                kotlinTypeM129568f = m129568f(kotlinTypeM129568f.mo129532P0(), false, 1, null);
                z14 = true;
            }
            arrayList.add(kotlinTypeM129568f);
        }
        if (!z14) {
            return null;
        }
        KotlinType kotlinTypeM129527l = intersectionTypeConstructor.m129527l();
        if (kotlinTypeM129527l != null) {
            if (TypeUtils.m129710l(kotlinTypeM129527l)) {
                kotlinTypeM129527l = m129568f(kotlinTypeM129527l.mo129532P0(), false, 1, null);
            }
            kotlinType = kotlinTypeM129527l;
        }
        return new IntersectionTypeConstructor(arrayList).m129530s(kotlinType);
    }

    @NotNull
    /* renamed from: e */
    public static final UnwrappedType m129567e(@NotNull UnwrappedType unwrappedType, boolean z14) {
        Intrinsics.checkNotNullParameter(unwrappedType, "<this>");
        DefinitelyNotNullType definitelyNotNullTypeM129486c = DefinitelyNotNullType.Companion.m129486c(DefinitelyNotNullType.f163751g, unwrappedType, z14, false, 4, null);
        if (definitelyNotNullTypeM129486c != null) {
            return definitelyNotNullTypeM129486c;
        }
        SimpleType simpleTypeM129569g = m129569g(unwrappedType);
        return simpleTypeM129569g != null ? simpleTypeM129569g : unwrappedType.mo126120T0(false);
    }

    /* renamed from: f */
    public static /* synthetic */ UnwrappedType m129568f(UnwrappedType unwrappedType, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        return m129567e(unwrappedType, z14);
    }

    /* renamed from: g */
    public static final SimpleType m129569g(KotlinType kotlinType) {
        IntersectionTypeConstructor intersectionTypeConstructorM129566d;
        TypeConstructor typeConstructorMo128792M0 = kotlinType.mo128792M0();
        IntersectionTypeConstructor intersectionTypeConstructor = typeConstructorMo128792M0 instanceof IntersectionTypeConstructor ? (IntersectionTypeConstructor) typeConstructorMo128792M0 : null;
        if (intersectionTypeConstructor == null || (intersectionTypeConstructorM129566d = m129566d(intersectionTypeConstructor)) == null) {
            return null;
        }
        return intersectionTypeConstructorM129566d.m129526j();
    }

    @NotNull
    /* renamed from: h */
    public static final SimpleType m129570h(@NotNull SimpleType simpleType, boolean z14) {
        Intrinsics.checkNotNullParameter(simpleType, "<this>");
        DefinitelyNotNullType definitelyNotNullTypeM129486c = DefinitelyNotNullType.Companion.m129486c(DefinitelyNotNullType.f163751g, simpleType, z14, false, 4, null);
        if (definitelyNotNullTypeM129486c != null) {
            return definitelyNotNullTypeM129486c;
        }
        SimpleType simpleTypeM129569g = m129569g(simpleType);
        return simpleTypeM129569g == null ? simpleType.mo126120T0(false) : simpleTypeM129569g;
    }

    /* renamed from: i */
    public static /* synthetic */ SimpleType m129571i(SimpleType simpleType, boolean z14, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            z14 = false;
        }
        return m129570h(simpleType, z14);
    }

    @NotNull
    /* renamed from: j */
    public static final SimpleType m129572j(@NotNull SimpleType simpleType, @NotNull SimpleType abbreviatedType) {
        Intrinsics.checkNotNullParameter(simpleType, "<this>");
        Intrinsics.checkNotNullParameter(abbreviatedType, "abbreviatedType");
        return KotlinTypeKt.m129553a(simpleType) ? simpleType : new AbbreviatedType(simpleType, abbreviatedType);
    }

    @NotNull
    /* renamed from: k */
    public static final NewCapturedType m129573k(@NotNull NewCapturedType newCapturedType) {
        Intrinsics.checkNotNullParameter(newCapturedType, "<this>");
        return new NewCapturedType(newCapturedType.m129822V0(), newCapturedType.mo128792M0(), newCapturedType.m129824X0(), newCapturedType.mo128791L0(), newCapturedType.mo126119N0(), true);
    }
}
