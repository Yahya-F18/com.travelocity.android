package p383kl;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import nd0.C54024b6;
import nd0.C54077cn;
import nd0.C54353k6;
import org.jetbrains.annotations.NotNull;
import p353jl.DestinationInfoPreviewQuery;
import qa.InterfaceC62145g;

/* compiled from: DestinationInfoPreviewQuery_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lkl/c;", "", "<init>", "()V", "Lqa/g;", "writer", "Ljl/a;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Ljl/a;Lma/c0;Z)V", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kl.c */
/* loaded from: classes13.dex */
public final class C40688c {

    /* renamed from: a */
    @NotNull
    public static final C40688c f158332a = new C40688c();

    /* renamed from: a */
    public final void m122239a(@NotNull InterfaceC62145g writer, @NotNull DestinationInfoPreviewQuery value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        if (value.m110690b() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("coordinatesInput");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54353k6.f216750a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m110690b());
        }
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        if (value.m110691c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("pageType");
            C46463b.m146341e(C46463b.m146338b(C54077cn.f216466a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m110691c());
        }
    }
}
