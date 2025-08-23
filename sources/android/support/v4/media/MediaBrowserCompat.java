package android.support.v4.media;

import android.annotation.SuppressLint;
import android.content.ComponentName;
import android.content.Context;
import android.media.MediaDescription;
import android.media.browse.MediaBrowser;
import android.os.BadParcelableException;
import android.os.Binder;
import android.os.Bundle;
import android.os.Handler;
import android.os.IBinder;
import android.os.Message;
import android.os.Messenger;
import android.os.Parcel;
import android.os.Parcelable;
import android.os.Process;
import android.os.RemoteException;
import android.support.v4.media.session.InterfaceC1484b;
import android.support.v4.media.session.MediaSessionCompat;
import android.support.v4.os.ResultReceiver;
import android.text.TextUtils;
import android.util.Log;
import androidx.annotation.NonNull;
import androidx.collection.C1737a;
import androidx.core.app.C3736f;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import p054c5.C7515a;

/* loaded from: classes.dex */
public final class MediaBrowserCompat {

    /* renamed from: b */
    public static final boolean f7133b = Log.isLoggable("MediaBrowserCompat", 3);

    /* renamed from: a */
    public final InterfaceC1455d f7134a;

    public static class ItemReceiver extends ResultReceiver {
        @Override // android.support.v4.os.ResultReceiver
        /* renamed from: a */
        public void mo4598a(int i14, Bundle bundle) {
            if (bundle != null) {
                bundle = MediaSessionCompat.m4693c(bundle);
            }
            if (i14 != 0 || bundle == null || !bundle.containsKey("media_item")) {
                throw null;
            }
            Parcelable parcelable = bundle.getParcelable("media_item");
            if (parcelable != null && !(parcelable instanceof MediaItem)) {
                throw null;
            }
            throw null;
        }
    }

    public static class SearchResultReceiver extends ResultReceiver {
        @Override // android.support.v4.os.ResultReceiver
        /* renamed from: a */
        public void mo4598a(int i14, Bundle bundle) {
            if (bundle != null) {
                bundle = MediaSessionCompat.m4693c(bundle);
            }
            if (i14 != 0 || bundle == null || !bundle.containsKey("search_results")) {
                throw null;
            }
            Parcelable[] parcelableArray = bundle.getParcelableArray("search_results");
            parcelableArray.getClass();
            ArrayList arrayList = new ArrayList(parcelableArray.length);
            for (Parcelable parcelable : parcelableArray) {
                arrayList.add((MediaItem) parcelable);
            }
            throw null;
        }
    }

    /* renamed from: android.support.v4.media.MediaBrowserCompat$a */
    public static class C1452a {
        /* renamed from: a */
        public static MediaDescription m4603a(MediaBrowser.MediaItem mediaItem) {
            return mediaItem.getDescription();
        }

        /* renamed from: b */
        public static int m4604b(MediaBrowser.MediaItem mediaItem) {
            return mediaItem.getFlags();
        }
    }

    /* renamed from: android.support.v4.media.MediaBrowserCompat$b */
    public static class HandlerC1453b extends Handler {

        /* renamed from: a */
        public final WeakReference<InterfaceC1459h> f7137a;

        /* renamed from: b */
        public WeakReference<Messenger> f7138b;

        public HandlerC1453b(InterfaceC1459h interfaceC1459h) {
            this.f7137a = new WeakReference<>(interfaceC1459h);
        }

        /* renamed from: a */
        public void m4605a(Messenger messenger) {
            this.f7138b = new WeakReference<>(messenger);
        }

