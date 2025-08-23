package tw;

import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import nd0.C54004an;
import nd0.C54024b6;
import nd0.C54041bn;
import nd0.C54223gm;
import nd0.C54228gr;
import nd0.C54440mj;
import nd0.C54591qm;
import org.jetbrains.annotations.NotNull;
import p604sw.AndroidOneKeyLoyaltyBannerQuery;
import qa.InterfaceC62145g;

/* compiled from: AndroidOneKeyLoyaltyBannerQuery_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Ltw/h;", "", "<init>", "()V", "Lqa/g;", "writer", "Lsw/a;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Lsw/a;Lma/c0;Z)V", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: tw.h */
/* loaded from: classes15.dex */
public final class C74289h {

    /* renamed from: a */
    @NotNull
    public static final C74289h f300155a = new C74289h();

    /* renamed from: a */
    public final void m234063a(@NotNull InterfaceC62145g writer, @NotNull AndroidOneKeyLoyaltyBannerQuery value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        if (value.m218539i() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("useLoyaltyCurrency");
            C46463b.m146341e(C46463b.f186418l).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m218539i());
        }
        writer.mo193593r0("pageLocation");
        C54041bn.f216429a.toJson(writer, customScalarAdapters, value.getPageLocation());
        writer.mo193593r0(CarConstants.KEY_LINE_OF_BUSINESS);
        C54440mj c54440mj = C54440mj.f216839a;
        c54440mj.toJson(writer, customScalarAdapters, value.getLineOfBusiness());
        if (value.m218535e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("packageType");
            C46463b.m146341e(C46463b.m146338b(C54591qm.f216991a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m218535e());
        }
        if (value.m218533c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("oneKeyCashLoginCardData");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54223gm.f216616a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m218533c());
        }
        if (value.m218538h() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("searchContext");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54228gr.f216621a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m218538h());
        }
        if (value.m218537g() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("pageLocationContext");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54004an.f216391a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m218537g());
        }
        if (value.m218534d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("packageLOB");
            C46463b.m146341e(C46463b.m146338b(c54440mj)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m218534d());
        }
    }
}
