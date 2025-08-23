package p601sf;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import nd0.C54024b6;
import nd0.C54473nf;
import nd0.C54620re;
import nd0.C54915zd;
import org.jetbrains.annotations.NotNull;
import p573rf.AndroidPriceAlertsOptInMutation;
import qa.InterfaceC62145g;

/* compiled from: AndroidPriceAlertsOptInMutation_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lsf/u;", "", "<init>", "()V", "Lqa/g;", "writer", "Lrf/d;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Lrf/d;Lma/c0;Z)V", "legacy-models_release"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sf.u */
/* loaded from: classes13.dex */
public final class C68642u {

    /* renamed from: a */
    @NotNull
    public static final C68642u f275065a = new C68642u();

    /* renamed from: a */
    public final void m214602a(@NotNull InterfaceC62145g writer, @NotNull AndroidPriceAlertsOptInMutation value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        writer.mo193593r0("journeyCriteria");
        C46463b.m146337a(C46463b.m146340d(C54915zd.f217315a, false, 1, null)).toJson(writer, customScalarAdapters, value.m204424b());
        if (value.m204428f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("travelerDetails");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54473nf.f216873a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m204428f());
        }
        if (value.m204427e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("searchPreferences");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54620re.f217020a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m204427e());
        }
        writer.mo193593r0("lowestPrice");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getLowestPrice());
        writer.mo193593r0("optInStatus");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getOptInStatus()));
    }
}
