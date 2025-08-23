package kotlin.reflect.jvm.internal;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Condition;
import java.util.List;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KAnnotatedElement;
import kotlin.reflect.KDeclarationContainer;
import kotlin.reflect.KType;
import kotlin.reflect.KTypeProjection;
import kotlin.reflect.full.KClassifiers;
import nu3.C56186a;
import nu3.C56190b;
import nu3.C56194c;
import nu3.C56197d;
import nu3.C56200e;
import org.jetbrains.annotations.NotNull;

/* compiled from: caches.kt */
@Metadata(m122959d1 = {"\u0000T\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u001a-\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a'\u0010\b\u001a\u00020\u0007\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u0002H\u0000¢\u0006\u0004\b\b\u0010\t\u001a=\u0010\u0010\u001a\u00020\u000f\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\rH\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001a=\u0010\u0012\u001a\u00020\u000f\"\b\b\u0000\u0010\u0001*\u00020\u00002\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00028\u00000\u00022\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u0006\u0010\u000e\u001a\u00020\rH\u0002¢\u0006\u0004\b\u0012\u0010\u0011\"*\u0010\u0017\u001a\u0018\u0012\u0014\u0012\u0012\u0012\u000e\b\u0001\u0012\n \u0014*\u0004\u0018\u00010\u00000\u00000\u00040\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016\"\u001a\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00180\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0019\u0010\u0016\"\u001a\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u0016\"\u001a\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u000f0\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u0010\u0016\"<\u0010#\u001a*\u0012&\u0012$\u0012\u001a\u0012\u0018\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\r0 j\u0002`!\u0012\u0004\u0012\u00020\u000f0\u001f0\u00138\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\"\u0010\u0016*0\b\u0002\u0010$\"\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\r0 2\u0014\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u0004\u0012\u00020\r0 ¨\u0006%"}, m122960d2 = {"", "T", "Ljava/lang/Class;", "jClass", "Lkotlin/reflect/jvm/internal/KClassImpl;", "m", "(Ljava/lang/Class;)Lkotlin/reflect/jvm/internal/KClassImpl;", "Lkotlin/reflect/KDeclarationContainer;", "n", "(Ljava/lang/Class;)Lkotlin/reflect/KDeclarationContainer;", "", "Lkotlin/reflect/KTypeProjection;", Condition.JSON_PROPERTY_ARGUMENTS, "", "isMarkedNullable", "Lkotlin/reflect/KType;", "k", "(Ljava/lang/Class;Ljava/util/List;Z)Lkotlin/reflect/KType;", "l", "Lkotlin/reflect/jvm/internal/CacheByClass;", "kotlin.jvm.PlatformType", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/reflect/jvm/internal/CacheByClass;", "K_CLASS_CACHE", "Lkotlin/reflect/jvm/internal/KPackageImpl;", "b", "K_PACKAGE_CACHE", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "CACHE_FOR_BASE_CLASSIFIERS", "d", "CACHE_FOR_NULLABLE_BASE_CLASSIFIERS", "Ljava/util/concurrent/ConcurrentHashMap;", "Lkotlin/Pair;", "Lkotlin/reflect/jvm/internal/Key;", "e", "CACHE_FOR_GENERIC_CLASSIFIERS", "Key", "kotlin-reflection"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* loaded from: classes11.dex */
public final class CachesKt {

    /* renamed from: a */
    @NotNull
    public static final CacheByClass<KClassImpl<? extends Object>> f160454a = CacheByClassKt.m124036a(C56186a.f223049d);

    /* renamed from: b */
    @NotNull
    public static final CacheByClass<KPackageImpl> f160455b = CacheByClassKt.m124036a(C56190b.f223052d);

    /* renamed from: c */
    @NotNull
    public static final CacheByClass<KType> f160456c = CacheByClassKt.m124036a(C56194c.f223059d);

    /* renamed from: d */
    @NotNull
    public static final CacheByClass<KType> f160457d = CacheByClassKt.m124036a(C56197d.f223064d);

    /* renamed from: e */
    @NotNull
    public static final CacheByClass<ConcurrentHashMap<Pair<List<KTypeProjection>, Boolean>, KType>> f160458e = CacheByClassKt.m124036a(C56200e.f223068d);

    /* renamed from: a */
    public static final KType m124037a(Class it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return KClassifiers.m124022b(m124049m(it), C41063f.m123527n(), false, C41063f.m123527n());
    }

    /* renamed from: b */
    public static final ConcurrentHashMap m124038b(Class it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new ConcurrentHashMap();
    }

    /* renamed from: c */
    public static final KType m124039c(Class it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return KClassifiers.m124022b(m124049m(it), C41063f.m123527n(), true, C41063f.m123527n());
    }

    /* renamed from: d */
    public static final KClassImpl m124040d(Class it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new KClassImpl(it);
    }

    /* renamed from: e */
    public static final KPackageImpl m124041e(Class it) {
        Intrinsics.checkNotNullParameter(it, "it");
        return new KPackageImpl(it);
    }

    @NotNull
    /* renamed from: k */
    public static final <T> KType m124047k(@NotNull Class<T> jClass, @NotNull List<KTypeProjection> arguments, boolean z14) {
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        Intrinsics.checkNotNullParameter(arguments, "arguments");
        return arguments.isEmpty() ? z14 ? f160457d.mo124035a(jClass) : f160456c.mo124035a(jClass) : m124048l(jClass, arguments, z14);
    }

    /* renamed from: l */
    public static final <T> KType m124048l(Class<T> cls, List<KTypeProjection> list, boolean z14) {
        ConcurrentHashMap<Pair<List<KTypeProjection>, Boolean>, KType> concurrentHashMapMo124035a = f160458e.mo124035a(cls);
        Pair<List<KTypeProjection>, Boolean> pairM122991a = TuplesKt.m122991a(list, Boolean.valueOf(z14));
        KType kType = concurrentHashMapMo124035a.get(pairM122991a);
        if (kType == null) {
            KType kTypeM124022b = KClassifiers.m124022b(m124049m(cls), list, z14, C41063f.m123527n());
            KType kTypePutIfAbsent = concurrentHashMapMo124035a.putIfAbsent(pairM122991a, kTypeM124022b);
            kType = kTypePutIfAbsent == null ? kTypeM124022b : kTypePutIfAbsent;
        }
        Intrinsics.checkNotNullExpressionValue(kType, "getOrPut(...)");
        return kType;
    }

    @NotNull
    /* renamed from: m */
    public static final <T> KClassImpl<T> m124049m(@NotNull Class<T> jClass) {
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        KAnnotatedElement kAnnotatedElementMo124035a = f160454a.mo124035a(jClass);
        Intrinsics.m123813h(kAnnotatedElementMo124035a, "null cannot be cast to non-null type kotlin.reflect.jvm.internal.KClassImpl<T of kotlin.reflect.jvm.internal.CachesKt.getOrCreateKotlinClass>");
        return (KClassImpl) kAnnotatedElementMo124035a;
    }

    @NotNull
    /* renamed from: n */
    public static final <T> KDeclarationContainer m124050n(@NotNull Class<T> jClass) {
        Intrinsics.checkNotNullParameter(jClass, "jClass");
        return f160455b.mo124035a(jClass);
    }
}