        @Override // android.os.Handler
        public void handleMessage(@NonNull Message message) {
            WeakReference<Messenger> weakReference = this.f7138b;
            if (weakReference == null || weakReference.get() == null || this.f7137a.get() == null) {
                return;
            }
            Bundle data = message.getData();
            MediaSessionCompat.m4692a(data);
            InterfaceC1459h interfaceC1459h = this.f7137a.get();
            Messenger messenger = this.f7138b.get();
            try {
                int i14 = message.what;
                if (i14 == 1) {
                    Bundle bundle = data.getBundle("data_root_hints");
                    MediaSessionCompat.m4692a(bundle);
                    interfaceC1459h.mo4617h(messenger, data.getString("data_media_item_id"), (MediaSessionCompat.Token) data.getParcelable("data_media_session_token"), bundle);
                    return;
                }
                if (i14 == 2) {
                    interfaceC1459h.mo4615d(messenger);
                    return;
                }
                if (i14 == 3) {
                    Bundle bundle2 = data.getBundle("data_options");
                    MediaSessionCompat.m4692a(bundle2);
                    Bundle bundle3 = data.getBundle("data_notify_children_changed_options");
                    MediaSessionCompat.m4692a(bundle3);
                    interfaceC1459h.mo4616e(messenger, data.getString("data_media_item_id"), data.getParcelableArrayList("data_media_item_list"), bundle2, bundle3);
                    return;
                }
                Log.w("MediaBrowserCompat", "Unhandled message: " + message + "\n  Client version: 1\n  Service version: " + message.arg1);
            } catch (BadParcelableException unused) {
                Log.e("MediaBrowserCompat", "Could not unparcel the data.");
                if (message.what == 1) {
                    interfaceC1459h.mo4615d(messenger);
                }
            }
        }
    }

    /* renamed from: android.support.v4.media.MediaBrowserCompat$c */
    public static class C1454c {

        /* renamed from: a */
        public final MediaBrowser.ConnectionCallback f7139a = new a();

        /* renamed from: b */
        public b f7140b;

        /* renamed from: android.support.v4.media.MediaBrowserCompat$c$a */
        public class a extends MediaBrowser.ConnectionCallback {
            public a() {
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public void onConnected() {
                b bVar = C1454c.this.f7140b;
                if (bVar != null) {
                    bVar.mo4611f();
                }
                C1454c.this.mo4606a();
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public void onConnectionFailed() {
                b bVar = C1454c.this.f7140b;
                if (bVar != null) {
                    bVar.mo4612g();
                }
                C1454c.this.mo4607b();
            }

            @Override // android.media.browse.MediaBrowser.ConnectionCallback
            public void onConnectionSuspended() {
                b bVar = C1454c.this.f7140b;
                if (bVar != null) {
                    bVar.mo4610c();
                }
                C1454c.this.mo4608c();
            }
        }

        /* renamed from: android.support.v4.media.MediaBrowserCompat$c$b */
        public interface b {
            /* renamed from: c */
            void mo4610c();

            /* renamed from: f */
            void mo4611f();

            /* renamed from: g */
            void mo4612g();
        }

        /* renamed from: a */
        public void mo4606a() {
            throw null;
        }

        /* renamed from: b */
        public void mo4607b() {
            throw null;
        }

        /* renamed from: c */
        public void mo4608c() {
            throw null;
        }

        /* renamed from: d */
        public void m4609d(b bVar) {
            this.f7140b = bVar;
        }
    }

    /* renamed from: android.support.v4.media.MediaBrowserCompat$d */
    public interface InterfaceC1455d {
        /* renamed from: a */
        void mo4613a();

        @NonNull
        /* renamed from: b */
        MediaSessionCompat.Token mo4614b();

        void disconnect();
    }

    /* renamed from: android.support.v4.media.MediaBrowserCompat$f */
    public static class C1457f extends C1456e {
        public C1457f(Context context, ComponentName componentName, C1454c c1454c, Bundle bundle) {
            super(context, componentName, c1454c, bundle);
        }
    }

    /* renamed from: android.support.v4.media.MediaBrowserCompat$g */
    public static class C1458g extends C1457f {
        public C1458g(Context context, ComponentName componentName, C1454c c1454c, Bundle bundle) {
            super(context, componentName, c1454c, bundle);
        }
    }

