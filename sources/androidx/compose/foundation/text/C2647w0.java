package androidx.compose.foundation.text;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.HeadingElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.util.List;
import kotlin.AbstractC7402n;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p307i2.C33529t;
import p396l2.C42753b;
import p396l2.EnumC42771t;
import p396l2.InterfaceC42755d;
import p724x1.C81400d;
import p724x1.Placeholder;
import p724x1.TextLayoutInput;
import p724x1.TextLayoutResult;
import p724x1.TextStyle;

/* compiled from: TextLayoutHelper.kt */
@Metadata(m122959d1 = {"\u0000J\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u001ar\u0010\u0017\u001a\u00020\u000b*\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00032\u0012\u0010\b\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00070\u00060\u00052\u0006\u0010\n\u001a\u00020\t2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\u000e\u001a\u00020\r2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0012\u001a\u00020\u00112\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010\u0016\u001a\u00020\u0015H\u0000ø\u0001\u0000¢\u0006\u0004\b\u0017\u0010\u0018\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u0019"}, m122960d2 = {"Lx1/o0;", "Lx1/d;", TextNodeElement.JSON_PROPERTY_TEXT, "Lx1/v0;", "style", "", "Lx1/d$c;", "Lx1/x;", "placeholders", "", "maxLines", "", "softWrap", "Li2/t;", HeadingElement.JSON_PROPERTY_OVERFLOW, "Ll2/d;", "density", "Ll2/t;", "layoutDirection", "Lc2/n$b;", "fontFamilyResolver", "Ll2/b;", "constraints", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lx1/o0;Lx1/d;Lx1/v0;Ljava/util/List;IZILl2/d;Ll2/t;Lc2/n$b;J)Z", "foundation_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: androidx.compose.foundation.text.w0 */
/* loaded from: classes.dex */
public final class C2647w0 {
    /* renamed from: a */
    public static final boolean m10434a(@NotNull TextLayoutResult textLayoutResult, @NotNull C81400d c81400d, @NotNull TextStyle textStyle, @NotNull List<C81400d.Range<Placeholder>> list, int i14, boolean z14, int i15, @NotNull InterfaceC42755d interfaceC42755d, @NotNull EnumC42771t enumC42771t, @NotNull AbstractC7402n.b bVar, long j14) {
        TextLayoutInput layoutInput = textLayoutResult.getLayoutInput();
        if (textLayoutResult.getMultiParagraph().getIntrinsics().mo77984a() || !Intrinsics.m123810e(layoutInput.getText(), c81400d) || !layoutInput.getStyle().m257804H(textStyle) || !Intrinsics.m123810e(layoutInput.m257681g(), list) || layoutInput.getMaxLines() != i14 || layoutInput.getSoftWrap() != z14 || !C33529t.m99599g(layoutInput.getOverflow(), i15) || !Intrinsics.m123810e(layoutInput.getDensity(), interfaceC42755d) || layoutInput.getLayoutDirection() != enumC42771t || !Intrinsics.m123810e(layoutInput.getFontFamilyResolver(), bVar) || C42753b.m134729n(j14) != C42753b.m134729n(layoutInput.getConstraints())) {
            return false;
        }
        if (z14 || C33529t.m99599g(i15, C33529t.INSTANCE.m99604b())) {
            return C42753b.m134727l(j14) == C42753b.m134727l(layoutInput.getConstraints()) && C42753b.m134726k(j14) == C42753b.m134726k(layoutInput.getConstraints());
        }
        return true;
    }
}
