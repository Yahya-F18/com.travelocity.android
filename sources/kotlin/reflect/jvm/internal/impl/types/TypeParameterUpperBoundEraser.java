package kotlin.reflect.jvm.internal.impl.types;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41064g;
import kotlin.collections.C41076s;
import kotlin.collections.C41080w;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.storage.MemoizedFunctionToNotNull;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructorSubstitution;
import kotlin.reflect.jvm.internal.impl.types.checker.IntersectionTypeKt;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorType;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorTypeKind;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;
import ov3.C58438u;
import ov3.C58439v;

/* compiled from: TypeParameterUpperBoundEraser.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class TypeParameterUpperBoundEraser {

    /* renamed from: f */
    @NotNull
    public static final Companion f163830f = new Companion(null);

    /* renamed from: a */
    @NotNull
    public final ErasureProjectionComputer f163831a;

    /* renamed from: b */
    @NotNull
    public final TypeParameterErasureOptions f163832b;

    /* renamed from: c */
    @NotNull
    public final LockBasedStorageManager f163833c;

    /* renamed from: d */
    @NotNull
    public final Lazy f163834d;

    /* renamed from: e */
    @NotNull
    public final MemoizedFunctionToNotNull<C41322a, KotlinType> f163835e;

    /* compiled from: TypeParameterUpperBoundEraser.kt */
    @SourceDebugExtension
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* JADX WARN: Removed duplicated region for block: B:29:0x00a6  */
        /* JADX WARN: Removed duplicated region for block: B:57:0x013a  */
        /* JADX WARN: Removed duplicated region for block: B:88:0x01d5  */
        @org.jetbrains.annotations.NotNull
        /* renamed from: a */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
            To view partially-correct add '--show-bad-code' argument
        */
        public final kotlin.reflect.jvm.internal.impl.types.KotlinType m129662a(@org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.types.KotlinType r17, @org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor r18, java.util.Set<? extends kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor> r19, boolean r20) {
            /*
                Method dump skipped, instructions count: 506
                To view this dump add '--comments-level debug' option
            */
            throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.impl.types.TypeParameterUpperBoundEraser.Companion.m129662a(kotlin.reflect.jvm.internal.impl.types.KotlinType, kotlin.reflect.jvm.internal.impl.types.TypeSubstitutor, java.util.Set, boolean):kotlin.reflect.jvm.internal.impl.types.KotlinType");
        }

        private Companion() {
        }
    }

    /* compiled from: TypeParameterUpperBoundEraser.kt */
    /* renamed from: kotlin.reflect.jvm.internal.impl.types.TypeParameterUpperBoundEraser$a */
    public static final class C41322a {

        /* renamed from: a */
        @NotNull
        public final TypeParameterDescriptor f163836a;

        /* renamed from: b */
        @NotNull
        public final ErasureTypeAttributes f163837b;

        public C41322a(@NotNull TypeParameterDescriptor typeParameter, @NotNull ErasureTypeAttributes typeAttr) {
            Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
            Intrinsics.checkNotNullParameter(typeAttr, "typeAttr");
            this.f163836a = typeParameter;
            this.f163837b = typeAttr;
        }

        @NotNull
        /* renamed from: a */
        public final ErasureTypeAttributes m129663a() {
            return this.f163837b;
        }

        @NotNull
        /* renamed from: b */
        public final TypeParameterDescriptor m129664b() {
            return this.f163836a;
        }

        public boolean equals(Object obj) {
            if (!(obj instanceof C41322a)) {
                return false;
            }
            C41322a c41322a = (C41322a) obj;
            return Intrinsics.m123810e(c41322a.f163836a, this.f163836a) && Intrinsics.m123810e(c41322a.f163837b, this.f163837b);
        }

        public int hashCode() {
            int iHashCode = this.f163836a.hashCode();
            return iHashCode + (iHashCode * 31) + this.f163837b.hashCode();
        }

        @NotNull
        public String toString() {
            return "DataToEraseUpperBound(typeParameter=" + this.f163836a + ", typeAttr=" + this.f163837b + ')';
        }
    }

    public TypeParameterUpperBoundEraser(@NotNull ErasureProjectionComputer projectionComputer, @NotNull TypeParameterErasureOptions options) {
        Intrinsics.checkNotNullParameter(projectionComputer, "projectionComputer");
        Intrinsics.checkNotNullParameter(options, "options");
        this.f163831a = projectionComputer;
        this.f163832b = options;
        LockBasedStorageManager lockBasedStorageManager = new LockBasedStorageManager("Type parameter upper bound erasure results");
        this.f163833c = lockBasedStorageManager;
        this.f163834d = LazyKt__LazyJVMKt.m122956b(new C58438u(this));
        MemoizedFunctionToNotNull<C41322a, KotlinType> memoizedFunctionToNotNullMo129363i = lockBasedStorageManager.mo129363i(new C58439v(this));
        Intrinsics.checkNotNullExpressionValue(memoizedFunctionToNotNullMo129363i, "createMemoizedFunction(...)");
        this.f163835e = memoizedFunctionToNotNullMo129363i;
    }

    /* renamed from: c */
    public static final ErrorType m129655c(TypeParameterUpperBoundEraser typeParameterUpperBoundEraser) {
        return ErrorUtils.m129899d(ErrorTypeKind.f163991T0, typeParameterUpperBoundEraser.toString());
    }

    /* renamed from: f */
    public static final KotlinType m129656f(TypeParameterUpperBoundEraser typeParameterUpperBoundEraser, C41322a c41322a) {
        return typeParameterUpperBoundEraser.m129659g(c41322a.m129664b(), c41322a.m129663a());
    }

    /* renamed from: d */
    public final KotlinType m129657d(ErasureTypeAttributes erasureTypeAttributes) {
        KotlinType kotlinTypeM129925D;
        SimpleType simpleTypeMo126017a = erasureTypeAttributes.mo126017a();
        return (simpleTypeMo126017a == null || (kotlinTypeM129925D = TypeUtilsKt.m129925D(simpleTypeMo126017a)) == null) ? m129660h() : kotlinTypeM129925D;
    }

    @NotNull
    /* renamed from: e */
    public final KotlinType m129658e(@NotNull TypeParameterDescriptor typeParameter, @NotNull ErasureTypeAttributes typeAttr) {
        Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
        Intrinsics.checkNotNullParameter(typeAttr, "typeAttr");
        KotlinType kotlinTypeInvoke = this.f163835e.invoke(new C41322a(typeParameter, typeAttr));
        Intrinsics.checkNotNullExpressionValue(kotlinTypeInvoke, "invoke(...)");
        return kotlinTypeInvoke;
    }

    /* renamed from: g */
    public final KotlinType m129659g(TypeParameterDescriptor typeParameterDescriptor, ErasureTypeAttributes erasureTypeAttributes) {
        TypeProjection typeProjectionMo126050a;
        Set<TypeParameterDescriptor> setMo126019c = erasureTypeAttributes.mo126019c();
        if (setMo126019c != null && setMo126019c.contains(typeParameterDescriptor.mo124810a())) {
            return m129657d(erasureTypeAttributes);
        }
        SimpleType simpleTypeMo124825t = typeParameterDescriptor.mo124825t();
        Intrinsics.checkNotNullExpressionValue(simpleTypeMo124825t, "getDefaultType(...)");
        Set<TypeParameterDescriptor> setM129939l = TypeUtilsKt.m129939l(simpleTypeMo124825t, setMo126019c);
        LinkedHashMap linkedHashMap = new LinkedHashMap(C41123b.m123969g(C41076s.m123583e(C41064g.m123540y(setM129939l, 10)), 16));
        for (TypeParameterDescriptor typeParameterDescriptor2 : setM129939l) {
            if (setMo126019c == null || !setMo126019c.contains(typeParameterDescriptor2)) {
                typeProjectionMo126050a = this.f163831a.mo126050a(typeParameterDescriptor2, erasureTypeAttributes, this, m129658e(typeParameterDescriptor2, erasureTypeAttributes.mo126020d(typeParameterDescriptor)));
            } else {
                typeProjectionMo126050a = TypeUtils.m129718t(typeParameterDescriptor2, erasureTypeAttributes);
                Intrinsics.checkNotNullExpressionValue(typeProjectionMo126050a, "makeStarProjection(...)");
            }
            Pair pairM122991a = TuplesKt.m122991a(typeParameterDescriptor2.mo124665o(), typeProjectionMo126050a);
            linkedHashMap.put(pairM122991a.m122970e(), pairM122991a.m122971f());
        }
        TypeSubstitutor typeSubstitutorM129681g = TypeSubstitutor.m129681g(TypeConstructorSubstitution.Companion.m129646e(TypeConstructorSubstitution.f163825c, linkedHashMap, false, 2, null));
        Intrinsics.checkNotNullExpressionValue(typeSubstitutorM129681g, "create(...)");
        List<KotlinType> upperBounds = typeParameterDescriptor.getUpperBounds();
        Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
        Set<KotlinType> setM129661i = m129661i(typeSubstitutorM129681g, upperBounds, erasureTypeAttributes);
        if (setM129661i.isEmpty()) {
            return m129657d(erasureTypeAttributes);
        }
        if (!this.f163832b.m129651a()) {
            if (setM129661i.size() == 1) {
                return (KotlinType) CollectionsKt.m123323Z0(setM129661i);
            }
            throw new IllegalArgumentException("Should only be one computed upper bound if no need to intersect all bounds");
        }
        List listQ1 = CollectionsKt.m123352q1(setM129661i);
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listQ1, 10));
        Iterator it = listQ1.iterator();
        while (it.hasNext()) {
            arrayList.add(((KotlinType) it.next()).mo129532P0());
        }
        return IntersectionTypeKt.m129806a(arrayList);
    }

    /* renamed from: h */
    public final ErrorType m129660h() {
        return (ErrorType) this.f163834d.getValue();
    }

    /* renamed from: i */
    public final Set<KotlinType> m129661i(TypeSubstitutor typeSubstitutor, List<? extends KotlinType> list, ErasureTypeAttributes erasureTypeAttributes) {
        Set setM123626b = C41080w.m123626b();
        for (KotlinType kotlinType : list) {
            ClassifierDescriptor classifierDescriptorMo124677c = kotlinType.mo128792M0().mo124677c();
            if (classifierDescriptorMo124677c instanceof ClassDescriptor) {
                setM123626b.add(f163830f.m129662a(kotlinType, typeSubstitutor, erasureTypeAttributes.mo126019c(), this.f163832b.m129652b()));
            } else if (classifierDescriptorMo124677c instanceof TypeParameterDescriptor) {
                Set<TypeParameterDescriptor> setMo126019c = erasureTypeAttributes.mo126019c();
                if (setMo126019c == null || !setMo126019c.contains(classifierDescriptorMo124677c)) {
                    List<KotlinType> upperBounds = ((TypeParameterDescriptor) classifierDescriptorMo124677c).getUpperBounds();
                    Intrinsics.checkNotNullExpressionValue(upperBounds, "getUpperBounds(...)");
                    setM123626b.addAll(m129661i(typeSubstitutor, upperBounds, erasureTypeAttributes));
                } else {
                    setM123626b.add(m129657d(erasureTypeAttributes));
                }
            }
            if (!this.f163832b.m129651a()) {
                break;
            }
        }
        return C41080w.m123625a(setM123626b);
    }

    public /* synthetic */ TypeParameterUpperBoundEraser(ErasureProjectionComputer erasureProjectionComputer, TypeParameterErasureOptions typeParameterErasureOptions, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(erasureProjectionComputer, (i14 & 2) != 0 ? new TypeParameterErasureOptions(false, false) : typeParameterErasureOptions);
    }
}
