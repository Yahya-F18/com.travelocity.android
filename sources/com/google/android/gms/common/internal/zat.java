package com.google.android.gms.common.internal;

import android.accounts.Account;
import android.os.Parcel;
import android.os.Parcelable;
import com.google.android.gms.auth.api.signin.GoogleSignInAccount;
import com.google.android.gms.common.internal.safeparcel.AbstractSafeParcelable;
import com.google.android.gms.common.internal.safeparcel.SafeParcelWriter;
import com.google.android.gms.common.internal.safeparcel.SafeParcelable;

/* compiled from: com.google.android.gms:play-services-base@@18.4.0 */
@SafeParcelable.Class(creator = "ResolveAccountRequestCreator")
/* loaded from: classes10.dex */
public final class zat extends AbstractSafeParcelable {
    public static final Parcelable.Creator<zat> CREATOR = new zau();

    @SafeParcelable.VersionField(m49766id = 1)
    final int zaa;

    @SafeParcelable.Field(getter = "getAccount", m49763id = 2)
    private final Account zab;

    @SafeParcelable.Field(getter = "getSessionId", m49763id = 3)
    private final int zac;

    @SafeParcelable.Field(getter = "getSignInAccountHint", m49763id = 4)
    private final GoogleSignInAccount zad;

    @SafeParcelable.Constructor
    public zat(@SafeParcelable.Param(m49764id = 1) int i14, @SafeParcelable.Param(m49764id = 2) Account account, @SafeParcelable.Param(m49764id = 3) int i15, @SafeParcelable.Param(m49764id = 4) GoogleSignInAccount googleSignInAccount) {
        this.zaa = i14;
        this.zab = account;
        this.zac = i15;
        this.zad = googleSignInAccount;
    }

    @Override // android.os.Parcelable
    public final void writeToParcel(Parcel parcel, int i14) {
        int i15 = this.zaa;
        int iBeginObjectHeader = SafeParcelWriter.beginObjectHeader(parcel);
        SafeParcelWriter.writeInt(parcel, 1, i15);
        SafeParcelWriter.writeParcelable(parcel, 2, this.zab, i14, false);
        SafeParcelWriter.writeInt(parcel, 3, this.zac);
        SafeParcelWriter.writeParcelable(parcel, 4, this.zad, i14, false);
        SafeParcelWriter.finishObjectHeader(parcel, iBeginObjectHeader);
    }

    public zat(Account account, int i14, GoogleSignInAccount googleSignInAccount) {
        this(2, account, i14, googleSignInAccount);
    }
}
