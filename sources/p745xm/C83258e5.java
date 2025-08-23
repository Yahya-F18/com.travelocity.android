package p745xm;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import nd0.C54024b6;
import nd0.C54027b9;
import nd0.C54173f9;
import nd0.C54210g9;
import nd0.C54247h9;
import nd0.C54799w8;
import org.jetbrains.annotations.NotNull;
import p709wm.PropertyRecommendationsQuery;
import qa.InterfaceC62145g;

/* compiled from: PropertyRecommendationsQuery_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lxm/e5;", "", "<init>", "()V", "Lqa/g;", "writer", "Lwm/o;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Lwm/o;Lma/c0;Z)V", "destination_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xm.e5 */
/* loaded from: classes14.dex */
public final class C83258e5 {

    /* renamed from: a */
    @NotNull
    public static final C83258e5 f343533a = new C83258e5();

    /* renamed from: a */
    public final void m262644a(@NotNull InterfaceC62145g writer, @NotNull PropertyRecommendationsQuery value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("contentSize");
        C54799w8.f217199a.toJson(writer, customScalarAdapters, value.getContentSize());
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        writer.mo193593r0("input");
        C46463b.m146337a(C54210g9.f216603a).toJson(writer, customScalarAdapters, value.m252806d());
        writer.mo193593r0("offeringType");
        C54027b9.f216415a.toJson(writer, customScalarAdapters, value.getOfferingType());
        writer.mo193593r0("placementId");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getPlacementId());
        writer.mo193593r0("recommendationContext");
        C46463b.m146340d(C54173f9.f216565a, false, 1, null).toJson(writer, customScalarAdapters, value.getRecommendationContext());
        writer.mo193593r0("strategy");
        C54247h9.f216641a.toJson(writer, customScalarAdapters, value.getStrategy());
        writer.mo193593r0("configurationIdentifier");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getConfigurationIdentifier());
    }
}
