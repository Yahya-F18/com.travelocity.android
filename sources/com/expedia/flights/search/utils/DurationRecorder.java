package com.expedia.flights.search.utils;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DurationRecorder.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B\t\b\u0007¢\u0006\u0004\b\u0002\u0010\u0003J\u001a\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u0006J\u001a\u0010\r\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u0006J\u0010\u0010\u000e\u001a\u00020\u00072\b\b\u0002\u0010\f\u001a\u00020\u0006J\u0010\u0010\u000f\u001a\u00020\u00102\b\b\u0002\u0010\f\u001a\u00020\u0006J\u0010\u0010\u0011\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\u0006J\u0006\u0010\u0012\u001a\u00020\nR\u001a\u0010\u0004\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000R\u001a\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00070\u0005X\u0082\u0004¢\u0006\u0002\n\u0000¨\u0006\u0014"}, m122960d2 = {"Lcom/expedia/flights/search/utils/DurationRecorder;", "", "<init>", "()V", "tagToStartTimestamp", "", "", "", "tagToEndTimestamp", "markStart", "", "timestamp", "tag", "markEnd", "getDuration", "isRecordingReady", "", "resetRecording", "reset", "Companion", "flights_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes5.dex */
public final class DurationRecorder {

    @NotNull
    public static final String TAG_DEFAULT = "tag_default";
    public static final int $stable = 8;

    @NotNull
    private final Map<String, Long> tagToStartTimestamp = new LinkedHashMap();

    @NotNull
    private final Map<String, Long> tagToEndTimestamp = new LinkedHashMap();

    public static /* synthetic */ long getDuration$default(DurationRecorder durationRecorder, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = TAG_DEFAULT;
        }
        return durationRecorder.getDuration(str);
    }

    public static /* synthetic */ boolean isRecordingReady$default(DurationRecorder durationRecorder, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = TAG_DEFAULT;
        }
        return durationRecorder.isRecordingReady(str);
    }

    public static /* synthetic */ void markEnd$default(DurationRecorder durationRecorder, long j14, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            j14 = System.currentTimeMillis();
        }
        if ((i14 & 2) != 0) {
            str = TAG_DEFAULT;
        }
        durationRecorder.markEnd(j14, str);
    }

    public static /* synthetic */ void markStart$default(DurationRecorder durationRecorder, long j14, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            j14 = System.currentTimeMillis();
        }
        if ((i14 & 2) != 0) {
            str = TAG_DEFAULT;
        }
        durationRecorder.markStart(j14, str);
    }

    public static /* synthetic */ void resetRecording$default(DurationRecorder durationRecorder, String str, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = TAG_DEFAULT;
        }
        durationRecorder.resetRecording(str);
    }

    public final long getDuration(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        Long l14 = this.tagToEndTimestamp.get(tag);
        Intrinsics.m123812g(l14);
        long jLongValue = l14.longValue();
        Long l15 = this.tagToStartTimestamp.get(tag);
        Intrinsics.m123812g(l15);
        return jLongValue - l15.longValue();
    }

    public final boolean isRecordingReady(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        return this.tagToStartTimestamp.containsKey(tag) && this.tagToEndTimestamp.containsKey(tag);
    }

    public final void markEnd(long timestamp, @NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.tagToEndTimestamp.put(tag, Long.valueOf(timestamp));
    }

    public final void markStart(long timestamp, @NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.tagToStartTimestamp.put(tag, Long.valueOf(timestamp));
    }

    public final void reset() {
        this.tagToStartTimestamp.clear();
        this.tagToEndTimestamp.clear();
    }

    public final void resetRecording(@NotNull String tag) {
        Intrinsics.checkNotNullParameter(tag, "tag");
        this.tagToStartTimestamp.remove(tag);
        this.tagToEndTimestamp.remove(tag);
    }
}
