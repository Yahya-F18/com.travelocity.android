package p813zj;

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
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p813zj.LoyaltyDialogWithTrigger;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: LoyaltyDialogWithTriggerImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lzj/l2;", "Lma/a;", "Lzj/e2$g;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lzj/e2$g;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lzj/e2$g;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zj.l2 */
/* loaded from: classes13.dex */
public final class C87664l2 implements InterfaceC46460a<LoyaltyDialogWithTrigger.DialogBody> {

    /* renamed from: a */
    @NotNull
    public static final C87664l2 f362976a = new C87664l2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("additionalLink", OTUXParamsKeys.OT_UX_CLOSE_BUTTON, "dismissDialogButton", "dialogImpressionAnalytics", "sections", "closeAnalytics", "themeProvider");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public LoyaltyDialogWithTrigger.DialogBody fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        LoyaltyDialogWithTrigger.AdditionalLink additionalLink = null;
        LoyaltyDialogWithTrigger.CloseButton closeButton = null;
        LoyaltyDialogWithTrigger.DismissDialogButton dismissDialogButton = null;
        LoyaltyDialogWithTrigger.DialogImpressionAnalytics dialogImpressionAnalytics = null;
        List listFromJson = null;
        LoyaltyDialogWithTrigger.CloseAnalytics closeAnalytics = null;
        LoyaltyDialogWithTrigger.ThemeProvider1 themeProvider1 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    additionalLink = (LoyaltyDialogWithTrigger.AdditionalLink) C46463b.m146338b(C46463b.m146340d(C87589g2.f362742a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    closeButton = (LoyaltyDialogWithTrigger.CloseButton) C46463b.m146338b(C46463b.m146339c(C87634j2.f362901a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    dismissDialogButton = (LoyaltyDialogWithTrigger.DismissDialogButton) C46463b.m146338b(C46463b.m146339c(C87724p2.f363229a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    dialogImpressionAnalytics = (LoyaltyDialogWithTrigger.DialogImpressionAnalytics) C46463b.m146338b(C46463b.m146339c(C87709o2.f363175a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    listFromJson = C46463b.m146337a(C46463b.m146340d(C87799u2.f363470a, false, 1, null)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    closeAnalytics = (LoyaltyDialogWithTrigger.CloseAnalytics) C46463b.m146338b(C46463b.m146339c(C87619i2.f362856a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    themeProvider1 = (LoyaltyDialogWithTrigger.ThemeProvider1) C46463b.m146338b(C46463b.m146339c(C87814v2.f363515a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (listFromJson != null) {
                        return new LoyaltyDialogWithTrigger.DialogBody(additionalLink, closeButton, dismissDialogButton, dialogImpressionAnalytics, listFromJson, closeAnalytics, themeProvider1);
                    }
                    C46471f.m146418a(reader, "sections");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull LoyaltyDialogWithTrigger.DialogBody value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("additionalLink");
        C46463b.m146338b(C46463b.m146340d(C87589g2.f362742a, false, 1, null)).toJson(writer, customScalarAdapters, value.getAdditionalLink());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_CLOSE_BUTTON);
        C46463b.m146338b(C46463b.m146339c(C87634j2.f362901a, true)).toJson(writer, customScalarAdapters, value.getCloseButton());
        writer.mo193593r0("dismissDialogButton");
        C46463b.m146338b(C46463b.m146339c(C87724p2.f363229a, true)).toJson(writer, customScalarAdapters, value.getDismissDialogButton());
        writer.mo193593r0("dialogImpressionAnalytics");
        C46463b.m146338b(C46463b.m146339c(C87709o2.f363175a, true)).toJson(writer, customScalarAdapters, value.getDialogImpressionAnalytics());
        writer.mo193593r0("sections");
        C46463b.m146337a(C46463b.m146340d(C87799u2.f363470a, false, 1, null)).toJson(writer, customScalarAdapters, value.m275141f());
        writer.mo193593r0("closeAnalytics");
        C46463b.m146338b(C46463b.m146339c(C87619i2.f362856a, true)).toJson(writer, customScalarAdapters, value.getCloseAnalytics());
        writer.mo193593r0("themeProvider");
        C46463b.m146338b(C46463b.m146339c(C87814v2.f363515a, true)).toJson(writer, customScalarAdapters, value.getThemeProvider());
    }
}
