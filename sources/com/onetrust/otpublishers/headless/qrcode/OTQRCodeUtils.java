package com.onetrust.otpublishers.headless.qrcode;

import android.app.Activity;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.util.DisplayMetrics;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import bq3.C6900b;
import com.onetrust.otpublishers.headless.Internal.C19598b;
import com.onetrust.otpublishers.headless.Internal.Log.OTLogger;
import java.util.EnumMap;
import yp3.C85886d;
import yp3.EnumC85883a;
import yp3.EnumC85885c;

/* loaded from: classes11.dex */
public final class OTQRCodeUtils {
    private OTQRCodeUtils() {
    }

    /* renamed from: a */
    public static C6900b m56137a(@NonNull String str, int i14, int i15, boolean z14) {
        int i16 = z14 ? 1 : 2;
        try {
            EnumMap enumMap = new EnumMap(EnumC85885c.class);
            enumMap.put((EnumMap) EnumC85885c.CHARACTER_SET, (EnumC85885c) "UTF-8");
            enumMap.put((EnumMap) EnumC85885c.MARGIN, (EnumC85885c) Integer.valueOf(i16));
            return new C85886d().mo67327a(str, EnumC85883a.QR_CODE, i15, i14, enumMap);
        } catch (Exception e14) {
            OTLogger.m55341a(6, "OTQRCodeUtils", "encodeToBitmap(): " + e14);
            return null;
        }
    }

    /* renamed from: b */
    public static void m56138b(@NonNull String str, @NonNull Activity activity, String str2, String str3, ImageView imageView, boolean z14) {
        try {
            activity.getWindowManager().getDefaultDisplay().getMetrics(new DisplayMetrics());
            int i14 = (int) (r0.widthPixels * 0.2d);
            C6900b c6900bM56137a = m56137a(str, (int) (r0.heightPixels * 0.3d), i14, z14);
            if (c6900bM56137a == null) {
                OTLogger.m55341a(6, "OTQRCodeUtils", "encodeToBitmap(): null bitMatrix");
                return;
            }
            int iM29663g = c6900bM56137a.m29663g();
            int iM29662f = c6900bM56137a.m29662f();
            int[] iArr = new int[iM29663g * iM29662f];
            if (C19598b.m55455u(str2) || C19598b.m55455u(str3)) {
                return;
            }
            int color = Color.parseColor(str2);
            int color2 = Color.parseColor(str3);
            for (int i15 = 0; i15 < iM29662f; i15++) {
                int i16 = i15 * iM29663g;
                for (int i17 = 0; i17 < iM29663g; i17++) {
                    iArr[i16 + i17] = c6900bM56137a.m29661e(i17, i15) ? color2 : color;
                }
            }
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(iM29663g, iM29662f, Bitmap.Config.ARGB_8888);
            bitmapCreateBitmap.setPixels(iArr, 0, i14, 0, 0, iM29663g, iM29662f);
            imageView.setImageBitmap(bitmapCreateBitmap);
        } catch (Exception e14) {
            OTLogger.m55341a(6, "OTQRCodeUtils", "encodeToBitmap(): " + e14);
        }
    }
}
