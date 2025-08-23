package rw3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import kotlin.reflect.KType;
import nw3.InterfaceC56343d;
import org.jetbrains.annotations.NotNull;

/* compiled from: Caching.kt */
@Metadata(m122959d1 = {"\u00008\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\u001a;\u0010\u0006\u001a\b\u0012\u0004\u0012\u00028\u00000\u0005\"\u0004\b\u0000\u0010\u00002\u001e\u0010\u0004\u001a\u001a\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u0002\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00030\u0001H\u0000¢\u0006\u0004\b\u0006\u0010\u0007\u001aI\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\f\"\u0004\b\u0000\u0010\u00002,\u0010\u0004\u001a(\u0012\n\u0012\b\u0012\u0004\u0012\u00020\t0\u0002\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\f\u0012\n\u0012\u0004\u0012\u00028\u0000\u0018\u00010\u00030\bH\u0000¢\u0006\u0004\b\r\u0010\u000e\"\u0014\u0010\u0011\u001a\u00020\u000f8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0006\u0010\u0010¨\u0006\u0012"}, m122960d2 = {"T", "Lkotlin/Function1;", "Lkotlin/reflect/KClass;", "Lnw3/d;", "factory", "Lrw3/t2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/jvm/functions/Function1;)Lrw3/t2;", "Lkotlin/Function2;", "", "", "Lkotlin/reflect/KType;", "Lrw3/a2;", "b", "(Lkotlin/jvm/functions/Function2;)Lrw3/a2;", "", "Z", "useClassValue", "kotlinx-serialization-core"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rw3.o */
/* loaded from: classes11.dex */
public final class C66258o {

    /* renamed from: a */
    public static final boolean f265796a;

    static {
        boolean z14;
        try {
            Class.forName("java.lang.ClassValue");
            z14 = true;
        } catch (Throwable unused) {
            z14 = false;
        }
        f265796a = z14;
    }

    @NotNull
    /* renamed from: a */
    public static final <T> InterfaceC66286t2<T> m207793a(@NotNull Function1<? super KClass<?>, ? extends InterfaceC56343d<T>> factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return f265796a ? new C66283t(factory) : new C66303y(factory);
    }

    @NotNull
    /* renamed from: b */
    public static final <T> InterfaceC66191a2<T> m207794b(@NotNull Function2<? super KClass<Object>, ? super List<? extends KType>, ? extends InterfaceC56343d<T>> factory) {
        Intrinsics.checkNotNullParameter(factory, "factory");
        return f265796a ? new C66287u(factory) : new C66307z(factory);
    }
}
