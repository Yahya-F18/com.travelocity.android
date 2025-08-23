package o03;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.Scopes;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import o03.IdentitySuccessResponse;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import x03.EnumC81321l1;
import x03.EnumC81322l2;
import x03.EnumC81380x0;
import y03.C84492b0;
import y03.C84508j0;
import y03.C84530w;

/* compiled from: IdentitySuccessResponseImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lo03/l6;", "Lma/a;", "Lo03/e6;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lo03/e6;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lo03/e6;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: o03.l6 */
/* loaded from: classes3.dex */
public final class C56636l6 implements InterfaceC46460a<IdentitySuccessResponse> {

    /* renamed from: a */
    @NotNull
    public static final C56636l6 f224434a = new C56636l6();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("identitySessionAction", "identityComponentLayout", "clientSideImpressionEventAnalytics", "identityRedirectAction", "identitySuccessType", "identityLoginScenario", Scopes.PROFILE, "loyaltyMembershipInfo", "analytics", "flowContext", "analyticsPayloadType", "isNumberCollectionEnabled");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public IdentitySuccessResponse fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        IdentitySuccessResponse.IdentitySessionAction identitySessionAction = null;
        IdentitySuccessResponse.IdentityComponentLayout identityComponentLayout = null;
        IdentitySuccessResponse.ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics = null;
        IdentitySuccessResponse.IdentityRedirectAction identityRedirectAction = null;
        EnumC81322l2 enumC81322l2 = null;
        EnumC81321l1 enumC81321l1 = null;
        IdentitySuccessResponse.Profile profile = null;
        IdentitySuccessResponse.LoyaltyMembershipInfo loyaltyMembershipInfo = null;
        List list = null;
        IdentitySuccessResponse.FlowContext flowContext = null;
        EnumC81380x0 enumC81380x0 = null;
        Boolean boolFromJson = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    identitySessionAction = (IdentitySuccessResponse.IdentitySessionAction) C46463b.m146338b(C46463b.m146339c(C56624k6.f224395a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    identityComponentLayout = (IdentitySuccessResponse.IdentityComponentLayout) C46463b.m146338b(C46463b.m146339c(C56600i6.f224317a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    clientSideImpressionEventAnalytics = (IdentitySuccessResponse.ClientSideImpressionEventAnalytics) C46463b.m146339c(C56575g6.f224232a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    identityRedirectAction = (IdentitySuccessResponse.IdentityRedirectAction) C46463b.m146338b(C46463b.m146339c(C56612j6.f224371a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    enumC81322l2 = (EnumC81322l2) C46463b.m146338b(C84508j0.f348231a).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    enumC81321l1 = (EnumC81321l1) C46463b.m146338b(C84492b0.f348215a).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    profile = (IdentitySuccessResponse.Profile) C46463b.m146338b(C46463b.m146339c(C56660n6.f224506a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    loyaltyMembershipInfo = (IdentitySuccessResponse.LoyaltyMembershipInfo) C46463b.m146338b(C46463b.m146339c(C56648m6.f224480a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C56562f6.f224187a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    flowContext = (IdentitySuccessResponse.FlowContext) C46463b.m146338b(C46463b.m146339c(C56588h6.f224280a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    enumC81380x0 = (EnumC81380x0) C46463b.m146338b(C84530w.f348253a).fromJson(reader, customScalarAdapters);
                    break;
                case 11:
                    boolFromJson = C46463b.f186418l.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (clientSideImpressionEventAnalytics != null) {
                        return new IdentitySuccessResponse(identitySessionAction, identityComponentLayout, clientSideImpressionEventAnalytics, identityRedirectAction, enumC81322l2, enumC81321l1, profile, loyaltyMembershipInfo, list, flowContext, enumC81380x0, boolFromJson);
                    }
                    C46471f.m146418a(reader, "clientSideImpressionEventAnalytics");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull IdentitySuccessResponse value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("identitySessionAction");
        C46463b.m146338b(C46463b.m146339c(C56624k6.f224395a, true)).toJson(writer, customScalarAdapters, value.getIdentitySessionAction());
        writer.mo193593r0("identityComponentLayout");
        C46463b.m146338b(C46463b.m146339c(C56600i6.f224317a, true)).toJson(writer, customScalarAdapters, value.getIdentityComponentLayout());
        writer.mo193593r0("clientSideImpressionEventAnalytics");
        C46463b.m146339c(C56575g6.f224232a, true).toJson(writer, customScalarAdapters, value.getClientSideImpressionEventAnalytics());
        writer.mo193593r0("identityRedirectAction");
        C46463b.m146338b(C46463b.m146339c(C56612j6.f224371a, true)).toJson(writer, customScalarAdapters, value.getIdentityRedirectAction());
        writer.mo193593r0("identitySuccessType");
        C46463b.m146338b(C84508j0.f348231a).toJson(writer, customScalarAdapters, value.getIdentitySuccessType());
        writer.mo193593r0("identityLoginScenario");
        C46463b.m146338b(C84492b0.f348215a).toJson(writer, customScalarAdapters, value.getIdentityLoginScenario());
        writer.mo193593r0(Scopes.PROFILE);
        C46463b.m146338b(C46463b.m146339c(C56660n6.f224506a, true)).toJson(writer, customScalarAdapters, value.getProfile());
        writer.mo193593r0("loyaltyMembershipInfo");
        C46463b.m146338b(C46463b.m146339c(C56648m6.f224480a, true)).toJson(writer, customScalarAdapters, value.getLoyaltyMembershipInfo());
        writer.mo193593r0("analytics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C56562f6.f224187a, true))).toJson(writer, customScalarAdapters, value.m176298a());
        writer.mo193593r0("flowContext");
        C46463b.m146338b(C46463b.m146339c(C56588h6.f224280a, true)).toJson(writer, customScalarAdapters, value.getFlowContext());
        writer.mo193593r0("analyticsPayloadType");
        C46463b.m146338b(C84530w.f348253a).toJson(writer, customScalarAdapters, value.getAnalyticsPayloadType());
        writer.mo193593r0("isNumberCollectionEnabled");
        C46463b.f186418l.toJson(writer, customScalarAdapters, value.getIsNumberCollectionEnabled());
    }
}
