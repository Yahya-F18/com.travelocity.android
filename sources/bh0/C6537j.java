package bh0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import df0.InterfaceC21725e;
import gf0.InterfaceC29783a;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import org.jetbrains.annotations.NotNull;

/* compiled from: RumAnonymousIdentifierManager.kt */
@Metadata(m122959d1 = {"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\t\b\u0000\u0018\u0000 \u000e2\u00020\u0001:\u0001\u0010B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\u000b\u001a\u00020\n2\u0006\u0010\t\u001a\u00020\b¢\u0006\u0004\b\u000b\u0010\fJ\u001f\u0010\r\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\r\u0010\u0007J\u001f\u0010\u000e\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000e\u0010\u0007J\u001f\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u0004H\u0002¢\u0006\u0004\b\u000f\u0010\u0007R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u000f\u0010\u0012¨\u0006\u0013"}, m122960d2 = {"Lbh0/j;", "", "Lgf0/a;", "dataStore", "Ldf0/e;", "core", "<init>", "(Lgf0/a;Ldf0/e;)V", "", "shouldTrack", "", "e", "(Z)V", "d", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "b", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lgf0/a;", "Ldf0/e;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: bh0.j */
/* loaded from: classes17.dex */
public final class C6537j {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC29783a dataStore;

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC21725e core;

    /* compiled from: RumAnonymousIdentifierManager.kt */
    @Metadata(m122959d1 = {"\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0010\u0003\u001a\u00020\u00022\b\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n¢\u0006\u0004\b\u0003\u0010\u0004"}, m122960d2 = {"Ljava/util/UUID;", "anonymousId", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/util/UUID;)V"}, m122961k = 3, m122962mv = {1, 7, 0})
    /* renamed from: bh0.j$b */
    public static final class b extends Lambda implements Function1<UUID, Unit> {

        /* renamed from: e */
        public final /* synthetic */ InterfaceC29783a f34460e;

        /* renamed from: f */
        public final /* synthetic */ InterfaceC21725e f34461f;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public b(InterfaceC29783a interfaceC29783a, InterfaceC21725e interfaceC21725e) {
            super(1);
            this.f34460e = interfaceC29783a;
            this.f34461f = interfaceC21725e;
        }

        /* renamed from: a */
        public final void m28460a(UUID uuid) {
            if (uuid == null) {
                C6537j.this.m28457c(this.f34460e, this.f34461f);
            } else {
                this.f34461f.mo63812e(uuid);
            }
        }

        @Override // kotlin.jvm.functions.Function1
        public /* bridge */ /* synthetic */ Unit invoke(UUID uuid) {
            m28460a(uuid);
            return Unit.f159932a;
        }
    }

    public C6537j(@NotNull InterfaceC29783a dataStore, @NotNull InterfaceC21725e core) {
        Intrinsics.checkNotNullParameter(dataStore, "dataStore");
        Intrinsics.checkNotNullParameter(core, "core");
        this.dataStore = dataStore;
        this.core = core;
    }

    /* renamed from: b */
    public final void m28456b(InterfaceC29783a dataStore, InterfaceC21725e core) {
        InterfaceC29783a.a.m88837a(dataStore, "anonymous_id_key", null, 2, null);
        core.mo63812e(null);
    }

    /* renamed from: c */
    public final void m28457c(InterfaceC29783a dataStore, InterfaceC21725e core) {
        UUID newAnonymousId = UUID.randomUUID();
        Intrinsics.checkNotNullExpressionValue(newAnonymousId, "newAnonymousId");
        dataStore.mo88835b("anonymous_id_key", newAnonymousId, 0, null, new C6530c());
        core.mo63812e(newAnonymousId);
    }

    /* renamed from: d */
    public final void m28458d(InterfaceC29783a dataStore, InterfaceC21725e core) {
        dataStore.mo88834a("anonymous_id_key", null, new C6529b(new b(dataStore, core)), new C6528a());
    }

    /* renamed from: e */
    public final void m28459e(boolean shouldTrack) {
        if (shouldTrack) {
            m28458d(this.dataStore, this.core);
        } else {
            m28456b(this.dataStore, this.core);
        }
    }
}
