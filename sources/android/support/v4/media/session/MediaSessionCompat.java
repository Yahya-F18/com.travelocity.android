package android.support.v4.media.session;

import android.annotation.SuppressLint;
import android.media.MediaDescription;
import android.media.session.MediaSession;
import android.os.BadParcelableException;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.ResultReceiver;
import android.support.v4.media.MediaDescriptionCompat;
import android.util.Log;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import p233f8.InterfaceC26513c;

/* loaded from: classes.dex */
public class MediaSessionCompat {

    /* renamed from: a */
    public final MediaControllerCompat f7204a;

    @SuppressLint({"BanParcelableUsage"})
    public static final class ResultReceiverWrapper implements Parcelable {
        public static final Parcelable.Creator<ResultReceiverWrapper> CREATOR = new C1476a();

        /* renamed from: d */
        public ResultReceiver f7208d;

        /* renamed from: android.support.v4.media.session.MediaSessionCompat$ResultReceiverWrapper$a */
        public class C1476a implements Parcelable.Creator<ResultReceiverWrapper> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public ResultReceiverWrapper createFromParcel(Parcel parcel) {
                return new ResultReceiverWrapper(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public ResultReceiverWrapper[] newArray(int i14) {
                return new ResultReceiverWrapper[i14];
            }
        }

        public ResultReceiverWrapper(Parcel parcel) {
            this.f7208d = (ResultReceiver) ResultReceiver.CREATOR.createFromParcel(parcel);
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i14) {
            this.f7208d.writeToParcel(parcel, i14);
        }
    }

    @SuppressLint({"BanParcelableUsage"})
    public static final class Token implements Parcelable {
        public static final Parcelable.Creator<Token> CREATOR = new C1477a();

        /* renamed from: d */
        public final Object f7209d;

        /* renamed from: e */
        public final Object f7210e;

        /* renamed from: f */
        public InterfaceC1484b f7211f;

        /* renamed from: g */
        public InterfaceC26513c f7212g;

        /* renamed from: android.support.v4.media.session.MediaSessionCompat$Token$a */
        public class C1477a implements Parcelable.Creator<Token> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public Token createFromParcel(Parcel parcel) {
                return new Token(parcel.readParcelable(null));
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public Token[] newArray(int i14) {
                return new Token[i14];
            }
        }

        public Token(Object obj) {
            this(obj, null, null);
        }

        /* renamed from: a */
        public static Token m4704a(Object obj) {
            return m4705b(obj, null);
        }

        /* renamed from: b */
        public static Token m4705b(Object obj, InterfaceC1484b interfaceC1484b) {
            if (obj == null) {
                return null;
            }
            if (obj instanceof MediaSession.Token) {
                return new Token(obj, interfaceC1484b);
            }
            throw new IllegalArgumentException("token is not a valid MediaSession.Token object");
        }

        /* renamed from: c */
        public InterfaceC1484b m4706c() {
            InterfaceC1484b interfaceC1484b;
            synchronized (this.f7209d) {
                interfaceC1484b = this.f7211f;
            }
            return interfaceC1484b;
        }

        /* renamed from: d */
        public Object m4707d() {
            return this.f7210e;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        /* renamed from: e */
        public void m4708e(InterfaceC1484b interfaceC1484b) {
            synchronized (this.f7209d) {
                this.f7211f = interfaceC1484b;
            }
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Token)) {
                return false;
            }
            Token token = (Token) obj;
            Object obj2 = this.f7210e;
            if (obj2 == null) {
                return token.f7210e == null;
            }
            Object obj3 = token.f7210e;
            if (obj3 == null) {
                return false;
            }
            return obj2.equals(obj3);
        }

        /* renamed from: f */
        public void m4709f(InterfaceC26513c interfaceC26513c) {
            synchronized (this.f7209d) {
                this.f7212g = interfaceC26513c;
            }
        }

        public int hashCode() {
            Object obj = this.f7210e;
            if (obj == null) {
                return 0;
            }
            return obj.hashCode();
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i14) {
            parcel.writeParcelable((Parcelable) this.f7210e, i14);
        }

