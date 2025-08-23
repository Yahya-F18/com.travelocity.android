package androidx.work;

import android.app.Notification;
import androidx.annotation.NonNull;

/* compiled from: ForegroundInfo.java */
/* renamed from: androidx.work.l */
/* loaded from: classes12.dex */
public final class C4945l {

    /* renamed from: a */
    public final int f27040a;

    /* renamed from: b */
    public final int f27041b;

    /* renamed from: c */
    public final Notification f27042c;

    public C4945l(int i14, @NonNull Notification notification, int i15) {
        this.f27040a = i14;
        this.f27042c = notification;
        this.f27041b = i15;
    }

    /* renamed from: a */
    public int m23582a() {
        return this.f27041b;
    }

    @NonNull
    /* renamed from: b */
    public Notification m23583b() {
        return this.f27042c;
    }

    /* renamed from: c */
    public int m23584c() {
        return this.f27040a;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj == null || C4945l.class != obj.getClass()) {
            return false;
        }
        C4945l c4945l = (C4945l) obj;
        if (this.f27040a == c4945l.f27040a && this.f27041b == c4945l.f27041b) {
            return this.f27042c.equals(c4945l.f27042c);
        }
        return false;
    }

    public int hashCode() {
        return (((this.f27040a * 31) + this.f27041b) * 31) + this.f27042c.hashCode();
    }

    public String toString() {
        return "ForegroundInfo{mNotificationId=" + this.f27040a + ", mForegroundServiceType=" + this.f27041b + ", mNotification=" + this.f27042c + '}';
    }
}
