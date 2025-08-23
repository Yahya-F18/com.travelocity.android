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
import md0.cx3;
import nd0.C54489nv;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import s30.TripsLinkAction;

/* compiled from: TripsLinkActionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ls30/wd;", "Lma/a;", "Ls30/td;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ls30/td;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ls30/td;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.wd */
/* loaded from: classes16.dex */
public final class C67789wd implements InterfaceC46460a<TripsLinkAction> {

    /* renamed from: a */
    @NotNull
    public static final C67789wd f271127a = new C67789wd();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "clickstreamAnalytics", "resource", "target");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsLinkAction fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        TripsLinkAction.ClickstreamAnalytics clickstreamAnalytics = null;
        TripsLinkAction.Resource resource = null;
        cx3 cx3VarFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                clickstreamAnalytics = (TripsLinkAction.ClickstreamAnalytics) C46463b.m146338b(C46463b.m146339c(C67735ud.f270843a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                resource = (TripsLinkAction.Resource) C46463b.m146339c(C67762vd.f271041a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                cx3VarFromJson = C54489nv.f216889a.fromJson(reader, customScalarAdapters);
            }
        }
        reader.rewind();
        TripsActionFields tripsActionFieldsFromJson = C67398i2.f269723a.fromJson(reader, customScalarAdapters);
        if (strFromJson == null) {
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }
        if (resource == null) {
            C46471f.m146418a(reader, "resource");
            throw new KotlinNothingValueException();
        }
        if (cx3VarFromJson != null) {
            return new TripsLinkAction(strFromJson, clickstreamAnalytics, resource, cx3VarFromJson, tripsActionFieldsFromJson);
        }
        C46471f.m146418a(reader, "target");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsLinkAction value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("clickstreamAnalytics");
        C46463b.m146338b(C46463b.m146339c(C67735ud.f270843a, true)).toJson(writer, customScalarAdapters, value.getClickstreamAnalytics());
        writer.mo193593r0("resource");
        C46463b.m146339c(C67762vd.f271041a, true).toJson(writer, customScalarAdapters, value.getResource());
        writer.mo193593r0("target");
        C54489nv.f216889a.toJson(writer, customScalarAdapters, value.getTarget());
        C67398i2.f269723a.toJson(writer, customScalarAdapters, value.getTripsActionFields());
    }
}
