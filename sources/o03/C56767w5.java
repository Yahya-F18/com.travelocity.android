package o03;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.C46496r0;
import ma.InterfaceC46460a;
import o03.IdentitySubmitAction;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: IdentitySubmitActionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lo03/w5;", "Lma/a;", "Lo03/s5;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lo03/s5;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lo03/s5;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: o03.w5 */
/* loaded from: classes3.dex */
public final class C56767w5 implements InterfaceC46460a<IdentitySubmitAction> {

    /* renamed from: a */
    @NotNull
    public static final C56767w5 f224883a = new C56767w5();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(Constants.HOTEL_FILTER_ACCESSIBILITY, "analytics", "context", "atoActions", "inputIds", "migrationContext", "requestInputPairList", "saveCredentialsInputIds", "retrieveAtoLayout", "clickStreamAnalytics");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public IdentitySubmitAction fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        IdentitySubmitAction.Analytics analytics = null;
        String strFromJson2 = null;
        List listFromJson = null;
        List listFromJson2 = null;
        String strFromJson3 = null;
        List listFromJson3 = null;
        IdentitySubmitAction.SaveCredentialsInputIds saveCredentialsInputIds = null;
        String strFromJson4 = null;
        List list = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    analytics = (IdentitySubmitAction.Analytics) C46463b.m146339c(C56731t5.f224763a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C56743u5.f224794a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    listFromJson2 = C46463b.m146337a(C46463b.f186407a).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    listFromJson3 = C46463b.m146337a(C46463b.m146339c(C56779x5.f224908a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    saveCredentialsInputIds = (IdentitySubmitAction.SaveCredentialsInputIds) C46463b.m146338b(C46463b.m146339c(C56791y5.f224955a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C56755v5.f224824a, true))).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (analytics == null) {
                        C46471f.m146418a(reader, "analytics");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "context");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "atoActions");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson2 == null) {
                        C46471f.m146418a(reader, "inputIds");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson3 != null) {
                        return new IdentitySubmitAction(strFromJson, analytics, strFromJson2, listFromJson, listFromJson2, strFromJson3, listFromJson3, saveCredentialsInputIds, strFromJson4, list);
                    }
                    C46471f.m146418a(reader, "requestInputPairList");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull IdentitySubmitAction value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("analytics");
        C46463b.m146339c(C56731t5.f224763a, true).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("context");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getContext());
        writer.mo193593r0("atoActions");
        C46463b.m146337a(C46463b.m146339c(C56743u5.f224794a, true)).toJson(writer, customScalarAdapters, value.m176865c());
        writer.mo193593r0("inputIds");
        C46463b.m146337a(interfaceC46460a).toJson(writer, customScalarAdapters, value.m176868f());
        writer.mo193593r0("migrationContext");
        c46496r0.toJson(writer, customScalarAdapters, value.getMigrationContext());
        writer.mo193593r0("requestInputPairList");
        C46463b.m146337a(C46463b.m146339c(C56779x5.f224908a, true)).toJson(writer, customScalarAdapters, value.m176870h());
        writer.mo193593r0("saveCredentialsInputIds");
        C46463b.m146338b(C46463b.m146339c(C56791y5.f224955a, true)).toJson(writer, customScalarAdapters, value.getSaveCredentialsInputIds());
        writer.mo193593r0("retrieveAtoLayout");
        c46496r0.toJson(writer, customScalarAdapters, value.getRetrieveAtoLayout());
        writer.mo193593r0("clickStreamAnalytics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C56755v5.f224824a, true))).toJson(writer, customScalarAdapters, value.m176866d());
    }
}
