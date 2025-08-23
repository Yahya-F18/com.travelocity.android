package rb0;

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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import rb0.ManageExternalItemsEntryPointOnboardingAction;

/* compiled from: ManageExternalItemsEntryPointOnboardingActionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lrb0/h1;", "Lma/a;", "Lrb0/c1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lrb0/c1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lrb0/c1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rb0.h1 */
/* loaded from: classes16.dex */
public final class C63953h1 implements InterfaceC46460a<ManageExternalItemsEntryPointOnboardingAction> {

    /* renamed from: a */
    @NotNull
    public static final C63953h1 f255042a = new C63953h1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("analytics", "illustrations", "learnMoreButton", "linkEmailButton", "primary", "secondaries", "toolbar");

    /* renamed from: c */
    public static final int f255044c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ManageExternalItemsEntryPointOnboardingAction fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        ManageExternalItemsEntryPointOnboardingAction.Analytics analytics = null;
        List listFromJson = null;
        ManageExternalItemsEntryPointOnboardingAction.LearnMoreButton learnMoreButton = null;
        ManageExternalItemsEntryPointOnboardingAction.LinkEmailButton linkEmailButton = null;
        String strFromJson = null;
        List listFromJson2 = null;
        ManageExternalItemsEntryPointOnboardingAction.Toolbar toolbar = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    analytics = (ManageExternalItemsEntryPointOnboardingAction.Analytics) C46463b.m146339c(C63937d1.f254994a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C63941e1.f255006a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    learnMoreButton = (ManageExternalItemsEntryPointOnboardingAction.LearnMoreButton) C46463b.m146339c(C63945f1.f255018a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    linkEmailButton = (ManageExternalItemsEntryPointOnboardingAction.LinkEmailButton) C46463b.m146339c(C63949g1.f255031a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    listFromJson2 = C46463b.m146337a(C46463b.f186407a).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    toolbar = (ManageExternalItemsEntryPointOnboardingAction.Toolbar) C46463b.m146339c(C63957i1.f255054a, true).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (analytics == null) {
                        C46471f.m146418a(reader, "analytics");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "illustrations");
                        throw new KotlinNothingValueException();
                    }
                    if (learnMoreButton == null) {
                        C46471f.m146418a(reader, "learnMoreButton");
                        throw new KotlinNothingValueException();
                    }
                    if (linkEmailButton == null) {
                        C46471f.m146418a(reader, "linkEmailButton");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "primary");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson2 == null) {
                        C46471f.m146418a(reader, "secondaries");
                        throw new KotlinNothingValueException();
                    }
                    if (toolbar != null) {
                        return new ManageExternalItemsEntryPointOnboardingAction(analytics, listFromJson, learnMoreButton, linkEmailButton, strFromJson, listFromJson2, toolbar);
                    }
                    C46471f.m146418a(reader, "toolbar");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ManageExternalItemsEntryPointOnboardingAction value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("analytics");
        C46463b.m146339c(C63937d1.f254994a, true).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("illustrations");
        C46463b.m146337a(C46463b.m146339c(C63941e1.f255006a, true)).toJson(writer, customScalarAdapters, value.m198831b());
        writer.mo193593r0("learnMoreButton");
        C46463b.m146339c(C63945f1.f255018a, true).toJson(writer, customScalarAdapters, value.getLearnMoreButton());
        writer.mo193593r0("linkEmailButton");
        C46463b.m146339c(C63949g1.f255031a, true).toJson(writer, customScalarAdapters, value.getLinkEmailButton());
        writer.mo193593r0("primary");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0("secondaries");
        C46463b.m146337a(interfaceC46460a).toJson(writer, customScalarAdapters, value.m198835f());
        writer.mo193593r0("toolbar");
        C46463b.m146339c(C63957i1.f255054a, true).toJson(writer, customScalarAdapters, value.getToolbar());
    }
}
