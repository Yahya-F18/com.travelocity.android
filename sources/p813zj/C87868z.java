package p813zj;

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
import md0.zg0;
import nd0.C54651s8;
import org.jetbrains.annotations.NotNull;
import p813zj.DirectFeedbackCallToAction;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: DirectFeedbackCallToActionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lzj/z;", "Lma/a;", "Lzj/w;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lzj/w;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lzj/w;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zj.z */
/* loaded from: classes13.dex */
public final class C87868z implements InterfaceC46460a<DirectFeedbackCallToAction> {

    /* renamed from: a */
    @NotNull
    public static final C87868z f363750a = new C87868z();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("promptId", "eager", "callToAction", "postSubmitDisplay", "contextValues", "sheetType");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public DirectFeedbackCallToAction fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Boolean bool;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        String strFromJson = null;
        DirectFeedbackCallToAction.CallToAction callToAction = null;
        DirectFeedbackCallToAction.PostSubmitDisplay postSubmitDisplay = null;
        List listFromJson = null;
        zg0 zg0Var = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                bool = boolFromJson;
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                bool = boolFromJson;
                callToAction = (DirectFeedbackCallToAction.CallToAction) C46463b.m146339c(C87840x.f363665a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                bool = boolFromJson;
                postSubmitDisplay = (DirectFeedbackCallToAction.PostSubmitDisplay) C46463b.m146338b(C46463b.m146339c(C87497a0.f362296a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 4) {
                bool = boolFromJson;
                listFromJson = C46463b.m146337a(C46463b.m146340d(C87854y.f363703a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 5) {
                    break;
                }
                bool = boolFromJson;
                zg0Var = (zg0) C46463b.m146338b(C54651s8.f217051a).fromJson(reader, customScalarAdapters);
            }
            boolFromJson = bool;
        }
        Boolean bool2 = boolFromJson;
        if (strFromJson == null) {
            C46471f.m146418a(reader, "promptId");
            throw new KotlinNothingValueException();
        }
        if (bool2 == null) {
            C46471f.m146418a(reader, "eager");
            throw new KotlinNothingValueException();
        }
        boolean zBooleanValue = bool2.booleanValue();
        if (callToAction == null) {
            C46471f.m146418a(reader, "callToAction");
            throw new KotlinNothingValueException();
        }
        if (listFromJson != null) {
            return new DirectFeedbackCallToAction(strFromJson, zBooleanValue, callToAction, postSubmitDisplay, listFromJson, zg0Var);
        }
        C46471f.m146418a(reader, "contextValues");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull DirectFeedbackCallToAction value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("promptId");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getPromptId());
        writer.mo193593r0("eager");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getEager()));
        writer.mo193593r0("callToAction");
        C46463b.m146339c(C87840x.f363665a, true).toJson(writer, customScalarAdapters, value.getCallToAction());
        writer.mo193593r0("postSubmitDisplay");
        C46463b.m146338b(C46463b.m146339c(C87497a0.f362296a, true)).toJson(writer, customScalarAdapters, value.getPostSubmitDisplay());
        writer.mo193593r0("contextValues");
        C46463b.m146337a(C46463b.m146340d(C87854y.f363703a, false, 1, null)).toJson(writer, customScalarAdapters, value.m276233b());
        writer.mo193593r0("sheetType");
        C46463b.m146338b(C54651s8.f217051a).toJson(writer, customScalarAdapters, value.getSheetType());
    }
}
