package p770ya;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import org.jetbrains.annotations.NotNull;
import p058c9.InterfaceC7640g;
import p173d9.InterfaceC21374b;
import p173d9.InterfaceC21376d;
import p173d9.InterfaceC21378f;
import za.C86972b;

/* compiled from: JsonDatabase.kt */
@Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\bf\u0018\u0000 \u00062\u00020\u0001:\u0001\u0006R\u0014\u0010\u0005\u001a\u00020\u00028&X¦\u0004¢\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004ø\u0001\u0000\u0082\u0002\u0006\n\u0004\b!0\u0001¨\u0006\u0007À\u0006\u0001"}, m122960d2 = {"Lya/a;", "Lc9/g;", "Lya/p;", "b", "()Lya/p;", "jsonQueries", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "apollo-normalized-cache-sqlite_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ya.a */
/* loaded from: classes12.dex */
public interface InterfaceC85131a extends InterfaceC7640g {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = Companion.f350488a;

    /* compiled from: JsonDatabase.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J\u0018\u0010\u0007\u001a\u00020\u00062\u0006\u0010\u0005\u001a\u00020\u0004H\u0086\u0002¢\u0006\u0004\b\u0007\u0010\bR\u001d\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u000b0\n0\t8F¢\u0006\u0006\u001a\u0004\b\f\u0010\r¨\u0006\u000f"}, m122960d2 = {"Lya/a$a;", "", "<init>", "()V", "Ld9/d;", "driver", "Lya/a;", "b", "(Ld9/d;)Lya/a;", "Ld9/f;", "Ld9/b$b;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ld9/f;", "Schema", "apollo-normalized-cache-sqlite_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ya.a$a, reason: from kotlin metadata */
    public static final class Companion {

        /* renamed from: a */
        public static final /* synthetic */ Companion f350488a = new Companion();

        @NotNull
        /* renamed from: a */
        public final InterfaceC21378f<InterfaceC21374b.b<Unit>> m267660a() {
            return C86972b.m272969a(Reflection.m123839c(InterfaceC85131a.class));
        }

        @NotNull
        /* renamed from: b */
        public final InterfaceC85131a m267661b(@NotNull InterfaceC21376d driver) {
            Intrinsics.checkNotNullParameter(driver, "driver");
            return C86972b.m272970b(Reflection.m123839c(InterfaceC85131a.class), driver);
        }
    }

    @NotNull
    /* renamed from: b */
    C85146p mo267659b();
}
