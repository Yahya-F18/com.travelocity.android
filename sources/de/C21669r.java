package de;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import de.CouponRedemptionView;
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

/* compiled from: CouponRedemptionViewImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lde/r;", "Lma/a;", "Lde/n$d;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lde/n$d;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lde/n$d;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: de.r */
/* loaded from: classes12.dex */
public final class C21669r implements InterfaceC46460a<CouponRedemptionView.CodeEntry> {

    /* renamed from: a */
    @NotNull
    public static final C21669r f74983a = new C21669r();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("tabId", "applyV2", "couponCodeInput", "signIn", "noCouponCodeEnteredMessage");

    /* renamed from: c */
    public static final int f74985c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CouponRedemptionView.CodeEntry fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        CouponRedemptionView.ApplyV21 applyV21 = null;
        CouponRedemptionView.CouponCodeInput couponCodeInput = null;
        CouponRedemptionView.SignIn signIn = null;
        String strFromJson2 = null;
        while (true) {
            int iSelectName = reader.selectName(RESPONSE_NAMES);
            if (iSelectName == 0) {
                strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 1) {
                applyV21 = (CouponRedemptionView.ApplyV21) C46463b.m146339c(C21667p.f74977a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 2) {
                couponCodeInput = (CouponRedemptionView.CouponCodeInput) C46463b.m146339c(C21671t.f74989a, true).fromJson(reader, customScalarAdapters);
            } else if (iSelectName == 3) {
                signIn = (CouponRedemptionView.SignIn) C46463b.m146338b(C46463b.m146339c(C21674w.f74998a, true)).fromJson(reader, customScalarAdapters);
            } else {
                if (iSelectName != 4) {
                    break;
                }
                strFromJson2 = C46463b.f186407a.fromJson(reader, customScalarAdapters);
            }
        }
        if (strFromJson == null) {
            C46471f.m146418a(reader, "tabId");
            throw new KotlinNothingValueException();
        }
        if (applyV21 == null) {
            C46471f.m146418a(reader, "applyV2");
            throw new KotlinNothingValueException();
        }
        if (couponCodeInput == null) {
            C46471f.m146418a(reader, "couponCodeInput");
            throw new KotlinNothingValueException();
        }
        if (strFromJson2 != null) {
            return new CouponRedemptionView.CodeEntry(strFromJson, applyV21, couponCodeInput, signIn, strFromJson2);
        }
        C46471f.m146418a(reader, "noCouponCodeEnteredMessage");
        throw new KotlinNothingValueException();
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CouponRedemptionView.CodeEntry value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("tabId");
        InterfaceC46460a<String> interfaceC46460a = C46463b.f186407a;
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getTabId());
        writer.mo193593r0("applyV2");
        C46463b.m146339c(C21667p.f74977a, true).toJson(writer, customScalarAdapters, value.getApplyV2());
        writer.mo193593r0("couponCodeInput");
        C46463b.m146339c(C21671t.f74989a, true).toJson(writer, customScalarAdapters, value.getCouponCodeInput());
        writer.mo193593r0("signIn");
        C46463b.m146338b(C46463b.m146339c(C21674w.f74998a, true)).toJson(writer, customScalarAdapters, value.getSignIn());
        writer.mo193593r0("noCouponCodeEnteredMessage");
        interfaceC46460a.toJson(writer, customScalarAdapters, value.getNoCouponCodeEnteredMessage());
    }
}
