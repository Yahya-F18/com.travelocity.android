package uz2;

import aw3.InterfaceC5604i;
import bk0.ViewMetadata;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.coroutines.Continuation;
import ma.InterfaceC46494q0;
import ma.InterfaceC46510y0;
import org.jetbrains.annotations.NotNull;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;

/* compiled from: SharedUIRepo.kt */
@Metadata(m122959d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001Jf\u0010\u0011\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00100\u000f\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u00062\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\f2\b\b\u0002\u0010\u000e\u001a\u00020\fH§@¢\u0006\u0004\b\u0011\u0010\u0012J<\u0010\u0015\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00100\u000f\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00042\u0006\u0010\u0014\u001a\u00020\u0013H¦@¢\u0006\u0004\b\u0015\u0010\u0016JH\u0010\u001c\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00100\u000f\"\b\b\u0000\u0010\u0003*\u00020\u00172\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00182\u0012\b\u0002\u0010\u001b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u001aH§@¢\u0006\u0004\b\u001c\u0010\u001dJT\u0010 \u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00100\u000f\"\b\b\u0000\u0010\u0003*\u00020\u00172\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00028\u00000\u00182\u0012\b\u0002\u0010\u001b\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\u00040\u001a2\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u001eH¦@¢\u0006\u0004\b \u0010!¨\u0006\""}, m122960d2 = {"Luz2/n;", "", "Lma/y0$a;", "D", "Lma/y0;", "query", "Lvz2/e;", "batching", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "", "allowPartialSuccess", "enableAutoPersistedQueries", "Law3/i;", "Luz2/d;", "d", "(Lma/y0;Lvz2/e;Lwz2/a;Luz2/f;ZZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luz2/j;", "queryConfig", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lma/y0;Luz2/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lma/q0$a;", "Lma/q0;", "mutation", "", "refetchQueries", "b", "(Lma/q0;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbk0/d;", "viewMetadata", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lma/q0;Ljava/util/List;Lbk0/d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uz2.n */
/* loaded from: classes2.dex */
public interface InterfaceC76873n {

    /* compiled from: SharedUIRepo.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: uz2.n$a */
    public static final class a {
        /* renamed from: a */
        public static /* synthetic */ Object m240799a(InterfaceC76873n interfaceC76873n, InterfaceC46510y0 interfaceC46510y0, AbstractC78634e abstractC78634e, EnumC81214a enumC81214a, EnumC76865f enumC76865f, boolean z14, boolean z15, Continuation continuation, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getData");
            }
            if ((i14 & 2) != 0) {
                abstractC78634e = AbstractC78634e.b.f322201b;
            }
            AbstractC78634e abstractC78634e2 = abstractC78634e;
            if ((i14 & 4) != 0) {
                enumC81214a = EnumC81214a.f335354d;
            }
            EnumC81214a enumC81214a2 = enumC81214a;
            if ((i14 & 8) != 0) {
                enumC76865f = EnumC76865f.f311913e;
            }
            EnumC76865f enumC76865f2 = enumC76865f;
            if ((i14 & 16) != 0) {
                z14 = false;
            }
            boolean z16 = z14;
            if ((i14 & 32) != 0) {
                z15 = true;
            }
            return interfaceC76873n.mo240798d(interfaceC46510y0, abstractC78634e2, enumC81214a2, enumC76865f2, z16, z15, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: b */
        public static /* synthetic */ Object m240800b(InterfaceC76873n interfaceC76873n, InterfaceC46494q0 interfaceC46494q0, List list, ViewMetadata c6673d, Continuation continuation, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: putData");
            }
            if ((i14 & 2) != 0) {
                list = C41063f.m123527n();
            }
            if ((i14 & 4) != 0) {
                c6673d = null;
            }
            return interfaceC76873n.mo240797c(interfaceC46494q0, list, c6673d, continuation);
        }

        /* JADX WARN: Multi-variable type inference failed */
        /* renamed from: c */
        public static /* synthetic */ Object m240801c(InterfaceC76873n interfaceC76873n, InterfaceC46494q0 interfaceC46494q0, List list, Continuation continuation, int i14, Object obj) {
            if (obj != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: putData");
            }
            if ((i14 & 2) != 0) {
                list = C41063f.m123527n();
            }
            return interfaceC76873n.mo240796b(interfaceC46494q0, list, continuation);
        }
    }

    /* renamed from: a */
    <D extends InterfaceC46510y0.a> Object mo240795a(@NotNull InterfaceC46510y0<D> interfaceC46510y0, @NotNull C76869j c76869j, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC76863d<? extends D>>> continuation);

    @Deprecated
    /* renamed from: b */
    <D extends InterfaceC46494q0.a> Object mo240796b(@NotNull InterfaceC46494q0<D> interfaceC46494q0, @NotNull List<? extends InterfaceC46510y0<?>> list, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC76863d<? extends D>>> continuation);

    /* renamed from: c */
    <D extends InterfaceC46494q0.a> Object mo240797c(@NotNull InterfaceC46494q0<D> interfaceC46494q0, @NotNull List<? extends InterfaceC46510y0<?>> list, ViewMetadata c6673d, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC76863d<? extends D>>> continuation);

    @Deprecated
    /* renamed from: d */
    <D extends InterfaceC46510y0.a> Object mo240798d(@NotNull InterfaceC46510y0<D> interfaceC46510y0, @NotNull AbstractC78634e abstractC78634e, @NotNull EnumC81214a enumC81214a, @NotNull EnumC76865f enumC76865f, boolean z14, boolean z15, @NotNull Continuation<? super InterfaceC5604i<? extends AbstractC76863d<? extends D>>> continuation);
}
