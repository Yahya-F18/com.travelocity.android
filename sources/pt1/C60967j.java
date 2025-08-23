package pt1;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import com.expediagroup.p150ui.platform.mojo.protocol.model.TextNodeElement;
import java.io.IOException;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.C41407m;
import org.jetbrains.annotations.NotNull;
import sb3.EnumC68191p;

/* compiled from: ConstraintHandler.kt */
@Metadata(m122959d1 = {"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0001\u0018\u00002\u00020\u0001B\u0007¢\u0006\u0004\b\u0002\u0010\u0003J+\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u00062\b\u0010\b\u001a\u0004\u0018\u00010\u0006H\u0016¢\u0006\u0004\b\t\u0010\nJ\u001f\u0010\r\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\f\u001a\u00020\u000bH\u0016¢\u0006\u0004\b\r\u0010\u000e¨\u0006\u000f"}, m122960d2 = {"Lpt1/j;", "Lpt1/b;", "<init>", "()V", "", TextNodeElement.JSON_PROPERTY_TEXT, "", "maxLengthValidationConstraint", "visualInputMaxLength", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;)Ljava/lang/String;", "Lsb3/p;", "inputType", "b", "(Ljava/lang/String;Lsb3/p;)Ljava/lang/String;", "credit-card_productionRelease"}, m122961k = 1, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: pt1.j */
/* loaded from: classes18.dex */
public final class C60967j implements InterfaceC60959b {

    /* compiled from: ConstraintHandler.kt */
    @Metadata(m122961k = 3, m122962mv = {2, 0, 0}, m122964xi = 48)
    /* renamed from: pt1.j$a */
    public /* synthetic */ class a {

        /* renamed from: a */
        public static final /* synthetic */ int[] f242614a;

        static {
            int[] iArr = new int[EnumC68191p.values().length];
            try {
                iArr[EnumC68191p.f272823k.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[EnumC68191p.f272822j.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[EnumC68191p.f272821i.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f242614a = iArr;
        }
    }

    @Override // pt1.InterfaceC60959b
    @NotNull
    /* renamed from: a */
    public String mo190393a(@NotNull String text, Integer maxLengthValidationConstraint, Integer visualInputMaxLength) {
        Intrinsics.checkNotNullParameter(text, "text");
        return C41407m.m130429H1(text, maxLengthValidationConstraint != null ? maxLengthValidationConstraint.intValue() : visualInputMaxLength != null ? visualInputMaxLength.intValue() : text.length());
    }

    @Override // pt1.InterfaceC60959b
    @NotNull
    /* renamed from: b */
    public String mo190394b(@NotNull String text, @NotNull EnumC68191p inputType) throws IOException {
        Intrinsics.checkNotNullParameter(text, "text");
        Intrinsics.checkNotNullParameter(inputType, "inputType");
        int i14 = a.f242614a[inputType.ordinal()];
        if (i14 != 1 && i14 != 2 && i14 != 3) {
            return text;
        }
        StringBuilder sb4 = new StringBuilder();
        int length = text.length();
        for (int i15 = 0; i15 < length; i15++) {
            char cCharAt = text.charAt(i15);
            if (Character.isDigit(cCharAt)) {
                sb4.append(cCharAt);
            }
        }
        String string = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(string, "toString(...)");
        return string;
    }
}
