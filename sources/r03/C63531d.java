package r03;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import o03.IdentitySocialButton;
import o03.IdentitySocialSubmitAction;
import org.jetbrains.annotations.NotNull;
import x03.EnumC81292f2;

/* compiled from: IdentitySocialButton.kt */
@Metadata(m122959d1 = {"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0004*\u0004\u0018\u00010\u0000¢\u0006\u0004\b\u0005\u0010\u0006\u001a\u0011\u0010\t\u001a\u00020\b*\u00020\u0007¢\u0006\u0004\b\t\u0010\n\u001a\u0011\u0010\u000b\u001a\u00020\b*\u00020\u0007¢\u0006\u0004\b\u000b\u0010\n¨\u0006\f"}, m122960d2 = {"Lo03/w4;", "Lo03/d5;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lo03/w4;)Lo03/d5;", "Lx03/f2;", "d", "(Lo03/w4;)Lx03/f2;", "Lo03/w4$b;", "", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lo03/w4$b;)Ljava/lang/String;", "b", "networking_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: r03.d */
/* loaded from: classes3.dex */
public final class C63531d {
    @NotNull
    /* renamed from: a */
    public static final IdentitySocialSubmitAction m197852a(@NotNull IdentitySocialButton identitySocialButton) {
        Intrinsics.checkNotNullParameter(identitySocialButton, "<this>");
        return identitySocialButton.getAction().getIdentitySocialSubmitAction();
    }

    @NotNull
    /* renamed from: b */
    public static final String m197853b(@NotNull IdentitySocialButton.InputIdsMapping inputIdsMapping) {
        Intrinsics.checkNotNullParameter(inputIdsMapping, "<this>");
        return inputIdsMapping.getIdentitySocialSignInInputIdsMapping().getFirstName();
    }

    @NotNull
    /* renamed from: c */
    public static final String m197854c(@NotNull IdentitySocialButton.InputIdsMapping inputIdsMapping) {
        Intrinsics.checkNotNullParameter(inputIdsMapping, "<this>");
        return inputIdsMapping.getIdentitySocialSignInInputIdsMapping().getLastName();
    }

    /* renamed from: d */
    public static final EnumC81292f2 m197855d(IdentitySocialButton identitySocialButton) {
        IdentitySocialSubmitAction identitySocialSubmitActionM197852a;
        if (identitySocialButton == null || (identitySocialSubmitActionM197852a = m197852a(identitySocialButton)) == null) {
            return null;
        }
        return identitySocialSubmitActionM197852a.getSocialType();
    }
}
