package o03;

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
import o03.IdentityOneTapSelection;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: IdentityOneTapSelectionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lo03/q3;", "Lma/a;", "Lo03/m3;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lo03/m3;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lo03/m3;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: o03.q3 */
/* loaded from: classes3.dex */
public final class C56693q3 implements InterfaceC46460a<IdentityOneTapSelection> {

    /* renamed from: a */
    @NotNull
    public static final C56693q3 f224627a = new C56693q3();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("emailInputId", "googleSocialButtonId", "submitAction", "submitButtonId", "clientSideImpressionEventAnalytics", "cancelAnalytics", "inputIdsMapping", "clientFailureAnalytics");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public IdentityOneTapSelection fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        IdentityOneTapSelection.SubmitAction submitAction = null;
        String strFromJson3 = null;
        IdentityOneTapSelection.ClientSideImpressionEventAnalytics clientSideImpressionEventAnalytics = null;
        IdentityOneTapSelection.CancelAnalytics cancelAnalytics = null;
        IdentityOneTapSelection.InputIdsMapping inputIdsMapping = null;
        IdentityOneTapSelection.ClientFailureAnalytics clientFailureAnalytics = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    submitAction = (IdentityOneTapSelection.SubmitAction) C46463b.m146339c(C56717s3.f224690a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    clientSideImpressionEventAnalytics = (IdentityOneTapSelection.ClientSideImpressionEventAnalytics) C46463b.m146339c(C56681p3.f224597a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    cancelAnalytics = (IdentityOneTapSelection.CancelAnalytics) C46463b.m146339c(C56657n3.f224500a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    inputIdsMapping = (IdentityOneTapSelection.InputIdsMapping) C46463b.m146338b(C46463b.m146339c(C56705r3.f224660a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    clientFailureAnalytics = (IdentityOneTapSelection.ClientFailureAnalytics) C46463b.m146339c(C56669o3.f224542a, true).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "emailInputId");
                        throw new KotlinNothingValueException();
                    }
                    if (submitAction == null) {
                        C46471f.m146418a(reader, "submitAction");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson3 == null) {
                        C46471f.m146418a(reader, "submitButtonId");
                        throw new KotlinNothingValueException();
                    }
                    if (clientSideImpressionEventAnalytics == null) {
                        C46471f.m146418a(reader, "clientSideImpressionEventAnalytics");
                        throw new KotlinNothingValueException();
                    }
                    if (cancelAnalytics == null) {
                        C46471f.m146418a(reader, "cancelAnalytics");
                        throw new KotlinNothingValueException();
                    }
                    if (clientFailureAnalytics != null) {
                        return new IdentityOneTapSelection(strFromJson, strFromJson2, submitAction, strFromJson3, clientSideImpressionEventAnalytics, cancelAnalytics, inputIdsMapping, clientFailureAnalytics);
                    }
                    C46471f.m146418a(reader, "clientFailureAnalytics");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull IdentityOneTapSelection value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("emailInputId");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getEmailInputId());
        writer.mo193593r0("googleSocialButtonId");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getGoogleSocialButtonId());
        writer.mo193593r0("submitAction");
        C46463b.m146339c(C56717s3.f224690a, true).toJson(writer, customScalarAdapters, value.getSubmitAction());
        writer.mo193593r0("submitButtonId");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getSubmitButtonId());
        writer.mo193593r0("clientSideImpressionEventAnalytics");
        C46463b.m146339c(C56681p3.f224597a, true).toJson(writer, customScalarAdapters, value.getClientSideImpressionEventAnalytics());
        writer.mo193593r0("cancelAnalytics");
        C46463b.m146339c(C56657n3.f224500a, true).toJson(writer, customScalarAdapters, value.getCancelAnalytics());
        writer.mo193593r0("inputIdsMapping");
        C46463b.m146338b(C46463b.m146339c(C56705r3.f224660a, true)).toJson(writer, customScalarAdapters, value.getInputIdsMapping());
        writer.mo193593r0("clientFailureAnalytics");
        C46463b.m146339c(C56669o3.f224542a, true).toJson(writer, customScalarAdapters, value.getClientFailureAnalytics());
    }
}
