package rw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import java.util.concurrent.ConcurrentHashMap;
import kotlin.Metadata;
import kotlin.jvm.JvmClassMappingKt;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import nw3.InterfaceC56343d;
import org.jetbrains.annotations.NotNull;

/* compiled from: Caching.kt */
@Metadata(m122959d1 = {"\u00002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0000\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0002\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u00028\u00000\u0002B'\u0012\u001e\u0010\u0006\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00050\u0003¢\u0006\u0004\b\u0007\u0010\bJ%\u0010\u000b\u001a\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00052\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\t0\u0004H\u0016¢\u0006\u0004\b\u000b\u0010\fR,\u0010\u0006\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0004\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00050\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000b\u0010\rR*\u0010\u0013\u001a\u0018\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u000f\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00100\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012¨\u0006\u0014"}, m122960d2 = {"Lrw3/y;", "T", "Lrw3/t2;", "Lkotlin/Function1;", "Lkotlin/reflect/KClass;", "Lnw3/d;", "compute", "<init>", "(Lkotlin/jvm/functions/Function1;)V", "", Element.JSON_PROPERTY_KEY, PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/reflect/KClass;)Lnw3/d;", "Lkotlin/jvm/functions/Function1;", "Ljava/util/concurrent/ConcurrentHashMap;", "Ljava/lang/Class;", "Lrw3/m;", "b", "Ljava/util/concurrent/ConcurrentHashMap;", "cache", "kotlinx-serialization-core"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: rw3.y */
/* loaded from: classes11.dex */
public final class C66303y<T> implements InterfaceC66286t2<T> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Function1<KClass<?>, InterfaceC56343d<T>> compute;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final ConcurrentHashMap<Class<?>, C66248m<T>> cache;

    /* JADX WARN: Multi-variable type inference failed */
    public C66303y(@NotNull Function1<? super KClass<?>, ? extends InterfaceC56343d<T>> compute) {
        Intrinsics.checkNotNullParameter(compute, "compute");
        this.compute = compute;
        this.cache = new ConcurrentHashMap<>();
    }

    @Override // rw3.InterfaceC66286t2
    /* renamed from: a */
    public InterfaceC56343d<T> mo207857a(@NotNull KClass<Object> key) {
        C66248m<T> c66248mPutIfAbsent;
        Intrinsics.checkNotNullParameter(key, "key");
        ConcurrentHashMap<Class<?>, C66248m<T>> concurrentHashMap = this.cache;
        Class<?> clsM123762b = JvmClassMappingKt.m123762b(key);
        C66248m<T> c66248m = concurrentHashMap.get(clsM123762b);
        if (c66248m == null && (c66248mPutIfAbsent = concurrentHashMap.putIfAbsent(clsM123762b, (c66248m = new C66248m<>(this.compute.invoke(key))))) != null) {
            c66248m = c66248mPutIfAbsent;
        }
        return c66248m.serializer;
    }
}
