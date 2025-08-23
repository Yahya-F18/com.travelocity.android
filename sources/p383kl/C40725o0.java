package p383kl;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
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
import p353jl.TriviaHowToQuery;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: TriviaHowToQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkl/o0;", "Lma/a;", "Ljl/h$j;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ljl/h$j;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ljl/h$j;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kl.o0 */
/* loaded from: classes13.dex */
public final class C40725o0 implements InterfaceC46460a<TriviaHowToQuery.TriviaHowTo> {

    /* renamed from: a */
    @NotNull
    public static final C40725o0 f158429a = new C40725o0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("clientSideAnalytics", "heading", "actionStart", "serverSideErrorDialog", "clientSideErrorDialog", "instructions", DialogElement.JSON_PROPERTY_CLOSE_ACTION);

    /* renamed from: c */
    public static final int f158431c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TriviaHowToQuery.TriviaHowTo fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TriviaHowToQuery.ClientSideAnalytics clientSideAnalytics = null;
        String strFromJson = null;
        TriviaHowToQuery.ActionStart actionStart = null;
        TriviaHowToQuery.ServerSideErrorDialog serverSideErrorDialog = null;
        TriviaHowToQuery.ClientSideErrorDialog clientSideErrorDialog = null;
        TriviaHowToQuery.Instructions instructions = null;
        TriviaHowToQuery.CloseAction closeAction = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    clientSideAnalytics = (TriviaHowToQuery.ClientSideAnalytics) C46463b.m146339c(C40704h0.f158370a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    actionStart = (TriviaHowToQuery.ActionStart) C46463b.m146339c(C40701g0.f158361a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    serverSideErrorDialog = (TriviaHowToQuery.ServerSideErrorDialog) C46463b.m146338b(C46463b.m146339c(C40722n0.f158424a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    clientSideErrorDialog = (TriviaHowToQuery.ClientSideErrorDialog) C46463b.m146339c(C40707i0.f158379a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    instructions = (TriviaHowToQuery.Instructions) C46463b.m146340d(C40716l0.f158406a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    closeAction = (TriviaHowToQuery.CloseAction) C46463b.m146338b(C46463b.m146339c(C40710j0.f158388a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (clientSideAnalytics == null) {
                        C46471f.m146418a(reader, "clientSideAnalytics");
                        throw new KotlinNothingValueException();
                    }
                    if (actionStart == null) {
                        C46471f.m146418a(reader, "actionStart");
                        throw new KotlinNothingValueException();
                    }
                    if (clientSideErrorDialog == null) {
                        C46471f.m146418a(reader, "clientSideErrorDialog");
                        throw new KotlinNothingValueException();
                    }
                    if (instructions != null) {
                        return new TriviaHowToQuery.TriviaHowTo(clientSideAnalytics, strFromJson, actionStart, serverSideErrorDialog, clientSideErrorDialog, instructions, closeAction);
                    }
                    C46471f.m146418a(reader, "instructions");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TriviaHowToQuery.TriviaHowTo value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("clientSideAnalytics");
        C46463b.m146339c(C40704h0.f158370a, true).toJson(writer, customScalarAdapters, value.getClientSideAnalytics());
        writer.mo193593r0("heading");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0("actionStart");
        C46463b.m146339c(C40701g0.f158361a, true).toJson(writer, customScalarAdapters, value.getActionStart());
        writer.mo193593r0("serverSideErrorDialog");
        C46463b.m146338b(C46463b.m146339c(C40722n0.f158424a, true)).toJson(writer, customScalarAdapters, value.getServerSideErrorDialog());
        writer.mo193593r0("clientSideErrorDialog");
        C46463b.m146339c(C40707i0.f158379a, true).toJson(writer, customScalarAdapters, value.getClientSideErrorDialog());
        writer.mo193593r0("instructions");
        C46463b.m146340d(C40716l0.f158406a, false, 1, null).toJson(writer, customScalarAdapters, value.getInstructions());
        writer.mo193593r0(DialogElement.JSON_PROPERTY_CLOSE_ACTION);
        C46463b.m146338b(C46463b.m146339c(C40710j0.f158388a, true)).toJson(writer, customScalarAdapters, value.getCloseAction());
    }
}
