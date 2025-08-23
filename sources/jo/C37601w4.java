package jo;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
import java.io.IOException;
import java.util.List;
import jo.DiscoveryFooterSection;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: DiscoveryFooterSectionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ljo/w4;", "Lma/a;", "Ljo/t4;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ljo/t4;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ljo/t4;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: jo.w4 */
/* loaded from: classes14.dex */
public final class C37601w4 implements InterfaceC46460a<DiscoveryFooterSection> {

    /* renamed from: a */
    @NotNull
    public static final C37601w4 f144295a = new C37601w4();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("action", "disclaimerText", NotificationMessage.NOTIF_KEY_SUB_TITLE, "title");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public DiscoveryFooterSection fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        DiscoveryFooterSection.Action action = null;
        DiscoveryFooterSection.DisclaimerText disclaimerText = null;
        DiscoveryFooterSection.Subtitle subtitle = null;
        DiscoveryFooterSection.Title title = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                action = (DiscoveryFooterSection.Action) C46463b.m146338b(C46463b.m146339c(C37579u4.f144234a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                disclaimerText = (DiscoveryFooterSection.DisclaimerText) C46463b.m146338b(C46463b.m146339c(C37590v4.f144269a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                subtitle = (DiscoveryFooterSection.Subtitle) C46463b.m146338b(C46463b.m146339c(C37623y4.f144382a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    return new DiscoveryFooterSection(action, disclaimerText, subtitle, title);
                }
                title = (DiscoveryFooterSection.Title) C46463b.m146338b(C46463b.m146339c(C37634z4.f144428a, true)).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull DiscoveryFooterSection value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("action");
        C46463b.m146338b(C46463b.m146339c(C37579u4.f144234a, true)).toJson(writer, customScalarAdapters, value.getAction());
        writer.mo193593r0("disclaimerText");
        C46463b.m146338b(C46463b.m146339c(C37590v4.f144269a, true)).toJson(writer, customScalarAdapters, value.getDisclaimerText());
        writer.mo193593r0(NotificationMessage.NOTIF_KEY_SUB_TITLE);
        C46463b.m146338b(C46463b.m146339c(C37623y4.f144382a, true)).toJson(writer, customScalarAdapters, value.getSubtitle());
        writer.mo193593r0("title");
        C46463b.m146338b(C46463b.m146339c(C37634z4.f144428a, true)).toJson(writer, customScalarAdapters, value.getTitle());
    }
}
