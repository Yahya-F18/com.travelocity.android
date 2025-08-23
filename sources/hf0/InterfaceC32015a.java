package hf0;

import cf0.DatadogContext;
import cf0.NetworkInfo;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.gson.C19435m;
import df0.InterfaceC21724d;
import df0.InterfaceC21725e;
import io.ably.lib.transport.Defaults;
import java.util.List;
import java.util.concurrent.ExecutorService;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import sf0.InterfaceC68649b;

/* compiled from: InternalSdkCore.kt */
@Metadata(m122959d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\r\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H'¢\u0006\u0004\b\u0005\u0010\u0006J\u0017\u0010\t\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H'¢\u0006\u0004\b\t\u0010\nJ\u000f\u0010\f\u001a\u00020\u000bH'¢\u0006\u0004\b\f\u0010\rJ\u0015\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u000f0\u000eH'¢\u0006\u0004\b\u0010\u0010\u0011J\u0011\u0010\u0013\u001a\u0004\u0018\u00010\u0012H'¢\u0006\u0004\b\u0013\u0010\u0014R\u001a\u0010\u001a\u001a\u00020\u00158&X§\u0004¢\u0006\f\u0012\u0004\b\u0018\u0010\u0019\u001a\u0004\b\u0016\u0010\u0017R\u001a\u0010\u001f\u001a\u00020\u001b8&X§\u0004¢\u0006\f\u0012\u0004\b\u001e\u0010\u0019\u001a\u0004\b\u001c\u0010\u001dR\u0014\u0010#\u001a\u00020 8&X¦\u0004¢\u0006\u0006\u001a\u0004\b!\u0010\"R\u001c\u0010(\u001a\u0004\u0018\u00010$8gX§\u0004¢\u0006\f\u0012\u0004\b'\u0010\u0019\u001a\u0004\b%\u0010&R\u001c\u0010,\u001a\u0004\u0018\u00010\u00078gX§\u0004¢\u0006\f\u0012\u0004\b+\u0010\u0019\u001a\u0004\b)\u0010*R\u001a\u00100\u001a\u00020\u00078&X§\u0004¢\u0006\f\u0012\u0004\b/\u0010\u0019\u001a\u0004\b-\u0010.¨\u00061"}, m122960d2 = {"Lhf0/a;", "Ldf0/e;", "", "data", "", "x", "([B)V", "", "anrTimestamp", PhoneLaunchActivity.TAG, "(J)V", "Ljava/util/concurrent/ExecutorService;", "y", "()Ljava/util/concurrent/ExecutorService;", "", "Ldf0/d;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Ljava/util/List;", "Lcf0/a;", "z", "()Lcf0/a;", "Lcf0/d;", "t", "()Lcf0/d;", "getNetworkInfo$annotations", "()V", "networkInfo", "", Defaults.ABLY_VERSION_PARAM, "()Z", "isDeveloperModeEnabled$annotations", "isDeveloperModeEnabled", "Lsf0/b;", "h", "()Lsf0/b;", "firstPartyHostResolver", "Lcom/google/gson/m;", "u", "()Lcom/google/gson/m;", "getLastViewEvent$annotations", "lastViewEvent", "l", "()Ljava/lang/Long;", "getLastFatalAnrSent$annotations", "lastFatalAnrSent", "b", "()J", "getAppStartTimeNs$annotations", "appStartTimeNs", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: hf0.a */
/* loaded from: classes17.dex */
public interface InterfaceC32015a extends InterfaceC21725e {
    /* renamed from: b */
    long mo94790b();

    @NotNull
    /* renamed from: c */
    List<InterfaceC21724d> mo94791c();

    /* renamed from: f */
    void mo94792f(long anrTimestamp);

    @NotNull
    /* renamed from: h */
    InterfaceC68649b mo94793h();

    /* renamed from: l */
    Long mo94794l();

    @NotNull
    /* renamed from: t */
    NetworkInfo mo94795t();

    /* renamed from: u */
    C19435m mo94796u();

    /* renamed from: v */
    boolean mo94797v();

    /* renamed from: x */
    void mo94798x(@NotNull byte[] data);

    @NotNull
    /* renamed from: y */
    ExecutorService mo94799y();

    /* renamed from: z */
    DatadogContext mo94800z();
}
