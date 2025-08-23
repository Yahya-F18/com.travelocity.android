package nd0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import md0.NotificationOptionalContextInput;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: NotificationOptionalContextInput_InputAdapter.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lnd0/pl;", "Lma/a;", "Lmd0/ef2;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lmd0/ef2;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lmd0/ef2;)V", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nd0.pl */
/* loaded from: classes17.dex */
public final class C54553pl implements InterfaceC46460a<NotificationOptionalContextInput> {

    /* renamed from: a */
    @NotNull
    public static final C54553pl f216953a = new C54553pl();

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public NotificationOptionalContextInput fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        throw new IllegalStateException("Input type used in output position");
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull NotificationOptionalContextInput value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        if (value.m149369a() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("additionalLink");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m149369a());
        }
        if (value.m149370b() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("calculateAward");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54905z3.f217305a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m149370b());
        }
        if (value.m149371c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("errorToken");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m149371c());
        }
        if (value.m149372d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("inModuleMessage");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54295il.f216690a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m149372d());
        }
        if (value.m149373e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("itineraryNumber");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m149373e());
        }
        if (value.m149374f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("journeyCriterias");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54627rl.f217027a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m149374f());
        }
        if (value.m149375g() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("rafInfo");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54775vl.f217175a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m149375g());
        }
        if (value.m149376h() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("referer");
            C46463b.m146341e(C46463b.m146338b(C46463b.f186407a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m149376h());
        }
        if (value.m149377i() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("sessionId");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m149377i());
        }
        if (value.m149378j() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("travelApiId");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m149378j());
        }
        if (value.m149379k() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("tripFolderId");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m149379k());
        }
        if (value.m149380l() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("tripItemId");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m149380l());
        }
        if (value.m149381m() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("userEmail");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m149381m());
        }
    }
}
