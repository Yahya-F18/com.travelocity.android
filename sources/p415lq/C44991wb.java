package p415lq;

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
import p415lq.FlightsNoFlightsFoundMessaging;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsNoFlightsFoundMessagingImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Llq/wb;", "Lma/a;", "Llq/rb;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Llq/rb;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Llq/rb;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: lq.wb */
/* loaded from: classes14.dex */
public final class C44991wb implements InterfaceC46460a<FlightsNoFlightsFoundMessaging> {

    /* renamed from: a */
    @NotNull
    public static final C44991wb f180765a = new C44991wb();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("actions", "displayAnalytics", "egcsDisplayAnalytics", IconElement.JSON_PROPERTY_ICON, GrowthMobileProviderImpl.MESSAGE, "title");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsNoFlightsFoundMessaging fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List list = null;
        List listFromJson = null;
        List listFromJson2 = null;
        FlightsNoFlightsFoundMessaging.Icon icon = null;
        String strFromJson = null;
        String strFromJson2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C44915sb.f180481a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                listFromJson = C46463b.m146337a(C46463b.m146339c(C44934tb.f180573a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                listFromJson2 = C46463b.m146337a(C46463b.m146340d(C44953ub.f180666a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                icon = (FlightsNoFlightsFoundMessaging.Icon) C46463b.m146340d(C45010xb.f180834a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "displayAnalytics");
            throw new KotlinNothingValueException();
        }
        if (listFromJson2 == null) {
            C46471f.m146418a(reader, "egcsDisplayAnalytics");
            throw new KotlinNothingValueException();
        }
        if (icon == null) {
            C46471f.m146418a(reader, IconElement.JSON_PROPERTY_ICON);
            throw new KotlinNothingValueException();
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, GrowthMobileProviderImpl.MESSAGE);
            throw new KotlinNothingValueException();
        }
        if (strFromJson2 != null) {
            return new FlightsNoFlightsFoundMessaging(list, listFromJson, listFromJson2, icon, strFromJson, strFromJson2);
        }
        C46471f.m146418a(reader, "title");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsNoFlightsFoundMessaging value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("actions");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C44915sb.f180481a, true))).toJson(writer, customScalarAdapters, value.m141622a());
        writer.mo193593r0("displayAnalytics");
        C46463b.m146337a(C46463b.m146339c(C44934tb.f180573a, true)).toJson(writer, customScalarAdapters, value.m141623b());
        writer.mo193593r0("egcsDisplayAnalytics");
        C46463b.m146337a(C46463b.m146340d(C44953ub.f180666a, false, 1, null)).toJson(writer, customScalarAdapters, value.m141624c());
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146340d(C45010xb.f180834a, false, 1, null).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0(GrowthMobileProviderImpl.MESSAGE);
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getMessage());
        writer.mo193593r0("title");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getTitle());
    }
}
