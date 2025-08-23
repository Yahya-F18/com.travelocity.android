package p415lq;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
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
import md0.k01;
import nd0.C54803wc;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsAncillaryErrorMessageFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsAncillaryErrorMessageFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Llq/e3;", "Lma/a;", "Llq/b3;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Llq/b3;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Llq/b3;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq.e3 */
/* loaded from: classes14.dex */
public final class C44633e3 implements InterfaceC46460a<FlightsAncillaryErrorMessageFragment> {

    /* renamed from: a */
    @NotNull
    public static final C44633e3 f179359a = new C44633e3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("accessibilityMessage", "analyticsList", "heading", "id", GrowthMobileProviderImpl.MESSAGE, "__typename");

    /* renamed from: c */
    public static final int f179361c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsAncillaryErrorMessageFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        FlightsAncillaryErrorMessageFragment.AccessibilityMessage accessibilityMessage = null;
        List list = null;
        FlightsAncillaryErrorMessageFragment.Heading heading = null;
        k01 k01VarFromJson = null;
        FlightsAncillaryErrorMessageFragment.Message message = null;
        String strFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                accessibilityMessage = (FlightsAncillaryErrorMessageFragment.AccessibilityMessage) C46463b.m146338b(C46463b.m146340d(C44593c3.f179143a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C44613d3.f179305a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                heading = (FlightsAncillaryErrorMessageFragment.Heading) C46463b.m146338b(C46463b.m146339c(C44653f3.f179426a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                k01VarFromJson = C54803wc.f217203a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                message = (FlightsAncillaryErrorMessageFragment.Message) C46463b.m146339c(C44673g3.f179515a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
        }
        if (k01VarFromJson == null) {
            C46471f.m146418a(reader, "id");
            throw new KotlinNothingValueException();
        }
        if (message == null) {
            C46471f.m146418a(reader, GrowthMobileProviderImpl.MESSAGE);
            throw new KotlinNothingValueException();
        }
        if (strFromJson != null) {
            return new FlightsAncillaryErrorMessageFragment(accessibilityMessage, list, heading, k01VarFromJson, message, strFromJson);
        }
        C46471f.m146418a(reader, "__typename");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsAncillaryErrorMessageFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("accessibilityMessage");
        C46463b.m146338b(C46463b.m146340d(C44593c3.f179143a, false, 1, null)).toJson(writer, customScalarAdapters, value.getAccessibilityMessage());
        writer.mo193593r0("analyticsList");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C44613d3.f179305a, true))).toJson(writer, customScalarAdapters, value.m140300b());
        writer.mo193593r0("heading");
        C46463b.m146338b(C46463b.m146339c(C44653f3.f179426a, true)).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("id");
        C54803wc.f217203a.toJson(writer, customScalarAdapters, value.getId());
        writer.mo193593r0(GrowthMobileProviderImpl.MESSAGE);
        C46463b.m146339c(C44673g3.f179515a, true).toJson(writer, customScalarAdapters, value.getMessage());
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
    }
}
