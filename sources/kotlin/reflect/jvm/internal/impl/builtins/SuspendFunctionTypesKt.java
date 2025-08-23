package kotlin.reflect.jvm.internal.impl.builtins;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.collections.C41062e;
import kotlin.collections.C41064g;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.annotations.Annotations;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.EmptyPackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.MutableClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.TypeParameterDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.storage.LockBasedStorageManager;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.KotlinTypeFactory;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.reflect.jvm.internal.impl.types.TypeAttributes;
import kotlin.reflect.jvm.internal.impl.types.TypeConstructor;
import kotlin.reflect.jvm.internal.impl.types.TypeProjection;
import kotlin.reflect.jvm.internal.impl.types.Variance;
import kotlin.reflect.jvm.internal.impl.types.error.ErrorUtils;
import kotlin.reflect.jvm.internal.impl.types.typeUtil.TypeUtilsKt;
import org.jetbrains.annotations.NotNull;

/* compiled from: suspendFunctionTypes.kt */
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class SuspendFunctionTypesKt {

    /* renamed from: a */
    @NotNull
    public static final MutableClassDescriptor f160828a;

    static {
        EmptyPackageFragmentDescriptor emptyPackageFragmentDescriptor = new EmptyPackageFragmentDescriptor(ErrorUtils.f164040a.m129907i(), StandardNames.f160727s);
        ClassKind classKind = ClassKind.f160971f;
        Name nameM127858g = StandardNames.f160730v.m127858g();
        SourceElement sourceElement = SourceElement.f161032a;
        StorageManager storageManager = LockBasedStorageManager.f163697e;
        MutableClassDescriptor mutableClassDescriptor = new MutableClassDescriptor(emptyPackageFragmentDescriptor, classKind, false, false, nameM127858g, sourceElement, storageManager);
        mutableClassDescriptor.m125207M0(Modality.f161007h);
        mutableClassDescriptor.m125209O0(DescriptorVisibilities.f160985e);
        mutableClassDescriptor.m125208N0(C41062e.m123518e(TypeParameterDescriptorImpl.m125292R0(mutableClassDescriptor, Annotations.f161070o0.m125012b(), false, Variance.f163860i, Name.m127885m("T"), 0, storageManager)));
        mutableClassDescriptor.m125205K0();
        f160828a = mutableClassDescriptor;
    }

    @NotNull
    /* renamed from: a */
    public static final SimpleType m124626a(@NotNull KotlinType suspendFunType) {
        Intrinsics.checkNotNullParameter(suspendFunType, "suspendFunType");
        FunctionTypesKt.m124505r(suspendFunType);
        KotlinBuiltIns kotlinBuiltInsM129941n = TypeUtilsKt.m129941n(suspendFunType);
        Annotations annotations = suspendFunType.getAnnotations();
        KotlinType kotlinTypeM124498k = FunctionTypesKt.m124498k(suspendFunType);
        List<KotlinType> listM124492e = FunctionTypesKt.m124492e(suspendFunType);
        List<TypeProjection> listM124500m = FunctionTypesKt.m124500m(suspendFunType);
        ArrayList arrayList = new ArrayList(C41064g.m123540y(listM124500m, 10));
        Iterator<T> it = listM124500m.iterator();
        while (it.hasNext()) {
            arrayList.add(((TypeProjection) it.next()).getType());
        }
        TypeAttributes typeAttributesM129618j = TypeAttributes.f163804e.m129618j();
        TypeConstructor typeConstructorMo124665o = f160828a.mo124665o();
        Intrinsics.checkNotNullExpressionValue(typeConstructorMo124665o, "getTypeConstructor(...)");
        List listW0 = CollectionsKt.m123320W0(arrayList, KotlinTypeFactory.m129543m(typeAttributesM129618j, typeConstructorMo124665o, C41062e.m123518e(TypeUtilsKt.m129931d(FunctionTypesKt.m124499l(suspendFunType))), false, null, 16, null));
        SimpleType simpleTypeM124556I = TypeUtilsKt.m129941n(suspendFunType).m124556I();
        Intrinsics.checkNotNullExpressionValue(simpleTypeM124556I, "getNullableAnyType(...)");
        return FunctionTypesKt.m124489b(kotlinBuiltInsM129941n, annotations, kotlinTypeM124498k, listM124492e, listW0, null, simpleTypeM124556I, (128 & 128) != 0 ? false : false).mo126120T0(suspendFunType.mo126119N0());
    }
}
