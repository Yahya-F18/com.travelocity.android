package p227f2;

import android.graphics.Matrix;
import android.graphics.Shader;
import androidx.compose.p019ui.graphics.AbstractC3154b0;
import androidx.compose.p019ui.graphics.AbstractC3156b2;
import androidx.compose.p019ui.graphics.C3158c0;
import androidx.compose.p019ui.graphics.InterfaceC3162d0;
import androidx.compose.p019ui.graphics.Shadow;
import androidx.compose.p019ui.graphics.SolidColor;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p165d1.C21068n;
import p226f1.AbstractC26245g;
import p307i2.C33520k;
import p724x1.C81414k;
import p724x1.ParagraphInfo;

/* compiled from: AndroidMultiParagraphDraw.android.kt */
@Metadata(m122959d1 = {"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0007\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0004\u001a^\u0010\u0010\u001a\u00020\u000f*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00052\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\b\b\u0002\u0010\u000e\u001a\u00020\rH\u0000ø\u0001\u0000¢\u0006\u0004\b\u0010\u0010\u0011\u001aT\u0010\u0012\u001a\u00020\u000f*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0006\u0010\u0006\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u00072\b\u0010\n\u001a\u0004\u0018\u00010\t2\b\u0010\f\u001a\u0004\u0018\u00010\u000b2\u0006\u0010\u000e\u001a\u00020\rH\u0002ø\u0001\u0000¢\u0006\u0004\b\u0012\u0010\u0011\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0013"}, m122960d2 = {"Lx1/k;", "Landroidx/compose/ui/graphics/d0;", "canvas", "Landroidx/compose/ui/graphics/b0;", "brush", "", "alpha", "Landroidx/compose/ui/graphics/d2;", IconElement.JSON_PROPERTY_SHADOW, "Li2/k;", TextElement.JSON_PROPERTY_DECORATION, "Lf1/g;", "drawStyle", "Landroidx/compose/ui/graphics/w;", "blendMode", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx1/k;Landroidx/compose/ui/graphics/d0;Landroidx/compose/ui/graphics/b0;FLandroidx/compose/ui/graphics/d2;Li2/k;Lf1/g;I)V", "b", "ui-text_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: f2.b */
/* loaded from: classes.dex */
public final class C26264b {
    /* renamed from: a */
    public static final void m77978a(@NotNull C81414k c81414k, @NotNull InterfaceC3162d0 interfaceC3162d0, @NotNull AbstractC3154b0 abstractC3154b0, float f14, Shadow shadow, C33520k c33520k, AbstractC26245g abstractC26245g, int i14) {
        interfaceC3162d0.mo13211v();
        if (c81414k.m257648w().size() <= 1 || (abstractC3154b0 instanceof SolidColor)) {
            m77979b(c81414k, interfaceC3162d0, abstractC3154b0, f14, shadow, c33520k, abstractC26245g, i14);
        } else if (abstractC3154b0 instanceof AbstractC3156b2) {
            List<ParagraphInfo> listM257648w = c81414k.m257648w();
            int size = listM257648w.size();
            float fMax = 0.0f;
            float height = 0.0f;
            for (int i15 = 0; i15 < size; i15++) {
                ParagraphInfo paragraphInfo = listM257648w.get(i15);
                height += paragraphInfo.getParagraph().getHeight();
                fMax = Math.max(fMax, paragraphInfo.getParagraph().getWidth());
            }
            Shader shaderMo13140b = ((AbstractC3156b2) abstractC3154b0).mo13140b(C21068n.m61976a(fMax, height));
            Matrix matrix = new Matrix();
            shaderMo13140b.getLocalMatrix(matrix);
            List<ParagraphInfo> listM257648w2 = c81414k.m257648w();
            int size2 = listM257648w2.size();
            for (int i16 = 0; i16 < size2; i16++) {
                ParagraphInfo paragraphInfo2 = listM257648w2.get(i16);
                paragraphInfo2.getParagraph().mo257384m(interfaceC3162d0, C3158c0.m13234a(shaderMo13140b), f14, shadow, c33520k, abstractC26245g, i14);
                interfaceC3162d0.mo13196b(0.0f, paragraphInfo2.getParagraph().getHeight());
                matrix.setTranslate(0.0f, -paragraphInfo2.getParagraph().getHeight());
                shaderMo13140b.setLocalMatrix(matrix);
            }
        }
        interfaceC3162d0.mo13207n();
    }

    /* renamed from: b */
    public static final void m77979b(C81414k c81414k, InterfaceC3162d0 interfaceC3162d0, AbstractC3154b0 abstractC3154b0, float f14, Shadow shadow, C33520k c33520k, AbstractC26245g abstractC26245g, int i14) {
        List<ParagraphInfo> listM257648w = c81414k.m257648w();
        int size = listM257648w.size();
        for (int i15 = 0; i15 < size; i15++) {
            ParagraphInfo paragraphInfo = listM257648w.get(i15);
            paragraphInfo.getParagraph().mo257384m(interfaceC3162d0, abstractC3154b0, f14, shadow, c33520k, abstractC26245g, i14);
            interfaceC3162d0.mo13196b(0.0f, paragraphInfo.getParagraph().getHeight());
        }
    }
}
