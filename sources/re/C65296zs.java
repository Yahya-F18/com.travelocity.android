package re;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.collections.C41063f;
import kotlin.jvm.internal.Intrinsics;
import ma.C46463b;
import ma.C46466c0;
import ma.C46471f;
import ma.C46496r0;
import ma.InterfaceC46460a;
import org.jetbrains.annotations.NotNull;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;
import re.EgdsCreditCardApplicationNumberInputField;

/* compiled from: EgdsCreditCardApplicationNumberInputFieldImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÇ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lre/zs;", "Lma/a;", "Lre/ys;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lre/ys;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lre/ys;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: re.zs */
/* loaded from: classes13.dex */
public final class C65296zs implements InterfaceC46460a<EgdsCreditCardApplicationNumberInputField> {

    /* renamed from: a */
    @NotNull
    public static final C65296zs f261608a = new C65296zs();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("title", "value", "placeholder", "required", "readOnly", "errorMessage", "instructions", "egdsElementId", "validations", "rightIcon", "leftIcon");

    /* renamed from: c */
    public static final int f261610c = 8;

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public EgdsCreditCardApplicationNumberInputField fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Boolean boolFromJson = null;
        String strFromJson = null;
        String strFromJson2 = null;
        String strFromJson3 = null;
        Boolean boolFromJson2 = null;
        String strFromJson4 = null;
        String strFromJson5 = null;
        String strFromJson6 = null;
        List list = null;
        EgdsCreditCardApplicationNumberInputField.RightIcon rightIcon = null;
        EgdsCreditCardApplicationNumberInputField.LeftIcon leftIcon = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    boolFromJson2 = C46463b.f186418l.fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    boolFromJson = C46463b.f186412f.fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    strFromJson5 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    strFromJson6 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    list = (List) C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C64209ct.f256202a, true))).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    rightIcon = (EgdsCreditCardApplicationNumberInputField.RightIcon) C46463b.m146338b(C46463b.m146339c(C64158bt.f255918a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    leftIcon = (EgdsCreditCardApplicationNumberInputField.LeftIcon) C46463b.m146338b(C46463b.m146339c(C64110at.f255703a, true)).fromJson(reader, customScalarAdapters);
                    break;
                default:
                    if (boolFromJson != null) {
                        return new EgdsCreditCardApplicationNumberInputField(strFromJson, strFromJson2, strFromJson3, boolFromJson2, boolFromJson.booleanValue(), strFromJson4, strFromJson5, strFromJson6, list, rightIcon, leftIcon);
                    }
                    C46471f.m146418a(reader, "readOnly");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull EgdsCreditCardApplicationNumberInputField value) {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("title");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getTitle());
        writer.mo193593r0("value");
        c46496r0.toJson(writer, customScalarAdapters, value.getValue());
        writer.mo193593r0("placeholder");
        c46496r0.toJson(writer, customScalarAdapters, value.getPlaceholder());
        writer.mo193593r0("required");
        C46463b.f186418l.toJson(writer, customScalarAdapters, value.getRequired());
        writer.mo193593r0("readOnly");
        C46463b.f186412f.toJson(writer, customScalarAdapters, Boolean.valueOf(value.getReadOnly()));
        writer.mo193593r0("errorMessage");
        c46496r0.toJson(writer, customScalarAdapters, value.getErrorMessage());
        writer.mo193593r0("instructions");
        c46496r0.toJson(writer, customScalarAdapters, value.getInstructions());
        writer.mo193593r0("egdsElementId");
        c46496r0.toJson(writer, customScalarAdapters, value.getEgdsElementId());
        writer.mo193593r0("validations");
        C46463b.m146338b(C46463b.m146337a(C46463b.m146339c(C64209ct.f256202a, true))).toJson(writer, customScalarAdapters, value.m204047j());
        writer.mo193593r0("rightIcon");
        C46463b.m146338b(C46463b.m146339c(C64158bt.f255918a, true)).toJson(writer, customScalarAdapters, value.getRightIcon());
        writer.mo193593r0("leftIcon");
        C46463b.m146338b(C46463b.m146339c(C64110at.f255703a, true)).toJson(writer, customScalarAdapters, value.getLeftIcon());
    }
}
