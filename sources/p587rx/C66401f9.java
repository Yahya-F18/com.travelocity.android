package p587rx;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextElement;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import md0.sn3;
import md0.tn3;
import nd0.C54746ut;
import nd0.C54783vt;
import org.jetbrains.annotations.NotNull;
import p587rx.PackagePriceLineText;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PackagePriceLineTextImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lrx/f9;", "Lma/a;", "Lrx/a9;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lrx/a9;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lrx/a9;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rx.f9 */
/* loaded from: classes15.dex */
public final class C66401f9 implements InterfaceC46460a<PackagePriceLineText> {

    /* renamed from: a */
    @NotNull
    public static final C66401f9 f266199a = new C66401f9();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("primary", "theme", TextElement.JSON_PROPERTY_WEIGHT, "additionalInfo", "additionalInformation", "graphic", IconElement.JSON_PROPERTY_ICON);

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PackagePriceLineText fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        sn3 sn3Var = null;
        tn3 tn3Var = null;
        PackagePriceLineText.AdditionalInfo additionalInfo = null;
        PackagePriceLineText.AdditionalInformation additionalInformation = null;
        PackagePriceLineText.Graphic graphic = null;
        PackagePriceLineText.Icon icon = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    sn3Var = (sn3) C46463b.m146338b(C54746ut.f217146a).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    tn3Var = (tn3) C46463b.m146338b(C54783vt.f217183a).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    additionalInfo = (PackagePriceLineText.AdditionalInfo) C46463b.m146338b(C46463b.m146339c(C66337b9.f265964a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    additionalInformation = (PackagePriceLineText.AdditionalInformation) C46463b.m146338b(C46463b.m146339c(C66353c9.f266009a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    graphic = (PackagePriceLineText.Graphic) C46463b.m146338b(C46463b.m146339c(C66369d9.f266068a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    icon = (PackagePriceLineText.Icon) C46463b.m146338b(C46463b.m146339c(C66385e9.f266145a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson != null) {
                        return new PackagePriceLineText(strFromJson, sn3Var, tn3Var, additionalInfo, additionalInformation, graphic, icon);
                    }
                    C46471f.m146418a(reader, "primary");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PackagePriceLineText value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("primary");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0("theme");
        C46463b.m146338b(C54746ut.f217146a).toJson(writer, customScalarAdapters, value.getTheme());
        writer.mo193593r0(TextElement.JSON_PROPERTY_WEIGHT);
        C46463b.m146338b(C54783vt.f217183a).toJson(writer, customScalarAdapters, value.getWeight());
        writer.mo193593r0("additionalInfo");
        C46463b.m146338b(C46463b.m146339c(C66337b9.f265964a, true)).toJson(writer, customScalarAdapters, value.getAdditionalInfo());
        writer.mo193593r0("additionalInformation");
        C46463b.m146338b(C46463b.m146339c(C66353c9.f266009a, true)).toJson(writer, customScalarAdapters, value.getAdditionalInformation());
        writer.mo193593r0("graphic");
        C46463b.m146338b(C46463b.m146339c(C66369d9.f266068a, true)).toJson(writer, customScalarAdapters, value.getGraphic());
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146338b(C46463b.m146339c(C66385e9.f266145a, true)).toJson(writer, customScalarAdapters, value.getIcon());
    }
}
