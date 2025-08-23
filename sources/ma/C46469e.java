package ma;

import com.apollographql.apollo.exception.ApolloException;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.GraphQLAction;
import java.util.List;
import java.util.Map;
import java.util.UUID;
import kotlin.Deprecated;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46502u0;
import ma.InterfaceC46502u0.a;
import org.jetbrains.annotations.NotNull;

/* compiled from: ApolloResponse.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0011\u0018\u0000*\b\b\u0000\u0010\u0002*\u00020\u00012\u00020\u0003:\u0001\u0018Bm\b\u0002\u0012\n\u0010\u0006\u001a\u00060\u0004j\u0002`\u0005\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00018\u0000\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\r\u0012\u0014\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000f\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\u0006\u0010\u0015\u001a\u00020\u0014¢\u0006\u0004\b\u0016\u0010\u0017J\r\u0010\u0018\u001a\u00020\u0014¢\u0006\u0004\b\u0018\u0010\u0019J\u0013\u0010\u001b\u001a\b\u0012\u0004\u0012\u00028\u00000\u001a¢\u0006\u0004\b\u001b\u0010\u001cR\u0018\u0010\u0006\u001a\u00060\u0004j\u0002`\u00058\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u001dR\u001a\u0010\b\u001a\b\u0012\u0004\u0012\u00028\u00000\u00078\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001b\u0010\u001eR\u0016\u0010\t\u001a\u0004\u0018\u00018\u00008\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001f\u0010 R\u001c\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b!\u0010\"R\u0016\u0010\u000e\u001a\u0004\u0018\u00010\r8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b#\u0010$R\"\u0010\u0011\u001a\u0010\u0012\u0004\u0012\u00020\u0010\u0012\u0006\u0012\u0004\u0018\u00010\u00030\u000f8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b%\u0010&R\u0014\u0010\u0013\u001a\u00020\u00128\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b'\u0010(R\u0014\u0010\u0015\u001a\u00020\u00148\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b)\u0010*¨\u0006+"}, m122960d2 = {"Lma/e;", "Lma/u0$a;", "D", "", "Ljava/util/UUID;", "Lcom/benasher44/uuid/Uuid;", "requestUuid", "Lma/u0;", "operation", "data", "", "Lma/h0;", "errors", "Lcom/apollographql/apollo/exception/ApolloException;", "exception", "", "", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "Lma/l0;", "executionContext", "", "isLast", "<init>", "(Ljava/util/UUID;Lma/u0;Lma/u0$a;Ljava/util/List;Lcom/apollographql/apollo/exception/ApolloException;Ljava/util/Map;Lma/l0;Z)V", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Z", "Lma/e$a;", "b", "()Lma/e$a;", "Ljava/util/UUID;", "Lma/u0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lma/u0$a;", "d", "Ljava/util/List;", "e", "Lcom/apollographql/apollo/exception/ApolloException;", PhoneLaunchActivity.TAG, "Ljava/util/Map;", "g", "Lma/l0;", "h", "Z", "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ma.e */
/* loaded from: classes12.dex */
public final class C46469e<D extends InterfaceC46502u0.a> {

    /* renamed from: a, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final UUID requestUuid;

    /* renamed from: b, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final InterfaceC46502u0<D> operation;

    /* renamed from: c, reason: from kotlin metadata */
    @JvmField
    public final D data;

    /* renamed from: d, reason: from kotlin metadata */
    @JvmField
    public final List<Error> errors;

    /* renamed from: e, reason: from kotlin metadata */
    @JvmField
    public final ApolloException exception;

    /* renamed from: f, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final Map<String, Object> extensions;

    /* renamed from: g, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final InterfaceC46484l0 executionContext;

    /* renamed from: h, reason: from kotlin metadata */
    @JvmField
    public final boolean isLast;

    public /* synthetic */ C46469e(UUID uuid, InterfaceC46502u0 interfaceC46502u0, InterfaceC46502u0.a aVar, List list, ApolloException apolloException, Map map, InterfaceC46484l0 interfaceC46484l0, boolean z14, DefaultConstructorMarker defaultConstructorMarker) {
        this(uuid, interfaceC46502u0, aVar, list, apolloException, map, interfaceC46484l0, z14);
    }

    /* renamed from: a */
    public final boolean m146408a() {
        List<Error> list = this.errors;
        return !(list == null || list.isEmpty());
    }

