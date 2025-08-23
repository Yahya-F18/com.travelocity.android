package p383kl;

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
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p353jl.TriviaSubmitMutation;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: TriviaSubmitMutation_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkl/m1;", "Lma/a;", "Ljl/j$i;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ljl/j$i;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ljl/j$i;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kl.m1 */
/* loaded from: classes13.dex */
public final class C40720m1 implements InterfaceC46460a<TriviaSubmitMutation.TriviaSubmit> {

    /* renamed from: a */
    @NotNull
    public static final C40720m1 f158418a = new C40720m1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("clientSideAnalytics", "logo", "heading", "subheading", "description", "serverSideErrorDialog", "clientSideErrorDialog", "primaryButton", "secondaryButton");

    /* renamed from: c */
    public static final int f158420c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TriviaSubmitMutation.TriviaSubmit fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TriviaSubmitMutation.ClientSideAnalytics clientSideAnalytics = null;
        TriviaSubmitMutation.Logo logo = null;
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        TriviaSubmitMutation.ServerSideErrorDialog serverSideErrorDialog = null;
        TriviaSubmitMutation.ClientSideErrorDialog clientSideErrorDialog = null;
        TriviaSubmitMutation.PrimaryButton primaryButton = null;
        TriviaSubmitMutation.SecondaryButton secondaryButton = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    clientSideAnalytics = (TriviaSubmitMutation.ClientSideAnalytics) C46463b.m146339c(C40699f1.f158355a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    logo = (TriviaSubmitMutation.Logo) C46463b.m146339c(C40708i1.f158382a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    serverSideErrorDialog = (TriviaSubmitMutation.ServerSideErrorDialog) C46463b.m146338b(C46463b.m146339c(C40717l1.f158409a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    clientSideErrorDialog = (TriviaSubmitMutation.ClientSideErrorDialog) C46463b.m146339c(C40702g1.f158364a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    primaryButton = (TriviaSubmitMutation.PrimaryButton) C46463b.m146338b(C46463b.m146339c(C40711j1.f158391a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    secondaryButton = (TriviaSubmitMutation.SecondaryButton) C46463b.m146338b(C46463b.m146339c(C40714k1.f158400a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (clientSideAnalytics == null) {
                        C46471f.m146418a(reader, "clientSideAnalytics");
                        throw new KotlinNothingValueException();
                    }
                    if (logo == null) {
                        C46471f.m146418a(reader, "logo");
                        throw new KotlinNothingValueException();
                    }
                    if (clientSideErrorDialog != null) {
                        return new TriviaSubmitMutation.TriviaSubmit(clientSideAnalytics, logo, strFromJson, strFromJson2, strFromJson3, serverSideErrorDialog, clientSideErrorDialog, primaryButton, secondaryButton);
                    }
                    C46471f.m146418a(reader, "clientSideErrorDialog");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TriviaSubmitMutation.TriviaSubmit value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("clientSideAnalytics");
        C46463b.m146339c(C40699f1.f158355a, true).toJson(writer, customScalarAdapters, value.getClientSideAnalytics());
        writer.mo193593r0("logo");
        C46463b.m146339c(C40708i1.f158382a, true).toJson(writer, customScalarAdapters, value.getLogo());
        writer.mo193593r0("heading");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("subheading");
        c46496r0.toJson(writer, customScalarAdapters, value.getSubheading());
        writer.mo193593r0("description");
        c46496r0.toJson(writer, customScalarAdapters, value.getDescription());
        writer.mo193593r0("serverSideErrorDialog");
        C46463b.m146338b(C46463b.m146339c(C40717l1.f158409a, true)).toJson(writer, customScalarAdapters, value.getServerSideErrorDialog());
        writer.mo193593r0("clientSideErrorDialog");
        C46463b.m146339c(C40702g1.f158364a, true).toJson(writer, customScalarAdapters, value.getClientSideErrorDialog());
        writer.mo193593r0("primaryButton");
        C46463b.m146338b(C46463b.m146339c(C40711j1.f158391a, true)).toJson(writer, customScalarAdapters, value.getPrimaryButton());
        writer.mo193593r0("secondaryButton");
        C46463b.m146338b(C46463b.m146339c(C40714k1.f158400a, true)).toJson(writer, customScalarAdapters, value.getSecondaryButton());
    }
}
