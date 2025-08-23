package p038b7;

import android.text.TextUtils;
import com.google.android.gms.fido.fido2.api.common.DevicePublicKeyStringDef;
import java.util.regex.Pattern;
import mm3.C52594c;
import nm3.AbstractC55519p0;

/* compiled from: TextEmphasis.java */
/* renamed from: b7.b */
/* loaded from: classes12.dex */
public final class C6113b {

    /* renamed from: d */
    public static final Pattern f31973d = Pattern.compile("\\s+");

    /* renamed from: e */
    public static final AbstractC55519p0<String> f31974e = AbstractC55519p0.m172971E("auto", DevicePublicKeyStringDef.NONE);

    /* renamed from: f */
    public static final AbstractC55519p0<String> f31975f = AbstractC55519p0.m172972F("dot", "sesame", "circle");

    /* renamed from: g */
    public static final AbstractC55519p0<String> f31976g = AbstractC55519p0.m172971E("filled", "open");

    /* renamed from: h */
    public static final AbstractC55519p0<String> f31977h = AbstractC55519p0.m172972F("after", "before", "outside");

    /* renamed from: a */
    public final int f31978a;

    /* renamed from: b */
    public final int f31979b;

    /* renamed from: c */
    public final int f31980c;

    public C6113b(int i14, int i15, int i16) {
        this.f31978a = i14;
        this.f31979b = i15;
        this.f31980c = i16;
    }

    /* renamed from: a */
    public static C6113b m27111a(String str) {
        if (str == null) {
            return null;
        }
        String strM165221e = C52594c.m165221e(str.trim());
        if (strM165221e.isEmpty()) {
            return null;
        }
        return m27112b(AbstractC55519p0.m172984y(TextUtils.split(strM165221e, f31973d)));
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x0042  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x00fa  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0102  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0105  */
    /* renamed from: b */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static p038b7.C6113b m27112b(nm3.AbstractC55519p0<java.lang.String> r9) {
        /*
            Method dump skipped, instructions count: 272
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: p038b7.C6113b.m27112b(nm3.p0):b7.b");
    }
}
