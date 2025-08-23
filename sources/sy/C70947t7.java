package sy;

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
import sy.LodgingPolicyDialog;

/* compiled from: LodgingPolicyDialogImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lsy/t7;", "Lma/a;", "Lsy/s7;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lsy/s7;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lsy/s7;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: sy.t7 */
/* loaded from: classes15.dex */
public final class C70947t7 implements InterfaceC46460a<LodgingPolicyDialog> {

    /* renamed from: a */
    @NotNull
    public static final C70947t7 f284448a = new C70947t7();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("analyticsPayload", "policyContent", "trigger", "toolbar");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public LodgingPolicyDialog fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String str = null;
        LodgingPolicyDialog.PolicyContent policyContent = null;
        LodgingPolicyDialog.Trigger trigger = null;
        LodgingPolicyDialog.Toolbar toolbar = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                str = (String) C46463b.m146338b(C46463b.f186407a).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                policyContent = (LodgingPolicyDialog.PolicyContent) C46463b.m146339c(C70984u7.f284567a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                trigger = (LodgingPolicyDialog.Trigger) C46463b.m146339c(C71058w7.f284816a, true).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 3) {
                    break;
                }
                toolbar = (LodgingPolicyDialog.Toolbar) C46463b.m146338b(C46463b.m146339c(C71021v7.f284706a, true)).fromJson(reader, customScalarAdapters);
            }
        }
        if (policyContent == null) {
            C46471f.m146418a(reader, "policyContent");
            throw new KotlinNothingValueException();
        }
        if (trigger != null) {
            return new LodgingPolicyDialog(str, policyContent, trigger, toolbar);
        }
        C46471f.m146418a(reader, "trigger");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull LodgingPolicyDialog value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("analyticsPayload");
        C46463b.m146338b(C46463b.f186407a).toJson(writer, customScalarAdapters, value.getAnalyticsPayload());
        writer.mo193593r0("policyContent");
        C46463b.m146339c(C70984u7.f284567a, true).toJson(writer, customScalarAdapters, value.getPolicyContent());
        writer.mo193593r0("trigger");
        C46463b.m146339c(C71058w7.f284816a, true).toJson(writer, customScalarAdapters, value.getTrigger());
        writer.mo193593r0("toolbar");
        C46463b.m146338b(C46463b.m146339c(C71021v7.f284706a, true)).toJson(writer, customScalarAdapters, value.getToolbar());
    }
}
