package cl3;

import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;
import androidx.annotation.NonNull;
import com.google.android.gms.internal.engage.zza;
import com.google.android.gms.internal.engage.zzb;
import com.google.android.gms.internal.engage.zzc;

/* compiled from: com.google.android.engage:engage-core@@1.5.6 */
/* renamed from: cl3.a */
/* loaded from: classes10.dex */
public interface InterfaceC8377a extends IInterface {

    /* compiled from: com.google.android.engage:engage-core@@1.5.6 */
    /* renamed from: cl3.a$a */
    public static abstract class a extends zzb implements InterfaceC8377a {

        /* compiled from: com.google.android.engage:engage-core@@1.5.6 */
        /* renamed from: cl3.a$a$a, reason: collision with other inner class name */
        public static class C89359a extends zza implements InterfaceC8377a {
            public C89359a(IBinder iBinder) {
                super(iBinder, "com.google.android.engage.protocol.IAppEngageService");
            }

            @Override // cl3.InterfaceC8377a
            /* renamed from: E */
            public void mo34259E(@NonNull Bundle bundle, @NonNull InterfaceC8378b interfaceC8378b) throws RemoteException {
                Parcel parcelZza = zza();
                zzc.zzc(parcelZza, bundle);
                zzc.zzd(parcelZza, interfaceC8378b);
                zzb(3, parcelZza);
            }

            @Override // cl3.InterfaceC8377a
            /* renamed from: q */
            public void mo34260q(@NonNull Bundle bundle, @NonNull InterfaceC8380d interfaceC8380d) throws RemoteException {
                Parcel parcelZza = zza();
                zzc.zzc(parcelZza, bundle);
                zzc.zzd(parcelZza, interfaceC8380d);
                zzb(1, parcelZza);
            }

            @Override // cl3.InterfaceC8377a
            /* renamed from: s */
            public void mo34261s(@NonNull Bundle bundle, @NonNull InterfaceC8381e interfaceC8381e) throws RemoteException {
                Parcel parcelZza = zza();
                zzc.zzc(parcelZza, bundle);
                zzc.zzd(parcelZza, interfaceC8381e);
                zzb(4, parcelZza);
            }

            @Override // cl3.InterfaceC8377a
            /* renamed from: w */
            public void mo34262w(@NonNull Bundle bundle, @NonNull InterfaceC8379c interfaceC8379c) throws RemoteException {
                Parcel parcelZza = zza();
                zzc.zzc(parcelZza, bundle);
                zzc.zzd(parcelZza, interfaceC8379c);
                zzb(2, parcelZza);
            }
        }

        @NonNull
        /* renamed from: S */
        public static InterfaceC8377a m34263S(@NonNull IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("com.google.android.engage.protocol.IAppEngageService");
            return iInterfaceQueryLocalInterface instanceof InterfaceC8377a ? (InterfaceC8377a) iInterfaceQueryLocalInterface : new C89359a(iBinder);
        }
    }

    /* renamed from: E */
    void mo34259E(@NonNull Bundle bundle, @NonNull InterfaceC8378b interfaceC8378b) throws RemoteException;

    /* renamed from: q */
    void mo34260q(@NonNull Bundle bundle, @NonNull InterfaceC8380d interfaceC8380d) throws RemoteException;

    /* renamed from: s */
    void mo34261s(@NonNull Bundle bundle, @NonNull InterfaceC8381e interfaceC8381e) throws RemoteException;

    /* renamed from: w */
    void mo34262w(@NonNull Bundle bundle, @NonNull InterfaceC8379c interfaceC8379c) throws RemoteException;
}
