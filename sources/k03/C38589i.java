package k03;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import j03.IdentityLayoutQuery;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62145g;
import y03.C84490a0;
import y03.C84499f;
import y03.C84516n0;
import y03.C84532y;

/* compiled from: IdentityLayoutQuery_VariablesAdapter.kt */
@Metadata(m122959d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0002\u0010\u0003J-\u0010\r\u001a\u00020\f2\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u00062\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u000b\u001a\u00020\n¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lk03/i;", "", "<init>", "()V", "Lqa/g;", "writer", "Lj03/c;", "value", "Lma/c0;", "customScalarAdapters", "", "withDefaultValues", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/g;Lj03/c;Lma/c0;Z)V", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: k03.i */
/* loaded from: classes3.dex */
public final class C38589i {

    /* renamed from: a */
    @NotNull
    public static final C38589i f149233a = new C38589i();

    /* renamed from: a */
    public final void m115448a(@NotNull InterfaceC62145g writer, @NotNull IdentityLayoutQuery value, @NotNull C46466c0 customScalarAdapters, boolean withDefaultValues) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(value, "value");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        writer.mo193593r0("context");
        C46463b.m146340d(C84499f.f348222a, false, 1, null).toJson(writer, customScalarAdapters, value.getContext());
        if (value.m107311a() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("clientInfo");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C84532y.f348255a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m107311a());
        }
        writer.mo193593r0("layout");
        C84490a0.f348213a.toJson(writer, customScalarAdapters, value.getLayout());
        if (value.m107316f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("pageLocation");
            C46463b.m146341e(C46463b.m146338b(C84516n0.f348239a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m107316f());
        }
        if (value.m107314d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("migrationContext");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m107314d());
        }
        if (value.m107315e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("migrationStepIdentifier");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m107315e());
        }
    }
}
