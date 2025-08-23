package sa;

import com.apollographql.apollo.exception.ApolloException;
import com.apollographql.apollo.exception.CacheMissException;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.InterfaceC46484l0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClientCacheExtensions.kt */
@Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0016\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 *2\u00020\u0001:\u0002+,BE\b\u0002\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0004\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0002\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\u0006\u0010\b\u001a\u00020\u0007\u0012\b\u0010\n\u001a\u0004\u0018\u00010\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b¢\u0006\u0004\b\r\u0010\u000eJ\r\u0010\u0010\u001a\u00020\u000f¢\u0006\u0004\b\u0010\u0010\u0011R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0012\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015R\u0017\u0010\u0004\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0016\u0010\u0013\u001a\u0004\b\u0017\u0010\u0015R\u0017\u0010\u0005\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0018\u0010\u0013\u001a\u0004\b\u0019\u0010\u0015R\u0017\u0010\u0006\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001a\u0010\u0013\u001a\u0004\b\u001b\u0010\u0015R\u0017\u0010\b\u001a\u00020\u00078\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001c\u001a\u0004\b\u001a\u0010\u001dR\u0019\u0010\n\u001a\u0004\u0018\u00010\t8\u0006¢\u0006\f\n\u0004\b\u001e\u0010\u001f\u001a\u0004\b \u0010!R\u0019\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0006¢\u0006\f\n\u0004\b\"\u0010#\u001a\u0004\b$\u0010%R\u0018\u0010)\u001a\u0006\u0012\u0002\b\u00030&8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b'\u0010(¨\u0006-"}, m122960d2 = {"Lsa/g;", "Lma/l0$b;", "", "cacheStartMillis", "cacheEndMillis", "networkStartMillis", "networkEndMillis", "", "isCacheHit", "Lcom/apollographql/apollo/exception/CacheMissException;", "cacheMissException", "Lcom/apollographql/apollo/exception/ApolloException;", "networkException", "<init>", "(JJJJZLcom/apollographql/apollo/exception/CacheMissException;Lcom/apollographql/apollo/exception/ApolloException;)V", "Lsa/g$a;", "g", "()Lsa/g$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "J", "getCacheStartMillis", "()J", "d", "getCacheEndMillis", "e", "getNetworkStartMillis", PhoneLaunchActivity.TAG, "getNetworkEndMillis", "Z", "()Z", "h", "Lcom/apollographql/apollo/exception/CacheMissException;", "getCacheMissException", "()Lcom/apollographql/apollo/exception/CacheMissException;", "i", "Lcom/apollographql/apollo/exception/ApolloException;", "getNetworkException", "()Lcom/apollographql/apollo/exception/ApolloException;", "Lma/l0$c;", "getKey", "()Lma/l0$c;", Element.JSON_PROPERTY_KEY, "j", "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "apollo-normalized-cache"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: sa.g */
/* loaded from: classes12.dex */
public final class C68106g implements InterfaceC46484l0.b {

    /* renamed from: j, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: c, reason: from kotlin metadata */
    public final long cacheStartMillis;

    /* renamed from: d, reason: from kotlin metadata */
    public final long cacheEndMillis;

    /* renamed from: e, reason: from kotlin metadata */
    public final long networkStartMillis;

    /* renamed from: f, reason: from kotlin metadata */
    public final long networkEndMillis;

    /* renamed from: g, reason: from kotlin metadata */
    public final boolean isCacheHit;

    /* renamed from: h, reason: from kotlin metadata */
    public final CacheMissException cacheMissException;

    /* renamed from: i, reason: from kotlin metadata */
    public final ApolloException networkException;

    /* compiled from: ClientCacheExtensions.kt */
    @Metadata(m122959d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u0015\u0010\u0006\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\t\u001a\u00020\u00002\u0006\u0010\b\u001a\u00020\u0004¢\u0006\u0004\b\t\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\u00002\u0006\u0010\n\u001a\u00020\u0004¢\u0006\u0004\b\u000b\u0010\u0007J\u0015\u0010\r\u001a\u00020\u00002\u0006\u0010\f\u001a\u00020\u0004¢\u0006\u0004\b\r\u0010\u0007J\u0015\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J\u0017\u0010\u0014\u001a\u00020\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u0017\u0010\u0018\u001a\u00020\u00002\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\r\u0010\u001b\u001a\u00020\u001a¢\u0006\u0004\b\u001b\u0010\u001cR\u0016\u0010\u0005\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001b\u0010\u001dR\u0016\u0010\b\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\t\u0010\u001dR\u0016\u0010\n\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0010\u0010\u001dR\u0016\u0010\f\u001a\u00020\u00048\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0014\u0010\u001dR\u0016\u0010\u000f\u001a\u00020\u000e8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0006\u0010\u001eR\u0018\u0010\u0013\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\r\u0010\u001fR\u0018\u0010\u0017\u001a\u0004\u0018\u00010\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u0018\u0010 ¨\u0006!"}, m122960d2 = {"Lsa/g$a;", "", "<init>", "()V", "", "cacheStartMillis", "e", "(J)Lsa/g$a;", "cacheEndMillis", "b", "networkStartMillis", "h", "networkEndMillis", PhoneLaunchActivity.TAG, "", "cacheHit", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Z)Lsa/g$a;", "Lcom/apollographql/apollo/exception/CacheMissException;", "cacheMissException", "d", "(Lcom/apollographql/apollo/exception/CacheMissException;)Lsa/g$a;", "Lcom/apollographql/apollo/exception/ApolloException;", "networkException", "g", "(Lcom/apollographql/apollo/exception/ApolloException;)Lsa/g$a;", "Lsa/g;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lsa/g;", "J", "Z", "Lcom/apollographql/apollo/exception/CacheMissException;", "Lcom/apollographql/apollo/exception/ApolloException;", "apollo-normalized-cache"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sa.g$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        public long cacheStartMillis;

        /* renamed from: b, reason: from kotlin metadata */
        public long cacheEndMillis;

        /* renamed from: c, reason: from kotlin metadata */
        public long networkStartMillis;

        /* renamed from: d, reason: from kotlin metadata */
        public long networkEndMillis;

        /* renamed from: e, reason: from kotlin metadata */
        public boolean cacheHit;

        /* renamed from: f, reason: from kotlin metadata */
        public CacheMissException cacheMissException;

        /* renamed from: g, reason: from kotlin metadata */
        public ApolloException networkException;

        @NotNull
        /* renamed from: a */
        public final C68106g m213769a() {
            return new C68106g(this.cacheStartMillis, this.cacheEndMillis, this.networkStartMillis, this.networkEndMillis, this.cacheHit, this.cacheMissException, this.networkException, null);
        }

        @NotNull
        /* renamed from: b */
        public final a m213770b(long cacheEndMillis) {
            this.cacheEndMillis = cacheEndMillis;
            return this;
        }

        @NotNull
        /* renamed from: c */
        public final a m213771c(boolean cacheHit) {
            this.cacheHit = cacheHit;
            return this;
        }

        @NotNull
        /* renamed from: d */
        public final a m213772d(CacheMissException cacheMissException) {
            this.cacheMissException = cacheMissException;
            return this;
        }

        @NotNull
        /* renamed from: e */
        public final a m213773e(long cacheStartMillis) {
            this.cacheStartMillis = cacheStartMillis;
            return this;
        }

        @NotNull
        /* renamed from: f */
        public final a m213774f(long networkEndMillis) {
            this.networkEndMillis = networkEndMillis;
            return this;
        }

        @NotNull
        /* renamed from: g */
        public final a m213775g(ApolloException networkException) {
            this.networkException = networkException;
            return this;
        }

        @NotNull
        /* renamed from: h */
        public final a m213776h(long networkStartMillis) {
            this.networkStartMillis = networkStartMillis;
            return this;
        }
    }

    /* compiled from: ClientCacheExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lsa/g$b;", "Lma/l0$c;", "Lsa/g;", "<init>", "()V", "apollo-normalized-cache"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sa.g$b, reason: from kotlin metadata */
    public static final class Companion implements InterfaceC46484l0.c<C68106g> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }

    public /* synthetic */ C68106g(long j14, long j15, long j16, long j17, boolean z14, CacheMissException cacheMissException, ApolloException apolloException, DefaultConstructorMarker defaultConstructorMarker) {
        this(j14, j15, j16, j17, z14, cacheMissException, apolloException);
    }

    /* renamed from: f, reason: from getter */
    public final boolean getIsCacheHit() {
        return this.isCacheHit;
    }

    @NotNull
    /* renamed from: g */
    public final a m213768g() {
        return new a().m213773e(this.cacheStartMillis).m213770b(this.cacheEndMillis).m213776h(this.networkStartMillis).m213774f(this.networkEndMillis).m213771c(this.isCacheHit).m213775g(this.networkException);
    }

    @Override // ma.InterfaceC46484l0.b
    @NotNull
    public InterfaceC46484l0.c<?> getKey() {
        return INSTANCE;
    }

    public C68106g(long j14, long j15, long j16, long j17, boolean z14, CacheMissException cacheMissException, ApolloException apolloException) {
        this.cacheStartMillis = j14;
        this.cacheEndMillis = j15;
        this.networkStartMillis = j16;
        this.networkEndMillis = j17;
        this.isCacheHit = z14;
        this.cacheMissException = cacheMissException;
        this.networkException = apolloException;
    }
}
