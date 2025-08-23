package de;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.InterfaceC46486m0;
import md0.pc2;
import md0.pw0;
import md0.qw0;
import org.jetbrains.annotations.NotNull;
import p737xe.UISignalSharedType;

/* compiled from: FallBack.kt */
@Metadata(m122959d1 = {"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001:\u0002'$BC\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004\u0012\u0006\u0010\u0007\u001a\u00020\u0006\u0012\u0006\u0010\t\u001a\u00020\b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\n¢\u0006\u0004\b\u000f\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u0006HÖ\u0001¢\u0006\u0004\b\u0011\u0010\u0012J\u0010\u0010\u0014\u001a\u00020\u0013HÖ\u0001¢\u0006\u0004\b\u0014\u0010\u0015J\u001a\u0010\u0019\u001a\u00020\u00182\b\u0010\u0017\u001a\u0004\u0018\u00010\u0016HÖ\u0003¢\u0006\u0004\b\u0019\u0010\u001aR\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u001b\u0010\u001c\u001a\u0004\b\u001d\u0010\u001eR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010\u0007\u001a\u00020\u00068\u0006¢\u0006\f\n\u0004\b\u001d\u0010#\u001a\u0004\b$\u0010\u0012R\u0017\u0010\t\u001a\u00020\b8\u0006¢\u0006\f\n\u0004\b%\u0010&\u001a\u0004\b'\u0010(R&\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000b0\n8\u0006X\u0087\u0004¢\u0006\u0012\n\u0004\b)\u0010*\u0012\u0004\b,\u0010-\u001a\u0004\b\u001f\u0010+R\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\r0\n8\u0006¢\u0006\f\n\u0004\b.\u0010*\u001a\u0004\b\u001b\u0010+¨\u0006/"}, m122960d2 = {"Lde/c0;", "Lma/m0;", "Lmd0/pw0;", "type", "Lmd0/qw0;", "operation", "", GrowthMobileProviderImpl.MESSAGE, "Lmd0/pc2;", "moduleName", "", "Lde/c0$b;", "signals", "Lde/c0$a;", "serverSignals", "<init>", "(Lmd0/pw0;Lmd0/qw0;Ljava/lang/String;Lmd0/pc2;Ljava/util/List;Ljava/util/List;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "", "other", "", "equals", "(Ljava/lang/Object;)Z", "d", "Lmd0/pw0;", PhoneLaunchActivity.TAG, "()Lmd0/pw0;", "e", "Lmd0/qw0;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "()Lmd0/qw0;", "Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "g", "Lmd0/pc2;", "b", "()Lmd0/pc2;", "h", "Ljava/util/List;", "()Ljava/util/List;", "getSignals$annotations", "()V", "i", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: de.c0, reason: from toString */
/* loaded from: classes12.dex */
public final /* data */ class FallBack implements InterfaceC46486m0 {

    /* renamed from: d, reason: from kotlin metadata and from toString */
    @NotNull
    public final pw0 type;

    /* renamed from: e, reason: from kotlin metadata and from toString */
    @NotNull
    public final qw0 operation;

    /* renamed from: f, reason: from kotlin metadata and from toString */
    @NotNull
    public final String message;

    /* renamed from: g, reason: from kotlin metadata and from toString */
    @NotNull
    public final pc2 moduleName;

    /* renamed from: h, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<Signal> signals;

    /* renamed from: i, reason: from kotlin metadata and from toString */
    @NotNull
    public final List<ServerSignal> serverSignals;

    /* compiled from: FallBack.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lde/c0$a;", "", "", "__typename", "Lxe/r2;", "uISignalSharedType", "<init>", "(Ljava/lang/String;Lxe/r2;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lxe/r2;", "()Lxe/r2;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: de.c0$a, reason: from toString */
    public static final /* data */ class ServerSignal {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final UISignalSharedType uISignalSharedType;

        public ServerSignal(@NotNull String __typename, @NotNull UISignalSharedType uISignalSharedType) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(uISignalSharedType, "uISignalSharedType");
            this.__typename = __typename;
            this.uISignalSharedType = uISignalSharedType;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final UISignalSharedType getUISignalSharedType() {
            return this.uISignalSharedType;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof ServerSignal)) {
                return false;
            }
            ServerSignal serverSignal = (ServerSignal) other;
            return Intrinsics.m123810e(this.__typename, serverSignal.__typename) && Intrinsics.m123810e(this.uISignalSharedType, serverSignal.uISignalSharedType);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.uISignalSharedType.hashCode();
        }

        @NotNull
        public String toString() {
            return "ServerSignal(__typename=" + this.__typename + ", uISignalSharedType=" + this.uISignalSharedType + ")";
        }
    }

    /* compiled from: FallBack.kt */
    @Metadata(m122959d1 = {"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\b\b\u0087\b\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0003\u001a\u00020\u0002\u0012\u0006\u0010\u0005\u001a\u00020\u0004¢\u0006\u0004\b\u0006\u0010\u0007J\u0010\u0010\b\u001a\u00020\u0002HÖ\u0001¢\u0006\u0004\b\b\u0010\tJ\u0010\u0010\u000b\u001a\u00020\nHÖ\u0001¢\u0006\u0004\b\u000b\u0010\fJ\u001a\u0010\u000f\u001a\u00020\u000e2\b\u0010\r\u001a\u0004\u0018\u00010\u0001HÖ\u0003¢\u0006\u0004\b\u000f\u0010\u0010R\u0017\u0010\u0003\u001a\u00020\u00028\u0006¢\u0006\f\n\u0004\b\u0011\u0010\u0012\u001a\u0004\b\u0013\u0010\tR\u0017\u0010\u0005\u001a\u00020\u00048\u0006¢\u0006\f\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0011\u0010\u0015¨\u0006\u0016"}, m122960d2 = {"Lde/c0$b;", "", "", "__typename", "Lde/z;", "couponSignal", "<init>", "(Ljava/lang/String;Lde/z;)V", "toString", "()Ljava/lang/String;", "", "hashCode", "()I", "other", "", "equals", "(Ljava/lang/Object;)Z", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Ljava/lang/String;", "b", "Lde/z;", "()Lde/z;", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: de.c0$b, reason: from toString */
    public static final /* data */ class Signal {

        /* renamed from: a, reason: from kotlin metadata and from toString */
        @NotNull
        public final String __typename;

        /* renamed from: b, reason: from kotlin metadata and from toString */
        @NotNull
        public final CouponSignal couponSignal;

        public Signal(@NotNull String __typename, @NotNull CouponSignal couponSignal) {
            Intrinsics.checkNotNullParameter(__typename, "__typename");
            Intrinsics.checkNotNullParameter(couponSignal, "couponSignal");
            this.__typename = __typename;
            this.couponSignal = couponSignal;
        }

        @NotNull
        /* renamed from: a, reason: from getter */
        public final CouponSignal getCouponSignal() {
            return this.couponSignal;
        }

        @NotNull
        /* renamed from: b, reason: from getter */
        public final String get__typename() {
            return this.__typename;
        }

        public boolean equals(Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof Signal)) {
                return false;
            }
            Signal signal = (Signal) other;
            return Intrinsics.m123810e(this.__typename, signal.__typename) && Intrinsics.m123810e(this.couponSignal, signal.couponSignal);
        }

        public int hashCode() {
            return (this.__typename.hashCode() * 31) + this.couponSignal.hashCode();
        }

        @NotNull
        public String toString() {
            return "Signal(__typename=" + this.__typename + ", couponSignal=" + this.couponSignal + ")";
        }
    }

    public FallBack(@NotNull pw0 type, @NotNull qw0 operation, @NotNull String message, @NotNull pc2 moduleName, @NotNull List<Signal> signals, @NotNull List<ServerSignal> serverSignals) {
        Intrinsics.checkNotNullParameter(type, "type");
        Intrinsics.checkNotNullParameter(operation, "operation");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(moduleName, "moduleName");
        Intrinsics.checkNotNullParameter(signals, "signals");
        Intrinsics.checkNotNullParameter(serverSignals, "serverSignals");
        this.type = type;
        this.operation = operation;
        this.message = message;
        this.moduleName = moduleName;
        this.signals = signals;
        this.serverSignals = serverSignals;
    }

    @NotNull
    /* renamed from: a, reason: from getter */
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    /* renamed from: b, reason: from getter */
    public final pc2 getModuleName() {
        return this.moduleName;
    }

    @NotNull
    /* renamed from: c, reason: from getter */
    public final qw0 getOperation() {
        return this.operation;
    }

    @NotNull
    /* renamed from: d */
    public final List<ServerSignal> m63593d() {
        return this.serverSignals;
    }

    @NotNull
    /* renamed from: e */
    public final List<Signal> m63594e() {
        return this.signals;
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FallBack)) {
            return false;
        }
        FallBack fallBack = (FallBack) other;
        return this.type == fallBack.type && this.operation == fallBack.operation && Intrinsics.m123810e(this.message, fallBack.message) && this.moduleName == fallBack.moduleName && Intrinsics.m123810e(this.signals, fallBack.signals) && Intrinsics.m123810e(this.serverSignals, fallBack.serverSignals);
    }

    @NotNull
    /* renamed from: f, reason: from getter */
    public final pw0 getType() {
        return this.type;
    }

    public int hashCode() {
        return (((((((((this.type.hashCode() * 31) + this.operation.hashCode()) * 31) + this.message.hashCode()) * 31) + this.moduleName.hashCode()) * 31) + this.signals.hashCode()) * 31) + this.serverSignals.hashCode();
    }

    @NotNull
    public String toString() {
        return "FallBack(type=" + this.type + ", operation=" + this.operation + ", message=" + this.message + ", moduleName=" + this.moduleName + ", signals=" + this.signals + ", serverSignals=" + this.serverSignals + ")";
    }
}
