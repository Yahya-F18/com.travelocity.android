package o03;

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
import ma.C46496r0;
import ma.InterfaceC46460a;
import o03.IdentitySocialSubmitAction;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import x03.EnumC81292f2;
import x03.EnumC81380x0;
import y03.C84502g0;
import y03.C84530w;

/* compiled from: IdentitySocialSubmitActionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lo03/j5;", "Lma/a;", "Lo03/d5;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lo03/d5;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lo03/d5;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: o03.j5 */
/* loaded from: classes3.dex */
public final class C56611j5 implements InterfaceC46460a<IdentitySocialSubmitAction> {

    /* renamed from: a */
    @NotNull
    public static final C56611j5 f224369a = new C56611j5();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "socialType", "nonce", "inputIds", Constants.HOTEL_FILTER_ACCESSIBILITY, "analytics", "cancelAnalytics", "submitAnalytics", "clientFailureAnalytics", "atoActions", "context", "requestInputPairList", "retrieveAtoLayout", "clickStreamAnalytics", "preAction", "popupShownAnalytics", "analyticsPayloadType");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public IdentitySocialSubmitAction fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        EnumC81292f2 enumC81292f2FromJson = null;
        String strFromJson2 = null;
        List listFromJson = null;
        String strFromJson3 = null;
        IdentitySocialSubmitAction.Analytics analytics = null;
        IdentitySocialSubmitAction.CancelAnalytics cancelAnalytics = null;
        IdentitySocialSubmitAction.SubmitAnalytics submitAnalytics = null;
        IdentitySocialSubmitAction.ClientFailureAnalytics clientFailureAnalytics = null;
        List listFromJson2 = null;
        String strFromJson4 = null;
        List listFromJson3 = null;
        String strFromJson5 = null;
        List list = null;
        IdentitySocialSubmitAction.PreAction preAction = null;
        IdentitySocialSubmitAction.PopupShownAnalytics popupShownAnalytics = null;
        EnumC81380x0 enumC81380x0 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    enumC81292f2FromJson = C84502g0.f348225a.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    listFromJson = C46463b.m146337a(C46463b.f186407a).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    analytics = (IdentitySocialSubmitAction.Analytics) C46463b.m146339c(C56548e5.f224126a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    cancelAnalytics = (IdentitySocialSubmitAction.CancelAnalytics) C46463b.m146339c(C56574g5.f224230a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    submitAnalytics = (IdentitySocialSubmitAction.SubmitAnalytics) C46463b.m146339c(C56659n5.f224504a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    clientFailureAnalytics = (IdentitySocialSubmitAction.ClientFailureAnalytics) C46463b.m146339c(C56599i5.f224315a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    listFromJson2 = C46463b.m146337a(C46463b.m146339c(C56561f5.f224185a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    strFromJson4 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 11:
                    listFromJson3 = C46463b.m146337a(C46463b.m146339c(C56647m5.f224478a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 12:
                    strFromJson5 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 13:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C56587h5.f224278a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 14:
                    preAction = (IdentitySocialSubmitAction.PreAction) C46463b.m146338b(C46463b.m146339c(C56635l5.f224432a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 15:
                    popupShownAnalytics = (IdentitySocialSubmitAction.PopupShownAnalytics) C46463b.m146338b(C46463b.m146339c(C56623k5.f224393a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 16:
                    enumC81380x0 = (EnumC81380x0) C46463b.m146338b(C84530w.f348253a).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "__typename");
                        throw new KotlinNothingValueException();
                    }
                    if (enumC81292f2FromJson == null) {
                        C46471f.m146418a(reader, "socialType");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "nonce");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "inputIds");
                        throw new KotlinNothingValueException();
                    }
                    if (analytics == null) {
                        C46471f.m146418a(reader, "analytics");
                        throw new KotlinNothingValueException();
                    }
                    if (cancelAnalytics == null) {
                        C46471f.m146418a(reader, "cancelAnalytics");
                        throw new KotlinNothingValueException();
                    }
                    if (submitAnalytics == null) {
                        C46471f.m146418a(reader, "submitAnalytics");
                        throw new KotlinNothingValueException();
                    }
                    if (clientFailureAnalytics == null) {
                        C46471f.m146418a(reader, "clientFailureAnalytics");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson2 == null) {
                        C46471f.m146418a(reader, "atoActions");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson4 == null) {
                        C46471f.m146418a(reader, "context");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson3 != null) {
                        return new IdentitySocialSubmitAction(strFromJson, enumC81292f2FromJson, strFromJson2, listFromJson, strFromJson3, analytics, cancelAnalytics, submitAnalytics, clientFailureAnalytics, listFromJson2, strFromJson4, listFromJson3, strFromJson5, list, preAction, popupShownAnalytics, enumC81380x0);
                    }
                    C46471f.m146418a(reader, "requestInputPairList");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull IdentitySocialSubmitAction value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("socialType");
        C84502g0.f348225a.toJson(writer, customScalarAdapters, value.getSocialType());
        writer.mo193593r0("nonce");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getNonce());
        writer.mo193593r0("inputIds");
        C46463b.m146337a(interfaceC46460a).toJson(writer, customScalarAdapters, value.m176242i());
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("analytics");
        C46463b.m146339c(C56548e5.f224126a, true).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("cancelAnalytics");
        C46463b.m146339c(C56574g5.f224230a, true).toJson(writer, customScalarAdapters, value.getCancelAnalytics());
        writer.mo193593r0("submitAnalytics");
        C46463b.m146339c(C56659n5.f224504a, true).toJson(writer, customScalarAdapters, value.getSubmitAnalytics());
        writer.mo193593r0("clientFailureAnalytics");
        C46463b.m146339c(C56599i5.f224315a, true).toJson(writer, customScalarAdapters, value.getClientFailureAnalytics());
        writer.mo193593r0("atoActions");
        C46463b.m146337a(C46463b.m146339c(C56561f5.f224185a, true)).toJson(writer, customScalarAdapters, value.m176237d());
        writer.mo193593r0("context");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getContext());
        writer.mo193593r0("requestInputPairList");
        C46463b.m146337a(C46463b.m146339c(C56647m5.f224478a, true)).toJson(writer, customScalarAdapters, value.m176246m());
        writer.mo193593r0("retrieveAtoLayout");
        c46496r0.toJson(writer, customScalarAdapters, value.getRetrieveAtoLayout());
        writer.mo193593r0("clickStreamAnalytics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C56587h5.f224278a, true))).toJson(writer, customScalarAdapters, value.m176239f());
        writer.mo193593r0("preAction");
        C46463b.m146338b(C46463b.m146339c(C56635l5.f224432a, true)).toJson(writer, customScalarAdapters, value.getPreAction());
        writer.mo193593r0("popupShownAnalytics");
        C46463b.m146338b(C46463b.m146339c(C56623k5.f224393a, true)).toJson(writer, customScalarAdapters, value.getPopupShownAnalytics());
        writer.mo193593r0("analyticsPayloadType");
        C46463b.m146338b(C84530w.f348253a).toJson(writer, customScalarAdapters, value.getAnalyticsPayloadType());
    }
}