    @NotNull
    /* renamed from: b */
    public final a<D> m146409b() {
        return new a(this.operation, this.requestUuid, this.data, this.errors, this.extensions, this.exception).m146410a(this.executionContext).m146416g(this.isLast);
    }

    public C46469e(UUID uuid, InterfaceC46502u0<D> interfaceC46502u0, D d14, List<Error> list, ApolloException apolloException, Map<String, ? extends Object> map, InterfaceC46484l0 interfaceC46484l0, boolean z14) {
        this.requestUuid = uuid;
        this.operation = interfaceC46502u0;
        this.data = d14;
        this.errors = list;
        this.exception = apolloException;
        this.extensions = map;
        this.executionContext = interfaceC46484l0;
        this.isLast = z14;
    }

    /* compiled from: ApolloResponse.kt */
    @Metadata(m122959d1 = {"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u000b\u0018\u0000*\b\b\u0001\u0010\u0002*\u00020\u00012\u00020\u0003B_\b\u0000\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00018\u0001\u0012\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n\u0012\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\r\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u0012\u0010\u0013B#\b\u0016\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007¢\u0006\u0004\b\u0012\u0010\u0014B-\b\u0017\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u0004\u0012\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007\u0012\b\u0010\t\u001a\u0004\u0018\u00018\u0001¢\u0006\u0004\b\u0012\u0010\u0015J\u001b\u0010\u0018\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010\u0017\u001a\u00020\u0016¢\u0006\u0004\b\u0018\u0010\u0019J\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\u0010\t\u001a\u0004\u0018\u00018\u0001¢\u0006\u0004\b\u001a\u0010\u001bJ#\u0010\u001c\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\u000e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n¢\u0006\u0004\b\u001c\u0010\u001dJ\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010¢\u0006\u0004\b\u001e\u0010\u001fJ+\u0010 \u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\u0016\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\r¢\u0006\u0004\b \u0010!J\u001f\u0010\"\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\n\u0010\b\u001a\u00060\u0006j\u0002`\u0007¢\u0006\u0004\b\"\u0010#J\u001b\u0010&\u001a\b\u0012\u0004\u0012\u00028\u00010\u00002\u0006\u0010%\u001a\u00020$¢\u0006\u0004\b&\u0010'J\u0013\u0010)\u001a\b\u0012\u0004\u0012\u00028\u00010(¢\u0006\u0004\b)\u0010*R\u001a\u0010\u0005\u001a\b\u0012\u0004\u0012\u00028\u00010\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010+R\u001a\u0010\b\u001a\u00060\u0006j\u0002`\u00078\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b)\u0010,R\u0018\u0010\t\u001a\u0004\u0018\u00018\u00018\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001a\u0010-R\u001e\u0010\f\u001a\n\u0012\u0004\u0012\u00020\u000b\u0018\u00010\n8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001c\u0010.R&\u0010\u000f\u001a\u0012\u0012\u0004\u0012\u00020\u000e\u0012\u0006\u0012\u0004\u0018\u00010\u0003\u0018\u00010\r8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\u001e\u0010/R\u0018\u0010\u0011\u001a\u0004\u0018\u00010\u00108\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b \u00100R\u0016\u0010\u0017\u001a\u00020\u00168\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b&\u00101R\u0016\u0010%\u001a\u00020$8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\"\u00102¨\u00063"}, m122960d2 = {"Lma/e$a;", "Lma/u0$a;", "D", "", "Lma/u0;", "operation", "Ljava/util/UUID;", "Lcom/benasher44/uuid/Uuid;", "requestUuid", "data", "", "Lma/h0;", "errors", "", "", GraphQLAction.JSON_PROPERTY_EXTENSIONS, "Lcom/apollographql/apollo/exception/ApolloException;", "exception", "<init>", "(Lma/u0;Ljava/util/UUID;Lma/u0$a;Ljava/util/List;Ljava/util/Map;Lcom/apollographql/apollo/exception/ApolloException;)V", "(Lma/u0;Ljava/util/UUID;)V", "(Lma/u0;Ljava/util/UUID;Lma/u0$a;)V", "Lma/l0;", "executionContext", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lma/l0;)Lma/e$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lma/u0$a;)Lma/e$a;", "d", "(Ljava/util/List;)Lma/e$a;", "e", "(Lcom/apollographql/apollo/exception/ApolloException;)Lma/e$a;", PhoneLaunchActivity.TAG, "(Ljava/util/Map;)Lma/e$a;", "h", "(Ljava/util/UUID;)Lma/e$a;", "", "isLast", "g", "(Z)Lma/e$a;", "Lma/e;", "b", "()Lma/e;", "Lma/u0;", "Ljava/util/UUID;", "Lma/u0$a;", "Ljava/util/List;", "Ljava/util/Map;", "Lcom/apollographql/apollo/exception/ApolloException;", "Lma/l0;", "Z", "apollo-api"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: ma.e$a */
    public static final class a<D extends InterfaceC46502u0.a> {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final InterfaceC46502u0<D> operation;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public UUID requestUuid;

