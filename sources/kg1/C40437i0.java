package kg1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import jg1.CommunicationCenterUpdateNotificationsStateMutation;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import nd0.C54024b6;
import nd0.C54500o5;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;

/* compiled from: CommunicationCenterUpdateNotificationsStateMutation_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÇ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lkg1/i0;", "", "<init>", "()V", "Lqa/g;", "writer", "Ljg1/g;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Ljg1/g;Lma/c0;Z)V", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kg1.i0 */
/* loaded from: classes17.dex */
public final class C40437i0 {

    /* renamed from: a */
    @NotNull
    public static final C40437i0 f157308a = new C40437i0();

    /* renamed from: a */
    public final void m121433a(@NotNull InterfaceC62145g writer, @NotNull CommunicationCenterUpdateNotificationsStateMutation value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C54024b6.f216412a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        writer.mo193593r0("notificationIds");
        C46463b.m146337a(C46463b.f186407a).toJson(writer, customScalarAdapters, value.m109369b());
        writer.mo193593r0("state");
        C54500o5.f216900a.toJson(writer, customScalarAdapters, value.getState());
    }
}
