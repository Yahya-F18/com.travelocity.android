package xq3;

import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vq3.InterfaceC78252b;
import vq3.InterfaceC78258h;
import xq3.C83607e;

/* compiled from: SntpResponseCache.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\b\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0011\u0010\t\u001a\u0004\u0018\u00010\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u0017\u0010\r\u001a\u00020\f2\u0006\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u000f\u001a\u00020\fH\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\r\u0010\u0011R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0012\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lxq3/g;", "Lxq3/f;", "Lvq3/h;", "syncResponseCache", "Lvq3/b;", "deviceClock", "<init>", "(Lvq3/h;Lvq3/b;)V", "Lxq3/e$b;", "get", "()Lxq3/e$b;", ReqResponseLog.KEY_RESPONSE, "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lxq3/e$b;)V", "clear", "()V", "Lvq3/h;", "b", "Lvq3/b;", "kronos-java"}, m122961k = 1, m122962mv = {1, 4, 0})
/* renamed from: xq3.g */
/* loaded from: classes11.dex */
public final class C83609g implements InterfaceC83608f {

    /* renamed from: a, reason: from kotlin metadata */
    public final InterfaceC78258h syncResponseCache;

    /* renamed from: b, reason: from kotlin metadata */
    public final InterfaceC78252b deviceClock;

    public C83609g(@NotNull InterfaceC78258h syncResponseCache, @NotNull InterfaceC78252b deviceClock) {
        Intrinsics.checkNotNullParameter(syncResponseCache, "syncResponseCache");
        Intrinsics.checkNotNullParameter(deviceClock, "deviceClock");
        this.syncResponseCache = syncResponseCache;
        this.deviceClock = deviceClock;
    }

    @Override // xq3.InterfaceC83608f
    /* renamed from: a */
    public void mo263542a(@NotNull C83607e.b response) {
        Intrinsics.checkNotNullParameter(response, "response");
        synchronized (this) {
            this.syncResponseCache.mo245819f(response.m263537b());
            this.syncResponseCache.mo245815b(response.m263538c());
            this.syncResponseCache.mo245817d(response.m263539d());
            Unit unit = Unit.f159932a;
        }
    }

    @Override // xq3.InterfaceC83608f
    public void clear() {
        synchronized (this) {
            this.syncResponseCache.clear();
            Unit unit = Unit.f159932a;
        }
    }

    @Override // xq3.InterfaceC83608f
    public C83607e.b get() {
        long jMo245814a = this.syncResponseCache.mo245814a();
        long jMo245816c = this.syncResponseCache.mo245816c();
        long jMo245818e = this.syncResponseCache.mo245818e();
        if (jMo245816c == 0) {
            return null;
        }
        return new C83607e.b(jMo245814a, jMo245816c, jMo245818e, this.deviceClock);
    }
}
