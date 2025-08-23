package com.google.android.gms.location;

import android.os.Build;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.SystemClock;
import android.os.WorkSource;
import androidx.annotation.NonNull;
import com.expedia.p125lx.common.MapConstants;
import com.google.android.gms.common.internal.Objects;
import com.google.android.gms.common.internal.Preconditions;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import com.google.android.gms.common.util.WorkSourceUtil;
import com.google.android.gms.internal.location.zzdj;
import io.ably.lib.util.AgentHeaderCreator;

/* compiled from: com.google.android.gms:play-services-location@@21.0.1 */
@SafeParcelable.Class(creator = "LocationRequestCreator")
@SafeParcelable.Reserved({4, 5, 1000})
/* loaded from: classes10.dex */
public final class LocationRequest extends AbstractSafeParcelable implements ReflectedParcelable {

    @NonNull
    public static final Parcelable.Creator<LocationRequest> CREATOR = new zzx();

    @Deprecated
    public static final int PRIORITY_BALANCED_POWER_ACCURACY = 102;

    @Deprecated
    public static final int PRIORITY_HIGH_ACCURACY = 100;

    @Deprecated
    public static final int PRIORITY_LOW_POWER = 104;

    @Deprecated
    public static final int PRIORITY_NO_POWER = 105;

    @SafeParcelable.Field(defaultValueUnchecked = "Priority.PRIORITY_BALANCED_POWER_ACCURACY", getter = "getPriority", m49763id = 1)
    private int zza;

    @SafeParcelable.Field(defaultValue = "3600000", getter = "getIntervalMillis", m49763id = 2)
    private long zzb;

    @SafeParcelable.Field(defaultValue = "600000", getter = "getMinUpdateIntervalMillis", m49763id = 3)
    private long zzc;

    @SafeParcelable.Field(defaultValue = "0", getter = "getMaxUpdateDelayMillis", m49763id = 8)
    private long zzd;

    @SafeParcelable.Field(defaultValueUnchecked = "Long.MAX_VALUE", getter = "getDurationMillis", m49763id = 10)
    private long zze;

    @SafeParcelable.Field(defaultValueUnchecked = "Integer.MAX_VALUE", getter = "getMaxUpdates", m49763id = 6)
    private int zzf;

    @SafeParcelable.Field(defaultValue = "0", getter = "getMinUpdateDistanceMeters", m49763id = 7)
    private float zzg;

    @SafeParcelable.Field(defaultValue = "false", getter = "isWaitForAccurateLocation", m49763id = 9)
    private boolean zzh;

    @SafeParcelable.Field(defaultValueUnchecked = "-1", getter = "getMaxUpdateAgeMillis", m49763id = 11)
    private long zzi;

    @SafeParcelable.Field(defaultValueUnchecked = "Granularity.GRANULARITY_PERMISSION_LEVEL", getter = "getGranularity", m49763id = 12)
    private final int zzj;

    @SafeParcelable.Field(defaultValueUnchecked = "ThrottleBehavior.THROTTLE_BACKGROUND", getter = "getThrottleBehavior", m49763id = 13)
    private final int zzk;

    @SafeParcelable.Field(getter = "getModuleId", m49763id = 14)
    private final String zzl;

    @SafeParcelable.Field(defaultValue = "false", getter = "isBypass", m49763id = 15)
    private final boolean zzm;

    @SafeParcelable.Field(defaultValueUnchecked = "new android.os.WorkSource()", getter = "getWorkSource", m49763id = 16)
    private final WorkSource zzn;

    @SafeParcelable.Field(getter = "getImpersonation", m49763id = 17)
    private final com.google.android.gms.internal.location.zzd zzo;

    @Deprecated
    public LocationRequest() {
        this(102, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, Integer.MAX_VALUE, 0.0f, true, 3600000L, 0, 0, null, false, new WorkSource(), null);
    }

    @NonNull
    @Deprecated
    public static LocationRequest create() {
        return new LocationRequest(102, 3600000L, 600000L, 0L, Long.MAX_VALUE, Long.MAX_VALUE, Integer.MAX_VALUE, 0.0f, true, 3600000L, 0, 0, null, false, new WorkSource(), null);
    }

    private static String zzf(long j14) {
        return j14 == Long.MAX_VALUE ? "∞" : zzdj.zza(j14);
    }

