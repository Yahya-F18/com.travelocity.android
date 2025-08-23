package z13;

import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import o03.IdentityOneTapSelection;
import o03.IdentitySubmitAction;
import org.jetbrains.annotations.NotNull;

/* compiled from: OneTapExtensions.kt */
@Metadata(m122959d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u001a\u0011\u0010\u0002\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0002\u0010\u0003\u001a\u0011\u0010\u0004\u001a\u00020\u0001*\u00020\u0000¢\u0006\u0004\b\u0004\u0010\u0003\u001a\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0006*\u00020\u0005¢\u0006\u0004\b\u0007\u0010\b¨\u0006\t"}, m122960d2 = {"Lo03/m3$d;", "", "b", "(Lo03/m3$d;)Ljava/lang/String;", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "Lo03/m3$e;", "Lo03/s5;", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "(Lo03/m3$e;)Lo03/s5;", "ui_release"}, m122961k = 2, m122962mv = {1, 9, 0}, m122964xi = 48)
/* renamed from: z13.h */
/* loaded from: classes3.dex */
public final class C86530h {
    @NotNull
    /* renamed from: a */
    public static final String m271552a(@NotNull IdentityOneTapSelection.InputIdsMapping inputIdsMapping) {
        Intrinsics.checkNotNullParameter(inputIdsMapping, "<this>");
        return inputIdsMapping.getIdentitySignInInputIdsMapping().getPassword();
    }

    @NotNull
    /* renamed from: b */
    public static final String m271553b(@NotNull IdentityOneTapSelection.InputIdsMapping inputIdsMapping) {
        Intrinsics.checkNotNullParameter(inputIdsMapping, "<this>");
        return inputIdsMapping.getIdentitySignInInputIdsMapping().getUserName();
    }

    /* renamed from: c */
    public static final IdentitySubmitAction m271554c(@NotNull IdentityOneTapSelection.SubmitAction submitAction) {
        Intrinsics.checkNotNullParameter(submitAction, "<this>");
        IdentitySubmitAction identitySubmitAction = submitAction.getIdentitySubmitAction();
        if (identitySubmitAction == null) {
            return null;
        }
        List<IdentitySubmitAction.AtoAction> listM176865c = identitySubmitAction.m176865c();
        List<String> listM176868f = identitySubmitAction.m176868f();
        IdentitySubmitAction.Analytics analytics = identitySubmitAction.getAnalytics();
        String context = identitySubmitAction.getContext();
        return new IdentitySubmitAction(identitySubmitAction.getAccessibility(), analytics, context, listM176865c, listM176868f, null, identitySubmitAction.m176870h(), identitySubmitAction.getSaveCredentialsInputIds(), identitySubmitAction.getRetrieveAtoLayout(), identitySubmitAction.m176866d());
    }
}
