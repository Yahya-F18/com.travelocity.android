package p744xl;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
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
import p708wl.ChatbotConfigQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ChatbotConfigQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lxl/b;", "Lma/a;", "Lwl/a$b;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lwl/a$b;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lwl/a$b;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: xl.b */
/* loaded from: classes14.dex */
public final class C83203b implements InterfaceC46460a<ChatbotConfigQuery.ChatbotConfig> {

    /* renamed from: a */
    @NotNull
    public static final C83203b f343358a = new C83203b();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("auth", "version", "channelOriginId");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ChatbotConfigQuery.ChatbotConfig fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        ChatbotConfigQuery.Auth auth = null;
        ChatbotConfigQuery.Version version = null;
        String strFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                auth = (ChatbotConfigQuery.Auth) C46463b.m146340d(C83202a.f343356a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                version = (ChatbotConfigQuery.Version) C46463b.m146340d(C83205d.f343362a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 2) {
                    break;
                }
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
        }
        if (auth == null) {
            C46471f.m146418a(reader, "auth");
            throw new KotlinNothingValueException();
        }
        if (version == null) {
            C46471f.m146418a(reader, "version");
            throw new KotlinNothingValueException();
        }
        if (strFromJson != null) {
            return new ChatbotConfigQuery.ChatbotConfig(auth, version, strFromJson);
        }
        C46471f.m146418a(reader, "channelOriginId");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ChatbotConfigQuery.ChatbotConfig value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("auth");
        C46463b.m146340d(C83202a.f343356a, false, 1, null).toJson(writer, customScalarAdapters, value.getAuth());
        writer.mo193593r0("version");
        C46463b.m146340d(C83205d.f343362a, false, 1, null).toJson(writer, customScalarAdapters, value.getVersion());
        writer.mo193593r0("channelOriginId");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getChannelOriginId());
    }
}
