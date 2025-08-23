package p731x8;

import android.database.Cursor;
import androidx.room.AbstractC4737h0;
import androidx.room.AbstractC4742k;
import androidx.room.AbstractC4758x;
import androidx.room.C4723a0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p665v7.C77325a;
import p665v7.C77326b;
import p731x8.InterfaceC81804j;
import p767y7.InterfaceC84915k;

/* compiled from: SystemIdInfoDao_Impl.java */
/* renamed from: x8.k */
/* loaded from: classes12.dex */
public final class C81805k implements InterfaceC81804j {

    /* renamed from: a */
    public final AbstractC4758x f338271a;

    /* renamed from: b */
    public final AbstractC4742k<SystemIdInfo> f338272b;

    /* renamed from: c */
    public final AbstractC4737h0 f338273c;

    /* renamed from: d */
    public final AbstractC4737h0 f338274d;

    /* compiled from: SystemIdInfoDao_Impl.java */
    /* renamed from: x8.k$a */
    public class a extends AbstractC4742k<SystemIdInfo> {
        public a(AbstractC4758x abstractC4758x) {
            super(abstractC4758x);
        }

        @Override // androidx.room.AbstractC4742k
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(InterfaceC84915k interfaceC84915k, SystemIdInfo systemIdInfo) {
            String str = systemIdInfo.workSpecId;
            if (str == null) {
                interfaceC84915k.mo22650L(1);
            } else {
                interfaceC84915k.mo22656i(1, str);
            }
            interfaceC84915k.mo22648G(2, systemIdInfo.getGeneration());
            interfaceC84915k.mo22648G(3, systemIdInfo.systemId);
        }

        @Override // androidx.room.AbstractC4737h0
        public String createQuery() {
            return "INSERT OR REPLACE INTO `SystemIdInfo` (`work_spec_id`,`generation`,`system_id`) VALUES (?,?,?)";
        }
    }

    /* compiled from: SystemIdInfoDao_Impl.java */
    /* renamed from: x8.k$b */
    public class b extends AbstractC4737h0 {
        public b(AbstractC4758x abstractC4758x) {
            super(abstractC4758x);
        }

        @Override // androidx.room.AbstractC4737h0
        public String createQuery() {
            return "DELETE FROM SystemIdInfo where work_spec_id=? AND generation=?";
        }
    }

    /* compiled from: SystemIdInfoDao_Impl.java */
    /* renamed from: x8.k$c */
    public class c extends AbstractC4737h0 {
        public c(AbstractC4758x abstractC4758x) {
            super(abstractC4758x);
        }

        @Override // androidx.room.AbstractC4737h0
        public String createQuery() {
            return "DELETE FROM SystemIdInfo where work_spec_id=?";
        }
    }

    public C81805k(AbstractC4758x abstractC4758x) {
        this.f338271a = abstractC4758x;
        this.f338272b = new a(abstractC4758x);
        this.f338273c = new b(abstractC4758x);
        this.f338274d = new c(abstractC4758x);
    }

    /* renamed from: j */
    public static List<Class<?>> m259120j() {
        return Collections.EMPTY_LIST;
    }

    @Override // p731x8.InterfaceC81804j
    /* renamed from: c */
    public SystemIdInfo mo259111c(String str, int i14) {
        C4723a0 c4723a0M22647b = C4723a0.m22647b("SELECT * FROM SystemIdInfo WHERE work_spec_id=? AND generation=?", 2);
        if (str == null) {
            c4723a0M22647b.mo22650L(1);
        } else {
            c4723a0M22647b.mo22656i(1, str);
        }
        c4723a0M22647b.mo22648G(2, i14);
        this.f338271a.assertNotSuspendingTransaction();
        SystemIdInfo systemIdInfo = null;
        String string = null;
        Cursor cursorM242635c = C77326b.m242635c(this.f338271a, c4723a0M22647b, false, null);
        try {
            int iM242632d = C77325a.m242632d(cursorM242635c, "work_spec_id");
            int iM242632d2 = C77325a.m242632d(cursorM242635c, "generation");
            int iM242632d3 = C77325a.m242632d(cursorM242635c, "system_id");
            if (cursorM242635c.moveToFirst()) {
                if (!cursorM242635c.isNull(iM242632d)) {
                    string = cursorM242635c.getString(iM242632d);
                }
                systemIdInfo = new SystemIdInfo(string, cursorM242635c.getInt(iM242632d2), cursorM242635c.getInt(iM242632d3));
            }
            return systemIdInfo;
        } finally {
            cursorM242635c.close();
            c4723a0M22647b.release();
        }
    }

    @Override // p731x8.InterfaceC81804j
    /* renamed from: d */
    public void mo259112d(WorkGenerationalId workGenerationalId) {
        InterfaceC81804j.a.m259119b(this, workGenerationalId);
    }

    @Override // p731x8.InterfaceC81804j
    /* renamed from: e */
    public SystemIdInfo mo259113e(WorkGenerationalId workGenerationalId) {
        return InterfaceC81804j.a.m259118a(this, workGenerationalId);
    }

    @Override // p731x8.InterfaceC81804j
    /* renamed from: f */
    public List<String> mo259114f() {
        C4723a0 c4723a0M22647b = C4723a0.m22647b("SELECT DISTINCT work_spec_id FROM SystemIdInfo", 0);
        this.f338271a.assertNotSuspendingTransaction();
        Cursor cursorM242635c = C77326b.m242635c(this.f338271a, c4723a0M22647b, false, null);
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

    @Override // p731x8.InterfaceC81804j
    /* renamed from: g */
    public void mo259115g(String str, int i14) {
        this.f338271a.assertNotSuspendingTransaction();
        InterfaceC84915k interfaceC84915kAcquire = this.f338273c.acquire();
        if (str == null) {
            interfaceC84915kAcquire.mo22650L(1);
        } else {
            interfaceC84915kAcquire.mo22656i(1, str);
        }
        interfaceC84915kAcquire.mo22648G(2, i14);
        this.f338271a.beginTransaction();
        try {
            interfaceC84915kAcquire.mo22702q();
            this.f338271a.setTransactionSuccessful();
        } finally {
            this.f338271a.endTransaction();
            this.f338273c.release(interfaceC84915kAcquire);
        }
    }

    @Override // p731x8.InterfaceC81804j
    /* renamed from: h */
    public void mo259116h(SystemIdInfo systemIdInfo) {
        this.f338271a.assertNotSuspendingTransaction();
        this.f338271a.beginTransaction();
        try {
            this.f338272b.insert((AbstractC4742k<SystemIdInfo>) systemIdInfo);
            this.f338271a.setTransactionSuccessful();
        } finally {
            this.f338271a.endTransaction();
        }
    }

    @Override // p731x8.InterfaceC81804j
    /* renamed from: i */
    public void mo259117i(String str) {
        this.f338271a.assertNotSuspendingTransaction();
        InterfaceC84915k interfaceC84915kAcquire = this.f338274d.acquire();
        if (str == null) {
            interfaceC84915kAcquire.mo22650L(1);
        } else {
            interfaceC84915kAcquire.mo22656i(1, str);
        }
        this.f338271a.beginTransaction();
        try {
            interfaceC84915kAcquire.mo22702q();
            this.f338271a.setTransactionSuccessful();
        } finally {
            this.f338271a.endTransaction();
            this.f338274d.release(interfaceC84915kAcquire);
        }
    }
}
