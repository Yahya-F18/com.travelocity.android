package ok3;

import android.util.SparseArray;
import androidx.annotation.NonNull;
import ok3.C57846f;

/* compiled from: ComplianceData.java */
/* renamed from: ok3.p */
/* loaded from: classes10.dex */
public abstract class AbstractC57856p {

    /* compiled from: ComplianceData.java */
    /* renamed from: ok3.p$a */
    public static abstract class a {
        @NonNull
        /* renamed from: a */
        public abstract AbstractC57856p mo180999a();

        @NonNull
        /* renamed from: b */
        public abstract a mo181000b(AbstractC57859s abstractC57859s);

        @NonNull
        /* renamed from: c */
        public abstract a mo181001c(b bVar);
    }

    /* compiled from: ComplianceData.java */
    /* renamed from: ok3.p$b */
    public enum b {
        NOT_SET(0),
        EVENT_OVERRIDE(5);


        /* renamed from: g */
        public static final SparseArray<b> f230136g;

        /* renamed from: d */
        public final int f230138d;

        static {
            b bVar = NOT_SET;
            b bVar2 = EVENT_OVERRIDE;
            SparseArray<b> sparseArray = new SparseArray<>();
            f230136g = sparseArray;
            sparseArray.put(0, bVar);
            sparseArray.put(5, bVar2);
        }

        b(int i14) {
            this.f230138d = i14;
        }
    }

    @NonNull
    /* renamed from: a */
    public static a m181056a() {
        return new C57846f.b();
    }

    /* renamed from: b */
    public abstract AbstractC57859s mo180997b();

    /* renamed from: c */
    public abstract b mo180998c();
}
