package ep3;

import androidx.annotation.NonNull;
import com.google.firebase.remoteconfig.internal.C19411c;

/* compiled from: FirebaseRemoteConfigSettings.java */
/* renamed from: ep3.j */
/* loaded from: classes10.dex */
public class C25408j {

    /* renamed from: a */
    public final long f91593a;

    /* renamed from: b */
    public final long f91594b;

    /* compiled from: FirebaseRemoteConfigSettings.java */
    /* renamed from: ep3.j$b */
    public static class b {

        /* renamed from: a */
        public long f91595a = 60;

        /* renamed from: b */
        public long f91596b = C19411c.f64153j;

        @NonNull
        /* renamed from: c */
        public C25408j m75345c() {
            return new C25408j(this);
        }

        @NonNull
        /* renamed from: d */
        public b m75346d(long j14) throws IllegalArgumentException {
            if (j14 < 0) {
                throw new IllegalArgumentException(String.format("Fetch connection timeout has to be a non-negative number. %d is an invalid argument", Long.valueOf(j14)));
            }
            this.f91595a = j14;
            return this;
        }

        @NonNull
        /* renamed from: e */
        public b m75347e(long j14) {
            if (j14 >= 0) {
                this.f91596b = j14;
                return this;
            }
            throw new IllegalArgumentException("Minimum interval between fetches has to be a non-negative number. " + j14 + " is an invalid argument");
        }
    }

    public C25408j(b bVar) {
        this.f91593a = bVar.f91595a;
        this.f91594b = bVar.f91596b;
    }
}
