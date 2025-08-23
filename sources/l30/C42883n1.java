package l30;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import l30.TravelerQAComponent;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: TravelerQAComponentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ll30/n1;", "Lma/a;", "Ll30/c1$j;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ll30/c1$j;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ll30/c1$j;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "product_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: l30.n1 */
/* loaded from: classes15.dex */
public final class C42883n1 implements InterfaceC46460a<TravelerQAComponent.TravellerSearchDialog> {

    /* renamed from: a */
    @NotNull
    public static final C42883n1 f170929a = new C42883n1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("errorMessage", "dialogToolbar", DialogElement.JSON_PROPERTY_CLOSE_ACTION, "travellerSearchInput", "__typename");

    /* renamed from: c */
    public static final int f170931c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TravelerQAComponent.TravellerSearchDialog fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TravelerQAComponent.ErrorMessage errorMessage = null;
        TravelerQAComponent.DialogToolbar dialogToolbar = null;
        TravelerQAComponent.CloseAction closeAction = null;
        TravelerQAComponent.TravellerSearchInput travellerSearchInput = null;
        String strFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                errorMessage = (TravelerQAComponent.ErrorMessage) C46463b.m146338b(C46463b.m146340d(C42863i1.f170831a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                dialogToolbar = (TravelerQAComponent.DialogToolbar) C46463b.m146338b(C46463b.m146339c(C42859h1.f170819a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                closeAction = (TravelerQAComponent.CloseAction) C46463b.m146338b(C46463b.m146339c(C42855g1.f170804a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                travellerSearchInput = (TravelerQAComponent.TravellerSearchInput) C46463b.m146338b(C46463b.m146339c(C42895q1.f170968a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson != null) {
            return new TravelerQAComponent.TravellerSearchDialog(errorMessage, dialogToolbar, closeAction, travellerSearchInput, strFromJson);
        }
        C46471f.m146418a(reader, "__typename");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TravelerQAComponent.TravellerSearchDialog value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("errorMessage");
        C46463b.m146338b(C46463b.m146340d(C42863i1.f170831a, false, 1, null)).toJson(writer, customScalarAdapters, value.getErrorMessage());
        writer.mo193593r0("dialogToolbar");
        C46463b.m146338b(C46463b.m146339c(C42859h1.f170819a, true)).toJson(writer, customScalarAdapters, value.getDialogToolbar());
        writer.mo193593r0(DialogElement.JSON_PROPERTY_CLOSE_ACTION);
        C46463b.m146338b(C46463b.m146339c(C42855g1.f170804a, true)).toJson(writer, customScalarAdapters, value.getCloseAction());
        writer.mo193593r0("travellerSearchInput");
        C46463b.m146338b(C46463b.m146339c(C42895q1.f170968a, true)).toJson(writer, customScalarAdapters, value.getTravellerSearchInput());
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
    }
}
