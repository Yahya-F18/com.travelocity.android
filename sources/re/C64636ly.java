package re;

import com.expedia.bookings.growth.providers.GrowthMobileProviderImpl;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import re.LocalizationContentFragment;

/* compiled from: LocalizationContentFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/ly;", "Lma/a;", "Lre/gy;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/gy;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/gy;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.ly */
/* loaded from: classes13.dex */
public final class C64636ly implements InterfaceC46460a<LocalizationContentFragment> {

    /* renamed from: a */
    @NotNull
    public static final C64636ly f258313a = new C64636ly();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("activityIndicator", "attachment", "dialog", "error", "id", GrowthMobileProviderImpl.MESSAGE, "participant");

    /* renamed from: c */
    public static final int f258315c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public LocalizationContentFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        LocalizationContentFragment.ActivityIndicator activityIndicator = null;
        LocalizationContentFragment.Attachment attachment = null;
        LocalizationContentFragment.Dialog dialog = null;
        LocalizationContentFragment.Error error = null;
        String strFromJson = null;
        LocalizationContentFragment.Message message = null;
        LocalizationContentFragment.Participant participant = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    activityIndicator = (LocalizationContentFragment.ActivityIndicator) C46463b.m146338b(C46463b.m146339c(C64449hy.f257411a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    attachment = (LocalizationContentFragment.Attachment) C46463b.m146338b(C46463b.m146339c(C64493iy.f257621a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    dialog = (LocalizationContentFragment.Dialog) C46463b.m146338b(C46463b.m146339c(C64532jy.f257831a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    error = (LocalizationContentFragment.Error) C46463b.m146338b(C46463b.m146339c(C64594ky.f258070a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    message = (LocalizationContentFragment.Message) C46463b.m146338b(C46463b.m146339c(C64673my.f258521a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    participant = (LocalizationContentFragment.Participant) C46463b.m146338b(C46463b.m146339c(C64741ny.f258793a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson != null) {
                        return new LocalizationContentFragment(activityIndicator, attachment, dialog, error, strFromJson, message, participant);
                    }
                    C46471f.m146418a(reader, "id");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull LocalizationContentFragment value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("activityIndicator");
        C46463b.m146338b(C46463b.m146339c(C64449hy.f257411a, true)).toJson(writer, customScalarAdapters, value.getActivityIndicator());
        writer.mo193593r0("attachment");
        C46463b.m146338b(C46463b.m146339c(C64493iy.f257621a, true)).toJson(writer, customScalarAdapters, value.getAttachment());
        writer.mo193593r0("dialog");
        C46463b.m146338b(C46463b.m146339c(C64532jy.f257831a, true)).toJson(writer, customScalarAdapters, value.getDialog());
        writer.mo193593r0("error");
        C46463b.m146338b(C46463b.m146339c(C64594ky.f258070a, true)).toJson(writer, customScalarAdapters, value.getError());
        writer.mo193593r0("id");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getId());
        writer.mo193593r0(GrowthMobileProviderImpl.MESSAGE);
        C46463b.m146338b(C46463b.m146339c(C64673my.f258521a, true)).toJson(writer, customScalarAdapters, value.getMessage());
        writer.mo193593r0("participant");
        C46463b.m146338b(C46463b.m146339c(C64741ny.f258793a, true)).toJson(writer, customScalarAdapters, value.getParticipant());
    }
}
