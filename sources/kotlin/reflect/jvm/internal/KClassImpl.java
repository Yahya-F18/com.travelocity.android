package kotlin.reflect.jvm.internal;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import io.ably.lib.transport.Defaults;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.lang.reflect.Type;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.collections.C41062e;
import kotlin.collections.C41063f;
import kotlin.collections.C41064g;
import kotlin.collections.C41081x;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.FunctionReference;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.jvm.internal.TypeIntrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.KDeclarationContainerImpl;
import kotlin.reflect.jvm.internal.ReflectProperties;
import kotlin.reflect.jvm.internal.impl.builtins.CompanionObjectMapping;
import kotlin.reflect.jvm.internal.impl.builtins.CompanionObjectMappingUtilsKt;
import kotlin.reflect.jvm.internal.impl.builtins.KotlinBuiltIns;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassKind;
import kotlin.reflect.jvm.internal.impl.descriptors.ClassifierDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.FindClassInModuleKt;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.Modality;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.SourceElement;
import kotlin.reflect.jvm.internal.impl.descriptors.TypeParameterDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.ClassDescriptorImpl;
import kotlin.reflect.jvm.internal.impl.descriptors.impl.EmptyPackageFragmentDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.ReflectKotlinClass;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.RuntimeModuleData;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.incremental.components.NoLookupLocation;
import kotlin.reflect.jvm.internal.impl.load.kotlin.header.KotlinClassHeader;
import kotlin.reflect.jvm.internal.impl.metadata.ProtoBuf;
import kotlin.reflect.jvm.internal.impl.metadata.deserialization.ProtoBufUtilKt;
import kotlin.reflect.jvm.internal.impl.metadata.jvm.JvmProtoBuf;
import kotlin.reflect.jvm.internal.impl.name.ClassId;
import kotlin.reflect.jvm.internal.impl.name.FqName;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.protobuf.GeneratedMessageLite;
import kotlin.reflect.jvm.internal.impl.resolve.DescriptorUtils;
import kotlin.reflect.jvm.internal.impl.resolve.descriptorUtil.DescriptorUtilsKt;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.GivenFunctionsMemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope;
import kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.MemberDeserializer;
import kotlin.reflect.jvm.internal.impl.serialization.deserialization.descriptors.DeserializedClassDescriptor;
import kotlin.reflect.jvm.internal.impl.storage.StorageManager;
import kotlin.reflect.jvm.internal.impl.types.KotlinType;
import kotlin.reflect.jvm.internal.impl.types.SimpleType;
import kotlin.text.C41405k;
import kotlin.text.StringsKt;
import nu3.C56187a0;
import nu3.C56191b0;
import nu3.C56195c0;
import nu3.C56198d0;
import nu3.C56201e0;
import nu3.C56204f0;
import nu3.C56207g0;
import nu3.C56210h0;
import nu3.C56213i0;
import nu3.C56216j0;
import nu3.C56219k0;
import nu3.C56222l0;
import nu3.C56225m0;
import nu3.C56242s;
import nu3.C56245t;
import nu3.C56248u;
import nu3.C56251v;
import nu3.C56254w;
import nu3.C56257x;
import nu3.C56260y;
import nu3.C56263z;
import org.jetbrains.annotations.NotNull;

