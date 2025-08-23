package wq3;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import vq3.InterfaceC78252b;
import vq3.InterfaceC78255e;
import vq3.KronosTime;
import xq3.InterfaceC83610h;

/* compiled from: KronosClockImpl.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0000\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u000f\u0010\t\u001a\u00020\bH\u0016¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\u000b\u001a\u00020\bH\u0016¢\u0006\u0004\b\u000b\u0010\nJ\u000f\u0010\r\u001a\u00020\fH\u0016¢\u0006\u0004\b\r\u0010\u000eJ\u000f\u0010\u0010\u001a\u00020\u000fH\u0016¢\u0006\u0004\b\u0010\u0010\u0011R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0010\u0010\u0012R\u0014\u0010\u0005\u001a\u00020\u00048\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\t\u0010\u0013¨\u0006\u0014"}, m122960d2 = {"Lwq3/b;", "Lvq3/e;", "Lxq3/h;", "ntpService", "Lvq3/b;", "fallbackClock", "<init>", "(Lxq3/h;Lvq3/b;)V", "", "b", "()V", "shutdown", "", "d", "()J", "Lvq3/f;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lvq3/f;", "Lxq3/h;", "Lvq3/b;", "kronos-java"}, m122961k = 1, m122962mv = {1, 4, 0})
/* renamed from: wq3.b */
/* loaded from: classes11.dex */
public final class C80254b implements InterfaceC78255e {

    /* renamed from: a, reason: from kotlin metadata */
    public final InterfaceC83610h ntpService;

    /* renamed from: b, reason: from kotlin metadata */
    public final InterfaceC78252b fallbackClock;

    public C80254b(@NotNull InterfaceC83610h ntpService, @NotNull InterfaceC78252b fallbackClock) {
        Intrinsics.checkNotNullParameter(ntpService, "ntpService");
        Intrinsics.checkNotNullParameter(fallbackClock, "fallbackClock");
        this.ntpService = ntpService;
        this.fallbackClock = fallbackClock;
    }

    @Override // vq3.InterfaceC78255e
    @NotNull
    /* renamed from: a */
    public KronosTime mo245810a() {
        KronosTime kronosTimeMo263543a = this.ntpService.mo263543a();
        return kronosTimeMo263543a != null ? kronosTimeMo263543a : new KronosTime(this.fallbackClock.mo245802c(), null);
    }

    @Override // vq3.InterfaceC78255e
    /* renamed from: b */
    public void mo245811b() {
        this.ntpService.mo263544b();
    }

    @Override // vq3.InterfaceC78252b
    /* renamed from: c */
    public long mo245802c() {
        return InterfaceC78255e.a.m245812a(this);
    }

    @Override // vq3.InterfaceC78252b
    /* renamed from: d */
    public long mo245803d() {
        return this.fallbackClock.mo245803d();
    }

    @Override // vq3.InterfaceC78255e
    public void shutdown() {
        this.ntpService.shutdown();
    }
}
