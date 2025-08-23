package re;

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
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ErrorLocalizationFragmentImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/zu;", "Lma/a;", "Lre/yu;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/yu;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/yu;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "virtual-agent_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.zu */
/* loaded from: classes13.dex */
public final class C65298zu implements InterfaceC46460a<ErrorLocalizationFragment> {

    /* renamed from: a */
    @NotNull
    public static final C65298zu f261614a = new C65298zu();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("lostConnection", "refreshOrTryLater", "havingTroubleLoading", "refreshOrReconnect", "refreshToContinue", "sessionExpired", "somethingWentWrong", "tryToReconnect", "technicalProblem", "exitChatLine1", "exitChatLine2", "seemOffline", "checkConnection", "unsupprtedCardError", "removeExcessCharacters", "removeSingleExcessCharacter");

    /* renamed from: c */
    public static final int f261616c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ErrorLocalizationFragment fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        String strFromJson5 = null;
        String strFromJson6 = null;
        String strFromJson7 = null;
        String strFromJson8 = null;
        String strFromJson9 = null;
        String strFromJson10 = null;
        String strFromJson11 = null;
        String strFromJson12 = null;
        String strFromJson13 = null;
        String strFromJson14 = null;
        String strFromJson15 = null;
        String strFromJson16 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson3 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    strFromJson4 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    strFromJson5 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson6 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson7 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    strFromJson8 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    strFromJson9 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    strFromJson10 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    strFromJson11 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 11:
                    strFromJson12 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 12:
                    strFromJson13 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 13:
                    strFromJson14 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 14:
                    strFromJson15 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 15:
                    strFromJson16 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "lostConnection");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson2 == null) {
                        C46471f.m146418a(reader, "refreshOrTryLater");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson3 == null) {
                        C46471f.m146418a(reader, "havingTroubleLoading");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson4 == null) {
                        C46471f.m146418a(reader, "refreshOrReconnect");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson5 == null) {
                        C46471f.m146418a(reader, "refreshToContinue");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson6 == null) {
                        C46471f.m146418a(reader, "sessionExpired");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson7 == null) {
                        C46471f.m146418a(reader, "somethingWentWrong");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson8 == null) {
                        C46471f.m146418a(reader, "tryToReconnect");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson9 == null) {
                        C46471f.m146418a(reader, "technicalProblem");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson10 == null) {
                        C46471f.m146418a(reader, "exitChatLine1");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson11 == null) {
                        C46471f.m146418a(reader, "exitChatLine2");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson12 == null) {
                        C46471f.m146418a(reader, "seemOffline");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson13 == null) {
                        C46471f.m146418a(reader, "checkConnection");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson14 == null) {
                        C46471f.m146418a(reader, "unsupprtedCardError");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson15 == null) {
                        C46471f.m146418a(reader, "removeExcessCharacters");
                        throw new KotlinNothingValueException();
                    }
                    if (strFromJson16 != null) {
                        return new ErrorLocalizationFragment(strFromJson, strFromJson2, strFromJson3, strFromJson4, strFromJson5, strFromJson6, strFromJson7, strFromJson8, strFromJson9, strFromJson10, strFromJson11, strFromJson12, strFromJson13, strFromJson14, strFromJson15, strFromJson16);
                    }
                    C46471f.m146418a(reader, "removeSingleExcessCharacter");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ErrorLocalizationFragment value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("lostConnection");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getLostConnection());
        writer.mo193593r0("refreshOrTryLater");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getRefreshOrTryLater());
        writer.mo193593r0("havingTroubleLoading");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getHavingTroubleLoading());
        writer.mo193593r0("refreshOrReconnect");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getRefreshOrReconnect());
        writer.mo193593r0("refreshToContinue");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getRefreshToContinue());
        writer.mo193593r0("sessionExpired");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getSessionExpired());
        writer.mo193593r0("somethingWentWrong");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getSomethingWentWrong());
        writer.mo193593r0("tryToReconnect");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getTryToReconnect());
        writer.mo193593r0("technicalProblem");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getTechnicalProblem());
        writer.mo193593r0("exitChatLine1");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getExitChatLine1());
        writer.mo193593r0("exitChatLine2");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getExitChatLine2());
        writer.mo193593r0("seemOffline");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getSeemOffline());
        writer.mo193593r0("checkConnection");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getCheckConnection());
        writer.mo193593r0("unsupprtedCardError");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getUnsupprtedCardError());
        writer.mo193593r0("removeExcessCharacters");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getRemoveExcessCharacters());
        writer.mo193593r0("removeSingleExcessCharacter");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getRemoveSingleExcessCharacter());
    }
}
