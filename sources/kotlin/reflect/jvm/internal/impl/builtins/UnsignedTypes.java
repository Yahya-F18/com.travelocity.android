package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.Set;
import kotlin.TuplesKt;
import kotlin.collections.C41077t;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmStatic;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.TypeUtils;
import org.jetbrains.annotations.NotNull;

/* compiled from: UnsignedType.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class UnsignedTypes {

    /* renamed from: a */
    @NotNull
    public static final UnsignedTypes f160846a = new UnsignedTypes();

    /* renamed from: b */
    @NotNull
    public static final Set<Name> f160847b;

    /* renamed from: c */
    @NotNull
    public static final Set<Name> f160848c;

    /* renamed from: d */
    @NotNull
    public static final HashMap<ClassId, ClassId> f160849d;

    /* renamed from: e */
    @NotNull
    public static final HashMap<ClassId, ClassId> f160850e;

    /* renamed from: f */
    @NotNull
    public static final HashMap<UnsignedArrayType, Name> f160851f;

    /* renamed from: g */
    @NotNull
    public static final Set<Name> f160852g;

    static {
        UnsignedType[] unsignedTypeArrValues = UnsignedType.values();
        ArrayList arrayList = new ArrayList(unsignedTypeArrValues.length);
        for (UnsignedType unsignedType : unsignedTypeArrValues) {
            arrayList.add(unsignedType.m124632l());
        }
        f160847b = CollectionsKt.m123362v1(arrayList);
        UnsignedArrayType[] unsignedArrayTypeArrValues = UnsignedArrayType.values();
        ArrayList arrayList2 = new ArrayList(unsignedArrayTypeArrValues.length);
        for (UnsignedArrayType unsignedArrayType : unsignedArrayTypeArrValues) {
            arrayList2.add(unsignedArrayType.m124628b());
        }
        f160848c = CollectionsKt.m123362v1(arrayList2);
        f160849d = new HashMap<>();
        f160850e = new HashMap<>();
        f160851f = C41077t.m123592l(TuplesKt.m122991a(UnsignedArrayType.f160829f, Name.m127885m("ubyteArrayOf")), TuplesKt.m122991a(UnsignedArrayType.f160830g, Name.m127885m("ushortArrayOf")), TuplesKt.m122991a(UnsignedArrayType.f160831h, Name.m127885m("uintArrayOf")), TuplesKt.m122991a(UnsignedArrayType.f160832i, Name.m127885m("ulongArrayOf")));
        UnsignedType[] unsignedTypeArrValues2 = UnsignedType.values();
        LinkedHashSet linkedHashSet = new LinkedHashSet();
        for (UnsignedType unsignedType2 : unsignedTypeArrValues2) {
            linkedHashSet.add(unsignedType2.m124630b().m127845h());
        }
        f160852g = linkedHashSet;
        for (UnsignedType unsignedType3 : UnsignedType.values()) {
            f160849d.put(unsignedType3.m124630b(), unsignedType3.m124631i());
            f160850e.put(unsignedType3.m124631i(), unsignedType3.m124630b());
        }
    }

    private UnsignedTypes() {
    }

    @JvmStatic
    /* renamed from: d */
    public static final boolean m124633d(@NotNull KotlinType type) {
        ClassifierDescriptor classifierDescriptorMo124677c;
        Intrinsics.checkNotNullParameter(type, "type");
        if (TypeUtils.m129721w(type) || (classifierDescriptorMo124677c = type.mo128792M0().mo124677c()) == null) {
            return false;
        }
        return f160846a.m124636c(classifierDescriptorMo124677c);
    }

    /* renamed from: a */
    public final ClassId m124634a(@NotNull ClassId arrayClassId) {
        Intrinsics.checkNotNullParameter(arrayClassId, "arrayClassId");
        return f160849d.get(arrayClassId);
    }

    /* renamed from: b */
    public final boolean m124635b(@NotNull Name name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return f160852g.contains(name);
    }

    /* renamed from: c */
    public final boolean m124636c(@NotNull DeclarationDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        DeclarationDescriptor declarationDescriptorMo124658b = descriptor.mo124658b();
        return (declarationDescriptorMo124658b instanceof PackageFragmentDescriptor) && Intrinsics.m123810e(((PackageFragmentDescriptor) declarationDescriptorMo124658b).mo124932e(), StandardNames.f160701A) && f160847b.contains(descriptor.getName());
    }
}
