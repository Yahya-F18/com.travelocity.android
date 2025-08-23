package p731x8;

import android.database.Cursor;
import androidx.room.AbstractC4737h0;
import androidx.room.AbstractC4742k;
import androidx.room.AbstractC4758x;
import androidx.room.C4723a0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Set;
import p665v7.C77326b;
import p731x8.InterfaceC81820z;
import p767y7.InterfaceC84915k;

/* compiled from: WorkTagDao_Impl.java */
/* renamed from: x8.a0 */
/* loaded from: classes12.dex */
public final class C81794a0 implements InterfaceC81820z {

    /* renamed from: a */
    public final AbstractC4758x f338250a;

    /* renamed from: b */
    public final AbstractC4742k<C81819y> f338251b;

    /* renamed from: c */
    public final AbstractC4737h0 f338252c;

    /* compiled from: WorkTagDao_Impl.java */
    /* renamed from: x8.a0$a */
    public class a extends AbstractC4742k<C81819y> {
        public a(AbstractC4758x abstractC4758x) {
            super(abstractC4758x);
        }

        @Override // androidx.room.AbstractC4742k
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(InterfaceC84915k interfaceC84915k, C81819y c81819y) {
            if (c81819y.getTag() == null) {
                interfaceC84915k.mo22650L(1);
            } else {
                interfaceC84915k.mo22656i(1, c81819y.getTag());
            }
            if (c81819y.getWorkSpecId() == null) {
                interfaceC84915k.mo22650L(2);
            } else {
                interfaceC84915k.mo22656i(2, c81819y.getWorkSpecId());
            }
        }

        @Override // androidx.room.AbstractC4737h0
        public String createQuery() {
            return "INSERT OR IGNORE INTO `WorkTag` (`tag`,`work_spec_id`) VALUES (?,?)";
        }
    }

    /* compiled from: WorkTagDao_Impl.java */
    /* renamed from: x8.a0$b */
    public class b extends AbstractC4737h0 {
        public b(AbstractC4758x abstractC4758x) {
            super(abstractC4758x);
        }

        @Override // androidx.room.AbstractC4737h0
        public String createQuery() {
            return "DELETE FROM worktag WHERE work_spec_id=?";
        }
    }

    public C81794a0(AbstractC4758x abstractC4758x) {
        this.f338250a = abstractC4758x;
        this.f338251b = new a(abstractC4758x);
        this.f338252c = new b(abstractC4758x);
    }

    /* renamed from: f */
    public static List<Class<?>> m259079f() {
        return Collections.EMPTY_LIST;
    }

    @Override // p731x8.InterfaceC81820z
    /* renamed from: b */
    public void mo259080b(String str) {
        this.f338250a.assertNotSuspendingTransaction();
        InterfaceC84915k interfaceC84915kAcquire = this.f338252c.acquire();
        if (str == null) {
            interfaceC84915kAcquire.mo22650L(1);
        } else {
            interfaceC84915kAcquire.mo22656i(1, str);
        }
        this.f338250a.beginTransaction();
        try {
            interfaceC84915kAcquire.mo22702q();
            this.f338250a.setTransactionSuccessful();
        } finally {
            this.f338250a.endTransaction();
            this.f338252c.release(interfaceC84915kAcquire);
        }
    }

    @Override // p731x8.InterfaceC81820z
    /* renamed from: c */
    public void mo259081c(String str, Set<String> set) {
        InterfaceC81820z.a.m259203a(this, str, set);
    }

    @Override // p731x8.InterfaceC81820z
    /* renamed from: d */
    public List<String> mo259082d(String str) {
        C4723a0 c4723a0M22647b = C4723a0.m22647b("SELECT DISTINCT tag FROM worktag WHERE work_spec_id=?", 1);
        if (str == null) {
            c4723a0M22647b.mo22650L(1);
        } else {
            c4723a0M22647b.mo22656i(1, str);
        }
        this.f338250a.assertNotSuspendingTransaction();
        Cursor cursorM242635c = C77326b.m242635c(this.f338250a, c4723a0M22647b, false, null);
        try {
            ArrayList arrayList = new ArrayList(cursorM242635c.getCount());
            while (cursorM242635c.moveToNext()) {
                arrayList.add(cursorM242635c.isNull(0) ? null : cursorM242635c.getString(0));
            }
            return arrayList;
        } finally {
            cursorM242635c.close();
            c4723a0M22647b.release();
        }
    }

    @Override // p731x8.InterfaceC81820z
    /* renamed from: e */
    public void mo259083e(C81819y c81819y) {
        this.f338250a.assertNotSuspendingTransaction();
        this.f338250a.beginTransaction();
        try {
            this.f338251b.insert((AbstractC4742k<C81819y>) c81819y);
            this.f338250a.setTransactionSuccessful();
        } finally {
            this.f338250a.endTransaction();
        }
    }
}