        public Token(Object obj, InterfaceC1484b interfaceC1484b) {
            this(obj, interfaceC1484b, null);
        }

        public Token(Object obj, InterfaceC1484b interfaceC1484b, InterfaceC26513c interfaceC26513c) {
            this.f7209d = new Object();
            this.f7210e = obj;
            this.f7211f = interfaceC1484b;
            this.f7212g = interfaceC26513c;
        }
    }

    /* renamed from: a */
    public static void m4692a(Bundle bundle) {
        if (bundle != null) {
            bundle.setClassLoader(MediaSessionCompat.class.getClassLoader());
        }
    }

    /* renamed from: c */
    public static Bundle m4693c(Bundle bundle) {
        if (bundle == null) {
            return null;
        }
        m4692a(bundle);
        try {
            bundle.isEmpty();
            return bundle;
        } catch (BadParcelableException unused) {
            Log.e("MediaSessionCompat", "Could not unparcel the data.");
            return null;
        }
    }

    /* renamed from: b */
    public MediaControllerCompat m4694b() {
        return this.f7204a;
    }

    @SuppressLint({"BanParcelableUsage"})
    public static final class QueueItem implements Parcelable {
        public static final Parcelable.Creator<QueueItem> CREATOR = new C1474a();

        /* renamed from: d */
        public final MediaDescriptionCompat f7205d;

        /* renamed from: e */
        public final long f7206e;

        /* renamed from: f */
        public MediaSession.QueueItem f7207f;

        /* renamed from: android.support.v4.media.session.MediaSessionCompat$QueueItem$a */
        public class C1474a implements Parcelable.Creator<QueueItem> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public QueueItem createFromParcel(Parcel parcel) {
                return new QueueItem(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public QueueItem[] newArray(int i14) {
                return new QueueItem[i14];
            }
        }

        /* renamed from: android.support.v4.media.session.MediaSessionCompat$QueueItem$b */
        public static class C1475b {
            /* renamed from: a */
            public static MediaSession.QueueItem m4699a(MediaDescription mediaDescription, long j14) {
                return new MediaSession.QueueItem(mediaDescription, j14);
            }

            /* renamed from: b */
            public static MediaDescription m4700b(MediaSession.QueueItem queueItem) {
                return queueItem.getDescription();
            }

            /* renamed from: c */
            public static long m4701c(MediaSession.QueueItem queueItem) {
                return queueItem.getQueueId();
            }
        }

        public QueueItem(MediaSession.QueueItem queueItem, MediaDescriptionCompat mediaDescriptionCompat, long j14) {
            if (mediaDescriptionCompat == null) {
                throw new IllegalArgumentException("Description cannot be null");
            }
            if (j14 == -1) {
                throw new IllegalArgumentException("Id cannot be QueueItem.UNKNOWN_ID");
            }
            this.f7205d = mediaDescriptionCompat;
            this.f7206e = j14;
            this.f7207f = queueItem;
        }

        /* renamed from: a */
        public static QueueItem m4695a(Object obj) {
            if (obj == null) {
                return null;
            }
            MediaSession.QueueItem queueItem = (MediaSession.QueueItem) obj;
            return new QueueItem(queueItem, MediaDescriptionCompat.m4629a(C1475b.m4700b(queueItem)), C1475b.m4701c(queueItem));
        }

        /* renamed from: b */
        public static List<QueueItem> m4696b(List<?> list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(list.size());
            Iterator<?> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(m4695a(it.next()));
            }
            return arrayList;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        public String toString() {
            return "MediaSession.QueueItem {Description=" + this.f7205d + ", Id=" + this.f7206e + " }";
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i14) {
            this.f7205d.writeToParcel(parcel, i14);
            parcel.writeLong(this.f7206e);
        }

        public QueueItem(Parcel parcel) {
            this.f7205d = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
            this.f7206e = parcel.readLong();
        }
    }
}
