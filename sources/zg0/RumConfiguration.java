package zg0;

import bh0.C6540m;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import hh0.MainLooperLongTaskStrategy;
import kotlin.Metadata;
import kotlin.collections.ArraysKt___ArraysKt;
import kotlin.jvm.JvmOverloads;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import qh0.C62359f;
import xh0.InterfaceC82981k;
import xh0.InterfaceC82988r;
import xh0.InterfaceC82990t;

/* compiled from: RumConfiguration.kt */
@Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0086\b\u0018\u00002\u00020\u0001:\u0001\u0011B\u0019\b\u0000\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0003\u001a\u00020\u00028\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0011\u0010\tR\u001a\u0010\u0005\u001a\u00020\u00048\u0000X\u0080\u0004¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0013\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lzg0/d;", "", "", "applicationId", "Lbh0/m$c;", "featureConfiguration", "<init>", "(Ljava/lang/String;Lbh0/m$c;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lbh0/m$c;", "()Lbh0/m$c;", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
/* renamed from: zg0.d, reason: from toString */
/* loaded from: classes17.dex */
public final /* data */ class RumConfiguration {

    /* renamed from: a, reason: from kotlin metadata and from toString */
    @NotNull
    public final String applicationId;

    /* renamed from: b, reason: from kotlin metadata and from toString */
    @NotNull
    public final C6540m.Configuration featureConfiguration;

    /* compiled from: RumConfiguration.kt */
    @Metadata(m122959d1 = {"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0007\n\u0002\b\u0003\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\u0012\u0006\u0010\u0003\u001a\u00020\u0002¢\u0006\u0004\b\u0004\u0010\u0005J\u0017\u0010\b\u001a\u00020\u00002\b\b\u0001\u0010\u0007\u001a\u00020\u0006¢\u0006\u0004\b\b\u0010\tJ)\u0010\u000f\u001a\u00020\u00002\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0007¢\u0006\u0004\b\u000f\u0010\u0010J\u0017\u0010\u0013\u001a\u00020\u00002\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011¢\u0006\u0004\b\u0013\u0010\u0014J\u0019\u0010\u0017\u001a\u00020\u00002\b\b\u0002\u0010\u0016\u001a\u00020\u0015H\u0007¢\u0006\u0004\b\u0017\u0010\u0018J\u0015\u0010\u001b\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001b\u0010\u001cJ\u0015\u0010\u001d\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001d\u0010\u001cJ\u0015\u0010\u001e\u001a\u00020\u00002\u0006\u0010\u001a\u001a\u00020\u0019¢\u0006\u0004\b\u001e\u0010\u001cJ\r\u0010 \u001a\u00020\u001f¢\u0006\u0004\b \u0010!R\u0014\u0010\u0003\u001a\u00020\u00028\u0002X\u0082\u0004¢\u0006\u0006\n\u0004\b \u0010\"R\u0016\u0010%\u001a\u00020#8\u0002@\u0002X\u0082\u000e¢\u0006\u0006\n\u0004\b\b\u0010$¨\u0006&"}, m122960d2 = {"Lzg0/d$a;", "", "", "applicationId", "<init>", "(Ljava/lang/String;)V", "", "sampleRate", "b", "(F)Lzg0/d$a;", "", "Lxh0/r;", "touchTargetExtraAttributesProviders", "Lxh0/k;", "interactionPredicate", "h", "([Lxh0/r;Lxh0/k;)Lzg0/d$a;", "Lxh0/t;", "strategy", "j", "(Lxh0/t;)Lzg0/d$a;", "", "longTaskThresholdMs", "e", "(J)Lzg0/d$a;", "", "enabled", "g", "(Z)Lzg0/d$a;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "d", "Lzg0/d;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "()Lzg0/d;", "Ljava/lang/String;", "Lbh0/m$c;", "Lbh0/m$c;", "rumConfig", "dd-sdk-android-rum_release"}, m122961k = 1, m122962mv = {1, 7, 0}, m122964xi = 48)
    @SourceDebugExtension
    /* renamed from: zg0.d$a */
    public static final class a {

        /* renamed from: a, reason: from kotlin metadata */
        @NotNull
        public final String applicationId;

        /* renamed from: b, reason: from kotlin metadata */
        @NotNull
        public C6540m.Configuration rumConfig;

        public a(@NotNull String applicationId) {
            Intrinsics.checkNotNullParameter(applicationId, "applicationId");
            this.applicationId = applicationId;
            this.rumConfig = C6540m.INSTANCE.m28511b();
        }

        /* renamed from: f */
        public static /* synthetic */ a m274025f(a aVar, long j14, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                j14 = 100;
            }
            return aVar.m274031e(j14);
        }

        /* renamed from: i */
        public static /* synthetic */ a m274026i(a aVar, InterfaceC82988r[] interfaceC82988rArr, InterfaceC82981k interfaceC82981k, int i14, Object obj) {
            if ((i14 & 1) != 0) {
                interfaceC82988rArr = new InterfaceC82988r[0];
            }
            if ((i14 & 2) != 0) {
                interfaceC82981k = new C62359f();
            }
            return aVar.m274033h(interfaceC82988rArr, interfaceC82981k);
        }

        @NotNull
        /* renamed from: a */
        public final RumConfiguration m274027a() {
            Object obj = this.rumConfig.m28520d().get("_dd.telemetry.configuration_sample_rate");
            Float fValueOf = null;
            if (obj != null && (obj instanceof Number)) {
                fValueOf = Float.valueOf(((Number) obj).floatValue());
            }
            String str = this.applicationId;
            C6540m.Configuration configurationM28515b = this.rumConfig;
            if (fValueOf != null) {
                configurationM28515b = C6540m.Configuration.m28515b(configurationM28515b, null, 0.0f, 0.0f, fValueOf.floatValue(), false, null, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, null, null, null, null, false, 67108855, null);
            }
            return new RumConfiguration(str, configurationM28515b);
        }

        @NotNull
        /* renamed from: b */
        public final a m274028b(float sampleRate) {
            this.rumConfig = C6540m.Configuration.m28515b(this.rumConfig, null, sampleRate, 0.0f, 0.0f, false, null, null, null, null, null, null, null, null, null, null, false, false, false, null, null, null, null, null, null, null, false, 67108861, null);
            return this;
        }

        @NotNull
        /* renamed from: c */
        public final a m274029c(boolean enabled) {
            this.rumConfig = C6540m.Configuration.m28515b(this.rumConfig, null, 0.0f, 0.0f, 0.0f, false, null, null, null, null, null, null, null, null, null, null, enabled, false, false, null, null, null, null, null, null, null, false, 67076095, null);
            return this;
        }

        @NotNull
        /* renamed from: d */
        public final a m274030d(boolean enabled) {
            this.rumConfig = C6540m.Configuration.m28515b(this.rumConfig, null, 0.0f, 0.0f, 0.0f, false, null, null, null, null, null, null, null, null, null, null, false, enabled, false, null, null, null, null, null, null, null, false, 67043327, null);
            return this;
        }

        @JvmOverloads
        @NotNull
        /* renamed from: e */
        public final a m274031e(long longTaskThresholdMs) {
            this.rumConfig = C6540m.Configuration.m28515b(this.rumConfig, null, 0.0f, 0.0f, 0.0f, false, null, null, null, longTaskThresholdMs > 0 ? new MainLooperLongTaskStrategy(longTaskThresholdMs) : null, null, null, null, null, null, null, false, false, false, null, null, null, null, null, null, null, false, 67108607, null);
            return this;
        }

        @NotNull
        /* renamed from: g */
        public final a m274032g(boolean enabled) {
            this.rumConfig = C6540m.Configuration.m28515b(this.rumConfig, null, 0.0f, 0.0f, 0.0f, false, null, null, null, null, null, null, null, null, null, null, false, false, enabled, null, null, null, null, null, null, null, false, 66977791, null);
            return this;
        }

        @JvmOverloads
        @NotNull
        /* renamed from: h */
        public final a m274033h(@NotNull InterfaceC82988r[] touchTargetExtraAttributesProviders, @NotNull InterfaceC82981k interactionPredicate) {
            Intrinsics.checkNotNullParameter(touchTargetExtraAttributesProviders, "touchTargetExtraAttributesProviders");
            Intrinsics.checkNotNullParameter(interactionPredicate, "interactionPredicate");
            this.rumConfig = C6540m.Configuration.m28515b(this.rumConfig, null, 0.0f, 0.0f, 0.0f, false, ArraysKt___ArraysKt.m123250c1(touchTargetExtraAttributesProviders), interactionPredicate, null, null, null, null, null, null, null, null, false, false, false, null, null, null, null, null, null, null, false, 67108767, null);
            return this;
        }

        @NotNull
        /* renamed from: j */
        public final a m274034j(InterfaceC82990t strategy) {
            this.rumConfig = C6540m.Configuration.m28515b(this.rumConfig, null, 0.0f, 0.0f, 0.0f, false, null, null, strategy, null, null, null, null, null, null, null, false, false, false, null, null, null, null, null, null, null, false, 67108735, null);
            return this;
        }
    }

    public RumConfiguration(@NotNull String applicationId, @NotNull C6540m.Configuration featureConfiguration) {
        Intrinsics.checkNotNullParameter(applicationId, "applicationId");
        Intrinsics.checkNotNullParameter(featureConfiguration, "featureConfiguration");
        this.applicationId = applicationId;
        this.featureConfiguration = featureConfiguration;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getApplicationId() {
        return this.applicationId;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final C6540m.Configuration getFeatureConfiguration() {
        return this.featureConfiguration;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RumConfiguration)) {
            return false;
        }
        RumConfiguration rumConfiguration = (RumConfiguration) other;
        return Intrinsics.m123810e(this.applicationId, rumConfiguration.applicationId) && Intrinsics.m123810e(this.featureConfiguration, rumConfiguration.featureConfiguration);
    }

    public int hashCode() {
        return (this.applicationId.hashCode() * 31) + this.featureConfiguration.hashCode();
    }

    @NotNull
    public String toString() {
        return "RumConfiguration(applicationId=" + this.applicationId + ", featureConfiguration=" + this.featureConfiguration + ")";
    }
}
