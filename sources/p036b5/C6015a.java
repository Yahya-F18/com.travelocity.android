package p036b5;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import android.util.Log;
import androidx.annotation.NonNull;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Set;

/* compiled from: LocalBroadcastManager.java */
/* renamed from: b5.a */
/* loaded from: classes.dex */
public final class C6015a {

    /* renamed from: f */
    public static final Object f31450f = new Object();

    /* renamed from: g */
    public static C6015a f31451g;

    /* renamed from: a */
    public final Context f31452a;

    /* renamed from: b */
    public final HashMap<BroadcastReceiver, ArrayList<c>> f31453b = new HashMap<>();

    /* renamed from: c */
    public final HashMap<String, ArrayList<c>> f31454c = new HashMap<>();

    /* renamed from: d */
    public final ArrayList<b> f31455d = new ArrayList<>();

    /* renamed from: e */
    public final Handler f31456e;

    /* compiled from: LocalBroadcastManager.java */
    /* renamed from: b5.a$a */
    public class a extends Handler {
        public a(Looper looper) {
            super(looper);
        }

        @Override // android.os.Handler
        public void handleMessage(Message message) {
            if (message.what != 1) {
                super.handleMessage(message);
            } else {
                C6015a.this.m26803a();
            }
        }
    }

    /* compiled from: LocalBroadcastManager.java */
    /* renamed from: b5.a$b */
    public static final class b {

        /* renamed from: a */
        public final Intent f31458a;

        /* renamed from: b */
        public final ArrayList<c> f31459b;

        public b(Intent intent, ArrayList<c> arrayList) {
            this.f31458a = intent;
            this.f31459b = arrayList;
        }
    }

    /* compiled from: LocalBroadcastManager.java */
    /* renamed from: b5.a$c */
    public static final class c {

        /* renamed from: a */
        public final IntentFilter f31460a;

        /* renamed from: b */
        public final BroadcastReceiver f31461b;

        /* renamed from: c */
        public boolean f31462c;

        /* renamed from: d */
        public boolean f31463d;

        public c(IntentFilter intentFilter, BroadcastReceiver broadcastReceiver) {
            this.f31460a = intentFilter;
            this.f31461b = broadcastReceiver;
        }

        public String toString() {
            StringBuilder sb4 = new StringBuilder(128);
            sb4.append("Receiver{");
            sb4.append(this.f31461b);
            sb4.append(" filter=");
            sb4.append(this.f31460a);
            if (this.f31463d) {
                sb4.append(" DEAD");
            }
            sb4.append("}");
            return sb4.toString();
        }
    }

    public C6015a(Context context) {
        this.f31452a = context;
        this.f31456e = new a(context.getMainLooper());
    }

    @NonNull
    /* renamed from: b */
    public static C6015a m26802b(@NonNull Context context) {
        C6015a c6015a;
        synchronized (f31450f) {
            try {
                if (f31451g == null) {
                    f31451g = new C6015a(context.getApplicationContext());
                }
                c6015a = f31451g;
            } catch (Throwable th4) {
                throw th4;
            }
        }
        return c6015a;
    }

    /* renamed from: a */
    public void m26803a() {
        int size;
        b[] bVarArr;
        while (true) {
            synchronized (this.f31453b) {
                try {
                    size = this.f31455d.size();
                    if (size <= 0) {
                        return;
                    }
                    bVarArr = new b[size];
                    this.f31455d.toArray(bVarArr);
                    this.f31455d.clear();
                } catch (Throwable th4) {
                    throw th4;
                }
            }
            for (int i14 = 0; i14 < size; i14++) {
                b bVar = bVarArr[i14];
                int size2 = bVar.f31459b.size();
                for (int i15 = 0; i15 < size2; i15++) {
                    c cVar = bVar.f31459b.get(i15);
                    if (!cVar.f31463d) {
                        cVar.f31461b.onReceive(this.f31452a, bVar.f31458a);
                    }
                }
            }
        }
    }

