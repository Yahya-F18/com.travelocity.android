package hw1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.ConditionArgument;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p166d2.C21173r;
import tm.UniversalProfileBasicCheckBox;
import tm.UniversalProfileBasicRadioGroup;
import tm.UniversalProfileBasicSelect;
import tm.UniversalProfileNumberInputField;
import tm.UniversalProfileTextAreaInputField;
import tm.UniversalProfileTextInputField;

/* compiled from: UniversalProfileFieldFactory.kt */
@Metadata(m122959d1 = {"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003JK\u0010\u000e\u001a\u0004\u0018\u00010\r2\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u00012\b\b\u0002\u0010\b\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\t2\b\b\u0002\u0010\u000b\u001a\u00020\t2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0004¢\u0006\u0004\b\u000e\u0010\u000f¨\u0006\u0010"}, m122960d2 = {"Lhw1/f;", "", "<init>", "()V", "", ConditionArgument.JSON_PROPERTY_IDENTIFIER, "data", "Ld2/r;", "imeAction", "", "shouldValidateInput", "showError", "stateValue", "Lhw1/e;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/Object;IZZLjava/lang/String;)Lhw1/e;", "customer-profile_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: hw1.f */
/* loaded from: classes18.dex */
public final class C33192f {
    /* renamed from: b */
    public static /* synthetic */ AbstractC33191e m98334b(C33192f c33192f, String str, Object obj, int i14, boolean z14, boolean z15, String str2, int i15, Object obj2) {
        if ((i15 & 4) != 0) {
            i14 = C21173r.INSTANCE.m62152a();
        }
        int i16 = i14;
        boolean z16 = (i15 & 8) != 0 ? true : z14;
        boolean z17 = (i15 & 16) != 0 ? true : z15;
        if ((i15 & 32) != 0) {
            str2 = null;
        }
        return c33192f.m98335a(str, obj, i16, z16, z17, str2);
    }

    /* renamed from: a */
    public final AbstractC33191e m98335a(@NotNull String identifier, Object data, int imeAction, boolean shouldValidateInput, boolean showError, String stateValue) {
        Intrinsics.checkNotNullParameter(identifier, "identifier");
        if (data instanceof UniversalProfileTextAreaInputField) {
            return new C33200n(identifier, (UniversalProfileTextAreaInputField) data, shouldValidateInput, showError);
        }
        if (data instanceof UniversalProfileTextInputField) {
            return new C33202p(identifier, (UniversalProfileTextInputField) data, imeAction, shouldValidateInput, showError, null);
        }
        if (data instanceof UniversalProfileNumberInputField) {
            return new C33194h(identifier, (UniversalProfileNumberInputField) data, imeAction, shouldValidateInput, showError, null);
        }
        if (data instanceof UniversalProfileBasicSelect) {
            return new C33198l(identifier, (UniversalProfileBasicSelect) data, false, false, stateValue, 12, null);
        }
        if (data instanceof UniversalProfileBasicCheckBox) {
            return new C33188b(identifier, (UniversalProfileBasicCheckBox) data, false, false, 12, null);
        }
        if (data instanceof UniversalProfileBasicRadioGroup) {
            return new C33196j(identifier, (UniversalProfileBasicRadioGroup) data, false, false, 12, null);
        }
        return null;
    }
}
