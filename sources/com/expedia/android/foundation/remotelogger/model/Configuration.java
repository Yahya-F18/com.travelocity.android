package com.expedia.android.foundation.remotelogger.model;

import com.expedia.android.foundation.remotelogger.serialization.DefaultGlobalPropertiesSerializer;
import com.expedia.android.foundation.remotelogger.serialization.DefaultLogPropertiesSerializer;
import com.expedia.android.foundation.remotelogger.serialization.DefaultThrowableSerializer;
import com.expedia.android.foundation.remotelogger.serialization.model.GlobalPropertiesSerializer;
import com.expedia.android.foundation.remotelogger.serialization.model.LogPropertiesSerializer;
import com.expedia.android.foundation.remotelogger.serialization.model.ThrowableSerializer;
import com.expedia.android.foundation.remotelogger.validation.framework.ValidatorChain;
import io.ably.lib.realtime.Presence;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Configuration.kt */
@Metadata(m122959d1 = {"\u0000F\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b'\b\u0086\b\u0018\u00002\u00020\u0001:\u0001;Bo\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\u0006\u0012\b\b\u0002\u0010\n\u001a\u00020\u000b\u0012\b\b\u0002\u0010\f\u001a\u00020\r\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\b\b\u0002\u0010\u0010\u001a\u00020\u0011\u0012\b\b\u0002\u0010\u0012\u001a\u00020\u0013\u0012\b\b\u0002\u0010\u0014\u001a\u00020\u0015¢\u0006\u0002\u0010\u0016J\t\u0010+\u001a\u00020\u0003HÆ\u0003J\t\u0010,\u001a\u00020\u0013HÆ\u0003J\t\u0010-\u001a\u00020\u0015HÆ\u0003J\t\u0010.\u001a\u00020\u0003HÆ\u0003J\t\u0010/\u001a\u00020\u0006HÆ\u0003J\t\u00100\u001a\u00020\bHÆ\u0003J\t\u00101\u001a\u00020\u0006HÆ\u0003J\t\u00102\u001a\u00020\u000bHÆ\u0003J\t\u00103\u001a\u00020\rHÆ\u0003J\t\u00104\u001a\u00020\u000fHÆ\u0003J\t\u00105\u001a\u00020\u0011HÆ\u0003Jw\u00106\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00062\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\r2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\b\b\u0002\u0010\u0010\u001a\u00020\u00112\b\b\u0002\u0010\u0012\u001a\u00020\u00132\b\b\u0002\u0010\u0014\u001a\u00020\u0015HÆ\u0001J\u0013\u00107\u001a\u00020\u00062\b\u00108\u001a\u0004\u0018\u00010\u0001HÖ\u0003J\t\u00109\u001a\u00020\u000bHÖ\u0001J\t\u0010:\u001a\u00020\u0003HÖ\u0001R\u0011\u0010\u0004\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0011\u0010\f\u001a\u00020\r¢\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0007\u001a\u00020\b¢\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0011\u0010\u000e\u001a\u00020\u000f¢\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0011\u0010\u0010\u001a\u00020\u0011¢\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0011\u0010\u0002\u001a\u00020\u0003¢\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0018R\u0011\u0010\n\u001a\u00020\u000b¢\u0006\b\n\u0000\u001a\u0004\b\"\u0010#R\u0011\u0010\u0005\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b$\u0010%R\u0011\u0010\u0012\u001a\u00020\u0013¢\u0006\b\n\u0000\u001a\u0004\b&\u0010'R\u0011\u0010\u0014\u001a\u00020\u0015¢\u0006\b\n\u0000\u001a\u0004\b(\u0010)R\u0011\u0010\t\u001a\u00020\u0006¢\u0006\b\n\u0000\u001a\u0004\b*\u0010%¨\u0006<"}, m122960d2 = {"Lcom/expedia/android/foundation/remotelogger/model/Configuration;", "", "loggerName", "", Presence.GET_CLIENTID, "startDisabled", "", "environment", "Lcom/expedia/android/foundation/remotelogger/model/Configuration$Environment;", "writeDebugInfoToConsole", "maxLogBatchSize", "", "dispatchDelayInMillis", "", "globalPropertiesSerializer", "Lcom/expedia/android/foundation/remotelogger/serialization/model/GlobalPropertiesSerializer;", "logPropertiesSerializer", "Lcom/expedia/android/foundation/remotelogger/serialization/model/LogPropertiesSerializer;", "throwableSerializer", "Lcom/expedia/android/foundation/remotelogger/serialization/model/ThrowableSerializer;", "validatorChain", "Lcom/expedia/android/foundation/remotelogger/validation/framework/ValidatorChain;", "(Ljava/lang/String;Ljava/lang/String;ZLcom/expedia/android/foundation/remotelogger/model/Configuration$Environment;ZIJLcom/expedia/android/foundation/remotelogger/serialization/model/GlobalPropertiesSerializer;Lcom/expedia/android/foundation/remotelogger/serialization/model/LogPropertiesSerializer;Lcom/expedia/android/foundation/remotelogger/serialization/model/ThrowableSerializer;Lcom/expedia/android/foundation/remotelogger/validation/framework/ValidatorChain;)V", "getClientId", "()Ljava/lang/String;", "getDispatchDelayInMillis", "()J", "getEnvironment", "()Lcom/expedia/android/foundation/remotelogger/model/Configuration$Environment;", "getGlobalPropertiesSerializer", "()Lcom/expedia/android/foundation/remotelogger/serialization/model/GlobalPropertiesSerializer;", "getLogPropertiesSerializer", "()Lcom/expedia/android/foundation/remotelogger/serialization/model/LogPropertiesSerializer;", "getLoggerName", "getMaxLogBatchSize", "()I", "getStartDisabled", "()Z", "getThrowableSerializer", "()Lcom/expedia/android/foundation/remotelogger/serialization/model/ThrowableSerializer;", "getValidatorChain", "()Lcom/expedia/android/foundation/remotelogger/validation/framework/ValidatorChain;", "getWriteDebugInfoToConsole", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "hashCode", "toString", "Environment", "remote-logger_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
/* loaded from: classes3.dex */
public final /* data */ class Configuration {

    @NotNull
    private final String clientId;
    private final long dispatchDelayInMillis;

    @NotNull
    private final Environment environment;

    @NotNull
    private final GlobalPropertiesSerializer globalPropertiesSerializer;

    @NotNull
    private final LogPropertiesSerializer logPropertiesSerializer;

    @NotNull
    private final String loggerName;
    private final int maxLogBatchSize;
    private final boolean startDisabled;

    @NotNull
    private final ThrowableSerializer throwableSerializer;

    @NotNull
    private final ValidatorChain validatorChain;
    private final boolean writeDebugInfoToConsole;

    /* compiled from: Configuration.kt */
    @Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\b\u0004\b\u0086\u0001\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001B\u0007\b\u0002¢\u0006\u0002\u0010\u0002j\u0002\b\u0003j\u0002\b\u0004¨\u0006\u0005"}, m122960d2 = {"Lcom/expedia/android/foundation/remotelogger/model/Configuration$Environment;", "", "(Ljava/lang/String;I)V", "PRODUCTION", "STAGE", "remote-logger_release"}, m122961k = 1, m122962mv = {1, 6, 0}, m122964xi = 48)
    public enum Environment {
        PRODUCTION,
        STAGE
    }

    public Configuration(@NotNull String loggerName, @NotNull String clientId, boolean z14, @NotNull Environment environment, boolean z15, int i14, long j14, @NotNull GlobalPropertiesSerializer globalPropertiesSerializer, @NotNull LogPropertiesSerializer logPropertiesSerializer, @NotNull ThrowableSerializer throwableSerializer, @NotNull ValidatorChain validatorChain) {
        Intrinsics.checkNotNullParameter(loggerName, "loggerName");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(environment, "environment");
        Intrinsics.checkNotNullParameter(globalPropertiesSerializer, "globalPropertiesSerializer");
        Intrinsics.checkNotNullParameter(logPropertiesSerializer, "logPropertiesSerializer");
        Intrinsics.checkNotNullParameter(throwableSerializer, "throwableSerializer");
        Intrinsics.checkNotNullParameter(validatorChain, "validatorChain");
        this.loggerName = loggerName;
        this.clientId = clientId;
        this.startDisabled = z14;
        this.environment = environment;
        this.writeDebugInfoToConsole = z15;
        this.maxLogBatchSize = i14;
        this.dispatchDelayInMillis = j14;
        this.globalPropertiesSerializer = globalPropertiesSerializer;
        this.logPropertiesSerializer = logPropertiesSerializer;
        this.throwableSerializer = throwableSerializer;
        this.validatorChain = validatorChain;
    }

    public static /* synthetic */ Configuration copy$default(Configuration configuration, String str, String str2, boolean z14, Environment environment, boolean z15, int i14, long j14, GlobalPropertiesSerializer globalPropertiesSerializer, LogPropertiesSerializer logPropertiesSerializer, ThrowableSerializer throwableSerializer, ValidatorChain validatorChain, int i15, Object obj) {
        if ((i15 & 1) != 0) {
            str = configuration.loggerName;
        }
        if ((i15 & 2) != 0) {
            str2 = configuration.clientId;
        }
        if ((i15 & 4) != 0) {
            z14 = configuration.startDisabled;
        }
        if ((i15 & 8) != 0) {
            environment = configuration.environment;
        }
        if ((i15 & 16) != 0) {
            z15 = configuration.writeDebugInfoToConsole;
        }
        if ((i15 & 32) != 0) {
            i14 = configuration.maxLogBatchSize;
        }
        if ((i15 & 64) != 0) {
            j14 = configuration.dispatchDelayInMillis;
        }
        if ((i15 & 128) != 0) {
            globalPropertiesSerializer = configuration.globalPropertiesSerializer;
        }
        if ((i15 & 256) != 0) {
            logPropertiesSerializer = configuration.logPropertiesSerializer;
        }
        if ((i15 & 512) != 0) {
            throwableSerializer = configuration.throwableSerializer;
        }
        if ((i15 & 1024) != 0) {
            validatorChain = configuration.validatorChain;
        }
        long j15 = j14;
        boolean z16 = z15;
        int i16 = i14;
        boolean z17 = z14;
        Environment environment2 = environment;
        return configuration.copy(str, str2, z17, environment2, z16, i16, j15, globalPropertiesSerializer, logPropertiesSerializer, throwableSerializer, validatorChain);
    }

    @NotNull
    /* renamed from: component1, reason: from getter */
    public final String getLoggerName() {
        return this.loggerName;
    }

    @NotNull
    /* renamed from: component10, reason: from getter */
    public final ThrowableSerializer getThrowableSerializer() {
        return this.throwableSerializer;
    }

    @NotNull
    /* renamed from: component11, reason: from getter */
    public final ValidatorChain getValidatorChain() {
        return this.validatorChain;
    }

    @NotNull
    /* renamed from: component2, reason: from getter */
    public final String getClientId() {
        return this.clientId;
    }

    /* renamed from: component3, reason: from getter */
    public final boolean getStartDisabled() {
        return this.startDisabled;
    }

    @NotNull
    /* renamed from: component4, reason: from getter */
    public final Environment getEnvironment() {
        return this.environment;
    }

    /* renamed from: component5, reason: from getter */
    public final boolean getWriteDebugInfoToConsole() {
        return this.writeDebugInfoToConsole;
    }

    /* renamed from: component6, reason: from getter */
    public final int getMaxLogBatchSize() {
        return this.maxLogBatchSize;
    }

    /* renamed from: component7, reason: from getter */
    public final long getDispatchDelayInMillis() {
        return this.dispatchDelayInMillis;
    }

    @NotNull
    /* renamed from: component8, reason: from getter */
    public final GlobalPropertiesSerializer getGlobalPropertiesSerializer() {
        return this.globalPropertiesSerializer;
    }

    @NotNull
    /* renamed from: component9, reason: from getter */
    public final LogPropertiesSerializer getLogPropertiesSerializer() {
        return this.logPropertiesSerializer;
    }

    @NotNull
    public final Configuration copy(@NotNull String loggerName, @NotNull String clientId, boolean startDisabled, @NotNull Environment environment, boolean writeDebugInfoToConsole, int maxLogBatchSize, long dispatchDelayInMillis, @NotNull GlobalPropertiesSerializer globalPropertiesSerializer, @NotNull LogPropertiesSerializer logPropertiesSerializer, @NotNull ThrowableSerializer throwableSerializer, @NotNull ValidatorChain validatorChain) {
        Intrinsics.checkNotNullParameter(loggerName, "loggerName");
        Intrinsics.checkNotNullParameter(clientId, "clientId");
        Intrinsics.checkNotNullParameter(environment, "environment");
        Intrinsics.checkNotNullParameter(globalPropertiesSerializer, "globalPropertiesSerializer");
        Intrinsics.checkNotNullParameter(logPropertiesSerializer, "logPropertiesSerializer");
        Intrinsics.checkNotNullParameter(throwableSerializer, "throwableSerializer");
        Intrinsics.checkNotNullParameter(validatorChain, "validatorChain");
        return new Configuration(loggerName, clientId, startDisabled, environment, writeDebugInfoToConsole, maxLogBatchSize, dispatchDelayInMillis, globalPropertiesSerializer, logPropertiesSerializer, throwableSerializer, validatorChain);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof Configuration)) {
            return false;
        }
        Configuration configuration = (Configuration) other;
        return Intrinsics.m123810e(this.loggerName, configuration.loggerName) && Intrinsics.m123810e(this.clientId, configuration.clientId) && this.startDisabled == configuration.startDisabled && this.environment == configuration.environment && this.writeDebugInfoToConsole == configuration.writeDebugInfoToConsole && this.maxLogBatchSize == configuration.maxLogBatchSize && this.dispatchDelayInMillis == configuration.dispatchDelayInMillis && Intrinsics.m123810e(this.globalPropertiesSerializer, configuration.globalPropertiesSerializer) && Intrinsics.m123810e(this.logPropertiesSerializer, configuration.logPropertiesSerializer) && Intrinsics.m123810e(this.throwableSerializer, configuration.throwableSerializer) && Intrinsics.m123810e(this.validatorChain, configuration.validatorChain);
    }

    @NotNull
    public final String getClientId() {
        return this.clientId;
    }

    public final long getDispatchDelayInMillis() {
        return this.dispatchDelayInMillis;
    }

    @NotNull
    public final Environment getEnvironment() {
        return this.environment;
    }

    @NotNull
    public final GlobalPropertiesSerializer getGlobalPropertiesSerializer() {
        return this.globalPropertiesSerializer;
    }

    @NotNull
    public final LogPropertiesSerializer getLogPropertiesSerializer() {
        return this.logPropertiesSerializer;
    }

    @NotNull
    public final String getLoggerName() {
        return this.loggerName;
    }

    public final int getMaxLogBatchSize() {
        return this.maxLogBatchSize;
    }

    public final boolean getStartDisabled() {
        return this.startDisabled;
    }

    @NotNull
    public final ThrowableSerializer getThrowableSerializer() {
        return this.throwableSerializer;
    }

    @NotNull
    public final ValidatorChain getValidatorChain() {
        return this.validatorChain;
    }

    public final boolean getWriteDebugInfoToConsole() {
        return this.writeDebugInfoToConsole;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public int hashCode() {
        int iHashCode = ((this.loggerName.hashCode() * 31) + this.clientId.hashCode()) * 31;
        boolean z14 = this.startDisabled;
        int i14 = z14;
        if (z14 != 0) {
            i14 = 1;
        }
        int iHashCode2 = (((iHashCode + i14) * 31) + this.environment.hashCode()) * 31;
        boolean z15 = this.writeDebugInfoToConsole;
        return ((((((((((((iHashCode2 + (z15 ? 1 : z15 ? 1 : 0)) * 31) + Integer.hashCode(this.maxLogBatchSize)) * 31) + Long.hashCode(this.dispatchDelayInMillis)) * 31) + this.globalPropertiesSerializer.hashCode()) * 31) + this.logPropertiesSerializer.hashCode()) * 31) + this.throwableSerializer.hashCode()) * 31) + this.validatorChain.hashCode();
    }

    @NotNull
    public String toString() {
        return "Configuration(loggerName=" + this.loggerName + ", clientId=" + this.clientId + ", startDisabled=" + this.startDisabled + ", environment=" + this.environment + ", writeDebugInfoToConsole=" + this.writeDebugInfoToConsole + ", maxLogBatchSize=" + this.maxLogBatchSize + ", dispatchDelayInMillis=" + this.dispatchDelayInMillis + ", globalPropertiesSerializer=" + this.globalPropertiesSerializer + ", logPropertiesSerializer=" + this.logPropertiesSerializer + ", throwableSerializer=" + this.throwableSerializer + ", validatorChain=" + this.validatorChain + ')';
    }

    public /* synthetic */ Configuration(String str, String str2, boolean z14, Environment environment, boolean z15, int i14, long j14, GlobalPropertiesSerializer globalPropertiesSerializer, LogPropertiesSerializer logPropertiesSerializer, ThrowableSerializer throwableSerializer, ValidatorChain validatorChain, int i15, DefaultConstructorMarker defaultConstructorMarker) {
        this((i15 & 1) != 0 ? ConfigurationKt.DEFAULT_LOGGER_NAME : str, str2, (i15 & 4) != 0 ? false : z14, environment, (i15 & 16) != 0 ? false : z15, (i15 & 32) != 0 ? 40 : i14, (i15 & 64) != 0 ? ConfigurationKt.DEFAULT_LOG_DISPATCH_DELAY : j14, (i15 & 128) != 0 ? new DefaultGlobalPropertiesSerializer() : globalPropertiesSerializer, (i15 & 256) != 0 ? new DefaultLogPropertiesSerializer() : logPropertiesSerializer, (i15 & 512) != 0 ? new DefaultThrowableSerializer() : throwableSerializer, (i15 & 1024) != 0 ? new ValidatorChain.Builder().build() : validatorChain);
    }
}
