package android.support.v4.media.session;

import android.os.Binder;
import android.os.Bundle;
import android.os.IBinder;
import android.os.IInterface;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.RemoteException;
import android.support.v4.media.MediaMetadataCompat;
import android.support.v4.media.session.MediaSessionCompat;
import android.text.TextUtils;
import java.util.List;

/* compiled from: IMediaControllerCallback.java */
/* renamed from: android.support.v4.media.session.a */
/* loaded from: classes.dex */
public interface InterfaceC1483a extends IInterface {

    /* compiled from: IMediaControllerCallback.java */
    /* renamed from: android.support.v4.media.session.a$b */
    public static class b {
        /* renamed from: b */
        public static <T> T m4748b(Parcel parcel, Parcelable.Creator<T> creator) {
            if (parcel.readInt() != 0) {
                return creator.createFromParcel(parcel);
            }
            return null;
        }
    }

    /* renamed from: C */
    void mo4686C(int i14) throws RemoteException;

    /* renamed from: G */
    void mo4671G(ParcelableVolumeInfo parcelableVolumeInfo) throws RemoteException;

    /* renamed from: H */
    void mo4672H(Bundle bundle) throws RemoteException;

    /* renamed from: K */
    void mo4687K(boolean z14) throws RemoteException;

    /* renamed from: L */
    void mo4688L(boolean z14) throws RemoteException;

    /* renamed from: M */
    void mo4673M(CharSequence charSequence) throws RemoteException;

    /* renamed from: R */
    void mo4689R(PlaybackStateCompat playbackStateCompat) throws RemoteException;

    /* renamed from: b */
    void mo4690b(String str, Bundle bundle) throws RemoteException;

    /* renamed from: e */
    void mo4691e() throws RemoteException;

    /* renamed from: f */
    void mo4674f(List<MediaSessionCompat.QueueItem> list) throws RemoteException;

    /* renamed from: j */
    void mo4675j() throws RemoteException;

    void onRepeatModeChanged(int i14) throws RemoteException;

    /* renamed from: z */
    void mo4676z(MediaMetadataCompat mediaMetadataCompat) throws RemoteException;

    /* compiled from: IMediaControllerCallback.java */
    /* renamed from: android.support.v4.media.session.a$a */
    public static abstract class a extends Binder implements InterfaceC1483a {
        public a() {
            attachInterface(this, "android.support.v4.media.session.IMediaControllerCallback");
        }

        @Override // android.os.Binder
        public boolean onTransact(int i14, Parcel parcel, Parcel parcel2, int i15) throws RemoteException {
            if (i14 >= 1 && i14 <= 16777215) {
                parcel.enforceInterface("android.support.v4.media.session.IMediaControllerCallback");
            }
            if (i14 == 1598968902) {
                parcel2.writeString("android.support.v4.media.session.IMediaControllerCallback");
                return true;
            }
            switch (i14) {
                case 1:
                    mo4690b(parcel.readString(), (Bundle) b.m4748b(parcel, Bundle.CREATOR));
                    return true;
                case 2:
                    mo4675j();
                    return true;
                case 3:
                    mo4689R((PlaybackStateCompat) b.m4748b(parcel, PlaybackStateCompat.CREATOR));
                    return true;
                case 4:
                    mo4676z((MediaMetadataCompat) b.m4748b(parcel, MediaMetadataCompat.CREATOR));
                    return true;
                case 5:
                    mo4674f(parcel.createTypedArrayList(MediaSessionCompat.QueueItem.CREATOR));
                    return true;
                case 6:
                    mo4673M((CharSequence) b.m4748b(parcel, TextUtils.CHAR_SEQUENCE_CREATOR));
                    return true;
                case 7:
                    mo4672H((Bundle) b.m4748b(parcel, Bundle.CREATOR));
                    return true;
                case 8:
                    mo4671G((ParcelableVolumeInfo) b.m4748b(parcel, ParcelableVolumeInfo.CREATOR));
                    return true;
                case 9:
                    onRepeatModeChanged(parcel.readInt());
                    return true;
                case 10:
                    mo4688L(parcel.readInt() != 0);
                    return true;
                case 11:
                    mo4687K(parcel.readInt() != 0);
                    return true;
                case 12:
                    mo4686C(parcel.readInt());
                    return true;
                case 13:
                    mo4691e();
                    return true;
                default:
                    return super.onTransact(i14, parcel, parcel2, i15);
            }
        }

        @Override // android.os.IInterface
        public IBinder asBinder() {
            return this;
        }
    }
}
