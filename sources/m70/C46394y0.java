package m70;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import m70.TripsUITravelDetailFragment;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: TripsUITravelDetailFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lm70/y0;", "Lma/a;", "Lm70/u0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lm70/u0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lm70/u0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: m70.y0 */
/* loaded from: classes16.dex */
public final class C46394y0 implements InterfaceC46460a<TripsUITravelDetailFragment> {

    /* renamed from: a */
    @NotNull
    public static final C46394y0 f186063a = new C46394y0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("initialTravelDetail", IconElement.JSON_PROPERTY_ICON, "finalTravelDetail");

    /* renamed from: c */
    public static final int f186065c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUITravelDetailFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List list = null;
        TripsUITravelDetailFragment.Icon icon = null;
        List list2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C46392x0.f186057a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                icon = (TripsUITravelDetailFragment.Icon) C46463b.m146339c(C46390w0.f186051a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 2) {
                    break;
                }
                list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C46388v0.f186045a, true))).fromJson(reader, customScalarAdapters);
            }
        }
        if (icon != null) {
            return new TripsUITravelDetailFragment(list, icon, list2);
        }
        C46471f.m146418a(reader, IconElement.JSON_PROPERTY_ICON);
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUITravelDetailFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("initialTravelDetail");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C46392x0.f186057a, true))).toJson(writer, customScalarAdapters, value.m146160c());
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146339c(C46390w0.f186051a, true).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0("finalTravelDetail");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C46388v0.f186045a, true))).toJson(writer, customScalarAdapters, value.m146158a());
    }
}
