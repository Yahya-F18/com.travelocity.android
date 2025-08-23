package p378kc;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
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
import p378kc.DefaultLinkSheetContentFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: DefaultLinkSheetContentFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkc/ky;", "Lma/a;", "Lkc/gy;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lkc/gy;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lkc/gy;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kc.ky */
/* loaded from: classes12.dex */
public final class C39535ky implements InterfaceC46460a<DefaultLinkSheetContentFragment> {

    /* renamed from: a */
    @NotNull
    public static final C39535ky f153450a = new C39535ky();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(DialogElement.JSON_PROPERTY_CLOSE_ACTION, "statsLink", "pageInfo", "switch", "descriptiveLinkForm", "createTagForm", "statusMessage", "shareToBlog", "impressionAnalytics", "customLinkForm");

    /* renamed from: c */
    public static final int f153452c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public DefaultLinkSheetContentFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        DefaultLinkSheetContentFragment.CloseAction closeAction = null;
        DefaultLinkSheetContentFragment.StatsLink statsLink = null;
        DefaultLinkSheetContentFragment.PageInfo pageInfo = null;
        DefaultLinkSheetContentFragment.Switch r44 = null;
        DefaultLinkSheetContentFragment.DescriptiveLinkForm descriptiveLinkForm = null;
        DefaultLinkSheetContentFragment.CreateTagForm createTagForm = null;
        DefaultLinkSheetContentFragment.StatusMessage statusMessage = null;
        DefaultLinkSheetContentFragment.ShareToBlog shareToBlog = null;
        List listFromJson = null;
        DefaultLinkSheetContentFragment.CustomLinkForm customLinkForm = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    closeAction = (DefaultLinkSheetContentFragment.CloseAction) C46463b.m146339c(C39426hy.f152963a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    statsLink = (DefaultLinkSheetContentFragment.StatsLink) C46463b.m146338b(C46463b.m146339c(C39720py.f154248a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    pageInfo = (DefaultLinkSheetContentFragment.PageInfo) C46463b.m146339c(C39646ny.f153934a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    r44 = (DefaultLinkSheetContentFragment.Switch) C46463b.m146338b(C46463b.m146339c(C39794ry.f154576a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    descriptiveLinkForm = (DefaultLinkSheetContentFragment.DescriptiveLinkForm) C46463b.m146339c(C39572ly.f153604a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    createTagForm = (DefaultLinkSheetContentFragment.CreateTagForm) C46463b.m146338b(C46463b.m146339c(C39461iy.f153134a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    statusMessage = (DefaultLinkSheetContentFragment.StatusMessage) C46463b.m146339c(C39757qy.f154418a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    shareToBlog = (DefaultLinkSheetContentFragment.ShareToBlog) C46463b.m146339c(C39683oy.f154134a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C39609my.f153781a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    customLinkForm = (DefaultLinkSheetContentFragment.CustomLinkForm) C46463b.m146338b(C46463b.m146339c(C39498jy.f153317a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (closeAction == null) {
                        C46471f.m146418a(reader, DialogElement.JSON_PROPERTY_CLOSE_ACTION);
                        throw new KotlinNothingValueException();
                    }
                    if (pageInfo == null) {
                        C46471f.m146418a(reader, "pageInfo");
                        throw new KotlinNothingValueException();
                    }
                    if (descriptiveLinkForm == null) {
                        C46471f.m146418a(reader, "descriptiveLinkForm");
                        throw new KotlinNothingValueException();
                    }
                    if (statusMessage == null) {
                        C46471f.m146418a(reader, "statusMessage");
                        throw new KotlinNothingValueException();
                    }
                    if (shareToBlog == null) {
                        C46471f.m146418a(reader, "shareToBlog");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson != null) {
                        return new DefaultLinkSheetContentFragment(closeAction, statsLink, pageInfo, r44, descriptiveLinkForm, createTagForm, statusMessage, shareToBlog, listFromJson, customLinkForm);
                    }
                    C46471f.m146418a(reader, "impressionAnalytics");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull DefaultLinkSheetContentFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(DialogElement.JSON_PROPERTY_CLOSE_ACTION);
        C46463b.m146339c(C39426hy.f152963a, true).toJson(writer, customScalarAdapters, value.getCloseAction());
        writer.mo193593r0("statsLink");
        C46463b.m146338b(C46463b.m146339c(C39720py.f154248a, true)).toJson(writer, customScalarAdapters, value.getStatsLink());
        writer.mo193593r0("pageInfo");
        C46463b.m146339c(C39646ny.f153934a, true).toJson(writer, customScalarAdapters, value.getPageInfo());
        writer.mo193593r0("switch");
        C46463b.m146338b(C46463b.m146339c(C39794ry.f154576a, true)).toJson(writer, customScalarAdapters, value.getSwitch());
        writer.mo193593r0("descriptiveLinkForm");
        C46463b.m146339c(C39572ly.f153604a, true).toJson(writer, customScalarAdapters, value.getDescriptiveLinkForm());
        writer.mo193593r0("createTagForm");
        C46463b.m146338b(C46463b.m146339c(C39461iy.f153134a, true)).toJson(writer, customScalarAdapters, value.getCreateTagForm());
        writer.mo193593r0("statusMessage");
        C46463b.m146339c(C39757qy.f154418a, true).toJson(writer, customScalarAdapters, value.getStatusMessage());
        writer.mo193593r0("shareToBlog");
        C46463b.m146339c(C39683oy.f154134a, true).toJson(writer, customScalarAdapters, value.getShareToBlog());
        writer.mo193593r0("impressionAnalytics");
        C46463b.m146337a(C46463b.m146339c(C39609my.f153781a, true)).toJson(writer, customScalarAdapters, value.m117771e());
        writer.mo193593r0("customLinkForm");
        C46463b.m146338b(C46463b.m146339c(C39498jy.f153317a, true)).toJson(writer, customScalarAdapters, value.getCustomLinkForm());
    }
}
