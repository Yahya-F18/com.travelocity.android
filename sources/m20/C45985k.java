package m20;

import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import l20.SocialShareActionQuery;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import nd0.C54010at;
import nd0.C54024b6;
import nd0.C54440mj;
import nd0.C54744ur;
import nd0.C54781vr;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: SocialShareActionQuery_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lm20/k;", "", "<init>", "()V", "Lqa/g;", "writer", "Ll20/a;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Ll20/a;Lma/c0;Z)V", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: m20.k */
/* loaded from: classes15.dex */
public final class C45985k {

    /* renamed from: a */
    @NotNull
    public static final C45985k f184859a = new C45985k();

    /* renamed from: a */
    public final void m144865a(@NotNull InterfaceC62145g writer, @NotNull SocialShareActionQuery value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0(CarConstants.KEY_LINE_OF_BUSINESS);
        C54440mj.f216839a.toJson(writer, customScalarAdapters, value.getLineOfBusiness());
        writer.mo193593r0("destinationContext");
        C46463b.m146340d(C54744ur.f217144a, false, 1, null).toJson(writer, customScalarAdapters, value.getDestinationContext());
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        writer.mo193593r0("strategy");
        C54010at.f216397a.toJson(writer, customScalarAdapters, value.getStrategy());
        if (value.m134913d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("optionalPageId");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m134913d());
        }
        if (value.m134914e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("referrerUrl");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m134914e());
        }
        if (value.m134915f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("shareType");
            C46463b.m146341e(C46463b.m146338b(C54781vr.f217181a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m134915f());
        }
    }
}
