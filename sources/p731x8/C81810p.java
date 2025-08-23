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

/* compiled from: WorkNameDao_Impl.java */
/* renamed from: x8.p */
/* loaded from: classes12.dex */
public final class C81810p implements InterfaceC81809o {

    /* renamed from: a */
    public final AbstractC4758x f338282a;

    /* renamed from: b */
    public final AbstractC4742k<C81808n> f338283b;

    /* compiled from: WorkNameDao_Impl.java */
    /* renamed from: x8.p$a */
    public class a extends AbstractC4742k<C81808n> {
        public a(AbstractC4758x abstractC4758x) {
            super(abstractC4758x);
        }

        @Override // androidx.room.AbstractC4742k
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(InterfaceC84915k interfaceC84915k, C81808n c81808n) {
            if (c81808n.getName() == null) {
                interfaceC84915k.mo22650L(1);
            } else {
                interfaceC84915k.mo22656i(1, c81808n.getName());
            }
            if (c81808n.getWorkSpecId() == null) {
                interfaceC84915k.mo22650L(2);
            } else {
                interfaceC84915k.mo22656i(2, c81808n.getWorkSpecId());
            }
        }

        @Override // androidx.room.AbstractC4737h0
        public String createQuery() {
            return "INSERT OR IGNORE INTO `WorkName` (`name`,`work_spec_id`) VALUES (?,?)";
        }
    }

    public C81810p(AbstractC4758x abstractC4758x) {
        this.f338282a = abstractC4758x;
        this.f338283b = new a(abstractC4758x);
    }

    /* renamed from: c */
    public static List<Class<?>> m259129c() {
        return Collections.EMPTY_LIST;
    }

    @Override // p731x8.InterfaceC81809o
    /* renamed from: a */
    public List<String> mo259127a(String str) {
        C4723a0 c4723a0M22647b = C4723a0.m22647b("SELECT name FROM workname WHERE work_spec_id=?", 1);
        if (str == null) {
            c4723a0M22647b.mo22650L(1);
        } else {
            c4723a0M22647b.mo22656i(1, str);
        }
        this.f338282a.assertNotSuspendingTransaction();
        Cursor cursorM242635c = C77326b.m242635c(this.f338282a, c4723a0M22647b, false, null);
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

    @Override // p731x8.InterfaceC81809o
    /* renamed from: b */
    public void mo259128b(C81808n c81808n) {
        this.f338282a.assertNotSuspendingTransaction();
        this.f338282a.beginTransaction();
        try {
            this.f338283b.insert((AbstractC4742k<C81808n>) c81808n);
            this.f338282a.setTransactionSuccessful();
        } finally {
            this.f338282a.endTransaction();
        }
    }
}
