package uf0;

import bf0.InterfaceC6448a;
import bg0.InterfaceC6504a;
import cf0.DatadogContext;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.template.domain.ProductTemplateFailureEventKeys;
import ff0.EnumC27078c;
import ff0.FeatureStorageConfiguration;
import ff0.InterfaceC27077b;
import ff0.RawBatchEvent;
import gg0.C29924b;
import ig0.C34213a;
import ig0.InterfaceC34214b;
import io.ably.lib.util.AgentHeaderCreator;
import java.util.concurrent.ExecutorService;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;
import rf0.AbstractC65347g;
import yg0.EnumC85379a;
import yg0.InterfaceC85380b;

/* compiled from: AbstractStorage.kt */
@Metadata(m122959d1 = {"\u0000v\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0019\b\u0000\u0018\u00002\u00020\u00012\u00020\u0002BA\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e¢\u0006\u0004\b\u0010\u0010\u0011J3\u0010\u001a\u001a\u00020\u00182\u0006\u0010\u0013\u001a\u00020\u00122\u0006\u0010\u0015\u001a\u00020\u00142\u0012\u0010\u0019\u001a\u000e\u0012\u0004\u0012\u00020\u0017\u0012\u0004\u0012\u00020\u00180\u0016H\u0017¢\u0006\u0004\b\u001a\u0010\u001bJ\u0011\u0010\u001d\u001a\u0004\u0018\u00010\u001cH\u0017¢\u0006\u0004\b\u001d\u0010\u001eJ'\u0010$\u001a\u00020\u00182\u0006\u0010 \u001a\u00020\u001f2\u0006\u0010\"\u001a\u00020!2\u0006\u0010#\u001a\u00020\u0014H\u0017¢\u0006\u0004\b$\u0010%J\u001f\u0010)\u001a\u00020\u00182\u0006\u0010'\u001a\u00020&2\u0006\u0010(\u001a\u00020&H\u0016¢\u0006\u0004\b)\u0010*J\u000f\u0010,\u001a\u00020+H\u0003¢\u0006\u0004\b,\u0010-R\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u00038\u0000X\u0080\u0004¢\u0006\f\n\u0004\b.\u0010/\u001a\u0004\b0\u00101R\u0014\u0010\u0005\u001a\u00020\u00038\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b$\u0010/R\u0014\u0010\t\u001a\u00020\b8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001a\u00102R\u0014\u0010\u000b\u001a\u00020\n8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u001d\u00103R\u001a\u0010\r\u001a\u00020\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b)\u00104\u001a\u0004\b5\u00106R\u0014\u0010\u000f\u001a\u00020\u000e8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b7\u00108R\u001b\u0010<\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b9\u0010:\u001a\u0004\b;\u0010-R\u001b\u0010>\u001a\u00020+8BX\u0082\u0084\u0002¢\u0006\f\n\u0004\b;\u0010:\u001a\u0004\b=\u0010-R\u0014\u0010@\u001a\u00020+8\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b=\u0010?R\u001a\u0010\u0007\u001a\u00020\u00068\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0007\u0010A\u001a\u0004\bB\u0010C¨\u0006D"}, m122960d2 = {"Luf0/c;", "Luf0/o;", "Lyg0/b;", "", "sdkCoreId", "featureName", "Lig0/b$b;", "persistenceStrategyFactory", "Ljava/util/concurrent/ExecutorService;", "executorService", "Lbf0/a;", "internalLogger", "Lff0/d;", "storageConfiguration", "Lbg0/a;", "consentProvider", "<init>", "(Ljava/lang/String;Ljava/lang/String;Lig0/b$b;Ljava/util/concurrent/ExecutorService;Lbf0/a;Lff0/d;Lbg0/a;)V", "Lcf0/a;", "datadogContext", "", "forceNewBatch", "Lkotlin/Function1;", "Lff0/b;", "", "callback", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lcf0/a;ZLkotlin/jvm/functions/Function1;)V", "Luf0/d;", "d", "()Luf0/d;", "Luf0/e;", "batchId", "Lrf0/g;", "removalReason", "deleteBatch", "b", "(Luf0/e;Lrf0/g;Z)V", "Lyg0/a;", "previousConsent", "newConsent", "e", "(Lyg0/a;Lyg0/a;)V", "Lig0/b;", "n", "()Lig0/b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "k", "()Ljava/lang/String;", "Ljava/util/concurrent/ExecutorService;", "Lbf0/a;", "Lff0/d;", "l", "()Lff0/d;", PhoneLaunchActivity.TAG, "Lbg0/a;", "g", "Lkotlin/Lazy;", "h", "grantedPersistenceStrategy", "i", "pendingPersistenceStrategy", "Lig0/b;", "notGrantedPersistenceStrategy", "Lig0/b$b;", "j", "()Lig0/b$b;", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: uf0.c */
/* loaded from: classes17.dex */
public final class C75578c implements InterfaceC75590o, InterfaceC85380b {

    /* renamed from: a, reason: from kotlin metadata */
    public final String sdkCoreId;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final String featureName;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final ExecutorService executorService;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a internalLogger;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final FeatureStorageConfiguration storageConfiguration;

    /* renamed from: f, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6504a consentProvider;

    /* renamed from: g, reason: from kotlin metadata */
    @NotNull
    public final Lazy grantedPersistenceStrategy;

    /* renamed from: h, reason: from kotlin metadata */
    @NotNull
    public final Lazy pendingPersistenceStrategy;

    /* renamed from: i, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC34214b notGrantedPersistenceStrategy;

    /* compiled from: AbstractStorage.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: uf0.c$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f306193a;

        static {
            int[] iArr = new int[EnumC85379a.values().length];
            try {
                iArr[EnumC85379a.GRANTED.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC85379a.PENDING.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC85379a.NOT_GRANTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f306193a = iArr;
        }
    }

    /* compiled from: AbstractStorage.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lig0/b;", "g", "()Lig0/b;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: uf0.c$b */
    public static final class b extends Lambda implements Function0<InterfaceC34214b> {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC34214b invoke() {
            C75578c.this.m236846j();
            String sdkCoreId = C75578c.this.getSdkCoreId();
            String str = C75578c.this.featureName;
            EnumC85379a enumC85379a = EnumC85379a.GRANTED;
            StringBuilder sb4 = new StringBuilder();
            sb4.append(sdkCoreId);
            sb4.append(AgentHeaderCreator.AGENT_DIVIDER);
            sb4.append(str);
            sb4.append(AgentHeaderCreator.AGENT_DIVIDER);
            sb4.append(enumC85379a);
            C75578c.this.getStorageConfiguration().getMaxItemsPerBatch();
            C75578c.this.getStorageConfiguration().getMaxBatchSize();
            throw null;
        }
    }

    /* compiled from: AbstractStorage.kt */
    @Metadata(m122959d1 = {"\u0000\b\n\u0002\u0018\u0002\n\u0002\b\u0002\u0010\u0001\u001a\u00020\u0000H\n¢\u0006\u0004\b\u0001\u0010\u0002"}, m122960d2 = {"Lig0/b;", "g", "()Lig0/b;"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: uf0.c$c */
    public static final class c extends Lambda implements Function0<InterfaceC34214b> {
        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        @NotNull
        /* renamed from: g, reason: merged with bridge method [inline-methods] */
        public final InterfaceC34214b invoke() {
            C75578c.this.m236846j();
            String sdkCoreId = C75578c.this.getSdkCoreId();
            String str = C75578c.this.featureName;
            EnumC85379a enumC85379a = EnumC85379a.PENDING;
            StringBuilder sb4 = new StringBuilder();
            sb4.append(sdkCoreId);
            sb4.append(AgentHeaderCreator.AGENT_DIVIDER);
            sb4.append(str);
            sb4.append(AgentHeaderCreator.AGENT_DIVIDER);
            sb4.append(enumC85379a);
            C75578c.this.getStorageConfiguration().getMaxItemsPerBatch();
            C75578c.this.getStorageConfiguration().getMaxBatchSize();
            throw null;
        }
    }

    /* compiled from: AbstractStorage.kt */
    @Metadata(m122959d1 = {"\u0000#\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003*\u0001\u0000\b\n\u0018\u00002\u00020\u0001J)\u0010\t\u001a\u00020\b2\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0017¢\u0006\u0004\b\t\u0010\n¨\u0006\u000b"}, m122960d2 = {"uf0/c$d", "Lff0/b;", "Lff0/f;", "event", "", "batchMetadata", "Lff0/c;", ProductTemplateFailureEventKeys.EVENT_TYPE, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lff0/f;[BLff0/c;)Z", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: uf0.c$d */
    public static final class d implements InterfaceC27077b {

        /* renamed from: a */
        public final /* synthetic */ InterfaceC34214b f306196a;

        public d(InterfaceC34214b interfaceC34214b) {
            this.f306196a = interfaceC34214b;
        }

        @Override // ff0.InterfaceC27077b
        /* renamed from: a */
        public boolean mo80390a(@NotNull RawBatchEvent event, byte[] batchMetadata, @NotNull EnumC27078c eventType) {
            Intrinsics.checkNotNullParameter(event, "event");
            Intrinsics.checkNotNullParameter(eventType, "eventType");
            return this.f306196a.mo101931a(event, batchMetadata, eventType);
        }
    }

    public C75578c(String str, @NotNull String featureName, @NotNull InterfaceC34214b.b persistenceStrategyFactory, @NotNull ExecutorService executorService, @NotNull InterfaceC6448a internalLogger, @NotNull FeatureStorageConfiguration storageConfiguration, @NotNull InterfaceC6504a consentProvider) {
        Intrinsics.checkNotNullParameter(featureName, "featureName");
        Intrinsics.checkNotNullParameter(persistenceStrategyFactory, "persistenceStrategyFactory");
        Intrinsics.checkNotNullParameter(executorService, "executorService");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        Intrinsics.checkNotNullParameter(storageConfiguration, "storageConfiguration");
        Intrinsics.checkNotNullParameter(consentProvider, "consentProvider");
        this.sdkCoreId = str;
        this.featureName = featureName;
        this.executorService = executorService;
        this.internalLogger = internalLogger;
        this.storageConfiguration = storageConfiguration;
        this.consentProvider = consentProvider;
        this.grantedPersistenceStrategy = LazyKt__LazyJVMKt.m122956b(new b());
        this.pendingPersistenceStrategy = LazyKt__LazyJVMKt.m122956b(new c());
        this.notGrantedPersistenceStrategy = new C34213a();
        consentProvider.mo28319a(this);
    }

    /* renamed from: m */
    public static final void m236838m(EnumC85379a previousConsent, EnumC85379a newConsent, C75578c this$0) {
        Intrinsics.checkNotNullParameter(previousConsent, "$previousConsent");
        Intrinsics.checkNotNullParameter(newConsent, "$newConsent");
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        if (previousConsent == EnumC85379a.PENDING) {
            int i14 = a.f306193a[newConsent.ordinal()];
            if (i14 == 1) {
                this$0.m236845i().mo101935e(this$0.m236844h());
            } else {
                if (i14 != 3) {
                    return;
                }
                this$0.m236845i().mo101932b();
            }
        }
    }

    /* renamed from: o */
    public static final void m236839o(C75578c this$0, Function1 callback) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(callback, "$callback");
        callback.invoke(new d(this$0.m236849n()));
    }

    @Override // uf0.InterfaceC75590o
    /* renamed from: b */
    public void mo236840b(@NotNull BatchId batchId, @NotNull AbstractC65347g removalReason, boolean deleteBatch) {
        Intrinsics.checkNotNullParameter(batchId, "batchId");
        Intrinsics.checkNotNullParameter(removalReason, "removalReason");
        if (deleteBatch) {
            m236844h().mo101934d(batchId.getId());
        } else {
            m236844h().mo101933c(batchId.getId());
        }
    }

    @Override // uf0.InterfaceC75590o
    /* renamed from: c */
    public void mo236841c(@NotNull DatadogContext datadogContext, boolean forceNewBatch, @NotNull final Function1<? super InterfaceC27077b, Unit> callback) {
        Intrinsics.checkNotNullParameter(datadogContext, "datadogContext");
        Intrinsics.checkNotNullParameter(callback, "callback");
        C29924b.m89288a(this.executorService, "Data write", this.internalLogger, new Runnable() { // from class: uf0.a
            @Override // java.lang.Runnable
            public final void run() {
                C75578c.m236839o(this.f306179d, callback);
            }
        });
    }

    @Override // uf0.InterfaceC75590o
    /* renamed from: d */
    public BatchData mo236842d() {
        m236844h().mo101936f();
        return null;
    }

    @Override // yg0.InterfaceC85380b
    /* renamed from: e */
    public void mo236843e(@NotNull final EnumC85379a previousConsent, @NotNull final EnumC85379a newConsent) {
        Intrinsics.checkNotNullParameter(previousConsent, "previousConsent");
        Intrinsics.checkNotNullParameter(newConsent, "newConsent");
        C29924b.m89288a(this.executorService, "Data migration", this.internalLogger, new Runnable() { // from class: uf0.b
            @Override // java.lang.Runnable
            public final void run() {
                C75578c.m236838m(previousConsent, newConsent, this);
            }
        });
    }

    /* renamed from: h */
    public final InterfaceC34214b m236844h() {
        return (InterfaceC34214b) this.grantedPersistenceStrategy.getValue();
    }

    /* renamed from: i */
    public final InterfaceC34214b m236845i() {
        return (InterfaceC34214b) this.pendingPersistenceStrategy.getValue();
    }

    @NotNull
    /* renamed from: j */
    public final InterfaceC34214b.b m236846j() {
        return null;
    }

    /* renamed from: k, reason: from getter */
    public final String getSdkCoreId() {
        return this.sdkCoreId;
    }

    @NotNull
    /* renamed from: l, reason: from getter */
    public final FeatureStorageConfiguration getStorageConfiguration() {
        return this.storageConfiguration;
    }

    /* renamed from: n */
    public final InterfaceC34214b m236849n() {
        int i14 = a.f306193a[this.consentProvider.getConsent().ordinal()];
        if (i14 == 1) {
            return m236844h();
        }
        if (i14 == 2) {
            return m236845i();
        }
        if (i14 == 3) {
            return this.notGrantedPersistenceStrategy;
        }
        throw new NoWhenBranchMatchedException();
    }
}
