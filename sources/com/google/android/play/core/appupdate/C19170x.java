package com.google.android.play.core.appupdate;

import com.google.android.play.core.appupdate.AbstractC19121d;

/* compiled from: com.google.android.play:app-update@@2.1.0 */
/* renamed from: com.google.android.play.core.appupdate.x */
/* loaded from: classes10.dex */
public final class C19170x extends AbstractC19121d.a {

    /* renamed from: a */
    public int f63321a;

    /* renamed from: b */
    public boolean f63322b;

    /* renamed from: c */
    public byte f63323c;

    @Override // com.google.android.play.core.appupdate.AbstractC19121d.a
    /* renamed from: a */
    public final AbstractC19121d mo52133a() {
        if (this.f63323c == 3) {
            return new C19172z(this.f63321a, this.f63322b, null);
        }
        StringBuilder sb4 = new StringBuilder();
        if ((this.f63323c & 1) == 0) {
            sb4.append(" appUpdateType");
        }
        if ((this.f63323c & 2) == 0) {
            sb4.append(" allowAssetPackDeletion");
        }
        throw new IllegalStateException("Missing required properties:".concat(sb4.toString()));
    }

    @Override // com.google.android.play.core.appupdate.AbstractC19121d.a
    /* renamed from: b */
    public final AbstractC19121d.a mo52134b(boolean z14) {
        this.f63322b = z14;
        this.f63323c = (byte) (this.f63323c | 2);
        return this;
    }

    /* renamed from: c */
    public final AbstractC19121d.a m52201c(int i14) {
        this.f63321a = i14;
        this.f63323c = (byte) (this.f63323c | 1);
        return this;
    }
}
