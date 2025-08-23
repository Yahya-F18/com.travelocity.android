package p731x8;

import android.database.Cursor;
import androidx.room.AbstractC4742k;
import androidx.room.AbstractC4758x;
import androidx.room.C4723a0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import p665v7.C77326b;
import p767y7.InterfaceC84915k;

/* compiled from: DependencyDao_Impl.java */
/* renamed from: x8.c */
/* loaded from: classes12.dex */
public final class C81797c implements InterfaceC81795b {

    /* renamed from: a */
    public final AbstractC4758x f338260a;

    /* renamed from: b */
    public final AbstractC4742k<C81793a> f338261b;

    /* compiled from: DependencyDao_Impl.java */
    /* renamed from: x8.c$a */
    public class a extends AbstractC4742k<C81793a> {
        public a(AbstractC4758x abstractC4758x) {
            super(abstractC4758x);
        }

        @Override // androidx.room.AbstractC4742k
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(InterfaceC84915k interfaceC84915k, C81793a c81793a) {
            if (c81793a.getWorkSpecId() == null) {
                interfaceC84915k.mo22650L(1);
            } else {
                interfaceC84915k.mo22656i(1, c81793a.getWorkSpecId());
            }
            if (c81793a.getPrerequisiteId() == null) {
                interfaceC84915k.mo22650L(2);
            } else {
                interfaceC84915k.mo22656i(2, c81793a.getPrerequisiteId());
            }
        }

        @Override // androidx.room.AbstractC4737h0
        public String createQuery() {
            return "INSERT OR IGNORE INTO `Dependency` (`work_spec_id`,`prerequisite_id`) VALUES (?,?)";
        }
    }

    public C81797c(AbstractC4758x abstractC4758x) {
        this.f338260a = abstractC4758x;
        this.f338261b = new a(abstractC4758x);
    }

    /* renamed from: e */
    public static List<Class<?>> m259099e() {
        return Collections.EMPTY_LIST;
    }

    @Override // p731x8.InterfaceC81795b
    /* renamed from: a */
    public List<String> mo259085a(String str) {
        C4723a0 c4723a0M22647b = C4723a0.m22647b("SELECT work_spec_id FROM dependency WHERE prerequisite_id=?", 1);
        if (str == null) {
            c4723a0M22647b.mo22650L(1);
        } else {
            c4723a0M22647b.mo22656i(1, str);
        }
        this.f338260a.assertNotSuspendingTransaction();
        Cursor cursorM242635c = C77326b.m242635c(this.f338260a, c4723a0M22647b, false, null);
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

    @Override // p731x8.InterfaceC81795b
    /* renamed from: b */
    public boolean mo259086b(String str) {
        C4723a0 c4723a0M22647b = C4723a0.m22647b("SELECT COUNT(*)=0 FROM dependency WHERE work_spec_id=? AND prerequisite_id IN (SELECT id FROM workspec WHERE state!=2)", 1);
        if (str == null) {
            c4723a0M22647b.mo22650L(1);
        } else {
            c4723a0M22647b.mo22656i(1, str);
        }
        this.f338260a.assertNotSuspendingTransaction();
        boolean z14 = false;
        Cursor cursorM242635c = C77326b.m242635c(this.f338260a, c4723a0M22647b, false, null);
        try {
            if (cursorM242635c.moveToFirst()) {
                z14 = cursorM242635c.getInt(0) != 0;
            }
            return z14;
        } finally {
            cursorM242635c.close();
            c4723a0M22647b.release();
        }
    }

    @Override // p731x8.InterfaceC81795b
    /* renamed from: c */
    public void mo259087c(C81793a c81793a) {
        this.f338260a.assertNotSuspendingTransaction();
        this.f338260a.beginTransaction();
        try {
            this.f338261b.insert((AbstractC4742k<C81793a>) c81793a);
            this.f338260a.setTransactionSuccessful();
        } finally {
            this.f338260a.endTransaction();
        }
    }

    @Override // p731x8.InterfaceC81795b
    /* renamed from: d */
    public boolean mo259088d(String str) {
        C4723a0 c4723a0M22647b = C4723a0.m22647b("SELECT COUNT(*)>0 FROM dependency WHERE prerequisite_id=?", 1);
        if (str == null) {
            c4723a0M22647b.mo22650L(1);
        } else {
            c4723a0M22647b.mo22656i(1, str);
        }
        this.f338260a.assertNotSuspendingTransaction();
        boolean z14 = false;
        Cursor cursorM242635c = C77326b.m242635c(this.f338260a, c4723a0M22647b, false, null);
        try {
            if (cursorM242635c.moveToFirst()) {
                z14 = cursorM242635c.getInt(0) != 0;
            }
            return z14;
        } finally {
            cursorM242635c.close();
            c4723a0M22647b.release();
        }
    }
}
