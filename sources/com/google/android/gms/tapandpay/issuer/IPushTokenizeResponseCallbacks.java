package com.google.android.gms.tapandpay.issuer;

import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.NonNull;

/* compiled from: com.google.android.gms:play-services-tapandpay@@18.3.3 */
/* loaded from: classes10.dex */
public interface IPushTokenizeResponseCallbacks extends IInterface {

    /* compiled from: com.google.android.gms:play-services-tapandpay@@18.3.3 */
    public static abstract class Stub extends com.google.android.gms.internal.tapandpay.zzb implements IPushTokenizeResponseCallbacks {

        /* compiled from: com.google.android.gms:play-services-tapandpay@@18.3.3 */
        public static class Proxy extends com.google.android.gms.internal.tapandpay.zza implements IPushTokenizeResponseCallbacks {
            public Proxy(IBinder iBinder) {
                super(iBinder, "com.google.android.gms.tapandpay.issuer.IPushTokenizeResponseCallbacks");
            }

            @Override // com.google.android.gms.tapandpay.issuer.IPushTokenizeResponseCallbacks
            public void onError(int i14) throws RemoteException {
                Parcel parcelZza = zza();
                parcelZza.writeInt(i14);
                zzc(4, parcelZza);
            }

            @Override // com.google.android.gms.tapandpay.issuer.IPushTokenizeResponseCallbacks
            public void onPaymentCredentialsResponse(@NonNull GetPaymentCredentialsResponse getPaymentCredentialsResponse) throws RemoteException {
                Parcel parcelZza = zza();
                com.google.android.gms.internal.tapandpay.zzc.zzc(parcelZza, getPaymentCredentialsResponse);
                zzc(3, parcelZza);
            }

            @Override // com.google.android.gms.tapandpay.issuer.IPushTokenizeResponseCallbacks
            public void onWalletAvailableResponse(boolean z14) throws RemoteException {
                Parcel parcelZza = zza();
                int i14 = com.google.android.gms.internal.tapandpay.zzc.zza;
                parcelZza.writeInt(z14 ? 1 : 0);
                zzc(2, parcelZza);
            }
        }

        public Stub() {
            super("com.google.android.gms.tapandpay.issuer.IPushTokenizeResponseCallbacks");
        }

        @NonNull
        public static IPushTokenizeResponseCallbacks asInterface(@NonNull IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.gms.tapandpay.issuer.IPushTokenizeResponseCallbacks");
            return iInterfaceQueryLocalInterface instanceof IPushTokenizeResponseCallbacks ? (IPushTokenizeResponseCallbacks) iInterfaceQueryLocalInterface : new Proxy(iBinder);
        }

        @Override // com.google.android.gms.internal.tapandpay.zzb
        public boolean dispatchTransaction(int i14, @NonNull Parcel parcel, @NonNull Parcel parcel2, int i15) throws RemoteException {
            if (i14 == 2) {
                boolean zZze = com.google.android.gms.internal.tapandpay.zzc.zze(parcel);
                com.google.android.gms.internal.tapandpay.zzc.zzb(parcel);
                onWalletAvailableResponse(zZze);
                return true;
            }
            if (i14 == 3) {
                GetPaymentCredentialsResponse getPaymentCredentialsResponse = (GetPaymentCredentialsResponse) com.google.android.gms.internal.tapandpay.zzc.zza(parcel, GetPaymentCredentialsResponse.CREATOR);
                com.google.android.gms.internal.tapandpay.zzc.zzb(parcel);
                onPaymentCredentialsResponse(getPaymentCredentialsResponse);
                return true;
            }
            if (i14 != 4) {
                return false;
            }
            int i16 = parcel.readInt();
            com.google.android.gms.internal.tapandpay.zzc.zzb(parcel);
            onError(i16);
            return true;
        }
    }

    void onError(int i14) throws RemoteException;

    void onPaymentCredentialsResponse(@NonNull GetPaymentCredentialsResponse getPaymentCredentialsResponse) throws RemoteException;

    void onWalletAvailableResponse(boolean z14) throws RemoteException;
}
