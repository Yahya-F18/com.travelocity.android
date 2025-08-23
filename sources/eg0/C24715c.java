package eg0;

import android.os.Process;
import android.os.SystemClock;
import cg0.InterfaceC8154c;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.concurrent.TimeUnit;
import kotlin.Lazy;
import kotlin.LazyKt__LazyJVMKt;
import kotlin.LazyThreadSafetyMode;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Lambda;
import lf0.C43740i;
import org.jetbrains.annotations.NotNull;

/* compiled from: DefaultAppStartTimeProvider.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0006\b\u0000\u0018\u00002\u00020\u0001B\u0011\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005R\u001b\u0010\u000b\u001a\u00020\u00068VX\u0096\u0084\u0002¢\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\n¨\u0006\f"}, m122960d2 = {"Leg0/c;", "Leg0/a;", "Lcg0/c;", "buildSdkVersionProvider", "<init>", "(Lcg0/c;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lkotlin/Lazy;", "b", "()J", "appStartTimeNs", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: eg0.c */
/* loaded from: classes17.dex */
public final class C24715c implements InterfaceC24713a {

    /* renamed from: a, reason: from kotlin metadata */
    @NotNull
    public final Lazy appStartTimeNs;

    /* compiled from: DefaultAppStartTimeProvider.kt */
    @Metadata(m122959d1 = {"\u0000\n\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u0010\u0000\u001a\u00020\u0001H\n¢\u0006\u0004\b\u0002\u0010\u0003"}, m122960d2 = {"<anonymous>", "", "invoke", "()Ljava/lang/Long;"}, m122961k = 3, m122962mv = {1, 7, 0}, m122964xi = 48)
    /* renamed from: eg0.c$a */
    public static final class a extends Lambda implements Function0<Long> {

        /* renamed from: d */
        public final /* synthetic */ InterfaceC8154c f88508d;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(InterfaceC8154c interfaceC8154c) {
            super(0);
            this.f88508d = interfaceC8154c;
        }

        /* JADX WARN: Can't rename method to resolve collision */
        @Override // kotlin.jvm.functions.Function0
        @NotNull
        public final Long invoke() {
            long jM137425a;
            if (this.f88508d.getVersion() >= 24) {
                jM137425a = System.nanoTime() - TimeUnit.MILLISECONDS.toNanos(SystemClock.elapsedRealtime() - Process.getStartElapsedRealtime());
            } else {
                jM137425a = C43740i.f175199l.m137425a();
            }
            return Long.valueOf(jM137425a);
        }
    }

    public C24715c(@NotNull InterfaceC8154c buildSdkVersionProvider) {
        Intrinsics.checkNotNullParameter(buildSdkVersionProvider, "buildSdkVersionProvider");
        this.appStartTimeNs = LazyKt__LazyJVMKt.m122955a(LazyThreadSafetyMode.f159890e, new a(buildSdkVersionProvider));
    }

    @Override // eg0.InterfaceC24713a
    /* renamed from: b */
    public long mo73364b() {
        return ((Number) this.appStartTimeNs.getValue()).longValue();
    }

    public /* synthetic */ C24715c(InterfaceC8154c interfaceC8154c, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? InterfaceC8154c.INSTANCE.m33467a() : interfaceC8154c);
    }
}
