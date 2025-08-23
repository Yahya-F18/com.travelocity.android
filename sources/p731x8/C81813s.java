package p731x8;

import androidx.room.AbstractC4737h0;
import androidx.room.AbstractC4742k;
import androidx.room.AbstractC4758x;
import androidx.work.C4902g;
import java.util.Collections;
import java.util.List;
import p767y7.InterfaceC84915k;

/* compiled from: WorkProgressDao_Impl.java */
/* renamed from: x8.s */
/* loaded from: classes12.dex */
public final class C81813s implements InterfaceC81812r {

    /* renamed from: a */
    public final AbstractC4758x f338287a;

    /* renamed from: b */
    public final AbstractC4742k<C81811q> f338288b;

    /* renamed from: c */
    public final AbstractC4737h0 f338289c;

    /* renamed from: d */
    public final AbstractC4737h0 f338290d;

    /* compiled from: WorkProgressDao_Impl.java */
    /* renamed from: x8.s$a */
    public class a extends AbstractC4742k<C81811q> {
        public a(AbstractC4758x abstractC4758x) {
            super(abstractC4758x);
        }

        @Override // androidx.room.AbstractC4742k
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(InterfaceC84915k interfaceC84915k, C81811q c81811q) throws Throwable {
            if (c81811q.getWorkSpecId() == null) {
                interfaceC84915k.mo22650L(1);
            } else {
                interfaceC84915k.mo22656i(1, c81811q.getWorkSpecId());
            }
            byte[] bArrM23391l = C4902g.m23391l(c81811q.getProgress());
            if (bArrM23391l == null) {
                interfaceC84915k.mo22650L(2);
            } else {
                interfaceC84915k.mo22649H(2, bArrM23391l);
            }
        }

        @Override // androidx.room.AbstractC4737h0
        public String createQuery() {
            return "INSERT OR REPLACE INTO `WorkProgress` (`work_spec_id`,`progress`) VALUES (?,?)";
        }
    }

    /* compiled from: WorkProgressDao_Impl.java */
    /* renamed from: x8.s$b */
    public class b extends AbstractC4737h0 {
        public b(AbstractC4758x abstractC4758x) {
            super(abstractC4758x);
        }

        @Override // androidx.room.AbstractC4737h0
        public String createQuery() {
            return "DELETE from WorkProgress where work_spec_id=?";
        }
    }

    /* compiled from: WorkProgressDao_Impl.java */
    /* renamed from: x8.s$c */
    public class c extends AbstractC4737h0 {
        public c(AbstractC4758x abstractC4758x) {
            super(abstractC4758x);
        }

        @Override // androidx.room.AbstractC4737h0
        public String createQuery() {
            return "DELETE FROM WorkProgress";
        }
    }

    public C81813s(AbstractC4758x abstractC4758x) {
        this.f338287a = abstractC4758x;
        this.f338288b = new a(abstractC4758x);
        this.f338289c = new b(abstractC4758x);
        this.f338290d = new c(abstractC4758x);
    }

    /* renamed from: c */
    public static List<Class<?>> m259135c() {
        return Collections.EMPTY_LIST;
    }

    @Override // p731x8.InterfaceC81812r
    /* renamed from: a */
    public void mo259133a() {
        this.f338287a.assertNotSuspendingTransaction();
        InterfaceC84915k interfaceC84915kAcquire = this.f338290d.acquire();
        this.f338287a.beginTransaction();
        try {
            interfaceC84915kAcquire.mo22702q();
            this.f338287a.setTransactionSuccessful();
        } finally {
            this.f338287a.endTransaction();
            this.f338290d.release(interfaceC84915kAcquire);
        }
    }

    @Override // p731x8.InterfaceC81812r
    /* renamed from: b */
    public void mo259134b(C81811q c81811q) {
        this.f338287a.assertNotSuspendingTransaction();
        this.f338287a.beginTransaction();
        try {
            this.f338288b.insert((AbstractC4742k<C81811q>) c81811q);
            this.f338287a.setTransactionSuccessful();
        } finally {
            this.f338287a.endTransaction();
        }
    }

    @Override // p731x8.InterfaceC81812r
    public void delete(String str) {
        this.f338287a.assertNotSuspendingTransaction();
        InterfaceC84915k interfaceC84915kAcquire = this.f338289c.acquire();
        if (str == null) {
            interfaceC84915kAcquire.mo22650L(1);
        } else {
            interfaceC84915kAcquire.mo22656i(1, str);
        }
        this.f338287a.beginTransaction();
        try {
            interfaceC84915kAcquire.mo22702q();
            this.f338287a.setTransactionSuccessful();
        } finally {
            this.f338287a.endTransaction();
            this.f338289c.release(interfaceC84915kAcquire);
        }
    }
}
