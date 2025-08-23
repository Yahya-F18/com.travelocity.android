package ma;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import ma.InterfaceC46502u0;
import ma.InterfaceC46502u0.a;
import na.EnumC53886h;
import na.HttpHeader;
import org.jetbrains.annotations.NotNull;

/* compiled from: ApolloRequest.kt */
@Metadata(m122959d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b!\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0001 B\u008b\u0001\b\u0002\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u0004\u0012\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007\u0012\u0006\u0010\n\u001a\u00020\t\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\u000e\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0010\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a¢\u0006\u0004\b\u001b\u0010\u001cJ-\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00010\u001a\"\b\b\u0001\u0010\u001d*\u00020\u00012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004H\u0007¢\u0006\u0004\b\u001e\u0010\u001fR\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00000\u00048\u0006¢\u0006\f\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#R\u001b\u0010\b\u001a\u00060\u0006j\u0002`\u00078\u0006¢\u0006\f\n\u0004\b$\u0010%\u001a\u0004\b&\u0010'R\u001a\u0010\n\u001a\u00020\t8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b(\u0010)\u001a\u0004\b(\u0010*R\u001c\u0010\f\u001a\u0004\u0018\u00010\u000b8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.R\"\u0010\u000f\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\r8\u0016X\u0096\u0004¢\u0006\f\n\u0004\b/\u00100\u001a\u0004\b/\u00101R\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b-\u00102\u001a\u0004\b3\u00104R\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b\"\u00102\u001a\u0004\b5\u00104R\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b&\u00102\u001a\u0004\b$\u00104R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u00108\u0016X\u0096\u0004¢\u0006\f\n\u0004\b6\u00102\u001a\u0004\b \u00104R\u0019\u0010\u0015\u001a\u0004\u0018\u00010\u00108\u0006¢\u0006\f\n\u0004\b3\u00102\u001a\u0004\b7\u00104R\"\u0010\u0016\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b5\u00102\u0012\u0004\b8\u00109\u001a\u0004\b6\u00104R\"\u0010\u0017\u001a\u0004\u0018\u00010\u00108\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b\u001b\u00102\u0012\u0004\b:\u00109\u001a\u0004\b+\u00104¨\u0006;"}, m122960d2 = {"Lma/d;", "Lma/u0$a;", "D", "", "Lma/u0;", "operation", "Ljava/util/UUID;", "Lcom/benasher44/uuid/Uuid;", "requestUuid", "Lma/l0;", "executionContext", "Lna/h;", "httpMethod", "", "Lna/f;", "httpHeaders", "", "sendApqExtensions", "sendDocument", "enableAutoPersistedQueries", "canBeBatched", "ignoreApolloClientHttpHeaders", "retryOnError", "failFastIfOffline", "<init>", "(Lma/u0;Ljava/util/UUID;Lma/l0;Lna/h;Ljava/util/List;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;Ljava/lang/Boolean;)V", "Lma/d$a;", "l", "()Lma/d$a;", "E", "m", "(Lma/u0;)Lma/d$a;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/u0;", "g", "()Lma/u0;", "b", "Ljava/util/UUID;", "h", "()Ljava/util/UUID;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lma/l0;", "()Lma/l0;", "d", "Lna/h;", PhoneLaunchActivity.TAG, "()Lna/h;", "e", "Ljava/util/List;", "()Ljava/util/List;", "Ljava/lang/Boolean;", "j", "()Ljava/lang/Boolean;", "k", "i", "getIgnoreApolloClientHttpHeaders", "getRetryOnError$annotations", "()V", "getFailFastIfOffline$annotations", "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ma.d */
/* loaded from: classes12.dex */
public final class C46467d<D extends InterfaceC46502u0.a> {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC46502u0<D> operation;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final UUID requestUuid;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC46484l0 executionContext;

    /* renamed from: d, reason: from kotlin metadata */
    public final EnumC53886h httpMethod;

    /* renamed from: e, reason: from kotlin metadata */
    public final List<HttpHeader> httpHeaders;

    /* renamed from: f, reason: from kotlin metadata */
    public final Boolean sendApqExtensions;

    /* renamed from: g, reason: from kotlin metadata */
    public final Boolean sendDocument;

    /* renamed from: h, reason: from kotlin metadata */
    public final Boolean enableAutoPersistedQueries;

    /* renamed from: i, reason: from kotlin metadata */
    public final Boolean canBeBatched;

    /* renamed from: j, reason: from kotlin metadata */
    public final Boolean ignoreApolloClientHttpHeaders;

    /* renamed from: k, reason: from kotlin metadata */
    public final Boolean retryOnError;

    /* renamed from: l, reason: from kotlin metadata */
    public final Boolean failFastIfOffline;

    /* compiled from: ApolloRequest.kt */
    @Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u001f\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00028\u00010\u00000\u0003B\u0015\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u001f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\n\u0010\n\u001a\u00060\bj\u0002`\t¢\u0006\u0004\b\u000b\u0010\fJ\u001b\u0010\u000f\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u000e\u001a\u00020\r¢\u0006\u0004\b\u000f\u0010\u0010J\u001d\u0010\u0011\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0011\u0010\u0010J\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012¢\u0006\u0004\b\u0014\u0010\u0015J\u001f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016H\u0016¢\u0006\u0004\b\u0018\u0010\u0019J%\u0010\u001d\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aH\u0016¢\u0006\u0004\b\u001d\u0010\u001eJ%\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010!\u001a\u00020\u001fH\u0016¢\u0006\u0004\b\"\u0010#J\u001f\u0010%\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\u0010$\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b%\u0010\u0015J\u001f\u0010'\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\u0010&\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b'\u0010\u0015J\u001f\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\u0010(\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b)\u0010\u0015J\u001f\u0010+\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\u0010*\u001a\u0004\u0018\u00010\u0012H\u0016¢\u0006\u0004\b+\u0010\u0015J\u001f\u0010-\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\u0010,\u001a\u0004\u0018\u00010\u0012H\u0007¢\u0006\u0004\b-\u0010\u0015J\u001f\u0010/\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\u0010.\u001a\u0004\u0018\u00010\u0012H\u0007¢\u0006\u0004\b/\u0010\u0015J\u0013\u00101\u001a\b\u0012\u0004\u0012\u00028\u000100¢\u0006\u0004\b1\u00102R\u001d\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u00048\u0006¢\u0006\f\n\u0004\b3\u00104\u001a\u0004\b5\u00106R4\u0010\n\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t2\u000e\u0010!\u001a\n\u0018\u00010\bj\u0004\u0018\u0001`\t8\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\b\u0011\u00107\u001a\u0004\b8\u00109R$\u0010\u000e\u001a\u00020\r2\u0006\u0010!\u001a\u00020\r8\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b\"\u0010:\u001a\u0004\b;\u0010<R(\u0010\u0017\u001a\u0004\u0018\u00010\u00162\b\u0010!\u001a\u0004\u0018\u00010\u00168\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b1\u0010=\u001a\u0004\b>\u0010?R4\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a2\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001a8\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b+\u0010@\u001a\u0004\bA\u0010BR(\u0010(\u001a\u0004\u0018\u00010\u00122\b\u0010!\u001a\u0004\u0018\u00010\u00128\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b)\u0010C\u001a\u0004\bD\u0010ER(\u0010$\u001a\u0004\u0018\u00010\u00122\b\u0010!\u001a\u0004\u0018\u00010\u00128\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b\u000f\u0010C\u001a\u0004\bF\u0010ER(\u0010&\u001a\u0004\u0018\u00010\u00122\b\u0010!\u001a\u0004\u0018\u00010\u00128\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\b/\u0010C\u001a\u0004\bG\u0010ER(\u0010*\u001a\u0004\u0018\u00010\u00122\b\u0010!\u001a\u0004\u0018\u00010\u00128\u0016@RX\u0096\u000e¢\u0006\f\n\u0004\bH\u0010C\u001a\u0004\bH\u0010ER(\u0010\u0013\u001a\u0004\u0018\u00010\u00122\b\u0010!\u001a\u0004\u0018\u00010\u00128\u0006@BX\u0086\u000e¢\u0006\f\n\u0004\bD\u0010C\u001a\u0004\bI\u0010ER.\u0010,\u001a\u0004\u0018\u00010\u00122\b\u0010!\u001a\u0004\u0018\u00010\u00128\u0006@BX\u0087\u000e¢\u0006\u0012\n\u0004\b;\u0010C\u0012\u0004\bK\u0010L\u001a\u0004\bJ\u0010ER.\u0010.\u001a\u0004\u0018\u00010\u00122\b\u0010!\u001a\u0004\u0018\u00010\u00128\u0006@BX\u0087\u000e¢\u0006\u0012\n\u0004\bM\u0010C\u0012\u0004\bN\u0010L\u001a\u0004\bM\u0010E¨\u0006O"}, m122960d2 = {"Lma/d$a;", "Lma/u0$a;", "D", "Lma/p0;", "Lma/u0;", "operation", "<init>", "(Lma/u0;)V", "Ljava/util/UUID;", "Lcom/benasher44/uuid/Uuid;", "requestUuid", "w", "(Ljava/util/UUID;)Lma/d$a;", "Lma/l0;", "executionContext", "g", "(Lma/l0;)Lma/d$a;", "b", "", "ignoreApolloClientHttpHeaders", Defaults.ABLY_VERSION_PARAM, "(Ljava/lang/Boolean;)Lma/d$a;", "Lna/h;", "httpMethod", "u", "(Lna/h;)Lma/d$a;", "", "Lna/f;", "httpHeaders", "t", "(Ljava/util/List;)Lma/d$a;", "", "name", "value", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Ljava/lang/String;Ljava/lang/String;)Lma/d$a;", "sendApqExtensions", "y", "sendDocument", "z", "enableAutoPersistedQueries", PhoneLaunchActivity.TAG, "canBeBatched", "e", "retryOnError", "x", "failFastIfOffline", "h", "Lma/d;", "d", "()Lma/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lma/u0;", "p", "()Lma/u0;", "Ljava/util/UUID;", "getRequestUuid", "()Ljava/util/UUID;", "Lma/l0;", "k", "()Lma/l0;", "Lna/h;", "n", "()Lna/h;", "Ljava/util/List;", "m", "()Ljava/util/List;", "Ljava/lang/Boolean;", "j", "()Ljava/lang/Boolean;", "r", "s", "i", "o", "q", "getRetryOnError$annotations", "()V", "l", "getFailFastIfOffline$annotations", "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: ma.d$a */
    public static final class a<D extends InterfaceC46502u0.a> implements InterfaceC46492p0<a<D>> {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC46502u0<D> operation;

        /* renamed from: b, reason: from kotlin metadata */
        public UUID requestUuid;

        /* renamed from: c, reason: from kotlin metadata */
        @NotNull
        public InterfaceC46484l0 executionContext;

        /* renamed from: d, reason: from kotlin metadata */
        public EnumC53886h httpMethod;

        /* renamed from: e, reason: from kotlin metadata */
        public List<HttpHeader> httpHeaders;

        /* renamed from: f, reason: from kotlin metadata */
        public Boolean enableAutoPersistedQueries;

        /* renamed from: g, reason: from kotlin metadata */
        public Boolean sendApqExtensions;

        /* renamed from: h, reason: from kotlin metadata */
        public Boolean sendDocument;

        /* renamed from: i, reason: from kotlin metadata */
        public Boolean canBeBatched;

        /* renamed from: j, reason: from kotlin metadata */
        public Boolean ignoreApolloClientHttpHeaders;

        /* renamed from: k, reason: from kotlin metadata */
        public Boolean retryOnError;

        /* renamed from: l, reason: from kotlin metadata */
        public Boolean failFastIfOffline;

        public a(@NotNull InterfaceC46502u0<D> operation) {
            Intrinsics.checkNotNullParameter(operation, "operation");
            this.operation = operation;
            this.executionContext = InterfaceC46484l0.f186507b;
        }

        @Override // ma.InterfaceC46492p0
        @NotNull
        /* renamed from: b, reason: merged with bridge method [inline-methods] */
        public a<D> mo136633a(@NotNull InterfaceC46484l0 executionContext) {
            Intrinsics.checkNotNullParameter(executionContext, "executionContext");
            this.executionContext = getExecutionContext().mo146421c(executionContext);
            return this;
        }

        @NotNull
        /* renamed from: c */
        public a<D> m146384c(@NotNull String name, @NotNull String value) {
            Intrinsics.checkNotNullParameter(name, "name");
            Intrinsics.checkNotNullParameter(value, "value");
            List<HttpHeader> listM146394m = m146394m();
            if (listM146394m == null) {
                listM146394m = C41063f.m123527n();
            }
            this.httpHeaders = CollectionsKt.m123320W0(listM146394m, new HttpHeader(name, value));
            return this;
        }

        @NotNull
        /* renamed from: d */
        public final C46467d<D> m146385d() {
            InterfaceC46502u0<D> interfaceC46502u0 = this.operation;
            UUID uuidRandomUUID = this.requestUuid;
            if (uuidRandomUUID == null) {
                uuidRandomUUID = UUID.randomUUID();
                Intrinsics.checkNotNullExpressionValue(uuidRandomUUID, "randomUUID(...)");
            }
            return new C46467d<>(interfaceC46502u0, uuidRandomUUID, getExecutionContext(), getHttpMethod(), m146394m(), getSendApqExtensions(), getSendDocument(), getEnableAutoPersistedQueries(), getCanBeBatched(), this.ignoreApolloClientHttpHeaders, this.retryOnError, this.failFastIfOffline, null);
        }

        @NotNull
        /* renamed from: e */
        public a<D> m146386e(Boolean canBeBatched) {
            this.canBeBatched = canBeBatched;
            return this;
        }

        @NotNull
        /* renamed from: f */
        public a<D> m146387f(Boolean enableAutoPersistedQueries) {
            this.enableAutoPersistedQueries = enableAutoPersistedQueries;
            return this;
        }

        @NotNull
        /* renamed from: g */
        public final a<D> m146388g(@NotNull InterfaceC46484l0 executionContext) {
            Intrinsics.checkNotNullParameter(executionContext, "executionContext");
            this.executionContext = executionContext;
            return this;
        }

        @NotNull
        /* renamed from: h */
        public final a<D> m146389h(Boolean failFastIfOffline) {
            this.failFastIfOffline = failFastIfOffline;
            return this;
        }

        /* renamed from: i, reason: from getter */
        public Boolean getCanBeBatched() {
            return this.canBeBatched;
        }

        /* renamed from: j, reason: from getter */
        public Boolean getEnableAutoPersistedQueries() {
            return this.enableAutoPersistedQueries;
        }

        @NotNull
        /* renamed from: k, reason: from getter */
        public InterfaceC46484l0 getExecutionContext() {
            return this.executionContext;
        }

        /* renamed from: l, reason: from getter */
        public final Boolean getFailFastIfOffline() {
            return this.failFastIfOffline;
        }

        /* renamed from: m */
        public List<HttpHeader> m146394m() {
            return this.httpHeaders;
        }

        /* renamed from: n, reason: from getter */
        public EnumC53886h getHttpMethod() {
            return this.httpMethod;
        }

        /* renamed from: o, reason: from getter */
        public final Boolean getIgnoreApolloClientHttpHeaders() {
            return this.ignoreApolloClientHttpHeaders;
        }

        @NotNull
        /* renamed from: p */
        public final InterfaceC46502u0<D> m146397p() {
            return this.operation;
        }

        /* renamed from: q, reason: from getter */
        public final Boolean getRetryOnError() {
            return this.retryOnError;
        }

        /* renamed from: r, reason: from getter */
        public Boolean getSendApqExtensions() {
            return this.sendApqExtensions;
        }

        /* renamed from: s, reason: from getter */
        public Boolean getSendDocument() {
            return this.sendDocument;
        }

        @NotNull
        /* renamed from: t */
        public a<D> m146401t(List<HttpHeader> httpHeaders) {
            this.httpHeaders = httpHeaders;
            return this;
        }

        @NotNull
        /* renamed from: u */
        public a<D> m146402u(EnumC53886h httpMethod) {
            this.httpMethod = httpMethod;
            return this;
        }

        @NotNull
        /* renamed from: v */
        public final a<D> m146403v(Boolean ignoreApolloClientHttpHeaders) {
            this.ignoreApolloClientHttpHeaders = ignoreApolloClientHttpHeaders;
            return this;
        }

        @NotNull
        /* renamed from: w */
        public final a<D> m146404w(@NotNull UUID requestUuid) {
            Intrinsics.checkNotNullParameter(requestUuid, "requestUuid");
            this.requestUuid = requestUuid;
            return this;
        }

        @NotNull
        /* renamed from: x */
        public final a<D> m146405x(Boolean retryOnError) {
            this.retryOnError = retryOnError;
            return this;
        }

        @NotNull
        /* renamed from: y */
        public a<D> m146406y(Boolean sendApqExtensions) {
            this.sendApqExtensions = sendApqExtensions;
            return this;
        }

        @NotNull
        /* renamed from: z */
        public a<D> m146407z(Boolean sendDocument) {
            this.sendDocument = sendDocument;
            return this;
        }
    }

    public /* synthetic */ C46467d(InterfaceC46502u0 interfaceC46502u0, UUID uuid, InterfaceC46484l0 interfaceC46484l0, EnumC53886h enumC53886h, List list, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7, DefaultConstructorMarker defaultConstructorMarker) {
        this(interfaceC46502u0, uuid, interfaceC46484l0, enumC53886h, list, bool, bool2, bool3, bool4, bool5, bool6, bool7);
    }

    /* renamed from: a, reason: from getter */
    public Boolean getCanBeBatched() {
        return this.canBeBatched;
    }

    /* renamed from: b, reason: from getter */
    public Boolean getEnableAutoPersistedQueries() {
        return this.enableAutoPersistedQueries;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public InterfaceC46484l0 getExecutionContext() {
        return this.executionContext;
    }

    /* renamed from: d, reason: from getter */
    public final Boolean getFailFastIfOffline() {
        return this.failFastIfOffline;
    }

    /* renamed from: e */
    public List<HttpHeader> m146374e() {
        return this.httpHeaders;
    }

    /* renamed from: f, reason: from getter */
    public EnumC53886h getHttpMethod() {
        return this.httpMethod;
    }

    @NotNull
    /* renamed from: g */
    public final InterfaceC46502u0<D> m146376g() {
        return this.operation;
    }

    @NotNull
    /* renamed from: h, reason: from getter */
    public final UUID getRequestUuid() {
        return this.requestUuid;
    }

    /* renamed from: i, reason: from getter */
    public final Boolean getRetryOnError() {
        return this.retryOnError;
    }

    /* renamed from: j, reason: from getter */
    public Boolean getSendApqExtensions() {
        return this.sendApqExtensions;
    }

    /* renamed from: k, reason: from getter */
    public Boolean getSendDocument() {
        return this.sendDocument;
    }

    @NotNull
    /* renamed from: l */
    public final a<D> m146381l() {
        return (a<D>) m146382m(this.operation);
    }

    @NotNull
    /* renamed from: m */
    public final <E extends InterfaceC46502u0.a> a<E> m146382m(@NotNull InterfaceC46502u0<E> operation) {
        Intrinsics.checkNotNullParameter(operation, "operation");
        return new a(operation).m146404w(this.requestUuid).m146388g(getExecutionContext()).m146402u(getHttpMethod()).m146401t(m146374e()).m146406y(getSendApqExtensions()).m146407z(getSendDocument()).m146387f(getEnableAutoPersistedQueries()).m146386e(getCanBeBatched()).m146405x(this.retryOnError).m146389h(this.failFastIfOffline).m146403v(this.ignoreApolloClientHttpHeaders);
    }

    public C46467d(InterfaceC46502u0<D> interfaceC46502u0, UUID uuid, InterfaceC46484l0 interfaceC46484l0, EnumC53886h enumC53886h, List<HttpHeader> list, Boolean bool, Boolean bool2, Boolean bool3, Boolean bool4, Boolean bool5, Boolean bool6, Boolean bool7) {
        this.operation = interfaceC46502u0;
        this.requestUuid = uuid;
        this.executionContext = interfaceC46484l0;
        this.httpMethod = enumC53886h;
        this.httpHeaders = list;
        this.sendApqExtensions = bool;
        this.sendDocument = bool2;
        this.enableAutoPersistedQueries = bool3;
        this.canBeBatched = bool4;
        this.ignoreApolloClientHttpHeaders = bool5;
        this.retryOnError = bool6;
        this.failFastIfOffline = bool7;
    }
}
