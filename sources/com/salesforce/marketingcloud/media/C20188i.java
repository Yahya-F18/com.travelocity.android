package com.salesforce.marketingcloud.media;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.salesforce.marketingcloud.media.AbstractC20200u;
import com.salesforce.marketingcloud.media.C20194o;
import java.io.IOException;
import p005a3.C0149a;

/* renamed from: com.salesforce.marketingcloud.media.i */
/* loaded from: classes11.dex */
class C20188i extends AbstractC20200u {

    /* renamed from: c */
    private static final String f68934c = "drawable";

    /* renamed from: a */
    private final Context f68935a;

    /* renamed from: b */
    private int f68936b;

    public C20188i(Context context) {
        this.f68935a = context;
    }

    @Override // com.salesforce.marketingcloud.media.AbstractC20200u
    /* renamed from: a */
    public boolean mo58264a(C20198s c20198s) {
        if ("drawable".equalsIgnoreCase(c20198s.f68987a.getScheme())) {
            this.f68936b = this.f68935a.getResources().getIdentifier(c20198s.f68987a.getHost(), "drawable", this.f68935a.getPackageName());
        }
        return this.f68936b > 0;
    }

    @Override // com.salesforce.marketingcloud.media.AbstractC20200u
    /* renamed from: a */
    public void mo58263a(C20194o c20194o, C20198s c20198s, AbstractC20200u.a aVar) throws IOException {
        Drawable drawable = C0149a.getDrawable(this.f68935a, this.f68936b);
        if (drawable == null) {
            aVar.mo58286a(new IllegalStateException("Invalid res id for drawable"));
        } else {
            aVar.mo58285a(new AbstractC20200u.b(drawable, C20194o.b.MEMORY));
        }
    }
}
