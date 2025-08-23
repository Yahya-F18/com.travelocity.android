package kg1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
import java.io.IOException;
import java.util.List;
import jg1.CommunicationCenterEntryPointQuery;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: CommunicationCenterEntryPointQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkg1/q;", "Lma/a;", "Ljg1/d$b;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ljg1/d$b;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ljg1/d$b;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kg1.q */
/* loaded from: classes17.dex */
public final class C40448q implements InterfaceC46460a<CommunicationCenterEntryPointQuery.CommunicationCenterEntryPoint> {

    /* renamed from: a */
    @NotNull
    public static final C40448q f157333a = new C40448q();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("clickAnalytics", "defaultTab", IconElement.JSON_PROPERTY_ICON, "impressionAnalytics", PillElement.JSON_PROPERTY_LABEL, "messageUnseenCount", "notificationUnseenCount");

    /* renamed from: c */
    public static final int f157335c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CommunicationCenterEntryPointQuery.CommunicationCenterEntryPoint fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List list = null;
        String strFromJson = null;
        CommunicationCenterEntryPointQuery.Icon icon = null;
        List list2 = null;
        String strFromJson2 = null;
        Integer numFromJson = null;
        Integer numFromJson2 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C40447p.f157330a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    icon = (CommunicationCenterEntryPointQuery.Icon) C46463b.m146339c(C40450s.f157339a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C40451t.f157342a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    numFromJson = C46463b.f186417k.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    numFromJson2 = C46463b.f186417k.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (icon != null) {
                        return new CommunicationCenterEntryPointQuery.CommunicationCenterEntryPoint(list, strFromJson, icon, list2, strFromJson2, numFromJson, numFromJson2);
                    }
                    C46471f.m146418a(reader, IconElement.JSON_PROPERTY_ICON);
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CommunicationCenterEntryPointQuery.CommunicationCenterEntryPoint value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("clickAnalytics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C40447p.f157330a, true))).toJson(writer, customScalarAdapters, value.m109333a());
        writer.mo193593r0("defaultTab");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getDefaultTab());
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146339c(C40450s.f157339a, true).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C40451t.f157342a, true))).toJson(writer, customScalarAdapters, value.m109336d());
        writer.mo193593r0(PillElement.JSON_PROPERTY_LABEL);
        c46496r0.toJson(writer, customScalarAdapters, value.getLabel());
        writer.mo193593r0("messageUnseenCount");
        C46496r0<Integer> c46496r02 = C46463b.f186417k;
        c46496r02.toJson(writer, customScalarAdapters, value.getMessageUnseenCount());
        writer.mo193593r0("notificationUnseenCount");
        c46496r02.toJson(writer, customScalarAdapters, value.getNotificationUnseenCount());
    }
}
