package kotlin;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

/* compiled from: Font.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a8\u0010\t\u001a\u00020\b2\u0006\u0010\u0001\u001a\u00020\u00002\b\b\u0002\u0010\u0003\u001a\u00020\u00022\b\b\u0002\u0010\u0005\u001a\u00020\u00042\b\b\u0002\u0010\u0007\u001a\u00020\u0006H\u0007ø\u0001\u0000¢\u0006\u0004\b\t\u0010\n\u0082\u0002\u0007\n\u0005\b¡\u001e0\u0001¨\u0006\u000b"}, m122960d2 = {"", "resId", "Lc2/d0;", TextElement.JSON_PROPERTY_WEIGHT, "Lc2/y;", "style", "Lc2/w;", "loadingStrategy", "Lc2/m;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(ILc2/d0;II)Lc2/m;", "ui-text_release"}, m122961k = 2, m122962mv = {1, 8, 0}, m122964xi = 48)
/* renamed from: c2.s */
/* loaded from: classes.dex */
public final class C7412s {
    @NotNull
    /* renamed from: a */
    public static final InterfaceC7400m m31147a(int i14, @NotNull FontWeight fontWeight, int i15, int i16) {
        return new ResourceFont(i14, fontWeight, i15, new C7381c0(new InterfaceC7379b0[0]), i16, null);
    }

    /* renamed from: b */
    public static /* synthetic */ InterfaceC7400m m31148b(int i14, FontWeight fontWeight, int i15, int i16, int i17, Object obj) {
        if ((i17 & 2) != 0) {
            fontWeight = FontWeight.INSTANCE.m31078d();
        }
        if ((i17 & 4) != 0) {
            i15 = C7423y.INSTANCE.m31194b();
        }
        if ((i17 & 8) != 0) {
            i16 = C7420w.INSTANCE.m31180b();
        }
        return m31147a(i14, fontWeight, i15, i16);
    }
}