    /* renamed from: android.support.v4.media.MediaBrowserCompat$h */
    public interface InterfaceC1459h {
        /* renamed from: d */
        void mo4615d(Messenger messenger);

        /* renamed from: e */
        void mo4616e(Messenger messenger, String str, List<MediaItem> list, Bundle bundle, Bundle bundle2);

        /* renamed from: h */
        void mo4617h(Messenger messenger, String str, MediaSessionCompat.Token token, Bundle bundle);
    }

    /* renamed from: android.support.v4.media.MediaBrowserCompat$i */
    public static class C1460i {

        /* renamed from: a */
        public Messenger f7152a;

        /* renamed from: b */
        public Bundle f7153b;

        public C1460i(IBinder iBinder, Bundle bundle) {
            this.f7152a = new Messenger(iBinder);
            this.f7153b = bundle;
        }

        /* renamed from: a */
        public void m4618a(Context context, Messenger messenger) throws RemoteException {
            Bundle bundle = new Bundle();
            bundle.putString("data_package_name", context.getPackageName());
            bundle.putInt("data_calling_pid", Process.myPid());
            bundle.putBundle("data_root_hints", this.f7153b);
            m4619b(6, bundle, messenger);
        }

        /* renamed from: b */
        public final void m4619b(int i14, Bundle bundle, Messenger messenger) throws RemoteException {
            Message messageObtain = Message.obtain();
            messageObtain.what = i14;
            messageObtain.arg1 = 1;
            messageObtain.setData(bundle);
            messageObtain.replyTo = messenger;
            this.f7152a.send(messageObtain);
        }

        /* renamed from: c */
        public void m4620c(Messenger messenger) throws RemoteException {
            m4619b(7, null, messenger);
        }
    }

    /* renamed from: android.support.v4.media.MediaBrowserCompat$j */
    public static class C1461j {

        /* renamed from: a */
        public final List<AbstractC1462k> f7154a = new ArrayList();

        /* renamed from: b */
        public final List<Bundle> f7155b = new ArrayList();

        /* renamed from: a */
        public AbstractC1462k m4621a(Bundle bundle) {
            for (int i14 = 0; i14 < this.f7155b.size(); i14++) {
                if (C7515a.m31457a(this.f7155b.get(i14), bundle)) {
                    return this.f7154a.get(i14);
                }
            }
            return null;
        }

        /* renamed from: b */
        public List<AbstractC1462k> m4622b() {
            return this.f7154a;
        }

        /* renamed from: c */
        public List<Bundle> m4623c() {
            return this.f7155b;
        }
    }

    public MediaBrowserCompat(Context context, ComponentName componentName, C1454c c1454c, Bundle bundle) {
        this.f7134a = new C1458g(context, componentName, c1454c, bundle);
    }

    /* renamed from: a */
    public void m4595a() {
        Log.d("MediaBrowserCompat", "Connecting to a MediaBrowserService.");
        this.f7134a.mo4613a();
    }

    /* renamed from: b */
    public void m4596b() {
        this.f7134a.disconnect();
    }

    @NonNull
    /* renamed from: c */
    public MediaSessionCompat.Token m4597c() {
        return this.f7134a.mo4614b();
    }

    @SuppressLint({"BanParcelableUsage"})
    public static class MediaItem implements Parcelable {
        public static final Parcelable.Creator<MediaItem> CREATOR = new C1451a();

        /* renamed from: d */
        public final int f7135d;

        /* renamed from: e */
        public final MediaDescriptionCompat f7136e;

        /* renamed from: android.support.v4.media.MediaBrowserCompat$MediaItem$a */
        public class C1451a implements Parcelable.Creator<MediaItem> {
            @Override // android.os.Parcelable.Creator
            /* renamed from: a, reason: merged with bridge method [inline-methods] */
            public MediaItem createFromParcel(Parcel parcel) {
                return new MediaItem(parcel);
            }

