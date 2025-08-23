package com.google.android.gms.auth.api.phone;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.internal.ReflectedParcelable;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import kotlin.Metadata;
import kotlin.jvm.JvmField;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: com.google.android.gms:play-services-auth-api-phone@@18.2.0 */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0007\u0018\u0000 \u00152\u00020\u00012\u00020\u0002:\u0001\u0015B1\b\u0007\u0012\b\b\u0001\u0010\u0003\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0004\u0012\b\b\u0001\u0010\u0007\u001a\u00020\u0004¢\u0006\u0004\b\b\u0010\tJ\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016R\u0016\u0010\u0003\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0016\u0010\u0005\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0016\u0010\u0006\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000bR\u0016\u0010\u0007\u001a\u00020\u00048\u0006X\u0087\u0004¢\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000b¨\u0006\u0016"}, m122960d2 = {"Lcom/google/android/gms/auth/api/phone/IncomingCallRetrieverRequest;", "Lcom/google/android/gms/common/internal/safeparcel/AbstractSafeParcelable;", "Lcom/google/android/gms/common/internal/ReflectedParcelable;", "countryCode", "", "prefix", "startRange", "endRange", "<init>", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getCountryCode", "()Ljava/lang/String;", "getPrefix", "getStartRange", "getEndRange", "writeToParcel", "", "dest", "Landroid/os/Parcel;", "flags", "", "Companion", "java.com.google.android.gmscore.integ.client.auth-api-phone_auth-api-phone"}, m122961k = 1, m122962mv = {2, 1, 0}, m122964xi = 48)
@SafeParcelable.Class(creator = "IncomingCallRetrieverRequestCreator")
/* loaded from: classes10.dex */
public final class IncomingCallRetrieverRequest extends AbstractSafeParcelable implements ReflectedParcelable {

    @SafeParcelable.Field(getter = "getCountryCode", m49763id = 1)
    @NotNull
    private final String zza;

    @SafeParcelable.Field(getter = "getPrefix", m49763id = 2)
    @NotNull
    private final String zzb;

    @SafeParcelable.Field(getter = "getStartRange", m49763id = 3)
    @NotNull
    private final String zzc;

    @SafeParcelable.Field(getter = "getEndRange", m49763id = 4)
    @NotNull
    private final String zzd;

    @JvmField
    @NotNull
    public static final Parcelable.Creator<IncomingCallRetrieverRequest> CREATOR = new zza();

    @SafeParcelable.Constructor
    public IncomingCallRetrieverRequest(@NonNull @SafeParcelable.Param(m49764id = 1) String countryCode, @NonNull @SafeParcelable.Param(m49764id = 2) String prefix, @NonNull @SafeParcelable.Param(m49764id = 3) String startRange, @NonNull @SafeParcelable.Param(m49764id = 4) String endRange) {
        Intrinsics.checkNotNullParameter(countryCode, "countryCode");
        Intrinsics.checkNotNullParameter(prefix, "prefix");
        Intrinsics.checkNotNullParameter(startRange, "startRange");
        Intrinsics.checkNotNullParameter(endRange, "endRange");
        this.zza = countryCode;
        this.zzb = prefix;
        this.zzc = startRange;
        this.zzd = endRange;
    }

    @NotNull
    /* renamed from: getCountryCode, reason: from getter */
    public final String getZza() {
        return this.zza;
    }

    @NotNull
    /* renamed from: getEndRange, reason: from getter */
    public final String getZzd() {
        return this.zzd;
    }

    @NotNull
    /* renamed from: getPrefix, reason: from getter */
    public final String getZzb() {
        return this.zzb;
    }

    @NotNull
    /* renamed from: getStartRange, reason: from getter */
    public final String getZzc() {
        return this.zzc;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel dest, int flags) {
        Intrinsics.checkNotNullParameter(dest, "dest");
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(dest);
        SafeParcelWriter.writeString(dest, 1, getZza(), false);
        SafeParcelWriter.writeString(dest, 2, getZzb(), false);
        SafeParcelWriter.writeString(dest, 3, getZzc(), false);
        SafeParcelWriter.writeString(dest, 4, getZzd(), false);
        SafeParcelWriter.finishObjectHeader(dest, iBeginObjectHeader);
    }
}
