package e82;

import com.expedia.bookings.launch.PhoneLaunchActivity;
import com.expedia.hotels.constants.PackageUnrealDealsConstantsKt;
import io.ably.lib.transport.Defaults;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import p191dw.IdentityAddPhoneReAuthenticationResponse;
import p191dw.IdentityAddPhoneResendOTPSubmitFailureResponse;
import p191dw.IdentityAddPhoneResendOTPSubmitSuccessResponse;
import p191dw.IdentityAddPhoneSendOTPSubmitFailureResponse;
import p191dw.IdentityAddPhoneSendOTPSubmitSuccessResponse;
import p191dw.IdentityAddPhoneVerifyOTPSubmitFailureResponse;
import p191dw.IdentityResendOTPAuthenticationFailureResponse;
import p191dw.IdentityResendOTPAuthenticationSuccessResponse;
import p191dw.IdentitySendEmailOTPAction;
import p191dw.IdentitySendOTPAuthenticationFailureResponse;
import p191dw.IdentitySendOTPAuthenticationSuccessResponse;
import p191dw.IdentityVerifyOTPAuthenticationFailureResponse;
import p191dw.IdentityVerifyPasswordAuthenticationFailureResponse;
import p251fw.IdentityAccountTakeOverWidgetAction;
import p251fw.IdentityCSRFAtoAction;
import p251fw.IdentityCaptchaArkoseMobileAppWidgetAction;
import p251fw.IdentityCaptchaSafetyNetAndroidWidgetAction;
import p251fw.IdentityResendEmailOTPAction;
import p251fw.IdentityResendOTPAction;
import p251fw.IdentityResendSMSOTPAction;
import p251fw.IdentitySendCodeAction;
import p251fw.IdentitySendSMSOTPAction;
import p251fw.IdentityTrustWidgetAction;
import p251fw.IdentityVerifyEmailOTPAction;
import p251fw.IdentityVerifyOTPAction;
import p251fw.IdentityVerifyPasswordAction;
import p251fw.IdentityVerifySMSOTPAction;

