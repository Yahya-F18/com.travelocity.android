package com.expedia.android.foundation.remotelogger.model;

import io.ably.lib.transport.Defaults;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: KeyValueProperties.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\u001a%\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00020\u00012\u0006\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0002¢\u0006\u0002\u0010\u0006\u001a%\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00070\u00012\u0006\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0007¢\u0006\u0002\u0010\b\u001a%\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\t0\u00012\u0006\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\t¢\u0006\u0002\u0010\n\u001a%\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u000b0\u00012\u0006\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u000b¢\u0006\u0002\u0010\f\u001a%\u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\r0\u00012\u0006\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\r¢\u0006\u0002\u0010\u000e\u001a \u0010\u0000\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00040\u00012\u0006\u0010\u0003\u001a\u00020\u00042\b\u0010\u0005\u001a\u0004\u0018\u00010\u0004¨\u0006\u000f"}, m122960d2 = {"kv", "Lcom/expedia/android/foundation/remotelogger/model/KeyValue;", "", "k", "", Defaults.ABLY_VERSION_PARAM, "(Ljava/lang/String;Ljava/lang/Boolean;)Lcom/expedia/android/foundation/remotelogger/model/KeyValue;", "", "(Ljava/lang/String;Ljava/lang/Double;)Lcom/expedia/android/foundation/remotelogger/model/KeyValue;", "", "(Ljava/lang/String;Ljava/lang/Float;)Lcom/expedia/android/foundation/remotelogger/model/KeyValue;", "", "(Ljava/lang/String;Ljava/lang/Integer;)Lcom/expedia/android/foundation/remotelogger/model/KeyValue;", "", "(Ljava/lang/String;Ljava/lang/Long;)Lcom/expedia/android/foundation/remotelogger/model/KeyValue;", "remote-logger_release"}, m122961k = 2, m122962mv = {1, 6, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final class KeyValuePropertiesKt {
    @NotNull
    /* renamed from: kv */
    public static final KeyValue<Integer> m37427kv(@NotNull String k14, Integer num) {
        Intrinsics.checkNotNullParameter(k14, "k");
        return new KeyValue<>(k14, num);
    }

    @NotNull
    /* renamed from: kv */
    public static final KeyValue<Long> m37428kv(@NotNull String k14, Long l14) {
        Intrinsics.checkNotNullParameter(k14, "k");
        return new KeyValue<>(k14, l14);
    }

    @NotNull
    /* renamed from: kv */
    public static final KeyValue<Float> m37426kv(@NotNull String k14, Float f14) {
        Intrinsics.checkNotNullParameter(k14, "k");
        return new KeyValue<>(k14, f14);
    }

    @NotNull
    /* renamed from: kv */
    public static final KeyValue<Double> m37425kv(@NotNull String k14, Double d14) {
        Intrinsics.checkNotNullParameter(k14, "k");
        return new KeyValue<>(k14, d14);
    }

    @NotNull
    /* renamed from: kv */
    public static final KeyValue<Boolean> m37424kv(@NotNull String k14, Boolean bool) {
        Intrinsics.checkNotNullParameter(k14, "k");
        return new KeyValue<>(k14, bool);
    }

    @NotNull
    /* renamed from: kv */
    public static final KeyValue<String> m37429kv(@NotNull String k14, String str) {
        Intrinsics.checkNotNullParameter(k14, "k");
        return new KeyValue<>(k14, str);
    }
}
