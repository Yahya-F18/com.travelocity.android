package if3;

import androidx.media3.exoplayer.InterfaceC4371k;
import androidx.view.AbstractC4126q;
import androidx.view.InterfaceC4147w;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EGDSPlayerLifecycleEventObserver.kt */
@Metadata(m122959d1 = {"\u0000L\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0002\b\r\b\u0087\b\u0018\u00002\u00020\u0001B2\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012!\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u0004¢\u0006\u0004\b\u000b\u0010\fJ\u0017\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u000e\u001a\u00020\rH\u0016¢\u0006\u0004\b\u0010\u0010\u0011J\u0010\u0010\u0013\u001a\u00020\u0012HÖ\u0001¢\u0006\u0004\b\u0013\u0010\u0014J\u0010\u0010\u0016\u001a\u00020\u0015HÖ\u0001¢\u0006\u0004\b\u0016\u0010\u0017J\u001a\u0010\u001a\u001a\u00020\u00022\b\u0010\u0019\u001a\u0004\u0018\u00010\u0018HÖ\u0003¢\u0006\u0004\b\u001a\u0010\u001bR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0010\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR=\u0010\n\u001a\u001d\u0012\u0013\u0012\u00110\u0005¢\u0006\f\b\u0006\u0012\b\b\u0007\u0012\u0004\b\b(\b\u0012\u0004\u0012\u00020\t0\u00048\u0006@\u0006X\u0086\u000e¢\u0006\u0012\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"\"\u0004\b#\u0010$¨\u0006%"}, m122960d2 = {"Lif3/f;", "Lif3/e;", "", "autoPlay", "Lkotlin/Function1;", "Landroidx/lifecycle/q$a;", "Lkotlin/ParameterName;", "name", "event", "", "eventObserver", "<init>", "(ZLkotlin/jvm/functions/Function1;)V", "Landroidx/media3/exoplayer/k;", "player", "Landroidx/lifecycle/w;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/media3/exoplayer/k;)Landroidx/lifecycle/w;", "", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "equals", "(Ljava/lang/Object;)Z", "Z", "getAutoPlay", "()Z", "b", "Lkotlin/jvm/functions/Function1;", "getEventObserver", "()Lkotlin/jvm/functions/Function1;", "setEventObserver", "(Lkotlin/jvm/functions/Function1;)V", "sponsored-content_travelocityRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: if3.f, reason: from toString */
/* loaded from: classes6.dex */
public final /* data */ class LegacyExoPlayerLifecycleObserverFactory implements InterfaceC34202e {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    public final boolean autoPlay;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public Function1<? super AbstractC4126q.a, Unit> eventObserver;

    public LegacyExoPlayerLifecycleObserverFactory(boolean z14, @NotNull Function1<? super AbstractC4126q.a, Unit> eventObserver) {
        Intrinsics.checkNotNullParameter(eventObserver, "eventObserver");
        this.autoPlay = z14;
        this.eventObserver = eventObserver;
    }

    @Override // if3.InterfaceC34202e
    @NotNull
    /* renamed from: a */
    public InterfaceC4147w mo101912a(@NotNull InterfaceC4371k player) {
        Intrinsics.checkNotNullParameter(player, "player");
        return C34205h.m101922b(player, this.autoPlay, this.eventObserver);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LegacyExoPlayerLifecycleObserverFactory)) {
            return false;
        }
        LegacyExoPlayerLifecycleObserverFactory legacyExoPlayerLifecycleObserverFactory = (LegacyExoPlayerLifecycleObserverFactory) other;
        return this.autoPlay == legacyExoPlayerLifecycleObserverFactory.autoPlay && Intrinsics.m123810e(this.eventObserver, legacyExoPlayerLifecycleObserverFactory.eventObserver);
    }

    public int hashCode() {
        return (Boolean.hashCode(this.autoPlay) * 31) + this.eventObserver.hashCode();
    }

    @NotNull
    public String toString() {
        return "LegacyExoPlayerLifecycleObserverFactory(autoPlay=" + this.autoPlay + ", eventObserver=" + this.eventObserver + ")";
    }
}
