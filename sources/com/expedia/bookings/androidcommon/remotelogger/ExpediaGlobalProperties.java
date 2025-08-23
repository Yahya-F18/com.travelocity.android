package com.expedia.bookings.androidcommon.remotelogger;

import com.expedia.android.foundation.remotelogger.model.GlobalProperties;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.C41077t;
import kotlin.collections.C41081x;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ExpediaGlobalProperties.kt */
@Metadata(m122959d1 = {"\u0000<\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\b\u0087\b\u0018\u00002\u00020\u0001:\u0003!\"#B9\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\b\b\u0002\u0010\t\u001a\u00020\n¢\u0006\u0004\b\u000b\u0010\fJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003HÆ\u0003J\u000b\u0010\u0016\u001a\u0004\u0018\u00010\u0005HÆ\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\u0007HÆ\u0003J\t\u0010\u0018\u001a\u00020\nHÆ\u0003J;\u0010\u0019\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\b\b\u0002\u0010\t\u001a\u00020\nHÆ\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dHÖ\u0003J\t\u0010\u001e\u001a\u00020\u001fHÖ\u0001J\t\u0010 \u001a\u00020\u0003HÖ\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007¢\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\t\u001a\u00020\n¢\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014¨\u0006$"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/remotelogger/ExpediaGlobalProperties;", "Lcom/expedia/android/foundation/remotelogger/model/GlobalProperties;", "duaId", "", "pos", "Lcom/expedia/bookings/androidcommon/remotelogger/ExpediaGlobalProperties$Pos;", "runningExperiments", "", "Lcom/expedia/bookings/androidcommon/remotelogger/ExpediaGlobalProperties$Experiment;", "experiments", "Lcom/expedia/bookings/androidcommon/remotelogger/ExpediaGlobalProperties$Experiments;", "<init>", "(Ljava/lang/String;Lcom/expedia/bookings/androidcommon/remotelogger/ExpediaGlobalProperties$Pos;Ljava/util/Set;Lcom/expedia/bookings/androidcommon/remotelogger/ExpediaGlobalProperties$Experiments;)V", "getDuaId", "()Ljava/lang/String;", "getPos", "()Lcom/expedia/bookings/androidcommon/remotelogger/ExpediaGlobalProperties$Pos;", "getRunningExperiments", "()Ljava/util/Set;", "getExperiments", "()Lcom/expedia/bookings/androidcommon/remotelogger/ExpediaGlobalProperties$Experiments;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "Experiment", "Experiments", "Pos", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class ExpediaGlobalProperties extends GlobalProperties {
    public static final int $stable = 8;
    private final String duaId;

    @NotNull
    private final Experiments experiments;
    private final Pos pos;

    @NotNull
    private final Set<Experiment> runningExperiments;

    /* compiled from: ExpediaGlobalProperties.kt */
    @Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0087\b\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u001f\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006¢\u0006\u0004\b\u0007\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003HÆ\u0003J\t\u0010\u000f\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0010\u001a\u00020\u0006HÆ\u0003J'\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0015\u001a\u00020\u0006HÖ\u0001J\t\u0010\u0016\u001a\u00020\u0017HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\nR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\r¨\u0006\u0019"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/remotelogger/ExpediaGlobalProperties$Experiment;", "", "id", "", "instanceId", "bucket", "", "<init>", "(JJI)V", "getId", "()J", "getInstanceId", "getBucket", "()I", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "", "Companion", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Experiment {
        public static final int $stable = 0;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);
        private final int bucket;
        private final long id;
        private final long instanceId;

        /* compiled from: ExpediaGlobalProperties.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/remotelogger/ExpediaGlobalProperties$Experiment$Companion;", "", "<init>", "()V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }
        }

        public Experiment(long j14, long j15, int i14) {
            this.id = j14;
            this.instanceId = j15;
            this.bucket = i14;
        }

        public static /* synthetic */ Experiment copy$default(Experiment experiment, long j14, long j15, int i14, int i15, Object obj) {
            if ((i15 & 1) != 0) {
                j14 = experiment.id;
            }
            long j16 = j14;
            if ((i15 & 2) != 0) {
                j15 = experiment.instanceId;
            }
            long j17 = j15;
            if ((i15 & 4) != 0) {
                i14 = experiment.bucket;
            }
            return experiment.copy(j16, j17, i14);
        }

        /* renamed from: component1, reason: from getter */
        public final long getId() {
            return this.id;
        }

        /* renamed from: component2, reason: from getter */
        public final long getInstanceId() {
            return this.instanceId;
        }

        /* renamed from: component3, reason: from getter */
        public final int getBucket() {
            return this.bucket;
        }

        @NotNull
        public final Experiment copy(long id4, long instanceId, int bucket) {
            return new Experiment(id4, instanceId, bucket);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Experiment)) {
                return false;
            }
            Experiment experiment = (Experiment) other;
            return this.id == experiment.id && this.instanceId == experiment.instanceId && this.bucket == experiment.bucket;
        }

        public final int getBucket() {
            return this.bucket;
        }

        public final long getId() {
            return this.id;
        }

        public final long getInstanceId() {
            return this.instanceId;
        }

        public int hashCode() {
            return (((Long.hashCode(this.id) * 31) + Long.hashCode(this.instanceId)) * 31) + Integer.hashCode(this.bucket);
        }

        @NotNull
        public String toString() {
            return "Experiment(id=" + this.id + ", instanceId=" + this.instanceId + ", bucket=" + this.bucket + ")";
        }
    }

    /* compiled from: ExpediaGlobalProperties.kt */
    @Metadata(m122959d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087\b\u0018\u0000 \u00142\u00020\u0001:\u0002\u0013\u0014B\u001d\u0012\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\u0004\b\u0006\u0010\u0007J\u0015\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0003J\u001f\u0010\u000b\u001a\u00020\u00002\u0014\b\u0002\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003HÆ\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u000f\u001a\u00020\u0010HÖ\u0001J\t\u0010\u0011\u001a\u00020\u0012HÖ\u0001R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/remotelogger/ExpediaGlobalProperties$Experiments;", "", "running", "", "", "Lcom/expedia/bookings/androidcommon/remotelogger/ExpediaGlobalProperties$Experiments$EvaluationResult;", "<init>", "(Ljava/util/Map;)V", "getRunning", "()Ljava/util/Map;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "EvaluationResult", "Companion", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Experiments {

        @NotNull
        private final Map<Long, EvaluationResult> running;

        /* renamed from: Companion, reason: from kotlin metadata */
        @NotNull
        public static final Companion INSTANCE = new Companion(null);
        public static final int $stable = 8;

        /* compiled from: ExpediaGlobalProperties.kt */
        @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003¨\u0006\u0004"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/remotelogger/ExpediaGlobalProperties$Experiments$Companion;", "", "<init>", "()V", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final class Companion {
            public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
                this();
            }

            private Companion() {
            }
        }

        /* compiled from: ExpediaGlobalProperties.kt */
        @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\n\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005¢\u0006\u0004\b\u0006\u0010\u0007J\t\u0010\f\u001a\u00020\u0003HÆ\u0003J\t\u0010\r\u001a\u00020\u0005HÆ\u0003J\u001d\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005HÆ\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0012\u001a\u00020\u0005HÖ\u0001J\t\u0010\u0013\u001a\u00020\u0014HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0004\u001a\u00020\u0005¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b¨\u0006\u0015"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/remotelogger/ExpediaGlobalProperties$Experiments$EvaluationResult;", "", "instanceId", "", "bucket", "", "<init>", "(JI)V", "getInstanceId", "()J", "getBucket", "()I", "component1", "component2", "copy", "equals", "", "other", "hashCode", "toString", "", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
        public static final /* data */ class EvaluationResult {
            public static final int $stable = 0;
            private final int bucket;
            private final long instanceId;

            public EvaluationResult(long j14, int i14) {
                this.instanceId = j14;
                this.bucket = i14;
            }

            public static /* synthetic */ EvaluationResult copy$default(EvaluationResult evaluationResult, long j14, int i14, int i15, Object obj) {
                if ((i15 & 1) != 0) {
                    j14 = evaluationResult.instanceId;
                }
                if ((i15 & 2) != 0) {
                    i14 = evaluationResult.bucket;
                }
                return evaluationResult.copy(j14, i14);
            }

            /* renamed from: component1, reason: from getter */
            public final long getInstanceId() {
                return this.instanceId;
            }

            /* renamed from: component2, reason: from getter */
            public final int getBucket() {
                return this.bucket;
            }

            @NotNull
            public final EvaluationResult copy(long instanceId, int bucket) {
                return new EvaluationResult(instanceId, bucket);
            }

            public boolean equals(Object other) {
                if (this == other) {
                    return true;
                }
                if (!(other instanceof EvaluationResult)) {
                    return false;
                }
                EvaluationResult evaluationResult = (EvaluationResult) other;
                return this.instanceId == evaluationResult.instanceId && this.bucket == evaluationResult.bucket;
            }

            public final int getBucket() {
                return this.bucket;
            }

            public final long getInstanceId() {
                return this.instanceId;
            }

            public int hashCode() {
                return (Long.hashCode(this.instanceId) * 31) + Integer.hashCode(this.bucket);
            }

            @NotNull
            public String toString() {
                return "EvaluationResult(instanceId=" + this.instanceId + ", bucket=" + this.bucket + ")";
            }
        }

        /* JADX WARN: Multi-variable type inference failed */
        public Experiments() {
            this(null, 1, 0 == true ? 1 : 0);
        }

        /* JADX WARN: Multi-variable type inference failed */
        public static /* synthetic */ Experiments copy$default(Experiments experiments, Map map, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                map = experiments.running;
            }
            return experiments.copy(map);
        }

        @NotNull
        public final Map<Long, EvaluationResult> component1() {
            return this.running;
        }

        @NotNull
        public final Experiments copy(@NotNull Map<Long, EvaluationResult> running) {
            Intrinsics.checkNotNullParameter(running, "running");
            return new Experiments(running);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            return (other instanceof Experiments) && Intrinsics.m123810e(this.running, ((Experiments) other).running);
        }

        @NotNull
        public final Map<Long, EvaluationResult> getRunning() {
            return this.running;
        }

        public int hashCode() {
            return this.running.hashCode();
        }

        @NotNull
        public String toString() {
            return "Experiments(running=" + this.running + ")";
        }

        public Experiments(@NotNull Map<Long, EvaluationResult> running) {
            Intrinsics.checkNotNullParameter(running, "running");
            this.running = running;
        }

        public /* synthetic */ Experiments(Map map, int i14, DefaultConstructorMarker defaultConstructorMarker) {
            this((i14 & 1) != 0 ? C41077t.m123590j() : map);
        }
    }

    /* compiled from: ExpediaGlobalProperties.kt */
    @Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0011\u001a\u00020\u0003HÆ\u0003J\t\u0010\u0012\u001a\u00020\u0006HÆ\u0003J\t\u0010\u0013\u001a\u00020\u0006HÆ\u0003J1\u0010\u0014\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\u0006HÆ\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u0010\u0018\u001a\u00020\u0003HÖ\u0001J\t\u0010\u0019\u001a\u00020\u0006HÖ\u0001R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000e¨\u0006\u001a"}, m122960d2 = {"Lcom/expedia/bookings/androidcommon/remotelogger/ExpediaGlobalProperties$Pos;", "", "tpId", "", "eapId", "countryCode", "", "domain", "<init>", "(IILjava/lang/String;Ljava/lang/String;)V", "getTpId", "()I", "getEapId", "getCountryCode", "()Ljava/lang/String;", "getDomain", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "AndroidCommon_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    public static final /* data */ class Pos {
        public static final int $stable = 0;

        @NotNull
        private final String countryCode;

        @NotNull
        private final String domain;
        private final int eapId;
        private final int tpId;

        public Pos(int i14, int i15, @NotNull String countryCode, @NotNull String domain) {
            Intrinsics.checkNotNullParameter(countryCode, "countryCode");
            Intrinsics.checkNotNullParameter(domain, "domain");
            this.tpId = i14;
            this.eapId = i15;
            this.countryCode = countryCode;
            this.domain = domain;
        }

        public static /* synthetic */ Pos copy$default(Pos pos, int i14, int i15, String str, String str2, int i16, Object obj) {
            if ((i16 & 1) != 0) {
                i14 = pos.tpId;
            }
            if ((i16 & 2) != 0) {
                i15 = pos.eapId;
            }
            if ((i16 & 4) != 0) {
                str = pos.countryCode;
            }
            if ((i16 & 8) != 0) {
                str2 = pos.domain;
            }
            return pos.copy(i14, i15, str, str2);
        }

        /* renamed from: component1, reason: from getter */
        public final int getTpId() {
            return this.tpId;
        }

        /* renamed from: component2, reason: from getter */
        public final int getEapId() {
            return this.eapId;
        }

        @NotNull
        /* renamed from: component3, reason: from getter */
        public final String getCountryCode() {
            return this.countryCode;
        }

        @NotNull
        /* renamed from: component4, reason: from getter */
        public final String getDomain() {
            return this.domain;
        }

        @NotNull
        public final Pos copy(int tpId, int eapId, @NotNull String countryCode, @NotNull String domain) {
            Intrinsics.checkNotNullParameter(countryCode, "countryCode");
            Intrinsics.checkNotNullParameter(domain, "domain");
            return new Pos(tpId, eapId, countryCode, domain);
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Pos)) {
                return false;
            }
            Pos pos = (Pos) other;
            return this.tpId == pos.tpId && this.eapId == pos.eapId && Intrinsics.m123810e(this.countryCode, pos.countryCode) && Intrinsics.m123810e(this.domain, pos.domain);
        }

        @NotNull
        public final String getCountryCode() {
            return this.countryCode;
        }

        @NotNull
        public final String getDomain() {
            return this.domain;
        }

        public final int getEapId() {
            return this.eapId;
        }

        public final int getTpId() {
            return this.tpId;
        }

        public int hashCode() {
            return (((((Integer.hashCode(this.tpId) * 31) + Integer.hashCode(this.eapId)) * 31) + this.countryCode.hashCode()) * 31) + this.domain.hashCode();
        }

        @NotNull
        public String toString() {
            return "Pos(tpId=" + this.tpId + ", eapId=" + this.eapId + ", countryCode=" + this.countryCode + ", domain=" + this.domain + ")";
        }
    }

    public ExpediaGlobalProperties() {
        this(null, null, null, null, 15, null);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ ExpediaGlobalProperties copy$default(ExpediaGlobalProperties expediaGlobalProperties, String str, Pos pos, Set set, Experiments experiments, int i14, Object obj) {
        if ((i14 & 1) != 0) {
            str = expediaGlobalProperties.duaId;
        }
        if ((i14 & 2) != 0) {
            pos = expediaGlobalProperties.pos;
        }
        if ((i14 & 4) != 0) {
            set = expediaGlobalProperties.runningExperiments;
        }
        if ((i14 & 8) != 0) {
            experiments = expediaGlobalProperties.experiments;
        }
        return expediaGlobalProperties.copy(str, pos, set, experiments);
    }

    /* renamed from: component1, reason: from getter */
    public final String getDuaId() {
        return this.duaId;
    }

    /* renamed from: component2, reason: from getter */
    public final Pos getPos() {
        return this.pos;
    }

    @NotNull
    public final Set<Experiment> component3() {
        return this.runningExperiments;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final Experiments getExperiments() {
        return this.experiments;
    }

    @NotNull
    public final ExpediaGlobalProperties copy(String duaId, Pos pos, @NotNull Set<Experiment> runningExperiments, @NotNull Experiments experiments) {
        Intrinsics.checkNotNullParameter(runningExperiments, "runningExperiments");
        Intrinsics.checkNotNullParameter(experiments, "experiments");
        return new ExpediaGlobalProperties(duaId, pos, runningExperiments, experiments);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ExpediaGlobalProperties)) {
            return false;
        }
        ExpediaGlobalProperties expediaGlobalProperties = (ExpediaGlobalProperties) other;
        return Intrinsics.m123810e(this.duaId, expediaGlobalProperties.duaId) && Intrinsics.m123810e(this.pos, expediaGlobalProperties.pos) && Intrinsics.m123810e(this.runningExperiments, expediaGlobalProperties.runningExperiments) && Intrinsics.m123810e(this.experiments, expediaGlobalProperties.experiments);
    }

    public final String getDuaId() {
        return this.duaId;
    }

    @NotNull
    public final Experiments getExperiments() {
        return this.experiments;
    }

    public final Pos getPos() {
        return this.pos;
    }

    @NotNull
    public final Set<Experiment> getRunningExperiments() {
        return this.runningExperiments;
    }

    public int hashCode() {
        String str = this.duaId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Pos pos = this.pos;
        return ((((iHashCode + (pos != null ? pos.hashCode() : 0)) * 31) + this.runningExperiments.hashCode()) * 31) + this.experiments.hashCode();
    }

    @NotNull
    public String toString() {
        return "ExpediaGlobalProperties(duaId=" + this.duaId + ", pos=" + this.pos + ", runningExperiments=" + this.runningExperiments + ", experiments=" + this.experiments + ")";
    }

    /* JADX WARN: Multi-variable type inference failed */
    public /* synthetic */ ExpediaGlobalProperties(String str, Pos pos, Set set, Experiments experiments, int i14, DefaultConstructorMarker defaultConstructorMarker) {
        this((i14 & 1) != 0 ? null : str, (i14 & 2) != 0 ? null : pos, (i14 & 4) != 0 ? C41081x.m123629e() : set, (i14 & 8) != 0 ? new Experiments(null, 1, 0 == true ? 1 : 0) : experiments);
    }

    public ExpediaGlobalProperties(String str, Pos pos, @NotNull Set<Experiment> runningExperiments, @NotNull Experiments experiments) {
        Intrinsics.checkNotNullParameter(runningExperiments, "runningExperiments");
        Intrinsics.checkNotNullParameter(experiments, "experiments");
        this.duaId = str;
        this.pos = pos;
        this.runningExperiments = runningExperiments;
        this.experiments = experiments;
    }
}
