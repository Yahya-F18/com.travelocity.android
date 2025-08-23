package p575rh;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import nd0.C54024b6;
import org.jetbrains.annotations.NotNull;
import p539qh.LoyaltySaveYourWayBannerCardMutation;
import qa.InterfaceC62145g;

/* compiled from: LoyaltySaveYourWayBannerCardMutation_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lrh/t;", "", "<init>", "()V", "Lqa/g;", "writer", "Lqh/b;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Lqh/b;Lma/c0;Z)V", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rh.t */
/* loaded from: classes13.dex */
public final class C65435t {

    /* renamed from: a */
    @NotNull
    public static final C65435t f262266a = new C65435t();

    /* renamed from: a */
    public final void m204703a(@NotNull InterfaceC62145g writer, @NotNull LoyaltySaveYourWayBannerCardMutation value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        writer.mo193593r0("checkoutSessionId");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getCheckoutSessionId());
        writer.mo193593r0("financialAdjustmentId");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getFinancialAdjustmentId());
        writer.mo193593r0("isSaveYourWayApplied");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getIsSaveYourWayApplied()));
    }
}
