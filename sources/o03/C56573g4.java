package o03;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.C41062e;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46487n;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: IdentityResponseImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lo03/g4;", "Lma/a;", "Lo03/f4;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lo03/f4;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lo03/f4;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "networking_release"}, m122961k = 1, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: o03.g4 */
/* loaded from: classes3.dex */
public final class C56573g4 implements InterfaceC46460a<IdentityResponse> {

    /* renamed from: a */
    @NotNull
    public static final C56573g4 f224228a = new C56573g4();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41062e.m123518e("__typename");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public IdentityResponse fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        IdentitySuccessResponse identitySuccessResponseM176604a;
        IdentityErrorResponse identityErrorResponseM176290a;
        IdentityResendPasscodeSubmitResponse identityResendPasscodeSubmitResponseFromJson;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        IdentityRetrieveATOResponse identityRetrieveATOResponseM176537a = null;
        String strFromJson = null;
        while (reader.selectName(RESPONSE_NAMES) == 0) {
            strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
        }
        if (strFromJson == null) {
            throw new IllegalStateException("__typename was not found");
        }
        if (C46487n.m146445c(C46487n.m146453k("IdentitySuccessResponse"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            identitySuccessResponseM176604a = C56636l6.f224434a.fromJson(reader, customScalarAdapters);
        } else {
            identitySuccessResponseM176604a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("IdentityErrorResponse"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            identityErrorResponseM176290a = C56545e2.f224120a.fromJson(reader, customScalarAdapters);
        } else {
            identityErrorResponseM176290a = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("IdentityResendPasscodeSubmitResponse"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            identityResendPasscodeSubmitResponseFromJson = C56547e4.f224124a.fromJson(reader, customScalarAdapters);
        } else {
            identityResendPasscodeSubmitResponseFromJson = null;
        }
        if (C46487n.m146445c(C46487n.m146453k("IdentityRetrieveATOResponse"), customScalarAdapters.falseVariables, strFromJson, customScalarAdapters.deferredFragmentIdentifiers, null)) {
            reader.rewind();
            identityRetrieveATOResponseM176537a = C56610j4.f224367a.fromJson(reader, customScalarAdapters);
        }
        return new IdentityResponse(strFromJson, identitySuccessResponseM176604a, identityErrorResponseM176290a, identityResendPasscodeSubmitResponseFromJson, identityRetrieveATOResponseM176537a);
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull IdentityResponse value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        if (value.getIdentitySuccessResponse() != null) {
            C56636l6.f224434a.toJson(writer, customScalarAdapters, value.getIdentitySuccessResponse());
        }
        if (value.getIdentityErrorResponse() != null) {
            C56545e2.f224120a.toJson(writer, customScalarAdapters, value.getIdentityErrorResponse());
        }
        if (value.getIdentityResendPasscodeSubmitResponse() != null) {
            C56547e4.f224124a.toJson(writer, customScalarAdapters, value.getIdentityResendPasscodeSubmitResponse());
        }
        if (value.getIdentityRetrieveATOResponse() != null) {
            C56610j4.f224367a.toJson(writer, customScalarAdapters, value.getIdentityRetrieveATOResponse());
        }
    }
}
