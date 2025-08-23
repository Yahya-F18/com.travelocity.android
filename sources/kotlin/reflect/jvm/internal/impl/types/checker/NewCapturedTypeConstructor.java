package kotlin.reflect.jvm.internal.impl.types.checker;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.UnwrappedType;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;
import pv3.C61195a;
import pv3.C61196b;
import pv3.C61197c;
import pv3.C61198d;

/* compiled from: NewCapturedType.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class NewCapturedTypeConstructor implements CapturedTypeConstructor {

    /* renamed from: a */
    @NotNull
    public final TypeProjection f163885a;

    /* renamed from: b */
    public Function0<? extends List<? extends UnwrappedType>> f163886b;

    /* renamed from: c */
    public final NewCapturedTypeConstructor f163887c;

    /* renamed from: d */
    public final TypeParameterDescriptor f163888d;

    /* renamed from: e */
    @NotNull
    public final Lazy f163889e;

    public NewCapturedTypeConstructor(@NotNull TypeProjection projection, Function0<? extends List<? extends UnwrappedType>> function0, NewCapturedTypeConstructor newCapturedTypeConstructor, TypeParameterDescriptor typeParameterDescriptor) {
        Intrinsics.checkNotNullParameter(projection, "projection");
        this.f163885a = projection;
        this.f163886b = function0;
        this.f163887c = newCapturedTypeConstructor;
        this.f163888d = typeParameterDescriptor;
        this.f163889e = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159890e, new C61195a(this));
    }

    /* renamed from: g */
    public static final List m129829g(NewCapturedTypeConstructor newCapturedTypeConstructor) {
        Function0<? extends List<? extends UnwrappedType>> function0 = newCapturedTypeConstructor.f163886b;
        if (function0 != null) {
            return function0.invoke();
        }
        return null;
    }

    /* renamed from: r */
    public static final List m129835r(NewCapturedTypeConstructor newCapturedTypeConstructor, KotlinTypeRefiner kotlinTypeRefiner) {
        List<UnwrappedType> listMo125053f = newCapturedTypeConstructor.mo125053f();
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listMo125053f, 10));
        Iterator<T> it = listMo125053f.iterator();
        while (it.hasNext()) {
            arrayList.add(((UnwrappedType) it.next()).mo126066R0(kotlinTypeRefiner));
        }
        return arrayList;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    /* renamed from: c */
    public ClassifierDescriptor mo124677c() {
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    /* renamed from: d */
    public boolean mo124678d() {
        return false;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!Intrinsics.m123810e(NewCapturedTypeConstructor.class, obj != null ? obj.getClass() : null)) {
            return false;
        }
        Intrinsics.m123813h(obj, "null cannot be cast to non-null type org.jetbrains.kotlin.types.checker.NewCapturedTypeConstructor");
        NewCapturedTypeConstructor newCapturedTypeConstructor = (NewCapturedTypeConstructor) obj;
        NewCapturedTypeConstructor newCapturedTypeConstructor2 = this.f163887c;
        if (newCapturedTypeConstructor2 != null) {
            this = newCapturedTypeConstructor2;
        }
        NewCapturedTypeConstructor newCapturedTypeConstructor3 = newCapturedTypeConstructor.f163887c;
        if (newCapturedTypeConstructor3 != null) {
            obj = newCapturedTypeConstructor3;
        }
        return this == obj;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    @NotNull
    public List<TypeParameterDescriptor> getParameters() {
        return C41063f.m123527n();
    }

    @Override // kotlin.reflect.jvm.internal.impl.resolve.calls.inference.CapturedTypeConstructor
    @NotNull
    public TypeProjection getProjection() {
        return this.f163885a;
    }

    public int hashCode() {
        NewCapturedTypeConstructor newCapturedTypeConstructor = this.f163887c;
        return newCapturedTypeConstructor != null ? newCapturedTypeConstructor.hashCode() : super.hashCode();
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    @NotNull
    /* renamed from: l, reason: merged with bridge method [inline-methods] */
    public List<UnwrappedType> mo125053f() {
        List<UnwrappedType> listM129837m = m129837m();
        return listM129837m == null ? C41063f.m123527n() : listM129837m;
    }

    /* renamed from: m */
    public final List<UnwrappedType> m129837m() {
        return (List) this.f163889e.getValue();
    }

    /* renamed from: n */
    public final void m129838n(@NotNull List<? extends UnwrappedType> supertypes) {
        Intrinsics.checkNotNullParameter(supertypes, "supertypes");
        this.f163886b = new C61197c(supertypes);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    @NotNull
    /* renamed from: p, reason: merged with bridge method [inline-methods] */
    public NewCapturedTypeConstructor mo125051a(@NotNull KotlinTypeRefiner kotlinTypeRefiner) {
        Intrinsics.checkNotNullParameter(kotlinTypeRefiner, "kotlinTypeRefiner");
        TypeProjection typeProjectionMo129574a = getProjection().mo129574a(kotlinTypeRefiner);
        Intrinsics.checkNotNullExpressionValue(typeProjectionMo129574a, "refine(...)");
        C61198d c61198d = this.f163886b != null ? new C61198d(this, kotlinTypeRefiner) : null;
        NewCapturedTypeConstructor newCapturedTypeConstructor = this.f163887c;
        if (newCapturedTypeConstructor == null) {
            newCapturedTypeConstructor = this;
        }
        return new NewCapturedTypeConstructor(typeProjectionMo129574a, c61198d, newCapturedTypeConstructor, this.f163888d);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.TypeConstructor
    @NotNull
    /* renamed from: q */
    public KotlinBuiltIns mo125054q() {
        KotlinType type = getProjection().getType();
        Intrinsics.checkNotNullExpressionValue(type, "getType(...)");
        return TypeUtilsKt.m129941n(type);
    }

    @NotNull
    public String toString() {
        return "CapturedType(" + getProjection() + ')';
    }

    public /* synthetic */ NewCapturedTypeConstructor(TypeProjection typeProjection, Function0 function0, NewCapturedTypeConstructor newCapturedTypeConstructor, TypeParameterDescriptor typeParameterDescriptor, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(typeProjection, (i14 & 2) != 0 ? null : function0, (i14 & 4) != 0 ? null : newCapturedTypeConstructor, (i14 & 8) != 0 ? null : typeParameterDescriptor);
    }

    public /* synthetic */ NewCapturedTypeConstructor(TypeProjection typeProjection, List list, NewCapturedTypeConstructor newCapturedTypeConstructor, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(typeProjection, list, (i14 & 4) != 0 ? null : newCapturedTypeConstructor);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public NewCapturedTypeConstructor(@NotNull TypeProjection projection, @NotNull List<? extends UnwrappedType> supertypes, NewCapturedTypeConstructor newCapturedTypeConstructor) {
        this(projection, new C61196b(supertypes), newCapturedTypeConstructor, null, 8, null);
        Intrinsics.checkNotNullParameter(projection, "projection");
        Intrinsics.checkNotNullParameter(supertypes, "supertypes");
    }

    /* renamed from: e */
    public static final List m129828e(List list) {
        return list;
    }

    /* renamed from: o */
    public static final List m129834o(List list) {
        return list;
    }
}
