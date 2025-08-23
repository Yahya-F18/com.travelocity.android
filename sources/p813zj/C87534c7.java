package p813zj;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.io.IOException;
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
import p813zj.ShoppingRangeTextInputField;
import qa.InterfaceC62144f;
import qa.InterfaceC62145g;

/* compiled from: ShoppingRangeTextInputFieldImpl_ResponseAdapter.kt */
@Metadata(m122959d1 = {"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0005\bÆ\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\t\b\u0002¢\u0006\u0004\b\u0003\u0010\u0004J\u001f\u0010\t\u001a\u00020\u00022\u0006\u0010\u0006\u001a\u00020\u00052\u0006\u0010\b\u001a\u00020\u0007H\u0016¢\u0006\u0004\b\t\u0010\nJ'\u0010\u000f\u001a\u00020\u000e2\u0006\u0010\f\u001a\u00020\u000b2\u0006\u0010\b\u001a\u00020\u00072\u0006\u0010\r\u001a\u00020\u0002H\u0016¢\u0006\u0004\b\u000f\u0010\u0010R\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00120\u00118\u0006¢\u0006\f\n\u0004\b\u000f\u0010\u0013\u001a\u0004\b\u0014\u0010\u0015¨\u0006\u0017"}, m122960d2 = {"Lzj/c7;", "Lma/a;", "Lzj/v6;", "<init>", "()V", "Lqa/f;", "reader", "Lma/c0;", "customScalarAdapters", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lqa/f;Lma/c0;)Lzj/v6;", "Lqa/g;", "writer", "value", "", "b", "(Lqa/g;Lma/c0;Lzj/v6;)V", "", "", "Ljava/util/List;", "getRESPONSE_NAMES", "()Ljava/util/List;", "RESPONSE_NAMES", "apollo-common-models_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: zj.c7 */
/* loaded from: classes13.dex */
public final class C87534c7 implements InterfaceC46460a<ShoppingRangeTextInputField> {

    /* renamed from: a */
    @NotNull
    public static final C87534c7 f362437a = new C87534c7();

    /* renamed from: b, reason: from kotlin metadata */
    @NotNull
    public static final List<String> RESPONSE_NAMES = C41063f.m123530q("__typename", "numberFormat", "minValueInput", "maxValueInput", "minValueAnalytics", "maxValueAnalytics", "shoppingTextInputRange", "minValueAccessibility", "maxValueAccessibility", "lowerBoundAccessibility", "upperBoundAccessibility");

    @Override // ma.InterfaceC46460a
    @NotNull
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public ShoppingRangeTextInputField fromJson(@NotNull InterfaceC62144f reader, @NotNull C46466c0 customScalarAdapters) throws IOException {
        Intrinsics.checkNotNullParameter(reader, "reader");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        String strFromJson = null;
        String strFromJson2 = null;
        ShoppingRangeTextInputField.MinValueInput minValueInput = null;
        ShoppingRangeTextInputField.MaxValueInput maxValueInput = null;
        ShoppingRangeTextInputField.MinValueAnalytics minValueAnalytics = null;
        ShoppingRangeTextInputField.MaxValueAnalytics maxValueAnalytics = null;
        ShoppingRangeTextInputField.ShoppingTextInputRange shoppingTextInputRange = null;
        ShoppingRangeTextInputField.MinValueAccessibility minValueAccessibility = null;
        ShoppingRangeTextInputField.MaxValueAccessibility maxValueAccessibility = null;
        String strFromJson3 = null;
        String strFromJson4 = null;
        while (true) {
            switch (reader.selectName(RESPONSE_NAMES)) {
                case 0:
                    strFromJson = C46463b.f186407a.fromJson(reader, customScalarAdapters);
                    break;
                case 1:
                    strFromJson2 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 2:
                    minValueInput = (ShoppingRangeTextInputField.MinValueInput) C46463b.m146340d(C87519b7.f362360a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 3:
                    maxValueInput = (ShoppingRangeTextInputField.MaxValueInput) C46463b.m146340d(C87861y6.f363736a, false, 1, null).fromJson(reader, customScalarAdapters);
                    break;
                case 4:
                    minValueAnalytics = (ShoppingRangeTextInputField.MinValueAnalytics) C46463b.m146338b(C46463b.m146339c(C87504a7.f362310a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 5:
                    maxValueAnalytics = (ShoppingRangeTextInputField.MaxValueAnalytics) C46463b.m146338b(C46463b.m146339c(C87847x6.f363679a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 6:
                    shoppingTextInputRange = (ShoppingRangeTextInputField.ShoppingTextInputRange) C46463b.m146339c(C87549d7.f362501a, true).fromJson(reader, customScalarAdapters);
                    break;
                case 7:
                    minValueAccessibility = (ShoppingRangeTextInputField.MinValueAccessibility) C46463b.m146338b(C46463b.m146339c(C87875z6.f363767a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 8:
                    maxValueAccessibility = (ShoppingRangeTextInputField.MaxValueAccessibility) C46463b.m146338b(C46463b.m146339c(C87833w6.f363621a, true)).fromJson(reader, customScalarAdapters);
                    break;
                case 9:
                    strFromJson3 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                case 10:
                    strFromJson4 = C46463b.f186415i.fromJson(reader, customScalarAdapters);
                    break;
                default:
                    reader.rewind();
                    ShoppingSortAndFilterCommonFields shoppingSortAndFilterCommonFieldsFromJson = C87566e9.f362615a.fromJson(reader, customScalarAdapters);
                    if (strFromJson == null) {
                        C46471f.m146418a(reader, "__typename");
                        throw new KotlinNothingValueException();
                    }
                    if (minValueInput == null) {
                        C46471f.m146418a(reader, "minValueInput");
                        throw new KotlinNothingValueException();
                    }
                    if (maxValueInput == null) {
                        C46471f.m146418a(reader, "maxValueInput");
                        throw new KotlinNothingValueException();
                    }
                    if (shoppingTextInputRange != null) {
                        return new ShoppingRangeTextInputField(strFromJson, strFromJson2, minValueInput, maxValueInput, minValueAnalytics, maxValueAnalytics, shoppingTextInputRange, minValueAccessibility, maxValueAccessibility, strFromJson3, strFromJson4, shoppingSortAndFilterCommonFieldsFromJson);
                    }
                    C46471f.m146418a(reader, "shoppingTextInputRange");
                    throw new KotlinNothingValueException();
            }
        }
    }

    @Override // ma.InterfaceC46460a
    /* renamed from: b, reason: merged with bridge method [inline-methods] */
    public void toJson(@NotNull InterfaceC62145g writer, @NotNull C46466c0 customScalarAdapters, @NotNull ShoppingRangeTextInputField value) throws IOException {
        Intrinsics.checkNotNullParameter(writer, "writer");
        Intrinsics.checkNotNullParameter(customScalarAdapters, "customScalarAdapters");
        Intrinsics.checkNotNullParameter(value, "value");
        writer.mo193593r0("__typename");
        C46463b.f186407a.toJson(writer, customScalarAdapters, value.get__typename());
        writer.mo193593r0("numberFormat");
        C46496r0<String> c46496r0 = C46463b.f186415i;
        c46496r0.toJson(writer, customScalarAdapters, value.getNumberFormat());
        writer.mo193593r0("minValueInput");
        C46463b.m146340d(C87519b7.f362360a, false, 1, null).toJson(writer, customScalarAdapters, value.getMinValueInput());
        writer.mo193593r0("maxValueInput");
        C46463b.m146340d(C87861y6.f363736a, false, 1, null).toJson(writer, customScalarAdapters, value.getMaxValueInput());
        writer.mo193593r0("minValueAnalytics");
        C46463b.m146338b(C46463b.m146339c(C87504a7.f362310a, true)).toJson(writer, customScalarAdapters, value.getMinValueAnalytics());
        writer.mo193593r0("maxValueAnalytics");
        C46463b.m146338b(C46463b.m146339c(C87847x6.f363679a, true)).toJson(writer, customScalarAdapters, value.getMaxValueAnalytics());
        writer.mo193593r0("shoppingTextInputRange");
        C46463b.m146339c(C87549d7.f362501a, true).toJson(writer, customScalarAdapters, value.getShoppingTextInputRange());
        writer.mo193593r0("minValueAccessibility");
        C46463b.m146338b(C46463b.m146339c(C87875z6.f363767a, true)).toJson(writer, customScalarAdapters, value.getMinValueAccessibility());
        writer.mo193593r0("maxValueAccessibility");
        C46463b.m146338b(C46463b.m146339c(C87833w6.f363621a, true)).toJson(writer, customScalarAdapters, value.getMaxValueAccessibility());
        writer.mo193593r0("lowerBoundAccessibility");
        c46496r0.toJson(writer, customScalarAdapters, value.getLowerBoundAccessibility());
        writer.mo193593r0("upperBoundAccessibility");
        c46496r0.toJson(writer, customScalarAdapters, value.getUpperBoundAccessibility());
        C87566e9.f362615a.toJson(writer, customScalarAdapters, value.getShoppingSortAndFilterCommonFields());
    }
}
