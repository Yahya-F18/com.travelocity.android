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
import md0.cw3;
import nd0.C54341jv;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import s30.TripsFormAction;

/* compiled from: TripsFormActionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ls30/ab;", "Lma/a;", "Ls30/va;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ls30/va;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ls30/va;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: s30.ab */
/* loaded from: classes16.dex */
public final class C67184ab implements InterfaceC46460a<TripsFormAction> {

    /* renamed from: a */
    @NotNull
    public static final C67184ab f268883a = new C67184ab();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("type", "validatedInputIds", "formData", "analytics", "validatedInputAnalytics");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsFormAction fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        cw3 cw3VarFromJson = null;
        List listFromJson = null;
        TripsFormAction.FormData formData = null;
        TripsFormAction.Analytics analytics = null;
        List list = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                cw3VarFromJson = C54341jv.f216737a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                listFromJson = C46463b.m146337a(C46463b.f186407a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                formData = (TripsFormAction.FormData) C46463b.m146338b(C46463b.m146339c(C67840ya.f271256a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                analytics = (TripsFormAction.Analytics) C46463b.m146339c(C67813xa.f271197a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C67212bb.f268977a, true))).fromJson(reader, customScalarAdapters);
            }
        }
        if (cw3VarFromJson == null) {
            C46471f.m146418a(reader, "type");
            throw new KotlinNothingValueException();
        }
        if (listFromJson == null) {
            C46471f.m146418a(reader, "validatedInputIds");
            throw new KotlinNothingValueException();
        }
        if (analytics != null) {
            return new TripsFormAction(cw3VarFromJson, listFromJson, formData, analytics, list);
        }
        C46471f.m146418a(reader, "analytics");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsFormAction value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("type");
        C54341jv.f216737a.toJson(writer, customScalarAdapters, value.getType());
        writer.mo193593r0("validatedInputIds");
        C46463b.m146337a(C46463b.f186407a).toJson(writer, customScalarAdapters, value.m212730e());
        writer.mo193593r0("formData");
        C46463b.m146338b(C46463b.m146339c(C67840ya.f271256a, true)).toJson(writer, customScalarAdapters, value.getFormData());
        writer.mo193593r0("analytics");
        C46463b.m146339c(C67813xa.f271197a, true).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("validatedInputAnalytics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C67212bb.f268977a, true))).toJson(writer, customScalarAdapters, value.m212729d());
    }
}
