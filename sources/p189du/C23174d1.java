package p189du;

import com.expedia.bookings.utils.Constants;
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
import p189du.IncentivesActionLinkFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: IncentivesActionLinkFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ldu/d1;", "Lma/a;", "Ldu/z0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ldu/z0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ldu/z0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: du.d1 */
/* loaded from: classes14.dex */
public final class C23174d1 implements InterfaceC46460a<IncentivesActionLinkFragment> {

    /* renamed from: a */
    @NotNull
    public static final C23174d1 f80793a = new C23174d1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("resource", Constants.HOTEL_FILTER_ACCESSIBILITY, "impressionAnalytics", "clickAnalytics", "button", "presentedAnalytics", "selectedAnalytics");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public IncentivesActionLinkFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        IncentivesActionLinkFragment.Resource resource = null;
        String strFromJson = null;
        IncentivesActionLinkFragment.ImpressionAnalytics impressionAnalytics = null;
        IncentivesActionLinkFragment.ClickAnalytics clickAnalytics = null;
        IncentivesActionLinkFragment.Button button = null;
        IncentivesActionLinkFragment.PresentedAnalytics presentedAnalytics = null;
        IncentivesActionLinkFragment.SelectedAnalytics selectedAnalytics = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    resource = (IncentivesActionLinkFragment.Resource) C46463b.m146340d(C23182f1.f80820a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    impressionAnalytics = (IncentivesActionLinkFragment.ImpressionAnalytics) C46463b.m146339c(C23170c1.f80785a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    clickAnalytics = (IncentivesActionLinkFragment.ClickAnalytics) C46463b.m146339c(C23166b1.f80761a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    button = (IncentivesActionLinkFragment.Button) C46463b.m146338b(C46463b.m146339c(C23162a1.f80753a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    presentedAnalytics = (IncentivesActionLinkFragment.PresentedAnalytics) C46463b.m146338b(C46463b.m146339c(C23178e1.f80812a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    selectedAnalytics = (IncentivesActionLinkFragment.SelectedAnalytics) C46463b.m146338b(C46463b.m146339c(C23186g1.f80828a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (resource == null) {
                        C46471f.m146418a(reader, "resource");
                        throw new KotlinNothingValueException();
                    }
                    if (impressionAnalytics == null) {
                        C46471f.m146418a(reader, "impressionAnalytics");
                        throw new KotlinNothingValueException();
                    }
                    if (clickAnalytics != null) {
                        return new IncentivesActionLinkFragment(resource, strFromJson, impressionAnalytics, clickAnalytics, button, presentedAnalytics, selectedAnalytics);
                    }
                    C46471f.m146418a(reader, "clickAnalytics");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull IncentivesActionLinkFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("resource");
        C46463b.m146340d(C23182f1.f80820a, false, 1, null).toJson(writer, customScalarAdapters, value.getResource());
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146339c(C23170c1.f80785a, true).toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
        writer.mo193593r0("clickAnalytics");
        C46463b.m146339c(C23166b1.f80761a, true).toJson(writer, customScalarAdapters, value.getClickAnalytics());
        writer.mo193593r0("button");
        C46463b.m146338b(C46463b.m146339c(C23162a1.f80753a, true)).toJson(writer, customScalarAdapters, value.getButton());
        writer.mo193593r0("presentedAnalytics");
        C46463b.m146338b(C46463b.m146339c(C23178e1.f80812a, true)).toJson(writer, customScalarAdapters, value.getPresentedAnalytics());
        writer.mo193593r0("selectedAnalytics");
        C46463b.m146338b(C46463b.m146339c(C23186g1.f80828a, true)).toJson(writer, customScalarAdapters, value.getSelectedAnalytics());
    }
}
