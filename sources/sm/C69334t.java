package sm;

import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import nd0.C54024b6;
import nd0.C54272hy;
import nd0.C54714ty;
import nd0.C54788vy;
import org.jetbrains.annotations.NotNull;
import p580rm.UniversalProfileDeleteVerifiedPhoneNumberMutation;
import qa.InterfaceC62145g;

/* compiled from: UniversalProfileDeleteVerifiedPhoneNumberMutation_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lsm/t;", "", "<init>", "()V", "Lqa/g;", "writer", "Lrm/e;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Lrm/e;Lma/c0;Z)V", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sm.t */
/* loaded from: classes14.dex */
public final class C69334t {

    /* renamed from: a */
    @NotNull
    public static final C69334t f277834a = new C69334t();

    /* renamed from: a */
    public final void m216568a(@NotNull InterfaceC62145g writer, @NotNull UniversalProfileDeleteVerifiedPhoneNumberMutation value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        writer.mo193593r0(ReqResponseLog.KEY_REQUEST);
        C46463b.m146340d(C54788vy.f217188a, false, 1, null).toJson(writer, customScalarAdapters, value.getRequest());
        writer.mo193593r0("universalProfileContext");
        C46463b.m146340d(C54714ty.f217114a, false, 1, null).toJson(writer, customScalarAdapters, value.getUniversalProfileContext());
        if (value.m205962c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("universalProfileClientInfo");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54272hy.f216666a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m205962c());
        }
    }
}
