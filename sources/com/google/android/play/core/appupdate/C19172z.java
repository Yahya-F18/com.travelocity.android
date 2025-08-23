package com.google.android.play.core.appupdate;

/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* renamed from: com.google.android.play.core.appupdate.z */
/* loaded from: classes10.dex */
public final class C19172z extends AbstractC19121d {

    /* renamed from: a */
    public final int f63324a;

    /* renamed from: b */
    public final boolean f63325b;

    public /* synthetic */ C19172z(int i14, boolean z14, C19171y c19171y) {
        this.f63324a = i14;
        this.f63325b = z14;
    }

    @Override // com.google.android.play.core.appupdate.AbstractC19121d
    /* renamed from: a */
    public final boolean mo52131a() {
        return this.f63325b;
    }

    @Override // com.google.android.play.core.appupdate.AbstractC19121d
    /* renamed from: b */
    public final int mo52132b() {
        return this.f63324a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof AbstractC19121d) {
            AbstractC19121d abstractC19121d = (AbstractC19121d) obj;
            if (this.f63324a == abstractC19121d.mo52132b() && this.f63325b == abstractC19121d.mo52131a()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (true != this.f63325b ? 1237 : 1231) ^ ((this.f63324a ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "AppUpdateOptions{appUpdateType=" + this.f63324a + ", allowAssetPackDeletion=" + this.f63325b + "}";
    }
}
