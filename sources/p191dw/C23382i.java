package p191dw;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.google.android.gms.common.Scopes;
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
import p191dw.AuthenticateUsingSocialSDKSuccessResponse;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: AuthenticateUsingSocialSDKSuccessResponseImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Ldw/i;", "Lma/a;", "Ldw/h;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Ldw/h;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Ldw/h;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "identity_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: dw.i */
/* loaded from: classes15.dex */
public final class C23382i implements InterfaceC46460a<AuthenticateUsingSocialSDKSuccessResponse> {

    /* renamed from: a */
    @NotNull
    public static final C23382i f81657a = new C23382i();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("success", "loyaltyMembershipInfo", Scopes.PROFILE, "redirectionContext", "outcomeAnalytics");

    /* renamed from: c */
    public static final int f81659c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public AuthenticateUsingSocialSDKSuccessResponse fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        AuthenticateUsingSocialSDKSuccessResponse.LoyaltyMembershipInfo loyaltyMembershipInfo = null;
        AuthenticateUsingSocialSDKSuccessResponse.Profile profile = null;
        AuthenticateUsingSocialSDKSuccessResponse.RedirectionContext redirectionContext = null;
        List list = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                loyaltyMembershipInfo = (AuthenticateUsingSocialSDKSuccessResponse.LoyaltyMembershipInfo) C46463b.m146338b(C46463b.m146339c(C23393j.f81697a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                profile = (AuthenticateUsingSocialSDKSuccessResponse.Profile) C46463b.m146338b(C46463b.m146339c(C23415l.f81834a, true)).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                redirectionContext = (AuthenticateUsingSocialSDKSuccessResponse.RedirectionContext) C46463b.m146338b(C46463b.m146340d(C23426m.f81876a, false, 1, null)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C23404k.f81740a, true))).fromJson(reader, customScalarAdapters);
            }
        }
        if (boolFromJson != null) {
            return new AuthenticateUsingSocialSDKSuccessResponse(boolFromJson.booleanValue(), loyaltyMembershipInfo, profile, redirectionContext, list);
        }
        C46471f.m146418a(reader, "success");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull AuthenticateUsingSocialSDKSuccessResponse value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("success");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getSuccess()));
        writer.mo193593r0("loyaltyMembershipInfo");
        C46463b.m146338b(C46463b.m146339c(C23393j.f81697a, true)).toJson(writer, customScalarAdapters, value.getLoyaltyMembershipInfo());
        writer.mo193593r0(Scopes.PROFILE);
        C46463b.m146338b(C46463b.m146339c(C23415l.f81834a, true)).toJson(writer, customScalarAdapters, value.getProfile());
        writer.mo193593r0("redirectionContext");
        C46463b.m146338b(C46463b.m146340d(C23426m.f81876a, false, 1, null)).toJson(writer, customScalarAdapters, value.getRedirectionContext());
        writer.mo193593r0("outcomeAnalytics");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C23404k.f81740a, true))).toJson(writer, customScalarAdapters, value.m68560b());
    }
}
