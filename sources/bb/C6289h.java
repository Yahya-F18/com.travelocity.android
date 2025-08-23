package bb;

import com.apollographql.apollo.exception.ApolloException;
import com.apollographql.apollo.exception.ApolloNetworkException;
import com.apollographql.apollo.exception.OfflineException;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

/* compiled from: RetryOnErrorInterceptor.kt */
@Metadata(m122959d1 = {"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u000f\u0010\u0001\u001a\u00020\u0000H\u0000¢\u0006\u0004\b\u0001\u0010\u0002\u001a\u0013\u0010\u0005\u001a\u00020\u0004*\u00020\u0003H\u0002¢\u0006\u0004\b\u0005\u0010\u0006\"\u0014\u0010\t\u001a\u00020\u00078\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0001\u0010\b¨\u0006\n"}, m122960d2 = {"Lbb/a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lbb/a;", "Lcom/apollographql/apollo/exception/ApolloException;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lcom/apollographql/apollo/exception/ApolloException;)Z", "Lcom/apollographql/apollo/exception/ApolloNetworkException;", "Lcom/apollographql/apollo/exception/ApolloNetworkException;", "OfflineApolloException", "apollo-runtime_release"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: bb.h */
/* loaded from: classes12.dex */
public final class C6289h {

    /* renamed from: a */
    @NotNull
    public static final ApolloNetworkException f32663a = new ApolloNetworkException("The device is offline", OfflineException.f43813d);

    @NotNull
    /* renamed from: a */
    public static final InterfaceC6282a m27590a() {
        return new C6286e(null);
    }

    /* renamed from: c */
    public static final boolean m27592c(ApolloException apolloException) {
        return apolloException instanceof ApolloNetworkException;
    }
}
