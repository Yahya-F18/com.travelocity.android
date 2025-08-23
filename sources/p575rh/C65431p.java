package p575rh;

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
import org.jetbrains.annotations.NotNull;
import p539qh.LoyaltySaveYourWayBannerCardMutation;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: LoyaltySaveYourWayBannerCardMutation_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lrh/p;", "Lma/a;", "Lqh/b$e;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lqh/b$e;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lqh/b$e;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rh.p */
/* loaded from: classes13.dex */
public final class C65431p implements InterfaceC46460a<LoyaltySaveYourWayBannerCardMutation.LoyaltySaveYourWayBannerCardMutation> {

    /* renamed from: a */
    @NotNull
    public static final C65431p f262254a = new C65431p();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("financialAdjustmentId", "success", "uiSignals", "egdsToast", "errorBanner");

    /* renamed from: c */
    public static final int f262256c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public LoyaltySaveYourWayBannerCardMutation.LoyaltySaveYourWayBannerCardMutation fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Boolean bool;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        String strFromJson = null;
        List listFromJson = null;
        LoyaltySaveYourWayBannerCardMutation.EgdsToast egdsToast = null;
        LoyaltySaveYourWayBannerCardMutation.ErrorBanner errorBanner = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                bool = boolFromJson;
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                bool = boolFromJson;
                listFromJson = C46463b.m146337a(C46463b.m146340d(C65434s.f262263a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                bool = boolFromJson;
                egdsToast = (LoyaltySaveYourWayBannerCardMutation.EgdsToast) C46463b.m146338b(C46463b.m146339c(C65429n.f262248a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                bool = boolFromJson;
                errorBanner = (LoyaltySaveYourWayBannerCardMutation.ErrorBanner) C46463b.m146338b(C46463b.m146339c(C65430o.f262251a, true)).fromJson(reader, customScalarAdapters);
            }
            boolFromJson = bool;
        }
        Boolean bool2 = boolFromJson;
        if (bool2 == null) {
            C46471f.m146418a(reader, "success");
            throw new KotlinNothingValueException();
        }
        boolean zBooleanValue = bool2.booleanValue();
        if (listFromJson != null) {
            return new LoyaltySaveYourWayBannerCardMutation.LoyaltySaveYourWayBannerCardMutation(strFromJson, zBooleanValue, listFromJson, egdsToast, errorBanner);
        }
        C46471f.m146418a(reader, "uiSignals");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull LoyaltySaveYourWayBannerCardMutation.LoyaltySaveYourWayBannerCardMutation value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("financialAdjustmentId");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getFinancialAdjustmentId());
        writer.mo193593r0("success");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getSuccess()));
        writer.mo193593r0("uiSignals");
        C46463b.m146337a(C46463b.m146340d(C65434s.f262263a, false, 1, null)).toJson(writer, customScalarAdapters, value.m194368e());
        writer.mo193593r0("egdsToast");
        C46463b.m146338b(C46463b.m146339c(C65429n.f262248a, true)).toJson(writer, customScalarAdapters, value.getEgdsToast());
        writer.mo193593r0("errorBanner");
        C46463b.m146338b(C46463b.m146339c(C65430o.f262251a, true)).toJson(writer, customScalarAdapters, value.getErrorBanner());
    }
}