    /* renamed from: c */
    public void m26804c(@NonNull BroadcastReceiver broadcastReceiver, @NonNull IntentFilter intentFilter) {
        synchronized (this.f31453b) {
            try {
                c cVar = new c(intentFilter, broadcastReceiver);
                ArrayList<c> arrayList = this.f31453b.get(broadcastReceiver);
                if (arrayList == null) {
                    arrayList = new ArrayList<>(1);
                    this.f31453b.put(broadcastReceiver, arrayList);
                }
                arrayList.add(cVar);
                for (int i14 = 0; i14 < intentFilter.countActions(); i14++) {
                    String action = intentFilter.getAction(i14);
                    ArrayList<c> arrayList2 = this.f31454c.get(action);
                    if (arrayList2 == null) {
                        arrayList2 = new ArrayList<>(1);
                        this.f31454c.put(action, arrayList2);
                    }
                    arrayList2.add(cVar);
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: d */
    public boolean m26805d(@NonNull Intent intent) {
        String str;
        synchronized (this.f31453b) {
            try {
                String action = intent.getAction();
                String strResolveTypeIfNeeded = intent.resolveTypeIfNeeded(this.f31452a.getContentResolver());
                Uri data = intent.getData();
                String scheme = intent.getScheme();
                Set<String> categories = intent.getCategories();
                boolean z14 = (intent.getFlags() & 8) != 0;
                if (z14) {
                    Log.v("LocalBroadcastManager", "Resolving type " + strResolveTypeIfNeeded + " scheme " + scheme + " of intent " + intent);
                }
                ArrayList<c> arrayList = this.f31454c.get(intent.getAction());
                if (arrayList != null) {
                    if (z14) {
                        Log.v("LocalBroadcastManager", "Action list: " + arrayList);
                    }
                    ArrayList arrayList2 = null;
                    int i14 = 0;
                    while (i14 < arrayList.size()) {
                        c cVar = arrayList.get(i14);
                        if (z14) {
                            Log.v("LocalBroadcastManager", "Matching against filter " + cVar.f31460a);
                        }
                        if (cVar.f31462c) {
                            if (z14) {
                                Log.v("LocalBroadcastManager", "  Filter's target already added");
                            }
                            str = action;
                        } else {
                            int iMatch = cVar.f31460a.match(action, strResolveTypeIfNeeded, scheme, data, categories, "LocalBroadcastManager");
                            if (iMatch >= 0) {
                                if (z14) {
                                    StringBuilder sb4 = new StringBuilder();
                                    str = action;
                                    sb4.append("  Filter matched!  match=0x");
                                    sb4.append(Integer.toHexString(iMatch));
                                    Log.v("LocalBroadcastManager", sb4.toString());
                                } else {
                                    str = action;
                                }
                                if (arrayList2 == null) {
                                    arrayList2 = new ArrayList();
                                }
                                arrayList2.add(cVar);
                                cVar.f31462c = true;
                            } else {
                                str = action;
                                if (z14) {
                                    Log.v("LocalBroadcastManager", "  Filter did not match: " + (iMatch != -4 ? iMatch != -3 ? iMatch != -2 ? iMatch != -1 ? "unknown reason" : "type" : "data" : "action" : "category"));
                                }
                            }
                        }
                        i14++;
                        action = str;
                    }
                    if (arrayList2 != null) {
                        for (int i15 = 0; i15 < arrayList2.size(); i15++) {
                            ((c) arrayList2.get(i15)).f31462c = false;
                        }
                        this.f31455d.add(new b(intent, arrayList2));
                        if (!this.f31456e.hasMessages(1)) {
                            this.f31456e.sendEmptyMessage(1);
                        }
                        return true;
                    }
                }
                return false;
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }

    /* renamed from: e */
    public void m26806e(@NonNull BroadcastReceiver broadcastReceiver) {
        synchronized (this.f31453b) {
            try {
                ArrayList<c> arrayListRemove = this.f31453b.remove(broadcastReceiver);
                if (arrayListRemove == null) {
                    return;
                }
                for (int size = arrayListRemove.size() - 1; size >= 0; size--) {
                    c cVar = arrayListRemove.get(size);
                    cVar.f31463d = true;
                    for (int i14 = 0; i14 < cVar.f31460a.countActions(); i14++) {
                        String action = cVar.f31460a.getAction(i14);
                        ArrayList<c> arrayList = this.f31454c.get(action);
                        if (arrayList != null) {
                            for (int size2 = arrayList.size() - 1; size2 >= 0; size2--) {
                                c cVar2 = arrayList.get(size2);
                                if (cVar2.f31461b == broadcastReceiver) {
                                    cVar2.f31463d = true;
                                    arrayList.remove(size2);
                                }
                            }
                            if (arrayList.size() <= 0) {
                                this.f31454c.remove(action);
                            }
                        }
                    }
                }
            } catch (Throwable th4) {
                throw th4;
            }
        }
    }
}
