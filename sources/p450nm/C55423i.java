package p450nm;

import com.expedia.cars.utils.CarConstants;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import mm.CustomerNotificationQuery;
import nd0.C54024b6;
import nd0.C54516ol;
import nd0.C54613r7;
import nd0.C54658sf;
import nd0.C54690ta;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: CustomerNotificationQuery_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lnm/i;", "", "<init>", "()V", "Lqa/g;", "writer", "Lmm/b;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Lmm/b;Lma/c0;Z)V", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nm.i */
/* loaded from: classes14.dex */
public final class C55423i {

    /* renamed from: a */
    @NotNull
    public static final C55423i f219475a = new C55423i();

    /* renamed from: a */
    public final void m172624a(@NotNull InterfaceC62145g writer, @NotNull CustomerNotificationQuery value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        writer.mo193593r0(CarConstants.KEY_FUNNEL_LOCATION);
        C54658sf.f217058a.toJson(writer, customScalarAdapters, value.getFunnelLocation());
        writer.mo193593r0(CarConstants.KEY_LINE_OF_BUSINESS);
        C54690ta.f217090a.toJson(writer, customScalarAdapters, value.getLineOfBusiness());
        writer.mo193593r0("notificationLocation");
        C54516ol.f216916a.toJson(writer, customScalarAdapters, value.getNotificationLocation());
        if (value.m165176e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("optionalContext");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54613r7.f217013a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m165176e());
        }
    }
}
