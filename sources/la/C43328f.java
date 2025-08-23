package la;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46484l0;
import org.jetbrains.annotations.NotNull;
import xv3.AbstractC84087k0;
import xv3.InterfaceC84103o0;

/* compiled from: ConcurrencyInfo.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u0000 \u00142\u00020\u0001:\u0001\u0015B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\b\u0010\t\u001a\u0004\b\n\u0010\u000bR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\f\u0010\r\u001a\u0004\b\u000e\u0010\u000fR\u0018\u0010\u0013\u001a\u0006\u0012\u0002\b\u00030\u00108VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u0011\u0010\u0012¨\u0006\u0016"}, m122960d2 = {"Lla/f;", "Lma/l0$b;", "Lxv3/k0;", "dispatcher", "Lxv3/o0;", "coroutineScope", "<init>", "(Lxv3/k0;Lxv3/o0;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lxv3/k0;", "g", "()Lxv3/k0;", "d", "Lxv3/o0;", PhoneLaunchActivity.TAG, "()Lxv3/o0;", "Lma/l0$c;", "getKey", "()Lma/l0$c;", Element.JSON_PROPERTY_KEY, "e", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "apollo-runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: la.f */
/* loaded from: classes12.dex */
public final class C43328f implements InterfaceC46484l0.b {

    /* renamed from: e, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final AbstractC84087k0 dispatcher;

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC84103o0 coroutineScope;

    /* compiled from: ConcurrencyInfo.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lla/f$a;", "Lma/l0$c;", "Lla/f;", "<init>", "()V", "apollo-runtime_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: la.f$a, reason: from kotlin metadata */
    public static final class Companion implements InterfaceC46484l0.c<C43328f> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }

    public C43328f(@NotNull AbstractC84087k0 dispatcher, @NotNull InterfaceC84103o0 coroutineScope) {
        Intrinsics.checkNotNullParameter(dispatcher, "dispatcher");
        Intrinsics.checkNotNullParameter(coroutineScope, "coroutineScope");
        this.dispatcher = dispatcher;
        this.coroutineScope = coroutineScope;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final InterfaceC84103o0 getCoroutineScope() {
        return this.coroutineScope;
    }

    @NotNull
    /* renamed from: g, reason: from getter */
    public final AbstractC84087k0 getDispatcher() {
        return this.dispatcher;
    }

    @Override // ma.InterfaceC46484l0.b
    @NotNull
    public InterfaceC46484l0.c<?> getKey() {
        return INSTANCE;
    }
}
