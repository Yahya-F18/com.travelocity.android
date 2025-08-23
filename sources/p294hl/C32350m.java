package p294hl;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.onetrust.otpublishers.headless.Public.Keys.OTUXParamsKeys;
import gl.UpdateNotificationQuery;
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

/* compiled from: UpdateNotificationQuery_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lhl/m;", "Lma/a;", "Lgl/a$n;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lgl/a$n;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lgl/a$n;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hl.m */
/* loaded from: classes13.dex */
public final class C32350m implements InterfaceC46460a<UpdateNotificationQuery.OnRecommendedUpdateExperience> {

    /* renamed from: a */
    @NotNull
    public static final C32350m f121654a = new C32350m();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("header", "body", "impressionAnalytics", "updateButton", OTUXParamsKeys.OT_UX_CLOSE_BUTTON);

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public UpdateNotificationQuery.OnRecommendedUpdateExperience fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        UpdateNotificationQuery.Header header = null;
        UpdateNotificationQuery.Body body = null;
        String strFromJson = null;
        UpdateNotificationQuery.UpdateButton updateButton = null;
        UpdateNotificationQuery.CloseButton closeButton = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                header = (UpdateNotificationQuery.Header) C46463b.m146340d(C32347j.f121648a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                body = (UpdateNotificationQuery.Body) C46463b.m146340d(C32340c.f121634a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                updateButton = (UpdateNotificationQuery.UpdateButton) C46463b.m146340d(C32355r.f121664a, false, 1, null).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                closeButton = (UpdateNotificationQuery.CloseButton) C46463b.m146340d(C32344g.f121642a, false, 1, null).fromJson(reader, customScalarAdapters);
            }
        }
        if (header == null) {
            C46471f.m146418a(reader, "header");
            throw new KotlinNothingValueException();
        }
        if (body == null) {
            C46471f.m146418a(reader, "body");
            throw new KotlinNothingValueException();
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "impressionAnalytics");
            throw new KotlinNothingValueException();
        }
        if (updateButton == null) {
            C46471f.m146418a(reader, "updateButton");
            throw new KotlinNothingValueException();
        }
        if (closeButton != null) {
            return new UpdateNotificationQuery.OnRecommendedUpdateExperience(header, body, strFromJson, updateButton, closeButton);
        }
        C46471f.m146418a(reader, OTUXParamsKeys.OT_UX_CLOSE_BUTTON);
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull UpdateNotificationQuery.OnRecommendedUpdateExperience value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("header");
        C46463b.m146340d(C32347j.f121648a, false, 1, null).toJson(writer, customScalarAdapters, value.getHeader());
        writer.mo193593r0("body");
        C46463b.m146340d(C32340c.f121634a, false, 1, null).toJson(writer, customScalarAdapters, value.getBody());
        writer.mo193593r0("impressionAnalytics");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.getImpressionAnalytics());
        writer.mo193593r0("updateButton");
        C46463b.m146340d(C32355r.f121664a, false, 1, null).toJson(writer, customScalarAdapters, value.getUpdateButton());
        writer.mo193593r0(OTUXParamsKeys.OT_UX_CLOSE_BUTTON);
        C46463b.m146340d(C32344g.f121642a, false, 1, null).toJson(writer, customScalarAdapters, value.getCloseButton());
    }
}
