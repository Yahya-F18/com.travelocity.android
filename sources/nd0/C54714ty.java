package nd0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import md0.UniversalProfileContextInput;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: UniversalProfileContextInput_InputAdapter.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lnd0/ty;", "Lma/a;", "Lmd0/qu4;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lmd0/qu4;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lmd0/qu4;)V", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nd0.ty */
/* loaded from: classes17.dex */
public final class C54714ty implements InterfaceC46460a<UniversalProfileContextInput> {

    /* renamed from: a */
    @NotNull
    public static final C54714ty f217114a = new C54714ty();

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public UniversalProfileContextInput fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        throw new IllegalStateException("Input type used in output position");
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull UniversalProfileContextInput value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        if (value.m156404c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("accountTakeOverWidgets");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54787vx.f217187a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m156404c());
        }
        if (value.m156405d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("additionalTravelerIdentifier");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m156405d());
        }
        if (value.m156406e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("cmsToken");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m156406e());
        }
        if (value.m156407f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("communicationPreferencesCategoryType");
            C46463b.m146341e(C46463b.m146338b(C54455my.f216854a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m156407f());
        }
        if (value.m156408g() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("communicationPreferencesFormType");
            C46463b.m146341e(C46463b.m146338b(C54492ny.f216892a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m156408g());
        }
        if (value.m156409h() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("communicationPreferencesUnsubscribeContext");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54381ky.f216778a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m156409h());
        }
        if (value.m156410i() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("completenessModulePromptType");
            C46463b.m146341e(C46463b.m146338b(C54566py.f216966a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m156410i());
        }
        if (value.m156411j() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("experienceType");
            C46463b.m146341e(C46463b.m146338b(C54899yy.f217299a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m156411j());
        }
        if (value.m156412k() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("informationFormType");
            C46463b.m146341e(C46463b.m146338b(C54052bz.f216440a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m156412k());
        }
        if (value.m156416o() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("isPushDeviceSettingsEnabled");
            C46463b.m146341e(C46463b.f186418l).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m156416o());
        }
        if (value.m156413l() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("pageId");
            C46463b.m146341e(C46463b.f186415i).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m156413l());
        }
        if (value.m156414m() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("settingsFormType");
            C46463b.m146341e(C46463b.m146338b(C54236gz.f216629a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m156414m());
        }
        if (value.m156415n() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("subExperienceType");
            C46463b.m146341e(C46463b.m146338b(C54308iz.f216703a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m156415n());
        }
    }
}