            @Override // android.os.Parcelable.Creator
            /* renamed from: b, reason: merged with bridge method [inline-methods] */
            public MediaItem[] newArray(int i14) {
                return new MediaItem[i14];
            }
        }

        public MediaItem(@NonNull MediaDescriptionCompat mediaDescriptionCompat, int i14) {
            if (mediaDescriptionCompat == null) {
                throw new IllegalArgumentException("description cannot be null");
            }
            if (TextUtils.isEmpty(mediaDescriptionCompat.m4631c())) {
                throw new IllegalArgumentException("description must have a non-empty media id");
            }
            this.f7135d = i14;
            this.f7136e = mediaDescriptionCompat;
        }

        /* renamed from: a */
        public static MediaItem m4599a(Object obj) {
            if (obj == null) {
                return null;
            }
            MediaBrowser.MediaItem mediaItem = (MediaBrowser.MediaItem) obj;
            return new MediaItem(MediaDescriptionCompat.m4629a(C1452a.m4603a(mediaItem)), C1452a.m4604b(mediaItem));
        }

        /* renamed from: b */
        public static List<MediaItem> m4600b(List<?> list) {
            if (list == null) {
                return null;
            }
            ArrayList arrayList = new ArrayList(list.size());
            Iterator<?> it = list.iterator();
            while (it.hasNext()) {
                arrayList.add(m4599a(it.next()));
            }
            return arrayList;
        }

        @Override // android.os.Parcelable
        public int describeContents() {
            return 0;
        }

        @NonNull
        public String toString() {
            return "MediaItem{mFlags=" + this.f7135d + ", mDescription=" + this.f7136e + '}';
        }

        @Override // android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i14) {
            parcel.writeInt(this.f7135d);
            this.f7136e.writeToParcel(parcel, i14);
        }

        public MediaItem(Parcel parcel) {
            this.f7135d = parcel.readInt();
            this.f7136e = MediaDescriptionCompat.CREATOR.createFromParcel(parcel);
        }
    }

    /* renamed from: android.support.v4.media.MediaBrowserCompat$e */
    public static class C1456e implements InterfaceC1455d, InterfaceC1459h, C1454c.b {

        /* renamed from: a */
        public final Context f7142a;

        /* renamed from: b */
        public final MediaBrowser f7143b;

        /* renamed from: c */
        public final Bundle f7144c;

        /* renamed from: d */
        public final HandlerC1453b f7145d = new HandlerC1453b(this);

        /* renamed from: e */
        public final C1737a<String, C1461j> f7146e = new C1737a<>();

        /* renamed from: f */
        public int f7147f;

        /* renamed from: g */
        public C1460i f7148g;

        /* renamed from: h */
        public Messenger f7149h;

        /* renamed from: i */
        public MediaSessionCompat.Token f7150i;

        /* renamed from: j */
        public Bundle f7151j;

        public C1456e(Context context, ComponentName componentName, C1454c c1454c, Bundle bundle) {
            this.f7142a = context;
            Bundle bundle2 = bundle != null ? new Bundle(bundle) : new Bundle();
            this.f7144c = bundle2;
            bundle2.putInt("extra_client_version", 1);
            bundle2.putInt("extra_calling_pid", Process.myPid());
            c1454c.m4609d(this);
            this.f7143b = new MediaBrowser(context, componentName, c1454c.f7139a, bundle2);
        }

        @Override // android.support.v4.media.MediaBrowserCompat.InterfaceC1455d
        /* renamed from: a */
        public void mo4613a() {
            this.f7143b.connect();
        }

        @Override // android.support.v4.media.MediaBrowserCompat.InterfaceC1455d
        @NonNull
        /* renamed from: b */
        public MediaSessionCompat.Token mo4614b() {
            if (this.f7150i == null) {
                this.f7150i = MediaSessionCompat.Token.m4704a(this.f7143b.getSessionToken());
            }
            return this.f7150i;
        }

