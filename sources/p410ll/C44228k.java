package p410ll;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46496r0;
import ma.InterfaceC46460a;
import md0.EnumC50101ql;
import md0.EnumC50305rl;
import nd0.C54718u1;
import nd0.C54755v1;
import org.jetbrains.annotations.NotNull;
import p410ll.AppGrowthNavigationFragment;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AppGrowthNavigationFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lll/k;", "Lma/a;", "Lll/j;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lll/j;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lll/j;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ll.k */
/* loaded from: classes13.dex */
public final class C44228k implements InterfaceC46460a<AppGrowthNavigationFragment> {

    /* renamed from: a */
    @NotNull
    public static final C44228k f177344a = new C44228k();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("title", "toolbarIcon", "toolbarStyle", IconElement.JSON_PROPERTY_ICON, Constants.HOTEL_FILTER_ACCESSIBILITY, "clientSideAnalytics");

    /* renamed from: c */
    public static final int f177346c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AppGrowthNavigationFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        EnumC50101ql enumC50101ql = null;
        EnumC50305rl enumC50305rl = null;
        AppGrowthNavigationFragment.Icon icon = null;
        String strFromJson2 = null;
        AppGrowthNavigationFragment.ClientSideAnalytics clientSideAnalytics = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                enumC50101ql = (EnumC50101ql) C46463b.m146338b(C54718u1.f217118a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                enumC50305rl = (EnumC50305rl) C46463b.m146338b(C54755v1.f217155a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                icon = (AppGrowthNavigationFragment.Icon) C46463b.m146338b(C46463b.m146339c(C44240m.f177380a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    return new AppGrowthNavigationFragment(strFromJson, enumC50101ql, enumC50305rl, icon, strFromJson2, clientSideAnalytics);
                }
                clientSideAnalytics = (AppGrowthNavigationFragment.ClientSideAnalytics) C46463b.m146338b(C46463b.m146339c(C44234l.f177362a, true)).fromJson(reader, customScalarAdapters);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AppGrowthNavigationFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("title");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("toolbarIcon");
        C46463b.m146338b(C54718u1.f217118a).toJson(writer, customScalarAdapters, value.getToolbarIcon());
        writer.mo193593r0("toolbarStyle");
        C46463b.m146338b(C54755v1.f217155a).toJson(writer, customScalarAdapters, value.getToolbarStyle());
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146338b(C46463b.m146339c(C44240m.f177380a, true)).toJson(writer, customScalarAdapters, value.getIcon());
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        c46496r0.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("clientSideAnalytics");
        C46463b.m146338b(C46463b.m146339c(C44234l.f177362a, true)).toJson(writer, customScalarAdapters, value.getClientSideAnalytics());
    }
}
