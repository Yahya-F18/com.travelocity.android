package q03;

import aw3.InterfaceC5604i;
import com.apollographql.apollo.exception.ApolloException;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import ma.C46469e;
import ma.InterfaceC46494q0;
import ma.InterfaceC46510y0;
import org.jetbrains.annotations.NotNull;

/* compiled from: GraphQLClient.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J4\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00070\u0006\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H¦@¢\u0006\u0004\b\b\u0010\tJ.\u0010\n\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\"\b\b\u0000\u0010\u0003*\u00020\u00022\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004H¦@¢\u0006\u0004\b\n\u0010\tJ4\u0010\u000e\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00000\u00070\u0006\"\b\b\u0000\u0010\u0003*\u00020\u000b2\f\u0010\r\u001a\b\u0012\u0004\u0012\u00028\u00000\fH¦@¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lq03/a;", "", "Lma/y0$a;", "D", "Lma/y0;", "query", "Law3/i;", "Lma/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lma/y0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lma/q0$a;", "Lma/q0;", "mutation", "b", "(Lma/q0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: q03.a */
/* loaded from: classes3.dex */
public interface InterfaceC61750a {
    /* renamed from: a */
    <D extends InterfaceC46510y0.a> Object mo192572a(@NotNull InterfaceC46510y0<D> interfaceC46510y0, @NotNull Continuation<? super InterfaceC5604i<C46469e<D>>> continuation);

    /* renamed from: b */
    <D extends InterfaceC46494q0.a> Object mo192573b(@NotNull InterfaceC46494q0<D> interfaceC46494q0, @NotNull Continuation<? super InterfaceC5604i<C46469e<D>>> continuation);

    /* renamed from: c */
    <D extends InterfaceC46510y0.a> Object mo192574c(@NotNull InterfaceC46510y0<D> interfaceC46510y0, @NotNull Continuation<? super C46469e<D>> continuation) throws ApolloException;
}
