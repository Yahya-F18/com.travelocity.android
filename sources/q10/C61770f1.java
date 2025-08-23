package q10;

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
import q10.EGDSTravelersFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: EGDSTravelersFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lq10/f1;", "Lma/a;", "Lq10/c1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lq10/c1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lq10/c1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: q10.f1 */
/* loaded from: classes15.dex */
public final class C61770f1 implements InterfaceC46460a<EGDSTravelersFragment> {

    /* renamed from: a */
    @NotNull
    public static final C61770f1 f245628a = new C61770f1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("adults", "children", "infantsInSeat", "infantsOnLap", "pets", "travelerNote");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public EGDSTravelersFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        EGDSTravelersFragment.Adults adults = null;
        EGDSTravelersFragment.Children children = null;
        EGDSTravelersFragment.InfantsInSeat infantsInSeat = null;
        EGDSTravelersFragment.InfantsOnLap infantsOnLap = null;
        EGDSTravelersFragment.Pets pets = null;
        EGDSTravelersFragment.TravelerNote travelerNote = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                adults = (EGDSTravelersFragment.Adults) C46463b.m146339c(C61764d1.f245612a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                children = (EGDSTravelersFragment.Children) C46463b.m146338b(C46463b.m146339c(C61767e1.f245618a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                infantsInSeat = (EGDSTravelersFragment.InfantsInSeat) C46463b.m146338b(C46463b.m146339c(C61773g1.f245634a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                infantsOnLap = (EGDSTravelersFragment.InfantsOnLap) C46463b.m146338b(C46463b.m146339c(C61776h1.f245640a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                pets = (EGDSTravelersFragment.Pets) C46463b.m146338b(C46463b.m146339c(C61779i1.f245666a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                travelerNote = (EGDSTravelersFragment.TravelerNote) C46463b.m146338b(C46463b.m146339c(C61782j1.f245672a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (adults != null) {
            return new EGDSTravelersFragment(adults, children, infantsInSeat, infantsOnLap, pets, travelerNote);
        }
        C46471f.m146418a(reader, "adults");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull EGDSTravelersFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("adults");
        C46463b.m146339c(C61764d1.f245612a, true).toJson(writer, customScalarAdapters, value.getAdults());
        writer.mo193593r0("children");
        C46463b.m146338b(C46463b.m146339c(C61767e1.f245618a, true)).toJson(writer, customScalarAdapters, value.getChildren());
        writer.mo193593r0("infantsInSeat");
        C46463b.m146338b(C46463b.m146339c(C61773g1.f245634a, true)).toJson(writer, customScalarAdapters, value.getInfantsInSeat());
        writer.mo193593r0("infantsOnLap");
        C46463b.m146338b(C46463b.m146339c(C61776h1.f245640a, true)).toJson(writer, customScalarAdapters, value.getInfantsOnLap());
        writer.mo193593r0("pets");
        C46463b.m146338b(C46463b.m146339c(C61779i1.f245666a, true)).toJson(writer, customScalarAdapters, value.getPets());
        writer.mo193593r0("travelerNote");
        C46463b.m146338b(C46463b.m146339c(C61782j1.f245672a, true)).toJson(writer, customScalarAdapters, value.getTravelerNote());
    }
}
