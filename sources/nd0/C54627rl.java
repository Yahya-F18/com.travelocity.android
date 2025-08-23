package nd0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import md0.NotificationOptionalContextJourneyCriteriaInput;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: NotificationOptionalContextJourneyCriteriaInput_InputAdapter.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lnd0/rl;", "Lma/a;", "Lmd0/gf2;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lmd0/gf2;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lmd0/gf2;)V", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nd0.rl */
/* loaded from: classes17.dex */
public final class C54627rl implements InterfaceC46460a<NotificationOptionalContextJourneyCriteriaInput> {

    /* renamed from: a */
    @NotNull
    public static final C54627rl f217027a = new C54627rl();

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public NotificationOptionalContextJourneyCriteriaInput fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        throw new IllegalStateException("Input type used in output position");
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull NotificationOptionalContextJourneyCriteriaInput value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        if (value.m150493a() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("cabinClass");
            C46463b.m146341e(C46463b.m146338b(C54031bd.f216419a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m150493a());
        }
        if (value.m150494b() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("dateRange");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C53989a8.f216376a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m150494b());
        }
        if (value.m150495c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("destination");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54664sl.f217064a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m150495c());
        }
        if (value.m150496d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("filter");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54590ql.f216990a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m150496d());
        }
        if (value.m150497e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("origin");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54664sl.f217064a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m150497e());
        }
        if (value.m150498f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("scheduleChangeStatus");
            C46463b.m146341e(C46463b.m146338b(C54636ru.f217036a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m150498f());
        }
        if (value.m150499g() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("travelerDetail");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54084cu.f216473a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m150499g());
        }
        if (value.m150500h() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("tripType");
            C46463b.m146341e(C46463b.m146338b(C54547pf.f216947a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m150500h());
        }
        if (value.m150501i() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("tripsData");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54121dv.f216511a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m150501i());
        }
    }
}
