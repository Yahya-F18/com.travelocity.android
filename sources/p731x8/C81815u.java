package p731x8;

import androidx.work.AbstractC4957v;
import androidx.work.C4898e;
import androidx.work.C4902g;
import androidx.work.C4903g0;
import androidx.work.EnumC4890a;
import androidx.work.EnumC4891a0;
import androidx.work.OverwritingInputMerger;
import com.expedia.android.foundation.remotelogger.model.ConfigurationKt;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.collections.C41064g;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.C41123b;
import okhttp3.internal.http2.Http2;
import okio.Segment;
import org.jetbrains.annotations.NotNull;
import p434n.InterfaceC53405a;

/* compiled from: WorkSpec.kt */
@Metadata(m122959d1 = {"\u0000P\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u0002\n\u0002\b1\b\u0087\b\u0018\u0000 Y2\u00020\u0001:\u0003;=/Bé\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0006\u001a\u00020\u0002\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0002\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\f\u001a\u00020\u000b\u0012\b\b\u0002\u0010\r\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u000f\u0012\b\b\u0003\u0010\u0012\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0015\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0016\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0017\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u0018\u001a\u00020\u000b\u0012\b\b\u0002\u0010\u001a\u001a\u00020\u0019\u0012\b\b\u0002\u0010\u001c\u001a\u00020\u001b\u0012\b\b\u0002\u0010\u001d\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u001e\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u001f\u001a\u00020\u000b\u0012\b\b\u0002\u0010 \u001a\u00020\u0011\u0012\b\b\u0002\u0010!\u001a\u00020\u0011¢\u0006\u0004\b\"\u0010#B\u0019\b\u0016\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010$\u001a\u00020\u0002¢\u0006\u0004\b\"\u0010%B\u0019\b\u0016\u0012\u0006\u0010&\u001a\u00020\u0002\u0012\u0006\u0010'\u001a\u00020\u0000¢\u0006\u0004\b\"\u0010(J\u0015\u0010*\u001a\u00020)2\u0006\u0010\u0015\u001a\u00020\u000b¢\u0006\u0004\b*\u0010+J\u0015\u0010,\u001a\u00020)2\u0006\u0010\r\u001a\u00020\u000b¢\u0006\u0004\b,\u0010+J\u001d\u0010-\u001a\u00020)2\u0006\u0010\r\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\u000b¢\u0006\u0004\b-\u0010.J\r\u0010/\u001a\u00020\u000b¢\u0006\u0004\b/\u00100J\r\u00101\u001a\u00020\u0019¢\u0006\u0004\b1\u00102J\u000f\u00103\u001a\u00020\u0002H\u0016¢\u0006\u0004\b3\u00104Jö\u0001\u00105\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0006\u001a\u00020\u00022\b\b\u0002\u0010\u0007\u001a\u00020\u00022\b\b\u0002\u0010\t\u001a\u00020\b2\b\b\u0002\u0010\n\u001a\u00020\b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\u000b2\b\b\u0002\u0010\u0010\u001a\u00020\u000f2\b\b\u0003\u0010\u0012\u001a\u00020\u00112\b\b\u0002\u0010\u0014\u001a\u00020\u00132\b\b\u0002\u0010\u0015\u001a\u00020\u000b2\b\b\u0002\u0010\u0016\u001a\u00020\u000b2\b\b\u0002\u0010\u0017\u001a\u00020\u000b2\b\b\u0002\u0010\u0018\u001a\u00020\u000b2\b\b\u0002\u0010\u001a\u001a\u00020\u00192\b\b\u0002\u0010\u001c\u001a\u00020\u001b2\b\b\u0002\u0010\u001d\u001a\u00020\u00112\b\b\u0002\u0010\u001e\u001a\u00020\u00112\b\b\u0002\u0010\u001f\u001a\u00020\u000b2\b\b\u0002\u0010 \u001a\u00020\u00112\b\b\u0002\u0010!\u001a\u00020\u0011HÆ\u0001¢\u0006\u0004\b5\u00106J\u0010\u00107\u001a\u00020\u0011HÖ\u0001¢\u0006\u0004\b7\u00108J\u001a\u00109\u001a\u00020\u00192\b\u0010'\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b9\u0010:R\u0014\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b;\u0010<R\u0016\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b=\u0010>R\u0016\u0010\u0006\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b/\u0010<R\u0016\u0010\u0007\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b5\u0010<R\u0016\u0010\t\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b?\u0010@R\u0016\u0010\n\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bA\u0010@R\u0016\u0010\f\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bB\u0010CR\u0016\u0010\r\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bD\u0010CR\u0016\u0010\u000e\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bE\u0010CR\u0016\u0010\u0010\u001a\u00020\u000f8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bF\u0010GR\u0016\u0010\u0012\u001a\u00020\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b1\u0010HR\u0016\u0010\u0014\u001a\u00020\u00138\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bI\u0010JR\u0016\u0010\u0015\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bK\u0010CR\u0016\u0010\u0016\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b*\u0010CR\u0016\u0010\u0017\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bL\u0010CR\u0016\u0010\u0018\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\bM\u0010CR\u0016\u0010\u001a\u001a\u00020\u00198\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b,\u0010NR\u0016\u0010\u001c\u001a\u00020\u001b8\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b-\u0010OR\"\u0010\u001d\u001a\u00020\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bP\u0010H\u001a\u0004\bE\u00108\"\u0004\bQ\u0010RR\u001a\u0010\u001e\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\bS\u0010H\u001a\u0004\bA\u00108R\"\u0010\u001f\u001a\u00020\u000b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bT\u0010C\u001a\u0004\bB\u00100\"\u0004\bL\u0010+R\"\u0010 \u001a\u00020\u00118\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bU\u0010H\u001a\u0004\bD\u00108\"\u0004\bM\u0010RR\u001a\u0010!\u001a\u00020\u00118\u0006X\u0087\u0004¢\u0006\f\n\u0004\bV\u0010H\u001a\u0004\bF\u00108R\u0011\u0010W\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\bK\u00102R\u0011\u0010X\u001a\u00020\u00198F¢\u0006\u0006\u001a\u0004\bI\u00102¨\u0006Z"}, m122960d2 = {"Lx8/u;", "", "", "id", "Landroidx/work/g0$c;", "state", "workerClassName", "inputMergerClassName", "Landroidx/work/g;", "input", "output", "", "initialDelay", "intervalDuration", "flexDuration", "Landroidx/work/e;", "constraints", "", "runAttemptCount", "Landroidx/work/a;", "backoffPolicy", "backoffDelayDuration", "lastEnqueueTime", "minimumRetentionDuration", "scheduleRequestedAt", "", "expedited", "Landroidx/work/a0;", "outOfQuotaPolicy", "periodCount", "generation", "nextScheduleTimeOverride", "nextScheduleTimeOverrideGeneration", "stopReason", "<init>", "(Ljava/lang/String;Landroidx/work/g0$c;Ljava/lang/String;Ljava/lang/String;Landroidx/work/g;Landroidx/work/g;JJJLandroidx/work/e;ILandroidx/work/a;JJJJZLandroidx/work/a0;IIJII)V", "workerClassName_", "(Ljava/lang/String;Ljava/lang/String;)V", "newId", "other", "(Ljava/lang/String;Lx8/u;)V", "", "n", "(J)V", "q", "r", "(JJ)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()J", "k", "()Z", "toString", "()Ljava/lang/String;", "d", "(Ljava/lang/String;Landroidx/work/g0$c;Ljava/lang/String;Ljava/lang/String;Landroidx/work/g;Landroidx/work/g;JJJLandroidx/work/e;ILandroidx/work/a;JJJJZLandroidx/work/a0;IIJII)Lx8/u;", "hashCode", "()I", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Landroidx/work/g0$c;", "e", "Landroidx/work/g;", PhoneLaunchActivity.TAG, "g", "J", "h", "i", "j", "Landroidx/work/e;", "I", "l", "Landroidx/work/a;", "m", "o", "p", "Z", "Landroidx/work/a0;", "s", "setPeriodCount", "(I)V", "t", "u", Defaults.ABLY_VERSION_PARAM, "w", "isPeriodic", "isBackedOff", "x", "work-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: x8.u */
/* loaded from: classes12.dex */
public final /* data */ class C81815u {

    /* renamed from: x, reason: from kotlin metadata */
    @NotNull
    public static final Companion INSTANCE = new Companion(null);

    /* renamed from: y */
    @NotNull
    public static final String f338295y;

    /* renamed from: z */
    @JvmField
    @NotNull
    public static final InterfaceC53405a<List<WorkInfoPojo>, List<C4903g0>> f338296z;

    /* renamed from: a, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public final String id;

    /* renamed from: b, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public C4903g0.c state;

    /* renamed from: c, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public String workerClassName;

    /* renamed from: d, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public String inputMergerClassName;

    /* renamed from: e, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public C4902g input;

    /* renamed from: f, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public C4902g output;

    /* renamed from: g, reason: from kotlin metadata */
    @JvmField
    public long initialDelay;

    /* renamed from: h, reason: from kotlin metadata */
    @JvmField
    public long intervalDuration;

    /* renamed from: i, reason: from kotlin metadata */
    @JvmField
    public long flexDuration;

    /* renamed from: j, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public C4898e constraints;

    /* renamed from: k, reason: from kotlin metadata */
    @JvmField
    public int runAttemptCount;

    /* renamed from: l, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public EnumC4890a backoffPolicy;

    /* renamed from: m, reason: from kotlin metadata */
    @JvmField
    public long backoffDelayDuration;

    /* renamed from: n, reason: from kotlin metadata */
    @JvmField
    public long lastEnqueueTime;

    /* renamed from: o, reason: from kotlin metadata */
    @JvmField
    public long minimumRetentionDuration;

    /* renamed from: p, reason: from kotlin metadata */
    @JvmField
    public long scheduleRequestedAt;

    /* renamed from: q, reason: from kotlin metadata */
    @JvmField
    public boolean expedited;

    /* renamed from: r, reason: from kotlin metadata */
    @JvmField
    @NotNull
    public EnumC4891a0 outOfQuotaPolicy;

    /* renamed from: s, reason: from kotlin metadata */
    public int periodCount;

    /* renamed from: t, reason: from kotlin metadata */
    public final int generation;

    /* renamed from: u, reason: from kotlin metadata */
    public long nextScheduleTimeOverride;

    /* renamed from: v, reason: from kotlin metadata */
    public int nextScheduleTimeOverrideGeneration;

    /* renamed from: w, reason: from kotlin metadata */
    public final int stopReason;

    /* compiled from: WorkSpec.kt */
    @Metadata(m122959d1 = {"\u0000B\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\f\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003Je\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\f\u001a\u00020\n2\u0006\u0010\r\u001a\u00020\u00062\u0006\u0010\u000e\u001a\u00020\u00042\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\n2\u0006\u0010\u0011\u001a\u00020\n2\u0006\u0010\u0012\u001a\u00020\n¢\u0006\u0004\b\u0013\u0010\u0014R\u0014\u0010\u0015\u001a\u00020\n8\u0006X\u0086T¢\u0006\u0006\n\u0004\b\u0015\u0010\u0016R\u0014\u0010\u0018\u001a\u00020\u00178\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b\u0018\u0010\u0019R,\u0010\u001e\u001a\u001a\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001c0\u001b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u001d0\u001b0\u001a8\u0006X\u0087\u0004¢\u0006\u0006\n\u0004\b\u001e\u0010\u001f¨\u0006 "}, m122960d2 = {"Lx8/u$a;", "", "<init>", "()V", "", "isBackedOff", "", "runAttemptCount", "Landroidx/work/a;", "backoffPolicy", "", "backoffDelayDuration", "lastEnqueueTime", "periodCount", "isPeriodic", "initialDelay", "flexDuration", "intervalDuration", "nextScheduleTimeOverride", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ZILandroidx/work/a;JJIZJJJJ)J", "SCHEDULE_NOT_REQUESTED_YET", "J", "", "TAG", "Ljava/lang/String;", "Ln/a;", "", "Lx8/u$c;", "Landroidx/work/g0;", "WORK_INFO_MAPPER", "Ln/a;", "work-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: x8.u$a, reason: from kotlin metadata */
    public static final class Companion {
        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        /* renamed from: a */
        public final long m259155a(boolean isBackedOff, int runAttemptCount, @NotNull EnumC4890a backoffPolicy, long backoffDelayDuration, long lastEnqueueTime, int periodCount, boolean isPeriodic, long initialDelay, long flexDuration, long intervalDuration, long nextScheduleTimeOverride) {
            Intrinsics.checkNotNullParameter(backoffPolicy, "backoffPolicy");
            if (nextScheduleTimeOverride != Long.MAX_VALUE && isPeriodic) {
                return periodCount == 0 ? nextScheduleTimeOverride : C41123b.m123970h(nextScheduleTimeOverride, 900000 + lastEnqueueTime);
            }
            if (isBackedOff) {
                return C41123b.m123975m(backoffPolicy == EnumC4890a.LINEAR ? backoffDelayDuration * runAttemptCount : (long) Math.scalb(backoffDelayDuration, runAttemptCount - 1), 18000000L) + lastEnqueueTime;
            }
            if (isPeriodic) {
                long j14 = periodCount == 0 ? lastEnqueueTime + initialDelay : lastEnqueueTime + intervalDuration;
                return (flexDuration == intervalDuration || periodCount != 0) ? j14 : j14 + (intervalDuration - flexDuration);
            }
            if (lastEnqueueTime == -1) {
                return Long.MAX_VALUE;
            }
            return lastEnqueueTime + initialDelay;
        }

        public Companion() {
        }
    }

    /* compiled from: WorkSpec.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\b\u0086\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0016\u0010\u0003\u001a\u00020\u00028\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0011\u0010\u0012R\u0016\u0010\u0005\u001a\u00020\u00048\u0006@\u0006X\u0087\u000e¢\u0006\u0006\n\u0004\b\u0013\u0010\u0014¨\u0006\u0015"}, m122960d2 = {"Lx8/u$b;", "", "", "id", "Landroidx/work/g0$c;", "state", "<init>", "(Ljava/lang/String;Landroidx/work/g0$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Landroidx/work/g0$c;", "work-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: x8.u$b, reason: from toString */
    public static final /* data */ class IdAndState {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @JvmField
        @NotNull
        public String id;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @JvmField
        @NotNull
        public C4903g0.c state;

        public IdAndState(@NotNull String id4, @NotNull C4903g0.c state) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(state, "state");
            this.id = id4;
            this.state = state;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof IdAndState)) {
                return false;
            }
            IdAndState idAndState = (IdAndState) other;
            return Intrinsics.m123810e(this.id, idAndState.id) && this.state == idAndState.state;
        }

        public int hashCode() {
            return (this.id.hashCode() * 31) + this.state.hashCode();
        }

        @NotNull
        public String toString() {
            return "IdAndState(id=" + this.id + ", state=" + this.state + ')';
        }
    }

    /* compiled from: WorkSpec.kt */
    @Metadata(m122959d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b9\b\u0086\b\u0018\u00002\u00020\u0001B©\u0001\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\b\b\u0002\u0010\t\u001a\u00020\b\u0012\b\b\u0002\u0010\n\u001a\u00020\b\u0012\b\b\u0002\u0010\u000b\u001a\u00020\b\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\b\u0002\u0010\u0011\u001a\u00020\u0010\u0012\b\b\u0002\u0010\u0012\u001a\u00020\b\u0012\b\b\u0002\u0010\u0013\u001a\u00020\b\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u000e\u0012\u0006\u0010\u0015\u001a\u00020\u000e\u0012\u0006\u0010\u0016\u001a\u00020\b\u0012\u0006\u0010\u0017\u001a\u00020\u000e\u0012\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u0018\u0012\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u0018¢\u0006\u0004\b\u001b\u0010\u001cJ\u0011\u0010\u001e\u001a\u0004\u0018\u00010\u001dH\u0002¢\u0006\u0004\b\u001e\u0010\u001fJ\u000f\u0010 \u001a\u00020\bH\u0002¢\u0006\u0004\b \u0010!J\r\u0010#\u001a\u00020\"¢\u0006\u0004\b#\u0010$J\u0010\u0010%\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b%\u0010&J\u0010\u0010'\u001a\u00020\u000eHÖ\u0001¢\u0006\u0004\b'\u0010(J\u001a\u0010+\u001a\u00020*2\b\u0010)\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b+\u0010,R\u001a\u0010\u0003\u001a\u00020\u00028\u0006X\u0087\u0004¢\u0006\f\n\u0004\b \u0010-\u001a\u0004\b.\u0010&R\u001a\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\f\n\u0004\b\u001e\u0010/\u001a\u0004\b0\u00101R\u001a\u0010\u0007\u001a\u00020\u00068\u0006X\u0087\u0004¢\u0006\f\n\u0004\b2\u00103\u001a\u0004\b4\u00105R\u001a\u0010\t\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b6\u00107\u001a\u0004\b8\u0010!R\u001a\u0010\n\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b#\u00107\u001a\u0004\b9\u0010!R\u001a\u0010\u000b\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b:\u00107\u001a\u0004\b;\u0010!R\u001a\u0010\r\u001a\u00020\f8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b<\u0010=\u001a\u0004\b>\u0010?R\u001a\u0010\u000f\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\b@\u0010A\u001a\u0004\bB\u0010(R\"\u0010\u0011\u001a\u00020\u00108\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bC\u0010D\u001a\u0004\bE\u0010F\"\u0004\bG\u0010HR\"\u0010\u0012\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bI\u00107\u001a\u0004\bJ\u0010!\"\u0004\bK\u0010LR\"\u0010\u0013\u001a\u00020\b8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bM\u00107\u001a\u0004\bN\u0010!\"\u0004\bO\u0010LR\"\u0010\u0014\u001a\u00020\u000e8\u0006@\u0006X\u0087\u000e¢\u0006\u0012\n\u0004\bP\u0010A\u001a\u0004\bQ\u0010(\"\u0004\bR\u0010SR\u001a\u0010\u0015\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bT\u0010A\u001a\u0004\bU\u0010(R\u001a\u0010\u0016\u001a\u00020\b8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bV\u00107\u001a\u0004\bW\u0010!R\u001a\u0010\u0017\u001a\u00020\u000e8\u0006X\u0087\u0004¢\u0006\f\n\u0004\bX\u0010A\u001a\u0004\bY\u0010(R \u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00020\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\bZ\u0010[\u001a\u0004\b\\\u0010]R \u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u00188\u0006X\u0087\u0004¢\u0006\f\n\u0004\b^\u0010[\u001a\u0004\b_\u0010]R\u0011\u0010a\u001a\u00020*8F¢\u0006\u0006\u001a\u0004\b6\u0010`R\u0011\u0010b\u001a\u00020*8F¢\u0006\u0006\u001a\u0004\b2\u0010`¨\u0006c"}, m122960d2 = {"Lx8/u$c;", "", "", "id", "Landroidx/work/g0$c;", "state", "Landroidx/work/g;", "output", "", "initialDelay", "intervalDuration", "flexDuration", "Landroidx/work/e;", "constraints", "", "runAttemptCount", "Landroidx/work/a;", "backoffPolicy", "backoffDelayDuration", "lastEnqueueTime", "periodCount", "generation", "nextScheduleTimeOverride", "stopReason", "", C20314k.a.f69535g, "progress", "<init>", "(Ljava/lang/String;Landroidx/work/g0$c;Landroidx/work/g;JJJLandroidx/work/e;ILandroidx/work/a;JJIIJILjava/util/List;Ljava/util/List;)V", "Landroidx/work/g0$b;", "b", "()Landroidx/work/g0$b;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()J", "Landroidx/work/g0;", "e", "()Landroidx/work/g0;", "toString", "()Ljava/lang/String;", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", "Ljava/lang/String;", "getId", "Landroidx/work/g0$c;", "getState", "()Landroidx/work/g0$c;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "Landroidx/work/g;", "getOutput", "()Landroidx/work/g;", "d", "J", "getInitialDelay", "getIntervalDuration", PhoneLaunchActivity.TAG, "getFlexDuration", "g", "Landroidx/work/e;", "getConstraints", "()Landroidx/work/e;", "h", "I", "getRunAttemptCount", "i", "Landroidx/work/a;", "getBackoffPolicy", "()Landroidx/work/a;", "setBackoffPolicy", "(Landroidx/work/a;)V", "j", "getBackoffDelayDuration", "setBackoffDelayDuration", "(J)V", "k", "getLastEnqueueTime", "setLastEnqueueTime", "l", "getPeriodCount", "setPeriodCount", "(I)V", "m", "getGeneration", "n", "getNextScheduleTimeOverride", "o", "getStopReason", "p", "Ljava/util/List;", "getTags", "()Ljava/util/List;", "q", "getProgress", "()Z", "isPeriodic", "isBackedOff", "work-runtime_release"}, m122961k = 1, m122962mv = {1, 8, 0}, m122964xi = 48)
    /* renamed from: x8.u$c, reason: from toString */
    public static final /* data */ class WorkInfoPojo {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String id;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final C4903g0.c state;

        /* renamed from: c, reason: from kotlin metadata and from toString */
        @NotNull
        public final C4902g output;

        /* renamed from: d, reason: from kotlin metadata and from toString */
        public final long initialDelay;

        /* renamed from: e, reason: from kotlin metadata and from toString */
        public final long intervalDuration;

        /* renamed from: f, reason: from kotlin metadata and from toString */
        public final long flexDuration;

        /* renamed from: g, reason: from kotlin metadata and from toString */
        @NotNull
        public final C4898e constraints;

        /* renamed from: h, reason: from kotlin metadata and from toString */
        public final int runAttemptCount;

        /* renamed from: i, reason: from kotlin metadata and from toString */
        @NotNull
        public EnumC4890a backoffPolicy;

        /* renamed from: j, reason: from kotlin metadata and from toString */
        public long backoffDelayDuration;

        /* renamed from: k, reason: from kotlin metadata and from toString */
        public long lastEnqueueTime;

        /* renamed from: l, reason: from kotlin metadata and from toString */
        public int periodCount;

        /* renamed from: m, reason: from kotlin metadata and from toString */
        public final int generation;

        /* renamed from: n, reason: from kotlin metadata and from toString */
        public final long nextScheduleTimeOverride;

        /* renamed from: o, reason: from kotlin metadata and from toString */
        public final int stopReason;

        /* renamed from: p, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<String> tags;

        /* renamed from: q, reason: from kotlin metadata and from toString */
        @NotNull
        public final List<C4902g> progress;

        public WorkInfoPojo(@NotNull String id4, @NotNull C4903g0.c state, @NotNull C4902g output, long j14, long j15, long j16, @NotNull C4898e constraints, int i14, @NotNull EnumC4890a backoffPolicy, long j17, long j18, int i15, int i16, long j19, int i17, @NotNull List<String> tags, @NotNull List<C4902g> progress) {
            Intrinsics.checkNotNullParameter(id4, "id");
            Intrinsics.checkNotNullParameter(state, "state");
            Intrinsics.checkNotNullParameter(output, "output");
            Intrinsics.checkNotNullParameter(constraints, "constraints");
            Intrinsics.checkNotNullParameter(backoffPolicy, "backoffPolicy");
            Intrinsics.checkNotNullParameter(tags, "tags");
            Intrinsics.checkNotNullParameter(progress, "progress");
            this.id = id4;
            this.state = state;
            this.output = output;
            this.initialDelay = j14;
            this.intervalDuration = j15;
            this.flexDuration = j16;
            this.constraints = constraints;
            this.runAttemptCount = i14;
            this.backoffPolicy = backoffPolicy;
            this.backoffDelayDuration = j17;
            this.lastEnqueueTime = j18;
            this.periodCount = i15;
            this.generation = i16;
            this.nextScheduleTimeOverride = j19;
            this.stopReason = i17;
            this.tags = tags;
            this.progress = progress;
        }

        /* renamed from: a */
        public final long m259156a() {
            if (this.state == C4903g0.c.ENQUEUED) {
                return C81815u.INSTANCE.m259155a(m259158c(), this.runAttemptCount, this.backoffPolicy, this.backoffDelayDuration, this.lastEnqueueTime, this.periodCount, m259159d(), this.initialDelay, this.flexDuration, this.intervalDuration, this.nextScheduleTimeOverride);
            }
            return Long.MAX_VALUE;
        }

        /* renamed from: b */
        public final C4903g0.b m259157b() {
            long j14 = this.intervalDuration;
            if (j14 != 0) {
                return new C4903g0.b(j14, this.flexDuration);
            }
            return null;
        }

        /* renamed from: c */
        public final boolean m259158c() {
            return this.state == C4903g0.c.ENQUEUED && this.runAttemptCount > 0;
        }

        /* renamed from: d */
        public final boolean m259159d() {
            return this.intervalDuration != 0;
        }

        @NotNull
        /* renamed from: e */
        public final C4903g0 m259160e() {
            C4902g progress = !this.progress.isEmpty() ? this.progress.get(0) : C4902g.f26861c;
            UUID uuidFromString = UUID.fromString(this.id);
            Intrinsics.checkNotNullExpressionValue(uuidFromString, "fromString(id)");
            C4903g0.c cVar = this.state;
            HashSet hashSet = new HashSet(this.tags);
            C4902g c4902g = this.output;
            Intrinsics.checkNotNullExpressionValue(progress, "progress");
            return new C4903g0(uuidFromString, cVar, hashSet, c4902g, progress, this.runAttemptCount, this.generation, this.constraints, this.initialDelay, m259157b(), m259156a(), this.stopReason);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof WorkInfoPojo)) {
                return false;
            }
            WorkInfoPojo workInfoPojo = (WorkInfoPojo) other;
            return Intrinsics.m123810e(this.id, workInfoPojo.id) && this.state == workInfoPojo.state && Intrinsics.m123810e(this.output, workInfoPojo.output) && this.initialDelay == workInfoPojo.initialDelay && this.intervalDuration == workInfoPojo.intervalDuration && this.flexDuration == workInfoPojo.flexDuration && Intrinsics.m123810e(this.constraints, workInfoPojo.constraints) && this.runAttemptCount == workInfoPojo.runAttemptCount && this.backoffPolicy == workInfoPojo.backoffPolicy && this.backoffDelayDuration == workInfoPojo.backoffDelayDuration && this.lastEnqueueTime == workInfoPojo.lastEnqueueTime && this.periodCount == workInfoPojo.periodCount && this.generation == workInfoPojo.generation && this.nextScheduleTimeOverride == workInfoPojo.nextScheduleTimeOverride && this.stopReason == workInfoPojo.stopReason && Intrinsics.m123810e(this.tags, workInfoPojo.tags) && Intrinsics.m123810e(this.progress, workInfoPojo.progress);
        }

        public int hashCode() {
            return (((((((((((((((((((((((((((((((this.id.hashCode() * 31) + this.state.hashCode()) * 31) + this.output.hashCode()) * 31) + Long.hashCode(this.initialDelay)) * 31) + Long.hashCode(this.intervalDuration)) * 31) + Long.hashCode(this.flexDuration)) * 31) + this.constraints.hashCode()) * 31) + Integer.hashCode(this.runAttemptCount)) * 31) + this.backoffPolicy.hashCode()) * 31) + Long.hashCode(this.backoffDelayDuration)) * 31) + Long.hashCode(this.lastEnqueueTime)) * 31) + Integer.hashCode(this.periodCount)) * 31) + Integer.hashCode(this.generation)) * 31) + Long.hashCode(this.nextScheduleTimeOverride)) * 31) + Integer.hashCode(this.stopReason)) * 31) + this.tags.hashCode()) * 31) + this.progress.hashCode();
        }

        @NotNull
        public String toString() {
            return "WorkInfoPojo(id=" + this.id + ", state=" + this.state + ", output=" + this.output + ", initialDelay=" + this.initialDelay + ", intervalDuration=" + this.intervalDuration + ", flexDuration=" + this.flexDuration + ", constraints=" + this.constraints + ", runAttemptCount=" + this.runAttemptCount + ", backoffPolicy=" + this.backoffPolicy + ", backoffDelayDuration=" + this.backoffDelayDuration + ", lastEnqueueTime=" + this.lastEnqueueTime + ", periodCount=" + this.periodCount + ", generation=" + this.generation + ", nextScheduleTimeOverride=" + this.nextScheduleTimeOverride + ", stopReason=" + this.stopReason + ", tags=" + this.tags + ", progress=" + this.progress + ')';
        }
    }

    static {
        String strM23600i = AbstractC4957v.m23600i("WorkSpec");
        Intrinsics.checkNotNullExpressionValue(strM23600i, "tagWithPrefix(\"WorkSpec\")");
        f338295y = strM23600i;
        f338296z = new InterfaceC53405a() { // from class: x8.t
            @Override // p434n.InterfaceC53405a
            public final Object apply(Object obj) {
                return C81815u.m259138b((List) obj);
            }
        };
    }

    public C81815u(@NotNull String id4, @NotNull C4903g0.c state, @NotNull String workerClassName, @NotNull String inputMergerClassName, @NotNull C4902g input, @NotNull C4902g output, long j14, long j15, long j16, @NotNull C4898e constraints, int i14, @NotNull EnumC4890a backoffPolicy, long j17, long j18, long j19, long j24, boolean z14, @NotNull EnumC4891a0 outOfQuotaPolicy, int i15, int i16, long j25, int i17, int i18) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(workerClassName, "workerClassName");
        Intrinsics.checkNotNullParameter(inputMergerClassName, "inputMergerClassName");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(constraints, "constraints");
        Intrinsics.checkNotNullParameter(backoffPolicy, "backoffPolicy");
        Intrinsics.checkNotNullParameter(outOfQuotaPolicy, "outOfQuotaPolicy");
        this.id = id4;
        this.state = state;
        this.workerClassName = workerClassName;
        this.inputMergerClassName = inputMergerClassName;
        this.input = input;
        this.output = output;
        this.initialDelay = j14;
        this.intervalDuration = j15;
        this.flexDuration = j16;
        this.constraints = constraints;
        this.runAttemptCount = i14;
        this.backoffPolicy = backoffPolicy;
        this.backoffDelayDuration = j17;
        this.lastEnqueueTime = j18;
        this.minimumRetentionDuration = j19;
        this.scheduleRequestedAt = j24;
        this.expedited = z14;
        this.outOfQuotaPolicy = outOfQuotaPolicy;
        this.periodCount = i15;
        this.generation = i16;
        this.nextScheduleTimeOverride = j25;
        this.nextScheduleTimeOverrideGeneration = i17;
        this.stopReason = i18;
    }

    /* renamed from: b */
    public static final List m259138b(List list) {
        if (list == null) {
            return null;
        }
        List list2 = list;
        ArrayList arrayList = new ArrayList(C41064g.m123540y(list2, 10));
        Iterator it = list2.iterator();
        while (it.hasNext()) {
            arrayList.add(((WorkInfoPojo) it.next()).m259160e());
        }
        return arrayList;
    }

    /* renamed from: e */
    public static /* synthetic */ C81815u m259139e(C81815u c81815u, String str, C4903g0.c cVar, String str2, String str3, C4902g c4902g, C4902g c4902g2, long j14, long j15, long j16, C4898e c4898e, int i14, EnumC4890a enumC4890a, long j17, long j18, long j19, long j24, boolean z14, EnumC4891a0 enumC4891a0, int i15, int i16, long j25, int i17, int i18, int i19, Object obj) {
        String str4 = (i19 & 1) != 0 ? c81815u.id : str;
        C4903g0.c cVar2 = (i19 & 2) != 0 ? c81815u.state : cVar;
        String str5 = (i19 & 4) != 0 ? c81815u.workerClassName : str2;
        String str6 = (i19 & 8) != 0 ? c81815u.inputMergerClassName : str3;
        C4902g c4902g3 = (i19 & 16) != 0 ? c81815u.input : c4902g;
        C4902g c4902g4 = (i19 & 32) != 0 ? c81815u.output : c4902g2;
        long j26 = (i19 & 64) != 0 ? c81815u.initialDelay : j14;
        long j27 = (i19 & 128) != 0 ? c81815u.intervalDuration : j15;
        long j28 = (i19 & 256) != 0 ? c81815u.flexDuration : j16;
        C4898e c4898e2 = (i19 & 512) != 0 ? c81815u.constraints : c4898e;
        int i24 = (i19 & 1024) != 0 ? c81815u.runAttemptCount : i14;
        String str7 = str4;
        EnumC4890a enumC4890a2 = (i19 & 2048) != 0 ? c81815u.backoffPolicy : enumC4890a;
        C4903g0.c cVar3 = cVar2;
        long j29 = (i19 & 4096) != 0 ? c81815u.backoffDelayDuration : j17;
        long j34 = (i19 & Segment.SIZE) != 0 ? c81815u.lastEnqueueTime : j18;
        long j35 = (i19 & Http2.INITIAL_MAX_FRAME_SIZE) != 0 ? c81815u.minimumRetentionDuration : j19;
        long j36 = (i19 & 32768) != 0 ? c81815u.scheduleRequestedAt : j24;
        return c81815u.m259141d(str7, cVar3, str5, str6, c4902g3, c4902g4, j26, j27, j28, c4898e2, i24, enumC4890a2, j29, j34, j35, j36, (i19 & 65536) != 0 ? c81815u.expedited : z14, (i19 & 131072) != 0 ? c81815u.outOfQuotaPolicy : enumC4891a0, (i19 & 262144) != 0 ? c81815u.periodCount : i15, (i19 & 524288) != 0 ? c81815u.generation : i16, (i19 & Constants.DEFAULT_MAX_CACHE_SIZE) != 0 ? c81815u.nextScheduleTimeOverride : j25, (i19 & 2097152) != 0 ? c81815u.nextScheduleTimeOverrideGeneration : i17, (i19 & 4194304) != 0 ? c81815u.stopReason : i18);
    }

    /* renamed from: c */
    public final long m259140c() {
        return INSTANCE.m259155a(m259148l(), this.runAttemptCount, this.backoffPolicy, this.backoffDelayDuration, this.lastEnqueueTime, this.periodCount, m259149m(), this.initialDelay, this.flexDuration, this.intervalDuration, this.nextScheduleTimeOverride);
    }

    @NotNull
    /* renamed from: d */
    public final C81815u m259141d(@NotNull String id4, @NotNull C4903g0.c state, @NotNull String workerClassName, @NotNull String inputMergerClassName, @NotNull C4902g input, @NotNull C4902g output, long initialDelay, long intervalDuration, long flexDuration, @NotNull C4898e constraints, int runAttemptCount, @NotNull EnumC4890a backoffPolicy, long backoffDelayDuration, long lastEnqueueTime, long minimumRetentionDuration, long scheduleRequestedAt, boolean expedited, @NotNull EnumC4891a0 outOfQuotaPolicy, int periodCount, int generation, long nextScheduleTimeOverride, int nextScheduleTimeOverrideGeneration, int stopReason) {
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(state, "state");
        Intrinsics.checkNotNullParameter(workerClassName, "workerClassName");
        Intrinsics.checkNotNullParameter(inputMergerClassName, "inputMergerClassName");
        Intrinsics.checkNotNullParameter(input, "input");
        Intrinsics.checkNotNullParameter(output, "output");
        Intrinsics.checkNotNullParameter(constraints, "constraints");
        Intrinsics.checkNotNullParameter(backoffPolicy, "backoffPolicy");
        Intrinsics.checkNotNullParameter(outOfQuotaPolicy, "outOfQuotaPolicy");
        return new C81815u(id4, state, workerClassName, inputMergerClassName, input, output, initialDelay, intervalDuration, flexDuration, constraints, runAttemptCount, backoffPolicy, backoffDelayDuration, lastEnqueueTime, minimumRetentionDuration, scheduleRequestedAt, expedited, outOfQuotaPolicy, periodCount, generation, nextScheduleTimeOverride, nextScheduleTimeOverrideGeneration, stopReason);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof C81815u)) {
            return false;
        }
        C81815u c81815u = (C81815u) other;
        return Intrinsics.m123810e(this.id, c81815u.id) && this.state == c81815u.state && Intrinsics.m123810e(this.workerClassName, c81815u.workerClassName) && Intrinsics.m123810e(this.inputMergerClassName, c81815u.inputMergerClassName) && Intrinsics.m123810e(this.input, c81815u.input) && Intrinsics.m123810e(this.output, c81815u.output) && this.initialDelay == c81815u.initialDelay && this.intervalDuration == c81815u.intervalDuration && this.flexDuration == c81815u.flexDuration && Intrinsics.m123810e(this.constraints, c81815u.constraints) && this.runAttemptCount == c81815u.runAttemptCount && this.backoffPolicy == c81815u.backoffPolicy && this.backoffDelayDuration == c81815u.backoffDelayDuration && this.lastEnqueueTime == c81815u.lastEnqueueTime && this.minimumRetentionDuration == c81815u.minimumRetentionDuration && this.scheduleRequestedAt == c81815u.scheduleRequestedAt && this.expedited == c81815u.expedited && this.outOfQuotaPolicy == c81815u.outOfQuotaPolicy && this.periodCount == c81815u.periodCount && this.generation == c81815u.generation && this.nextScheduleTimeOverride == c81815u.nextScheduleTimeOverride && this.nextScheduleTimeOverrideGeneration == c81815u.nextScheduleTimeOverrideGeneration && this.stopReason == c81815u.stopReason;
    }

    /* renamed from: f, reason: from getter */
    public final int getGeneration() {
        return this.generation;
    }

    /* renamed from: g, reason: from getter */
    public final long getNextScheduleTimeOverride() {
        return this.nextScheduleTimeOverride;
    }

    /* renamed from: h, reason: from getter */
    public final int getNextScheduleTimeOverrideGeneration() {
        return this.nextScheduleTimeOverrideGeneration;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = ((((((((((((((((((((((((((((((this.id.hashCode() * 31) + this.state.hashCode()) * 31) + this.workerClassName.hashCode()) * 31) + this.inputMergerClassName.hashCode()) * 31) + this.input.hashCode()) * 31) + this.output.hashCode()) * 31) + Long.hashCode(this.initialDelay)) * 31) + Long.hashCode(this.intervalDuration)) * 31) + Long.hashCode(this.flexDuration)) * 31) + this.constraints.hashCode()) * 31) + Integer.hashCode(this.runAttemptCount)) * 31) + this.backoffPolicy.hashCode()) * 31) + Long.hashCode(this.backoffDelayDuration)) * 31) + Long.hashCode(this.lastEnqueueTime)) * 31) + Long.hashCode(this.minimumRetentionDuration)) * 31) + Long.hashCode(this.scheduleRequestedAt)) * 31;
        boolean z14 = this.expedited;
        int i14 = z14;
        if (z14 != 0) {
            i14 = 1;
        }
        return ((((((((((((iHashCode + i14) * 31) + this.outOfQuotaPolicy.hashCode()) * 31) + Integer.hashCode(this.periodCount)) * 31) + Integer.hashCode(this.generation)) * 31) + Long.hashCode(this.nextScheduleTimeOverride)) * 31) + Integer.hashCode(this.nextScheduleTimeOverrideGeneration)) * 31) + Integer.hashCode(this.stopReason);
    }

    /* renamed from: i, reason: from getter */
    public final int getPeriodCount() {
        return this.periodCount;
    }

    /* renamed from: j, reason: from getter */
    public final int getStopReason() {
        return this.stopReason;
    }

    /* renamed from: k */
    public final boolean m259147k() {
        return !Intrinsics.m123810e(C4898e.f26840j, this.constraints);
    }

    /* renamed from: l */
    public final boolean m259148l() {
        return this.state == C4903g0.c.ENQUEUED && this.runAttemptCount > 0;
    }

    /* renamed from: m */
    public final boolean m259149m() {
        return this.intervalDuration != 0;
    }

    /* renamed from: n */
    public final void m259150n(long backoffDelayDuration) {
        if (backoffDelayDuration > 18000000) {
            AbstractC4957v.m23598e().mo23608k(f338295y, "Backoff delay duration exceeds maximum value");
        }
        if (backoffDelayDuration < ConfigurationKt.DEFAULT_LOG_DISPATCH_DELAY) {
            AbstractC4957v.m23598e().mo23608k(f338295y, "Backoff delay duration less than minimum value");
        }
        this.backoffDelayDuration = C41123b.m123981s(backoffDelayDuration, ConfigurationKt.DEFAULT_LOG_DISPATCH_DELAY, 18000000L);
    }

    /* renamed from: o */
    public final void m259151o(long j14) {
        this.nextScheduleTimeOverride = j14;
    }

    /* renamed from: p */
    public final void m259152p(int i14) {
        this.nextScheduleTimeOverrideGeneration = i14;
    }

    /* renamed from: q */
    public final void m259153q(long intervalDuration) {
        if (intervalDuration < 900000) {
            AbstractC4957v.m23598e().mo23608k(f338295y, "Interval duration lesser than minimum allowed value; Changed to 900000");
        }
        m259154r(C41123b.m123970h(intervalDuration, 900000L), C41123b.m123970h(intervalDuration, 900000L));
    }

    /* renamed from: r */
    public final void m259154r(long intervalDuration, long flexDuration) {
        if (intervalDuration < 900000) {
            AbstractC4957v.m23598e().mo23608k(f338295y, "Interval duration lesser than minimum allowed value; Changed to 900000");
        }
        this.intervalDuration = C41123b.m123970h(intervalDuration, 900000L);
        if (flexDuration < 300000) {
            AbstractC4957v.m23598e().mo23608k(f338295y, "Flex duration lesser than minimum allowed value; Changed to 300000");
        }
        if (flexDuration > this.intervalDuration) {
            AbstractC4957v.m23598e().mo23608k(f338295y, "Flex duration greater than interval duration; Changed to " + intervalDuration);
        }
        this.flexDuration = C41123b.m123981s(flexDuration, 300000L, this.intervalDuration);
    }

    @NotNull
    public String toString() {
        return "{WorkSpec: " + this.id + '}';
    }

    /* JADX WARN: Illegal instructions before constructor call */
    public /* synthetic */ C81815u(String str, C4903g0.c cVar, String str2, String str3, C4902g c4902g, C4902g c4902g2, long j14, long j15, long j16, C4898e c4898e, int i14, EnumC4890a enumC4890a, long j17, long j18, long j19, long j24, boolean z14, EnumC4891a0 enumC4891a0, int i15, int i16, long j25, int i17, int i18, int i19, DefaultConstructorMarker defaultConstructorMarker) {
        String str4;
        C4902g c4902g3;
        C4902g c4902g4;
        C4903g0.c cVar2 = (i19 & 2) != 0 ? C4903g0.c.ENQUEUED : cVar;
        if ((i19 & 8) != 0) {
            String name = OverwritingInputMerger.class.getName();
            Intrinsics.checkNotNullExpressionValue(name, "OverwritingInputMerger::class.java.name");
            str4 = name;
        } else {
            str4 = str3;
        }
        if ((i19 & 16) != 0) {
            C4902g EMPTY = C4902g.f26861c;
            Intrinsics.checkNotNullExpressionValue(EMPTY, "EMPTY");
            c4902g3 = EMPTY;
        } else {
            c4902g3 = c4902g;
        }
        if ((i19 & 32) != 0) {
            C4902g EMPTY2 = C4902g.f26861c;
            Intrinsics.checkNotNullExpressionValue(EMPTY2, "EMPTY");
            c4902g4 = EMPTY2;
        } else {
            c4902g4 = c4902g2;
        }
        this(str, cVar2, str2, str4, c4902g3, c4902g4, (i19 & 64) != 0 ? 0L : j14, (i19 & 128) != 0 ? 0L : j15, (i19 & 256) != 0 ? 0L : j16, (i19 & 512) != 0 ? C4898e.f26840j : c4898e, (i19 & 1024) != 0 ? 0 : i14, (i19 & 2048) != 0 ? EnumC4890a.EXPONENTIAL : enumC4890a, (i19 & 4096) != 0 ? 30000L : j17, (i19 & Segment.SIZE) != 0 ? -1L : j18, (i19 & Http2.INITIAL_MAX_FRAME_SIZE) == 0 ? j19 : 0L, (32768 & i19) != 0 ? -1L : j24, (65536 & i19) != 0 ? false : z14, (131072 & i19) != 0 ? EnumC4891a0.RUN_AS_NON_EXPEDITED_WORK_REQUEST : enumC4891a0, (262144 & i19) != 0 ? 0 : i15, (524288 & i19) != 0 ? 0 : i16, (1048576 & i19) != 0 ? Long.MAX_VALUE : j25, (2097152 & i19) != 0 ? 0 : i17, (i19 & 4194304) != 0 ? -256 : i18);
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C81815u(@NotNull String id4, @NotNull String workerClassName_) {
        this(id4, null, workerClassName_, null, null, null, 0L, 0L, 0L, null, 0, null, 0L, 0L, 0L, 0L, false, null, 0, 0, 0L, 0, 0, 8388602, null);
        Intrinsics.checkNotNullParameter(id4, "id");
        Intrinsics.checkNotNullParameter(workerClassName_, "workerClassName_");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public C81815u(@NotNull String newId, @NotNull C81815u other) {
        this(newId, other.state, other.workerClassName, other.inputMergerClassName, new C4902g(other.input), new C4902g(other.output), other.initialDelay, other.intervalDuration, other.flexDuration, new C4898e(other.constraints), other.runAttemptCount, other.backoffPolicy, other.backoffDelayDuration, other.lastEnqueueTime, other.minimumRetentionDuration, other.scheduleRequestedAt, other.expedited, other.outOfQuotaPolicy, other.periodCount, 0, other.nextScheduleTimeOverride, other.nextScheduleTimeOverrideGeneration, other.stopReason, 524288, null);
        Intrinsics.checkNotNullParameter(newId, "newId");
        Intrinsics.checkNotNullParameter(other, "other");
    }
}
