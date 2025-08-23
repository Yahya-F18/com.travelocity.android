package sa;

import bb.InterfaceC6282a;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.Element;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46484l0;
import org.jetbrains.annotations.NotNull;

/* compiled from: ClientCacheExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0000\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000fB\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\tR\u0018\u0010\r\u001a\u0006\u0012\u0002\b\u00030\n8VX\u0096\u0004¢\u0006\u0006\u001a\u0004\b\u000b\u0010\f¨\u0006\u0010"}, m122960d2 = {"Lsa/k;", "Lma/l0$b;", "Lbb/a;", "interceptor", "<init>", "(Lbb/a;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Lbb/a;", PhoneLaunchActivity.TAG, "()Lbb/a;", "Lma/l0$c;", "getKey", "()Lma/l0$c;", Element.JSON_PROPERTY_KEY, "d", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "apollo-normalized-cache"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sa.k */
/* loaded from: classes12.dex */
public final class C68110k implements InterfaceC46484l0.b {

    /* renamed from: d, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: c, reason: from kotlin metadata */
    @NotNull
    public final InterfaceC6282a interceptor;

    /* compiled from: ClientCacheExtensions.kt */
    @Metadata(m122959d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004¨\u0006\u0005"}, m122960d2 = {"Lsa/k$a;", "Lma/l0$c;", "Lsa/k;", "<init>", "()V", "apollo-normalized-cache"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: sa.k$a, reason: from kotlin metadata */
    public static final class Companion implements InterfaceC46484l0.c<C68110k> {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        public Companion() {
        }
    }

    public C68110k(@NotNull InterfaceC6282a interceptor) {
        Intrinsics.checkNotNullParameter(interceptor, "interceptor");
        this.interceptor = interceptor;
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final InterfaceC6282a getInterceptor() {
        return this.interceptor;
    }

    @Override // ma.InterfaceC46484l0.b
    @NotNull
    public InterfaceC46484l0.c<?> getKey() {
        return INSTANCE;
    }
}
