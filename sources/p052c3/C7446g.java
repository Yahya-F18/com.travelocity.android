package p052c3;

import android.content.ContentResolver;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Typeface;
import android.graphics.fonts.Font;
import android.graphics.fonts.FontFamily;
import android.graphics.fonts.FontStyle;
import android.os.CancellationSignal;
import android.os.ParcelFileDescriptor;
import androidx.annotation.NonNull;
import java.io.IOException;
import p034b3.C5936e;
import p334j3.C36088g;

/* compiled from: TypefaceCompatApi29Impl.java */
/* renamed from: c3.g */
/* loaded from: classes.dex */
public class C7446g extends C7447h {
    /* renamed from: e */
    public static int m31316e(@NonNull FontStyle fontStyle, @NonNull FontStyle fontStyle2) {
        return (Math.abs(fontStyle.getWeight() - fontStyle2.getWeight()) / 100) + (fontStyle.getSlant() == fontStyle2.getSlant() ? 0 : 2);
    }

    @Override // p052c3.C7447h
    /* renamed from: a */
    public Typeface mo31317a(Context context, C5936e.c cVar, Resources resources, int i14) throws IOException {
        try {
            FontFamily.Builder builder = null;
            for (C5936e.d dVar : cVar.m26602a()) {
                try {
                    Font fontBuild = new Font.Builder(resources, dVar.m26603a()).setWeight(dVar.m26606d()).setSlant(dVar.m26607e() ? 1 : 0).setTtcIndex(dVar.m26604b()).setFontVariationSettings(dVar.m26605c()).build();
                    if (builder == null) {
                        builder = new FontFamily.Builder(fontBuild);
                    } else {
                        builder.addFont(fontBuild);
                    }
                } catch (IOException unused) {
                }
            }
            if (builder == null) {
                return null;
            }
            FontFamily fontFamilyBuild = builder.build();
            return new Typeface.CustomFallbackBuilder(fontFamilyBuild).setStyle(m31320d(fontFamilyBuild, i14).getStyle()).build();
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // p052c3.C7447h
    /* renamed from: b */
    public Typeface mo31318b(Context context, CancellationSignal cancellationSignal, @NonNull C36088g.b[] bVarArr, int i14) throws IOException {
        ParcelFileDescriptor parcelFileDescriptorOpenFileDescriptor;
        ContentResolver contentResolver = context.getContentResolver();
        try {
            FontFamily.Builder builder = null;
            for (C36088g.b bVar : bVarArr) {
                try {
                    parcelFileDescriptorOpenFileDescriptor = contentResolver.openFileDescriptor(bVar.m107996d(), "r", cancellationSignal);
                } catch (IOException unused) {
                }
                if (parcelFileDescriptorOpenFileDescriptor == null) {
                    if (parcelFileDescriptorOpenFileDescriptor != null) {
                    }
                } else {
                    try {
                        Font fontBuild = new Font.Builder(parcelFileDescriptorOpenFileDescriptor).setWeight(bVar.m107997e()).setSlant(bVar.m107998f() ? 1 : 0).setTtcIndex(bVar.m107995c()).build();
                        if (builder == null) {
                            builder = new FontFamily.Builder(fontBuild);
                        } else {
                            builder.addFont(fontBuild);
                        }
                    } catch (Throwable th4) {
                        try {
                            parcelFileDescriptorOpenFileDescriptor.close();
                        } catch (Throwable th5) {
                            th4.addSuppressed(th5);
                        }
                        throw th4;
                    }
                }
                parcelFileDescriptorOpenFileDescriptor.close();
            }
            if (builder == null) {
                return null;
            }
            FontFamily fontFamilyBuild = builder.build();
            return new Typeface.CustomFallbackBuilder(fontFamilyBuild).setStyle(m31320d(fontFamilyBuild, i14).getStyle()).build();
        } catch (Exception unused2) {
            return null;
        }
    }

    @Override // p052c3.C7447h
    /* renamed from: c */
    public Typeface mo31319c(Context context, Resources resources, int i14, String str, int i15) throws IOException {
        try {
            Font fontBuild = new Font.Builder(resources, i14).build();
            return new Typeface.CustomFallbackBuilder(new FontFamily.Builder(fontBuild).build()).setStyle(fontBuild.getStyle()).build();
        } catch (Exception unused) {
            return null;
        }
    }

    /* renamed from: d */
    public final Font m31320d(@NonNull FontFamily fontFamily, int i14) {
        FontStyle fontStyle = new FontStyle((i14 & 1) != 0 ? 700 : 400, (i14 & 2) != 0 ? 1 : 0);
        Font font = fontFamily.getFont(0);
        int iM31316e = m31316e(fontStyle, font.getStyle());
        for (int i15 = 1; i15 < fontFamily.getSize(); i15++) {
            Font font2 = fontFamily.getFont(i15);
            int iM31316e2 = m31316e(fontStyle, font2.getStyle());
            if (iM31316e2 < iM31316e) {
                font = font2;
                iM31316e = iM31316e2;
            }
        }
        return font;
    }
}
