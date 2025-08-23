package kotlin.reflect.jvm.internal.impl.types;

import java.util.Set;
import kotlin.collections.C41080w;
import kotlin.collections.C41082y;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import org.jetbrains.annotations.NotNull;

/* compiled from: ErasureTypeAttributes.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public class ErasureTypeAttributes {

    /* renamed from: a */
    @NotNull
    public final TypeUsage f163760a;

    /* renamed from: b */
    public final Set<TypeParameterDescriptor> f163761b;

    /* renamed from: c */
    public final SimpleType f163762c;

    /* JADX WARN: Multi-variable type inference failed */
    public ErasureTypeAttributes(@NotNull TypeUsage howThisTypeIsUsed, Set<? extends TypeParameterDescriptor> set, SimpleType simpleType) {
        Intrinsics.checkNotNullParameter(howThisTypeIsUsed, "howThisTypeIsUsed");
        this.f163760a = howThisTypeIsUsed;
        this.f163761b = set;
        this.f163762c = simpleType;
    }

    /* renamed from: a */
    public SimpleType mo126017a() {
        return this.f163762c;
    }

    @NotNull
    /* renamed from: b */
    public TypeUsage mo126018b() {
        return this.f163760a;
    }

    /* renamed from: c */
    public Set<TypeParameterDescriptor> mo126019c() {
        return this.f163761b;
    }

    @NotNull
    /* renamed from: d */
    public ErasureTypeAttributes mo126020d(@NotNull TypeParameterDescriptor typeParameter) {
        Set setM123628d;
        Intrinsics.checkNotNullParameter(typeParameter, "typeParameter");
        TypeUsage typeUsageMo126018b = mo126018b();
        Set<TypeParameterDescriptor> setMo126019c = mo126019c();
        if (setMo126019c == null || (setM123628d = C41082y.m123638n(setMo126019c, typeParameter)) == null) {
            setM123628d = C41080w.m123628d(typeParameter);
        }
        return new ErasureTypeAttributes(typeUsageMo126018b, setM123628d, mo126017a());
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof ErasureTypeAttributes)) {
            return false;
        }
        ErasureTypeAttributes erasureTypeAttributes = (ErasureTypeAttributes) obj;
        return Intrinsics.m123810e(erasureTypeAttributes.mo126017a(), mo126017a()) && erasureTypeAttributes.mo126018b() == mo126018b();
    }

    public int hashCode() {
        SimpleType simpleTypeMo126017a = mo126017a();
        int iHashCode = simpleTypeMo126017a != null ? simpleTypeMo126017a.hashCode() : 0;
        return iHashCode + (iHashCode * 31) + mo126018b().hashCode();
    }
}
