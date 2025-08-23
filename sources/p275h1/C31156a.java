package p275h1;

import androidx.compose.p019ui.graphics.C3225u0;
import androidx.compose.p019ui.graphics.InterfaceC3155b1;
import androidx.compose.p019ui.graphics.painter.BitmapPainter;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import p396l2.C42765n;
import p396l2.C42770s;

/* compiled from: BitmapPainter.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a6\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000b"}, m122960d2 = {"Landroidx/compose/ui/graphics/b1;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "Ll2/n;", "srcOffset", "Ll2/r;", "srcSize", "Landroidx/compose/ui/graphics/u0;", "filterQuality", "Landroidx/compose/ui/graphics/painter/BitmapPainter;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Landroidx/compose/ui/graphics/b1;JJI)Landroidx/compose/ui/graphics/painter/BitmapPainter;", "ui-graphics_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: h1.a */
/* loaded from: classes.dex */
public final class C31156a {
    @NotNull
    /* renamed from: a */
    public static final BitmapPainter m92904a(@NotNull InterfaceC3155b1 interfaceC3155b1, long j14, long j15, int i14) {
        BitmapPainter bitmapPainter = new BitmapPainter(interfaceC3155b1, j14, j15, null);
        bitmapPainter.m13535n(i14);
        return bitmapPainter;
    }

    /* renamed from: b */
    public static /* synthetic */ BitmapPainter m92905b(InterfaceC3155b1 interfaceC3155b1, long j14, long j15, int i14, int i15, Object obj) {
        if ((i15 & 2) != 0) {
            j14 = C42765n.INSTANCE.m134818a();
        }
        long j16 = j14;
        if ((i15 & 4) != 0) {
            j15 = C42770s.m134851a(interfaceC3155b1.getWidth(), interfaceC3155b1.getHeight());
        }
        long j17 = j15;
        if ((i15 & 8) != 0) {
            i14 = C3225u0.INSTANCE.m13599a();
        }
        return m92904a(interfaceC3155b1, j16, j17, i14);
    }
}
