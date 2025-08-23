package com.google.android.gms.auth.api.signin.internal;

import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: com.google.android.gms:play-services-auth@@21.3.0 */
/* loaded from: classes10.dex */
public abstract class zbo extends com.google.android.gms.internal.p828authapi.zbb implements zbp {
    public zbo() {
        super("com.google.android.gms.auth.api.signin.internal.IRevocationService");
    }

    @Override // com.google.android.gms.internal.p828authapi.zbb
    public final boolean zba(int i14, Parcel parcel, Parcel parcel2, int i15) throws RemoteException {
        if (i14 == 1) {
            zbc();
        } else {
            if (i14 != 2) {
                return false;
            }
            zbb();
        }
        return true;
    }
}
