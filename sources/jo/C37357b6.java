package jo;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import jo.DiscoveryItemsGroup;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: DiscoveryItemsGroupImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ljo/b6;", "Lma/a;", "Ljo/y5;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ljo/y5;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ljo/y5;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jo.b6 */
/* loaded from: classes14.dex */
public final class C37357b6 implements InterfaceC46460a<DiscoveryItemsGroup> {

    /* renamed from: a */
    @NotNull
    public static final C37357b6 f143476a = new C37357b6();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("heading", "secondaryHeading", "container", "cards", "impression", "footer", "footerLink");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public DiscoveryItemsGroup fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        DiscoveryItemsGroup.Heading heading = null;
        DiscoveryItemsGroup.SecondaryHeading secondaryHeading = null;
        DiscoveryItemsGroup.Container container = null;
        List listFromJson = null;
        DiscoveryItemsGroup.Impression impression = null;
        DiscoveryItemsGroup.Footer footer = null;
        DiscoveryItemsGroup.FooterLink footerLink = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    heading = (DiscoveryItemsGroup.Heading) C46463b.m146338b(C46463b.m146339c(C37393e6.f143587a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    secondaryHeading = (DiscoveryItemsGroup.SecondaryHeading) C46463b.m146338b(C46463b.m146339c(C37441i6.f143760a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    container = (DiscoveryItemsGroup.Container) C46463b.m146338b(C46463b.m146339c(C37345a6.f143393a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C37635z5.f144430a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    impression = (DiscoveryItemsGroup.Impression) C46463b.m146338b(C46463b.m146339c(C37405f6.f143648a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    footer = (DiscoveryItemsGroup.Footer) C46463b.m146338b(C46463b.m146339c(C37369c6.f143524a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    footerLink = (DiscoveryItemsGroup.FooterLink) C46463b.m146338b(C46463b.m146339c(C37381d6.f143564a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (listFromJson != null) {
                        return new DiscoveryItemsGroup(heading, secondaryHeading, container, listFromJson, impression, footer, footerLink);
                    }
                    C46471f.m146418a(reader, "cards");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull DiscoveryItemsGroup value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("heading");
        C46463b.m146338b(C46463b.m146339c(C37393e6.f143587a, true)).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("secondaryHeading");
        C46463b.m146338b(C46463b.m146339c(C37441i6.f143760a, true)).toJson(writer, customScalarAdapters, value.getSecondaryHeading());
        writer.mo193593r0("container");
        C46463b.m146338b(C46463b.m146339c(C37345a6.f143393a, true)).toJson(writer, customScalarAdapters, value.getContainer());
        writer.mo193593r0("cards");
        C46463b.m146337a(C46463b.m146339c(C37635z5.f144430a, true)).toJson(writer, customScalarAdapters, value.m112619c());
        writer.mo193593r0("impression");
        C46463b.m146338b(C46463b.m146339c(C37405f6.f143648a, true)).toJson(writer, customScalarAdapters, value.getImpression());
        writer.mo193593r0("footer");
        C46463b.m146338b(C46463b.m146339c(C37369c6.f143524a, true)).toJson(writer, customScalarAdapters, value.getFooter());
        writer.mo193593r0("footerLink");
        C46463b.m146338b(C46463b.m146339c(C37381d6.f143564a, true)).toJson(writer, customScalarAdapters, value.getFooterLink());
    }
}
