package za;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import p173d9.InterfaceC21374b;
import p173d9.InterfaceC21376d;
import p173d9.InterfaceC21378f;
import p770ya.InterfaceC85131a;
import za.C86971a;

/* compiled from: JsonDatabaseImpl.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a!\u0010\u0004\u001a\u00020\u0001*\b\u0012\u0004\u0012\u00020\u00010\u00002\u0006\u0010\u0003\u001a\u00020\u0002H\u0000¢\u0006\u0004\b\u0004\u0010\u0005\"*\u0010\u000b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\b0\u00070\u0006*\b\u0012\u0004\u0012\u00020\u00010\u00008@X\u0080\u0004¢\u0006\u0006\u001a\u0004\b\t\u0010\n¨\u0006\f"}, m122960d2 = {"Lkotlin/reflect/KClass;", "Lya/a;", "Ld9/d;", "driver", "b", "(Lkotlin/reflect/KClass;Ld9/d;)Lya/a;", "Ld9/f;", "Ld9/b$b;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lkotlin/reflect/KClass;)Ld9/f;", "schema", "apollo-normalized-cache-sqlite_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: za.b */
/* loaded from: classes12.dex */
public final class C86972b {
    @NotNull
    /* renamed from: a */
    public static final InterfaceC21378f<InterfaceC21374b.b<Unit>> m272969a(@NotNull KClass<InterfaceC85131a> kClass) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        return C86971a.a.f359258a;
    }

    @NotNull
    /* renamed from: b */
    public static final InterfaceC85131a m272970b(@NotNull KClass<InterfaceC85131a> kClass, @NotNull InterfaceC21376d driver) {
        Intrinsics.checkNotNullParameter(kClass, "<this>");
        Intrinsics.checkNotNullParameter(driver, "driver");
        return new C86971a(driver);
    }
}
