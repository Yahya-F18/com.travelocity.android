package nu;

import com.expedia.bookings.utils.Constants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.IconElement;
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
import md0.cq1;
import md0.zp1;
import nd0.C54808wh;
import nd0.C54845xh;
import nu.InsurtechExperienceDialogTrigger;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: InsurtechExperienceDialogTriggerImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lnu/f0;", "Lma/a;", "Lnu/b0;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lnu/b0;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lnu/b0;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nu.f0 */
/* loaded from: classes15.dex */
public final class C56058f0 implements InterfaceC46460a<InsurtechExperienceDialogTrigger> {

    /* renamed from: a */
    @NotNull
    public static final C56058f0 f222603a = new C56058f0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(Constants.HOTEL_FILTER_ACCESSIBILITY, "analytics", "clientAction", "insurtechDialogAction", "insurtechDialogId", "disabled", "primary", "triggerType", IconElement.JSON_PROPERTY_ICON);

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public InsurtechExperienceDialogTrigger fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        String strFromJson = null;
        InsurtechExperienceDialogTrigger.Analytics analytics = null;
        InsurtechExperienceDialogTrigger.ClientAction clientAction = null;
        zp1 zp1VarFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        cq1 cq1VarFromJson = null;
        InsurtechExperienceDialogTrigger.Icon icon = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    analytics = (InsurtechExperienceDialogTrigger.Analytics) C46463b.m146338b(C46463b.m146339c(C56043c0.f222567a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    clientAction = (InsurtechExperienceDialogTrigger.ClientAction) C46463b.m146339c(C56048d0.f222579a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    zp1VarFromJson = C54808wh.f217208a.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    cq1VarFromJson = C54845xh.f217245a.fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    icon = (InsurtechExperienceDialogTrigger.Icon) C46463b.m146338b(C46463b.m146339c(C56053e0.f222591a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (clientAction == null) {
                        C46471f.m146418a(reader, "clientAction");
                        throw new KotlinNothingValueException();
                    }
                    if (zp1VarFromJson == null) {
                        C46471f.m146418a(reader, "insurtechDialogAction");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "insurtechDialogId");
                        throw new KotlinNothingValueException();
                    }
                    if (boolFromJson == null) {
                        C46471f.m146418a(reader, "disabled");
                        throw new KotlinNothingValueException();
                    }
                    boolean zBooleanValue = boolFromJson.booleanValue();
                    if (cq1VarFromJson != null) {
                        return new InsurtechExperienceDialogTrigger(strFromJson, analytics, clientAction, zp1VarFromJson, strFromJson2, zBooleanValue, strFromJson3, cq1VarFromJson, icon);
                    }
                    C46471f.m146418a(reader, "triggerType");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull InsurtechExperienceDialogTrigger value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(Constants.HOTEL_FILTER_ACCESSIBILITY);
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getAccessibility());
        writer.mo193593r0("analytics");
        C46463b.m146338b(C46463b.m146339c(C56043c0.f222567a, true)).toJson(writer, customScalarAdapters, value.getAnalytics());
        writer.mo193593r0("clientAction");
        C46463b.m146339c(C56048d0.f222579a, true).toJson(writer, customScalarAdapters, value.getClientAction());
        writer.mo193593r0("insurtechDialogAction");
        C54808wh.f217208a.toJson(writer, customScalarAdapters, value.getInsurtechDialogAction());
        writer.mo193593r0("insurtechDialogId");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getInsurtechDialogId());
        writer.mo193593r0("disabled");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getDisabled()));
        writer.mo193593r0("primary");
        c46496r0.toJson(writer, customScalarAdapters, value.getPrimary());
        writer.mo193593r0("triggerType");
        C54845xh.f217245a.toJson(writer, customScalarAdapters, value.getTriggerType());
        writer.mo193593r0(IconElement.JSON_PROPERTY_ICON);
        C46463b.m146338b(C46463b.m146339c(C56053e0.f222591a, true)).toJson(writer, customScalarAdapters, value.getIcon());
    }
}