    public boolean equals(Object obj) {
        if (obj instanceof LocationRequest) {
            LocationRequest locationRequest = (LocationRequest) obj;
            if (this.zza == locationRequest.zza && ((isPassive() || this.zzb == locationRequest.zzb) && this.zzc == locationRequest.zzc && isBatched() == locationRequest.isBatched() && ((!isBatched() || this.zzd == locationRequest.zzd) && this.zze == locationRequest.zze && this.zzf == locationRequest.zzf && this.zzg == locationRequest.zzg && this.zzh == locationRequest.zzh && this.zzj == locationRequest.zzj && this.zzk == locationRequest.zzk && this.zzm == locationRequest.zzm && this.zzn.equals(locationRequest.zzn) && Objects.equal(this.zzl, locationRequest.zzl) && Objects.equal(this.zzo, locationRequest.zzo)))) {
                return true;
            }
        }
        return false;
    }

    public long getDurationMillis() {
        return this.zze;
    }

    @Deprecated
    public long getExpirationTime() {
        long jElapsedRealtime = SystemClock.elapsedRealtime();
        long j14 = this.zze;
        long j15 = jElapsedRealtime + j14;
        if (((jElapsedRealtime ^ j15) & (j14 ^ j15)) < 0) {
            return Long.MAX_VALUE;
        }
        return j15;
    }

    @Deprecated
    public long getFastestInterval() {
        return getMinUpdateIntervalMillis();
    }

    public int getGranularity() {
        return this.zzj;
    }

    @Deprecated
    public long getInterval() {
        return getIntervalMillis();
    }

    public long getIntervalMillis() {
        return this.zzb;
    }

    public long getMaxUpdateAgeMillis() {
        return this.zzi;
    }

    public long getMaxUpdateDelayMillis() {
        return this.zzd;
    }

    public int getMaxUpdates() {
        return this.zzf;
    }

    @Deprecated
    public long getMaxWaitTime() {
        return Math.max(this.zzd, this.zzb);
    }

    public float getMinUpdateDistanceMeters() {
        return this.zzg;
    }

    public long getMinUpdateIntervalMillis() {
        return this.zzc;
    }

    @Deprecated
    public int getNumUpdates() {
        return getMaxUpdates();
    }

    public int getPriority() {
        return this.zza;
    }

    @Deprecated
    public float getSmallestDisplacement() {
        return getMinUpdateDistanceMeters();
    }

    public int hashCode() {
        return Objects.hashCode(Integer.valueOf(this.zza), Long.valueOf(this.zzb), Long.valueOf(this.zzc), this.zzn);
    }

    public boolean isBatched() {
        long j14 = this.zzd;
        return j14 > 0 && (j14 >> 1) >= this.zzb;
    }

    @Deprecated
    public boolean isFastestIntervalExplicitlySet() {
        return true;
    }

    public boolean isPassive() {
        return this.zza == 105;
    }

    public boolean isWaitForAccurateLocation() {
        return this.zzh;
    }

    @NonNull
    @Deprecated
    public LocationRequest setExpirationDuration(long j14) {
        Preconditions.checkArgument(j14 > 0, "durationMillis must be greater than 0");
        this.zze = j14;
        return this;
    }

    @NonNull
    @Deprecated
    public LocationRequest setExpirationTime(long j14) {
        this.zze = Math.max(1L, j14 - SystemClock.elapsedRealtime());
        return this;
    }

    @NonNull
    @Deprecated
    public LocationRequest setFastestInterval(long j14) {
        Preconditions.checkArgument(j14 >= 0, "illegal fastest interval: %d", Long.valueOf(j14));
        this.zzc = j14;
        return this;
    }

    @NonNull
    @Deprecated
    public LocationRequest setInterval(long j14) {
        Preconditions.checkArgument(j14 >= 0, "intervalMillis must be greater than or equal to 0");
        long j15 = this.zzc;
        long j16 = this.zzb;
        if (j15 == j16 / 6) {
            this.zzc = j14 / 6;
        }
        if (this.zzi == j16) {
            this.zzi = j14;
        }
        this.zzb = j14;
        return this;
    }

    @NonNull
    @Deprecated
    public LocationRequest setMaxWaitTime(long j14) {
        Preconditions.checkArgument(j14 >= 0, "illegal max wait time: %d", Long.valueOf(j14));
        this.zzd = j14;
        return this;
    }

    @NonNull
    @Deprecated
    public LocationRequest setNumUpdates(int i14) {
        if (i14 > 0) {
            this.zzf = i14;
            return this;
        }
        throw new IllegalArgumentException("invalid numUpdates: " + i14);
    }

