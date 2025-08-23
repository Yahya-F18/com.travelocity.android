package c70;

import c70.TripsUIInviteLandingSuccessResponse;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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

/* compiled from: TripsUIInviteLandingSuccessResponseImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lc70/w;", "Lma/a;", "Lc70/o;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lc70/o;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lc70/o;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: c70.w */
/* loaded from: classes16.dex */
public final class C7601w implements InterfaceC46460a<TripsUIInviteLandingSuccessResponse> {

    /* renamed from: a */
    @NotNull
    public static final C7601w f39118a = new C7601w();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("acceptInviteButton", "card", "impressionAnalytics", "navToolbar", "primary", "secondaries");

    /* renamed from: c */
    public static final int f39120c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUIInviteLandingSuccessResponse fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsUIInviteLandingSuccessResponse.AcceptInviteButton acceptInviteButton = null;
        TripsUIInviteLandingSuccessResponse.Card card = null;
        TripsUIInviteLandingSuccessResponse.ImpressionAnalytics impressionAnalytics = null;
        TripsUIInviteLandingSuccessResponse.NavToolbar navToolbar = null;
        String strFromJson = null;
        List listFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                acceptInviteButton = (TripsUIInviteLandingSuccessResponse.AcceptInviteButton) C46463b.m146340d(C7594p.f39097a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                card = (TripsUIInviteLandingSuccessResponse.Card) C46463b.m146338b(C46463b.m146339c(C7596r.f39103a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                impressionAnalytics = (TripsUIInviteLandingSuccessResponse.ImpressionAnalytics) C46463b.m146339c(C7597s.f39106a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                navToolbar = (TripsUIInviteLandingSuccessResponse.NavToolbar) C46463b.m146340d(C7598t.f39109a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                listFromJson = C46463b.m146337a(C46463b.f186407a).fromJson(reader, customScalarAdapters);
            }
        }
        if (acceptInviteButton == null) {
            C46471f.m146418a(reader, "acceptInviteButton");
            throw new KotlinNothingValueException();
        }
        if (impressionAnalytics == null) {
            C46471f.m146418a(reader, "impressionAnalytics");
            throw new KotlinNothingValueException();
        }
        if (navToolbar == null) {
            C46471f.m146418a(reader, "navToolbar");
            throw new KotlinNothingValueException();
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "primary");
            throw new KotlinNothingValueException();
        }
        if (listFromJson != null) {
            return new TripsUIInviteLandingSuccessResponse(acceptInviteButton, card, impressionAnalytics, navToolbar, strFromJson, listFromJson);
        }
        C46471f.m146418a(reader, "secondaries");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUIInviteLandingSuccessResponse value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("acceptInviteButton");
        C46463b.m146340d(C7594p.f39097a, false, 1, null).toJson(writer, customScalarAdapters, value.getAcceptInviteButton());
        writer.mo193593r0("card");
        C46463b.m146338b(C46463b.m146339c(C7596r.f39103a, true)).toJson(writer, customScalarAdapters, value.getCard());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146339c(C7597s.f39106a, true).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
        writer.mo193593r0("navToolbar");
        C46463b.m146340d(C7598t.f39109a, false, 1, null).toJson(writer, customScalarAdapters, value.getNavToolbar());
        writer.mo193593r0("primary");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0("secondaries");
        C46463b.m146337a(interfaceC46460a).toJson(writer, customScalarAdapters, value.m31652f());
    }
}
