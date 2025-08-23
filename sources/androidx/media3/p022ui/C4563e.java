package androidx.media3.p022ui;

import android.graphics.Color;
import androidx.media3.common.util.C4197k0;
import com.p063eg.shareduicomponents.common.typeahead.TypeaheadConstants;

/* compiled from: HtmlUtils.java */
/* renamed from: androidx.media3.ui.e */
/* loaded from: classes12.dex */
public final class C4563e {
    /* renamed from: a */
    public static String m21965a(String str) {
        return TypeaheadConstants.DOT_VALUE + str + ",." + str + " *";
    }

    /* renamed from: b */
    public static String m21966b(int i14) {
        return C4197k0.m19196G("rgba(%d,%d,%d,%.3f)", Integer.valueOf(Color.red(i14)), Integer.valueOf(Color.green(i14)), Integer.valueOf(Color.blue(i14)), Double.valueOf(Color.alpha(i14) / 255.0d));
    }
}
