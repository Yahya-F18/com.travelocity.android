package com.google.android.gms.auth.api.proxy;

import android.app.PendingIntent;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdkWithMembers;
import com.google.android.gms.common.internal.ShowFirstParty;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/* compiled from: com.google.android.gms:play-services-auth-base@@18.0.10 */
@ShowFirstParty
@KeepForSdkWithMembers
@SafeParcelable.Class(creator = "ProxyResponseCreator")
/* loaded from: classes10.dex */
public class ProxyResponse extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<ProxyResponse> CREATOR = new zzb();
    public static final int STATUS_CODE_NO_CONNECTION = -1;

    @NonNull
    @SafeParcelable.Field(m49763id = 5)
    public final byte[] body;

    @SafeParcelable.Field(m49763id = 1)
    public final int googlePlayServicesStatusCode;

    @NonNull
    @SafeParcelable.Field(m49763id = 2)
    public final PendingIntent recoveryAction;

    @SafeParcelable.Field(m49763id = 3)
    public final int statusCode;

    @SafeParcelable.VersionField(m49766id = 1000)
    final int zza;

    @SafeParcelable.Field(m49763id = 4)
    final Bundle zzb;

    @SafeParcelable.Constructor
    public ProxyResponse(@SafeParcelable.Param(m49764id = 1000) int i14, @SafeParcelable.Param(m49764id = 1) int i15, @SafeParcelable.Param(m49764id = 2) PendingIntent pendingIntent, @SafeParcelable.Param(m49764id = 3) int i16, @SafeParcelable.Param(m49764id = 4) Bundle bundle, @SafeParcelable.Param(m49764id = 5) byte[] bArr) {
        this.zza = i14;
        this.googlePlayServicesStatusCode = i15;
        this.statusCode = i16;
        this.zzb = bundle;
        this.body = bArr;
        this.recoveryAction = pendingIntent;
    }

    @NonNull
    public static ProxyResponse createErrorProxyResponse(int i14, @NonNull PendingIntent pendingIntent, int i15, @NonNull Map<String, String> map, @NonNull byte[] bArr) {
        return new ProxyResponse(1, i14, pendingIntent, i15, zza(map), bArr);
    }

    private static Bundle zza(Map map) {
        Bundle bundle = new Bundle();
        if (map != null) {
            for (Map.Entry entry : map.entrySet()) {
                bundle.putString((String) entry.getKey(), (String) entry.getValue());
            }
        }
        return bundle;
    }

    @NonNull
    public Map<String, String> getHeaders() {
        if (this.zzb == null) {
            return Collections.EMPTY_MAP;
        }
        HashMap map = new HashMap();
        for (String str : this.zzb.keySet()) {
            map.put(str, this.zzb.getString(str));
        }
        return map;
    }

    @Override // android.os.Parcelable
    public void writeToParcel(@NonNull Parcel parcel, int i14) {
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, this.googlePlayServicesStatusCode);
        SafeParcelWriter.writeParcelable(parcel, 2, this.recoveryAction, i14, false);
        SafeParcelWriter.writeInt(parcel, 3, this.statusCode);
        SafeParcelWriter.writeBundle(parcel, 4, this.zzb, false);
        SafeParcelWriter.writeByteArray(parcel, 5, this.body, false);
        SafeParcelWriter.writeInt(parcel, 1000, this.zza);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    public ProxyResponse(int i14, @NonNull PendingIntent pendingIntent, int i15, @NonNull Bundle bundle, @NonNull byte[] bArr) {
        this(1, i14, pendingIntent, i15, bundle, bArr);
    }

    public ProxyResponse(int i14, @NonNull Map<String, String> map, @NonNull byte[] bArr) {
        this(1, 0, null, i14, zza(map), bArr);
    }
}