        @Override // android.support.v4.media.MediaBrowserCompat.C1454c.b
        /* renamed from: c */
        public void mo4610c() {
            this.f7148g = null;
            this.f7149h = null;
            this.f7150i = null;
            this.f7145d.m4605a(null);
        }

        @Override // android.support.v4.media.MediaBrowserCompat.InterfaceC1455d
        public void disconnect() {
            Messenger messenger;
            C1460i c1460i = this.f7148g;
            if (c1460i != null && (messenger = this.f7149h) != null) {
                try {
                    c1460i.m4620c(messenger);
                } catch (RemoteException unused) {
                    Log.i("MediaBrowserCompat", "Remote error unregistering client messenger.");
                }
            }
            this.f7143b.disconnect();
        }

        @Override // android.support.v4.media.MediaBrowserCompat.InterfaceC1459h
        /* renamed from: e */
        public void mo4616e(Messenger messenger, String str, List<MediaItem> list, Bundle bundle, Bundle bundle2) {
            if (this.f7149h != messenger) {
                return;
            }
            C1461j c1461j = this.f7146e.get(str);
            if (c1461j == null) {
                if (MediaBrowserCompat.f7133b) {
                    Log.d("MediaBrowserCompat", "onLoadChildren for id that isn't subscribed id=" + str);
                    return;
                }
                return;
            }
            AbstractC1462k abstractC1462kM4621a = c1461j.m4621a(bundle);
            if (abstractC1462kM4621a != null) {
                if (bundle == null) {
                    if (list == null) {
                        abstractC1462kM4621a.m4626c(str);
                        return;
                    }
                    this.f7151j = bundle2;
                    abstractC1462kM4621a.m4624a(str, list);
                    this.f7151j = null;
                    return;
                }
                if (list == null) {
                    abstractC1462kM4621a.m4627d(str, bundle);
                    return;
                }
                this.f7151j = bundle2;
                abstractC1462kM4621a.m4625b(str, list, bundle);
                this.f7151j = null;
            }
        }

        @Override // android.support.v4.media.MediaBrowserCompat.C1454c.b
        /* renamed from: f */
        public void mo4611f() {
            try {
                Bundle extras = this.f7143b.getExtras();
                if (extras == null) {
                    return;
                }
                this.f7147f = extras.getInt("extra_service_version", 0);
                IBinder iBinderM16245a = C3736f.m16245a(extras, "extra_messenger");
                if (iBinderM16245a != null) {
                    this.f7148g = new C1460i(iBinderM16245a, this.f7144c);
                    Messenger messenger = new Messenger(this.f7145d);
                    this.f7149h = messenger;
                    this.f7145d.m4605a(messenger);
                    try {
                        this.f7148g.m4618a(this.f7142a, this.f7149h);
                    } catch (RemoteException unused) {
                        Log.i("MediaBrowserCompat", "Remote error registering client messenger.");
                    }
                }
                InterfaceC1484b interfaceC1484bM4750S = InterfaceC1484b.a.m4750S(C3736f.m16245a(extras, "extra_session_binder"));
                if (interfaceC1484bM4750S != null) {
                    this.f7150i = MediaSessionCompat.Token.m4705b(this.f7143b.getSessionToken(), interfaceC1484bM4750S);
                }
            } catch (IllegalStateException e14) {
                Log.e("MediaBrowserCompat", "Unexpected IllegalStateException", e14);
            }
        }

        @Override // android.support.v4.media.MediaBrowserCompat.C1454c.b
        /* renamed from: g */
        public void mo4612g() {
        }

        @Override // android.support.v4.media.MediaBrowserCompat.InterfaceC1459h
        /* renamed from: d */
        public void mo4615d(Messenger messenger) {
        }

