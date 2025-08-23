package q10;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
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
import q10.EGDSBasicTravelerSelectorFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: EGDSBasicTravelerSelectorFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lq10/l;", "Lma/a;", "Lq10/i;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lq10/i;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lq10/i;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: q10.l */
/* loaded from: classes15.dex */
public final class C61786l implements InterfaceC46460a<EGDSBasicTravelerSelectorFragment> {

    /* renamed from: a */
    @NotNull
    public static final C61786l f245701a = new C61786l();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("doneButton", OTUXParamsKeys.OT_UX_CLOSE_BUTTON, "title", "subTitles", "travelers", "egdsElementId", "validations");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public EGDSBasicTravelerSelectorFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        EGDSBasicTravelerSelectorFragment.DoneButton doneButton = null;
        EGDSBasicTravelerSelectorFragment.CloseButton closeButton = null;
        String strFromJson = null;
        List list = null;
        EGDSBasicTravelerSelectorFragment.Travelers travelers = null;
        String strFromJson2 = null;
        List list2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    doneButton = (EGDSBasicTravelerSelectorFragment.DoneButton) C46463b.m146339c(C61783k.f245674a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    closeButton = (EGDSBasicTravelerSelectorFragment.CloseButton) C46463b.m146339c(C61780j.f245668a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.f186407a)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    travelers = (EGDSBasicTravelerSelectorFragment.Travelers) C46463b.m146338b(C46463b.m146339c(C61789m.f245707a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C61792n.f245713a, true))).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (doneButton == null) {
                        C46471f.m146418a(reader, "doneButton");
                        throw new KotlinNothingValueException();
                    }
                    if (closeButton == null) {
                        C46471f.m146418a(reader, OTUXParamsKeys.OT_UX_CLOSE_BUTTON);
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson != null) {
                        return new EGDSBasicTravelerSelectorFragment(doneButton, closeButton, strFromJson, list, travelers, strFromJson2, list2);
                    }
                    C46471f.m146418a(reader, "title");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull EGDSBasicTravelerSelectorFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("doneButton");
        C46463b.m146339c(C61783k.f245674a, true).toJson(writer, customScalarAdapters, value.getDoneButton());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_CLOSE_BUTTON);
        C46463b.m146339c(C61780j.f245668a, true).toJson(writer, customScalarAdapters, value.getCloseButton());
        writer.mo193593r0("title");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("subTitles");
        C46463b.m146338b(C46463b.m146337a(interfaceC46460a)).toJson(writer, customScalarAdapters, value.m192690f());
        writer.mo193593r0("travelers");
        C46463b.m146338b(C46463b.m146339c(C61789m.f245707a, true)).toJson(writer, customScalarAdapters, value.getTravelers());
        writer.mo193593r0("egdsElementId");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getEgdsElementId());
        writer.mo193593r0("validations");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C61792n.f245713a, true))).toJson(writer, customScalarAdapters, value.m192693i());
    }
}
