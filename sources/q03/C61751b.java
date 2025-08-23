package q03;

import aw3.InterfaceC5604i;
import com.apollographql.apollo.exception.ApolloException;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import la.C43323a;
import la.C43325c;
import ma.C46469e;
import ma.InterfaceC46494q0;
import ma.InterfaceC46510y0;
import org.jetbrains.annotations.NotNull;
import sa.C68114o;
import sa.EnumC68109j;

/* compiled from: GraphQLClientImp.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\b\u0001\u0018\u00002\u00020\u0001B\u0011\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J4\u0010\f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b0\n\"\b\b\u0000\u0010\u0007*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0096@¢\u0006\u0004\b\f\u0010\rJ.\u0010\u000e\u001a\b\u0012\u0004\u0012\u00028\u00000\u000b\"\b\b\u0000\u0010\u0007*\u00020\u00062\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\bH\u0096@¢\u0006\u0004\b\u000e\u0010\rJ4\u0010\u0012\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u000b0\n\"\b\b\u0000\u0010\u0007*\u00020\u000f2\f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00000\u0010H\u0096@¢\u0006\u0004\b\u0012\u0010\u0013R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\f\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016¨\u0006\u0017"}, m122960d2 = {"Lq03/b;", "Lq03/a;", "Lla/c;", "apolloClient", "<init>", "(Lla/c;)V", "Lma/y0$a;", "D", "Lma/y0;", "query", "Law3/i;", "Lma/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lma/y0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lma/q0$a;", "Lma/q0;", "mutation", "b", "(Lma/q0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Lla/c;", "getApolloClient", "()Lla/c;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: q03.b */
/* loaded from: classes3.dex */
public final class C61751b implements InterfaceC61750a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final C43325c apolloClient;

    public C61751b(@NotNull C43325c apolloClient) {
        Intrinsics.checkNotNullParameter(apolloClient, "apolloClient");
        this.apolloClient = apolloClient;
    }

    @Override // q03.InterfaceC61750a
    /* renamed from: a */
    public <D extends InterfaceC46510y0.a> Object mo192572a(@NotNull InterfaceC46510y0<D> interfaceC46510y0, @NotNull Continuation<? super InterfaceC5604i<C46469e<D>>> continuation) {
        return ((C43323a) C68114o.m213793f(this.apolloClient.m136657x(interfaceC46510y0), EnumC68109j.f272421g)).m136643l();
    }

    @Override // q03.InterfaceC61750a
    /* renamed from: b */
    public <D extends InterfaceC46494q0.a> Object mo192573b(@NotNull InterfaceC46494q0<D> interfaceC46494q0, @NotNull Continuation<? super InterfaceC5604i<C46469e<D>>> continuation) {
        return this.apolloClient.m136656v(interfaceC46494q0).m136643l();
    }

    @Override // q03.InterfaceC61750a
    /* renamed from: c */
    public <D extends InterfaceC46510y0.a> Object mo192574c(@NotNull InterfaceC46510y0<D> interfaceC46510y0, @NotNull Continuation<? super C46469e<D>> continuation) throws ApolloException {
        return ((C43323a) C68114o.m213793f(this.apolloClient.m136657x(interfaceC46510y0), EnumC68109j.f272421g)).m136638g(continuation);
    }
}
