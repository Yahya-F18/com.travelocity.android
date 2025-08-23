package lt1;

import androidx.compose.foundation.C2654u;
import androidx.compose.runtime.C3049b;
import androidx.compose.runtime.InterfaceC3048a;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import ke.Image;
import kotlin.Metadata;
import kotlin.jvm.JvmName;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import re.CreditCardThemedImage;

/* compiled from: ThemedImageExtensions.kt */
@Metadata(m122959d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\"\u0018\u0010\u0004\u001a\u00020\u0001*\u00020\u00008AX\u0080\u0004¢\u0006\u0006\u001a\u0004\b\u0002\u0010\u0003¨\u0006\u0005"}, m122960d2 = {"Lre/qq;", "Lke/c2;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lre/qq;Landroidx/compose/runtime/a;I)Lke/c2;", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG, "credit-card_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lt1.m */
/* loaded from: classes18.dex */
public final class C45280m {
    @JvmName
    @NotNull
    /* renamed from: a */
    public static final Image m143002a(@NotNull CreditCardThemedImage creditCardThemedImage, InterfaceC3048a interfaceC3048a, int i14) {
        Intrinsics.checkNotNullParameter(creditCardThemedImage, "<this>");
        interfaceC3048a.mo12271u(2072968631);
        if (C3049b.m12463J()) {
            C3049b.m12472S(2072968631, i14, -1, "com.eg.shareduicomponents.creditcard.domain.extensions.common.<get-image> (ThemedImageExtensions.kt:7)");
        }
        Image image = C2654u.m10476a(interfaceC3048a, 0) ? creditCardThemedImage.getDark().getImage() : creditCardThemedImage.getLight().getImage();
        if (C3049b.m12463J()) {
            C3049b.m12471R();
        }
        interfaceC3048a.mo12262r();
        return image;
    }
}
