package p707wk;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p707wk.OfferTripUpdateButtonsFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: OfferTripUpdateButtonsFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lwk/xa;", "Lma/a;", "Lwk/ua;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwk/ua;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwk/ua;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wk.xa */
/* loaded from: classes13.dex */
public final class C79918xa implements InterfaceC46460a<OfferTripUpdateButtonsFragment> {

    /* renamed from: a */
    @NotNull
    public static final C79918xa f329856a = new C79918xa();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("addToTrip", "removeFromTrip", "updateTrip", "addToTripAction", "removeFromTripAction", "updateTripAction");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public OfferTripUpdateButtonsFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        OfferTripUpdateButtonsFragment.AddToTrip addToTrip = null;
        OfferTripUpdateButtonsFragment.RemoveFromTrip removeFromTrip = null;
        OfferTripUpdateButtonsFragment.UpdateTrip updateTrip = null;
        OfferTripUpdateButtonsFragment.AddToTripAction addToTripAction = null;
        OfferTripUpdateButtonsFragment.RemoveFromTripAction removeFromTripAction = null;
        OfferTripUpdateButtonsFragment.UpdateTripAction updateTripAction = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                addToTrip = (OfferTripUpdateButtonsFragment.AddToTrip) C46463b.m146338b(C46463b.m146339c(C79892va.f329782a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                removeFromTrip = (OfferTripUpdateButtonsFragment.RemoveFromTrip) C46463b.m146338b(C46463b.m146339c(C79931ya.f329907a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                updateTrip = (OfferTripUpdateButtonsFragment.UpdateTrip) C46463b.m146338b(C46463b.m146339c(C79604ab.f328473a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                addToTripAction = (OfferTripUpdateButtonsFragment.AddToTripAction) C46463b.m146338b(C46463b.m146339c(C79905wa.f329815a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                removeFromTripAction = (OfferTripUpdateButtonsFragment.RemoveFromTripAction) C46463b.m146338b(C46463b.m146339c(C79944za.f329945a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    return new OfferTripUpdateButtonsFragment(addToTrip, removeFromTrip, updateTrip, addToTripAction, removeFromTripAction, updateTripAction);
                }
                updateTripAction = (OfferTripUpdateButtonsFragment.UpdateTripAction) C46463b.m146338b(C46463b.m146339c(C79618bb.f328536a, true)).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull OfferTripUpdateButtonsFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("addToTrip");
        C46463b.m146338b(C46463b.m146339c(C79892va.f329782a, true)).toJson(writer, customScalarAdapters, value.getAddToTrip());
        writer.mo193593r0("removeFromTrip");
        C46463b.m146338b(C46463b.m146339c(C79931ya.f329907a, true)).toJson(writer, customScalarAdapters, value.getRemoveFromTrip());
        writer.mo193593r0("updateTrip");
        C46463b.m146338b(C46463b.m146339c(C79604ab.f328473a, true)).toJson(writer, customScalarAdapters, value.getUpdateTrip());
        writer.mo193593r0("addToTripAction");
        C46463b.m146338b(C46463b.m146339c(C79905wa.f329815a, true)).toJson(writer, customScalarAdapters, value.getAddToTripAction());
        writer.mo193593r0("removeFromTripAction");
        C46463b.m146338b(C46463b.m146339c(C79944za.f329945a, true)).toJson(writer, customScalarAdapters, value.getRemoveFromTripAction());
        writer.mo193593r0("updateTripAction");
        C46463b.m146338b(C46463b.m146339c(C79618bb.f328536a, true)).toJson(writer, customScalarAdapters, value.getUpdateTripAction());
    }
}
