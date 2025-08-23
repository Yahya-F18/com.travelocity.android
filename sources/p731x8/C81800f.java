package p731x8;

import android.database.Cursor;
import androidx.room.AbstractC4742k;
import androidx.room.AbstractC4758x;
import androidx.room.C4723a0;
import java.util.Collections;
import java.util.List;
import p665v7.C77326b;
import p767y7.InterfaceC84915k;

/* compiled from: PreferenceDao_Impl.java */
/* renamed from: x8.f */
/* loaded from: classes12.dex */
public final class C81800f implements InterfaceC81799e {

    /* renamed from: a */
    public final AbstractC4758x f338265a;

    /* renamed from: b */
    public final AbstractC4742k<Preference> f338266b;

    /* compiled from: PreferenceDao_Impl.java */
    /* renamed from: x8.f$a */
    public class a extends AbstractC4742k<Preference> {
        public a(AbstractC4758x abstractC4758x) {
            super(abstractC4758x);
        }

        @Override // androidx.room.AbstractC4742k
        /* renamed from: a, reason: merged with bridge method [inline-methods] */
        public void bind(InterfaceC84915k interfaceC84915k, Preference preference) {
            if (preference.getKey() == null) {
                interfaceC84915k.mo22650L(1);
            } else {
                interfaceC84915k.mo22656i(1, preference.getKey());
            }
            if (preference.getValue() == null) {
                interfaceC84915k.mo22650L(2);
            } else {
                interfaceC84915k.mo22648G(2, preference.getValue().longValue());
            }
        }

        @Override // androidx.room.AbstractC4737h0
        public String createQuery() {
            return "INSERT OR REPLACE INTO `Preference` (`key`,`long_value`) VALUES (?,?)";
        }
    }

    public C81800f(AbstractC4758x abstractC4758x) {
        this.f338265a = abstractC4758x;
        this.f338266b = new a(abstractC4758x);
    }

    /* renamed from: c */
    public static List<Class<?>> m259105c() {
        return Collections.EMPTY_LIST;
    }

    @Override // p731x8.InterfaceC81799e
    /* renamed from: a */
    public void mo259103a(Preference preference) {
        this.f338265a.assertNotSuspendingTransaction();
        this.f338265a.beginTransaction();
        try {
            this.f338266b.insert((AbstractC4742k<Preference>) preference);
            this.f338265a.setTransactionSuccessful();
        } finally {
            this.f338265a.endTransaction();
        }
    }

    @Override // p731x8.InterfaceC81799e
    /* renamed from: b */
    public Long mo259104b(String str) {
        C4723a0 c4723a0M22647b = C4723a0.m22647b("SELECT long_value FROM Preference where `key`=?", 1);
        if (str == null) {
            c4723a0M22647b.mo22650L(1);
        } else {
            c4723a0M22647b.mo22656i(1, str);
        }
        this.f338265a.assertNotSuspendingTransaction();
        Long lValueOf = null;
        Cursor cursorM242635c = C77326b.m242635c(this.f338265a, c4723a0M22647b, false, null);
        try {
            if (cursorM242635c.moveToFirst() && !cursorM242635c.isNull(0)) {
                lValueOf = Long.valueOf(cursorM242635c.getLong(0));
            }
            return lValueOf;
        } finally {
            cursorM242635c.close();
            c4723a0M22647b.release();
        }
    }
}
