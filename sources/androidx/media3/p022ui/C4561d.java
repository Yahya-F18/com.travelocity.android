package androidx.media3.p022ui;

import android.content.res.Resources;
import android.text.TextUtils;
import androidx.media3.common.C4165a;
import androidx.media3.common.util.C4176a;
import androidx.media3.common.util.C4197k0;
import java.util.Locale;
import p200e5.C24025v;

/* compiled from: DefaultTrackNameProvider.java */
/* renamed from: androidx.media3.ui.d */
/* loaded from: classes12.dex */
public class C4561d implements InterfaceC4578l0 {

    /* renamed from: a */
    public final Resources f25428a;

    public C4561d(Resources resources) {
        this.f25428a = (Resources) C4176a.m19074e(resources);
    }

    /* renamed from: i */
    public static int m21941i(C4165a c4165a) {
        int iM70759k = C24025v.m70759k(c4165a.f22776l);
        if (iM70759k != -1) {
            return iM70759k;
        }
        if (C24025v.m70762n(c4165a.f22773i) != null) {
            return 2;
        }
        if (C24025v.m70751c(c4165a.f22773i) != null) {
            return 1;
        }
        if (c4165a.f22781q == -1 && c4165a.f22782r == -1) {
            return (c4165a.f22789y == -1 && c4165a.f22790z == -1) ? -1 : 1;
        }
        return 2;
    }

    @Override // androidx.media3.p022ui.InterfaceC4578l0
    /* renamed from: a */
    public String mo21942a(C4165a c4165a) {
        int iM21941i = m21941i(c4165a);
        String strM21950j = iM21941i == 2 ? m21950j(m21949h(c4165a), m21948g(c4165a), m21944c(c4165a)) : iM21941i == 1 ? m21950j(m21946e(c4165a), m21943b(c4165a), m21944c(c4165a)) : m21946e(c4165a);
        return strM21950j.length() == 0 ? this.f25428a.getString(C4548R.string.exo_track_unknown) : strM21950j;
    }

    /* renamed from: b */
    public final String m21943b(C4165a c4165a) {
        int i14 = c4165a.f22789y;
        return (i14 == -1 || i14 < 1) ? "" : i14 != 1 ? i14 != 2 ? (i14 == 6 || i14 == 7) ? this.f25428a.getString(C4548R.string.exo_track_surround_5_point_1) : i14 != 8 ? this.f25428a.getString(C4548R.string.exo_track_surround) : this.f25428a.getString(C4548R.string.exo_track_surround_7_point_1) : this.f25428a.getString(C4548R.string.exo_track_stereo) : this.f25428a.getString(C4548R.string.exo_track_mono);
    }

    /* renamed from: c */
    public final String m21944c(C4165a c4165a) {
        int i14 = c4165a.f22772h;
        return i14 == -1 ? "" : this.f25428a.getString(C4548R.string.exo_track_bitrate, Float.valueOf(i14 / 1000000.0f));
    }

    /* renamed from: d */
    public final String m21945d(C4165a c4165a) {
        return TextUtils.isEmpty(c4165a.f22766b) ? "" : c4165a.f22766b;
    }

    /* renamed from: e */
    public final String m21946e(C4165a c4165a) {
        String strM21950j = m21950j(m21947f(c4165a), m21949h(c4165a));
        return TextUtils.isEmpty(strM21950j) ? m21945d(c4165a) : strM21950j;
    }

    /* renamed from: f */
    public final String m21947f(C4165a c4165a) {
        String str = c4165a.f22767c;
        if (TextUtils.isEmpty(str) || "und".equals(str)) {
            return "";
        }
        Locale localeForLanguageTag = C4197k0.f23020a >= 21 ? Locale.forLanguageTag(str) : new Locale(str);
        Locale localeM19228W = C4197k0.m19228W();
        String displayName = localeForLanguageTag.getDisplayName(localeM19228W);
        if (TextUtils.isEmpty(displayName)) {
            return "";
        }
        try {
            int iOffsetByCodePoints = displayName.offsetByCodePoints(0, 1);
            return displayName.substring(0, iOffsetByCodePoints).toUpperCase(localeM19228W) + displayName.substring(iOffsetByCodePoints);
        } catch (IndexOutOfBoundsException unused) {
            return displayName;
        }
    }

    /* renamed from: g */
    public final String m21948g(C4165a c4165a) {
        int i14 = c4165a.f22781q;
        int i15 = c4165a.f22782r;
        return (i14 == -1 || i15 == -1) ? "" : this.f25428a.getString(C4548R.string.exo_track_resolution, Integer.valueOf(i14), Integer.valueOf(i15));
    }

    /* renamed from: h */
    public final String m21949h(C4165a c4165a) {
        String string = (c4165a.f22769e & 2) != 0 ? this.f25428a.getString(C4548R.string.exo_track_role_alternate) : "";
        if ((c4165a.f22769e & 4) != 0) {
            string = m21950j(string, this.f25428a.getString(C4548R.string.exo_track_role_supplementary));
        }
        if ((c4165a.f22769e & 8) != 0) {
            string = m21950j(string, this.f25428a.getString(C4548R.string.exo_track_role_commentary));
        }
        return (c4165a.f22769e & 1088) != 0 ? m21950j(string, this.f25428a.getString(C4548R.string.exo_track_role_closed_captions)) : string;
    }

    /* renamed from: j */
    public final String m21950j(String... strArr) {
        String string = "";
        for (String str : strArr) {
            if (str.length() > 0) {
                string = TextUtils.isEmpty(string) ? str : this.f25428a.getString(C4548R.string.exo_item_list, string, str);
            }
        }
        return string;
    }
}