/* compiled from: IdentityAtosExtensions.kt */
@Metadata(m122959d1 = {"\u0000 \u0001\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010!\n\u0000\n\u0002\u0010\u0002\n\u0002\b\b\u001a\u001d\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00010\u0000¢\u0006\u0004\b\u0003\u0010\u0004\u001a\u001d\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00050\u0000¢\u0006\u0004\b\u0006\u0010\u0004\u001a\u001d\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00070\u0000¢\u0006\u0004\b\b\u0010\u0004\u001a\u001d\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\b\u0012\u0004\u0012\u00020\t0\u0000¢\u0006\u0004\b\n\u0010\u0004\u001a\u001d\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\b\u0012\u0004\u0012\u00020\u000b0\u0000¢\u0006\u0004\b\f\u0010\u0004\u001a\u001d\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\b\u0012\u0004\u0012\u00020\r0\u0000¢\u0006\u0004\b\u000e\u0010\u0004\u001a\u001d\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\b\u0012\u0004\u0012\u00020\u000f0\u0000¢\u0006\u0004\b\u0010\u0010\u0004\u001a\u001d\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00110\u0000¢\u0006\u0004\b\u0012\u0010\u0004\u001a\u001d\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00130\u0000¢\u0006\u0004\b\u0014\u0010\u0004\u001a\u001d\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00150\u0000¢\u0006\u0004\b\u0016\u0010\u0004\u001a\u001d\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00170\u0000¢\u0006\u0004\b\u0018\u0010\u0004\u001a\u001d\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\b\u0012\u0004\u0012\u00020\u00190\u0000¢\u0006\u0004\b\u001a\u0010\u0004\u001a\u001d\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\b\u0012\u0004\u0012\u00020\u001b0\u0000¢\u0006\u0004\b\u001c\u0010\u0004\u001a\u001d\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\b\u0012\u0004\u0012\u00020\u001d0\u0000¢\u0006\u0004\b\u001e\u0010\u0004\u001a\u001d\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\b\u0012\u0004\u0012\u00020\u001f0\u0000¢\u0006\u0004\b \u0010\u0004\u001a\u001d\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\b\u0012\u0004\u0012\u00020!0\u0000¢\u0006\u0004\b\"\u0010\u0004\u001a\u001d\u0010$\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\b\u0012\u0004\u0012\u00020#0\u0000¢\u0006\u0004\b$\u0010\u0004\u001a\u001d\u0010&\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\b\u0012\u0004\u0012\u00020%0\u0000¢\u0006\u0004\b&\u0010\u0004\u001a\u001d\u0010(\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\b\u0012\u0004\u0012\u00020'0\u0000¢\u0006\u0004\b(\u0010\u0004\u001a\u001d\u0010*\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\b\u0012\u0004\u0012\u00020)0\u0000¢\u0006\u0004\b*\u0010\u0004\u001a\u001d\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\b\u0012\u0004\u0012\u00020+0\u0000¢\u0006\u0004\b,\u0010\u0004\u001a\u001d\u0010.\u001a\b\u0012\u0004\u0012\u00020\u00020\u0000*\b\u0012\u0004\u0012\u00020-0\u0000¢\u0006\u0004\b.\u0010\u0004\u001a\u001f\u00103\u001a\u000202*\u00020/2\f\u00101\u001a\b\u0012\u0004\u0012\u00020\u000200¢\u0006\u0004\b3\u00104\u001a+\u00107\u001a\u000202\"\u0004\b\u0000\u00105*\b\u0012\u0004\u0012\u00028\u0000002\f\u00106\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000¢\u0006\u0004\b7\u00108\u001a+\u00109\u001a\u000202\"\u0004\b\u0000\u00105*\b\u0012\u0004\u0012\u00028\u0000002\f\u00106\u001a\b\u0012\u0004\u0012\u00028\u00000\u0000¢\u0006\u0004\b9\u00108¨\u0006:"}, m122960d2 = {"", "Lfw/s5$a;", "", "r", "(Ljava/util/List;)Ljava/util/List;", "Ldw/n0$a;", "t", "Ldw/z0$a;", "s", "Ldw/g1$b;", "d", "Ldw/a4$b;", "w", "Ldw/t3$a;", "g", "Lfw/l7$a;", "e", "Lfw/w5$a;", Defaults.ABLY_VERSION_PARAM, "Ldw/p3$a;", "u", "Ldw/h6$a;", PhoneLaunchActivity.TAG, "Lfw/k5$a;", "q", "Lfw/c5$a;", "m", "Lfw/p7$a;", "l", "Lfw/d7$a;", "j", "Ldw/x5$a;", "k", "Ldw/l3$a;", "i", "Ldw/g3$a;", "h", "Lfw/h7$a;", "y", "Ldw/k1$a;", "x", "Lfw/g5$a;", "n", "Ldw/v0$a;", "p", "Ldw/q0$a;", "o", "Lfw/s0;", "", "atoList", "", PackageUnrealDealsConstantsKt.CARD_LINK_ADULT_PREFIX, "(Lfw/s0;Ljava/util/List;)V", "E", "replace", "b", "(Ljava/util/List;Ljava/util/List;)V", PackageUnrealDealsConstantsKt.CARD_LINK_CHILD_PREFIX, "identity_productionRelease"}, m122961k = 2, m122962mv = {2, 0, 0}, m122964xi = 48)
@SourceDebugExtension
/* renamed from: e82.a */
/* loaded from: classes19.dex */
public final class C24332a {
    /* renamed from: a */
    public static final void m71897a(@NotNull IdentityAccountTakeOverWidgetAction identityAccountTakeOverWidgetAction, @NotNull List<Object> atoList) {
        Intrinsics.checkNotNullParameter(identityAccountTakeOverWidgetAction, "<this>");
        Intrinsics.checkNotNullParameter(atoList, "atoList");
        IdentityCSRFAtoAction identityCSRFAtoAction = identityAccountTakeOverWidgetAction.getIdentityCSRFAtoAction();
        if (identityCSRFAtoAction != null) {
            atoList.add(identityCSRFAtoAction);
        }
        IdentityCaptchaSafetyNetAndroidWidgetAction identityCaptchaSafetyNetAndroidWidgetAction = identityAccountTakeOverWidgetAction.getIdentityCaptchaSafetyNetAndroidWidgetAction();
        if (identityCaptchaSafetyNetAndroidWidgetAction != null) {
            atoList.add(identityCaptchaSafetyNetAndroidWidgetAction);
        }
        IdentityTrustWidgetAction identityTrustWidgetAction = identityAccountTakeOverWidgetAction.getIdentityTrustWidgetAction();
        if (identityTrustWidgetAction != null) {
            atoList.add(identityTrustWidgetAction);
        }
        IdentityCaptchaArkoseMobileAppWidgetAction identityCaptchaArkoseMobileAppWidgetAction = identityAccountTakeOverWidgetAction.getIdentityCaptchaArkoseMobileAppWidgetAction();
        if (identityCaptchaArkoseMobileAppWidgetAction != null) {
            atoList.add(identityCaptchaArkoseMobileAppWidgetAction);
        }
    }

