package p60;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import com.expediagroup.p150ui.platform.mojo.protocol.model.PillElement;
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
import org.jetbrains.annotations.NotNull;
import p60.TripsUIOption;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: TripsUIOptionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lp60/q2;", "Lma/a;", "Lp60/o2;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lp60/o2;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lp60/o2;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "trips_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: p60.q2 */
/* loaded from: classes16.dex */
public final class C59594q2 implements InterfaceC46460a<TripsUIOption> {

    /* renamed from: a */
    @NotNull
    public static final C59594q2 f236770a = new C59594q2();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("changeAnalytics", ConditionArgument.JSON_PROPERTY_IDENTIFIER, PillElement.JSON_PROPERTY_LABEL, "selected", "value");

    /* renamed from: c */
    public static final int f236772c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TripsUIOption fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TripsUIOption.ChangeAnalytics changeAnalytics = null;
        String strFromJson = null;
        String strFromJson2 = null;
        Boolean boolFromJson = null;
        String strFromJson3 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                changeAnalytics = (TripsUIOption.ChangeAnalytics) C46463b.m146338b(C46463b.m146339c(C59589p2.f236736a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                boolFromJson = C46463b.f186418l.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, ConditionArgument.JSON_PROPERTY_IDENTIFIER);
            throw new KotlinNothingValueException();
        }
        if (strFromJson2 == null) {
            C46471f.m146418a(reader, PillElement.JSON_PROPERTY_LABEL);
            throw new KotlinNothingValueException();
        }
        if (strFromJson3 != null) {
            return new TripsUIOption(changeAnalytics, strFromJson, strFromJson2, boolFromJson, strFromJson3);
        }
        C46471f.m146418a(reader, "value");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TripsUIOption value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("changeAnalytics");
        C46463b.m146338b(C46463b.m146339c(C59589p2.f236736a, true)).toJson(writer, customScalarAdapters, value.getChangeAnalytics());
        writer.mo193593r0(ConditionArgument.JSON_PROPERTY_IDENTIFIER);
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getIdentifier());
        writer.mo193593r0(PillElement.JSON_PROPERTY_LABEL);
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getLabel());
        writer.mo193593r0("selected");
        C46463b.f186418l.toJson(writer, customScalarAdapters, value.getSelected());
        writer.mo193593r0("value");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getValue());
    }
}
