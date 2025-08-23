package com.salesforce.marketingcloud.media;

import android.annotation.SuppressLint;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.widget.ImageView;
import com.salesforce.marketingcloud.media.AbstractC20200u;

@SuppressLint({"UnknownNullness"})
/* renamed from: com.salesforce.marketingcloud.media.l */
/* loaded from: classes11.dex */
public final class C20191l extends BitmapDrawable {
    public C20191l(Context context, Bitmap bitmap) {
        super(context.getResources(), bitmap);
    }

    /* renamed from: a */
    public static void m58265a(ImageView imageView, Context context, AbstractC20200u.b bVar) {
        if (bVar.m58347d()) {
            imageView.setImageDrawable(new C20191l(context, bVar.m58344a()));
        } else if (bVar.m58348e()) {
            imageView.setImageDrawable(bVar.m58345b());
        }
    }
}
