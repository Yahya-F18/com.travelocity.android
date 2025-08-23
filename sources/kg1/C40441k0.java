package kg1;

import com.expedia.communications.navigation.CommunicationCenterScreenKt;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import jg1.UpdateConversationStateMutation;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.InterfaceC46460a;
import md0.k30;
import md0.m20;
import nd0.C54352k5;
import nd0.C54611r5;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: UpdateConversationStateMutation_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lkg1/k0;", "Lma/a;", "Ljg1/h$c;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ljg1/h$c;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ljg1/h$c;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "communication-center_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: kg1.k0 */
/* loaded from: classes17.dex */
public final class C40441k0 implements InterfaceC46460a<UpdateConversationStateMutation.UpdateConversationState> {

    /* renamed from: a */
    @NotNull
    public static final C40441k0 f157318a = new C40441k0();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q(CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG, "operationStatus", "state");

    /* renamed from: c */
    public static final int f157320c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public UpdateConversationStateMutation.UpdateConversationState fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        k30 k30VarFromJson = null;
        m20 m20VarFromJson = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                k30VarFromJson = C54611r5.f217011a.fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 2) {
                    break;
                }
                m20VarFromJson = C54352k5.f216749a.fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG);
            throw new KotlinNothingValueException();
        }
        if (k30VarFromJson == null) {
            C46471f.m146418a(reader, "operationStatus");
            throw new KotlinNothingValueException();
        }
        if (m20VarFromJson != null) {
            return new UpdateConversationStateMutation.UpdateConversationState(strFromJson, k30VarFromJson, m20VarFromJson);
        }
        C46471f.m146418a(reader, "state");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull UpdateConversationStateMutation.UpdateConversationState value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0(CommunicationCenterScreenKt.DEEPLINK_CONVERSATION_ARG);
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getConversationId());
        writer.mo193593r0("operationStatus");
        C54611r5.f217011a.toJson(writer, customScalarAdapters, value.getOperationStatus());
        writer.mo193593r0("state");
        C54352k5.f216749a.toJson(writer, customScalarAdapters, value.getState());
    }
}
