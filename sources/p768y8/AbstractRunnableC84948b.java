package p768y8;

import androidx.annotation.NonNull;
import androidx.work.C4903g0;
import androidx.work.InterfaceC4961z;
import androidx.work.impl.WorkDatabase;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.UUID;
import p567r8.C63848p0;
import p567r8.C63849q;
import p567r8.C63864z;
import p567r8.InterfaceC63861w;
import p731x8.InterfaceC81795b;
import p731x8.InterfaceC81816v;

/* compiled from: CancelWorkRunnable.java */
/* renamed from: y8.b */
/* loaded from: classes12.dex */
public abstract class AbstractRunnableC84948b implements Runnable {

    /* renamed from: d */
    public final C63849q f349860d = new C63849q();

    /* compiled from: CancelWorkRunnable.java */
    /* renamed from: y8.b$a */
    public class a extends AbstractRunnableC84948b {

        /* renamed from: e */
        public final /* synthetic */ C63848p0 f349861e;

        /* renamed from: f */
        public final /* synthetic */ UUID f349862f;

        public a(C63848p0 c63848p0, UUID uuid) {
            this.f349861e = c63848p0;
            this.f349862f = uuid;
        }

        @Override // p768y8.AbstractRunnableC84948b
        /* renamed from: h */
        public void mo267199h() {
            WorkDatabase workDatabaseM198614y = this.f349861e.m198614y();
            workDatabaseM198614y.beginTransaction();
            try {
                m267195a(this.f349861e, this.f349862f.toString());
                workDatabaseM198614y.setTransactionSuccessful();
                workDatabaseM198614y.endTransaction();
                m267198g(this.f349861e);
            } catch (Throwable th4) {
                workDatabaseM198614y.endTransaction();
                throw th4;
            }
        }
    }

    /* compiled from: CancelWorkRunnable.java */
    /* renamed from: y8.b$b */
    public class b extends AbstractRunnableC84948b {

        /* renamed from: e */
        public final /* synthetic */ C63848p0 f349863e;

        /* renamed from: f */
        public final /* synthetic */ String f349864f;

        public b(C63848p0 c63848p0, String str) {
            this.f349863e = c63848p0;
            this.f349864f = str;
        }

        @Override // p768y8.AbstractRunnableC84948b
        /* renamed from: h */
        public void mo267199h() {
            WorkDatabase workDatabaseM198614y = this.f349863e.m198614y();
            workDatabaseM198614y.beginTransaction();
            try {
                Iterator<String> it = workDatabaseM198614y.mo23441f().mo259168e(this.f349864f).iterator();
                while (it.hasNext()) {
                    m267195a(this.f349863e, it.next());
                }
                workDatabaseM198614y.setTransactionSuccessful();
                workDatabaseM198614y.endTransaction();
                m267198g(this.f349863e);
            } catch (Throwable th4) {
                workDatabaseM198614y.endTransaction();
                throw th4;
            }
        }
    }

    /* compiled from: CancelWorkRunnable.java */
    /* renamed from: y8.b$c */
    public class c extends AbstractRunnableC84948b {

        /* renamed from: e */
        public final /* synthetic */ C63848p0 f349865e;

        /* renamed from: f */
        public final /* synthetic */ String f349866f;

        /* renamed from: g */
        public final /* synthetic */ boolean f349867g;

        public c(C63848p0 c63848p0, String str, boolean z14) {
            this.f349865e = c63848p0;
            this.f349866f = str;
            this.f349867g = z14;
        }

        @Override // p768y8.AbstractRunnableC84948b
        /* renamed from: h */
        public void mo267199h() {
            WorkDatabase workDatabaseM198614y = this.f349865e.m198614y();
            workDatabaseM198614y.beginTransaction();
            try {
                Iterator<String> it = workDatabaseM198614y.mo23441f().mo259165b(this.f349866f).iterator();
                while (it.hasNext()) {
                    m267195a(this.f349865e, it.next());
                }
                workDatabaseM198614y.setTransactionSuccessful();
                workDatabaseM198614y.endTransaction();
                if (this.f349867g) {
                    m267198g(this.f349865e);
                }
            } catch (Throwable th4) {
                workDatabaseM198614y.endTransaction();
                throw th4;
            }
        }
    }

    @NonNull
    /* renamed from: b */
    public static AbstractRunnableC84948b m267192b(@NonNull UUID uuid, @NonNull C63848p0 c63848p0) {
        return new a(c63848p0, uuid);
    }

    @NonNull
    /* renamed from: c */
    public static AbstractRunnableC84948b m267193c(@NonNull String str, @NonNull C63848p0 c63848p0, boolean z14) {
        return new c(c63848p0, str, z14);
    }

    @NonNull
    /* renamed from: d */
    public static AbstractRunnableC84948b m267194d(@NonNull String str, @NonNull C63848p0 c63848p0) {
        return new b(c63848p0, str);
    }

    /* renamed from: a */
    public void m267195a(C63848p0 c63848p0, String str) {
        m267197f(c63848p0.m198614y(), str);
        c63848p0.m198611v().m198643q(str, 1);
        Iterator<InterfaceC63861w> it = c63848p0.m198612w().iterator();
        while (it.hasNext()) {
            it.next().mo198670d(str);
        }
    }

    @NonNull
    /* renamed from: e */
    public InterfaceC4961z m267196e() {
        return this.f349860d;
    }

    /* renamed from: f */
    public final void m267197f(WorkDatabase workDatabase, String str) {
        InterfaceC81816v interfaceC81816vMo23441f = workDatabase.mo23441f();
        InterfaceC81795b interfaceC81795bMo23436a = workDatabase.mo23436a();
        LinkedList linkedList = new LinkedList();
        linkedList.add(str);
        while (!linkedList.isEmpty()) {
            String str2 = (String) linkedList.remove();
            C4903g0.c cVarMo259166c = interfaceC81816vMo23441f.mo259166c(str2);
            if (cVarMo259166c != C4903g0.c.SUCCEEDED && cVarMo259166c != C4903g0.c.FAILED) {
                interfaceC81816vMo23441f.mo259167d(str2);
            }
            linkedList.addAll(interfaceC81795bMo23436a.mo259085a(str2));
        }
    }

    /* renamed from: g */
    public void m267198g(C63848p0 c63848p0) {
        C63864z.m198676f(c63848p0.m198609r(), c63848p0.m198614y(), c63848p0.m198612w());
    }

    /* renamed from: h */
    public abstract void mo267199h();

    @Override // java.lang.Runnable
    public void run() {
        try {
            mo267199h();
            this.f349860d.m198618a(InterfaceC4961z.f27067a);
        } catch (Throwable th4) {
            this.f349860d.m198618a(new InterfaceC4961z.b.a(th4));
        }
    }
}
