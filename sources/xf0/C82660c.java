package xf0;

import bf0.InterfaceC6448a;
import bg0.InterfaceC6504a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.uiutils.OTVendorUtils;
import gg0.C29924b;
import java.io.File;
import java.util.List;
import java.util.Set;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wf0.C79372i;
import wf0.InterfaceC79367d;
import yg0.EnumC85379a;
import yg0.InterfaceC85380b;

/* compiled from: ConsentAwareFileOrchestrator.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0015\b\u0010\u0018\u0000 \u00172\u00020\u00012\u00020\u0002:\u0001\u001cB=\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0001\u0012\u0006\u0010\u0006\u001a\u00020\u0001\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\f¢\u0006\u0004\b\u000e\u0010\u000fJ\u0019\u0010\u0013\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u0011\u001a\u00020\u0010H\u0017¢\u0006\u0004\b\u0013\u0010\u0014J\u001f\u0010\u0017\u001a\u0004\u0018\u00010\u00122\f\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u0015H\u0017¢\u0006\u0004\b\u0017\u0010\u0018J\u0011\u0010\u0019\u001a\u0004\u0018\u00010\u0012H\u0017¢\u0006\u0004\b\u0019\u0010\u001aJ\u0015\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00120\u001bH\u0017¢\u0006\u0004\b\u001c\u0010\u001dJ\u0019\u0010\u001f\u001a\u0004\u0018\u00010\u00122\u0006\u0010\u001e\u001a\u00020\u0012H\u0017¢\u0006\u0004\b\u001f\u0010 J\u000f\u0010\"\u001a\u00020!H\u0016¢\u0006\u0004\b\"\u0010#J\u001f\u0010'\u001a\u00020&2\u0006\u0010$\u001a\u00020\b2\u0006\u0010%\u001a\u00020\bH\u0016¢\u0006\u0004\b'\u0010(J!\u0010)\u001a\u00020&2\b\u0010$\u001a\u0004\u0018\u00010\b2\u0006\u0010%\u001a\u00020\bH\u0003¢\u0006\u0004\b)\u0010(J\u0019\u0010+\u001a\u00020\u00012\b\u0010*\u001a\u0004\u0018\u00010\bH\u0002¢\u0006\u0004\b+\u0010,R\u001a\u0010\u0005\u001a\u00020\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001c\u0010-\u001a\u0004\b.\u0010/R\u001a\u0010\u0006\u001a\u00020\u00018\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u001f\u0010-\u001a\u0004\b0\u0010/R \u0010\t\u001a\b\u0012\u0004\u0012\u00020\b0\u00078\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u00101\u001a\u0004\b2\u00103R\u001a\u0010\u000b\u001a\u00020\n8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\"\u00104\u001a\u0004\b5\u00106R\u001a\u0010\r\u001a\u00020\f8\u0000X\u0080\u0004¢\u0006\f\n\u0004\b'\u00107\u001a\u0004\b8\u00109R\u0016\u0010:\u001a\u00020\u00018\u0002@\u0002X\u0082.¢\u0006\u0006\n\u0004\b\u0019\u0010-¨\u0006;"}, m122960d2 = {"Lxf0/c;", "Lwf0/d;", "Lyg0/b;", "Lbg0/a;", "consentProvider", "pendingOrchestrator", "grantedOrchestrator", "Lxf0/e;", "Lyg0/a;", "dataMigrator", "Ljava/util/concurrent/ExecutorService;", "executorService", "Lbf0/a;", "internalLogger", "<init>", "(Lbg0/a;Lwf0/d;Lwf0/d;Lxf0/e;Ljava/util/concurrent/ExecutorService;Lbf0/a;)V", "", "forceNewFile", "Ljava/io/File;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Z)Ljava/io/File;", "", "excludeFiles", "g", "(Ljava/util/Set;)Ljava/io/File;", PhoneLaunchActivity.TAG, "()Ljava/io/File;", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Ljava/util/List;", "file", "b", "(Ljava/io/File;)Ljava/io/File;", "", "d", "()I", "previousConsent", "newConsent", "", "e", "(Lyg0/a;Lyg0/a;)V", "k", OTVendorUtils.CONSENT_TYPE, "m", "(Lyg0/a;)Lwf0/d;", "Lwf0/d;", "j", "()Lwf0/d;", "i", "Lxf0/e;", "getDataMigrator$dd_sdk_android_core_release", "()Lxf0/e;", "Ljava/util/concurrent/ExecutorService;", "getExecutorService$dd_sdk_android_core_release", "()Ljava/util/concurrent/ExecutorService;", "Lbf0/a;", "getInternalLogger$dd_sdk_android_core_release", "()Lbf0/a;", "delegateOrchestrator", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: xf0.c */
/* loaded from: classes17.dex */
public class C82660c implements InterfaceC79367d, InterfaceC85380b {

    /* renamed from: h */
    @NotNull
    public static final InterfaceC79367d f341282h = new C79372i();

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC79367d pendingOrchestrator;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC79367d grantedOrchestrator;

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC82662e<EnumC85379a> dataMigrator;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final ExecutorService executorService;

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6448a internalLogger;

    /* renamed from: f, reason: from kotlin metadata */
    public volatile InterfaceC79367d delegateOrchestrator;

