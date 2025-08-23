package dm3;

import com.google.android.play.core.install.InstallState;

/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* renamed from: dm3.a */
/* loaded from: classes10.dex */
public final class C22483a extends InstallState {

    /* renamed from: a */
    public final int f77694a;

    /* renamed from: b */
    public final long f77695b;

    /* renamed from: c */
    public final long f77696c;

    /* renamed from: d */
    public final int f77697d;

    /* renamed from: e */
    public final String f77698e;

    public C22483a(int i14, long j14, long j15, int i15, String str) {
        this.f77694a = i14;
        this.f77695b = j14;
        this.f77696c = j15;
        this.f77697d = i15;
        if (str == null) {
            throw new NullPointerException("Null packageName");
        }
        this.f77698e = str;
    }

    @Override // com.google.android.play.core.install.InstallState
    /* renamed from: a */
    public final long mo52203a() {
        return this.f77695b;
    }

    @Override // com.google.android.play.core.install.InstallState
    /* renamed from: b */
    public final int mo52204b() {
        return this.f77697d;
    }

    @Override // com.google.android.play.core.install.InstallState
    /* renamed from: c */
    public final int mo52205c() {
        return this.f77694a;
    }

    @Override // com.google.android.play.core.install.InstallState
    /* renamed from: d */
    public final String mo52206d() {
        return this.f77698e;
    }

    @Override // com.google.android.play.core.install.InstallState
    /* renamed from: e */
    public final long mo52207e() {
        return this.f77696c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof InstallState) {
            InstallState installState = (InstallState) obj;
            if (this.f77694a == installState.mo52205c() && this.f77695b == installState.mo52203a() && this.f77696c == installState.mo52207e() && this.f77697d == installState.mo52204b() && this.f77698e.equals(installState.mo52206d())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int i14 = this.f77694a ^ 1000003;
        long j14 = this.f77695b;
        long j15 = this.f77696c;
        return this.f77698e.hashCode() ^ (((((((i14 * 1000003) ^ ((int) (j14 ^ (j14 >>> 32)))) * 1000003) ^ ((int) ((j15 >>> 32) ^ j15))) * 1000003) ^ this.f77697d) * 1000003);
    }

    public final String toString() {
        return "InstallState{installStatus=" + this.f77694a + ", bytesDownloaded=" + this.f77695b + ", totalBytesToDownload=" + this.f77696c + ", installErrorCode=" + this.f77697d + ", packageName=" + this.f77698e + "}";
    }
}
