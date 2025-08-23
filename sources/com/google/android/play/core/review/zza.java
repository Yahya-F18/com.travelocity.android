package com.google.android.play.core.review;

import android.app.PendingIntent;

/* compiled from: com.google.android.play:review@@2.0.1 */
/* loaded from: classes10.dex */
final class zza extends ReviewInfo {

    /* renamed from: d */
    public final PendingIntent f63342d;

    /* renamed from: e */
    public final boolean f63343e;

    public zza(PendingIntent pendingIntent, boolean z14) {
        if (pendingIntent == null) {
            throw new NullPointerException("Null pendingIntent");
        }
        this.f63342d = pendingIntent;
        this.f63343e = z14;
    }

    @Override // com.google.android.play.core.review.ReviewInfo
    /* renamed from: a */
    public final PendingIntent mo52209a() {
        return this.f63342d;
    }

    @Override // com.google.android.play.core.review.ReviewInfo
    /* renamed from: b */
    public final boolean mo52210b() {
        return this.f63343e;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof ReviewInfo) {
            ReviewInfo reviewInfo = (ReviewInfo) obj;
            if (this.f63342d.equals(reviewInfo.mo52209a()) && this.f63343e == reviewInfo.mo52210b()) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        return (true != this.f63343e ? 1237 : 1231) ^ ((this.f63342d.hashCode() ^ 1000003) * 1000003);
    }

    public final String toString() {
        return "ReviewInfo{pendingIntent=" + this.f63342d.toString() + ", isNoOp=" + this.f63343e + "}";
    }
}
