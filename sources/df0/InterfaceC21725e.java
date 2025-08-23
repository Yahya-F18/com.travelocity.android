package df0;

import bf0.InterfaceC6448a;
import bf0.InterfaceC6449b;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import org.jetbrains.annotations.NotNull;

/* compiled from: FeatureSdkCore.kt */
@Metadata(m122959d1 = {"\u0000p\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010%\n\u0002\u0010\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010$\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\bf\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H&¢\u0006\u0004\b\u0005\u0010\u0006J\u0019\u0010\n\u001a\u0004\u0018\u00010\t2\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\n\u0010\u000bJH\u0010\u0013\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072/\u0010\u0012\u001a+\u0012!\u0012\u001f\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\r¢\u0006\f\b\u000f\u0012\b\b\u0010\u0012\u0004\b\b(\u0011\u0012\u0004\u0012\u00020\u00040\fH&¢\u0006\u0004\b\u0013\u0010\u0014J%\u0010\u0016\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\u000e0\u00152\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b\u0016\u0010\u0017J\u001f\u0010\u001a\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u0019\u001a\u00020\u0018H&¢\u0006\u0004\b\u001a\u0010\u001bJ\u001f\u0010\u001e\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001cH&¢\u0006\u0004\b\u001e\u0010\u001fJ\u001f\u0010 \u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\u001d\u001a\u00020\u001cH&¢\u0006\u0004\b \u0010\u001fJ\u0017\u0010!\u001a\u00020\u00042\u0006\u0010\b\u001a\u00020\u0007H&¢\u0006\u0004\b!\u0010\"J\u0017\u0010%\u001a\u00020$2\u0006\u0010#\u001a\u00020\u0007H&¢\u0006\u0004\b%\u0010&J\u0017\u0010(\u001a\u00020'2\u0006\u0010#\u001a\u00020\u0007H&¢\u0006\u0004\b(\u0010)J\u0019\u0010,\u001a\u00020\u00042\b\u0010+\u001a\u0004\u0018\u00010*H&¢\u0006\u0004\b,\u0010-R\u0014\u00101\u001a\u00020.8&X¦\u0004¢\u0006\u0006\u001a\u0004\b/\u00100¨\u00062"}, m122960d2 = {"Ldf0/e;", "Lbf0/b;", "Ldf0/a;", "feature", "", "p", "(Ldf0/a;)V", "", "featureName", "Ldf0/d;", "getFeature", "(Ljava/lang/String;)Ldf0/d;", "Lkotlin/Function1;", "", "", "Lkotlin/ParameterName;", "name", "context", "updateCallback", "r", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)V", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;)Ljava/util/Map;", "Ldf0/c;", "receiver", "o", "(Ljava/lang/String;Ldf0/c;)V", "Ldf0/b;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "d", "(Ljava/lang/String;Ldf0/b;)V", "s", "n", "(Ljava/lang/String;)V", "executorContext", "Ljava/util/concurrent/ExecutorService;", "q", "(Ljava/lang/String;)Ljava/util/concurrent/ExecutorService;", "Ljava/util/concurrent/ScheduledExecutorService;", "m", "(Ljava/lang/String;)Ljava/util/concurrent/ScheduledExecutorService;", "Ljava/util/UUID;", "anonymousId", "e", "(Ljava/util/UUID;)V", "Lbf0/a;", "g", "()Lbf0/a;", "internalLogger", "dd-sdk-android-core_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: df0.e */
/* loaded from: classes17.dex */
public interface InterfaceC21725e extends InterfaceC6449b {
    @NotNull
    /* renamed from: a */
    Map<String, Object> mo63810a(@NotNull String featureName);

    /* renamed from: d */
    void mo63811d(@NotNull String featureName, @NotNull InterfaceC21722b listener);

    /* renamed from: e */
    void mo63812e(UUID anonymousId);

    @NotNull
    /* renamed from: g */
    InterfaceC6448a mo63813g();

    InterfaceC21724d getFeature(@NotNull String featureName);

    @NotNull
    /* renamed from: m */
    ScheduledExecutorService mo63814m(@NotNull String executorContext);

    /* renamed from: n */
    void mo63815n(@NotNull String featureName);

    /* renamed from: o */
    void mo63816o(@NotNull String featureName, @NotNull InterfaceC21723c receiver);

    /* renamed from: p */
    void mo63817p(@NotNull InterfaceC21721a feature);

    @NotNull
    /* renamed from: q */
    ExecutorService mo63818q(@NotNull String executorContext);

    /* renamed from: r */
    void mo63819r(@NotNull String featureName, @NotNull Function1<? super Map<String, Object>, Unit> updateCallback);

    /* renamed from: s */
    void mo63820s(@NotNull String featureName, @NotNull InterfaceC21722b listener);
}
