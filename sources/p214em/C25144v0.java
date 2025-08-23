package p214em;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p214em.ShoppingImage;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ShoppingImageImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lem/v0;", "Lma/a;", "Lem/p0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lem/p0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lem/p0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: em.v0 */
/* loaded from: classes14.dex */
public final class C25144v0 implements InterfaceC46460a<ShoppingImage> {

    /* renamed from: a */
    @NotNull
    public static final C25144v0 f90431a = new C25144v0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("imageActionId", "darkThemeLarge", "darkThemeMedium", "darkThemeSmall", "large", "medium", "small");

    /* renamed from: c */
    public static final int f90433c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ShoppingImage fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        ShoppingImage.DarkThemeLarge darkThemeLarge = null;
        ShoppingImage.DarkThemeMedium darkThemeMedium = null;
        ShoppingImage.DarkThemeSmall darkThemeSmall = null;
        ShoppingImage.Large large = null;
        ShoppingImage.Medium medium = null;
        ShoppingImage.Small small = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    darkThemeLarge = (ShoppingImage.DarkThemeLarge) C46463b.m146338b(C46463b.m146339c(C25124q0.f90332a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    darkThemeMedium = (ShoppingImage.DarkThemeMedium) C46463b.m146338b(C46463b.m146339c(C25128r0.f90344a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    darkThemeSmall = (ShoppingImage.DarkThemeSmall) C46463b.m146338b(C46463b.m146339c(C25132s0.f90381a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    large = (ShoppingImage.Large) C46463b.m146338b(C46463b.m146339c(C25136t0.f90393a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    medium = (ShoppingImage.Medium) C46463b.m146338b(C46463b.m146339c(C25140u0.f90415a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    small = (ShoppingImage.Small) C46463b.m146338b(C46463b.m146339c(C25148w0.f90443a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    return new ShoppingImage(strFromJson, darkThemeLarge, darkThemeMedium, darkThemeSmall, large, medium, small);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ShoppingImage value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("imageActionId");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getImageActionId());
        writer.mo193593r0("darkThemeLarge");
        C46463b.m146338b(C46463b.m146339c(C25124q0.f90332a, true)).toJson(writer, customScalarAdapters, value.getDarkThemeLarge());
        writer.mo193593r0("darkThemeMedium");
        C46463b.m146338b(C46463b.m146339c(C25128r0.f90344a, true)).toJson(writer, customScalarAdapters, value.getDarkThemeMedium());
        writer.mo193593r0("darkThemeSmall");
        C46463b.m146338b(C46463b.m146339c(C25132s0.f90381a, true)).toJson(writer, customScalarAdapters, value.getDarkThemeSmall());
        writer.mo193593r0("large");
        C46463b.m146338b(C46463b.m146339c(C25136t0.f90393a, true)).toJson(writer, customScalarAdapters, value.getLarge());
        writer.mo193593r0("medium");
        C46463b.m146338b(C46463b.m146339c(C25140u0.f90415a, true)).toJson(writer, customScalarAdapters, value.getMedium());
        writer.mo193593r0("small");
        C46463b.m146338b(C46463b.m146339c(C25148w0.f90443a, true)).toJson(writer, customScalarAdapters, value.getSmall());
    }
}
