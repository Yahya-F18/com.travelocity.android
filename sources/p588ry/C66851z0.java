package p588ry;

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
import ma.InterfaceC46460a;
import md0.EnumC51616xz;
import md0.n00;
import nd0.C54758v4;
import nd0.C54869y4;
import org.jetbrains.annotations.NotNull;
import p556qy.PropertyAvailabilityQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: PropertyAvailabilityQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lry/z0;", "Lma/a;", "Lqy/h$c;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lqy/h$c;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lqy/h$c;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "lodging_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ry.z0 */
/* loaded from: classes15.dex */
public final class C66851z0 implements InterfaceC46460a<PropertyAvailabilityQuery.Configuration> {

    /* renamed from: a */
    @NotNull
    public static final C66851z0 f267701a = new C66851z0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("beginDate", "endDate", "availableByDefault", "defaultStayConstraints", "defaultCheckinValidityAfterEndDate", "defaultCheckoutValidityWhenWithinConstraints");

    /* renamed from: c */
    public static final int f267703c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public PropertyAvailabilityQuery.Configuration fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Boolean bool;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        PropertyAvailabilityQuery.BeginDate beginDate = null;
        PropertyAvailabilityQuery.EndDate endDate = null;
        PropertyAvailabilityQuery.DefaultStayConstraints defaultStayConstraints = null;
        EnumC51616xz enumC51616xzFromJson = null;
        n00 n00VarFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                bool = boolFromJson;
                beginDate = (PropertyAvailabilityQuery.BeginDate) C46463b.m146339c(C66847y0.f267693a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                bool = boolFromJson;
                endDate = (PropertyAvailabilityQuery.EndDate) C46463b.m146339c(C66755e1.f267453a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                bool = boolFromJson;
                defaultStayConstraints = (PropertyAvailabilityQuery.DefaultStayConstraints) C46463b.m146340d(C66750d1.f267438a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                bool = boolFromJson;
                enumC51616xzFromJson = C54758v4.f217158a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                bool = boolFromJson;
                n00VarFromJson = C54869y4.f217269a.fromJson(reader, customScalarAdapters);
            }
            boolFromJson = bool;
        }
        Boolean bool2 = boolFromJson;
        if (beginDate == null) {
            C46471f.m146418a(reader, "beginDate");
            throw new KotlinNothingValueException();
        }
        if (endDate == null) {
            C46471f.m146418a(reader, "endDate");
            throw new KotlinNothingValueException();
        }
        if (bool2 == null) {
            C46471f.m146418a(reader, "availableByDefault");
            throw new KotlinNothingValueException();
        }
        boolean zBooleanValue = bool2.booleanValue();
        if (defaultStayConstraints == null) {
            C46471f.m146418a(reader, "defaultStayConstraints");
            throw new KotlinNothingValueException();
        }
        if (enumC51616xzFromJson == null) {
            C46471f.m146418a(reader, "defaultCheckinValidityAfterEndDate");
            throw new KotlinNothingValueException();
        }
        if (n00VarFromJson != null) {
            return new PropertyAvailabilityQuery.Configuration(beginDate, endDate, zBooleanValue, defaultStayConstraints, enumC51616xzFromJson, n00VarFromJson);
        }
        C46471f.m146418a(reader, "defaultCheckoutValidityWhenWithinConstraints");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull PropertyAvailabilityQuery.Configuration value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("beginDate");
        C46463b.m146339c(C66847y0.f267693a, true).toJson(writer, customScalarAdapters, value.getBeginDate());
        writer.mo193593r0("endDate");
        C46463b.m146339c(C66755e1.f267453a, true).toJson(writer, customScalarAdapters, value.getEndDate());
        writer.mo193593r0("availableByDefault");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getAvailableByDefault()));
        writer.mo193593r0("defaultStayConstraints");
        C46463b.m146340d(C66750d1.f267438a, false, 1, null).toJson(writer, customScalarAdapters, value.getDefaultStayConstraints());
        writer.mo193593r0("defaultCheckinValidityAfterEndDate");
        C54758v4.f217158a.toJson(writer, customScalarAdapters, value.getDefaultCheckinValidityAfterEndDate());
        writer.mo193593r0("defaultCheckoutValidityWhenWithinConstraints");
        C54869y4.f217269a.toJson(writer, customScalarAdapters, value.getDefaultCheckoutValidityWhenWithinConstraints());
    }
}
