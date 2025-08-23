package p383kl;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.DialogElement;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import p353jl.TriviaStartMutation;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: TriviaStartMutation_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkl/a1;", "Lma/a;", "Ljl/i$l;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ljl/i$l;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ljl/i$l;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "engagement_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kl.a1 */
/* loaded from: classes13.dex */
public final class C40684a1 implements InterfaceC46460a<TriviaStartMutation.Question> {

    /* renamed from: a */
    @NotNull
    public static final C40684a1 f158320a = new C40684a1();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("navigation", DialogElement.JSON_PROPERTY_CLOSE_ACTION, "id", "heading", TextNodeElement.JSON_PROPERTY_TEXT, "time", "timesUpText", "primaryButton", "possibleAnswers");

    /* renamed from: c */
    public static final int f158322c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public TriviaStartMutation.Question fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        TriviaStartMutation.Navigation navigation = null;
        TriviaStartMutation.CloseAction closeAction = null;
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        Integer numFromJson = null;
        String strFromJson4 = null;
        TriviaStartMutation.PrimaryButton primaryButton = null;
        List list = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    navigation = (TriviaStartMutation.Navigation) C46463b.m146338b(C46463b.m146339c(C40743x0.f158477a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    closeAction = (TriviaStartMutation.CloseAction) C46463b.m146338b(C46463b.m146340d(C40737u0.f158459a, false, 1, null)).fromJson(reader, customScalarAdapters);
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
                    numFromJson = C46463b.f186417k.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    primaryButton = (TriviaStartMutation.PrimaryButton) C46463b.m146338b(C46463b.m146339c(C40747z0.f158489a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C40745y0.f158483a, false, 1, null))).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    return new TriviaStartMutation.Question(navigation, closeAction, strFromJson, strFromJson2, strFromJson3, numFromJson, strFromJson4, primaryButton, list);
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull TriviaStartMutation.Question value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("navigation");
        C46463b.m146338b(C46463b.m146339c(C40743x0.f158477a, true)).toJson(writer, customScalarAdapters, value.getNavigation());
        writer.mo193593r0(DialogElement.JSON_PROPERTY_CLOSE_ACTION);
        C46463b.m146338b(C46463b.m146340d(C40737u0.f158459a, false, 1, null)).toJson(writer, customScalarAdapters, value.getCloseAction());
        writer.mo193593r0("id");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getId());
        writer.mo193593r0("heading");
        c46496r0.toJson(writer, customScalarAdapters, value.getHeading());
        writer.mo193593r0(TextNodeElement.JSON_PROPERTY_TEXT);
        c46496r0.toJson(writer, customScalarAdapters, value.getText());
        writer.mo193593r0("time");
        C46463b.f186417k.toJson(writer, customScalarAdapters, value.getTime());
        writer.mo193593r0("timesUpText");
        c46496r0.toJson(writer, customScalarAdapters, value.getTimesUpText());
        writer.mo193593r0("primaryButton");
        C46463b.m146338b(C46463b.m146339c(C40747z0.f158489a, true)).toJson(writer, customScalarAdapters, value.getPrimaryButton());
        writer.mo193593r0("possibleAnswers");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C40745y0.f158483a, false, 1, null))).toJson(writer, customScalarAdapters, value.m110812e());
    }
}
