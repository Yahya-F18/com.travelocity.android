package android.support.v4.media.session;

import android.os.Binder;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.RemoteException;

/* compiled from: IMediaSession.java */
/* renamed from: android.support.v4.media.session.b */
/* loaded from: classes.dex */
public interface InterfaceC1484b extends IInterface {

    /* compiled from: IMediaSession.java */
    /* renamed from: android.support.v4.media.session.b$a */
    public static abstract class a extends Binder implements InterfaceC1484b {

        /* compiled from: IMediaSession.java */
        /* renamed from: android.support.v4.media.session.b$a$a, reason: collision with other inner class name */
        public static class C89059a implements InterfaceC1484b {

            /* renamed from: e */
            public IBinder f7235e;

            public C89059a(IBinder iBinder) {
                this.f7235e = iBinder;
            }

            @Override // android.os.IInterface
            public IBinder asBinder() {
                return this.f7235e;
            }

            @Override // android.support.v4.media.session.InterfaceC1484b
            /* renamed from: l */
            public void mo4749l(InterfaceC1483a interfaceC1483a) throws RemoteException {
                Parcel parcelObtain = Parcel.obtain();
                Parcel parcelObtain2 = Parcel.obtain();
                try {
                    parcelObtain.writeInterfaceToken("android.support.v4.media.session.IMediaSession");
                    parcelObtain.writeStrongInterface(interfaceC1483a);
                    this.f7235e.transact(3, parcelObtain, parcelObtain2, 0);
                    parcelObtain2.readException();
                } finally {
                    parcelObtain2.recycle();
                    parcelObtain.recycle();
                }
            }
        }

        /* renamed from: S */
        public static InterfaceC1484b m4750S(IBinder iBinder) {
            if (iBinder == null) {
                return null;
            }
            IInterface iInterfaceQueryLocalInterface = iBinder.queryLocalInterface("android.support.v4.media.session.IMediaSession");
            return (iInterfaceQueryLocalInterface == null || !(iInterfaceQueryLocalInterface instanceof InterfaceC1484b)) ? new C89059a(iBinder) : (InterfaceC1484b) iInterfaceQueryLocalInterface;
        }
    }

    /* renamed from: l */
    void mo4749l(InterfaceC1483a interfaceC1483a) throws RemoteException;
}
