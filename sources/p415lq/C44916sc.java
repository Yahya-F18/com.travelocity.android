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
import md0.o81;
import nd0.C54289ie;
import org.jetbrains.annotations.NotNull;
import p415lq.FlightsPlacardFields;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsPlacardFieldsImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Llq/sc;", "Lma/a;", "Llq/qc;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Llq/qc;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Llq/qc;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq.sc */
/* loaded from: classes14.dex */
public final class C44916sc implements InterfaceC46460a<FlightsPlacardFields> {

    /* renamed from: a */
    @NotNull
    public static final C44916sc f180483a = new C44916sc();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("heading", GrowthMobileProviderImpl.MESSAGE, "onViewedAnalytics", "actions", "backgroundTheme", "onViewedAnalyticsList");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsPlacardFields fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        FlightsPlacardFields.OnViewedAnalytics onViewedAnalytics = null;
        List list = null;
        o81 o81Var = null;
        List listFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                onViewedAnalytics = (FlightsPlacardFields.OnViewedAnalytics) C46463b.m146338b(C46463b.m146339c(C44935tc.f180575a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C44897rc.f180423a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                o81Var = (o81) C46463b.m146338b(C54289ie.f216684a).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                listFromJson = C46463b.m146337a(C46463b.m146339c(C44954uc.f180668a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson2 == null) {
            C46471f.m146418a(reader, GrowthMobileProviderImpl.MESSAGE);
            throw new KotlinNothingValueException();
        }
        if (listFromJson != null) {
            return new FlightsPlacardFields(strFromJson, strFromJson2, onViewedAnalytics, list, o81Var, listFromJson);
        }
        C46471f.m146418a(reader, "onViewedAnalyticsList");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsPlacardFields value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("heading");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0(GrowthMobileProviderImpl.MESSAGE);
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getMessage());
        writer.mo193593r0("onViewedAnalytics");
        C46463b.m146338b(C46463b.m146339c(C44935tc.f180575a, true)).toJson(writer, customScalarAdapters, value.getOnViewedAnalytics());
        writer.mo193593r0("actions");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C44897rc.f180423a, true))).toJson(writer, customScalarAdapters, value.m141537a());
        writer.mo193593r0("backgroundTheme");
        C46463b.m146338b(C54289ie.f216684a).toJson(writer, customScalarAdapters, value.getBackgroundTheme());
        writer.mo193593r0("onViewedAnalyticsList");
        C46463b.m146337a(C46463b.m146339c(C44954uc.f180668a, true)).toJson(writer, customScalarAdapters, value.m141542f());
    }
}