        /* renamed from: c, reason: from kotlin metadata */
        public D data;

        /* renamed from: d, reason: from kotlin metadata */
        public List<Error> errors;

        /* renamed from: e, reason: from kotlin metadata */
        public Map<String, ? extends Object> extensions;

        /* renamed from: f, reason: from kotlin metadata */
        public ApolloException exception;

        /* renamed from: g, reason: from kotlin metadata */
        @NotNull
        public InterfaceC46484l0 executionContext;

        /* renamed from: h, reason: from kotlin metadata */
        public boolean isLast;

        public a(@NotNull InterfaceC46502u0<D> operation, @NotNull UUID requestUuid, D d14, List<Error> list, Map<String, ? extends Object> map, ApolloException apolloException) {
            Intrinsics.checkNotNullParameter(operation, "operation");
            Intrinsics.checkNotNullParameter(requestUuid, "requestUuid");
            this.operation = operation;
            this.requestUuid = requestUuid;
            this.data = d14;
            this.errors = list;
            this.extensions = map;
            this.exception = apolloException;
            this.executionContext = InterfaceC46484l0.f186507b;
        }

        @NotNull
        /* renamed from: a */
        public final a<D> m146410a(@NotNull InterfaceC46484l0 executionContext) {
            Intrinsics.checkNotNullParameter(executionContext, "executionContext");
            this.executionContext = this.executionContext.mo146421c(executionContext);
            return this;
        }

        @NotNull
        /* renamed from: b */
        public final C46469e<D> m146411b() {
            InterfaceC46502u0<D> interfaceC46502u0 = this.operation;
            UUID uuid = this.requestUuid;
            D d14 = this.data;
            InterfaceC46484l0 interfaceC46484l0 = this.executionContext;
            Map<String, ? extends Object> mapM123590j = this.extensions;
            if (mapM123590j == null) {
                mapM123590j = C41077t.m123590j();
            }
            return new C46469e<>(uuid, interfaceC46502u0, d14, this.errors, this.exception, mapM123590j, interfaceC46484l0, this.isLast, null);
        }

        @NotNull
        /* renamed from: c */
        public final a<D> m146412c(D data) {
            this.data = data;
            return this;
        }

        @NotNull
        /* renamed from: d */
        public final a<D> m146413d(List<Error> errors) {
            this.errors = errors;
            return this;
        }

        @NotNull
        /* renamed from: e */
        public final a<D> m146414e(ApolloException exception) {
            this.exception = exception;
            return this;
        }

        @NotNull
        /* renamed from: f */
        public final a<D> m146415f(Map<String, ? extends Object> extensions) {
            this.extensions = extensions;
            return this;
        }

        @NotNull
        /* renamed from: g */
        public final a<D> m146416g(boolean isLast) {
            this.isLast = isLast;
            return this;
        }

        @NotNull
        /* renamed from: h */
        public final a<D> m146417h(@NotNull UUID requestUuid) {
            Intrinsics.checkNotNullParameter(requestUuid, "requestUuid");
            this.requestUuid = requestUuid;
            return this;
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        public a(@NotNull InterfaceC46502u0<D> operation, @NotNull UUID requestUuid) {
            this(operation, requestUuid, null, null, null, null);
            Intrinsics.checkNotNullParameter(operation, "operation");
            Intrinsics.checkNotNullParameter(requestUuid, "requestUuid");
        }

        /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
        @Deprecated
        public a(@NotNull InterfaceC46502u0<D> operation, @NotNull UUID requestUuid, D d14) {
            this(operation, requestUuid, d14, null, null, null);
            Intrinsics.checkNotNullParameter(operation, "operation");
            Intrinsics.checkNotNullParameter(requestUuid, "requestUuid");
        }
    }
}