    @NonNull
    @Deprecated
    public LocationRequest setPriority(int i14) {
        zzae.zza(i14);
        this.zza = i14;
        return this;
    }

    @NonNull
    @Deprecated
    public LocationRequest setSmallestDisplacement(float f14) {
        if (f14 >= 0.0f) {
            this.zzg = f14;
            return this;
        }
        throw new IllegalArgumentException("invalid displacement: " + f14);
    }

    @NonNull
    @Deprecated
    public LocationRequest setWaitForAccurateLocation(boolean z14) {
        this.zzh = z14;
        return this;
    }

    @NonNull
    public String toString() {
        StringBuilder sb4 = new StringBuilder();
        sb4.append("Request[");
        if (isPassive()) {
            sb4.append(zzae.zzb(this.zza));
        } else {
            sb4.append("@");
            if (isBatched()) {
                zzdj.zzb(this.zzb, sb4);
                sb4.append(AgentHeaderCreator.AGENT_DIVIDER);
                zzdj.zzb(this.zzd, sb4);
            } else {
                zzdj.zzb(this.zzb, sb4);
            }
            sb4.append(" ");
            sb4.append(zzae.zzb(this.zza));
        }
        if (isPassive() || this.zzc != this.zzb) {
            sb4.append(", minUpdateInterval=");
            sb4.append(zzf(this.zzc));
        }
        if (this.zzg > MapConstants.DEFAULT_COORDINATE) {
            sb4.append(", minUpdateDistance=");
            sb4.append(this.zzg);
        }
        if (!isPassive() ? this.zzi != this.zzb : this.zzi != Long.MAX_VALUE) {
            sb4.append(", maxUpdateAge=");
            sb4.append(zzf(this.zzi));
        }
        if (this.zze != Long.MAX_VALUE) {
            sb4.append(", duration=");
            zzdj.zzb(this.zze, sb4);
        }
        if (this.zzf != Integer.MAX_VALUE) {
            sb4.append(", maxUpdates=");
            sb4.append(this.zzf);
        }
        if (this.zzk != 0) {
            sb4.append(", ");
            sb4.append(zzai.zza(this.zzk));
        }
        if (this.zzj != 0) {
            sb4.append(", ");
            sb4.append(zzo.zzb(this.zzj));
        }
        if (this.zzh) {
            sb4.append(", waitForAccurateLocation");
        }
        if (this.zzm) {
            sb4.append(", bypass");
        }
        if (this.zzl != null) {
            sb4.append(", moduleId=");
            sb4.append(this.zzl);
        }
        if (!WorkSourceUtil.isEmpty(this.zzn)) {
            sb4.append(", ");
            sb4.append(this.zzn);
        }
        if (this.zzo != null) {
            sb4.append(", impersonation=");
            sb4.append(this.zzo);
        }
        sb4.append(']');
        return sb4.toString();
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i14) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, getPriority());
        SafeParcelWriter.writeLong(parcel, 2, getIntervalMillis());
        SafeParcelWriter.writeLong(parcel, 3, getMinUpdateIntervalMillis());
        SafeParcelWriter.writeInt(parcel, 6, getMaxUpdates());
        SafeParcelWriter.writeFloat(parcel, 7, getMinUpdateDistanceMeters());
        SafeParcelWriter.writeLong(parcel, 8, getMaxUpdateDelayMillis());
        SafeParcelWriter.writeBoolean(parcel, 9, isWaitForAccurateLocation());
        SafeParcelWriter.writeLong(parcel, 10, getDurationMillis());
        SafeParcelWriter.writeLong(parcel, 11, getMaxUpdateAgeMillis());
        SafeParcelWriter.writeInt(parcel, 12, getGranularity());
        SafeParcelWriter.writeInt(parcel, 13, this.zzk);
        SafeParcelWriter.writeString(parcel, 14, this.zzl, false);
        SafeParcelWriter.writeBoolean(parcel, 15, this.zzm);
        SafeParcelWriter.writeParcelable(parcel, 16, this.zzn, i14, false);
        SafeParcelWriter.writeParcelable(parcel, 17, this.zzo, i14, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    public final int zza() {
        return this.zzk;
    }

    @NonNull
    public final WorkSource zzb() {
        return this.zzn;
    }

    public final com.google.android.gms.internal.location.zzd zzc() {
        return this.zzo;
    }

    @Deprecated
    public final String zzd() {
        return this.zzl;
    }

    public final boolean zze() {
        return this.zzm;
    }

    /* compiled from: com.google.android.gms:play-services-location@@21.0.1 */
    public static final class Builder {
        public static final long IMPLICIT_MAX_UPDATE_AGE = -1;
        public static final long IMPLICIT_MIN_UPDATE_INTERVAL = -1;
        private int zza;
        private long zzb;
        private long zzc;
        private long zzd;
        private long zze;
        private int zzf;
        private float zzg;
        private boolean zzh;
        private long zzi;
        private int zzj;
        private int zzk;
        private String zzl;
        private boolean zzm;
        private WorkSource zzn;
        private com.google.android.gms.internal.location.zzd zzo;

        public Builder(int i14, long j14) {
            Preconditions.checkArgument(j14 >= 0, "intervalMillis must be greater than or equal to 0");
            zzae.zza(i14);
            this.zza = i14;
            this.zzb = j14;
            this.zzc = -1L;
            this.zzd = 0L;
            this.zze = Long.MAX_VALUE;
            this.zzf = Integer.MAX_VALUE;
            this.zzg = 0.0f;
            this.zzh = true;
            this.zzi = -1L;
            this.zzj = 0;
            this.zzk = 0;
            this.zzl = null;
            this.zzm = false;
            this.zzn = null;
            this.zzo = null;
        }

        @NonNull
        public LocationRequest build() {
            int i14 = this.zza;
            long j14 = this.zzb;
            long jMin = this.zzc;
            if (jMin == -1) {
                jMin = j14;
            } else if (i14 != 105) {
                jMin = Math.min(jMin, j14);
            }
            long jMax = Math.max(this.zzd, this.zzb);
            long j15 = jMin;
            long j16 = this.zze;
            int i15 = this.zzf;
            float f14 = this.zzg;
            boolean z14 = this.zzh;
            long j17 = this.zzi;
            if (j17 == -1) {
                j17 = this.zzb;
            }
            return new LocationRequest(i14, j14, j15, jMax, Long.MAX_VALUE, j16, i15, f14, z14, j17, this.zzj, this.zzk, this.zzl, this.zzm, new WorkSource(this.zzn), this.zzo);
        }

        @NonNull
        public Builder setDurationMillis(long j14) {
            Preconditions.checkArgument(j14 > 0, "durationMillis must be greater than 0");
            this.zze = j14;
            return this;
        }

        @NonNull
        public Builder setGranularity(int i14) {
            zzo.zza(i14);
            this.zzj = i14;
            return this;
        }

        @NonNull
        public Builder setIntervalMillis(long j14) {
            Preconditions.checkArgument(j14 >= 0, "intervalMillis must be greater than or equal to 0");
            this.zzb = j14;
            return this;
        }

        @NonNull
        public Builder setMaxUpdateAgeMillis(long j14) {
            boolean z14 = true;
            if (j14 != -1 && j14 < 0) {
                z14 = false;
            }
            Preconditions.checkArgument(z14, "maxUpdateAgeMillis must be greater than or equal to 0, or IMPLICIT_MAX_UPDATE_AGE");
            this.zzi = j14;
            return this;
        }

        @NonNull
        public Builder setMaxUpdateDelayMillis(long j14) {
            Preconditions.checkArgument(j14 >= 0, "maxUpdateDelayMillis must be greater than or equal to 0");
            this.zzd = j14;
            return this;
        }

        @NonNull
        public Builder setMaxUpdates(int i14) {
            Preconditions.checkArgument(i14 > 0, "maxUpdates must be greater than 0");
            this.zzf = i14;
            return this;
        }

        @NonNull
        public Builder setMinUpdateDistanceMeters(float f14) {
            Preconditions.checkArgument(f14 >= 0.0f, "minUpdateDistanceMeters must be greater than or equal to 0");
            this.zzg = f14;
            return this;
        }

        @NonNull
        public Builder setMinUpdateIntervalMillis(long j14) {
            boolean z14 = true;
            if (j14 != -1 && j14 < 0) {
                z14 = false;
            }
            Preconditions.checkArgument(z14, "minUpdateIntervalMillis must be greater than or equal to 0, or IMPLICIT_MIN_UPDATE_INTERVAL");
            this.zzc = j14;
            return this;
        }

        @NonNull
        public Builder setPriority(int i14) {
            zzae.zza(i14);
            this.zza = i14;
            return this;
        }

        @NonNull
        public Builder setWaitForAccurateLocation(boolean z14) {
            this.zzh = z14;
            return this;
        }

        @NonNull
        public final Builder zza(boolean z14) {
            this.zzm = z14;
            return this;
        }

        @NonNull
        @Deprecated
        public final Builder zzb(String str) {
            if (Build.VERSION.SDK_INT < 30) {
                this.zzl = str;
            }
            return this;
        }

        @NonNull
        public final Builder zzc(int i14) {
            int i15;
            boolean z14 = true;
            if (i14 == 0 || i14 == 1) {
                i15 = i14;
            } else {
                i15 = 2;
                if (i14 == 2) {
                    i14 = 2;
                } else {
                    z14 = false;
                    i15 = i14;
                }
            }
            Preconditions.checkArgument(z14, "throttle behavior %d must be a ThrottleBehavior.THROTTLE_* constant", Integer.valueOf(i14));
            this.zzk = i15;
            return this;
        }

        @NonNull
        public final Builder zzd(WorkSource workSource) {
            this.zzn = workSource;
            return this;
        }

        public Builder(long j14) {
            Preconditions.checkArgument(j14 >= 0, "intervalMillis must be greater than or equal to 0");
            this.zzb = j14;
            this.zza = 102;
            this.zzc = -1L;
            this.zzd = 0L;
            this.zze = Long.MAX_VALUE;
            this.zzf = Integer.MAX_VALUE;
            this.zzg = 0.0f;
            this.zzh = true;
            this.zzi = -1L;
            this.zzj = 0;
            this.zzk = 0;
            this.zzl = null;
            this.zzm = false;
            this.zzn = null;
            this.zzo = null;
        }

        public Builder(@NonNull LocationRequest locationRequest) {
            this.zza = locationRequest.getPriority();
            this.zzb = locationRequest.getIntervalMillis();
            this.zzc = locationRequest.getMinUpdateIntervalMillis();
            this.zzd = locationRequest.getMaxUpdateDelayMillis();
            this.zze = locationRequest.getDurationMillis();
            this.zzf = locationRequest.getMaxUpdates();
            this.zzg = locationRequest.getMinUpdateDistanceMeters();
            this.zzh = locationRequest.isWaitForAccurateLocation();
            this.zzi = locationRequest.getMaxUpdateAgeMillis();
            this.zzj = locationRequest.getGranularity();
            this.zzk = locationRequest.zza();
            this.zzl = locationRequest.zzd();
            this.zzm = locationRequest.zze();
            this.zzn = locationRequest.zzb();
            this.zzo = locationRequest.zzc();
        }
    }

    @SafeParcelable.Constructor
    public LocationRequest(@SafeParcelable.Param(m49764id = 1) int i14, @SafeParcelable.Param(m49764id = 2) long j14, @SafeParcelable.Param(m49764id = 3) long j15, @SafeParcelable.Param(m49764id = 8) long j16, @SafeParcelable.RemovedParam(defaultValueUnchecked = "Long.MAX_VALUE", m49765id = 5) long j17, @SafeParcelable.Param(m49764id = 10) long j18, @SafeParcelable.Param(m49764id = 6) int i15, @SafeParcelable.Param(m49764id = 7) float f14, @SafeParcelable.Param(m49764id = 9) boolean z14, @SafeParcelable.Param(m49764id = 11) long j19, @SafeParcelable.Param(m49764id = 12) int i16, @SafeParcelable.Param(m49764id = 13) int i17, @SafeParcelable.Param(m49764id = 14) String str, @SafeParcelable.Param(m49764id = 15) boolean z15, @SafeParcelable.Param(m49764id = 16) WorkSource workSource, @SafeParcelable.Param(m49764id = 17) com.google.android.gms.internal.location.zzd zzdVar) {
        this.zza = i14;
        this.zzb = j14;
        this.zzc = j15;
        this.zzd = j16;
        this.zze = j17 == Long.MAX_VALUE ? j18 : Math.min(Math.max(1L, j17 - SystemClock.elapsedRealtime()), j18);
        this.zzf = i15;
        this.zzg = f14;
        this.zzh = z14;
        this.zzi = j19 != -1 ? j19 : j14;
        this.zzj = i16;
        this.zzk = i17;
        this.zzl = str;
        this.zzm = z15;
        this.zzn = workSource;
        this.zzo = zzdVar;
    }
}
