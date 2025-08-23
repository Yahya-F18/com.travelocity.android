package nd0;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.salesforce.marketingcloud.storage.p158db.C20314k;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import ma.AbstractC46506w0;
import ma.C46463b;
import ma.C46466c0;
import ma.InterfaceC46460a;
import md0.ConversationInitializationConfigsInput;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ConversationInitializationConfigsInput_InputAdapter.kt */
@Metadata(m122959d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010¨\u0006\u0011"}, m122960d2 = {"Lnd0/e6;", "Lma/a;", "Lmd0/z40;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lmd0/z40;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lmd0/z40;)V", "bex-api-schema_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: nd0.e6 */
/* loaded from: classes17.dex */
public final class C54133e6 implements InterfaceC46460a<ConversationInitializationConfigsInput> {

    /* renamed from: a */
    @NotNull
    public static final C54133e6 f216524a = new C54133e6();

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ConversationInitializationConfigsInput fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        throw new IllegalStateException("Input type used in output position");
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ConversationInitializationConfigsInput value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        if (value.m163211a() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0(C20314k.a.f69536h);
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54060c6.f216449a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m163211a());
        }
        if (value.m163212b() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("conversation");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54170f6.f216562a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m163212b());
        }
        if (value.m163213c() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("conversationAttributes");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(b00.f216406a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m163213c());
        }
        if (value.m163214d() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("conversationType");
            C46463b.m146341e(C46463b.m146338b(C54316j6.f216712a)).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m163214d());
        }
        if (value.m163215e() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("forceNewConversation");
            C46463b.m146341e(C46463b.f186418l).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m163215e());
        }
        if (value.m163216f() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("intentPayload");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146337a(C46463b.m146340d(C54721u4.f217121a, false, 1, null)))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m163216f());
        }
        writer.mo193593r0("mode");
        C54244h6.f216638a.toJson(writer, customScalarAdapters, value.getMode());
        if (value.m163218h() instanceof AbstractC46506w0.Present) {
            writer.mo193593r0("participant");
            C46463b.m146341e(C46463b.m146338b(C46463b.m146340d(C54224gn.f216617a, false, 1, null))).toJson(writer, customScalarAdapters, (AbstractC46506w0.Present) value.m163218h());
        }
    }
}
