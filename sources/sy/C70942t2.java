package sy;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.notifications.NotificationMessage;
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
import sy.EgdsExpandoCardFragment;

/* compiled from: EgdsExpandoCardFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lsy/t2;", "Lma/a;", "Lsy/r2;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lsy/r2;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lsy/r2;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.t2 */
/* loaded from: classes15.dex */
public final class C70942t2 implements InterfaceC46460a<EgdsExpandoCardFragment> {

    /* renamed from: a */
    @NotNull
    public static final C70942t2 f284437a = new C70942t2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("collapseAnalytics", "collapsedLabel", "expandAnalytics", "expanded", "expandedLabel", NotificationMessage.NOTIF_KEY_SUB_TITLE);

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public EgdsExpandoCardFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        EgdsExpandoCardFragment.CollapseAnalytics collapseAnalytics = null;
        String strFromJson = null;
        EgdsExpandoCardFragment.ExpandAnalytics expandAnalytics = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                collapseAnalytics = (EgdsExpandoCardFragment.CollapseAnalytics) C46463b.m146338b(C46463b.m146339c(C70905s2.f284309a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                expandAnalytics = (EgdsExpandoCardFragment.ExpandAnalytics) C46463b.m146338b(C46463b.m146339c(C70979u2.f284556a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "collapsedLabel");
            throw new KotlinNothingValueException();
        }
        if (boolFromJson == null) {
            C46471f.m146418a(reader, "expanded");
            throw new KotlinNothingValueException();
        }
        boolean zBooleanValue = boolFromJson.booleanValue();
        if (strFromJson2 != null) {
            return new EgdsExpandoCardFragment(collapseAnalytics, strFromJson, expandAnalytics, zBooleanValue, strFromJson2, strFromJson3);
        }
        C46471f.m146418a(reader, "expandedLabel");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull EgdsExpandoCardFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("collapseAnalytics");
        C46463b.m146338b(C46463b.m146339c(C70905s2.f284309a, true)).toJson(writer, customScalarAdapters, value.getCollapseAnalytics());
        writer.mo193593r0("collapsedLabel");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getCollapsedLabel());
        writer.mo193593r0("expandAnalytics");
        C46463b.m146338b(C46463b.m146339c(C70979u2.f284556a, true)).toJson(writer, customScalarAdapters, value.getExpandAnalytics());
        writer.mo193593r0("expanded");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getExpanded()));
        writer.mo193593r0("expandedLabel");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getExpandedLabel());
        writer.mo193593r0(NotificationMessage.NOTIF_KEY_SUB_TITLE);
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getSubtitle());
    }
}
