package pt1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;
import sb3.EnumC68191p;

/* compiled from: ConstraintHandler.kt */
@Metadata(m122959d1 = {"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b`\u0018\u00002\u00020\u0001J+\u0010\u0007\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\b\u0010\u0005\u001a\u0004\u0018\u00010\u00042\b\u0010\u0006\u001a\u0004\u0018\u00010\u0004H&¢\u0006\u0004\b\u0007\u0010\bJ\u001f\u0010\u000b\u001a\u00020\u00022\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\n\u001a\u00020\tH&¢\u0006\u0004\b\u000b\u0010\f¨\u0006\r"}, m122960d2 = {"Lpt1/b;", "", "", TextNodeElement.JSON_PROPERTY_TEXT, "", "maxLengthValidationConstraint", "visualInputMaxLength", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/String;", "Lsb3/p;", "inputType", "b", "(Ljava/lang/String;Lsb3/p;)Ljava/lang/String;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
/* renamed from: pt1.b */
/* loaded from: classes18.dex */
public interface InterfaceC60959b {
    @NotNull
    /* renamed from: a */
    String mo190393a(@NotNull String text, Integer maxLengthValidationConstraint, Integer visualInputMaxLength);

    @NotNull
    /* renamed from: b */
    String mo190394b(@NotNull String text, @NotNull EnumC68191p inputType);
}