        @Override // android.support.v4.media.MediaBrowserCompat.InterfaceC1459h
        /* renamed from: h */
        public void mo4617h(Messenger messenger, String str, MediaSessionCompat.Token token, Bundle bundle) {
        }
    }

    /* renamed from: android.support.v4.media.MediaBrowserCompat$k */
    public static abstract class AbstractC1462k {

        /* renamed from: c */
        public WeakReference<C1461j> f7158c;

        /* renamed from: b */
        public final IBinder f7157b = new Binder();

        /* renamed from: a */
        public final MediaBrowser.SubscriptionCallback f7156a = new b();

        /* renamed from: android.support.v4.media.MediaBrowserCompat$k$a */
        public class a extends MediaBrowser.SubscriptionCallback {
            public a() {
            }

            /* renamed from: a */
            public List<MediaItem> m4628a(List<MediaItem> list, Bundle bundle) {
                if (list == null) {
                    return null;
                }
                int i14 = bundle.getInt("android.media.browse.extra.PAGE", -1);
                int i15 = bundle.getInt("android.media.browse.extra.PAGE_SIZE", -1);
                if (i14 == -1 && i15 == -1) {
                    return list;
                }
                int i16 = i15 * i14;
                int size = i16 + i15;
                if (i14 < 0 || i15 < 1 || i16 >= list.size()) {
                    return Collections.EMPTY_LIST;
                }
                if (size > list.size()) {
                    size = list.size();
                }
                return list.subList(i16, size);
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public void onChildrenLoaded(@NonNull String str, List<MediaBrowser.MediaItem> list) {
                WeakReference<C1461j> weakReference = AbstractC1462k.this.f7158c;
                C1461j c1461j = weakReference == null ? null : weakReference.get();
                if (c1461j == null) {
                    AbstractC1462k.this.m4624a(str, MediaItem.m4600b(list));
                    return;
                }
                List<MediaItem> listM4600b = MediaItem.m4600b(list);
                List<AbstractC1462k> listM4622b = c1461j.m4622b();
                List<Bundle> listM4623c = c1461j.m4623c();
                for (int i14 = 0; i14 < listM4622b.size(); i14++) {
                    Bundle bundle = listM4623c.get(i14);
                    if (bundle == null) {
                        AbstractC1462k.this.m4624a(str, listM4600b);
                    } else {
                        AbstractC1462k.this.m4625b(str, m4628a(listM4600b, bundle), bundle);
                    }
                }
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public void onError(@NonNull String str) {
                AbstractC1462k.this.m4626c(str);
            }
        }

        /* renamed from: android.support.v4.media.MediaBrowserCompat$k$b */
        public class b extends a {
            public b() {
                super();
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public void onChildrenLoaded(@NonNull String str, @NonNull List<MediaBrowser.MediaItem> list, @NonNull Bundle bundle) {
                MediaSessionCompat.m4692a(bundle);
                AbstractC1462k.this.m4625b(str, MediaItem.m4600b(list), bundle);
            }

            @Override // android.media.browse.MediaBrowser.SubscriptionCallback
            public void onError(@NonNull String str, @NonNull Bundle bundle) {
                MediaSessionCompat.m4692a(bundle);
                AbstractC1462k.this.m4627d(str, bundle);
            }
        }

        /* renamed from: c */
        public void m4626c(@NonNull String str) {
        }

        /* renamed from: a */
        public void m4624a(@NonNull String str, @NonNull List<MediaItem> list) {
        }

        /* renamed from: d */
        public void m4627d(@NonNull String str, @NonNull Bundle bundle) {
        }

        /* renamed from: b */
        public void m4625b(@NonNull String str, @NonNull List<MediaItem> list, @NonNull Bundle bundle) {
        }
    }

    public static class CustomActionResultReceiver extends ResultReceiver {
        @Override // android.support.v4.os.ResultReceiver
        /* renamed from: a */
        public void mo4598a(int i14, Bundle bundle) {
        }
    }
}
