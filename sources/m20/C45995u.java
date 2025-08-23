package m20;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import l20.SocialShareButtonQuery;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import md0.sk3;
import nd0.C54010at;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: SocialShareButtonQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lm20/u;", "Lma/a;", "Ll20/b$k;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ll20/b$k;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ll20/b$k;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: m20.u */
/* loaded from: classes15.dex */
public final class C45995u implements InterfaceC46460a<SocialShareButtonQuery.SocialShareButton> {

    /* renamed from: a */
    @NotNull
    public static final C45995u f184878a = new C45995u();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "button", "clickAnalytics", "clientSideErrorToast", "strategy");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public SocialShareButtonQuery.SocialShareButton fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        SocialShareButtonQuery.Button button = null;
        SocialShareButtonQuery.ClickAnalytics clickAnalytics = null;
        SocialShareButtonQuery.ClientSideErrorToast clientSideErrorToast = null;
        sk3 sk3Var = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                button = (SocialShareButtonQuery.Button) C46463b.m146338b(C46463b.m146339c(C45987m.f184862a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                clickAnalytics = (SocialShareButtonQuery.ClickAnalytics) C46463b.m146338b(C46463b.m146339c(C45988n.f184864a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                clientSideErrorToast = (SocialShareButtonQuery.ClientSideErrorToast) C46463b.m146340d(C45989o.f184866a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                sk3Var = (sk3) C46463b.m146338b(C54010at.f216397a).fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "__typename");
            throw new KotlinNothingValueException();
        }
        if (clientSideErrorToast != null) {
            return new SocialShareButtonQuery.SocialShareButton(strFromJson, button, clickAnalytics, clientSideErrorToast, sk3Var);
        }
        C46471f.m146418a(reader, "clientSideErrorToast");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull SocialShareButtonQuery.SocialShareButton value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("button");
        C46463b.m146338b(C46463b.m146339c(C45987m.f184862a, true)).toJson(writer, customScalarAdapters, value.getButton());
        writer.mo193593r0("clickAnalytics");
        C46463b.m146338b(C46463b.m146339c(C45988n.f184864a, true)).toJson(writer, customScalarAdapters, value.getClickAnalytics());
        writer.mo193593r0("clientSideErrorToast");
        C46463b.m146340d(C45989o.f184866a, false, 1, null).toJson(writer, customScalarAdapters, value.getClientSideErrorToast());
        writer.mo193593r0("strategy");
        C46463b.m146338b(C54010at.f216397a).toJson(writer, customScalarAdapters, value.getStrategy());
    }
}
