package pl3;

import android.content.Context;
import android.content.res.ColorStateList;
import android.content.res.Resources;
import android.content.res.XmlResourceParser;
import android.graphics.Outline;
import android.graphics.Path;
import android.graphics.PorterDuff;
import android.graphics.PorterDuffColorFilter;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.LayerDrawable;
import android.os.Build;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.Xml;
import androidx.annotation.NonNull;
import java.io.IOException;
import java.util.Arrays;
import org.xmlpull.v1.XmlPullParserException;
import p167d3.C21209a;

/* compiled from: DrawableUtils.java */
/* renamed from: pl3.a */
/* loaded from: classes10.dex */
public final class C60556a {
    /* renamed from: a */
    public static Drawable m189138a(Drawable drawable, Drawable drawable2) {
        int intrinsicHeight;
        int intrinsicWidth;
        if (drawable == null) {
            return drawable2;
        }
        if (drawable2 == null) {
            return drawable;
        }
        LayerDrawable layerDrawable = new LayerDrawable(new Drawable[]{drawable, drawable2});
        if (drawable2.getIntrinsicWidth() == -1 || drawable2.getIntrinsicHeight() == -1) {
            int intrinsicWidth2 = drawable.getIntrinsicWidth();
            intrinsicHeight = drawable.getIntrinsicHeight();
            intrinsicWidth = intrinsicWidth2;
        } else if (drawable2.getIntrinsicWidth() > drawable.getIntrinsicWidth() || drawable2.getIntrinsicHeight() > drawable.getIntrinsicHeight()) {
            float intrinsicWidth3 = drawable2.getIntrinsicWidth() / drawable2.getIntrinsicHeight();
            if (intrinsicWidth3 >= drawable.getIntrinsicWidth() / drawable.getIntrinsicHeight()) {
                intrinsicWidth = drawable.getIntrinsicWidth();
                intrinsicHeight = (int) (intrinsicWidth / intrinsicWidth3);
            } else {
                intrinsicHeight = drawable.getIntrinsicHeight();
                intrinsicWidth = (int) (intrinsicWidth3 * intrinsicHeight);
            }
        } else {
            intrinsicWidth = drawable2.getIntrinsicWidth();
            intrinsicHeight = drawable2.getIntrinsicHeight();
        }
        layerDrawable.setLayerSize(1, intrinsicWidth, intrinsicHeight);
        layerDrawable.setLayerGravity(1, 17);
        return layerDrawable;
    }

    /* renamed from: b */
    public static Drawable m189139b(Drawable drawable, ColorStateList colorStateList, PorterDuff.Mode mode) {
        return m189140c(drawable, colorStateList, mode, false);
    }

    /* renamed from: c */
    public static Drawable m189140c(Drawable drawable, ColorStateList colorStateList, PorterDuff.Mode mode, boolean z14) {
        if (drawable == null) {
            return null;
        }
        if (colorStateList == null) {
            if (z14) {
                drawable.mutate();
            }
            return drawable;
        }
        Drawable drawableMutate = C21209a.m62335r(drawable).mutate();
        if (mode != null) {
            C21209a.m62333p(drawableMutate, mode);
        }
        return drawableMutate;
    }

    @NonNull
    /* renamed from: d */
    public static int[] m189141d(@NonNull int[] iArr) {
        for (int i14 = 0; i14 < iArr.length; i14++) {
            int i15 = iArr[i14];
            if (i15 == 16842912) {
                return iArr;
            }
            if (i15 == 0) {
                int[] iArr2 = (int[]) iArr.clone();
                iArr2[i14] = 16842912;
                return iArr2;
            }
        }
        int[] iArrCopyOf = Arrays.copyOf(iArr, iArr.length + 1);
        iArrCopyOf[iArr.length] = 16842912;
        return iArrCopyOf;
    }

    @NonNull
    /* renamed from: e */
    public static AttributeSet m189142e(@NonNull Context context, int i14, @NonNull CharSequence charSequence) throws XmlPullParserException, Resources.NotFoundException, IOException {
        int next;
        try {
            XmlResourceParser xml = context.getResources().getXml(i14);
            do {
                next = xml.next();
                if (next == 2) {
                    break;
                }
            } while (next != 1);
            if (next != 2) {
                throw new XmlPullParserException("No start tag found");
            }
            if (TextUtils.equals(xml.getName(), charSequence)) {
                return Xml.asAttributeSet(xml);
            }
            throw new XmlPullParserException("Must have a <" + ((Object) charSequence) + "> start tag");
        } catch (IOException | XmlPullParserException e14) {
            Resources.NotFoundException notFoundException = new Resources.NotFoundException("Can't load badge resource ID #0x" + Integer.toHexString(i14));
            notFoundException.initCause(e14);
            throw notFoundException;
        }
    }

    /* renamed from: f */
    public static void m189143f(@NonNull Outline outline, @NonNull Path path) {
        if (Build.VERSION.SDK_INT >= 30) {
            outline.setPath(path);
        } else {
            try {
                outline.setConvexPath(path);
            } catch (IllegalArgumentException unused) {
            }
        }
    }

    /* renamed from: g */
    public static void m189144g(@NonNull Drawable drawable, int i14) {
        if (i14 != 0) {
            C21209a.m62331n(drawable, i14);
        } else {
            C21209a.m62332o(drawable, null);
        }
    }

    /* renamed from: h */
    public static PorterDuffColorFilter m189145h(@NonNull Drawable drawable, ColorStateList colorStateList, PorterDuff.Mode mode) {
        if (colorStateList == null || mode == null) {
            return null;
        }
        return new PorterDuffColorFilter(colorStateList.getColorForState(drawable.getState(), 0), mode);
    }
}
