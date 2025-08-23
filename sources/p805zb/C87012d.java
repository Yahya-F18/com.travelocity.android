package p805zb;

import com.expedia.cars.utils.ReqResponseLog;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import nd0.C54024b6;
import nd0.C54201g0;
import nd0.C54532p0;
import org.jetbrains.annotations.NotNull;
import p771yb.AffiliatesCuratedTripQuery;
import qa.InterfaceC62145g;

/* compiled from: AffiliatesCuratedTripQuery_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lzb/d;", "", "<init>", "()V", "Lqa/g;", "writer", "Lyb/a;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Lyb/a;Lma/c0;Z)V", "affiliate_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zb.d */
/* loaded from: classes12.dex */
public final class C87012d {

    /* renamed from: a */
    @NotNull
    public static final C87012d f359733a = new C87012d();

    /* renamed from: a */
    public final void m273086a(@NotNull InterfaceC62145g writer, @NotNull AffiliatesCuratedTripQuery value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        writer.mo193593r0("clientContext");
        C46463b.m146340d(C54201g0.f216593a, false, 1, null).toJson(writer, customScalarAdapters, value.getClientContext());
        writer.mo193593r0(ReqResponseLog.KEY_REQUEST);
        C46463b.m146340d(C54532p0.f216932a, false, 1, null).toJson(writer, customScalarAdapters, value.getRequest());
    }
}