/* compiled from: KClassImpl.kt */
@Metadata(m122959d1 = {"\u0000\u0082\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0006\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u000f\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0000\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u00032\b\u0012\u0004\u0012\u00028\u00000\u00042\u00020\u00052\u00020\u0006:\u0001JB\u0015\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0010\u0010\u0011J\u001f\u0010\u0002\u001a\u00020\u000f2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0002\u0010\u0011J\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0016\u0010\u0017J\u001d\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00180\u00142\u0006\u0010\u0013\u001a\u00020\u0012H\u0016¢\u0006\u0004\b\u0019\u0010\u0017J\u0019\u0010\u001c\u001a\u0004\u0018\u00010\u00152\u0006\u0010\u001b\u001a\u00020\u001aH\u0016¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010 \u001a\u00020\u001f2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u0016¢\u0006\u0004\b \u0010!J\u001a\u0010#\u001a\u00020\u001f2\b\u0010\"\u001a\u0004\u0018\u00010\u0001H\u0096\u0002¢\u0006\u0004\b#\u0010!J\u000f\u0010$\u001a\u00020\u001aH\u0016¢\u0006\u0004\b$\u0010%J\u000f\u0010'\u001a\u00020&H\u0016¢\u0006\u0004\b'\u0010(R \u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0016X\u0096\u0004¢\u0006\f\n\u0004\b)\u0010*\u001a\u0004\b+\u0010,R'\u00103\u001a\u0012\u0012\u000e\u0012\f0.R\b\u0012\u0004\u0012\u00028\u00000\u00000-8\u0006¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b1\u00102R\u001a\u00107\u001a\b\u0012\u0004\u0012\u0002040\u00148VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b5\u00106R\u0016\u00109\u001a\u0004\u0018\u00010&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b8\u0010(R\u0016\u0010;\u001a\u0004\u0018\u00010&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b:\u0010(R\u0014\u0010>\u001a\u00020\u001f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b<\u0010=R\u0014\u0010A\u001a\u00020\u000f8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b?\u0010@R\u0014\u0010\f\u001a\u00020\u000b8BX\u0082\u0004¢\u0006\u0006\u001a\u0004\bB\u0010CR\u0014\u0010G\u001a\u00020D8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bE\u0010FR\u0014\u0010I\u001a\u00020D8@X\u0080\u0004¢\u0006\u0006\u001a\u0004\bH\u0010F¨\u0006K"}, m122960d2 = {"Lkotlin/reflect/jvm/internal/KClassImpl;", "", "T", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "Lkotlin/reflect/KClass;", "Lkotlin/reflect/jvm/internal/KClassifierImpl;", "Lkotlin/reflect/jvm/internal/KTypeParameterOwnerImpl;", "Ljava/lang/Class;", "jClass", "<init>", "(Ljava/lang/Class;)V", "Lkotlin/reflect/jvm/internal/impl/name/ClassId;", "classId", "Lkotlin/reflect/jvm/internal/impl/descriptors/runtime/components/RuntimeModuleData;", "moduleData", "Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;", "U", "(Lkotlin/reflect/jvm/internal/impl/name/ClassId;Lkotlin/reflect/jvm/internal/impl/descriptors/runtime/components/RuntimeModuleData;)Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;", "Lkotlin/reflect/jvm/internal/impl/name/Name;", "name", "", "Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "K", "(Lkotlin/reflect/jvm/internal/impl/name/Name;)Ljava/util/Collection;", "Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "G", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "H", "(I)Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "value", "", "x", "(Ljava/lang/Object;)Z", "other", "equals", "hashCode", "()I", "", "toString", "()Ljava/lang/String;", "g", "Ljava/lang/Class;", "b", "()Ljava/lang/Class;", "Lkotlin/Lazy;", "Lkotlin/reflect/jvm/internal/KClassImpl$Data;", "h", "Lkotlin/Lazy;", "X", "()Lkotlin/Lazy;", "data", "Lkotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;", "F", "()Ljava/util/Collection;", "constructorDescriptors", "y", "simpleName", "w", "qualifiedName", Defaults.ABLY_VERSION_PARAM, "()Z", "isValue", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", "descriptor", "getClassId", "()Lorg/jetbrains/kotlin/name/ClassId;", "Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;", "getMemberScope$kotlin_reflection", "()Lorg/jetbrains/kotlin/resolve/scopes/MemberScope;", "memberScope", "getStaticScope$kotlin_reflection", "staticScope", "Data", "kotlin-reflection"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes11.dex */
public final class KClassImpl<T> extends KDeclarationContainerImpl implements KClass<T>, KClassifierImpl, KTypeParameterOwnerImpl {

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Class<T> jClass;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Lazy<KClassImpl<T>.Data> data;

    /* compiled from: KClassImpl.kt */
    @Metadata(m122959d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\u0010\u001b\n\u0002\b\u000b\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0086\u0004\u0018\u00002\u00060\u0001R\u00020\u0002B\u0007¢\u0006\u0004\b\u0003\u0010\u0004J\u001b\u0010\b\u001a\u00020\u00072\n\u0010\u0006\u001a\u0006\u0012\u0002\b\u00030\u0005H\u0002¢\u0006\u0004\b\b\u0010\tR\u001b\u0010\u000f\u001a\u00020\n8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000eR!\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00110\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0012\u0010\f\u001a\u0004\b\u0013\u0010\u0014R\u001d\u0010\u0019\u001a\u0004\u0018\u00010\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0016\u0010\f\u001a\u0004\b\u0017\u0010\u0018R\u001d\u0010\u001c\u001a\u0004\u0018\u00010\u00078FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u001a\u0010\f\u001a\u0004\b\u001b\u0010\u0018R-\u0010$\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u001e0\u001d8FX\u0086\u0084\u0002¢\u0006\u0012\n\u0004\b\u001f\u0010\f\u0012\u0004\b\"\u0010#\u001a\u0004\b \u0010!R%\u0010(\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030%0\u001d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b&\u0010\f\u001a\u0004\b'\u0010!R#\u0010.\u001a\u0004\u0018\u00018\u00008FX\u0086\u0084\u0002¢\u0006\u0012\n\u0004\b)\u0010*\u0012\u0004\b-\u0010#\u001a\u0004\b+\u0010,R!\u00102\u001a\b\u0012\u0004\u0012\u00020/0\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b0\u0010\f\u001a\u0004\b1\u0010\u0014R!\u00106\u001a\b\u0012\u0004\u0012\u0002030\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b4\u0010\f\u001a\u0004\b5\u0010\u0014R)\u00109\u001a\u0010\u0012\f\u0012\n\u0012\u0006\b\u0001\u0012\u00028\u00000%0\u00108FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b7\u0010\f\u001a\u0004\b8\u0010\u0014R%\u0010=\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030:0\u001d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b;\u0010\f\u001a\u0004\b<\u0010!R%\u0010@\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030:0\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b>\u0010\f\u001a\u0004\b?\u0010!R%\u0010C\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030:0\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bA\u0010\f\u001a\u0004\bB\u0010!R%\u0010F\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030:0\u001d8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\bD\u0010\f\u001a\u0004\bE\u0010!R%\u0010I\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030:0\u001d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bG\u0010\f\u001a\u0004\bH\u0010!R%\u0010L\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030:0\u001d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bJ\u0010\f\u001a\u0004\bK\u0010!R%\u0010O\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030:0\u001d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bM\u0010\f\u001a\u0004\bN\u0010!R%\u0010R\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030:0\u001d8FX\u0086\u0084\u0002¢\u0006\f\n\u0004\bP\u0010\f\u001a\u0004\bQ\u0010!¨\u0006S"}, m122960d2 = {"Lkotlin/reflect/jvm/internal/KClassImpl$Data;", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$Data;", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "<init>", "(Lkotlin/reflect/jvm/internal/KClassImpl;)V", "Ljava/lang/Class;", "jClass", "", "B", "(Ljava/lang/Class;)Ljava/lang/String;", "Lkotlin/reflect/jvm/internal/impl/descriptors/ClassDescriptor;", "d", "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "getDescriptor", "()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;", "descriptor", "", "", "e", "getAnnotations", "()Ljava/util/List;", "annotations", PhoneLaunchActivity.TAG, "P", "()Ljava/lang/String;", "simpleName", "g", "O", "qualifiedName", "", "Lkotlin/reflect/KFunction;", "h", "getConstructors", "()Ljava/util/Collection;", "getConstructors$annotations", "()V", "constructors", "Lkotlin/reflect/KClass;", "i", "getNestedClasses", "nestedClasses", "j", "Lkotlin/Lazy;", "getObjectInstance", "()Ljava/lang/Object;", "getObjectInstance$annotations", "objectInstance", "Lkotlin/reflect/KTypeParameter;", "k", "getTypeParameters", "typeParameters", "Lkotlin/reflect/KType;", "l", "getSupertypes", "supertypes", "m", "getSealedSubclasses", "sealedSubclasses", "Lkotlin/reflect/jvm/internal/KCallableImpl;", "n", "J", "declaredNonStaticMembers", "o", "K", "declaredStaticMembers", "p", "M", "inheritedNonStaticMembers", "q", "N", "inheritedStaticMembers", "r", "H", "allNonStaticMembers", "s", "I", "allStaticMembers", "t", "getDeclaredMembers", "declaredMembers", "u", "getAllMembers", "allMembers", "kotlin-reflection"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    public final class Data extends KDeclarationContainerImpl.Data {

        /* renamed from: w */
        public static final /* synthetic */ KProperty<Object>[] f160488w = {Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(Data.class), "descriptor", "getDescriptor()Lorg/jetbrains/kotlin/descriptors/ClassDescriptor;")), Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(Data.class), "annotations", "getAnnotations()Ljava/util/List;")), Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(Data.class), "simpleName", "getSimpleName()Ljava/lang/String;")), Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(Data.class), "qualifiedName", "getQualifiedName()Ljava/lang/String;")), Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(Data.class), "constructors", "getConstructors()Ljava/util/Collection;")), Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(Data.class), "nestedClasses", "getNestedClasses()Ljava/util/Collection;")), Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(Data.class), "typeParameters", "getTypeParameters()Ljava/util/List;")), Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(Data.class), "supertypes", "getSupertypes()Ljava/util/List;")), Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(Data.class), "sealedSubclasses", "getSealedSubclasses()Ljava/util/List;")), Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(Data.class), "declaredNonStaticMembers", "getDeclaredNonStaticMembers()Ljava/util/Collection;")), Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(Data.class), "declaredStaticMembers", "getDeclaredStaticMembers()Ljava/util/Collection;")), Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(Data.class), "inheritedNonStaticMembers", "getInheritedNonStaticMembers()Ljava/util/Collection;")), Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(Data.class), "inheritedStaticMembers", "getInheritedStaticMembers()Ljava/util/Collection;")), Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(Data.class), "allNonStaticMembers", "getAllNonStaticMembers()Ljava/util/Collection;")), Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(Data.class), "allStaticMembers", "getAllStaticMembers()Ljava/util/Collection;")), Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(Data.class), "declaredMembers", "getDeclaredMembers()Ljava/util/Collection;")), Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(Data.class), "allMembers", "getAllMembers()Ljava/util/Collection;"))};

        /* renamed from: d, reason: from kotlin metadata */
        @NotNull
        public final ReflectProperties.LazySoftVal descriptor;

        /* renamed from: e, reason: from kotlin metadata */
        @NotNull
        public final ReflectProperties.LazySoftVal annotations;

        /* renamed from: f, reason: from kotlin metadata */
        @NotNull
        public final ReflectProperties.LazySoftVal simpleName;

        /* renamed from: g, reason: from kotlin metadata */
        @NotNull
        public final ReflectProperties.LazySoftVal qualifiedName;

        /* renamed from: h, reason: from kotlin metadata */
        @NotNull
        public final ReflectProperties.LazySoftVal constructors;

        /* renamed from: i, reason: from kotlin metadata */
        @NotNull
        public final ReflectProperties.LazySoftVal nestedClasses;

        /* renamed from: j, reason: from kotlin metadata */
        @NotNull
        public final Lazy objectInstance;

        /* renamed from: k, reason: from kotlin metadata */
        @NotNull
        public final ReflectProperties.LazySoftVal typeParameters;

        /* renamed from: l, reason: from kotlin metadata */
        @NotNull
        public final ReflectProperties.LazySoftVal supertypes;

        /* renamed from: m, reason: from kotlin metadata */
        @NotNull
        public final ReflectProperties.LazySoftVal sealedSubclasses;

        /* renamed from: n, reason: from kotlin metadata */
        @NotNull
        public final ReflectProperties.LazySoftVal declaredNonStaticMembers;

        /* renamed from: o, reason: from kotlin metadata */
        @NotNull
        public final ReflectProperties.LazySoftVal declaredStaticMembers;

        /* renamed from: p, reason: from kotlin metadata */
        @NotNull
        public final ReflectProperties.LazySoftVal inheritedNonStaticMembers;

        /* renamed from: q, reason: from kotlin metadata */
        @NotNull
        public final ReflectProperties.LazySoftVal inheritedStaticMembers;

        /* renamed from: r, reason: from kotlin metadata */
        @NotNull
        public final ReflectProperties.LazySoftVal allNonStaticMembers;

        /* renamed from: s, reason: from kotlin metadata */
        @NotNull
        public final ReflectProperties.LazySoftVal allStaticMembers;

        /* renamed from: t, reason: from kotlin metadata */
        @NotNull
        public final ReflectProperties.LazySoftVal declaredMembers;

        /* renamed from: u, reason: from kotlin metadata */
        @NotNull
        public final ReflectProperties.LazySoftVal allMembers;

        public Data() {
            super();
            this.descriptor = ReflectProperties.m124355c(new C56245t(KClassImpl.this));
            this.annotations = ReflectProperties.m124355c(new C56201e0(this));
            this.simpleName = ReflectProperties.m124355c(new C56204f0(KClassImpl.this, this));
            this.qualifiedName = ReflectProperties.m124355c(new C56207g0(KClassImpl.this));
            this.constructors = ReflectProperties.m124355c(new C56210h0(KClassImpl.this));
            this.nestedClasses = ReflectProperties.m124355c(new C56213i0(this));
            this.objectInstance = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159890e, new C56216j0(this, KClassImpl.this));
            this.typeParameters = ReflectProperties.m124355c(new C56219k0(this, KClassImpl.this));
            this.supertypes = ReflectProperties.m124355c(new C56222l0(this, KClassImpl.this));
            this.sealedSubclasses = ReflectProperties.m124355c(new C56225m0(this));
            this.declaredNonStaticMembers = ReflectProperties.m124355c(new C56248u(KClassImpl.this));
            this.declaredStaticMembers = ReflectProperties.m124355c(new C56251v(KClassImpl.this));
            this.inheritedNonStaticMembers = ReflectProperties.m124355c(new C56254w(KClassImpl.this));
            this.inheritedStaticMembers = ReflectProperties.m124355c(new C56257x(KClassImpl.this));
            this.allNonStaticMembers = ReflectProperties.m124355c(new C56260y(this));
            this.allStaticMembers = ReflectProperties.m124355c(new C56263z(this));
            this.declaredMembers = ReflectProperties.m124355c(new C56187a0(this));
            this.allMembers = ReflectProperties.m124355c(new C56191b0(this));
        }

        /* renamed from: A */
        public static final List m124146A(Data data) {
            return UtilKt.m124390e(data.m124191L());
        }

        /* renamed from: C */
        public static final List m124147C(KClassImpl kClassImpl) {
            Collection<ConstructorDescriptor> collectionMo124055F = kClassImpl.mo124055F();
            ArrayList arrayList = new ArrayList(C41064g.m123540y(collectionMo124055F, 10));
            Iterator<T> it = collectionMo124055F.iterator();
            while (it.hasNext()) {
                arrayList.add(new KFunctionImpl(kClassImpl, (ConstructorDescriptor) it.next()));
            }
            return arrayList;
        }

        /* renamed from: D */
        public static final List m124148D(Data data) {
            return CollectionsKt.m123319V0(data.m124189J(), data.m124190K());
        }

        /* renamed from: E */
        public static final Collection m124149E(KClassImpl kClassImpl) {
            return kClassImpl.m124208I(kClassImpl.m124144Z(), KDeclarationContainerImpl.MemberBelonginess.f160516d);
        }

        /* renamed from: F */
        public static final Collection m124150F(KClassImpl kClassImpl) {
            return kClassImpl.m124208I(kClassImpl.m124145a0(), KDeclarationContainerImpl.MemberBelonginess.f160516d);
        }

        /* renamed from: G */
        public static final ClassDescriptor m124151G(KClassImpl kClassImpl) {
            ClassId classIdM124141W = kClassImpl.m124141W();
            RuntimeModuleData runtimeModuleDataM124224b = kClassImpl.m124142X().getValue().m124224b();
            ClassDescriptor classDescriptorM129061b = (classIdM124141W.m127846i() && kClassImpl.mo123786b().isAnnotationPresent(Metadata.class)) ? runtimeModuleDataM124224b.m125335a().m129061b(classIdM124141W) : FindClassInModuleKt.m124876b(runtimeModuleDataM124224b.m125336b(), classIdM124141W);
            return classDescriptorM129061b == null ? kClassImpl.m124140U(classIdM124141W, runtimeModuleDataM124224b) : classDescriptorM129061b;
        }

        /* renamed from: Q */
        public static final Collection m124152Q(KClassImpl kClassImpl) {
            return kClassImpl.m124208I(kClassImpl.m124144Z(), KDeclarationContainerImpl.MemberBelonginess.f160517e);
        }

        /* renamed from: R */
        public static final Collection m124153R(KClassImpl kClassImpl) {
            return kClassImpl.m124208I(kClassImpl.m124145a0(), KDeclarationContainerImpl.MemberBelonginess.f160517e);
        }

        /* renamed from: S */
        public static final List m124154S(Data data) {
            Collection collectionM128978a = ResolutionScope.DefaultImpls.m128978a(data.m124191L().mo124821H(), null, null, 3, null);
            ArrayList<DeclarationDescriptor> arrayList = new ArrayList();
            for (T t14 : collectionM128978a) {
                if (!DescriptorUtils.m128585B((DeclarationDescriptor) t14)) {
                    arrayList.add(t14);
                }
            }
            ArrayList arrayList2 = new ArrayList();
            for (DeclarationDescriptor declarationDescriptor : arrayList) {
                ClassDescriptor classDescriptor = declarationDescriptor instanceof ClassDescriptor ? (ClassDescriptor) declarationDescriptor : null;
                Class<?> clsM124402q = classDescriptor != null ? UtilKt.m124402q(classDescriptor) : null;
                KClassImpl kClassImpl = clsM124402q != null ? new KClassImpl(clsM124402q) : null;
                if (kClassImpl != null) {
                    arrayList2.add(kClassImpl);
                }
            }
            return arrayList2;
        }

        /* renamed from: T */
        public static final Object m124155T(Data data, KClassImpl kClassImpl) throws IllegalAccessException, IllegalArgumentException {
            ClassDescriptor classDescriptorM124191L = data.m124191L();
            if (classDescriptorM124191L.mo124659h() != ClassKind.f160975j) {
                return null;
            }
            Object obj = ((!classDescriptorM124191L.mo124664n0() || CompanionObjectMappingUtilsKt.m124483a(CompanionObjectMapping.f160653a, classDescriptorM124191L)) ? kClassImpl.mo123786b().getDeclaredField("INSTANCE") : kClassImpl.mo123786b().getEnclosingClass().getDeclaredField(classDescriptorM124191L.getName().m127888b())).get(null);
            Intrinsics.m123813h(obj, "null cannot be cast to non-null type T of kotlin.reflect.jvm.internal.KClassImpl.Data.objectInstance_delegate$lambda$11");
            return obj;
        }

        /* renamed from: U */
        public static final String m124156U(KClassImpl kClassImpl) {
            if (kClassImpl.mo123786b().isAnonymousClass()) {
                return null;
            }
            ClassId classIdM124141W = kClassImpl.m124141W();
            if (classIdM124141W.m127846i()) {
                return null;
            }
            return classIdM124141W.m127839a().m127853b();
        }

        /* renamed from: V */
        public static final List m124157V(Data data) {
            Collection<ClassDescriptor> collectionMo124655X = data.m124191L().mo124655X();
            Intrinsics.checkNotNullExpressionValue(collectionMo124655X, "getSealedSubclasses(...)");
            ArrayList arrayList = new ArrayList();
            for (ClassDescriptor classDescriptor : collectionMo124655X) {
                Intrinsics.m123813h(classDescriptor, "null cannot be cast to non-null type org.jetbrains.kotlin.descriptors.ClassDescriptor");
                Class<?> clsM124402q = UtilKt.m124402q(classDescriptor);
                KClassImpl kClassImpl = clsM124402q != null ? new KClassImpl(clsM124402q) : null;
                if (kClassImpl != null) {
                    arrayList.add(kClassImpl);
                }
            }
            return arrayList;
        }

        /* renamed from: W */
        public static final String m124158W(KClassImpl kClassImpl, Data data) {
            if (kClassImpl.mo123786b().isAnonymousClass()) {
                return null;
            }
            ClassId classIdM124141W = kClassImpl.m124141W();
            if (classIdM124141W.m127846i()) {
                return data.m124186B(kClassImpl.mo123786b());
            }
            String strM127888b = classIdM124141W.m127845h().m127888b();
            Intrinsics.checkNotNullExpressionValue(strM127888b, "asString(...)");
            return strM127888b;
        }

        /* renamed from: X */
        public static final List m124159X(Data data, KClassImpl kClassImpl) {
            Collection<KotlinType> collectionMo125053f = data.m124191L().mo124665o().mo125053f();
            Intrinsics.checkNotNullExpressionValue(collectionMo125053f, "getSupertypes(...)");
            ArrayList arrayList = new ArrayList(collectionMo125053f.size());
            for (KotlinType kotlinType : collectionMo125053f) {
                Intrinsics.m123812g(kotlinType);
                arrayList.add(new KTypeImpl(kotlinType, new C56195c0(kotlinType, data, kClassImpl)));
            }
            if (!KotlinBuiltIns.m124542u0(data.m124191L())) {
                if (arrayList.isEmpty()) {
                    SimpleType simpleTypeM124574i = DescriptorUtilsKt.m128883m(data.m124191L()).m124574i();
                    Intrinsics.checkNotNullExpressionValue(simpleTypeM124574i, "getAnyType(...)");
                    arrayList.add(new KTypeImpl(simpleTypeM124574i, C56198d0.f223065d));
                } else {
                    Iterator<T> it = arrayList.iterator();
                    while (it.hasNext()) {
                        ClassKind classKindMo124659h = DescriptorUtils.m128601e(((KTypeImpl) it.next()).getType()).mo124659h();
                        Intrinsics.checkNotNullExpressionValue(classKindMo124659h, "getKind(...)");
                        if (classKindMo124659h != ClassKind.f160971f && classKindMo124659h != ClassKind.f160974i) {
                            break;
                        }
                    }
                    SimpleType simpleTypeM124574i2 = DescriptorUtilsKt.m128883m(data.m124191L()).m124574i();
                    Intrinsics.checkNotNullExpressionValue(simpleTypeM124574i2, "getAnyType(...)");
                    arrayList.add(new KTypeImpl(simpleTypeM124574i2, C56198d0.f223065d));
                }
            }
            return kotlin.reflect.jvm.internal.impl.utils.CollectionsKt.m130025c(arrayList);
        }

        /* renamed from: Y */
        public static final Type m124160Y(KotlinType kotlinType, Data data, KClassImpl kClassImpl) {
            ClassifierDescriptor classifierDescriptorMo124677c = kotlinType.mo128792M0().mo124677c();
            if (!(classifierDescriptorMo124677c instanceof ClassDescriptor)) {
                throw new KotlinReflectionInternalError("Supertype not a class: " + classifierDescriptorMo124677c);
            }
            Class<?> clsM124402q = UtilKt.m124402q((ClassDescriptor) classifierDescriptorMo124677c);
            if (clsM124402q == null) {
                throw new KotlinReflectionInternalError("Unsupported superclass of " + data + ": " + classifierDescriptorMo124677c);
            }
            if (Intrinsics.m123810e(kClassImpl.mo123786b().getSuperclass(), clsM124402q)) {
                Type genericSuperclass = kClassImpl.mo123786b().getGenericSuperclass();
                Intrinsics.m123812g(genericSuperclass);
                return genericSuperclass;
            }
            Class<?>[] interfaces = kClassImpl.mo123786b().getInterfaces();
            Intrinsics.checkNotNullExpressionValue(interfaces, "getInterfaces(...)");
            int iM123265k0 = ArraysKt___ArraysKt.m123265k0(interfaces, clsM124402q);
            if (iM123265k0 >= 0) {
                Type type = kClassImpl.mo123786b().getGenericInterfaces()[iM123265k0];
                Intrinsics.m123812g(type);
                return type;
            }
            throw new KotlinReflectionInternalError("No superclass of " + data + " in Java reflection for " + classifierDescriptorMo124677c);
        }

        /* renamed from: Z */
        public static final Type m124161Z() {
            return Object.class;
        }

        /* renamed from: a0 */
        public static final List m124162a0(Data data, KClassImpl kClassImpl) {
            List<TypeParameterDescriptor> listMo124670u = data.m124191L().mo124670u();
            Intrinsics.checkNotNullExpressionValue(listMo124670u, "getDeclaredTypeParameters(...)");
            List<TypeParameterDescriptor> list = listMo124670u;
            ArrayList arrayList = new ArrayList(C41064g.m123540y(list, 10));
            for (TypeParameterDescriptor typeParameterDescriptor : list) {
                Intrinsics.m123812g(typeParameterDescriptor);
                arrayList.add(new KTypeParameterImpl(kClassImpl, typeParameterDescriptor));
            }
            return arrayList;
        }

        /* renamed from: x */
        public static final List m124183x(Data data) {
            return CollectionsKt.m123319V0(data.m124187H(), data.m124188I());
        }

        /* renamed from: y */
        public static final List m124184y(Data data) {
            return CollectionsKt.m123319V0(data.m124189J(), data.m124192M());
        }

        /* renamed from: z */
        public static final List m124185z(Data data) {
            return CollectionsKt.m123319V0(data.m124190K(), data.m124193N());
        }

        /* renamed from: B */
        public final String m124186B(Class<?> jClass) {
            String simpleName = jClass.getSimpleName();
            Method enclosingMethod = jClass.getEnclosingMethod();
            if (enclosingMethod != null) {
                Intrinsics.m123812g(simpleName);
                return StringsKt.m130322e1(simpleName, enclosingMethod.getName() + '$', null, 2, null);
            }
            Constructor<?> enclosingConstructor = jClass.getEnclosingConstructor();
            if (enclosingConstructor == null) {
                Intrinsics.m123812g(simpleName);
                return StringsKt.m130320d1(simpleName, '$', null, 2, null);
            }
            Intrinsics.m123812g(simpleName);
            return StringsKt.m130322e1(simpleName, enclosingConstructor.getName() + '$', null, 2, null);
        }

        @NotNull
        /* renamed from: H */
        public final Collection<KCallableImpl<?>> m124187H() {
            T tM124358g = this.allNonStaticMembers.m124358g(this, f160488w[13]);
            Intrinsics.checkNotNullExpressionValue(tM124358g, "getValue(...)");
            return (Collection) tM124358g;
        }

        @NotNull
        /* renamed from: I */
        public final Collection<KCallableImpl<?>> m124188I() {
            T tM124358g = this.allStaticMembers.m124358g(this, f160488w[14]);
            Intrinsics.checkNotNullExpressionValue(tM124358g, "getValue(...)");
            return (Collection) tM124358g;
        }

        @NotNull
        /* renamed from: J */
        public final Collection<KCallableImpl<?>> m124189J() {
            T tM124358g = this.declaredNonStaticMembers.m124358g(this, f160488w[9]);
            Intrinsics.checkNotNullExpressionValue(tM124358g, "getValue(...)");
            return (Collection) tM124358g;
        }

        /* renamed from: K */
        public final Collection<KCallableImpl<?>> m124190K() {
            T tM124358g = this.declaredStaticMembers.m124358g(this, f160488w[10]);
            Intrinsics.checkNotNullExpressionValue(tM124358g, "getValue(...)");
            return (Collection) tM124358g;
        }

        @NotNull
        /* renamed from: L */
        public final ClassDescriptor m124191L() {
            T tM124358g = this.descriptor.m124358g(this, f160488w[0]);
            Intrinsics.checkNotNullExpressionValue(tM124358g, "getValue(...)");
            return (ClassDescriptor) tM124358g;
        }

        /* renamed from: M */
        public final Collection<KCallableImpl<?>> m124192M() {
            T tM124358g = this.inheritedNonStaticMembers.m124358g(this, f160488w[11]);
            Intrinsics.checkNotNullExpressionValue(tM124358g, "getValue(...)");
            return (Collection) tM124358g;
        }

        /* renamed from: N */
        public final Collection<KCallableImpl<?>> m124193N() {
            T tM124358g = this.inheritedStaticMembers.m124358g(this, f160488w[12]);
            Intrinsics.checkNotNullExpressionValue(tM124358g, "getValue(...)");
            return (Collection) tM124358g;
        }

        /* renamed from: O */
        public final String m124194O() {
            return (String) this.qualifiedName.m124358g(this, f160488w[3]);
        }

        /* renamed from: P */
        public final String m124195P() {
            return (String) this.simpleName.m124358g(this, f160488w[2]);
        }
    }

    /* compiled from: KClassImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    public /* synthetic */ class WhenMappings {

        /* renamed from: a */
        public static final /* synthetic */ int[] f160508a;

        static {
            int[] iArr = new int[KotlinClassHeader.Kind.values().length];
            try {
                iArr[KotlinClassHeader.Kind.f162066i.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[KotlinClassHeader.Kind.f162068k.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[KotlinClassHeader.Kind.f162069l.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[KotlinClassHeader.Kind.f162067j.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[KotlinClassHeader.Kind.f162064g.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[KotlinClassHeader.Kind.f162065h.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f160508a = iArr;
        }
    }

    /* compiled from: KClassImpl.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kotlin.reflect.jvm.internal.KClassImpl$a */
    public /* synthetic */ class C41128a extends FunctionReference implements Function2<MemberDeserializer, ProtoBuf.Property, PropertyDescriptor> {

        /* renamed from: d */
        public static final C41128a f160509d = new C41128a();

        public C41128a() {
            super(2);
        }

        @Override // kotlin.jvm.internal.CallableReference, kotlin.reflect.KCallable
        public final String getName() {
            return "loadProperty";
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final KDeclarationContainer getOwner() {
            return Reflection.m123839c(MemberDeserializer.class);
        }

        @Override // kotlin.jvm.internal.CallableReference
        public final String getSignature() {
            return "loadProperty(Lorg/jetbrains/kotlin/metadata/ProtoBuf$Property;)Lorg/jetbrains/kotlin/descriptors/PropertyDescriptor;";
        }

        @Override // kotlin.jvm.functions.Function2
        /* renamed from: r, reason: merged with bridge method [inline-methods] */
        public final PropertyDescriptor invoke(MemberDeserializer p04, ProtoBuf.Property p14) {
            Intrinsics.checkNotNullParameter(p04, "p0");
            Intrinsics.checkNotNullParameter(p14, "p1");
            return p04.m129138u(p14);
        }
    }

    public KClassImpl(@NotNull Class<T> jClass) {
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        this.jClass = jClass;
        this.data = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159890e, new C56242s(this));
    }

    /* renamed from: V */
    public static final Data m124138V(KClassImpl kClassImpl) {
        return new Data();
    }

    @Override // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    @NotNull
    /* renamed from: F */
    public Collection<ConstructorDescriptor> mo124055F() {
        ClassDescriptor descriptor = getDescriptor();
        if (descriptor.mo124659h() == ClassKind.f160971f || descriptor.mo124659h() == ClassKind.f160975j) {
            return C41063f.m123527n();
        }
        Collection<ClassConstructorDescriptor> collectionMo124666p = descriptor.mo124666p();
        Intrinsics.checkNotNullExpressionValue(collectionMo124666p, "getConstructors(...)");
        return collectionMo124666p;
    }

    @Override // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    @NotNull
    /* renamed from: G */
    public Collection<FunctionDescriptor> mo124056G(@NotNull Name name) {
        Intrinsics.checkNotNullParameter(name, "name");
        MemberScope memberScopeM124144Z = m124144Z();
        NoLookupLocation noLookupLocation = NoLookupLocation.f161472k;
        return CollectionsKt.m123319V0(memberScopeM124144Z.mo125094b(name, noLookupLocation), m124145a0().mo125094b(name, noLookupLocation));
    }

    @Override // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    /* renamed from: H */
    public PropertyDescriptor mo124057H(int index) {
        Class<?> declaringClass;
        if (Intrinsics.m123810e(mo123786b().getSimpleName(), "DefaultImpls") && (declaringClass = mo123786b().getDeclaringClass()) != null && declaringClass.isInterface()) {
            KClass kClassM123765e = JvmClassMappingKt.m123765e(declaringClass);
            Intrinsics.m123813h(kClassM123765e, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<*>");
            return ((KClassImpl) kClassM123765e).mo124057H(index);
        }
        ClassDescriptor descriptor = getDescriptor();
        DeserializedClassDescriptor deserializedClassDescriptor = descriptor instanceof DeserializedClassDescriptor ? (DeserializedClassDescriptor) descriptor : null;
        if (deserializedClassDescriptor != null) {
            ProtoBuf.Class classM129225e1 = deserializedClassDescriptor.m129225e1();
            GeneratedMessageLite.GeneratedExtension<ProtoBuf.Class, List<ProtoBuf.Property>> classLocalVariable = JvmProtoBuf.f162734j;
            Intrinsics.checkNotNullExpressionValue(classLocalVariable, "classLocalVariable");
            ProtoBuf.Property property = (ProtoBuf.Property) ProtoBufUtilKt.m127612b(classM129225e1, classLocalVariable, index);
            if (property != null) {
                return (PropertyDescriptor) UtilKt.m124393h(mo123786b(), property, deserializedClassDescriptor.m129224d1().m129095g(), deserializedClassDescriptor.m129224d1().m129098j(), deserializedClassDescriptor.m129227g1(), C41128a.f160509d);
            }
        }
        return null;
    }

    @Override // kotlin.reflect.jvm.internal.KDeclarationContainerImpl
    @NotNull
    /* renamed from: K */
    public Collection<PropertyDescriptor> mo124058K(@NotNull Name name) {
        Intrinsics.checkNotNullParameter(name, "name");
        MemberScope memberScopeM124144Z = m124144Z();
        NoLookupLocation noLookupLocation = NoLookupLocation.f161472k;
        return CollectionsKt.m123319V0(memberScopeM124144Z.mo125095c(name, noLookupLocation), m124145a0().mo125095c(name, noLookupLocation));
    }

    /* renamed from: T */
    public final ClassDescriptor m124139T(ClassId classId, RuntimeModuleData moduleData) {
        final ClassDescriptorImpl classDescriptorImpl = new ClassDescriptorImpl(new EmptyPackageFragmentDescriptor(moduleData.m125336b(), classId.m127843f()), classId.m127845h(), Modality.f161004e, ClassKind.f160970e, C41062e.m123518e(moduleData.m125336b().mo124917q().m124573h().mo124825t()), SourceElement.f161032a, false, moduleData.m125335a().m129080u());
        final StorageManager storageManagerM129080u = moduleData.m125335a().m129080u();
        classDescriptorImpl.m125079K0(new GivenFunctionsMemberScope(classDescriptorImpl, storageManagerM129080u) { // from class: kotlin.reflect.jvm.internal.KClassImpl$createSyntheticClass$1$1
            @Override // kotlin.reflect.jvm.internal.impl.resolve.scopes.GivenFunctionsMemberScope
            /* renamed from: j */
            public List<FunctionDescriptor> mo124197j() {
                return C41063f.m123527n();
            }
        }, C41081x.m123629e(), null);
        return classDescriptorImpl;
    }

    /* renamed from: U */
    public final ClassDescriptor m124140U(ClassId classId, RuntimeModuleData moduleData) {
        KotlinClassHeader kotlinClassHeaderMo125322d;
        if (mo123786b().isSynthetic()) {
            return m124139T(classId, moduleData);
        }
        ReflectKotlinClass reflectKotlinClassM125325a = ReflectKotlinClass.f161395c.m125325a(mo123786b());
        KotlinClassHeader.Kind kindM126454c = (reflectKotlinClassM125325a == null || (kotlinClassHeaderMo125322d = reflectKotlinClassM125325a.mo125322d()) == null) ? null : kotlinClassHeaderMo125322d.m126454c();
        switch (kindM126454c == null ? -1 : WhenMappings.f160508a[kindM126454c.ordinal()]) {
            case -1:
            case 6:
                throw new KotlinReflectionInternalError("Unresolved class: " + mo123786b() + " (kind = " + kindM126454c + ')');
            case 0:
            default:
                throw new NoWhenBranchMatchedException();
            case 1:
            case 2:
            case 3:
            case 4:
                return m124139T(classId, moduleData);
            case 5:
                throw new KotlinReflectionInternalError("Unknown class: " + mo123786b() + " (kind = " + kindM126454c + ')');
        }
    }

    /* renamed from: W */
    public final ClassId m124141W() {
        return RuntimeTypeMapper.f160594a.m124375c(mo123786b());
    }

    @NotNull
    /* renamed from: X */
    public final Lazy<KClassImpl<T>.Data> m124142X() {
        return this.data;
    }

    @Override // kotlin.reflect.jvm.internal.KClassifierImpl
    @NotNull
    /* renamed from: Y, reason: merged with bridge method [inline-methods] */
    public ClassDescriptor getDescriptor() {
        return this.data.getValue().m124191L();
    }

    @NotNull
    /* renamed from: Z */
    public final MemberScope m124144Z() {
        return getDescriptor().mo124825t().mo126073s();
    }

    @NotNull
    /* renamed from: a0 */
    public final MemberScope m124145a0() {
        MemberScope memberScopeMo124671u0 = getDescriptor().mo124671u0();
        Intrinsics.checkNotNullExpressionValue(memberScopeMo124671u0, "getStaticScope(...)");
        return memberScopeMo124671u0;
    }

    @Override // kotlin.jvm.internal.ClassBasedDeclarationContainer
    @NotNull
    /* renamed from: b */
    public Class<T> mo123786b() {
        return this.jClass;
    }

    public boolean equals(Object other) {
        return (other instanceof KClassImpl) && Intrinsics.m123810e(JvmClassMappingKt.m123763c(this), JvmClassMappingKt.m123763c((KClass) other));
    }

    @Override // kotlin.reflect.KClass
    public int hashCode() {
        return JvmClassMappingKt.m123763c(this).hashCode();
    }

    @NotNull
    public String toString() {
        String str;
        StringBuilder sb4 = new StringBuilder();
        sb4.append("class ");
        ClassId classIdM124141W = m124141W();
        FqName fqNameM127843f = classIdM124141W.m127843f();
        if (fqNameM127843f.m127855d()) {
            str = "";
        } else {
            str = fqNameM127843f.m127853b() + '.';
        }
        String strM127853b = classIdM124141W.m127844g().m127853b();
        Intrinsics.checkNotNullExpressionValue(strM127853b, "asString(...)");
        sb4.append(str + C41405k.m130406I(strM127853b, '.', '$', false, 4, null));
        return sb4.toString();
    }

    @Override // kotlin.reflect.KClass
    /* renamed from: v */
    public boolean mo123791v() {
        return getDescriptor().mo124672v();
    }

    @Override // kotlin.reflect.KClass
    /* renamed from: w */
    public String mo123792w() {
        return this.data.getValue().m124194O();
    }

    @Override // kotlin.reflect.KClass
    /* renamed from: x */
    public boolean mo123793x(Object value) {
        Integer numM125368g = ReflectClassUtilKt.m125368g(mo123786b());
        if (numM125368g != null) {
            return TypeIntrinsics.m123884m(value, numM125368g.intValue());
        }
        Class clsM125372k = ReflectClassUtilKt.m125372k(mo123786b());
        if (clsM125372k == null) {
            clsM125372k = mo123786b();
        }
        return clsM125372k.isInstance(value);
    }

    @Override // kotlin.reflect.KClass
    /* renamed from: y */
    public String mo123794y() {
        return this.data.getValue().m124195P();
    }
}
