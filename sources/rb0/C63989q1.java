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
import rb0.ManageExternalItemsForwardEmailAction;

/* compiled from: ManageExternalItemsForwardEmailActionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lrb0/q1;", "Lma/a;", "Lrb0/j1;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lrb0/j1;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lrb0/j1;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rb0.q1 */
/* loaded from: classes16.dex */
public final class C63989q1 implements InterfaceC46460a<ManageExternalItemsForwardEmailAction> {

    /* renamed from: a */
    @NotNull
    public static final C63989q1 f255189a = new C63989q1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("analytics", "toolbarWrapper", "primary", "badge", "card", "copyEmailButton", "toast");

    /* renamed from: c */
    public static final int f255191c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ManageExternalItemsForwardEmailAction fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        ManageExternalItemsForwardEmailAction.Analytics analytics = null;
        ManageExternalItemsForwardEmailAction.ToolbarWrapper toolbarWrapper = null;
        String strFromJson = null;
        ManageExternalItemsForwardEmailAction.Badge badge = null;
        ManageExternalItemsForwardEmailAction.Card card = null;
        ManageExternalItemsForwardEmailAction.CopyEmailButton copyEmailButton = null;
        ManageExternalItemsForwardEmailAction.Toast toast = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    analytics = (ManageExternalItemsForwardEmailAction.Analytics) C46463b.m146339c(C63973m1.f255131a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    toolbarWrapper = (ManageExternalItemsForwardEmailAction.ToolbarWrapper) C46463b.m146339c(C63997s1.f255219a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    badge = (ManageExternalItemsForwardEmailAction.Badge) C46463b.m146338b(C46463b.m146339c(C63977n1.f255143a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    card = (ManageExternalItemsForwardEmailAction.Card) C46463b.m146339c(C63981o1.f255154a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    copyEmailButton = (ManageExternalItemsForwardEmailAction.CopyEmailButton) C46463b.m146339c(C63985p1.f255168a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    toast = (ManageExternalItemsForwardEmailAction.Toast) C46463b.m146339c(C63993r1.f255201a, true).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (analytics == null) {
                        C46471f.m146418a(reader, "analytics");
                        throw new KotlinNothingValueException();
                    }
                    if (toolbarWrapper == null) {
                        C46471f.m146418a(reader, "toolbarWrapper");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "primary");
                        throw new KotlinNothingValueException();
                    }
                    if (card == null) {
                        C46471f.m146418a(reader, "card");
                        throw new KotlinNothingValueException();
                    }
                    if (copyEmailButton == null) {
                        C46471f.m146418a(reader, "copyEmailButton");
                        throw new KotlinNothingValueException();
                    }
                    if (toast != null) {
                        return new ManageExternalItemsForwardEmailAction(analytics, toolbarWrapper, strFromJson, badge, card, copyEmailButton, toast);
                    }
                    C46471f.m146418a(reader, "toast");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ManageExternalItemsForwardEmailAction value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("analytics");
        C46463b.m146339c(C63973m1.f255131a, true).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("toolbarWrapper");
        C46463b.m146339c(C63997s1.f255219a, true).toJson(writer, customScalarAdapters, value.getToolbarWrapper());
        writer.mo193593r0("primary");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0("badge");
        C46463b.m146338b(C46463b.m146339c(C63977n1.f255143a, true)).toJson(writer, customScalarAdapters, value.getBadge());
        writer.mo193593r0("card");
        C46463b.m146339c(C63981o1.f255154a, true).toJson(writer, customScalarAdapters, value.getCard());
        writer.mo193593r0("copyEmailButton");
        C46463b.m146339c(C63985p1.f255168a, true).toJson(writer, customScalarAdapters, value.getCopyEmailButton());
        writer.mo193593r0("toast");
        C46463b.m146339c(C63993r1.f255201a, true).toJson(writer, customScalarAdapters, value.getToast());
    }
}