    /* renamed from: b */
    public static final <E> void m71898b(@NotNull List<E> list, @NotNull List<? extends E> replace) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(replace, "replace");
        list.clear();
        list.addAll(replace);
    }

    /* renamed from: c */
    public static final <E> void m71899c(@NotNull List<E> list, @NotNull List<? extends E> replace) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        Intrinsics.checkNotNullParameter(replace, "replace");
        if (list.isEmpty()) {
            list.clear();
            list.addAll(replace);
        }
    }

    @NotNull
    /* renamed from: d */
    public static final List<Object> m71900d(@NotNull List<IdentityAddPhoneSendOTPSubmitSuccessResponse.BackButtonATOWidget> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            m71897a(((IdentityAddPhoneSendOTPSubmitSuccessResponse.BackButtonATOWidget) it.next()).getIdentityAccountTakeOverWidgetAction(), arrayList);
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: e */
    public static final List<Object> m71901e(@NotNull List<IdentityVerifyPasswordAction.AccountTakeOverWidget> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            m71897a(((IdentityVerifyPasswordAction.AccountTakeOverWidget) it.next()).getIdentityAccountTakeOverWidgetAction(), arrayList);
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: f */
    public static final List<Object> m71902f(@NotNull List<IdentityVerifyPasswordAuthenticationFailureResponse.AccountTakeOverWidget> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            m71897a(((IdentityVerifyPasswordAuthenticationFailureResponse.AccountTakeOverWidget) it.next()).getIdentityAccountTakeOverWidgetAction(), arrayList);
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: g */
    public static final List<Object> m71903g(@NotNull List<IdentitySendOTPAuthenticationFailureResponse.AccountTakeOverWidget> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            m71897a(((IdentitySendOTPAuthenticationFailureResponse.AccountTakeOverWidget) it.next()).getIdentityAccountTakeOverWidgetAction(), arrayList);
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: h */
    public static final List<Object> m71904h(@NotNull List<IdentityResendOTPAuthenticationFailureResponse.AccountTakeOverWidget> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            m71897a(((IdentityResendOTPAuthenticationFailureResponse.AccountTakeOverWidget) it.next()).getIdentityAccountTakeOverWidgetAction(), arrayList);
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: i */
    public static final List<Object> m71905i(@NotNull List<IdentityResendOTPAuthenticationSuccessResponse.AccountTakeOverWidget> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            m71897a(((IdentityResendOTPAuthenticationSuccessResponse.AccountTakeOverWidget) it.next()).getIdentityAccountTakeOverWidgetAction(), arrayList);
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: j */
    public static final List<Object> m71906j(@NotNull List<IdentityVerifyEmailOTPAction.AccountTakeOverWidget> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            m71897a(((IdentityVerifyEmailOTPAction.AccountTakeOverWidget) it.next()).getIdentityAccountTakeOverWidgetAction(), arrayList);
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: k */
    public static final List<Object> m71907k(@NotNull List<IdentityVerifyOTPAuthenticationFailureResponse.AccountTakeOverWidget> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            m71897a(((IdentityVerifyOTPAuthenticationFailureResponse.AccountTakeOverWidget) it.next()).getIdentityAccountTakeOverWidgetAction(), arrayList);
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: l */
    public static final List<Object> m71908l(@NotNull List<IdentityVerifySMSOTPAction.AccountTakeOverWidget> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            m71897a(((IdentityVerifySMSOTPAction.AccountTakeOverWidget) it.next()).getIdentityAccountTakeOverWidgetAction(), arrayList);
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: m */
    public static final List<Object> m71909m(@NotNull List<IdentityResendEmailOTPAction.AccountTakeOverWidget> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            m71897a(((IdentityResendEmailOTPAction.AccountTakeOverWidget) it.next()).getIdentityAccountTakeOverWidgetAction(), arrayList);
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: n */
    public static final List<Object> m71910n(@NotNull List<IdentityResendOTPAction.AccountTakeOverWidget> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            m71897a(((IdentityResendOTPAction.AccountTakeOverWidget) it.next()).getIdentityAccountTakeOverWidgetAction(), arrayList);
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: o */
    public static final List<Object> m71911o(@NotNull List<IdentityAddPhoneResendOTPSubmitFailureResponse.AccountTakeOverWidget> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            m71897a(((IdentityAddPhoneResendOTPSubmitFailureResponse.AccountTakeOverWidget) it.next()).getIdentityAccountTakeOverWidgetAction(), arrayList);
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: p */
    public static final List<Object> m71912p(@NotNull List<IdentityAddPhoneResendOTPSubmitSuccessResponse.AccountTakeOverWidget> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            m71897a(((IdentityAddPhoneResendOTPSubmitSuccessResponse.AccountTakeOverWidget) it.next()).getIdentityAccountTakeOverWidgetAction(), arrayList);
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: q */
    public static final List<Object> m71913q(@NotNull List<IdentityResendSMSOTPAction.AccountTakeOverWidget> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            m71897a(((IdentityResendSMSOTPAction.AccountTakeOverWidget) it.next()).getIdentityAccountTakeOverWidgetAction(), arrayList);
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: r */
    public static final List<Object> m71914r(@NotNull List<IdentitySendCodeAction.AccountTakeOverWidget> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            m71897a(((IdentitySendCodeAction.AccountTakeOverWidget) it.next()).getIdentityAccountTakeOverWidgetAction(), arrayList);
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: s */
    public static final List<Object> m71915s(@NotNull List<IdentityAddPhoneSendOTPSubmitFailureResponse.AccountTakeOverWidget> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            m71897a(((IdentityAddPhoneSendOTPSubmitFailureResponse.AccountTakeOverWidget) it.next()).getIdentityAccountTakeOverWidgetAction(), arrayList);
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: t */
    public static final List<Object> m71916t(@NotNull List<IdentityAddPhoneReAuthenticationResponse.AccountTakeOverWidget> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            m71897a(((IdentityAddPhoneReAuthenticationResponse.AccountTakeOverWidget) it.next()).getIdentityAccountTakeOverWidgetAction(), arrayList);
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: u */
    public static final List<Object> m71917u(@NotNull List<IdentitySendEmailOTPAction.AccountTakeOverWidget> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            m71897a(((IdentitySendEmailOTPAction.AccountTakeOverWidget) it.next()).getIdentityAccountTakeOverWidgetAction(), arrayList);
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: v */
    public static final List<Object> m71918v(@NotNull List<IdentitySendSMSOTPAction.AccountTakeOverWidget> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            m71897a(((IdentitySendSMSOTPAction.AccountTakeOverWidget) it.next()).getIdentityAccountTakeOverWidgetAction(), arrayList);
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: w */
    public static final List<Object> m71919w(@NotNull List<IdentitySendOTPAuthenticationSuccessResponse.BackButtonATOWidget> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            m71897a(((IdentitySendOTPAuthenticationSuccessResponse.BackButtonATOWidget) it.next()).getIdentityAccountTakeOverWidgetAction(), arrayList);
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: x */
    public static final List<Object> m71920x(@NotNull List<IdentityAddPhoneVerifyOTPSubmitFailureResponse.AccountTakeOverWidget> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            m71897a(((IdentityAddPhoneVerifyOTPSubmitFailureResponse.AccountTakeOverWidget) it.next()).getIdentityAccountTakeOverWidgetAction(), arrayList);
        }
        return arrayList;
    }

    @NotNull
    /* renamed from: y */
    public static final List<Object> m71921y(@NotNull List<IdentityVerifyOTPAction.AccountTakeOverWidget> list) {
        Intrinsics.checkNotNullParameter(list, "<this>");
        ArrayList arrayList = new ArrayList();
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            m71897a(((IdentityVerifyOTPAction.AccountTakeOverWidget) it.next()).getIdentityAccountTakeOverWidgetAction(), arrayList);
        }
        return arrayList;
    }
}
