package td;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expedia.productdetails.navigation.ProductDetailsNavigationKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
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
import md0.EnumC51124vm;
import nd0.C54203g2;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import td.SocialConnectionsHubEGDSAvatarFragment;

/* compiled from: SocialConnectionsHubEGDSAvatarFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ltd/p1;", "Lma/a;", "Ltd/n1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ltd/n1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ltd/n1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: td.p1 */
/* loaded from: classes12.dex */
public final class C72155p1 implements InterfaceC46460a<SocialConnectionsHubEGDSAvatarFragment> {

    /* renamed from: a */
    @NotNull
    public static final C72155p1 f289367a = new C72155p1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("border", TextNodeElement.JSON_PROPERTY_TEXT, "size", ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);

    /* renamed from: c */
    public static final int f289369c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public SocialConnectionsHubEGDSAvatarFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        String strFromJson = null;
        EnumC51124vm enumC51124vm = null;
        SocialConnectionsHubEGDSAvatarFragment.Image image = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                enumC51124vm = (EnumC51124vm) C46463b.m146338b(C54203g2.f216596a).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                image = (SocialConnectionsHubEGDSAvatarFragment.Image) C46463b.m146338b(C46463b.m146340d(C72152o1.f289358a, false, 1, null)).fromJson(reader, customScalarAdapters);
            }
        }
        if (boolFromJson != null) {
            return new SocialConnectionsHubEGDSAvatarFragment(boolFromJson.booleanValue(), strFromJson, enumC51124vm, image);
        }
        C46471f.m146418a(reader, "border");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SocialConnectionsHubEGDSAvatarFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("border");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getBorder()));
        writer.mo193593r0(TextNodeElement.JSON_PROPERTY_TEXT);
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getText());
        writer.mo193593r0("size");
        C46463b.m146338b(C54203g2.f216596a).toJson(writer, customScalarAdapters, value.getSize());
        writer.mo193593r0(ProductDetailsNavigationKt.PRODUCT_DETAILS_IMAGE_ARG);
        C46463b.m146338b(C46463b.m146340d(C72152o1.f289358a, false, 1, null)).toJson(writer, customScalarAdapters, value.getImage());
    }
}
