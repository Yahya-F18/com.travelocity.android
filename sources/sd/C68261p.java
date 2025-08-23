package sd;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import nd0.C54024b6;
import nd0.C54671ss;
import nd0.C54782vs;
import org.jetbrains.annotations.NotNull;
import p572rd.SocialConnectionQuery;
import qa.InterfaceC62145g;

/* compiled from: SocialConnectionQuery_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lsd/p;", "", "<init>", "()V", "Lqa/g;", "writer", "Lrd/c;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Lrd/c;Lma/c0;Z)V", "connections_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sd.p */
/* loaded from: classes12.dex */
public final class C68261p {

    /* renamed from: a */
    @NotNull
    public static final C68261p f273155a = new C68261p();

    /* renamed from: a */
    public final void m214161a(@NotNull InterfaceC62145g writer, @NotNull SocialConnectionQuery value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        writer.mo193593r0("clientContext");
        C46463b.m146340d(C54671ss.f217071a, false, 1, null).toJson(writer, customScalarAdapters, value.getClientContext());
        writer.mo193593r0("requestInput");
        C46463b.m146340d(C54782vs.f217182a, false, 1, null).toJson(writer, customScalarAdapters, value.getRequestInput());
    }
}
