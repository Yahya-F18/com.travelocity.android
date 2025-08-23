package rb0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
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
import rb0.ManageExternalItemsEntryPointLinkEmailAction;

/* compiled from: ManageExternalItemsEntryPointLinkEmailActionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lrb0/t0;", "Lma/a;", "Lrb0/q0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lrb0/q0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lrb0/q0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: rb0.t0 */
/* loaded from: classes16.dex */
public final class C64000t0 implements InterfaceC46460a<ManageExternalItemsEntryPointLinkEmailAction> {

    /* renamed from: a */
    @NotNull
    public static final C64000t0 f255228a = new C64000t0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("mailboxSheetPrimary", "secondaries", "tertiaries", "toolbar", "analytics", "emailButtons");

    /* renamed from: c */
    public static final int f255230c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ManageExternalItemsEntryPointLinkEmailAction fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        List listFromJson = null;
        List listFromJson2 = null;
        ManageExternalItemsEntryPointLinkEmailAction.Toolbar toolbar = null;
        ManageExternalItemsEntryPointLinkEmailAction.Analytics analytics = null;
        List listFromJson3 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                listFromJson = C46463b.m146337a(C46463b.f186407a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                listFromJson2 = C46463b.m146337a(C46463b.f186407a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                toolbar = (ManageExternalItemsEntryPointLinkEmailAction.Toolbar) C46463b.m146339c(C64004u0.f255246a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                analytics = (ManageExternalItemsEntryPointLinkEmailAction.Analytics) C46463b.m146339c(C63992r0.f255198a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                listFromJson3 = C46463b.m146337a(C46463b.m146339c(C63996s0.f255216a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "secondaries");
            throw new KotlinNothingValueException();
        }
        if (listFromJson2 == null) {
            C46471f.m146418a(reader, "tertiaries");
            throw new KotlinNothingValueException();
        }
        if (toolbar == null) {
            C46471f.m146418a(reader, "toolbar");
            throw new KotlinNothingValueException();
        }
        if (analytics == null) {
            C46471f.m146418a(reader, "analytics");
            throw new KotlinNothingValueException();
        }
        if (listFromJson3 != null) {
            return new ManageExternalItemsEntryPointLinkEmailAction(strFromJson, listFromJson, listFromJson2, toolbar, analytics, listFromJson3);
        }
        C46471f.m146418a(reader, "emailButtons");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ManageExternalItemsEntryPointLinkEmailAction value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("mailboxSheetPrimary");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getMailboxSheetPrimary());
        writer.mo193593r0("secondaries");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        C46463b.m146337a(interfaceC46460a).toJson(writer, customScalarAdapters, value.m199027d());
        writer.mo193593r0("tertiaries");
        C46463b.m146337a(interfaceC46460a).toJson(writer, customScalarAdapters, value.m199028e());
        writer.mo193593r0("toolbar");
        C46463b.m146339c(C64004u0.f255246a, true).toJson(writer, customScalarAdapters, value.getToolbar());
        writer.mo193593r0("analytics");
        C46463b.m146339c(C63992r0.f255198a, true).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("emailButtons");
        C46463b.m146337a(C46463b.m146339c(C63996s0.f255216a, true)).toJson(writer, customScalarAdapters, value.m199025b());
    }
}
