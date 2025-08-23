package uz2;

import aw3.InterfaceC5604i;
import bk0.ViewMetadata;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import ma.C46469e;
import ma.InterfaceC46494q0;
import ma.InterfaceC46510y0;
import org.jetbrains.annotations.NotNull;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;

/* compiled from: SharedUIRemoteDataSource.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001JX\u0010\u0010\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000f0\u000e\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\fH§@¢\u0006\u0004\b\u0010\u0010\u0011J>\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000f0\u000e\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\b\b\u0002\u0010\u0013\u001a\u00020\u0012H¦@¢\u0006\u0004\b\u0014\u0010\u0015JR\u0010\u001b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000f0\u000e\"\b\b\u0000\u0010\u0003*\u00020\u00162\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u00172\u0012\b\u0002\u0010\u001a\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00192\b\b\u0002\u0010\t\u001a\u00020\bH§@¢\u0006\u0004\b\u001b\u0010\u001cJ\\\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000f0\u000e\"\b\b\u0000\u0010\u0003*\u00020\u00162\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00000\u00172\u0012\b\u0002\u0010\u001a\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u00192\b\b\u0002\u0010\t\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u001dH¦@¢\u0006\u0004\b\u001f\u0010 ¨\u0006!"}, m122960d2 = {"Luz2/k;", "", "Lma/y0$a;", "D", "Lma/y0;", "query", "Lvz2/e;", "batching", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "", "enableAutoPersistedQueries", "Law3/i;", "Lma/e;", "b", "(Lma/y0;Lvz2/e;Lwz2/a;Luz2/f;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luz2/j;", "queryConfig", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lma/y0;Luz2/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lma/q0$a;", "Lma/q0;", "mutation", "", "refetchQueries", "d", "(Lma/q0;Ljava/util/List;Lwz2/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbk0/d;", "viewMetadata", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lma/q0;Ljava/util/List;Lwz2/a;Lbk0/d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uz2.k */
/* loaded from: classes2.dex */
public interface InterfaceC76870k {

    /* compiled from: SharedUIRemoteDataSource.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uz2.k$a */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ Object m240790a(InterfaceC76870k interfaceC76870k, InterfaceC46494q0 interfaceC46494q0, List list, EnumC81214a enumC81214a, ViewMetadata viewMetadata, Continuation continuation, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: putData");
            }
            if ((i14 & 2) != 0) {
                list = C41063f.m123527n();
            }
            List list2 = list;
            if ((i14 & 4) != 0) {
                enumC81214a = EnumC81214a.f335354d;
            }
            return interfaceC76870k.mo240788c(interfaceC46494q0, list2, enumC81214a, viewMetadata, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: b */
        public static /* synthetic */ Object m240791b(InterfaceC76870k interfaceC76870k, InterfaceC46494q0 interfaceC46494q0, List list, EnumC81214a enumC81214a, Continuation continuation, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: putData");
            }
            if ((i14 & 2) != 0) {
                list = C41063f.m123527n();
            }
            if ((i14 & 4) != 0) {
                enumC81214a = EnumC81214a.f335354d;
            }
            return interfaceC76870k.mo240789d(interfaceC46494q0, list, enumC81214a, continuation);
        }
    }

    /* renamed from: a */
    <D extends InterfaceC46510y0.a> Object mo240786a(@NotNull InterfaceC46510y0<D> interfaceC46510y0, @NotNull C76869j c76869j, @NotNull Continuation<? super InterfaceC5604i<C46469e<D>>> continuation);

    @Deprecated
    /* renamed from: b */
    <D extends InterfaceC46510y0.a> Object mo240787b(@NotNull InterfaceC46510y0<D> interfaceC46510y0, @NotNull AbstractC78634e abstractC78634e, @NotNull EnumC81214a enumC81214a, @NotNull EnumC76865f enumC76865f, boolean z14, @NotNull Continuation<? super InterfaceC5604i<C46469e<D>>> continuation);

    /* renamed from: c */
    <D extends InterfaceC46494q0.a> Object mo240788c(@NotNull InterfaceC46494q0<D> interfaceC46494q0, @NotNull List<? extends InterfaceC46510y0<?>> list, @NotNull EnumC81214a enumC81214a, ViewMetadata viewMetadata, @NotNull Continuation<? super InterfaceC5604i<C46469e<D>>> continuation);

    @Deprecated
    /* renamed from: d */
    <D extends InterfaceC46494q0.a> Object mo240789d(@NotNull InterfaceC46494q0<D> interfaceC46494q0, @NotNull List<? extends InterfaceC46510y0<?>> list, @NotNull EnumC81214a enumC81214a, @NotNull Continuation<? super InterfaceC5604i<C46469e<D>>> continuation);
}
