package kotlin.reflect.jvm.internal.impl.load.java.lazy.types;

import java.util.Set;
import kotlin.collections.C41080w;
import kotlin.collections.C41082y;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.types.ErasureTypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeUsage;
import org.jetbrains.annotations.NotNull;

/* compiled from: JavaTypeAttributes.kt */
/* loaded from: classes11.dex */
public final class JavaTypeAttributes extends ErasureTypeAttributes {

    /* renamed from: d */
    @NotNull
    public final TypeUsage f161855d;

    /* renamed from: e */
    @NotNull
    public final JavaTypeFlexibility f161856e;

    /* renamed from: f */
    public final boolean f161857f;

    /* renamed from: g */
    public final boolean f161858g;

    /* renamed from: h */
    public final Set<TypeParameterDescriptor> f161859h;

    /* renamed from: i */
    public final SimpleType f161860i;

    public /* synthetic */ JavaTypeAttributes(TypeUsage typeUsage, JavaTypeFlexibility javaTypeFlexibility, boolean z14, boolean z15, Set set, SimpleType simpleType, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this(typeUsage, (i14 & 2) != 0 ? JavaTypeFlexibility.f161861d : javaTypeFlexibility, (i14 & 4) != 0 ? false : z14, (i14 & 8) != 0 ? false : z15, (i14 & 16) != 0 ? null : set, (i14 & 32) != 0 ? null : simpleType);
    }

    /* renamed from: f */
    public static /* synthetic */ JavaTypeAttributes m126016f(JavaTypeAttributes javaTypeAttributes, TypeUsage typeUsage, JavaTypeFlexibility javaTypeFlexibility, boolean z14, boolean z15, Set set, SimpleType simpleType, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            typeUsage = javaTypeAttributes.f161855d;
        }
        if ((i14 & 2) != 0) {
            javaTypeFlexibility = javaTypeAttributes.f161856e;
        }
        if ((i14 & 4) != 0) {
            z14 = javaTypeAttributes.f161857f;
        }
        if ((i14 & 8) != 0) {
            z15 = javaTypeAttributes.f161858g;
        }
        if ((i14 & 16) != 0) {
            set = javaTypeAttributes.f161859h;
        }
        if ((i14 & 32) != 0) {
            simpleType = javaTypeAttributes.f161860i;
        }
        Set set2 = set;
        SimpleType simpleType2 = simpleType;
        return javaTypeAttributes.m126021e(typeUsage, javaTypeFlexibility, z14, z15, set2, simpleType2);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.ErasureTypeAttributes
    /* renamed from: a */
    public SimpleType mo126017a() {
        return this.f161860i;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.ErasureTypeAttributes
    @NotNull
    /* renamed from: b */
    public TypeUsage mo126018b() {
        return this.f161855d;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.ErasureTypeAttributes
    /* renamed from: c */
    public Set<TypeParameterDescriptor> mo126019c() {
        return this.f161859h;
    }

    @NotNull
    /* renamed from: e */
    public final JavaTypeAttributes m126021e(@NotNull TypeUsage howThisTypeIsUsed, @NotNull JavaTypeFlexibility flexibility, boolean z14, boolean z15, Set<? extends TypeParameterDescriptor> set, SimpleType simpleType) {
        Intrinsics.checkNotNullParameter(howThisTypeIsUsed, "howThisTypeIsUsed");
        Intrinsics.checkNotNullParameter(flexibility, "flexibility");
        return new JavaTypeAttributes(howThisTypeIsUsed, flexibility, z14, z15, set, simpleType);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.ErasureTypeAttributes
    public boolean equals(Object obj) {
        if (!(obj instanceof JavaTypeAttributes)) {
            return false;
        }
        JavaTypeAttributes javaTypeAttributes = (JavaTypeAttributes) obj;
        return Intrinsics.m123810e(javaTypeAttributes.mo126017a(), mo126017a()) && javaTypeAttributes.mo126018b() == mo126018b() && javaTypeAttributes.f161856e == this.f161856e && javaTypeAttributes.f161857f == this.f161857f && javaTypeAttributes.f161858g == this.f161858g;
    }

    @NotNull
    /* renamed from: g */
    public final JavaTypeFlexibility m126022g() {
        return this.f161856e;
    }

    /* renamed from: h */
    public final boolean m126023h() {
        return this.f161858g;
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.ErasureTypeAttributes
    public int hashCode() {
        SimpleType simpleTypeMo126017a = mo126017a();
        int iHashCode = simpleTypeMo126017a != null ? simpleTypeMo126017a.hashCode() : 0;
        int iHashCode2 = iHashCode + (iHashCode * 31) + mo126018b().hashCode();
        int iHashCode3 = iHashCode2 + (iHashCode2 * 31) + this.f161856e.hashCode();
        int i14 = iHashCode3 + (iHashCode3 * 31) + (this.f161857f ? 1 : 0);
        return i14 + (i14 * 31) + (this.f161858g ? 1 : 0);
    }

    /* renamed from: i */
    public final boolean m126024i() {
        return this.f161857f;
    }

    @NotNull
    /* renamed from: j */
    public final JavaTypeAttributes m126025j(boolean z14) {
        return m126016f(this, null, null, z14, false, null, null, 59, null);
    }

    @NotNull
    /* renamed from: k */
    public JavaTypeAttributes m126026k(SimpleType simpleType) {
        return m126016f(this, null, null, false, false, null, simpleType, 31, null);
    }

    @NotNull
    /* renamed from: l */
    public final JavaTypeAttributes m126027l(@NotNull JavaTypeFlexibility flexibility) {
        Intrinsics.checkNotNullParameter(flexibility, "flexibility");
        return m126016f(this, null, flexibility, false, false, null, null, 61, null);
    }

    @Override // kotlin.reflect.jvm.internal.impl.types.ErasureTypeAttributes
    @NotNull
    /* renamed from: m, reason: merged with bridge method [inline-methods] */
    public JavaTypeAttributes mo126020d(@NotNull TypeParameterDescriptor typeParameter) {
        Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
        return m126016f(this, null, null, false, false, mo126019c() != null ? C41082y.m123638n(mo126019c(), typeParameter) : C41080w.m123628d(typeParameter), null, 47, null);
    }

    @NotNull
    public String toString() {
        return "JavaTypeAttributes(howThisTypeIsUsed=" + this.f161855d + ", flexibility=" + this.f161856e + ", isRaw=" + this.f161857f + ", isForAnnotationParameter=" + this.f161858g + ", visitedTypeParameters=" + this.f161859h + ", defaultType=" + this.f161860i + ')';
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public JavaTypeAttributes(@NotNull TypeUsage howThisTypeIsUsed, @NotNull JavaTypeFlexibility flexibility, boolean z14, boolean z15, Set<? extends TypeParameterDescriptor> set, SimpleType simpleType) {
        super(howThisTypeIsUsed, set, simpleType);
        Intrinsics.checkNotNullParameter(howThisTypeIsUsed, "howThisTypeIsUsed");
        Intrinsics.checkNotNullParameter(flexibility, "flexibility");
        this.f161855d = howThisTypeIsUsed;
        this.f161856e = flexibility;
        this.f161857f = z14;
        this.f161858g = z15;
        this.f161859h = set;
        this.f161860i = simpleType;
    }
}
