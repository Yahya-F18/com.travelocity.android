package s30;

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
import md0.vl2;
import nd0.C54114dn;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import s30.TripsShareTripAction;

/* compiled from: TripsShareTripActionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ls30/cm;", "Lma/a;", "Ls30/am;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ls30/am;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ls30/am;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.cm */
/* loaded from: classes16.dex */
public final class C67251cm implements InterfaceC46460a<TripsShareTripAction> {

    /* renamed from: a */
    @NotNull
    public static final C67251cm f269080a = new C67251cm();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "analytics", "enabledForOfflineView", "tripId", "pageId");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsShareTripAction fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        String strFromJson = null;
        TripsShareTripAction.Analytics analytics = null;
        String strFromJson2 = null;
        vl2 vl2VarFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                analytics = (TripsShareTripAction.Analytics) C46463b.m146339c(C67223bm.f269022a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                vl2VarFromJson = C54114dn.f216504a.fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }
        if (analytics == null) {
            C46471f.m146418a(reader, "analytics");
            throw new KotlinNothingValueException();
        }
        if (boolFromJson == null) {
            C46471f.m146418a(reader, "enabledForOfflineView");
            throw new KotlinNothingValueException();
        }
        boolean zBooleanValue = boolFromJson.booleanValue();
        if (strFromJson2 == null) {
            C46471f.m146418a(reader, "tripId");
            throw new KotlinNothingValueException();
        }
        if (vl2VarFromJson != null) {
            return new TripsShareTripAction(strFromJson, analytics, zBooleanValue, strFromJson2, vl2VarFromJson);
        }
        C46471f.m146418a(reader, "pageId");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsShareTripAction value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("analytics");
        C46463b.m146339c(C67223bm.f269022a, true).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("enabledForOfflineView");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getEnabledForOfflineView()));
        writer.mo193593r0("tripId");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getTripId());
        writer.mo193593r0("pageId");
        C54114dn.f216504a.toJson(writer, customScalarAdapters, value.getPageId());
    }
}
