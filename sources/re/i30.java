package re;

import com.expedia.bookings.utils.Constants;
import com.expedia.cars.search.suggestion.CarSuggestionAdapterViewModel;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import re.MishopUIPlacardNotification;

/* compiled from: MishopUIPlacardNotificationImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/i30;", "Lma/a;", "Lre/c30$e;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/c30$e;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/c30$e;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "packages_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* loaded from: classes13.dex */
public final class i30 implements InterfaceC46460a<MishopUIPlacardNotification.OnMultiItemProducts> {

    /* renamed from: a */
    @NotNull
    public static final i30 f257444a = new i30();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("activities", CarSuggestionAdapterViewModel.LINE_OF_BUSINESS, "flights", "groundTransfers", Constants.SERVICE_PACKAGES, "properties");

    /* renamed from: c */
    public static final int f257446c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public MishopUIPlacardNotification.OnMultiItemProducts fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        List list = null;
        List list2 = null;
        List list3 = null;
        List list4 = null;
        List list5 = null;
        List list6 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(d30.f256249a, false, 1, null))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                list2 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(e30.f256503a, false, 1, null))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                list3 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(f30.f256724a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                list4 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(g30.f256951a, false, 1, null))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                list5 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(j30.f257658a, false, 1, null))).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    return new MishopUIPlacardNotification.OnMultiItemProducts(list, list2, list3, list4, list5, list6);
                }
                list6 = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(m30.f258343a, true))).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull MishopUIPlacardNotification.OnMultiItemProducts value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("activities");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(d30.f256249a, false, 1, null))).toJson(writer, customScalarAdapters, value.m199644a());
        writer.mo193593r0(CarSuggestionAdapterViewModel.LINE_OF_BUSINESS);
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(e30.f256503a, false, 1, null))).toJson(writer, customScalarAdapters, value.m199645b());
        writer.mo193593r0("flights");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(f30.f256724a, true))).toJson(writer, customScalarAdapters, value.m199646c());
        writer.mo193593r0("groundTransfers");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(g30.f256951a, false, 1, null))).toJson(writer, customScalarAdapters, value.m199647d());
        writer.mo193593r0(Constants.SERVICE_PACKAGES);
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(j30.f257658a, false, 1, null))).toJson(writer, customScalarAdapters, value.m199648e());
        writer.mo193593r0("properties");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(m30.f258343a, true))).toJson(writer, customScalarAdapters, value.m199649f());
    }
}
