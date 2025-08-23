package androidx.recyclerview.widget;

import android.os.Handler;
import android.os.Looper;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.C4702h;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.Executor;

/* compiled from: AsyncListDiffer.java */
/* renamed from: androidx.recyclerview.widget.d */
/* loaded from: classes12.dex */
public class C4698d<T> {

    /* renamed from: h */
    public static final Executor f25864h = new c();

    /* renamed from: a */
    public final InterfaceC4709o f25865a;

    /* renamed from: b */
    public final C4697c<T> f25866b;

    /* renamed from: c */
    public Executor f25867c;

    /* renamed from: e */
    public List<T> f25869e;

    /* renamed from: g */
    public int f25871g;

    /* renamed from: d */
    public final List<b<T>> f25868d = new CopyOnWriteArrayList();

    /* renamed from: f */
    @NonNull
    public List<T> f25870f = Collections.EMPTY_LIST;

    /* compiled from: AsyncListDiffer.java */
    /* renamed from: androidx.recyclerview.widget.d$a */
    public class a implements Runnable {

        /* renamed from: d */
        public final /* synthetic */ List f25872d;

        /* renamed from: e */
        public final /* synthetic */ List f25873e;

        /* renamed from: f */
        public final /* synthetic */ int f25874f;

        /* renamed from: g */
        public final /* synthetic */ Runnable f25875g;

        /* compiled from: AsyncListDiffer.java */
        /* renamed from: androidx.recyclerview.widget.d$a$a, reason: collision with other inner class name */
        public class C89267a extends C4702h.b {
            public C89267a() {
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.recyclerview.widget.C4702h.b
            public boolean areContentsTheSame(int i14, int i15) {
                Object obj = a.this.f25872d.get(i14);
                Object obj2 = a.this.f25873e.get(i15);
                if (obj != null && obj2 != null) {
                    return C4698d.this.f25866b.m22462b().areContentsTheSame(obj, obj2);
                }
                if (obj == null && obj2 == null) {
                    return true;
                }
                throw new AssertionError();
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.recyclerview.widget.C4702h.b
            public boolean areItemsTheSame(int i14, int i15) {
                Object obj = a.this.f25872d.get(i14);
                Object obj2 = a.this.f25873e.get(i15);
                return (obj == null || obj2 == null) ? obj == null && obj2 == null : C4698d.this.f25866b.m22462b().areItemsTheSame(obj, obj2);
            }

            /* JADX WARN: Multi-variable type inference failed */
            @Override // androidx.recyclerview.widget.C4702h.b
            public Object getChangePayload(int i14, int i15) {
                Object obj = a.this.f25872d.get(i14);
                Object obj2 = a.this.f25873e.get(i15);
                if (obj == null || obj2 == null) {
                    throw new AssertionError();
                }
                return C4698d.this.f25866b.m22462b().getChangePayload(obj, obj2);
            }

            @Override // androidx.recyclerview.widget.C4702h.b
            public int getNewListSize() {
                return a.this.f25873e.size();
            }

            @Override // androidx.recyclerview.widget.C4702h.b
            public int getOldListSize() {
                return a.this.f25872d.size();
            }
        }

        /* compiled from: AsyncListDiffer.java */
        /* renamed from: androidx.recyclerview.widget.d$a$b */
        public class b implements Runnable {

            /* renamed from: d */
            public final /* synthetic */ C4702h.e f25878d;

            public b(C4702h.e eVar) {
                this.f25878d = eVar;
            }

            @Override // java.lang.Runnable
            public void run() {
                a aVar = a.this;
                C4698d c4698d = C4698d.this;
                if (c4698d.f25871g == aVar.f25874f) {
                    c4698d.m22468c(aVar.f25873e, this.f25878d, aVar.f25875g);
                }
            }
        }

        public a(List list, List list2, int i14, Runnable runnable) {
            this.f25872d = list;
            this.f25873e = list2;
            this.f25874f = i14;
            this.f25875g = runnable;
        }

        @Override // java.lang.Runnable
        public void run() {
            C4698d.this.f25867c.execute(new b(C4702h.m22503b(new C89267a())));
        }
    }

    /* compiled from: AsyncListDiffer.java */
    /* renamed from: androidx.recyclerview.widget.d$b */
    public interface b<T> {
        /* renamed from: a */
        void mo22472a(@NonNull List<T> list, @NonNull List<T> list2);
    }

    /* compiled from: AsyncListDiffer.java */
    /* renamed from: androidx.recyclerview.widget.d$c */
    public static class c implements Executor {

        /* renamed from: d */
        public final Handler f25880d = new Handler(Looper.getMainLooper());

        @Override // java.util.concurrent.Executor
        public void execute(@NonNull Runnable runnable) {
            this.f25880d.post(runnable);
        }
    }

    public C4698d(@NonNull InterfaceC4709o interfaceC4709o, @NonNull C4697c<T> c4697c) {
        this.f25865a = interfaceC4709o;
        this.f25866b = c4697c;
        if (c4697c.m22463c() != null) {
            this.f25867c = c4697c.m22463c();
        } else {
            this.f25867c = f25864h;
        }
    }

    /* renamed from: a */
    public void m22466a(@NonNull b<T> bVar) {
        this.f25868d.add(bVar);
    }

    @NonNull
    /* renamed from: b */
    public List<T> m22467b() {
        return this.f25870f;
    }

    /* renamed from: c */
    public void m22468c(@NonNull List<T> list, @NonNull C4702h.e eVar, Runnable runnable) {
        List<T> list2 = this.f25870f;
        this.f25869e = list;
        this.f25870f = Collections.unmodifiableList(list);
        eVar.m22515b(this.f25865a);
        m22469d(list2, runnable);
    }

    /* renamed from: d */
    public final void m22469d(@NonNull List<T> list, Runnable runnable) {
        Iterator<b<T>> it = this.f25868d.iterator();
        while (it.hasNext()) {
            it.next().mo22472a(list, this.f25870f);
        }
        if (runnable != null) {
            runnable.run();
        }
    }

    /* renamed from: e */
    public void m22470e(List<T> list) {
        m22471f(list, null);
    }

    /* renamed from: f */
    public void m22471f(List<T> list, Runnable runnable) {
        int i14 = this.f25871g + 1;
        this.f25871g = i14;
        List<T> list2 = this.f25869e;
        if (list == list2) {
            if (runnable != null) {
                runnable.run();
                return;
            }
            return;
        }
        List<T> list3 = this.f25870f;
        if (list == null) {
            int size = list2.size();
            this.f25869e = null;
            this.f25870f = Collections.EMPTY_LIST;
            this.f25865a.mo22458b(0, size);
            m22469d(list3, runnable);
            return;
        }
        if (list2 != null) {
            this.f25866b.m22461a().execute(new a(list2, list, i14, runnable));
            return;
        }
        this.f25869e = list;
        this.f25870f = Collections.unmodifiableList(list);
        this.f25865a.mo22457a(0, list.size());
        m22469d(list3, runnable);
    }
}
