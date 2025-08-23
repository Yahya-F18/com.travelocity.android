package com.google.android.gms.common.internal;

import android.os.Parcel;
import android.os.Parcelable;
import androidx.annotation.NonNull;
import com.google.android.gms.common.annotation.KeepForSdk;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
@KeepForSdk
@SafeParcelable.Class(creator = "MethodInvocationCreator")
/* loaded from: classes10.dex */
public class MethodInvocation extends AbstractSafeParcelable {

    @NonNull
    public static final Parcelable.Creator<MethodInvocation> CREATOR = new zan();

    @SafeParcelable.Field(getter = "getMethodKey", m49763id = 1)
    private final int zaa;

    @SafeParcelable.Field(getter = "getResultStatusCode", m49763id = 2)
    private final int zab;

    @SafeParcelable.Field(getter = "getConnectionResultStatusCode", m49763id = 3)
    private final int zac;

    @SafeParcelable.Field(getter = "getStartTimeMillis", m49763id = 4)
    private final long zad;

    @SafeParcelable.Field(getter = "getEndTimeMillis", m49763id = 5)
    private final long zae;

    @SafeParcelable.Field(getter = "getCallingModuleId", m49763id = 6)
    private final String zaf;

    @SafeParcelable.Field(getter = "getCallingEntryPoint", m49763id = 7)
    private final String zag;

    @SafeParcelable.Field(defaultValue = "0", getter = "getServiceId", m49763id = 8)
    private final int zah;

    @SafeParcelable.Field(defaultValue = "-1", getter = "getLatencyMillis", m49763id = 9)
    private final int zai;

    @KeepForSdk
    @Deprecated
    public MethodInvocation(int i14, int i15, int i16, long j14, long j15, String str, String str2, int i17) {
        this(i14, i15, i16, j14, j15, str, str2, i17, -1);
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(@NonNull Parcel parcel, int i14) {
        int i15 = this.zaa;
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, i15);
        SafeParcelWriter.writeInt(parcel, 2, this.zab);
        SafeParcelWriter.writeInt(parcel, 3, this.zac);
        SafeParcelWriter.writeLong(parcel, 4, this.zad);
        SafeParcelWriter.writeLong(parcel, 5, this.zae);
        SafeParcelWriter.writeString(parcel, 6, this.zaf, false);
        SafeParcelWriter.writeString(parcel, 7, this.zag, false);
        SafeParcelWriter.writeInt(parcel, 8, this.zah);
        SafeParcelWriter.writeInt(parcel, 9, this.zai);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    @SafeParcelable.Constructor
    public MethodInvocation(@SafeParcelable.Param(m49764id = 1) int i14, @SafeParcelable.Param(m49764id = 2) int i15, @SafeParcelable.Param(m49764id = 3) int i16, @SafeParcelable.Param(m49764id = 4) long j14, @SafeParcelable.Param(m49764id = 5) long j15, @SafeParcelable.Param(m49764id = 6) String str, @SafeParcelable.Param(m49764id = 7) String str2, @SafeParcelable.Param(m49764id = 8) int i17, @SafeParcelable.Param(m49764id = 9) int i18) {
        this.zaa = i14;
        this.zab = i15;
        this.zac = i16;
        this.zad = j14;
        this.zae = j15;
        this.zaf = str;
        this.zag = str2;
        this.zah = i17;
        this.zai = i18;
    }
}
