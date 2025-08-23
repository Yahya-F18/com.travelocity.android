package de;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import de.CouponRedemption;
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

/* compiled from: CouponRedemptionImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lde/i;", "Lma/a;", "Lde/f;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lde/f;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lde/f;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "checkout_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: de.i */
/* loaded from: classes12.dex */
public final class C21660i implements InterfaceC46460a<CouponRedemption> {

    /* renamed from: a */
    @NotNull
    public static final C21660i f74928a = new C21660i();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("appliedCoupon", "callToAction", "dialog", "signals", "fallBack", "serverSignals", "isModuleApplicable", "toastMessage", "success");

    /* renamed from: c */
    public static final int f74930c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public CouponRedemption fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Boolean bool;
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        Boolean boolFromJson2 = null;
        CouponRedemption.AppliedCoupon appliedCoupon = null;
        CouponRedemption.CallToAction callToAction = null;
        CouponRedemption.Dialog dialog = null;
        List listFromJson = null;
        List listFromJson2 = null;
        List listFromJson3 = null;
        String strFromJson = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    bool = boolFromJson2;
                    appliedCoupon = (CouponRedemption.AppliedCoupon) C46463b.m146338b(C46463b.m146339c(C21658g.f74922a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    bool = boolFromJson2;
                    callToAction = (CouponRedemption.CallToAction) C46463b.m146338b(C46463b.m146339c(C21659h.f74925a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    bool = boolFromJson2;
                    dialog = (CouponRedemption.Dialog) C46463b.m146338b(C46463b.m146339c(C21661j.f74931a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    bool = boolFromJson2;
                    listFromJson = C46463b.m146337a(C46463b.m146339c(C21664m.f74940a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    bool = boolFromJson2;
                    listFromJson2 = C46463b.m146337a(C46463b.m146339c(C21662k.f74934a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    bool = boolFromJson2;
                    listFromJson3 = C46463b.m146337a(C46463b.m146339c(C21663l.f74937a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    continue;
                case 7:
                    bool = boolFromJson2;
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    boolFromJson2 = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    continue;
                default:
                    Boolean bool2 = boolFromJson2;
                    if (listFromJson == null) {
                        C46471f.m146418a(reader, "signals");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson2 == null) {
                        C46471f.m146418a(reader, "fallBack");
                        throw new KotlinNothingValueException();
                    }
                    if (listFromJson3 == null) {
                        C46471f.m146418a(reader, "serverSignals");
                        throw new KotlinNothingValueException();
                    }
                    if (boolFromJson == null) {
                        C46471f.m146418a(reader, "isModuleApplicable");
                        throw new KotlinNothingValueException();
                    }
                    boolean zBooleanValue = boolFromJson.booleanValue();
                    if (bool2 != null) {
                        return new CouponRedemption(appliedCoupon, callToAction, dialog, listFromJson, listFromJson2, listFromJson3, zBooleanValue, strFromJson, bool2.booleanValue());
                    }
                    C46471f.m146418a(reader, "success");
                    throw new KotlinNothingValueException();
            }
            boolFromJson2 = bool;
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull CouponRedemption value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("appliedCoupon");
        C46463b.m146338b(C46463b.m146339c(C21658g.f74922a, true)).toJson(writer, customScalarAdapters, value.getAppliedCoupon());
        writer.mo193593r0("callToAction");
        C46463b.m146338b(C46463b.m146339c(C21659h.f74925a, true)).toJson(writer, customScalarAdapters, value.getCallToAction());
        writer.mo193593r0("dialog");
        C46463b.m146338b(C46463b.m146339c(C21661j.f74931a, true)).toJson(writer, customScalarAdapters, value.getDialog());
        writer.mo193593r0("signals");
        C46463b.m146337a(C46463b.m146339c(C21664m.f74940a, true)).toJson(writer, customScalarAdapters, value.m63613f());
        writer.mo193593r0("fallBack");
        C46463b.m146337a(C46463b.m146339c(C21662k.f74934a, true)).toJson(writer, customScalarAdapters, value.m63611d());
        writer.mo193593r0("serverSignals");
        C46463b.m146337a(C46463b.m146339c(C21663l.f74937a, true)).toJson(writer, customScalarAdapters, value.m63612e());
        writer.mo193593r0("isModuleApplicable");
        InterfaceC46460a<Boolean> interfaceC46460a = C46463b.f186412f;
        interfaceC46460a.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getIsModuleApplicable()));
        writer.mo193593r0("toastMessage");
        C46463b.f186415i.toJson(writer, customScalarAdapters, value.getToastMessage());
        writer.mo193593r0("success");
        interfaceC46460a.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getSuccess()));
    }
}
