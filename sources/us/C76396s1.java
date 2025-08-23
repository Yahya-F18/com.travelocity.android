package us;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import us.PropertyTypesFiltersSection;

/* compiled from: PropertyTypesFiltersSectionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lus/s1;", "Lma/a;", "Lus/l1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lus/l1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lus/l1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: us.s1 */
/* loaded from: classes14.dex */
public final class C76396s1 implements InterfaceC46460a<PropertyTypesFiltersSection> {

    /* renamed from: a */
    @NotNull
    public static final C76396s1 f309841a = new C76396s1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("filterItems", "heading", "subheading", OTUXParamsKeys.OT_UX_BUTTONS, "dismissAction", "prevButton", "impressionTracking");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PropertyTypesFiltersSection fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List list = null;
        PropertyTypesFiltersSection.Heading heading = null;
        PropertyTypesFiltersSection.Subheading subheading = null;
        List listFromJson = null;
        PropertyTypesFiltersSection.DismissAction dismissAction = null;
        PropertyTypesFiltersSection.PrevButton prevButton = null;
        PropertyTypesFiltersSection.ImpressionTracking impressionTracking = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C76382o1.f309810a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    heading = (PropertyTypesFiltersSection.Heading) C46463b.m146338b(C46463b.m146339c(C76386p1.f309818a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    subheading = (PropertyTypesFiltersSection.Subheading) C46463b.m146338b(C46463b.m146339c(C76399t1.f309857a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C76374m1.f309794a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    dismissAction = (PropertyTypesFiltersSection.DismissAction) C46463b.m146338b(C46463b.m146339c(C76378n1.f309802a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    prevButton = (PropertyTypesFiltersSection.PrevButton) C46463b.m146338b(C46463b.m146339c(C76393r1.f309835a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    impressionTracking = (PropertyTypesFiltersSection.ImpressionTracking) C46463b.m146338b(C46463b.m146339c(C76390q1.f309829a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (listFromJson != null) {
                        return new PropertyTypesFiltersSection(list, heading, subheading, listFromJson, dismissAction, prevButton, impressionTracking);
                    }
                    C46471f.m146418a(reader, OTUXParamsKeys.OT_UX_BUTTONS);
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyTypesFiltersSection value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("filterItems");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C76382o1.f309810a, true))).toJson(writer, customScalarAdapters, value.m239278c());
        writer.mo193593r0("heading");
        C46463b.m146338b(C46463b.m146339c(C76386p1.f309818a, true)).toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("subheading");
        C46463b.m146338b(C46463b.m146339c(C76399t1.f309857a, true)).toJson(writer, customScalarAdapters, value.getSubheading());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_BUTTONS);
        C46463b.m146337a(C46463b.m146339c(C76374m1.f309794a, true)).toJson(writer, customScalarAdapters, value.m239276a());
        writer.mo193593r0("dismissAction");
        C46463b.m146338b(C46463b.m146339c(C76378n1.f309802a, true)).toJson(writer, customScalarAdapters, value.getDismissAction());
        writer.mo193593r0("prevButton");
        C46463b.m146338b(C46463b.m146339c(C76393r1.f309835a, true)).toJson(writer, customScalarAdapters, value.getPrevButton());
        writer.mo193593r0("impressionTracking");
        C46463b.m146338b(C46463b.m146339c(C76390q1.f309829a, true)).toJson(writer, customScalarAdapters, value.getImpressionTracking());
    }
}
