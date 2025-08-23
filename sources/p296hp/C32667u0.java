package p296hp;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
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
import md0.cl0;
import md0.s11;
import nd0.C54430m9;
import nd0.C54914zc;
import org.jetbrains.annotations.NotNull;
import p296hp.FlightsDetailDialogTriggerTypeFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: FlightsDetailDialogTriggerTypeFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lhp/u0;", "Lma/a;", "Lhp/q0$c;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lhp/q0$c;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lhp/q0$c;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "flights_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hp.u0 */
/* loaded from: classes14.dex */
public final class C32667u0 implements InterfaceC46460a<FlightsDetailDialogTriggerTypeFragment.OnFlightsExperienceActionButton> {

    /* renamed from: a */
    @NotNull
    public static final C32667u0 f122802a = new C32667u0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(Constants.HOTEL_FILTER_ACCESSIBILITY, "analytics", "clientAction", "primary", "style", OTUXParamsKeys.OT_UX_WIDTH);

    /* renamed from: c */
    public static final int f122804c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public FlightsDetailDialogTriggerTypeFragment.OnFlightsExperienceActionButton fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        FlightsDetailDialogTriggerTypeFragment.Analytics analytics = null;
        FlightsDetailDialogTriggerTypeFragment.ClientAction clientAction = null;
        String strFromJson2 = null;
        cl0 cl0VarFromJson = null;
        s11 s11Var = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                analytics = (FlightsDetailDialogTriggerTypeFragment.Analytics) C46463b.m146338b(C46463b.m146339c(C32652r0.f122748a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                clientAction = (FlightsDetailDialogTriggerTypeFragment.ClientAction) C46463b.m146339c(C32657s0.f122771a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                cl0VarFromJson = C54430m9.f216829a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                s11Var = (s11) C46463b.m146338b(C54914zc.f217314a).fromJson(reader, customScalarAdapters);
            }
        }
        if (clientAction == null) {
            C46471f.m146418a(reader, "clientAction");
            throw new KotlinNothingValueException();
        }
        if (cl0VarFromJson != null) {
            return new FlightsDetailDialogTriggerTypeFragment.OnFlightsExperienceActionButton(strFromJson, analytics, clientAction, strFromJson2, cl0VarFromJson, s11Var);
        }
        C46471f.m146418a(reader, "style");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull FlightsDetailDialogTriggerTypeFragment.OnFlightsExperienceActionButton value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("analytics");
        C46463b.m146338b(C46463b.m146339c(C32652r0.f122748a, true)).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("clientAction");
        C46463b.m146339c(C32657s0.f122771a, true).toJson(writer, customScalarAdapters, value.getClientAction());
        writer.mo193593r0("primary");
        c46496r0.toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0("style");
        C54430m9.f216829a.toJson(writer, customScalarAdapters, value.getStyle());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_WIDTH);
        C46463b.m146338b(C54914zc.f217314a).toJson(writer, customScalarAdapters, value.getWidth());
    }
}
