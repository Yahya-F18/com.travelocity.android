package uz2;

import aw3.InterfaceC5604i;
import bk0.ViewMetadata;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import ma.C46469e;
import ma.InterfaceC46494q0;
import ma.InterfaceC46510y0;
import org.jetbrains.annotations.NotNull;
import vz2.AbstractC78634e;
import wz2.EnumC81214a;

/* compiled from: SharedUIRemoteDataSource.kt */
@Metadata(m122959d1 = {"\u0000b\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005JT\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00130\u0012\"\b\b\u0000\u0010\u0007*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\u0011\u001a\u00020\u0010H\u0097@¢\u0006\u0004\b\u0014\u0010\u0015J<\u0010\u0018\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00130\u0012\"\b\b\u0000\u0010\u0007*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\b2\u0006\u0010\u0017\u001a\u00020\u0016H\u0096@¢\u0006\u0004\b\u0018\u0010\u0019JN\u0010\u001f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00130\u0012\"\b\b\u0000\u0010\u0007*\u00020\u001a2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u001b2\u0010\u0010\u001e\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u001d2\u0006\u0010\r\u001a\u00020\fH\u0097@¢\u0006\u0004\b\u001f\u0010 JX\u0010#\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00130\u0012\"\b\b\u0000\u0010\u0007*\u00020\u001a2\f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00000\u001b2\u0010\u0010\u001e\u001a\f\u0012\b\u0012\u0006\u0012\u0002\b\u00030\b0\u001d2\u0006\u0010\r\u001a\u00020\f2\b\u0010\"\u001a\u0004\u0018\u00010!H\u0096@¢\u0006\u0004\b#\u0010$R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010%¨\u0006&"}, m122960d2 = {"Luz2/l;", "Luz2/k;", "Luz2/h;", "apolloClient", "<init>", "(Luz2/h;)V", "Lma/y0$a;", "D", "Lma/y0;", "query", "Lvz2/e;", "batching", "Lwz2/a;", "cacheStrategy", "Luz2/f;", "fetchStrategy", "", "enableAutoPersistedQueries", "Law3/i;", "Lma/e;", "b", "(Lma/y0;Lvz2/e;Lwz2/a;Luz2/f;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luz2/j;", "queryConfig", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lma/y0;Luz2/j;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lma/q0$a;", "Lma/q0;", "mutation", "", "refetchQueries", "d", "(Lma/q0;Ljava/util/List;Lwz2/a;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lbk0/d;", "viewMetadata", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lma/q0;Ljava/util/List;Lwz2/a;Lbk0/d;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Luz2/h;", "shared-ui-core_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: uz2.l */
/* loaded from: classes2.dex */
public final class C76871l implements InterfaceC76870k {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC76867h apolloClient;

    public C76871l(@NotNull InterfaceC76867h apolloClient) {
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        this.apolloClient = apolloClient;
    }

    @Override // uz2.InterfaceC76870k
    /* renamed from: a */
    public <D extends InterfaceC46510y0.a> Object mo240786a(@NotNull InterfaceC46510y0<D> interfaceC46510y0, @NotNull C76869j c76869j, @NotNull Continuation<? super InterfaceC5604i<C46469e<D>>> continuation) {
        return this.apolloClient.mo89434d(interfaceC46510y0, c76869j, continuation);
    }

    @Override // uz2.InterfaceC76870k
    @Deprecated
    /* renamed from: b */
    public <D extends InterfaceC46510y0.a> Object mo240787b(@NotNull InterfaceC46510y0<D> interfaceC46510y0, @NotNull AbstractC78634e abstractC78634e, @NotNull EnumC81214a enumC81214a, @NotNull EnumC76865f enumC76865f, boolean z14, @NotNull Continuation<? super InterfaceC5604i<C46469e<D>>> continuation) {
        return this.apolloClient.mo89432b(interfaceC46510y0, abstractC78634e, enumC81214a, enumC76865f, z14, continuation);
    }

    @Override // uz2.InterfaceC76870k
    /* renamed from: c */
    public <D extends InterfaceC46494q0.a> Object mo240788c(@NotNull InterfaceC46494q0<D> interfaceC46494q0, @NotNull List<? extends InterfaceC46510y0<?>> list, @NotNull EnumC81214a enumC81214a, ViewMetadata viewMetadata, @NotNull Continuation<? super InterfaceC5604i<C46469e<D>>> continuation) {
        return this.apolloClient.mo89431a(interfaceC46494q0, list, viewMetadata, continuation);
    }

    @Override // uz2.InterfaceC76870k
    @Deprecated
    /* renamed from: d */
    public <D extends InterfaceC46494q0.a> Object mo240789d(@NotNull InterfaceC46494q0<D> interfaceC46494q0, @NotNull List<? extends InterfaceC46510y0<?>> list, @NotNull EnumC81214a enumC81214a, @NotNull Continuation<? super InterfaceC5604i<C46469e<D>>> continuation) {
        return this.apolloClient.mo89433c(interfaceC46494q0, list, continuation);
    }
}
