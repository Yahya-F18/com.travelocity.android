package ec;

import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import nd0.C54024b6;
import nd0.C54201g0;
import nd0.C54202g1;
import org.jetbrains.annotations.NotNull;
import p176dc.AffiliatesTravelerCollectionDetailsQuery;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesTravelerCollectionDetailsQuery_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lec/j;", "", "<init>", "()V", "Lqa/g;", "writer", "Ldc/c;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Ldc/c;Lma/c0;Z)V", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: ec.j */
/* loaded from: classes12.dex */
public final class C24479j {

    /* renamed from: a */
    @NotNull
    public static final C24479j f87157a = new C24479j();

    /* renamed from: a */
    public final void m72305a(@NotNull InterfaceC62145g writer, @NotNull AffiliatesTravelerCollectionDetailsQuery value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        writer.mo193593r0("clientContext");
        C46463b.m146340d(C54201g0.f216593a, false, 1, null).toJson(writer, customScalarAdapters, value.getClientContext());
        writer.mo193593r0(ReqResponseLog.KEY_REQUEST);
        C46463b.m146340d(C54202g1.f216595a, false, 1, null).toJson(writer, customScalarAdapters, value.getRequest());
    }
}
