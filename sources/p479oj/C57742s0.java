package p479oj;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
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
import p479oj.LoyaltyPopoverDialogFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: LoyaltyPopoverDialogFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Loj/s0;", "Lma/a;", "Loj/n0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Loj/n0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Loj/n0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "loyalty_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: oj.s0 */
/* loaded from: classes13.dex */
public final class C57742s0 implements InterfaceC46460a<LoyaltyPopoverDialogFragment> {

    /* renamed from: a */
    @NotNull
    public static final C57742s0 f229554a = new C57742s0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "heading", "contents", OTUXParamsKeys.OT_UX_CLOSE_BUTTON, "closeAnalytics", "impressionAnalytics");

    /* renamed from: c */
    public static final int f229556c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public LoyaltyPopoverDialogFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        List list = null;
        LoyaltyPopoverDialogFragment.CloseButton closeButton = null;
        LoyaltyPopoverDialogFragment.CloseAnalytics closeAnalytics = null;
        LoyaltyPopoverDialogFragment.ImpressionAnalytics impressionAnalytics = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C57726q0.f229502a, true))).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                closeButton = (LoyaltyPopoverDialogFragment.CloseButton) C46463b.m146338b(C46463b.m146339c(C57718p0.f229469a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                closeAnalytics = (LoyaltyPopoverDialogFragment.CloseAnalytics) C46463b.m146338b(C46463b.m146340d(C57710o0.f229438a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                impressionAnalytics = (LoyaltyPopoverDialogFragment.ImpressionAnalytics) C46463b.m146338b(C46463b.m146340d(C57734r0.f229530a, false, 1, null)).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }
        if (strFromJson2 != null) {
            return new LoyaltyPopoverDialogFragment(strFromJson, strFromJson2, list, closeButton, closeAnalytics, impressionAnalytics);
        }
        C46471f.m146418a(reader, "heading");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull LoyaltyPopoverDialogFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("heading");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("contents");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C57726q0.f229502a, true))).toJson(writer, customScalarAdapters, value.m180425c());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_CLOSE_BUTTON);
        C46463b.m146338b(C46463b.m146339c(C57718p0.f229469a, true)).toJson(writer, customScalarAdapters, value.getCloseButton());
        writer.mo193593r0("closeAnalytics");
        C46463b.m146338b(C46463b.m146340d(C57710o0.f229438a, false, 1, null)).toJson(writer, customScalarAdapters, value.getCloseAnalytics());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146338b(C46463b.m146340d(C57734r0.f229530a, false, 1, null)).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
    }
}
