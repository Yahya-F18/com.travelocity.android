package p410ll;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import org.jetbrains.annotations.NotNull;
import p410ll.EgMagazineCards;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: EgMagazineCardsImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lll/l1;", "Lma/a;", "Lll/h1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lll/h1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lll/h1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ll.l1 */
/* loaded from: classes13.dex */
public final class C44236l1 implements InterfaceC46460a<EgMagazineCards> {

    /* renamed from: a */
    @NotNull
    public static final C44236l1 f177368a = new C44236l1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("impression", "heading", "subTitle", "description", "badges", "media", "action");

    /* renamed from: c */
    public static final int f177370c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public EgMagazineCards fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        EgMagazineCards.Impression impression = null;
        EgMagazineCards.Heading heading = null;
        EgMagazineCards.SubTitle subTitle = null;
        EgMagazineCards.Description description = null;
        List listFromJson = null;
        EgMagazineCards.Media media = null;
        EgMagazineCards.Action action = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    impression = (EgMagazineCards.Impression) C46463b.m146339c(C44248n1.f177501a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    heading = (EgMagazineCards.Heading) C46463b.m146339c(C44242m1.f177386a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    subTitle = (EgMagazineCards.SubTitle) C46463b.m146338b(C46463b.m146339c(C44260p1.f177544a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    description = (EgMagazineCards.Description) C46463b.m146338b(C46463b.m146339c(C44230k1.f177350a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C44224j1.f177332a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    media = (EgMagazineCards.Media) C46463b.m146338b(C46463b.m146339c(C44254o1.f177519a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    action = (EgMagazineCards.Action) C46463b.m146339c(C44218i1.f177307a, true).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (impression == null) {
                        C46471f.m146418a(reader, "impression");
                        throw new KotlinNothingValueException();
                    }
                    if (heading == null) {
                        C46471f.m146418a(reader, "heading");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "badges");
                        throw new KotlinNothingValueException();
                    }
                    if (action != null) {
                        return new EgMagazineCards(impression, heading, subTitle, description, listFromJson, media, action);
                    }
                    C46471f.m146418a(reader, "action");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull EgMagazineCards value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("impression");
        C46463b.m146339c(C44248n1.f177501a, true).toJson(writer, customScalarAdapters, value.getImpression());
        writer.mo193593r0("heading");
        C46463b.m146339c(C44242m1.f177386a, true).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("subTitle");
        C46463b.m146338b(C46463b.m146339c(C44260p1.f177544a, true)).toJson(writer, customScalarAdapters, value.getSubTitle());
        writer.mo193593r0("description");
        C46463b.m146338b(C46463b.m146339c(C44230k1.f177350a, true)).toJson(writer, customScalarAdapters, value.getDescription());
        writer.mo193593r0("badges");
        C46463b.m146337a(C46463b.m146339c(C44224j1.f177332a, true)).toJson(writer, customScalarAdapters, value.m139158b());
        writer.mo193593r0("media");
        C46463b.m146338b(C46463b.m146339c(C44254o1.f177519a, true)).toJson(writer, customScalarAdapters, value.getMedia());
        writer.mo193593r0("action");
        C46463b.m146339c(C44218i1.f177307a, true).toJson(writer, customScalarAdapters, value.getAction());
    }
}
