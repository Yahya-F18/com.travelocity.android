package kotlin.reflect.jvm.internal;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.LocalStatePropertyMutation;
import java.lang.reflect.Constructor;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.C41076s;
import kotlin.collections.CollectionsKt;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.ArrayIteratorKt;
import kotlin.jvm.internal.ClassBasedDeclarationContainer;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.PropertyReference1Impl;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KProperty;
import kotlin.reflect.jvm.internal.ReflectProperties;
import kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.ConstructorDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities;
import kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility;
import kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.PropertyDescriptor;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.ReflectJavaClassFinderKt;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.components.RuntimeModuleData;
import kotlin.reflect.jvm.internal.impl.descriptors.runtime.structure.ReflectClassUtilKt;
import kotlin.reflect.jvm.internal.impl.name.Name;
import kotlin.reflect.jvm.internal.impl.renderer.DescriptorRenderer;
import kotlin.text.C41405k;
import kotlin.text.MatchResult;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import nu3.C56228n0;
import nu3.C56231o0;
import nu3.C56234p0;
import nu3.C56240r0;
import org.jetbrains.annotations.NotNull;

/* compiled from: KDeclarationContainerImpl.kt */
@Metadata(m122959d1 = {"\u0000\u0094\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u001e\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0010\u0011\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0010!\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\t\b \u0018\u0000 K2\u00020\u0001:\u0004LMNOB\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\b\u0010\tJ\u001d\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\n0\u00062\u0006\u0010\u0005\u001a\u00020\u0004H&¢\u0006\u0004\b\u000b\u0010\tJ\u0019\u0010\u000e\u001a\u0004\u0018\u00010\u00072\u0006\u0010\r\u001a\u00020\fH&¢\u0006\u0004\b\u000e\u0010\u000fJ)\u0010\u0015\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00140\u00062\u0006\u0010\u0011\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0012H\u0004¢\u0006\u0004\b\u0015\u0010\u0016J\u001d\u0010\u0019\u001a\u00020\u00072\u0006\u0010\u0005\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u001d\u0010\u001b\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0017¢\u0006\u0004\b\u001b\u0010\u001cJ\u001f\u0010\u001f\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0005\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u0017¢\u0006\u0004\b\u001f\u0010 J'\u0010#\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u0005\u001a\u00020\u00172\u0006\u0010\u001d\u001a\u00020\u00172\u0006\u0010\"\u001a\u00020!¢\u0006\u0004\b#\u0010$J\u001b\u0010&\u001a\b\u0012\u0002\b\u0003\u0018\u00010%2\u0006\u0010\u001d\u001a\u00020\u0017¢\u0006\u0004\b&\u0010'J\u001b\u0010(\u001a\b\u0012\u0002\b\u0003\u0018\u00010%2\u0006\u0010\u001d\u001a\u00020\u0017¢\u0006\u0004\b(\u0010'JG\u0010.\u001a\u0004\u0018\u00010\u001e*\u0006\u0012\u0002\b\u00030)2\u0006\u0010\u0005\u001a\u00020\u00172\u0010\u0010+\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030)0*2\n\u0010,\u001a\u0006\u0012\u0002\b\u00030)2\u0006\u0010-\u001a\u00020!H\u0002¢\u0006\u0004\b.\u0010/J?\u00100\u001a\u0004\u0018\u00010\u001e*\u0006\u0012\u0002\b\u00030)2\u0006\u0010\u0005\u001a\u00020\u00172\u0010\u0010+\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030)0*2\n\u0010,\u001a\u0006\u0012\u0002\b\u00030)H\u0002¢\u0006\u0004\b0\u00101J/\u00103\u001a\b\u0012\u0002\b\u0003\u0018\u00010%*\u0006\u0012\u0002\b\u00030)2\u0010\u0010+\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030)02H\u0002¢\u0006\u0004\b3\u00104J;\u0010:\u001a\u0002092\u0010\u00106\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030)052\u0010\u00107\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030)022\u0006\u00108\u001a\u00020!H\u0002¢\u0006\u0004\b:\u0010;J\u001f\u0010>\u001a\u00020=2\u0006\u0010\u001d\u001a\u00020\u00172\u0006\u0010<\u001a\u00020!H\u0002¢\u0006\u0004\b>\u0010?J+\u0010B\u001a\u0006\u0012\u0002\b\u00030)2\u0006\u0010\u001d\u001a\u00020\u00172\u0006\u0010@\u001a\u00020\f2\u0006\u0010A\u001a\u00020\fH\u0002¢\u0006\u0004\bB\u0010CR\u0018\u0010F\u001a\u0006\u0012\u0002\b\u00030)8TX\u0094\u0004¢\u0006\u0006\u001a\u0004\bD\u0010ER\u001a\u0010J\u001a\b\u0012\u0004\u0012\u00020G0\u00068&X¦\u0004¢\u0006\u0006\u001a\u0004\bH\u0010I¨\u0006P"}, m122960d2 = {"Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;", "Lkotlin/jvm/internal/ClassBasedDeclarationContainer;", "<init>", "()V", "Lkotlin/reflect/jvm/internal/impl/name/Name;", "name", "", "Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "K", "(Lkotlin/reflect/jvm/internal/impl/name/Name;)Ljava/util/Collection;", "Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "G", "", LocalStatePropertyMutation.JSON_PROPERTY_INDEX, "H", "(I)Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;", "scope", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$MemberBelonginess;", "belonginess", "Lkotlin/reflect/jvm/internal/KCallableImpl;", "I", "(Lkotlin/reflect/jvm/internal/impl/resolve/scopes/MemberScope;Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$MemberBelonginess;)Ljava/util/Collection;", "", "signature", "B", "(Ljava/lang/String;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/descriptors/PropertyDescriptor;", "t", "(Ljava/lang/String;Ljava/lang/String;)Lkotlin/reflect/jvm/internal/impl/descriptors/FunctionDescriptor;", "desc", "Ljava/lang/reflect/Method;", "z", "(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/reflect/Method;", "", "isMember", "s", "(Ljava/lang/String;Ljava/lang/String;Z)Ljava/lang/reflect/Method;", "Ljava/lang/reflect/Constructor;", "q", "(Ljava/lang/String;)Ljava/lang/reflect/Constructor;", "r", "Ljava/lang/Class;", "", "parameterTypes", "returnType", "isStaticDefault", "L", "(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;Ljava/lang/Class;Z)Ljava/lang/reflect/Method;", "P", "(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;Ljava/lang/Class;)Ljava/lang/reflect/Method;", "", "O", "(Ljava/lang/Class;Ljava/util/List;)Ljava/lang/reflect/Constructor;", "", "result", "valueParameters", "isConstructor", "", "p", "(Ljava/util/List;Ljava/util/List;Z)V", "parseReturnType", "Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$a;", "M", "(Ljava/lang/String;Z)Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$a;", "begin", "end", "N", "(Ljava/lang/String;II)Ljava/lang/Class;", "J", "()Ljava/lang/Class;", "methodOwner", "Lkotlin/reflect/jvm/internal/impl/descriptors/ConstructorDescriptor;", "F", "()Ljava/util/Collection;", "constructorDescriptors", "d", "Data", "MemberBelonginess", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Companion", "kotlin-reflection"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes11.dex */
public abstract class KDeclarationContainerImpl implements ClassBasedDeclarationContainer {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: e */
    public static final Class<?> f160511e = DefaultConstructorMarker.class;

    /* renamed from: f */
    @NotNull
    public static final Regex f160512f = new Regex("<v#(\\d+)>");

    /* compiled from: KDeclarationContainerImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003R\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\bR$\u0010\u000b\u001a\u0012\u0012\u0002\b\u0003 \n*\b\u0012\u0002\b\u0003\u0018\u00010\t0\t8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$Companion;", "", "<init>", "()V", "Lkotlin/text/Regex;", "LOCAL_PROPERTY_SIGNATURE", "Lkotlin/text/Regex;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lkotlin/text/Regex;", "Ljava/lang/Class;", "kotlin.jvm.PlatformType", "DEFAULT_CONSTRUCTOR_MARKER", "Ljava/lang/Class;", "kotlin-reflection"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        /* renamed from: a */
        public final Regex m124221a() {
            return KDeclarationContainerImpl.f160512f;
        }

        private Companion() {
        }
    }

    /* compiled from: KDeclarationContainerImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\b¦\u0004\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003R\u001b\u0010\t\u001a\u00020\u00048FX\u0086\u0084\u0002¢\u0006\f\n\u0004\b\u0005\u0010\u0006\u001a\u0004\b\u0007\u0010\b¨\u0006\n"}, m122960d2 = {"Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$Data;", "", "<init>", "(Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl;)V", "Lkotlin/reflect/jvm/internal/impl/descriptors/runtime/components/RuntimeModuleData;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/reflect/jvm/internal/ReflectProperties$LazySoftVal;", "getModuleData", "()Lorg/jetbrains/kotlin/descriptors/runtime/components/RuntimeModuleData;", "moduleData", "kotlin-reflection"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public abstract class Data {

        /* renamed from: c */
        public static final /* synthetic */ KProperty<Object>[] f160513c = {Reflection.m123848l(new PropertyReference1Impl(Reflection.m123839c(Data.class), "moduleData", "getModuleData()Lorg/jetbrains/kotlin/descriptors/runtime/components/RuntimeModuleData;"))};

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final ReflectProperties.LazySoftVal moduleData;

        public Data() {
            this.moduleData = ReflectProperties.m124355c(new C56240r0(KDeclarationContainerImpl.this));
        }

        /* renamed from: c */
        public static final RuntimeModuleData m124223c(KDeclarationContainerImpl kDeclarationContainerImpl) {
            return ModuleByClassLoaderKt.m124352a(kDeclarationContainerImpl.mo123786b());
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        /* renamed from: b */
        public final RuntimeModuleData m124224b() {
            T tM124358g = this.moduleData.m124358g(this, f160513c[0]);
            Intrinsics.checkNotNullExpressionValue(tM124358g, "getValue(...)");
            return (RuntimeModuleData) tM124358g;
        }
    }

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: KDeclarationContainerImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\b\u0084\u0081\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0007\u0010\bj\u0002\b\tj\u0002\b\n¨\u0006\u000b"}, m122960d2 = {"Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$MemberBelonginess;", "", "<init>", "(Ljava/lang/String;I)V", "Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;", "member", "", "b", "(Lkotlin/reflect/jvm/internal/impl/descriptors/CallableMemberDescriptor;)Z", "d", "e", "kotlin-reflection"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final class MemberBelonginess {

        /* renamed from: d */
        public static final MemberBelonginess f160516d = new MemberBelonginess("DECLARED", 0);

        /* renamed from: e */
        public static final MemberBelonginess f160517e = new MemberBelonginess("INHERITED", 1);

        /* renamed from: f */
        public static final /* synthetic */ MemberBelonginess[] f160518f;

        /* renamed from: g */
        public static final /* synthetic */ EnumEntries f160519g;

        static {
            MemberBelonginess[] memberBelonginessArrM124225a = m124225a();
            f160518f = memberBelonginessArrM124225a;
            f160519g = EnumEntriesKt.m123683a(memberBelonginessArrM124225a);
        }

        public MemberBelonginess(String str, int i14) {
        }

        /* renamed from: a */
        public static final /* synthetic */ MemberBelonginess[] m124225a() {
            return new MemberBelonginess[]{f160516d, f160517e};
        }

        public static MemberBelonginess valueOf(String str) {
            return (MemberBelonginess) Enum.valueOf(MemberBelonginess.class, str);
        }

        public static MemberBelonginess[] values() {
            return (MemberBelonginess[]) f160518f.clone();
        }

        /* renamed from: b */
        public final boolean m124226b(@NotNull CallableMemberDescriptor member) {
            Intrinsics.checkNotNullParameter(member, "member");
            return member.mo124818h().m124819a() == (this == f160516d);
        }
    }

    /* compiled from: KDeclarationContainerImpl.kt */
    @Metadata(m122959d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\b\u0002\u0018\u00002\u00020\u0001B'\u0012\u0010\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u0003¢\u0006\u0004\b\u0006\u0010\u0007R!\u0010\u0004\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00030\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\b\u0010\nR\u001d\u0010\u0005\u001a\b\u0012\u0002\b\u0003\u0018\u00010\u00038\u0006¢\u0006\f\n\u0004\b\u000b\u0010\f\u001a\u0004\b\u000b\u0010\r¨\u0006\u000e"}, m122960d2 = {"Lkotlin/reflect/jvm/internal/KDeclarationContainerImpl$a;", "", "", "Ljava/lang/Class;", "parameters", "returnType", "<init>", "(Ljava/util/List;Ljava/lang/Class;)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/util/List;", "()Ljava/util/List;", "b", "Ljava/lang/Class;", "()Ljava/lang/Class;", "kotlin-reflection"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: kotlin.reflect.jvm.internal.KDeclarationContainerImpl$a */
    public static final class C41129a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final List<Class<?>> parameters;

        /* renamed from: b, reason: from kotlin metadata */
        public final Class<?> returnType;

        /* JADX WARN: Multi-variable type inference failed */
        public C41129a(@NotNull List<? extends Class<?>> parameters, Class<?> cls) {
            Intrinsics.checkNotNullParameter(parameters, "parameters");
            this.parameters = parameters;
            this.returnType = cls;
        }

        @NotNull
        /* renamed from: a */
        public final List<Class<?>> m124227a() {
            return this.parameters;
        }

        /* renamed from: b */
        public final Class<?> m124228b() {
            return this.returnType;
        }
    }

    /* renamed from: C */
    public static final int m124198C(DescriptorVisibility descriptorVisibility, DescriptorVisibility descriptorVisibility2) {
        Integer numM124854d = DescriptorVisibilities.m124854d(descriptorVisibility, descriptorVisibility2);
        if (numM124854d != null) {
            return numM124854d.intValue();
        }
        return 0;
    }

    /* renamed from: D */
    public static final int m124199D(Function2 function2, Object obj, Object obj2) {
        return ((Number) function2.invoke(obj, obj2)).intValue();
    }

    /* renamed from: E */
    public static final CharSequence m124200E(PropertyDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return DescriptorRenderer.f163162k.mo128289Q(descriptor) + " | " + RuntimeTypeMapper.f160594a.m124378f(descriptor).getString();
    }

    /* renamed from: u */
    public static final CharSequence m124206u(FunctionDescriptor descriptor) {
        Intrinsics.checkNotNullParameter(descriptor, "descriptor");
        return DescriptorRenderer.f163162k.mo128289Q(descriptor) + " | " + RuntimeTypeMapper.f160594a.m124379g(descriptor).get_signature();
    }

    @NotNull
    /* renamed from: B */
    public final PropertyDescriptor m124207B(@NotNull String name, @NotNull String signature) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(signature, "signature");
        MatchResult matchResultM130252g = f160512f.m130252g(signature);
        if (matchResultM130252g != null) {
            String str = matchResultM130252g.mo130231a().getMatch().mo130233c().get(1);
            PropertyDescriptor propertyDescriptorMo124057H = mo124057H(Integer.parseInt(str));
            if (propertyDescriptorMo124057H != null) {
                return propertyDescriptorMo124057H;
            }
            throw new KotlinReflectionInternalError("Local property #" + str + " not found in " + mo123786b());
        }
        Name nameM127885m = Name.m127885m(name);
        Intrinsics.checkNotNullExpressionValue(nameM127885m, "identifier(...)");
        Collection<PropertyDescriptor> collectionMo124058K = mo124058K(nameM127885m);
        ArrayList arrayList = new ArrayList();
        for (Object obj : collectionMo124058K) {
            if (Intrinsics.m123810e(RuntimeTypeMapper.f160594a.m124378f((PropertyDescriptor) obj).getString(), signature)) {
                arrayList.add(obj);
            }
        }
        if (arrayList.isEmpty()) {
            throw new KotlinReflectionInternalError("Property '" + name + "' (JVM signature: " + signature + ") not resolved in " + this);
        }
        if (arrayList.size() == 1) {
            return (PropertyDescriptor) CollectionsKt.m123324a1(arrayList);
        }
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        for (Object obj2 : arrayList) {
            DescriptorVisibility visibility = ((PropertyDescriptor) obj2).getVisibility();
            Object arrayList2 = linkedHashMap.get(visibility);
            if (arrayList2 == null) {
                arrayList2 = new ArrayList();
                linkedHashMap.put(visibility, arrayList2);
            }
            ((List) arrayList2).add(obj2);
        }
        Collection collectionValues = C41076s.m123587i(linkedHashMap, new C56231o0(C56228n0.f223101d)).values();
        Intrinsics.checkNotNullExpressionValue(collectionValues, "<get-values>(...)");
        List list = (List) CollectionsKt.m123303F0(collectionValues);
        if (list.size() == 1) {
            Intrinsics.m123812g(list);
            return (PropertyDescriptor) CollectionsKt.m123361v0(list);
        }
        Name nameM127885m2 = Name.m127885m(name);
        Intrinsics.checkNotNullExpressionValue(nameM127885m2, "identifier(...)");
        String strE0 = CollectionsKt.m123302E0(mo124058K(nameM127885m2), "\n", null, null, 0, null, C56234p0.f223107d, 30, null);
        StringBuilder sb4 = new StringBuilder();
        sb4.append("Property '");
        sb4.append(name);
        sb4.append("' (JVM signature: ");
        sb4.append(signature);
        sb4.append(") not resolved in ");
        sb4.append(this);
        sb4.append(':');
        sb4.append(strE0.length() == 0 ? " no members found" : '\n' + strE0);
        throw new KotlinReflectionInternalError(sb4.toString());
    }

    @NotNull
    /* renamed from: F */
    public abstract Collection<ConstructorDescriptor> mo124055F();

    @NotNull
    /* renamed from: G */
    public abstract Collection<FunctionDescriptor> mo124056G(@NotNull Name name);

    /* renamed from: H */
    public abstract PropertyDescriptor mo124057H(int index);

    /* JADX WARN: Removed duplicated region for block: B:12:0x004e  */
    @org.jetbrains.annotations.NotNull
    /* renamed from: I */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.util.Collection<kotlin.reflect.jvm.internal.KCallableImpl<?>> m124208I(@org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope r7, @org.jetbrains.annotations.NotNull kotlin.reflect.jvm.internal.KDeclarationContainerImpl.MemberBelonginess r8) {
        /*
            r6 = this;
            java.lang.String r0 = "scope"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r7, r0)
            java.lang.String r0 = "belonginess"
            kotlin.jvm.internal.Intrinsics.checkNotNullParameter(r8, r0)
            kotlin.reflect.jvm.internal.KDeclarationContainerImpl$getMembers$visitor$1 r0 = new kotlin.reflect.jvm.internal.KDeclarationContainerImpl$getMembers$visitor$1
            r0.<init>(r6)
            r6 = 3
            r1 = 0
            java.util.Collection r6 = kotlin.reflect.jvm.internal.impl.resolve.scopes.ResolutionScope.DefaultImpls.m128978a(r7, r1, r1, r6, r1)
            java.lang.Iterable r6 = (java.lang.Iterable) r6
            java.util.ArrayList r7 = new java.util.ArrayList
            r7.<init>()
            java.util.Iterator r6 = r6.iterator()
        L20:
            boolean r2 = r6.hasNext()
            if (r2 == 0) goto L55
            java.lang.Object r2 = r6.next()
            kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor r2 = (kotlin.reflect.jvm.internal.impl.descriptors.DeclarationDescriptor) r2
            boolean r3 = r2 instanceof kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor
            if (r3 == 0) goto L4e
            r3 = r2
            kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor r3 = (kotlin.reflect.jvm.internal.impl.descriptors.CallableMemberDescriptor) r3
            kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility r4 = r3.getVisibility()
            kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibility r5 = kotlin.reflect.jvm.internal.impl.descriptors.DescriptorVisibilities.f160988h
            boolean r4 = kotlin.jvm.internal.Intrinsics.m123810e(r4, r5)
            if (r4 != 0) goto L4e
            boolean r3 = r8.m124226b(r3)
            if (r3 == 0) goto L4e
            kotlin.Unit r3 = kotlin.Unit.f159932a
            java.lang.Object r2 = r2.mo124833Y(r0, r3)
            kotlin.reflect.jvm.internal.KCallableImpl r2 = (kotlin.reflect.jvm.internal.KCallableImpl) r2
            goto L4f
        L4e:
            r2 = r1
        L4f:
            if (r2 == 0) goto L20
            r7.add(r2)
            goto L20
        L55:
            java.util.List r6 = kotlin.collections.CollectionsKt.m123352q1(r7)
            java.util.Collection r6 = (java.util.Collection) r6
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.KDeclarationContainerImpl.m124208I(kotlin.reflect.jvm.internal.impl.resolve.scopes.MemberScope, kotlin.reflect.jvm.internal.KDeclarationContainerImpl$MemberBelonginess):java.util.Collection");
    }

    @NotNull
    /* renamed from: J */
    public Class<?> mo124209J() {
        Class<?> clsM125372k = ReflectClassUtilKt.m125372k(mo123786b());
        return clsM125372k == null ? mo123786b() : clsM125372k;
    }

    @NotNull
    /* renamed from: K */
    public abstract Collection<PropertyDescriptor> mo124058K(@NotNull Name name);

    /* renamed from: L */
    public final Method m124210L(Class<?> cls, String str, Class<?>[] clsArr, Class<?> cls2, boolean z14) throws NoSuchMethodException, SecurityException {
        KDeclarationContainerImpl kDeclarationContainerImpl;
        String str2;
        Class<?>[] clsArr2;
        Class<?> cls3;
        boolean z15;
        if (z14) {
            clsArr[0] = cls;
        }
        Method methodM124214P = m124214P(cls, str, clsArr, cls2);
        if (methodM124214P != null) {
            return methodM124214P;
        }
        Class<? super Object> superclass = cls.getSuperclass();
        if (superclass != null) {
            Method methodM124210L = m124210L(superclass, str, clsArr, cls2, z14);
            kDeclarationContainerImpl = this;
            str2 = str;
            clsArr2 = clsArr;
            cls3 = cls2;
            z15 = z14;
            if (methodM124210L != null) {
                return methodM124210L;
            }
        } else {
            kDeclarationContainerImpl = this;
            str2 = str;
            clsArr2 = clsArr;
            cls3 = cls2;
            z15 = z14;
        }
        Iterator itM123776a = ArrayIteratorKt.m123776a(cls.getInterfaces());
        while (itM123776a.hasNext()) {
            Class<?> cls4 = (Class) itM123776a.next();
            Intrinsics.m123812g(cls4);
            Method methodM124210L2 = kDeclarationContainerImpl.m124210L(cls4, str2, clsArr2, cls3, z15);
            if (methodM124210L2 != null) {
                return methodM124210L2;
            }
            if (z15) {
                Class<?> clsM125318a = ReflectJavaClassFinderKt.m125318a(ReflectClassUtilKt.m125371j(cls4), cls4.getName() + "$DefaultImpls");
                if (clsM125318a != null) {
                    clsArr2[0] = cls4;
                    Method methodM124214P2 = kDeclarationContainerImpl.m124214P(clsM125318a, str2, clsArr2, cls3);
                    if (methodM124214P2 != null) {
                        return methodM124214P2;
                    }
                } else {
                    continue;
                }
            }
        }
        return null;
    }

    /* renamed from: M */
    public final C41129a m124211M(String desc, boolean parseReturnType) {
        String str;
        int iK0;
        ArrayList arrayList = new ArrayList();
        int i14 = 1;
        while (true) {
            if (desc.charAt(i14) == ')') {
                String str2 = desc;
                return new C41129a(arrayList, parseReturnType ? m124212N(str2, i14 + 1, str2.length()) : null);
            }
            int i15 = i14;
            while (desc.charAt(i15) == '[') {
                i15++;
            }
            char cCharAt = desc.charAt(i15);
            if (StringsKt.m130299T("VZCBSIFJD", cCharAt, false, 2, null)) {
                int i16 = i15 + 1;
                str = desc;
                iK0 = i16;
            } else {
                if (cCharAt != 'L') {
                    throw new KotlinReflectionInternalError("Unknown type prefix in the method signature: " + desc);
                }
                str = desc;
                iK0 = StringsKt.m130333k0(str, ';', i14, false, 4, null) + 1;
            }
            arrayList.add(m124212N(str, i14, iK0));
            i14 = iK0;
            desc = str;
        }
    }

    /* renamed from: N */
    public final Class<?> m124212N(String desc, int begin, int end) throws ClassNotFoundException {
        char cCharAt = desc.charAt(begin);
        if (cCharAt == 'F') {
            return Float.TYPE;
        }
        if (cCharAt == 'L') {
            ClassLoader classLoaderM125371j = ReflectClassUtilKt.m125371j(mo123786b());
            String strSubstring = desc.substring(begin + 1, end - 1);
            Intrinsics.checkNotNullExpressionValue(strSubstring, "substring(...)");
            Class<?> clsLoadClass = classLoaderM125371j.loadClass(C41405k.m130406I(strSubstring, '/', '.', false, 4, null));
            Intrinsics.checkNotNullExpressionValue(clsLoadClass, "loadClass(...)");
            return clsLoadClass;
        }
        if (cCharAt == 'S') {
            return Short.TYPE;
        }
        if (cCharAt == 'V') {
            Class<?> TYPE = Void.TYPE;
            Intrinsics.checkNotNullExpressionValue(TYPE, "TYPE");
            return TYPE;
        }
        if (cCharAt == 'I') {
            return Integer.TYPE;
        }
        if (cCharAt == 'J') {
            return Long.TYPE;
        }
        if (cCharAt == 'Z') {
            return Boolean.TYPE;
        }
        if (cCharAt == '[') {
            return UtilKt.m124391f(m124212N(desc, begin + 1, end));
        }
        switch (cCharAt) {
            case 'B':
                return Byte.TYPE;
            case 'C':
                return Character.TYPE;
            case 'D':
                return Double.TYPE;
            default:
                throw new KotlinReflectionInternalError("Unknown type prefix in the method signature: " + desc);
        }
    }

    /* renamed from: O */
    public final Constructor<?> m124213O(Class<?> cls, List<? extends Class<?>> list) {
        try {
            Class[] clsArr = (Class[]) list.toArray(new Class[0]);
            return cls.getDeclaredConstructor((Class[]) Arrays.copyOf(clsArr, clsArr.length));
        } catch (NoSuchMethodException unused) {
            return null;
        }
    }

    /* renamed from: P */
    public final Method m124214P(Class<?> cls, String str, Class<?>[] clsArr, Class<?> cls2) throws NoSuchMethodException, SecurityException {
        Method declaredMethod;
        try {
            declaredMethod = cls.getDeclaredMethod(str, (Class[]) Arrays.copyOf(clsArr, clsArr.length));
        } catch (NoSuchMethodException unused) {
        }
        if (Intrinsics.m123810e(declaredMethod.getReturnType(), cls2)) {
            return declaredMethod;
        }
        Method[] declaredMethods = cls.getDeclaredMethods();
        Intrinsics.checkNotNullExpressionValue(declaredMethods, "getDeclaredMethods(...)");
        for (Method method : declaredMethods) {
            if (Intrinsics.m123810e(method.getName(), str) && Intrinsics.m123810e(method.getReturnType(), cls2) && Arrays.equals(method.getParameterTypes(), clsArr)) {
                return method;
            }
        }
        return null;
    }

    /* renamed from: p */
    public final void m124215p(List<Class<?>> result, List<? extends Class<?>> valueParameters, boolean isConstructor) {
        if (Intrinsics.m123810e(CollectionsKt.m123306I0(valueParameters), f160511e)) {
            valueParameters = valueParameters.subList(0, valueParameters.size() - 1);
        }
        result.addAll(valueParameters);
        int size = (valueParameters.size() + 31) / 32;
        for (int i14 = 0; i14 < size; i14++) {
            Class<?> TYPE = Integer.TYPE;
            Intrinsics.checkNotNullExpressionValue(TYPE, "TYPE");
            result.add(TYPE);
        }
        Class cls = isConstructor ? f160511e : Object.class;
        Intrinsics.m123812g(cls);
        result.add(cls);
    }

    /* renamed from: q */
    public final Constructor<?> m124216q(@NotNull String desc) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        return m124213O(mo123786b(), m124211M(desc, false).m124227a());
    }

    /* renamed from: r */
    public final Constructor<?> m124217r(@NotNull String desc) {
        Intrinsics.checkNotNullParameter(desc, "desc");
        Class<?> clsMo123786b = mo123786b();
        ArrayList arrayList = new ArrayList();
        m124215p(arrayList, m124211M(desc, false).m124227a(), true);
        Unit unit = Unit.f159932a;
        return m124213O(clsMo123786b, arrayList);
    }

    /* renamed from: s */
    public final Method m124218s(@NotNull String name, @NotNull String desc, boolean isMember) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(desc, "desc");
        if (Intrinsics.m123810e(name, "<init>")) {
            return null;
        }
        ArrayList arrayList = new ArrayList();
        if (isMember) {
            arrayList.add(mo123786b());
        }
        C41129a c41129aM124211M = m124211M(desc, true);
        m124215p(arrayList, c41129aM124211M.m124227a(), false);
        Class<?> clsMo124209J = mo124209J();
        String str = name + "$default";
        Class<?>[] clsArr = (Class[]) arrayList.toArray(new Class[0]);
        Class<?> clsM124228b = c41129aM124211M.m124228b();
        Intrinsics.m123812g(clsM124228b);
        return m124210L(clsMo124209J, str, clsArr, clsM124228b, isMember);
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x00ad  */
    @org.jetbrains.annotations.NotNull
    /* renamed from: t */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor m124219t(@org.jetbrains.annotations.NotNull java.lang.String r14, @org.jetbrains.annotations.NotNull java.lang.String r15) {
        /*
            Method dump skipped, instructions count: 357
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlin.reflect.jvm.internal.KDeclarationContainerImpl.m124219t(java.lang.String, java.lang.String):kotlin.reflect.jvm.internal.impl.descriptors.FunctionDescriptor");
    }

    /* renamed from: z */
    public final Method m124220z(@NotNull String name, @NotNull String desc) throws NoSuchMethodException, SecurityException {
        Method methodM124210L;
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(desc, "desc");
        if (Intrinsics.m123810e(name, "<init>")) {
            return null;
        }
        C41129a c41129aM124211M = m124211M(desc, true);
        Class<?>[] clsArr = (Class[]) c41129aM124211M.m124227a().toArray(new Class[0]);
        Class<?> clsM124228b = c41129aM124211M.m124228b();
        Intrinsics.m123812g(clsM124228b);
        Method methodM124210L2 = m124210L(mo124209J(), name, clsArr, clsM124228b, false);
        if (methodM124210L2 != null) {
            return methodM124210L2;
        }
        if (!mo124209J().isInterface() || (methodM124210L = m124210L(Object.class, name, clsArr, clsM124228b, false)) == null) {
            return null;
        }
        return methodM124210L;
    }
}
