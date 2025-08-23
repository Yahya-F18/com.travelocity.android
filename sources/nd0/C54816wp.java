package nd0;

import com.expedia.bookings.utils.Constants;
import com.expedia.bookings.utils.ShoppingDeeplinkValues;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import md0.PropertyMarketingInfoInput;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PropertyMarketingInfoInput_InputAdapter.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lnd0/wp;", "Lma/a;", "Lmd0/q13;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lmd0/q13;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lmd0/q13;)V", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nd0.wp */
/* loaded from: classes17.dex */
public final class C54816wp implements InterfaceC46460a<PropertyMarketingInfoInput> {

    /* renamed from: a */
    @NotNull
    public static final C54816wp f217216a = new C54816wp();

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PropertyMarketingInfoInput fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        throw new IllegalStateException("Input type used in output position");
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyMarketingInfoInput value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        if (value.m155935a() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("affcid");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m155935a());
        }
        if (value.m155936b() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("afflid");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m155936b());
        }
        if (value.m155937c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("afmcid");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m155937c());
        }
        if (value.m155938d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("brandcid");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m155938d());
        }
        if (value.m155939e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("emlcid");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m155939e());
        }
        if (value.m155940f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("emldtl");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m155940f());
        }
        if (value.m155941g() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("gclid");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m155941g());
        }
        if (value.m155942h() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("icmcid");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m155942h());
        }
        if (value.m155943i() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("icmdtl");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m155943i());
        }
        if (value.m155944j() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("k_user_id");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m155944j());
        }
        if (value.m155945k() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("kword");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m155945k());
        }
        if (value.m155946l() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("lnkloc");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m155946l());
        }
        if (value.m155947m() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("marketingChannels");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54853xp.f217253a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m155947m());
        }
        if (value.m155948n() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("marketingPrices");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54853xp.f217253a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m155948n());
        }
        if (value.m155949o() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(ShoppingDeeplinkValues.PARAMS_MCTC);
            C46463b.m146341e(C46463b.f186417k).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m155949o());
        }
        if (value.m155950p() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(Constants.AFFILIATE_MDPCID_PARAM);
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m155950p());
        }
        if (value.m155951q() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("mdpdtl");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m155951q());
        }
        if (value.m155952r() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("olacid");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m155952r());
        }
        if (value.m155953s() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("oladtl");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m155953s());
        }
        if (value.m155954t() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("semcid");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m155954t());
        }
        if (value.m155955u() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("semdtl");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m155955u());
        }
        if (value.m155956v() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("seocid");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m155956v());
        }
    }
}
