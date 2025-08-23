package nn3;

import androidx.annotation.NonNull;

/* compiled from: InstallIdProvider.java */
/* renamed from: nn3.l0 */
/* loaded from: classes10.dex */
public interface InterfaceC55705l0 {

    /* compiled from: InstallIdProvider.java */
    /* renamed from: nn3.l0$a */
    public static abstract class a {
        /* renamed from: a */
        public static a m173784a(String str, FirebaseInstallationId c55701j0) {
            return new C55685c(str, c55701j0.getFid(), c55701j0.getAuthToken());
        }

        /* renamed from: b */
        public static a m173785b(String str) {
            return new C55685c(str, null, null);
        }

        @NonNull
        /* renamed from: c */
        public abstract String mo173682c();

        /* renamed from: d */
        public abstract String mo173683d();

        /* renamed from: e */
        public abstract String mo173684e();
    }

    /* renamed from: a */
    a mo173766a();
}
