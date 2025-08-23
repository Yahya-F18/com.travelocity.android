package s30;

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
import ma.C46487n;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import s30.TripsToast;

/* compiled from: TripsToastImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ls30/bo;", "Lma/a;", "Ls30/zn;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ls30/zn;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ls30/zn;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.bo */
/* loaded from: classes16.dex */
public final class C67225bo implements InterfaceC46460a<TripsToast> {

    /* renamed from: a */
    @NotNull
    public static final C67225bo f269026a = new C67225bo();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "impressionTracking", "primary");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsToast fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        TripsInlineActionToast tripsInlineActionToastFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsStackedActionToast tripsStackedActionToastFromJson = null;
        String strFromJson = null;
        TripsToast.ImpressionTracking impressionTracking = null;
        String strFromJson2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                impressionTracking = (TripsToast.ImpressionTracking) C46463b.m146338b(C46463b.m146339c(C67197ao.f268926a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 2) {
                    break;
                }
                strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsInlineActionToast"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsInlineActionToastFromJson = C67519md.f270111a.fromJson(reader, customScalarAdapters);
        } else {
            tripsInlineActionToastFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("TripsStackedActionToast"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            tripsStackedActionToastFromJson = C67391hn.f269701a.fromJson(reader, customScalarAdapters);
        }
        TripsStackedActionToast tripsStackedActionToast = tripsStackedActionToastFromJson;
        if (strFromJson2 != null) {
            return new TripsToast(strFromJson, impressionTracking, strFromJson2, tripsInlineActionToastFromJson, tripsStackedActionToast);
        }
        C46471f.m146418a(reader, "primary");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsToast value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("impressionTracking");
        C46463b.m146338b(C46463b.m146339c(C67197ao.f268926a, true)).toJson(writer, customScalarAdapters, value.getImpressionTracking());
        writer.mo193593r0("primary");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getPrimary());
        if (value.getTripsInlineActionToast() != null) {
            C67519md.f270111a.toJson(writer, customScalarAdapters, value.getTripsInlineActionToast());
        }
        if (value.getTripsStackedActionToast() != null) {
            C67391hn.f269701a.toJson(writer, customScalarAdapters, value.getTripsStackedActionToast());
        }
    }
}
