package rb0;

import com.expedia.bookings.utils.Constants;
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
import md0.v44;
import md0.w44;
import nd0.C54305iw;
import nd0.C54342jw;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import rb0.ManageExternalItemsEntryPointCard;

/* compiled from: ManageExternalItemsEntryPointCardImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lrb0/i0;", "Lma/a;", "Lrb0/d0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lrb0/d0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lrb0/d0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rb0.i0 */
/* loaded from: classes16.dex */
public final class C63956i0 implements InterfaceC46460a<ManageExternalItemsEntryPointCard> {

    /* renamed from: a */
    @NotNull
    public static final C63956i0 f255051a = new C63956i0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("primary", "secondaries", "border", "backgroundTheme", Constants.HOTEL_FILTER_ACCESSIBILITY, "leftGraphic", "rightGraphic", "analytics", "action", "bottomSection");

    /* renamed from: c */
    public static final int f255053c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ManageExternalItemsEntryPointCard fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        List list = null;
        w44 w44Var = null;
        v44 v44Var = null;
        String strFromJson2 = null;
        ManageExternalItemsEntryPointCard.LeftGraphic leftGraphic = null;
        ManageExternalItemsEntryPointCard.RightGraphic rightGraphic = null;
        ManageExternalItemsEntryPointCard.Analytics analytics = null;
        ManageExternalItemsEntryPointCard.Action action = null;
        ManageExternalItemsEntryPointCard.BottomSection bottomSection = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.f186407a)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    w44Var = (w44) C46463b.m146338b(C54342jw.f216738a).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    v44Var = (v44) C46463b.m146338b(C54305iw.f216700a).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    leftGraphic = (ManageExternalItemsEntryPointCard.LeftGraphic) C46463b.m146339c(C63952h0.f255039a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    rightGraphic = (ManageExternalItemsEntryPointCard.RightGraphic) C46463b.m146338b(C46463b.m146339c(C63960j0.f255066a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    analytics = (ManageExternalItemsEntryPointCard.Analytics) C46463b.m146339c(C63944f0.f255015a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    action = (ManageExternalItemsEntryPointCard.Action) C46463b.m146338b(C46463b.m146339c(C63940e0.f255003a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    bottomSection = (ManageExternalItemsEntryPointCard.BottomSection) C46463b.m146338b(C46463b.m146339c(C63948g0.f255028a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "primary");
                        throw new KotlinNothingValueException();
                    }
                    if (leftGraphic == null) {
                        C46471f.m146418a(reader, "leftGraphic");
                        throw new KotlinNothingValueException();
                    }
                    if (analytics != null) {
                        return new ManageExternalItemsEntryPointCard(strFromJson, list, w44Var, v44Var, strFromJson2, leftGraphic, rightGraphic, analytics, action, bottomSection);
                    }
                    C46471f.m146418a(reader, "analytics");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ManageExternalItemsEntryPointCard value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("primary");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0("secondaries");
        C46463b.m146338b(C46463b.m146337a(interfaceC46460a)).toJson(writer, customScalarAdapters, value.m198866j());
        writer.mo193593r0("border");
        C46463b.m146338b(C54342jw.f216738a).toJson(writer, customScalarAdapters, value.getBorder());
        writer.mo193593r0("backgroundTheme");
        C46463b.m146338b(C54305iw.f216700a).toJson(writer, customScalarAdapters, value.getBackgroundTheme());
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("leftGraphic");
        C46463b.m146339c(C63952h0.f255039a, true).toJson(writer, customScalarAdapters, value.getLeftGraphic());
        writer.mo193593r0("rightGraphic");
        C46463b.m146338b(C46463b.m146339c(C63960j0.f255066a, true)).toJson(writer, customScalarAdapters, value.getRightGraphic());
        writer.mo193593r0("analytics");
        C46463b.m146339c(C63944f0.f255015a, true).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("action");
        C46463b.m146338b(C46463b.m146339c(C63940e0.f255003a, true)).toJson(writer, customScalarAdapters, value.getAction());
        writer.mo193593r0("bottomSection");
        C46463b.m146338b(C46463b.m146339c(C63948g0.f255028a, true)).toJson(writer, customScalarAdapters, value.getBottomSection());
    }
}
