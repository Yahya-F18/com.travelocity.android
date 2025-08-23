package p714wr;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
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
import p714wr.FlightsCarryOverFiltersCard;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsCarryOverFiltersCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lwr/n4;", "Lma/a;", "Lwr/k4;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwr/k4;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwr/k4;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: wr.n4 */
/* loaded from: classes14.dex */
public final class C80533n4 implements InterfaceC46460a<FlightsCarryOverFiltersCard> {

    /* renamed from: a */
    @NotNull
    public static final C80533n4 f332970a = new C80533n4();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("displayAnalytics", "actionElement", IconElement.JSON_PROPERTY_ICON, GrowthMobileProviderImpl.MESSAGE);

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsCarryOverFiltersCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List list = null;
        FlightsCarryOverFiltersCard.ActionElement actionElement = null;
        FlightsCarryOverFiltersCard.Icon icon = null;
        String strFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C80512m4.f332899a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                actionElement = (FlightsCarryOverFiltersCard.ActionElement) C46463b.m146339c(C80491l4.f332808a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                icon = (FlightsCarryOverFiltersCard.Icon) C46463b.m146338b(C46463b.m146339c(C80554o4.f333027a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
        }
        if (actionElement == null) {
            C46471f.m146418a(reader, "actionElement");
            throw new KotlinNothingValueException();
        }
        if (strFromJson != null) {
            return new FlightsCarryOverFiltersCard(list, actionElement, icon, strFromJson);
        }
        C46471f.m146418a(reader, GrowthMobileProviderImpl.MESSAGE);
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsCarryOverFiltersCard value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("displayAnalytics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C80512m4.f332899a, true))).toJson(writer, customScalarAdapters, value.m254467b());
        writer.mo193593r0("actionElement");
        C46463b.m146339c(C80491l4.f332808a, true).toJson(writer, customScalarAdapters, value.getActionElement());
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146338b(C46463b.m146339c(C80554o4.f333027a, true)).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0(GrowthMobileProviderImpl.MESSAGE);
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getMessage());
    }
}
