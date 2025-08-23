package p034b3;

import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Shader;
import android.util.AttributeSet;
import android.util.Log;
import android.util.Xml;
import androidx.annotation.NonNull;
import java.io.IOException;
import org.xmlpull.v1.XmlPullParserException;

/* compiled from: ComplexColorCompat.java */
/* renamed from: b3.d */
/* loaded from: classes.dex */
public final class C5935d {

    /* renamed from: a */
    public final Shader f31097a;

    /* renamed from: b */
    public final ColorStateList f31098b;

    /* renamed from: c */
    public int f31099c;

    public C5935d(Shader shader, ColorStateList colorStateList, int i14) {
        this.f31097a = shader;
        this.f31098b = colorStateList;
        this.f31099c = i14;
    }

    @NonNull
    /* renamed from: a */
    public static C5935d m26581a(@NonNull Resources resources, int i14, Resources.Theme theme) throws XmlPullParserException, Resources.NotFoundException, IOException {
        int next;
        XmlResourceParser xml = resources.getXml(i14);
        AttributeSet attributeSetAsAttributeSet = Xml.asAttributeSet(xml);
        do {
            next = xml.next();
            if (next == 2) {
                break;
            }
        } while (next != 1);
        if (next != 2) {
            throw new XmlPullParserException("No start tag found");
        }
        String name = xml.getName();
        name.getClass();
        if (name.equals("gradient")) {
            return m26584d(C5937f.m26613b(resources, xml, attributeSetAsAttributeSet, theme));
        }
        if (name.equals("selector")) {
            return m26583c(C5934c.m26574b(resources, xml, attributeSetAsAttributeSet, theme));
        }
        throw new XmlPullParserException(xml.getPositionDescription() + ": unsupported complex color tag " + name);
    }

    /* renamed from: b */
    public static C5935d m26582b(int i14) {
        return new C5935d(null, null, i14);
    }

    /* renamed from: c */
    public static C5935d m26583c(@NonNull ColorStateList colorStateList) {
        return new C5935d(null, colorStateList, colorStateList.getDefaultColor());
    }

    /* renamed from: d */
    public static C5935d m26584d(@NonNull Shader shader) {
        return new C5935d(shader, null, 0);
    }

    /* renamed from: g */
    public static C5935d m26585g(@NonNull Resources resources, int i14, Resources.Theme theme) {
        try {
            return m26581a(resources, i14, theme);
        } catch (Exception e14) {
            Log.e("ComplexColorCompat", "Failed to inflate ComplexColor.", e14);
            return null;
        }
    }

    /* renamed from: e */
    public int m26586e() {
        return this.f31099c;
    }

    /* renamed from: f */
    public Shader m26587f() {
        return this.f31097a;
    }

    /* renamed from: h */
    public boolean m26588h() {
        return this.f31097a != null;
    }

    /* renamed from: i */
    public boolean m26589i() {
        ColorStateList colorStateList;
        return this.f31097a == null && (colorStateList = this.f31098b) != null && colorStateList.isStateful();
    }

    /* renamed from: j */
    public boolean m26590j(int[] iArr) {
        if (!m26589i()) {
            return false;
        }
        ColorStateList colorStateList = this.f31098b;
        int colorForState = colorStateList.getColorForState(iArr, colorStateList.getDefaultColor());
        if (colorForState == this.f31099c) {
            return false;
        }
        this.f31099c = colorForState;
        return true;
    }

    /* renamed from: k */
    public void m26591k(int i14) {
        this.f31099c = i14;
    }

    /* renamed from: l */
    public boolean m26592l() {
        return m26588h() || this.f31099c != 0;
    }
}