    /* compiled from: ConsentAwareFileOrchestrator.kt */
    @Metadata(m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: xf0.c$b */
    public /* synthetic */ class b {

        /* renamed from: a */
        public static final /* synthetic */ int[] f341289a;

        static {
            int[] iArr = new int[EnumC85379a.values().length];
            try {
                iArr[EnumC85379a.PENDING.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC85379a.GRANTED.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC85379a.NOT_GRANTED.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f341289a = iArr;
        }
    }

    public C82660c(@NotNull InterfaceC6504a consentProvider, @NotNull InterfaceC79367d pendingOrchestrator, @NotNull InterfaceC79367d grantedOrchestrator, @NotNull InterfaceC82662e<EnumC85379a> dataMigrator, @NotNull ExecutorService executorService, @NotNull InterfaceC6448a internalLogger) {
        Intrinsics.checkNotNullParameter(consentProvider, "consentProvider");
        Intrinsics.checkNotNullParameter(pendingOrchestrator, "pendingOrchestrator");
        Intrinsics.checkNotNullParameter(grantedOrchestrator, "grantedOrchestrator");
        Intrinsics.checkNotNullParameter(dataMigrator, "dataMigrator");
        Intrinsics.checkNotNullParameter(executorService, "executorService");
        Intrinsics.checkNotNullParameter(internalLogger, "internalLogger");
        this.pendingOrchestrator = pendingOrchestrator;
        this.grantedOrchestrator = grantedOrchestrator;
        this.dataMigrator = dataMigrator;
        this.executorService = executorService;
        this.internalLogger = internalLogger;
        m261130k(null, consentProvider.getConsent());
        consentProvider.mo28319a(this);
    }

    /* renamed from: l */
    public static final void m261127l(C82660c this$0, EnumC85379a enumC85379a, InterfaceC79367d previousOrchestrator, EnumC85379a newConsent, InterfaceC79367d newOrchestrator) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        Intrinsics.checkNotNullParameter(previousOrchestrator, "$previousOrchestrator");
        Intrinsics.checkNotNullParameter(newConsent, "$newConsent");
        Intrinsics.checkNotNullParameter(newOrchestrator, "$newOrchestrator");
        this$0.dataMigrator.mo261123a(enumC85379a, previousOrchestrator, newConsent, newOrchestrator);
        this$0.delegateOrchestrator = newOrchestrator;
    }

    @Override // wf0.InterfaceC79367d
    @NotNull
    /* renamed from: a */
    public List<File> mo250206a() {
        return this.grantedOrchestrator.mo250206a();
    }

    @Override // wf0.InterfaceC79367d
    /* renamed from: b */
    public File mo250207b(@NotNull File file) {
        Intrinsics.checkNotNullParameter(file, "file");
        InterfaceC79367d interfaceC79367d = this.delegateOrchestrator;
        if (interfaceC79367d == null) {
            Intrinsics.m123828w("delegateOrchestrator");
            interfaceC79367d = null;
        }
        return interfaceC79367d.mo250207b(file);
    }

    @Override // wf0.InterfaceC79367d
    /* renamed from: c */
    public File mo250208c(boolean forceNewFile) {
        InterfaceC79367d interfaceC79367d = this.delegateOrchestrator;
        if (interfaceC79367d == null) {
            Intrinsics.m123828w("delegateOrchestrator");
            interfaceC79367d = null;
        }
        return interfaceC79367d.mo250208c(forceNewFile);
    }

    @Override // wf0.InterfaceC79367d
    /* renamed from: d */
    public int mo250209d() {
        InterfaceC79367d interfaceC79367d = this.delegateOrchestrator;
        if (interfaceC79367d == null) {
            Intrinsics.m123828w("delegateOrchestrator");
            interfaceC79367d = null;
        }
        return interfaceC79367d.mo250209d();
    }

    @Override // yg0.InterfaceC85380b
    /* renamed from: e */
    public void mo236843e(@NotNull EnumC85379a previousConsent, @NotNull EnumC85379a newConsent) {
        Intrinsics.checkNotNullParameter(previousConsent, "previousConsent");
        Intrinsics.checkNotNullParameter(newConsent, "newConsent");
        m261130k(previousConsent, newConsent);
    }

    @Override // wf0.InterfaceC79367d
    /* renamed from: f */
    public File mo250210f() {
        return null;
    }

    @Override // wf0.InterfaceC79367d
    /* renamed from: g */
    public File mo250211g(@NotNull Set<? extends File> excludeFiles) {
        Intrinsics.checkNotNullParameter(excludeFiles, "excludeFiles");
        return this.grantedOrchestrator.mo250211g(excludeFiles);
    }

    @NotNull
    /* renamed from: i, reason: from getter */
    public final InterfaceC79367d getGrantedOrchestrator() {
        return this.grantedOrchestrator;
    }

    @NotNull
    /* renamed from: j, reason: from getter */
    public final InterfaceC79367d getPendingOrchestrator() {
        return this.pendingOrchestrator;
    }

    /* renamed from: k */
    public final void m261130k(final EnumC85379a previousConsent, final EnumC85379a newConsent) {
        final InterfaceC79367d interfaceC79367dM261131m = m261131m(previousConsent);
        final InterfaceC79367d interfaceC79367dM261131m2 = m261131m(newConsent);
        C29924b.m89288a(this.executorService, "Data migration", this.internalLogger, new Runnable() { // from class: xf0.b
            @Override // java.lang.Runnable
            public final void run() {
                C82660c.m261127l(this.f341276d, previousConsent, interfaceC79367dM261131m, newConsent, interfaceC79367dM261131m2);
            }
        });
    }

    /* renamed from: m */
    public final InterfaceC79367d m261131m(EnumC85379a consent) {
        int i14 = consent == null ? -1 : b.f341289a[consent.ordinal()];
        if (i14 == -1 || i14 == 1) {
            return this.pendingOrchestrator;
        }
        if (i14 == 2) {
            return this.grantedOrchestrator;
        }
        if (i14 == 3) {
            return f341282h;
        }
        throw new NoWhenBranchMatchedException();
    }
}
