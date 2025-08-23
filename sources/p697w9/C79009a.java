package p697w9;

import android.graphics.Paint;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffXfermode;
import android.os.Build;
import android.os.LocaleList;
import androidx.annotation.NonNull;
import com.expedia.bookings.data.SuggestionResultType;
import p315ia.C33943g;

/* compiled from: LPaint.java */
/* renamed from: w9.a */
/* loaded from: classes12.dex */
public class C79009a extends Paint {
    public C79009a() {
    }

    @Override // android.graphics.Paint
    public void setAlpha(int i14) {
        if (Build.VERSION.SDK_INT >= 30) {
            super.setAlpha(C33943g.m100995c(i14, 0, SuggestionResultType.REGION));
        } else {
            setColor((C33943g.m100995c(i14, 0, SuggestionResultType.REGION) << 24) | (getColor() & 16777215));
        }
    }

    public C79009a(int i14) {
        super(i14);
    }

    public C79009a(PorterDuff.Mode mode) {
        setXfermode(new PorterDuffXfermode(mode));
    }

    public C79009a(int i14, PorterDuff.Mode mode) {
        super(i14);
        setXfermode(new PorterDuffXfermode(mode));
    }

    @Override // android.graphics.Paint
    public void setTextLocales(@NonNull LocaleList localeList) {
    }
}
