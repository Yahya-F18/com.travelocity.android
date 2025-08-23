package androidx.media3.p022ui;

import android.graphics.Typeface;
import android.view.accessibility.CaptioningManager;
import androidx.media3.common.util.C4197k0;
import com.expedia.android.maps.api.DefaultPolylineConfiguration;

/* compiled from: CaptionStyleCompat.java */
/* renamed from: androidx.media3.ui.a */
/* loaded from: classes12.dex */
public final class C4555a {

    /* renamed from: g */
    public static final C4555a f25377g = new C4555a(-1, DefaultPolylineConfiguration.color, 0, 0, -1, null);

    /* renamed from: a */
    public final int f25378a;

    /* renamed from: b */
    public final int f25379b;

    /* renamed from: c */
    public final int f25380c;

    /* renamed from: d */
    public final int f25381d;

    /* renamed from: e */
    public final int f25382e;

    /* renamed from: f */
    public final Typeface f25383f;

    public C4555a(int i14, int i15, int i16, int i17, int i18, Typeface typeface) {
        this.f25378a = i14;
        this.f25379b = i15;
        this.f25380c = i16;
        this.f25381d = i17;
        this.f25382e = i18;
        this.f25383f = typeface;
    }

    /* renamed from: a */
    public static C4555a m21884a(CaptioningManager.CaptionStyle captionStyle) {
        return C4197k0.f23020a >= 21 ? m21886c(captionStyle) : m21885b(captionStyle);
    }

    /* renamed from: b */
    public static C4555a m21885b(CaptioningManager.CaptionStyle captionStyle) {
        return new C4555a(captionStyle.foregroundColor, captionStyle.backgroundColor, 0, captionStyle.edgeType, captionStyle.edgeColor, captionStyle.getTypeface());
    }

    /* renamed from: c */
    public static C4555a m21886c(CaptioningManager.CaptionStyle captionStyle) {
        return new C4555a(captionStyle.hasForegroundColor() ? captionStyle.foregroundColor : f25377g.f25378a, captionStyle.hasBackgroundColor() ? captionStyle.backgroundColor : f25377g.f25379b, captionStyle.hasWindowColor() ? captionStyle.windowColor : f25377g.f25380c, captionStyle.hasEdgeType() ? captionStyle.edgeType : f25377g.f25381d, captionStyle.hasEdgeColor() ? captionStyle.edgeColor : f25377g.f25382e, captionStyle.getTypeface());
    }
}
